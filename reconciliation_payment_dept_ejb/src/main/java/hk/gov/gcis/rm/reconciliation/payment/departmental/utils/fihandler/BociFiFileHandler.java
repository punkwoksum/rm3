package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Properties;

import jakarta.transaction.UserTransaction;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantBociProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;

/**
 * BOCI FI File Handler.
 */
public class BociFiFileHandler extends PwdRequireFiFileHandler {

	/**
	 * Instantiates a new BOCI FI file handler.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param utx the user transaction object
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 * @throws Exception the exception
	 */
	public BociFiFileHandler(Properties runtimeProperties, UserTransaction utx,
			String paymentMethodCode, String fiCode) throws Exception {
		super(runtimeProperties, utx, paymentMethodCode, fiCode);
		logger.logDebug("==>BociFiFileHandler.initialzied");
		this.prop = new MerchantBociProperties(runtimeProperties,
				paymentMethodCode, fiCode);

		logger.logDebug("<==BociFiFileHandler.initialzied");
	}

	/** The Constant logger. */
	private static final Logger logger = Logger
			.getLogger(BociFiFileHandler.class);

	/** The prop. */
	private MerchantBociProperties prop = null;

	/**
	 * Find the encrypted file and decrypt it.
	 *
	 * @param folder the folder
	 * @return isPreProcessingSuccessful
	 */

	public boolean preprocessWorkingFolder(File folder) {

		String command = prop.getDecrypterCommand();
		if (command == null || command.trim().length() == 0) {
			//nothing to do
			return true;
		}

		FilenameFilter filter = new FilenameFilter() {
			public boolean accept(File dir, String name) {
				//get only the encryped file
				return isFilenameValid(prop.getBociEncFiFormat(), name);
			}
		};
		
		boolean isPreProcessingSuccessful = true; 
		File[] encFiles = folder.listFiles(filter);
		if (encFiles != null && encFiles.length > 0) {
			for (int i = 0; i < encFiles.length; i++) {
				//for backward compatible, try to read the first line of the file, if it is not xml, ignore it.
				if (!isFileContentStartWithLt(encFiles[i])) {
					logger.logDebug("File content is not xml, skip pre-processing.  File:"
							+ encFiles[i].getAbsolutePath());
					continue;
				}

				//call script to decrpted and extract the file
				Object[] objects;
				try {
					objects = parseFiRelatedFileName(encFiles[i].getName());
					if (objects != null && objects.length >= 2) {
						String merchantID = (String) objects[1];

						MerchantProperties mprop = null;
						try {
							mprop = getPaymentReconDAO().getMerchantProperties(
									merchantID, prop.getPaymentMethodCode(),
									prop.getFiCode());
						} catch (Exception e1) {
							//can't find the merchantId
							e1.printStackTrace();
						}
						if (mprop == null) {
							logger.logWarn("table can't find pr_merchant_properties (merchantId, paymentMethodCode, fiCode):"
									+ merchantID
									+ ","
									+ prop.getPaymentMethodCode()
									+ ","
									+ prop.getFiCode());
							//move file to error folder
							moveFileToErrorFolder(encFiles[i],
									prop.getFileRootPath(), prop.getErrorDir());
							isPreProcessingSuccessful = false;
							//process the next file
							continue;
						} else {
							String privateKeyPwd = mprop
									.getPrivateKeyPasswordInDB();
							if (privateKeyPwd != null
									&& privateKeyPwd.trim().length() != 0) {
								logger.logWarn("Plain password entry from database is used.  "
										+ "Please try to setup password in KMU password utility by specifying "
										+ "FI_DEC_PRIVATE_KEY_PASSPHRASE_ID,"
										+ prop.getFiCode()
										+ ","
										+ prop.getPaymentMethodCode()
										+ " and using Passphrase Usage=paymentRecon");
							} else {
								String passPhraseId = mprop
										.getPrivateKeyPassphraseId();
								if (passPhraseId != null
										&& passPhraseId.trim().length() > 0) {
									privateKeyPwd = getPrivateKeyPassword(mprop
											.getPrivateKeyPassphraseId());
								} else {
									logger.logInfo("not yet define the passphrase id for this file "
											+ encFiles[i].getName());
								}
							}

							if (privateKeyPwd == null
									|| privateKeyPwd.trim().length() == 0) {
								//can't find any password
								logger.logWarn("Can't find password to decrypt "
										+ encFiles[i].getName());
								moveFileToErrorFolder(encFiles[i],
										prop.getFileRootPath(),
										prop.getErrorDir());
								isPreProcessingSuccessful = false;
							} else {
								// found password
								logger.logInfo("start to decrypt file    :"
										+ encFiles[i].getAbsolutePath());
								logger.logDebug("file name enc format    :"
										+ prop.getBociEncFiFormat());
								logger.logDebug("working folder          :"
										+ folder.getAbsolutePath());
								logger.logDebug("temp folder          :"
										+ prop.getTempDir());
								logger.logDebug("decrypt file name format:"
										+ prop.getBociDecFiFormat());
								logger.logDebug("private key path        :"
										+ mprop.getPrivateKeyPath());
								logger.logDebug("public key cert         :"
										+ mprop.getPublicKeyCertPath());

								isPreProcessingSuccessful = decryptFile(encFiles[i], mprop,//
										privateKeyPwd);

							}
						}
					} else {
						//fail to parse the file name
						logger.logWarn("fail to parse the file name:"
								+ encFiles[i].getName());
						//move file to error folder
						moveFileToErrorFolder(encFiles[i],
								prop.getFileRootPath(), prop.getErrorDir());
						isPreProcessingSuccessful = false;

					}
				} catch (ParseException e) {
					//fail to parse the file name
					e.printStackTrace();
					logger.logWarn("fail to parse the file name:"
							+ encFiles[i].getName());
					//move file to error folder
					moveFileToErrorFolder(encFiles[i], prop.getFileRootPath(),
							prop.getErrorDir());
					isPreProcessingSuccessful = false;
				}
			}
		}
		return isPreProcessingSuccessful;
	}

