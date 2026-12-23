package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import jakarta.transaction.UserTransaction;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.ReceiverConstants;
import hk.gov.gcis.rm.common.utils.file.ReaderUtils;
import hk.gov.gcis.rm.payment.types.IFiCodes;
import hk.gov.gcis.rm.payment.types.IKeyServiceConstants;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFile;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFiFileDtl;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrMerchantProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrUnreconFiRec;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IFIFileDetailDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconProcessStatus;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.IReconFileParser;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import hk.gov.gcis.rm.reconciliation.utils.JTAHelper;
import hk.gov.gcis.rm.reconciliation.utils.ScopesUtils;

/**
 * The Class FI file handler.
 */
public abstract class FiFileHandler implements IFiHandler {

	/** The logger. */
	private Logger logger = Logger.getLogger(FiFileHandler.class);
	
	private LargeFileReceiver largeFileReceiver;
	private LargeFileRestfulReceiver largeFileRestfulReceiver;

	/** The short date formatter. */
	private final DateFormat SHORT_DATE_FORMATTER = new SimpleDateFormat(
			"yyyyMMdd");

	/** The runtime properties. */
	private Properties runtimeProperties;
	
	/** Webservice type. */
	private String wsType;

	/** The user transaction. */
	private UserTransaction utx;

	/** The FI file detail DAO. */
	private IFIFileDetailDAO fiFileDetailDao;

	/** The payment reconciliation DAO. */
	private IPaymentReconDAO paymentReconDao;

	/**
	 * Instantiates a new FI file handler.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param utx the user transaction object
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 * @throws Exception the exception
	 */
	public FiFileHandler(Properties runtimeProperties, UserTransaction utx,
			String paymentMethodCode, String fiCode) throws Exception {
		logger.logDebug("==> FiFileHandler()");

		this.runtimeProperties = runtimeProperties;
		this.utx = utx;
		wsType = runtimeProperties
				.getProperty(AppPropertyNames.PAYMENT_WS_TYPE, "SOAP");
		logger.logDebug("<== FiFileHandler()");

	}

  /**
   * Set FI file Detail DAO.
   *
   * @throws Exception the exception
   */
  public void setFIFileDetailDAO(IFIFileDetailDAO fiFileDetailDao) throws Exception {
    this.fiFileDetailDao = fiFileDetailDao;
  }

  /**
   * Set payment recon DAO.
   *
   * @throws Exception the exception
   */
  public void setPaymentReconDAO(IPaymentReconDAO paymentReconDao) throws Exception {
    this.paymentReconDao = paymentReconDao;
  }

	/**
	 * Download and import FI reconciliation file to Departmental System.
	 * <p>
	 * <ol>
	 * <li>Read and process the FI reconciliation file(s) left in the working directory.</li>
	 * <li>Start to download FI reconciliation file(s) from EGIS message system.</li>
	 * <li>Send acknowledgment to EGIS message system to indicate that the file is received.</li>
	 * <li>Process this FI reconciliation file and import to Departmental System.</li>
	 * </ol>
	 * <p>
	 *
	 * @throws Exception the exception
	 */
	public void importFIReconFile() throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		largeFileReceiver = null;
		largeFileRestfulReceiver = null;

		//DOWNLOADED -> IMPORTED -> ACKED (when scopes is up)
		//DOWNLOADED -> IMPORTED (when scopes is down; no message group id to ack scopes)
		List<String[]> failToImportMerchantList = new ArrayList<String[]>();
		List<PrMerchantProperties> reconActiveMerchantList = new ArrayList<PrMerchantProperties>();
		PrMerchantProperties reconActiveMerchant = null;
		String currentMerchantID = null;
		String currentPaymentMtdCode = null;
		String currentFiCode = null;
		String paymentMethodCode = prop.getPaymentMethodCode();
		String fiCode = prop.getFiCode();

