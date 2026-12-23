package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import jakarta.transaction.UserTransaction;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.SignatureException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.reconciliation.payment.departmental.utils.PgpFileHandler;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiPgpProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;
import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.openpgp.PGPException;

/**
 * The Class BcmpPgpFiFileHandler.
 * 
 */
public class BcmpPgpFiFileHandler extends PwdRequireFiFileHandler {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(BcmpPgpFiFileHandler.class);

	/** The prop. */
	private final MerchantFiPgpProperties prop;

	/** The pgp file handler. */
	private final PgpFileHandler pgpFileHandler;

    /**
     * BCMP PGP does not contains ZIP 
     */
    private static final boolean NO_DECOMPRESS_FLAG = false;

	/**
	 * Instantiates a new BCMP PGP FI file handler.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param utx the user transaction object
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 * @throws Exception the exception
	 */
	public BcmpPgpFiFileHandler(Properties runtimeProperties, UserTransaction utx,
                                String paymentMethodCode, String fiCode) throws Exception {
		super(runtimeProperties, utx, paymentMethodCode, fiCode);
		this.prop = new MerchantFiPgpProperties(runtimeProperties,paymentMethodCode, fiCode);
		this.pgpFileHandler = new PgpFileHandler();
		logger.logDebug("success to call BcmpPgpFiFileHandler()");
	}

	/**
	 * Find the encrypted file and decrypt it.
	 *
	 * @param folder the folder
	 * @return isPreProcessingSuccessful
	 */