	/**
	 * Decrypt file.
	 *
	 * @param encFile the encrypted file
	 * @param mprop merchant properties
	 * @param privateKeyPassword the private key password
	 * @return true, if successful
	 */
	private boolean decryptFile(File encFile, MerchantProperties mprop,//
			String privateKeyPassword) {
		boolean returnValue = false;
		Process proc;
		//		try {

		String rootPath = new File(prop.getFileRootPath()).getAbsolutePath();
		String tempDirPath = rootPath + File.separator + prop.getTempDir();
		String workingDirPath = rootPath + File.separator
				+ prop.getWorkingDir();

		ArrayList<String> cmds = new ArrayList<String>();
		cmds.add(prop.getDecrypterCommand());
		cmds.add(prop.getBociEncFiFormat());
		cmds.add(prop.getBociDecFiFormat());
		cmds.add(encFile.getAbsolutePath());
		cmds.add(mprop.getPrivateKeyPath());
		cmds.add(privateKeyPassword);
		cmds.add(tempDirPath);
		cmds.add(workingDirPath);
		String publicCertPath = mprop.getPublicKeyCertPath();
		if (publicCertPath != null && publicCertPath.trim().length() > 0) {
			cmds.add(publicCertPath);
		}
		String[] cmdsStringArray = (String[]) cmds.toArray(new String[1]);
		int exitCode = -1;
		try {
			proc = Runtime.getRuntime().exec(cmdsStringArray, null,
					new File(prop.getDecrypterCommand()).getParentFile());

			StreamGobbler errorGobbler = new StreamGobbler(
					proc.getErrorStream(), "ERROR");

			// any output?
			StreamGobbler outputGobbler = new StreamGobbler(
					proc.getInputStream(), "OUTPUT");

			// kick them off
			errorGobbler.start();
			outputGobbler.start();

			// any error???
			exitCode = proc.waitFor();
			logger.logDebug("ExitValue: " + exitCode);

		} catch (IOException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			if (exitCode == 0) {
				logger.logDebug("decrypted success");
				returnValue = true;
			} else {
				//fail to decrypted, move the file to error folder
				logger.logError("decrypted file fail :"
						+ encFile.getAbsolutePath());
				this.moveFileToErrorFolder(encFile, prop.getFileRootPath(),
						prop.getErrorDir());
			}
		}

		return returnValue;

	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getMerchantFiProperties()
	 */
	public MerchantFiProperties getMerchantFiProperties() {
		return prop;
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllDecryptedFileFormatList()
	 */
	public String[] getAllDecryptedFileFormatList() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getDecFiFileFormat());
		return testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileFormatWillBeImportDB()
	 */
	public String[] getAllFiFileFormatWillBeImportDB() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getBociEncFiFormat());
		testFormat.add(prop.getBociDecFiFormat());
		return (String[]) testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileRelatedFormat()
	 */
	public String[] getAllFiFileRelatedFormat() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getBociEncFiFormat());
		testFormat.add(prop.getBociDecFiFormat());
		String[] additionalFileFormatArray = prop
				.getAdditionalFileFormatArray();
		if (additionalFileFormatArray != null) {
			for (int i = 0; i < additionalFileFormatArray.length; i++) {
				testFormat.add(additionalFileFormatArray[i]);
			}

		}
		return (String[]) testFormat.toArray(new String[1]);
	}

	private boolean isFileContentStartWithLt(File file) {
		boolean returnValue = false;
		BufferedReader br= null;
		try {
			br = new BufferedReader(new FileReader(file));
			int text = br.read();
			if (text == '<') {
				returnValue = true;
			}
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally{
			if(br!=null){
				try {
					br.close();
				} catch (IOException ignore) {
				}
			}
		}
		return returnValue;
	}


	class StreamGobbler extends Thread {
		InputStream is;
		String type;


		public StreamGobbler(InputStream is, String type) {
			this.is = is;
			this.type = type;
		}

		public void run() {
			InputStreamReader isr = null;
			BufferedReader br = null;
			try {
				isr = new InputStreamReader(is);
				br = new BufferedReader(isr);
				String line = null;
				while ((line = br.readLine()) != null) {
					if ("ERROR".equalsIgnoreCase(type)) {
						logger.logError("Decrypt BOCI >" + line);
					} else if ("OUTPUT".equalsIgnoreCase(type)) {
						logger.logDebug("Decrypt BOCI >" + line);
					}
				}
			} catch (IOException ioe) {
				ioe.printStackTrace();
			}finally{
				if(br!=null){
					try{
						br.close();
					}catch(Exception e){
					}
				}
				if(isr!=null){
					try{
						isr.close();
					}catch(Exception e){
					}

				}
			}
		}
	}

}