		try {
			logger.logInfo("BEGIN -- importFIReconFile() : "
					+ paymentMethodCode + "-" + fiCode);

			//Process manual transport of FI files in the working folder. (when scopes messaging services is down)
			readFromWorkingDirectory();

			if (prop.isFiFileDownload()) {
				//				if (fiFileDownloadFlag) {
				reconActiveMerchantList = paymentReconDao
						.getReconActiveMerchantList(paymentMethodCode, fiCode);

				if (reconActiveMerchantList != null) {

					for (int i = 0; i < reconActiveMerchantList.size(); i++) {
						try {
							reconActiveMerchant = (PrMerchantProperties) reconActiveMerchantList
									.get(i);
							currentMerchantID = reconActiveMerchant
									.getMerchantId();
							currentPaymentMtdCode = reconActiveMerchant
									.getPaymentMtdCode();
							currentFiCode = reconActiveMerchant
									.getFiCode();

							logger.logInfo("Importing fi recon file for merchant ["
									+ currentMerchantID
									+ "-"
									+ currentPaymentMtdCode
									+ "-"
									+ currentFiCode + "]");
							MerchantProperties mProp = paymentReconDao
									.getMerchantProperties(currentMerchantID,
											currentPaymentMtdCode,
											currentFiCode);

							//Start the importing process
							Map<?,?> downloadResultMap = null;

							logger.logInfo("wssAuthType ["
									+ mProp.getWssAuthType() + "]"
									+ " wssUser [" + mProp.getWssUser() + "]"
									+ " friendlyKeyAlias ["
									+ mProp.getFriendlyKeyAlias() + "]"
									+ " trustKeyAlias ["
									+ mProp.getTrustKeyAlias() + "]"
									+ " senderAppID [" + mProp.getSenderAppID()
									+ "]" + " senderAppType ["
									+ mProp.getSenderAppType() + "]"
									+ " recipientAppID ["
									+ mProp.getRecipientAppID() + "]"
									+ " recipientAppType ["
									+ mProp.getRecipientAppType() + "]");

							if (wsType.equalsIgnoreCase("REST")) {
								largeFileRestfulReceiver = ScopesUtils
										.getLargeFileRestfulReceiver(
												mProp.getWssAuthType(),
												mProp.getWssUser(),
												IKeyServiceConstants.PASSWORD_USAGE_TYPE,
												mProp.getFriendlyKeyAlias(),
												mProp.getTrustKeyAlias(),
												runtimeProperties);
							} else {
								largeFileReceiver = ScopesUtils
										.getLargeFileReceiver(
												mProp.getWssAuthType(),
												mProp.getWssUser(),
												IKeyServiceConstants.PASSWORD_USAGE_TYPE,
												mProp.getFriendlyKeyAlias(),
												mProp.getTrustKeyAlias(),
												runtimeProperties);
							}

							while (true) {
								if (wsType.equalsIgnoreCase("REST")) {
									downloadResultMap = ScopesUtils
											.downloadFileFromScopesViaRest(FileUtils
													.getFileFullPath(
															prop.getFileRootPath(),
															prop.getWorkingDir(),
															""), mProp
													.getSenderAppType(), mProp
													.getRecipientAppID(), mProp
													.getRecipientAppType(),
													largeFileRestfulReceiver);
								} else {
									downloadResultMap = ScopesUtils
											.downloadFileFromScopes(FileUtils
													.getFileFullPath(
															prop.getFileRootPath(),
															prop.getWorkingDir(),
															""), mProp
													.getSenderAppType(), mProp
													.getRecipientAppID(), mProp
													.getRecipientAppType(),
													largeFileReceiver);
								}

								if (downloadResultMap == null) {
									logger.logDebug("Nothing download from scopes by using "
											+ mProp.getRecipientAppID()
											+ ":"
											+ mProp.getRecipientAppType());
									break;
								} else {
									logger.logDebug("Download result map : "
											+ downloadResultMap);

									String messageGroupID = (String) downloadResultMap
											.get(ReceiverConstants.MESSAGE_GROUP_ID);
									logger.logInfo("File is downloaded from EGIS successfully with group id ["
											+ messageGroupID + "]");

									//try to read and download file
									readFromWorkingDirectory(mProp,
											messageGroupID);
								}
							}
						} catch (Exception ex) {
							logger.logWarn(
									"Fail to import fi file for merchant ["
											+ currentMerchantID + "-"
											+ currentPaymentMtdCode + "-"
											+ currentFiCode + "]", ex);
							failToImportMerchantList.add(new String[] {
									currentMerchantID, currentPaymentMtdCode,
									currentFiCode });
							continue;
						}
					} //end for
				}
			} // end fiFileDownloadFlag

			if (!failToImportMerchantList.isEmpty()) {
				throw new Exception(
						"Fail to import fi file for merchant(s) "
								+ formatFailToImportMerchantList(failToImportMerchantList)
								+ ". Import process is terminated for these merchant(s). Please consult the error log for details.");
			}

			logger.logInfo("END -- importFIReconFile() : " + paymentMethodCode
					+ "-" + fiCode);

		} catch (Exception ex) {
			logger.logError("END -- Exception caught at importFIReconFile() : "
					+ paymentMethodCode + "-" + fiCode, ex);
      throw ex;
		}
	}

	/**
	 * Read from working directory.
	 *
	 * @throws Exception the exception
	 */
	private void readFromWorkingDirectory() throws Exception {
		readFromWorkingDirectory(null, null);
	}

	/**
	 * Read from working directory.
	 *
	 * @param merchantProperties the merchant properties
	 * @param messageGroupID the message group identity
	 * @throws Exception the exception
	 */
	private void readFromWorkingDirectory(
			MerchantProperties merchantProperties, String messageGroupID) throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		logger.logInfo("Process fi files in folder : "
				+ FileUtils.getFileFullPath(prop.getFileRootPath(),
						prop.getWorkingDir(), ""));
		//Process and import the file
		File workingDirs = new File(FileUtils.getFileFullPath(
				prop.getFileRootPath(), prop.getWorkingDir(), ""));

		//file pre-processing
		boolean isPreProcessingSuccessful = this.preprocessWorkingFolder(workingDirs);

		FilenameFilter filter = new FilenameFilter() {
			public boolean accept(File dir, String name) {
				return isFiRelated(name);
			}
		};
		File[] workingFiles = workingDirs.listFiles(filter);
		File[] allFiles = workingDirs.listFiles();
		int allFilesLength = allFiles.length;

		//Sort by file name
		Collections.sort(Arrays.asList(workingFiles), new Comparator<File>() {
			public int compare(File o1, File o2) {
				String s1 = o1.toString().toUpperCase();
				String s2 = o2.toString().toUpperCase();
				return s1.compareTo(s2);
			}
		});

		if (workingFiles != null) {
			int workingFilesLength = workingFiles.length;
			logger.logInfo("No. of fi file(s) in working folder : "
					+ workingFilesLength);
			for (int i = 0; i < workingFilesLength; i++) {
				File workingFile = null;
				workingFile = workingFiles[i];
				logger.logInfo("BEGIN -- loadAndAcknowledgeFile() : "
						+ workingFile.getName());

				loadAndAcknowledgeSingleFile(merchantProperties, workingFile,
						messageGroupID);

				logger.logInfo("END -- loadAndAcknowledgeFile() : "
						+ workingFile.getName());
			}
			if(workingFilesLength != allFilesLength) {
				isPreProcessingSuccessful = false;
				logger.logWarn("Non-fi files detected. Number of fi files: [" + workingFilesLength +
						"], number of non-fi files: [" + allFilesLength + "]");
			}
		} else {
			logger.logDebug("nothing in working folder");
			if(allFiles != null) {
				isPreProcessingSuccessful = false;
				logger.logWarn("No fi files, but " + allFilesLength + " other files detected");
			}
		}
		if(!isPreProcessingSuccessful) {
			throw new Exception("Pre-processing during readFromWorkingDirectory was not successful");
		}
	}

	/**
	 * Load and acknowledge single file.
	 *
	 * @param merchantProperties the merchant properties
	 * @param workingFile the working file
	 * @param messageGroupID the message group identity
	 * @throws Exception the exception
	 */
	private void loadAndAcknowledgeSingleFile(
			MerchantProperties merchantProperties, File workingFile,
			String messageGroupID)
			throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		String fiFileID = null;
		try {

			if (prop.isFiFileImport()) {

				//load FI file to database
				fiFileID = loadFile(workingFile, messageGroupID);

				if (fiFileID != null) {
					logger.logInfo("Load fi file into database successfully : "
							+ workingFile.getName());

					//move file to imported directory
					boolean isMoved = FileUtils.moveFile(workingFile
							.getAbsolutePath(), FileUtils.getFileFullPath(
							prop.getFileRootPath(), prop.getImportDir(),
							workingFile.getName(), true));

					if (isMoved) {
						logger.logInfo("File is moved successfully from "
								+ workingFile.getAbsolutePath()
								+ " to "
								+ FileUtils.getFileFullPath(
										prop.getFileRootPath(),
										prop.getImportDir(),
										workingFile.getName(), true));
					} else {
						logger.logWarn("Fail to move file : "
								+ workingFile.getAbsolutePath());
					}
				}

			} // end fiFileImportFlag

		} catch (Exception ex) {

			//move file to error
			boolean isMoved = FileUtils.moveFile(
					workingFile.getAbsolutePath(),
					FileUtils.getFileFullPath(prop.getFileRootPath(),
							prop.getErrorDir(), workingFile.getName(), true));
			if (isMoved) {
				logger.logInfo("File is moved successfully from "
						+ workingFile.getAbsolutePath()
						+ " to "
						+ FileUtils.getFileFullPath(prop.getFileRootPath(),
								prop.getErrorDir(), workingFile.getName(), true));
			} else {
				logger.logWarn("Fail to move file : "
						+ workingFile.getAbsolutePath());
			}
			logger.logWarn(
					"Fail to load and acknowledge file : "
							+ workingFile.getName(), ex);

			throw ex;

		} finally {
			if (largeFileReceiver != null || largeFileRestfulReceiver != null) {
				//already initialized the scopes large file receiver
				if (prop.isFiFileDownload()) {
					try {
						acknowledgeFile(merchantProperties, workingFile,
								fiFileID, messageGroupID);
						logger.logInfo("Fi file is successfully acknowledged : "
								+ workingFile.getName());
					} catch (Exception ex) {

						//move import file to error if fail to acknowledge scopes
						String importFileFullPath = FileUtils.getFileFullPath(
								prop.getFileRootPath(), prop.getImportDir(),
								workingFile.getName(), true);
						File importFile = new File(importFileFullPath);
						if (importFile.exists()) { //move to error if the file exists in import dir
							boolean isMoved = FileUtils.moveFile(
									importFileFullPath,
									FileUtils.getFileFullPath(
											prop.getFileRootPath(),
											prop.getErrorDir(),
											workingFile.getName(), true));

							if (isMoved) {
								logger.logInfo("File is moved successfully from "
										+ FileUtils.getFileFullPath(
												prop.getFileRootPath(),
												prop.getImportDir(),
												workingFile.getName(), true)
										+ " to "
										+ FileUtils.getFileFullPath(
												prop.getFileRootPath(),
												prop.getErrorDir(),
												workingFile.getName(), true));
							} else {
								logger.logWarn("Fail to move file : "
										+ FileUtils.getFileFullPath(
												prop.getFileRootPath(),
												prop.getImportDir(),
												workingFile.getName(), true));
							}
						}
						logger.logWarn("Fail to acknowledge file : "
								+ workingFile.getName(), ex);

						throw ex;
					}
				} else {
					//no need to ACK to scopes
				}
			}
		}
	}

	/**
	 * Load file.
	 *
	 * @param workingFile the working file
	 * @param messageGroupID the message group identity
	 * @return the string
	 * @throws Exception the exception
	 */
	private String loadFile(File workingFile, String messageGroupID)
			throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		try {
			JTAHelper.beginTransaction(utx);

			// All additional file will be classified as encrypted, so no actual file parsing will be done on validateFile()
			boolean isDecryptedFile = isDecryptedFiFilename(workingFile
					.getName());
			//			}

			//Validate FI file
			FiFileValidateResult validationResultMap = null;

			try {
				validationResultMap = validateFile(
						workingFile.getAbsolutePath(), isDecryptedFile);

			} catch (Exception ex) {
				logger.logWarn(
						"Fail to validate fi file : " + workingFile.getName(),
						ex);
				throw ex;
			}

			if (!validationResultMap.isFileOk()) {
				logger.logWarn("Fi file is not valid to import : "
						+ workingFile.getName()
						+ ". This fi file would not be imported.");
				JTAHelper.commitTransaction(utx);

				//move file to error
				boolean isMoved = FileUtils.moveFile(workingFile
						.getAbsolutePath(), FileUtils.getFileFullPath(
						prop.getFileRootPath(), prop.getErrorDir(),
						workingFile.getName(), true));

				if (isMoved) {
					logger.logInfo("File is moved successfully from "
							+ workingFile.getAbsolutePath()
							+ " to "
							+ FileUtils.getFileFullPath(prop.getFileRootPath(),
									prop.getErrorDir(), workingFile.getName(),
									true));
				} else {
					logger.logWarn("Fail to move file : "
							+ workingFile.getAbsolutePath());
				}

				return null;
			}

			// Load the encrypted or decrypted FI file (for reconciliation) to DB only
			// For other files, just move to import directory only
			if (isNeed2Import2DB(workingFile.getName())) {

				//Create/update reconciliation log, mark status as DOWNLOADED
				try {

					if (isDecryptedFile) {
						createOrUpdateReconLog(validationResultMap.getFileId());
						logger.logInfo("Recon log is created/updated successfully : "
								+ workingFile.getName());
					}

				} catch (Exception ex) {
					logger.logError("Fail to create/update recon log : "
							+ workingFile.getName(), ex);
					throw ex;
				}

				//Create/update FI file detail
				try {
					createOrUpdateFIFileDetail(validationResultMap,
							workingFile.getAbsolutePath(), isDecryptedFile,
							messageGroupID);
					logger.logInfo("Fi file detail is created/updated successfully : "
							+ workingFile.getName());

				} catch (Exception ex) {
					logger.logWarn("Fail to create/update fi file details : "
							+ workingFile.getName(), ex);
					throw ex;
				}

				//Load parsed FI file's records to un-reconciliation FI record table
				try {

					if (isDecryptedFile) {
						createOrUpdateUnreconFiRecord(validationResultMap);
						logger.logInfo("Unrecon fi record is created/updated successfully : "
								+ workingFile.getName());
					}

				} catch (Exception ex) {
					logger.logWarn("Fail to create/update unrecon fi record : "
							+ workingFile.getName(), ex);
					throw ex;
				}

				//Create/Update BOCI specific fields
				if (isDecryptedFile
						&& IFiCodes.BOCI.equals(prop.getFiCode())
						&& IPaymentMethodCodes.METHOD_CODE_02.equals(prop
								.getPaymentMethodCode())) {
					try {

						createOrUpdateFIDRBOCIByBatch(validationResultMap);

						logger.logInfo("BOCI FIDR specific fields are created/updated successfully : "
								+ workingFile.getName());

					} catch (Exception ex) {
						logger.logWarn("Fail to update BOCI FIDR specific fields : "
								+ workingFile.getName());
						throw ex;
					}
				}else if (isDecryptedFile
						&& IFiCodes.BCMP.equals(prop.getFiCode())
						&& (IPaymentMethodCodes.METHOD_CODE_02.equals(prop.getPaymentMethodCode())
								|| IPaymentMethodCodes.METHOD_CODE_03.equals(prop.getPaymentMethodCode())) ) {

					try {

						createOrUpdateFIDRBCMPByBatch(validationResultMap);

						logger.logInfo("BCMP FIDR specific fields are created/updated successfully : "
								+ workingFile.getName());

					} catch (Exception ex) {
						logger.logWarn("Fail to update BCMP FIDR specific fields : "
								+ workingFile.getName());
						throw ex;
					}
				}//BOC FPS fi recon insertion by Alvis ching
				else if (isDecryptedFile
						&& IFiCodes.BCFP.equals(prop.getFiCode())
						&& IPaymentMethodCodes.METHOD_CODE_04.equals(prop.getPaymentMethodCode())) {

					try {
						createOrUpdateFIDRBCFPByBatch(validationResultMap);

						logger.logInfo("BCFP specific fields are created/updated successfully : "
								+ workingFile.getName());

					} catch (Exception ex) {
						logger.logWarn("Fail to update BCFP FIDR specific fields : "
								+ workingFile.getName());
						throw ex;
					}
				}
				//BCSP LDW fi recon insertion by Alvis ching
				else if (isDecryptedFile
						&& IFiCodes.BCSP.equals(prop.getFiCode())
						&& IPaymentMethodCodes.METHOD_CODE_05.equals(prop.getPaymentMethodCode())
//							|| IPaymentMethodCodes.METHOD_CODE_06.equals(prop.getPaymentMethodCode())
//							|| IPaymentMethodCodes.METHOD_CODE_07.equals(prop.getPaymentMethodCode())
							) {
					try {
						createOrUpdateFIDRBCSPByBatch(validationResultMap);

						logger.logInfo("BCSP specific fields are created/updated successfully : "
								+ workingFile.getName());

					} catch (Exception ex) {
						logger.logWarn("Fail to update BCSP FIDR specific fields : "
								+ workingFile.getName());
						throw ex;
					}
				}
			}
 
			JTAHelper.commitTransaction(utx);

			return validationResultMap.getFileId();
		} catch (Exception ex) {

			logger.logWarn("Fail to load fi file : " + workingFile.getName(),
					ex);

			JTAHelper.rollbackTransaction(utx);

			throw ex;
		}
	}

	/**
	 * Acknowledge file.
	 *
	 * @param merchantProperties the merchant properties
	 * @param workingFile the working file
	 * @param fiFileID the FI file identity
	 * @param messageGroupID the message group identity
	 * @throws Exception the exception
	 */
	private void acknowledgeFile(MerchantProperties merchantProperties,
			File workingFile, String fiFileID, String messageGroupID) throws Exception {
		try {

			if (messageGroupID != null && (largeFileReceiver != null || largeFileRestfulReceiver != null)) {

				JTAHelper.beginTransaction(utx);

				boolean isDecryptedFile = isDecryptedFiFilename(workingFile
						.getName());

				//get reconciliation log status
				//String reconStatus = paymentReconDao.getReconStatusByFiFileID(fiFileID);

				//sent acknowledgment to scopes

				if (largeFileRestfulReceiver != null) {
				ScopesUtils.sendAckToScopesViaRest(messageGroupID,
						merchantProperties!=null?merchantProperties.getRecipientAppID():null,
						merchantProperties!=null?merchantProperties.getRecipientAppType():null,
						largeFileRestfulReceiver);
				} else {
					ScopesUtils.sendAckToScopes(messageGroupID,
							merchantProperties!=null?merchantProperties.getRecipientAppID():null,
							merchantProperties!=null?merchantProperties.getRecipientAppType():null,
							largeFileReceiver);
				}
				logger.logInfo("Ack sent to EGIS successfully with group id ["
						+ messageGroupID + "] : " + workingFile.getName());

				if (isDecryptedFile) {
					paymentReconDao.updateReconLogStatus(fiFileID,
							IReconProcessStatus.ACKED);
				}

				JTAHelper.commitTransaction(utx);
			}
		} catch (Exception ex) {

			logger.logWarn(
					"Fail to acknowledge fi file : " + workingFile.getName(),
					ex);

			JTAHelper.rollbackTransaction(utx);

			throw ex;
		}
	}

	/**
	 * Validate file.
	 *
	 * @param downloadFilePath the download file path
	 * @param isDecryptedFile the is decrypted file
	 * @return the FI file validate result
	 * @throws Exception the exception
	 */
	private FiFileValidateResult validateFile(String downloadFilePath,
			boolean isDecryptedFile) throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		PaymentReconFile reconFile = null;
		File downloadFile = new File(downloadFilePath);
		boolean fiFileOK = false;

		logger.logInfo("Validating file : " + downloadFile.getName());

		Object[] parsedResults = parseFiRelatedFileName(downloadFile.getName());

		String settlementDate = null;
		String merchantID = null;
		String fiFileID = null;
		Date parsedSettlementDate = null;

		if (parsedResults != null && parsedResults.length >= 2) {
			fiFileOK = true;

			//Get settlement date, merchant ID and file ID

			settlementDate = (String) parsedResults[0];
			//Check settlement date format
			try {
				parsedSettlementDate = SHORT_DATE_FORMATTER
						.parse(settlementDate);
			} catch (ParseException pe) {
				logger.logWarn("Invalid settlement date from fi filename ["
						+ settlementDate + "]");
				fiFileOK = false;
			}

			merchantID = (String) parsedResults[1];
			fiFileID = prop.getFiCode() + "_" + prop.getPaymentMethodCode()
					+ "_" + settlementDate + "_" + merchantID;

			logger.logInfo("Fi File Id [" + fiFileID + "] file ["
					+ downloadFile.getName() + "]");

		}

		// Check merchant id for every file no matter it is encrypted, decrypted or additional file
		if (merchantID != null && fiFileOK) {
			if (!fiFileDetailDao.isMerchantIDValid(prop.getPaymentMethodCode(),
					prop.getFiCode(), merchantID)) {
				logger.logWarn("Merchant ID [" + merchantID + "] is not valid");
				fiFileOK = false;
			}
		}

		if (parsedSettlementDate != null && fiFileOK) {
			// Skip future settlement date
			if (parsedSettlementDate.after(new Date())) {
				logger.logWarn("Future settlement date ["
						+ parsedSettlementDate + "]");
				fiFileOK = false;
			}
		}

		if (isDecryptedFile && fiFileOK) {

			try {
				//Check FI file name format
				reconFile = parsePaymentReconFile(prop, downloadFilePath);

				//Check validity of file name:
				//Check if merchant ID and settlement date in filename match with the value in FI file

				if (reconFile.getMerchantID() != null) {
					if (!merchantID.equals(reconFile.getMerchantID())) {
						throw new Exception("Merchant ID in file name ["
								+ merchantID
								+ "] does not match with the one in fi file ["
								+ reconFile.getMerchantID() + "]");
					}
				}

				if (reconFile.getSettlementDate() != null) {
					String reconFileSettlementDate = SHORT_DATE_FORMATTER
							.format(reconFile.getSettlementDate());
					if (!settlementDate.equals(reconFileSettlementDate)) {
						throw new Exception("Settlement date in file name ["
								+ settlementDate
								+ "] does not match with the one in fi file ["
								+ reconFileSettlementDate + "]");
					}
				}

			} catch (Exception ex) {

				logger.logWarn("Incorrect fi file : " + downloadFile.getName()
						+ ". This fi file would not be processed", ex);

				throw ex;
			}
		}
		FiFileValidateResult returnValue = new FiFileValidateResult();
		returnValue.setFileId(fiFileID);
		returnValue.setMerchantId(merchantID);
		returnValue.setSettlementDate(parsedSettlementDate);
		returnValue.setReconFile(reconFile);
		returnValue.setFileOk(fiFileOK);
		return returnValue;
	}

	/**
	 * Parses the payment reconciliation file.
	 *
	 * @param merchantFiProperties the merchant FI properties
	 * @param downloadFilePath the download file path
	 * @return the payment reconciliation file
	 * @throws Exception the exception
	 */
	private PaymentReconFile parsePaymentReconFile(
			MerchantFiProperties merchantFiProperties, String downloadFilePath)
			throws Exception {
		IReconFileParser parser = null;
		Class<?> parserClass = null;

		String fiFileParserClassNamePropertiesKey = replaceFiPropertyKey(
				AppPropertyNames.FI_FILE_PARSER_CLASS_NAME_PROPERTY,
				merchantFiProperties.getPaymentMethodCode(),
				merchantFiProperties.getFiCode());
		String fiFileParserClassName = runtimeProperties
				.getProperty(fiFileParserClassNamePropertiesKey);
		logger.logInfo("Loading class [" + fiFileParserClassName + "]");

		try {
			try {
				parserClass = Class.forName(fiFileParserClassName);
			} catch (Exception ex) {
				parserClass = Thread.currentThread().getContextClassLoader()
						.loadClass(fiFileParserClassName);
				;
			}

			Class<?>[] types = new Class<?>[] { String.class };
			Constructor<?> constructor = parserClass.getConstructor(types);
			Object[] args = new Object[] { downloadFilePath };

			parser = (IReconFileParser) constructor.newInstance(args);

		} catch (Exception ex) {
			logger.logWarn("Fail to load FI File Parser ["
					+ merchantFiProperties.getFiCode() + "]["
					+ merchantFiProperties.getPaymentMethodCode() + "]["
					+ fiFileParserClassName + "]", ex);
			throw ex;
		}
		return parser.parse();
	}

	/**
	 * Creates the or update reconciliation log.
	 *
	 * @param fiFileID the FI file identity
	 * @throws Exception the exception
	 */
	private void createOrUpdateReconLog(String fiFileID) throws Exception {
		PrReconLog reconLog = new PrReconLog();
		reconLog.setFiFileId(fiFileID);
		reconLog.setStartDt(new Date());
		reconLog.setReconciledCount(Integer.valueOf(0));
		reconLog.setUnreconciledCount(Integer.valueOf(0));
		reconLog.setExceptionCount(Integer.valueOf(0));
		reconLog.setStatus(IReconProcessStatus.DOWNLOADED);
		paymentReconDao.createOrUpdateReconLog(reconLog);
	}

	/**
	 * Creates the or update FI file detail.
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @param workingFilePath the working file path
	 * @param isDecryptedFile the is decrypted file
	 * @param messageGroupId the message group identity
	 * @throws Exception the exception
	 */
	private void createOrUpdateFIFileDetail(
			FiFileValidateResult fiFileValidateResult, String workingFilePath,
			boolean isDecryptedFile, String messageGroupId) throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();
		String fiFileId = fiFileValidateResult.getFileId();
		String merchantId = fiFileValidateResult.getMerchantId();
		Date settlementDate = fiFileValidateResult.getSettlementDate();

		PrFiFileDtl fiFileDtl = new PrFiFileDtl();
		fiFileDtl.setFiFileId(fiFileId);
		fiFileDtl.setPaymentMtdCode(prop.getPaymentMethodCode());
		fiFileDtl.setFiCode(prop.getFiCode());
		fiFileDtl.setMerchantId(merchantId);
		fiFileDtl.setSettlementDate(settlementDate);

		if (isDecryptedFile) {
			//Set decrypted file
			fiFileDtl.setFiFile(ReaderUtils
					.loadFileToByteArray(workingFilePath));
			fiFileDtl.setFileName(workingFilePath);
			fiFileDtl.setMessageGroupId(messageGroupId);

		} else {
			//Set encrypted/original file
			fiFileDtl.setOrigFiFile(ReaderUtils
					.loadFileToByteArray(workingFilePath));
			fiFileDtl.setOrigFileName(workingFilePath);
			fiFileDtl.setOrigMessageGroupId(messageGroupId);
		}

		fiFileDetailDao.createOrUpdateFIFileDetail(fiFileDtl, isDecryptedFile);
	}

	/**
	 * Creates the or update un-reconciliation FI record.
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @throws Exception the exception
	 */
	private void createOrUpdateUnreconFiRecord(
			FiFileValidateResult fiFileValidateResult) throws Exception {
		MerchantFiProperties prop = getMerchantFiProperties();

		String fiFileId = fiFileValidateResult.getFileId();
		String merchantId = fiFileValidateResult.getMerchantId();
		Date settlementDate = fiFileValidateResult.getSettlementDate();
		PaymentReconFile reconFile = fiFileValidateResult.getReconFile();

		List<PaymentReconFileDetail> reconFileDetails = reconFile.getPaymentReconFileDetails();
		//		int unreconciledRecordCount = 0;

		if (reconFileDetails != null) {
			for (int i = 0; i < reconFileDetails.size(); i++) {
				PaymentReconFileDetail reconFileDetail = reconFileDetails
						.get(i);

				PrUnreconFiRec unreconFiRecs = new PrUnreconFiRec();
				unreconFiRecs.setPaymentMtdCode(prop.getPaymentMethodCode());
				unreconFiRecs.setFiCode(prop.getFiCode());
				unreconFiRecs.setMerchantId(merchantId);
				unreconFiRecs.setFiLinkKey(reconFileDetail.getFiLinkKey());
				unreconFiRecs.setFiFileId(fiFileId);
				unreconFiRecs.setFiTranDt(reconFileDetail.getFiTranDt());
				unreconFiRecs.setFiTraceKey(reconFileDetail.getFiTraceKey());
				unreconFiRecs.setSettlementDate(settlementDate);
				unreconFiRecs.setPaymentAmt(Integer.valueOf(reconFileDetail
                .getTxAmount()));
				unreconFiRecs.setPaymentStatus(reconFileDetail.getTxStatus());
				unreconFiRecs.setDeleteFlag(Character.valueOf('N'));
				unreconFiRecs.setCommissionFlag(Character.valueOf('N'));

				//				boolean isNew = paymentReconDao
				//						.createOrUpdateUnreconFiRecord(unreconFiRecs);
				paymentReconDao.createOrUpdateUnreconFiRecord(unreconFiRecs);
				//				if (isNew) {
				//					++unreconciledRecordCount;
				//				}

			} //end for

			paymentReconDao.updatePaymentReconLogCount(fiFileId);

		} //end if

		//paymentReconDao.updateUnreconciledRecordLogCount (fiFileID, unreconciledRecordCount);
		paymentReconDao.updateReconLogStatus(fiFileId,
				IReconProcessStatus.IMPORTED);
	}

	/**
	 * Creates the or update fidrboci table by batch.
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @throws Exception the exception
	 */
	private void createOrUpdateFIDRBOCIByBatch(
			FiFileValidateResult fiFileValidateResult) throws Exception {

		MerchantFiProperties prop = getMerchantFiProperties();
		PaymentReconFile reconFile = fiFileValidateResult.getReconFile();

		fiFileDetailDao.createOrUpdateFIDRBOCIByBatch(
				prop.getPaymentMethodCode(), prop.getFiCode(),
				reconFile.getMerchantID(),
				reconFile.getPaymentReconFileDetails());
	}
	
	/**
	 * Creates the or update fidrbcmp table by batch.
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @throws Exception the exception
	 */
	private void createOrUpdateFIDRBCMPByBatch(
			FiFileValidateResult fiFileValidateResult) throws Exception {

		MerchantFiProperties prop = getMerchantFiProperties();
		PaymentReconFile reconFile = fiFileValidateResult.getReconFile();

		fiFileDetailDao.createOrUpdateFIDRBCMPByBatch(
				prop.getPaymentMethodCode(), prop.getFiCode(),
				reconFile.getMerchantID(),
				reconFile.getPaymentReconFileDetails());
	}
	
	/**
	 * Creates the or update fidrbcfp table by batch. 
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @throws Exception the exception
	 */
	private void createOrUpdateFIDRBCFPByBatch(FiFileValidateResult fiFileValidateResult) throws Exception 
	{

		MerchantFiProperties prop = getMerchantFiProperties();
		PaymentReconFile reconFile = fiFileValidateResult.getReconFile();

		fiFileDetailDao.createOrUpdateFIDRBCFPByBatch(
				prop.getPaymentMethodCode(), prop.getFiCode(),
				reconFile.getMerchantID(),
				reconFile.getPaymentReconFileDetails());
	}
	
	/**
	 * Creates the or update fidrbcsp table by batch. 
	 *
	 * @param fiFileValidateResult the FI file validate result
	 * @throws Exception the exception
	 */
	private void createOrUpdateFIDRBCSPByBatch(FiFileValidateResult fiFileValidateResult) throws Exception 
	{

		MerchantFiProperties prop = getMerchantFiProperties();
		PaymentReconFile reconFile = fiFileValidateResult.getReconFile();

		fiFileDetailDao.createOrUpdateFIDRBCSPByBatch(
				prop.getPaymentMethodCode(), prop.getFiCode(),
				reconFile.getMerchantID(),
				reconFile.getPaymentReconFileDetails());
	}
	
	/**
	 * Checks if is filename valid.
	 *
	 * @param fiFileFormat the FI file format
	 * @param fiFileName the FI file name
	 * @return true, if is filename valid
	 */
	protected boolean isFilenameValid(String fiFileFormat, String fiFileName) {
		boolean returnValue = false;
		if (fiFileFormat == null || "".equals(fiFileFormat)) {

		} else {
			MessageFormat fiFileMessageFormat = new MessageFormat(fiFileFormat);
			try {
				Object[] parsedResults = fiFileMessageFormat.parse(fiFileName);
				returnValue = fiFileName.equals(fiFileMessageFormat
						.format(parsedResults));
			} catch (Exception ex) {
			}
		}
		return returnValue;
	}

	/**
	 * Replace FI property key.
	 *
	 * @param propertyKey the property key
	 * @param paymentMtdCode the payment method code
	 * @param fiCode the FI code
	 * @return the string
	 * @throws Exception the exception
	 */
	private String replaceFiPropertyKey(String propertyKey,
			String paymentMtdCode, String fiCode) throws Exception {
		return (new MessageFormat(propertyKey)).format(
				new String[] { fiCode, paymentMtdCode }, new StringBuffer(),
				null).toString();
	}

	/**
	 * Format fail to import merchant list.
	 *
	 * @param failToImportMerchantList the fail to import merchant list
	 * @return the string
	 */
	private String formatFailToImportMerchantList(List<String[]> failToImportMerchantList) {

		if (failToImportMerchantList == null
				|| failToImportMerchantList.isEmpty())
			return "[ ]";

		StringBuffer tmpString = new StringBuffer();

		String[] reconActiveMerchantList = null;
		String currentMerchantID = null;
		String currentPaymentMtdCode = null;
		String currentFiCode = null;

		tmpString.append('[');

		for (int i = 0; i < failToImportMerchantList.size(); i++) {
			reconActiveMerchantList = failToImportMerchantList
					.get(i);
			currentMerchantID = reconActiveMerchantList[0];
			currentPaymentMtdCode = reconActiveMerchantList[1];
			currentFiCode = reconActiveMerchantList[2];

			tmpString.append(currentMerchantID).append('-')
					.append(currentPaymentMtdCode).append('-')
					.append(currentFiCode);

			if (i != failToImportMerchantList.size() - 1)
				tmpString.append(',').append(' ');
		}
		tmpString.append(']');

		return tmpString.toString();
	}

	/**
	 * The Class FiFileValidateResult.
	 */
	private class FiFileValidateResult implements Serializable {

		/** The Constant serialVersionUID. */
		private static final long serialVersionUID = 4978082778093629013L;

		/** The file identity. */
		String fileId;

		/** The merchant identity. */
		String merchantId;

		/** The settlement date. */
		Date settlementDate;

		/** The reconciliation file. */
		PaymentReconFile reconFile;

		/** The file ok. */
		boolean fileOk;

		/**
		 * Gets the file identity.
		 *
		 * @return the file identity
		 */
		public String getFileId() {
			return fileId;
		}

		/**
		 * Gets the merchant identity.
		 *
		 * @return the merchant identity
		 */
		public String getMerchantId() {
			return merchantId;
		}

		/**
		 * Gets the settlement date.
		 *
		 * @return the settlement date
		 */
		public Date getSettlementDate() {
			return settlementDate;
		}

		/**
		 * Checks if is file ok.
		 *
		 * @return true, if is file ok
		 */
		public boolean isFileOk() {
			return fileOk;
		}

		/**
		 * Sets the file identity.
		 *
		 * @param fileId the new file identity
		 */
		public void setFileId(String fileId) {
			this.fileId = fileId;
		}

		/**
		 * Sets the merchant identity.
		 *
		 * @param merchantId the new merchant identity
		 */
		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}

		/**
		 * Sets the settlement date.
		 *
		 * @param settlementDate the new settlement date
		 */
		public void setSettlementDate(Date settlementDate) {
			this.settlementDate = settlementDate;
		}

		/**
		 * Sets the file ok.
		 *
		 * @param fileOk the new file ok
		 */
		public void setFileOk(boolean fileOk) {
			this.fileOk = fileOk;
		}

		/**
		 * Gets the reconciliation file.
		 *
		 * @return the reconciliation file
		 */
		public PaymentReconFile getReconFile() {
			return reconFile;
		}

		/**
		 * Sets the reconciliation file.
		 *
		 * @param reconFile the new reconciliation file
		 */
		public void setReconFile(PaymentReconFile reconFile) {
			this.reconFile = reconFile;
		}

	}

	/**
	 * Gets the runtime properties.
	 *
	 * @return the runtime properties
	 */
	public Properties getRuntimeProperties() {
		return runtimeProperties;
	}

	/**
	 * Parses the FI related file name.
	 *
	 * @param fiFileName the FI file name
	 * @return the object[]
	 * @throws ParseException the parse exception
	 */
	public Object[] parseFiRelatedFileName(String fiFileName) throws ParseException {
		logger.logDebug("parseFiFileName:" + fiFileName);
		String[] testFormat = getAllFiFileRelatedFormat();
		Object[] returnValue = null;
		if (testFormat != null) {
			for (int i = 0; i < testFormat.length; i++) {
				if (isFilenameValid(testFormat[i].trim(), fiFileName)) {
					logger.logDebug("is in " + testFormat[i].trim() + " format");
					returnValue = new MessageFormat(testFormat[i].trim())
							.parse(fiFileName);
					break;
				}
			}
		}
		return returnValue;

	}

	/**
	 * Checks if is decrypted FI filename.
	 *
	 * @param fiFileName the FI file name
	 * @return true, if is decrypted FI filename
	 */
	private boolean isDecryptedFiFilename(String fiFileName) {
		boolean returnValue = false;
		String[] testFormat = this.getAllDecryptedFileFormatList();
		if (testFormat != null) {
			for (int i = 0; i < testFormat.length; i++) {
				if (isFilenameValid(testFormat[i], fiFileName)) {
					returnValue = true;
					break;
				}
			}
		}
		return returnValue;
	}

	/**
	 * Checks if is need2 import2 database.
	 *
	 * @param fiFileName the FI file name
	 * @return true, if is need2 import2 database
	 */
	private boolean isNeed2Import2DB(String fiFileName) {
		boolean returnValue = false;
		String[] testFormat = this.getAllFiFileFormatWillBeImportDB();
		if (testFormat != null) {
			for (int i = 0; i < testFormat.length; i++) {
				if (isFilenameValid(testFormat[i], fiFileName)) {
					returnValue = true;
					break;
				}
			}
		}
		return returnValue;
	}

	/**
	 * Checks if is FI related.
	 *
	 * @param fiFileName the FI file name
	 * @return true, if is FI related
	 */
	private boolean isFiRelated(String fiFileName) {
		boolean returnValue = false;
		String[] testFormat = this.getAllFiFileRelatedFormat();
		if (testFormat != null) {
			for (int i = 0; i < testFormat.length; i++) {
				if (isFilenameValid(testFormat[i], fiFileName)) {
					returnValue = true;
					break;
				}
			}
		}
		return returnValue;
	}

	/**
	 * Gets the payment reconciliation DAO.
	 *
	 * @return the payment reconciliation DAO
	 */
	protected IPaymentReconDAO getPaymentReconDAO() {
		return paymentReconDao;
	}

	/**
	 * Move file to error folder.
	 *
	 * @param file the file
	 * @param rootPath the root path
	 * @param errorDir the error directory
	 */
	protected void moveFileToErrorFolder(File file, String rootPath, String errorDir) {
		boolean isMoveSuccess = FileUtils.moveFile(
				file.getAbsolutePath(),
				FileUtils.getFileFullPath(rootPath,
						errorDir, file.getName(), true));
		if (isMoveSuccess) {
			logger.logInfo("File is moved successfully from "
					+ file.getAbsolutePath()
					+ " to "
					+ FileUtils.getFileFullPath(rootPath,
							errorDir, file.getName(), true));
		} else {
			logger.logWarn("Fail to move file : " + file.getAbsolutePath());
		}
	}
}
