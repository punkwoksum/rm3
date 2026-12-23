/********************************************
 * Copyright (c) 2022 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alvis Ching
 * Reviewer:  
 * Tester: 
 *
 * Creation Date: 2022/05/13 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.reconciliation.payment.departmental.utils.PgpFileHandler;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiPgpProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.SignatureException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Properties;

import jakarta.transaction.UserTransaction;

import org.bouncycastle.openpgp.PGPException;

/**
 * The Class BcspPgpFiFileHandler.
 * 
 */
public class BcspPgpFiFileHandler extends PwdRequireFiFileHandler {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(BcspPgpFiFileHandler.class);

	/** The prop. */
	private MerchantFiPgpProperties prop = null;

	/** The pgp file handler. */
	private PgpFileHandler pgpFileHandler = null;

	/**
	 * Instantiates a new BCSP ldw PGP FI file handler.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param utx the user transaction object
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 * @throws Exception the exception
	 */
	public BcspPgpFiFileHandler(Properties runtimeProperties, UserTransaction utx,
			String paymentMethodCode, String fiCode) throws Exception {
		super(runtimeProperties, utx, paymentMethodCode, fiCode);
		this.prop = new MerchantFiPgpProperties(runtimeProperties,paymentMethodCode, fiCode);
		this.pgpFileHandler = new PgpFileHandler();
		logger.logDebug("success to call BcspPgpFiFileHandler()");
	}

	/**
	 * Find the encrypted file and decrypt it.
	 *
	 * @param folder the folder
	 * @return isPreProcessingSuccessful
	 */

	public boolean preprocessWorkingFolder(File folder) {
//		return super.preprocessWorkingFolder(folder);
		FilenameFilter filter = new FilenameFilter() {
			public boolean accept(File dir, String name) {
				//only work for PGP encrypted file
				return isFilenameValid(prop.getPgpEncFileFormat(), name);
			}
		};
		
		boolean isPreProcessingSuccessful = true;
		File[] pgpEncFiles = folder.listFiles(filter);

		for (int i = 0; i < pgpEncFiles.length; i++) {
			Object[] objects;
			try {
				objects = parseFiRelatedFileName(pgpEncFiles[i].getName());
				if (objects != null && objects.length >= 2) {
					String merchantID = (String) objects[1];

					MerchantProperties mprop = null;
					try {
						mprop = getPaymentReconDAO().getMerchantProperties(merchantID, prop.getPaymentMethodCode(),prop.getFiCode());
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
						moveFileToErrorFolder(pgpEncFiles[i],prop.getFileRootPath(), prop.getErrorDir());
						isPreProcessingSuccessful = false;
						//process the next file
						continue;
					} else {
						String privateKeyPwd = mprop.getPrivateKeyPasswordInDB();
						if (privateKeyPwd != null && privateKeyPwd.trim().length() != 0) {
							logger.logWarn("Plain password entry from database is used.  "
									+ "Please try to setup password in KMU password utility by specifying "
									+ "FI_DEC_PRIVATE_KEY_PASSPHRASE_ID,"
									+ prop.getFiCode()
									+ ","
									+ prop.getPaymentMethodCode()
									+ " and using Passphrase Usage=paymentRecon");
						} else {
							String passPhraseId = mprop.getPrivateKeyPassphraseId();
							if (passPhraseId != null && passPhraseId.trim().length() > 0) {
								privateKeyPwd = getPrivateKeyPassword(mprop.getPrivateKeyPassphraseId());
							} else {
								logger.logInfo("not yet define the passphrase id for this file " + pgpEncFiles[i].getName());
							}
						}

						if (privateKeyPwd == null || privateKeyPwd.trim().length() == 0) {
							//can't find any password
							logger.logWarn("Can't find password to decrypt " + pgpEncFiles[i].getName());
							moveFileToErrorFolder(pgpEncFiles[i],prop.getFileRootPath(), prop.getErrorDir());
							isPreProcessingSuccessful = false;
						} else {
							// found password

							logger.logInfo("start to decrypt file    :"+ pgpEncFiles[i].getAbsolutePath());
							logger.logDebug("file name enc format    :"+ prop.getPgpEncFileFormat());
							logger.logDebug("working folder          :"+ folder.getAbsolutePath());
							logger.logDebug("decrypt file name format:"+ prop.getPgpDecFileFormat());
							logger.logDebug("private key path        :"+ mprop.getPrivateKeyPath());
							// logger.logDebug("private Key password    :" + privateKeyPwd);
							logger.logDebug("public key path         :"+ mprop.getPublicKeyCertPath());
							File decryptedFile = null;

							try {
								decryptedFile = pgpFileHandler.decrypt(
										pgpEncFiles[i], //pgpFile
										prop.getPgpEncFileFormat(), //PGP file name format
										folder, //output folder
										prop.getPgpDecFileFormat(),//target file name format
										new File(mprop.getPrivateKeyPath()),//user private key
										privateKeyPwd, //private key password
										new File(mprop.getPublicKeyCertPath()));
							} catch (SignatureException e) {
								logger.logError("fail to decrypt file. "+ e.getLocalizedMessage());
								e.printStackTrace();
							} catch (IOException e) {
								logger.logError("fail to decrypt file. "+ e.getLocalizedMessage());
								e.printStackTrace();
							} catch (PGPException e) {
								logger.logError("fail to decrypt file. "+ e.getLocalizedMessage());
								e.printStackTrace();
							} finally {

								if (decryptedFile != null) {
									logger.logInfo("decrypted success:"+ decryptedFile.getName());
								} else {
									//move the fail file to error folder
									logger.logWarn("decrypted fail:"+ pgpEncFiles[i].getName());

									moveFileToErrorFolder(pgpEncFiles[i],
											prop.getFileRootPath(),
											prop.getErrorDir());
									isPreProcessingSuccessful = false;
								}
							}
						}
					}
				} else {
					//fail to parse the file name
					logger.logWarn("fail to parse the file name:"+ pgpEncFiles[i].getName());
					//move file to error folder
					moveFileToErrorFolder(pgpEncFiles[i],prop.getFileRootPath(), prop.getErrorDir());
					isPreProcessingSuccessful = false;

				}
			} catch (ParseException e) {
				//fail to parse the file name
				e.printStackTrace();
				logger.logWarn("fail to parse the file name:"+ pgpEncFiles[i].getName());
				//move file to error folder
				moveFileToErrorFolder(pgpEncFiles[i], prop.getFileRootPath(),prop.getErrorDir());
				isPreProcessingSuccessful = false;
			}
		}
		return isPreProcessingSuccessful;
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
		//testFormat.add(prop.getPgpDecFileFormat());
		return testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileFormatWillBeImportDB()
	 */
	public String[] getAllFiFileFormatWillBeImportDB() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getPgpEncFileFormat());
		testFormat.add(prop.getPgpDecFileFormat());
		return testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileRelatedFormat()
	 */
	public String[] getAllFiFileRelatedFormat() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getPgpEncFileFormat());
		testFormat.add(prop.getPgpDecFileFormat());
		String[] additionalFileFormatArray = prop.getAdditionalFileFormatArray();
		if (additionalFileFormatArray != null) {
			for (int i = 0; i < additionalFileFormatArray.length; i++) {
				testFormat.add(additionalFileFormatArray[i]);
			}
		}
		return testFormat.toArray(new String[1]);
	}

}