	public boolean preprocessWorkingFolder(File folder) {
		FilenameFilter filter = new FilenameFilter() {
			public boolean accept(File dir, String name) {
				return isFilenameValid(prop.getPgpEncFileFormat(), name);
			}
		};
		
		boolean isPreProcessingSuccessful = true;
		File[] pgpEncFiles = folder.listFiles(filter);
        if (pgpEncFiles == null) {
            return true;
        }
        
        for (File pgpEncFile : pgpEncFiles) {
            Object[] objects;
            try {
                objects = parseFiRelatedFileName(pgpEncFile.getName());
                if (objects != null && objects.length >= 2) {
                    String merchantID = (String) objects[1];

                    MerchantProperties mprop = null;
                    try {
                        mprop = getPaymentReconDAO().getMerchantProperties(merchantID, prop.getPaymentMethodCode(), prop.getFiCode());
                        
                    } catch (Exception e1) {
                        //can't find the merchantId
                        e1.printStackTrace();
                    }
                    
                    if (mprop == null) {
                        logger.logWarn("table can't find pr_merchant_properties (merchantId, paymentMethodCode, fiCode): " + 
                                       merchantID + "," + prop.getPaymentMethodCode() + ", " + prop.getFiCode());
                        //move file to error folder
                        moveFileToErrorFolder(pgpEncFile, prop.getFileRootPath(), prop.getErrorDir());
                        isPreProcessingSuccessful = false;
                        //process the next file

                    } else {
                        String privateKeyPwd = mprop.getPrivateKeyPasswordInDB();
                        if (StringUtils.isNotBlank(privateKeyPwd)) {
                            logger.logWarn("Plain password entry from database is used.  " +
                                           "Please try to setup password in KMU password utility by specifying FI_DEC_PRIVATE_KEY_PASSPHRASE_ID, " + 
                                           prop.getFiCode() + ", " + prop.getPaymentMethodCode() + " and using Passphrase Usage=paymentRecon");
                            
                        } else {
                            String passPhraseId = mprop.getPrivateKeyPassphraseId();
                            if (StringUtils.isNotBlank(passPhraseId)) {
                                privateKeyPwd = getPrivateKeyPassword(mprop.getPrivateKeyPassphraseId());
                                
                            } else {
                                logger.logInfo("not yet define the passphrase id for this file " + pgpEncFile.getName());
                            }
                        }

                        if (StringUtils.isBlank(privateKeyPwd)) {
                            //can't find any password
                            logger.logWarn("Can't find password to decrypt " + pgpEncFile.getName());
                            moveFileToErrorFolder(pgpEncFile, prop.getFileRootPath(), prop.getErrorDir());
                            isPreProcessingSuccessful = false;
                            
                        } else {
                            // found password
                            logger.logInfo("start to decrypt file    :" + pgpEncFile.getAbsolutePath());
                            logger.logDebug("file name enc format    :" + prop.getPgpEncFileFormat());
                            logger.logDebug("working folder          :" + folder.getAbsolutePath());
                            logger.logDebug("decrypt file name format:" + prop.getPgpDecFileFormat());
                            logger.logDebug("private key path        :" + mprop.getPrivateKeyPath());
                            logger.logDebug("private Key password    : *masked*");
                            logger.logDebug("public key path         :" + mprop.getPublicKeyCertPath());
                            File decryptedFile = null;

                            try {
                                decryptedFile = pgpFileHandler.decrypt(pgpEncFile, //pgpFile
                                                                       prop.getPgpEncFileFormat(), //PGP file name format
                                                                       folder, //output folder
                                                                       prop.getPgpDecFileFormat(), //target file name format
                                                                       new File(mprop.getPrivateKeyPath()), //user private key
                                                                       privateKeyPwd, //private key password
                                                                       new File(mprop.getPublicKeyCertPath()),
                                                                       NO_DECOMPRESS_FLAG);
                                
                            } catch (SignatureException | IOException | PGPException e) {
                                logger.logError("fail to decrypt file. " + e.getLocalizedMessage());
                                e.printStackTrace();
                                
                            } finally {
                                if (decryptedFile != null) {
                                    logger.logInfo("decrypted success: " + decryptedFile.getName());
                                    
                                } else {
                                    //move the fail file to error folder
                                    logger.logWarn("decrypted fail: " + pgpEncFile.getName());
                                    moveFileToErrorFolder(pgpEncFile, prop.getFileRootPath(), prop.getErrorDir());
                                    isPreProcessingSuccessful = false;
                                }
                            }
                        }
                    }
                    
                } else {
                    //fail to parse the file name
                    logger.logWarn("fail to parse the file name: " + pgpEncFile.getName());
                    //move file to error folder
                    moveFileToErrorFolder(pgpEncFile, prop.getFileRootPath(), prop.getErrorDir());
                    isPreProcessingSuccessful = false;

                }
                
            } catch (ParseException e) {
                //fail to parse the file name
                e.printStackTrace();
                logger.logWarn("fail to parse the file name:" + pgpEncFile.getName());
                //move file to error folder
                moveFileToErrorFolder(pgpEncFile, prop.getFileRootPath(), prop.getErrorDir());
                isPreProcessingSuccessful = false;
            }
        }
        
		return isPreProcessingSuccessful;
	}

	public MerchantFiProperties getMerchantFiProperties() {
		return prop;
	}

	public String[] getAllDecryptedFileFormatList() {
		ArrayList<String> testFormat = new ArrayList<>();
		testFormat.add(prop.getDecFiFileFormat());
		return testFormat.toArray(new String[1]);
	}

	public String[] getAllFiFileFormatWillBeImportDB() {
		ArrayList<String> testFormat = new ArrayList<>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getPgpEncFileFormat());
		testFormat.add(prop.getPgpDecFileFormat());
		return testFormat.toArray(new String[1]);
	}

	public String[] getAllFiFileRelatedFormat() {
		ArrayList<String> testFormat = new ArrayList<>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		testFormat.add(prop.getPgpEncFileFormat());
		testFormat.add(prop.getPgpDecFileFormat());
		String[] additionalFileFormatArray = prop.getAdditionalFileFormatArray();
		if (additionalFileFormatArray != null) {
            testFormat.addAll(Arrays.asList(additionalFileFormatArray));
		}
		return testFormat.toArray(new String[1]);
	}
}
