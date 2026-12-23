/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session;

import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import hk.gov.gcis.ss.common.utils.RestfulUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.transaction.UserTransaction;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.ReceiverConstants;
import hk.gov.gcis.rm.payment.types.IKeyServiceConstants;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDR;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDRSummaryFile;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdrImpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPSDRDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IImportLogStatus;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconStatus;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import hk.gov.gcis.rm.reconciliation.utils.JTAHelper;
import hk.gov.gcis.rm.reconciliation.utils.ScopesUtils;

/**
 *
 * PSDR Importer session bean.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.32  2017/05/08 08:36:49  marcus
 * <br/>For mobile payment, add channel type and sub type in the psdr
 * <br/>
 * <br/>Revision 1.31.2.1  2017/05/05 09:31:51  marcus
 * <br/>add channel type and sub type
 * <br/>
 * <br/>Revision 1.31  2014/09/01 04:25:04  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.30  2014/02/27 09:12:25  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.29  2014/02/21 09:45:55  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.28  2014/02/07 08:45:56  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.27  2013/09/06 06:46:42  marcus
 * <br/>remove max-beans-in-free-pool for performance issue
 * <br/>
 * <br/>Revision 1.26  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.24.2.1  2007/09/13 08:31:43  stanley
 * <br/>add PSDR_IMPORT_FLAG and PSDR_DOWNLOAD_FLAG
 * <br/>
 * <br/>Revision 1.24  2007/02/15 10:26:07  stanley
 * <br/>set clusterable to false
 * <br/>
 * <br/>Revision 1.23  2007/02/15 04:04:38  stanley
 * <br/>remove weblogic.cluster xdoclet tag
 * <br/>
 * <br/>Revision 1.22  2006/12/27 07:29:41  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.21  2006/10/26 07:00:07  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.20  2006/10/10 10:14:27  alexis
 * <br/>revise file acknowledgement logic
 * <br/>
 * <br/>Revision 1.19  2006/10/09 10:49:34  stanley
 * <br/>1) enhance load and ack logic
 * <br/>
 * <br/>Revision 1.18  2006/10/06 09:07:36  alexis
 * <br/>Add table PR_APP_PROPERTIES
 * <br/>
 * <br/>Revision 1.17  2006/10/05 02:39:10  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.16  2006/08/01 08:18:04  alexis
 * <br/>support SSL client authentication
 * <br/>
 * <br/>Revision 1.15  2006/07/31 04:42:13  alexis
 * <br/>Add SSL client auth
 * <br/>
 * <br/>Revision 1.14  2006/07/25 03:39:35  stanley
 * <br/>bug-fix: log message format
 * <br/>
 * <br/>Revision 1.13  2006/07/19 11:38:40  alexis
 * <br/>Revise package, use reconciliation util package
 * <br/>
 * <br/>Revision 1.12  2006/07/13 11:04:23  stanley
 * <br/>reset missing reconciliation fields
 * <br/>
 * <br/>Revision 1.11  2006/07/07 11:42:08  stanley
 * <br/>add debug message
 * <br/>
 * <br/>Revision 1.10  2006/07/05 10:47:50  stanley
 * <br/>fix: throw exception if any exception found on the entire import process
 * <br/>
 * <br/>Revision 1.9  2006/07/03 12:17:08  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.8  2006/07/03 02:32:32  alexis
 * <br/>Bug Fix
 * <br/>
 * <br/>Revision 1.7  2006/06/28 04:14:32  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/06/27 12:53:08  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.5  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.4  2006/06/09 08:00:32  alexis
 * <br/>Add X509 wss auth type
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:29  alexis
 * <br/>Revise Payment Recon Source
 * <br/> <br/> <br/>
 * </p>
 * <br>
 * <br>
 *
 * @version $Revision$<br>
 *          <br>
 *          <br>
 */
@Stateless(name="PSDRImporterSessionEJB")
@TransactionManagement( TransactionManagementType.BEAN )
@PermitAll
@RunAs("keyservice_readonly")
public class PSDRImporterSessionEJB extends EJBBase implements ILocalPSDRImporterSession, IPSDRImporterSession {

	private Properties runtimeProperties		;

  @Resource
	private UserTransaction utx					;

  @Inject
	private IPSDRDAO psdrDao					;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

	private LargeFileReceiver largeFileReceiver ;
	private LargeFileRestfulReceiver largeFileRestfulReceiver;
	private String wssAuthType					;
	private String wssUser						;
	private String friendlyKeyAlias				;
	private String trustKeyAlias				;
	private String senderAppID					;
	private String senderAppType				;
	private String recipientAppID				;
	private String recipientAppType				;
	private String fileRootPath					;
	private String workingDir					;
	private String importDir					;
	private String errorDir						;
	private String wsType                       ;

	private boolean psdrDownloadFlag = true;
	private boolean psdrImportFlag = true;

	/**
	 * Load the necessary properties used in PSDR import.
	 */
  @PostConstruct
	private void pc() {
		try {
			runtimeProperties = getRuntimeProperties();

      psdrDao.setRuntimeProperties(runtimeProperties);

			fileRootPath = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_FILE_ROOT_PATH_PROPERTY);
			workingDir = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_WORKING_DIR_PROPERTY);
			importDir = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_IMPORTED_DIR_PROPERTY);
			errorDir = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_ERROR_DIR_PROPERTY);
			wsType = runtimeProperties
					.getProperty(AppPropertyNames.PAYMENT_WS_TYPE, "SOAP");

			psdrDownloadFlag = runtimeProperties.getProperty(AppPropertyNames.PSDR_DOWNLOAD_FLAG_PROPERTY, "true").equalsIgnoreCase("true");
      psdrImportFlag = runtimeProperties.getProperty(AppPropertyNames.PSDR_IMPORT_FLAG_PROPERTY, "true").equalsIgnoreCase("true");

		} catch (RuntimeException ex) {
			logError("Runtime exception raised in pc", ex);
			throw ex;
		} catch (Exception ex) {
      logError("General exception raised in pc", ex);
      throw new RuntimeException(ex);
		}
	}

	/**
	 * Download and import psdr file to Departmental System.
	 * <p>
	 * <ol>
	 * <li>Read and process the psdr file(s) left in the working directory.</li>
	 * <li>Start to download psdr file(s) from EGIS message system.</li>
	 * <li>Send acknowledgement to EGIS message system to indicate that the
	 * file is received.</li>
	 * <li>Process this psdr and import to Departmental System.</li>
	 * </ol>
	 * <p>
	 *
	 * @throws EJBException Occurs when fails to download or import psdr file.
	 */
	public void importPSDR() throws Exception {
		// DOWNLOADED -> IMPORTED -> ACKED (when scopes is up)
		// DOWNLOADED -> IMPORTED (when scopes is down; no message group id to
		// ack scopes)
		List<String[]>       failToImportApplicationList     = new ArrayList<String[]>();
		List<Object[]>       reconActiveApplicationList      = new ArrayList<Object[]>();
		Object[]   reconActiveApplication          = null;
		String     currentAppID 	               = null;
		String     currentBranchCode               = null;

			// Process manual transport of psdr in the working folder. (when
			// scopes messaging services is down)
			logInfo("Process psdr files in folder :"
					+ FileUtils.getFileFullPath(fileRootPath, workingDir, ""));

			readFromWorkingDirectory(null);

			if (psdrDownloadFlag) {

			reconActiveApplicationList  =  psdrDao.getReconActiveApplicationList();

			if ( reconActiveApplicationList != null ) {

				for ( int i=0; i<reconActiveApplicationList.size(); i++ ) {
					try {
						reconActiveApplication     =  (Object[]) reconActiveApplicationList.get(i);
						currentAppID               =  (String)reconActiveApplication[0];
						currentBranchCode          =  (String)reconActiveApplication[1];

						logInfo("Importing psdr file for " +
							" application  [" + currentAppID + "-" + currentBranchCode +"] "
						);

						wssAuthType      =  psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.WS_AUTH_TYPE_PROPERTY );
						wssUser 	     =	psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.WS_WSS_USER_PROPERTY );
						friendlyKeyAlias = 	psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.FRIENDLY_KEY_ALIAS_PROPERTY );
						trustKeyAlias    =  psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.TRUST_KEY_ALIAS_PROPERTY );
						senderAppID      =  psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_SENDER_APP_ID_PROPERTY );
						senderAppType 	 =	psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_SENDER_APP_TYPE_PROPERTY );
						recipientAppID 	 = 	psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_RECIPIENT_APP_ID_PROPERTY );
						recipientAppType =  psdrDao.getApplicationProperties( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_RECIPIENT_APP_TYPE_PROPERTY );

						// Start the importing process
						Map<?,?> downloadResultMap = null;

						logInfo("wssAuthType [" + wssAuthType + "]"
							+ " wssUser [" + wssUser + "]"
							+ " friendlyKeyAlias [" + friendlyKeyAlias + "]"
							+ " trustKeyAlias [" + trustKeyAlias + "]"
							+ " senderAppID [" + senderAppID + "]"
							+ " senderAppType [" + senderAppType + "]"
							+ " recipientAppID [" + recipientAppID + "]"
							+ " recipientAppType [" + recipientAppType + "]");

						if (wsType.equalsIgnoreCase("REST")) {
							largeFileRestfulReceiver = ScopesUtils.getLargeFileRestfulReceiver(
									wssAuthType, wssUser, IKeyServiceConstants.PASSWORD_USAGE_TYPE,
									friendlyKeyAlias, trustKeyAlias, runtimeProperties);
						} else {
							largeFileReceiver = ScopesUtils.getLargeFileReceiver(
									wssAuthType, wssUser, IKeyServiceConstants.PASSWORD_USAGE_TYPE,
									friendlyKeyAlias, trustKeyAlias, runtimeProperties);
						}

						while (true) {
							
							if (wsType.equalsIgnoreCase("REST")) {
								downloadResultMap = ScopesUtils.downloadFileFromScopesViaRest(
										FileUtils.getFileFullPath(fileRootPath,
												workingDir, ""), senderAppType,
										recipientAppID, recipientAppType,
										largeFileRestfulReceiver);
							} else {
								downloadResultMap = ScopesUtils.downloadFileFromScopes(
										FileUtils.getFileFullPath(fileRootPath,
												workingDir, ""), senderAppType,
										recipientAppID, recipientAppType,
										largeFileReceiver);
							}

							if (downloadResultMap == null)
								break;

							logDebug("Download result map : " + downloadResultMap);

							String messageGroupID = (String) downloadResultMap
									.get(ReceiverConstants.MESSAGE_GROUP_ID);
							logInfo( "File is downloaded from EGIS successfully with group id [" + messageGroupID + "]");

							readFromWorkingDirectory(messageGroupID);

						}

					} catch (Exception ex) {
						logError("Fail to import psdr file for application [" + currentAppID + "-" + currentBranchCode + "]", ex);
						failToImportApplicationList.add( new String[] {currentAppID, currentBranchCode} );
						continue;
					}
				}
			}
			} // end psdrDownloadFlag

			if (!failToImportApplicationList.isEmpty()) {
				throw new Exception(
						"Fail to import psdr file for application(s) "
								+ formatFailToImportApplicationList (failToImportApplicationList)
								+ ". Import process is terminated for these application(s). Please consult the error log for details.");
			}
	}

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  @Override
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }

	private void readFromWorkingDirectory(String messageGroupID)
			throws Exception {

		// Process and import the file
		File workingDirs = new File(FileUtils.getFileFullPath(fileRootPath,
				workingDir, ""));
		File[] workingFiles = workingDirs.listFiles();
		File workingFile = null;

		if (workingFiles != null) {
			for (int i = 0; i < workingFiles.length; i++) {
				workingFile = workingFiles[i];
				logInfo("Start processing psdr file : " + workingFile.getName());

				loadAndAcknowledgeFile(workingFile, messageGroupID);
			}
		}
	}


	private void loadAndAcknowledgeFile(File workingFile, String messageGroupID)
			throws Exception {

		String batchID = null;
		try {

			if (psdrImportFlag) {

			// load psdr file to db
			batchID = loadFile(workingFile, messageGroupID);
			logInfo("Load psdr file into database successfully : "
					+ workingFile.getName());

			// move file to imported dir
			boolean isMoved = FileUtils.moveFile(workingFile.getAbsolutePath(),
					FileUtils.getFileFullPath(fileRootPath, importDir,
							workingFile.getName(), true));

			if (isMoved) {
				logInfo("File is moved successfully from "
						+ workingFile.getAbsolutePath()
						+ " to "
						+ FileUtils.getFileFullPath(fileRootPath, importDir,
								workingFile.getName(), true));
			} else {
				logWarn("Fail to move file : " + workingFile.getAbsolutePath());
			}

			} // end psdrImportFlag

		} catch (Exception ex) {

			logError("Fail to load and acknowledge file : "
					+ workingFile.getName(), ex);

			// move file to error
			boolean isMoved = FileUtils.moveFile(workingFile.getAbsolutePath(),
					FileUtils.getFileFullPath(fileRootPath, errorDir,
							workingFile.getName(), true));
			if (isMoved) {
				logInfo("File is moved successfully from "
						+ workingFile.getAbsolutePath()
						+ " to "
						+ FileUtils.getFileFullPath(fileRootPath, errorDir,
								workingFile.getName(), true));
			} else {
				logWarn("Fail to move file : " + workingFile.getAbsolutePath());
			}

			throw ex;

		}  finally {

			if (psdrDownloadFlag) {

			try {

				acknowledgeFile(workingFile, batchID, messageGroupID);
				logInfo("Psdr file is successfully acknowledged : "
						+ workingFile.getName());

			} catch (Exception ex) {

				//move import file to error if fail to acknowledge scopes
				String importFileFullPath = FileUtils.getFileFullPath( fileRootPath, importDir, workingFile.getName(), true );
				File importFile           = new File(importFileFullPath);
				if ( importFile.exists() ) { //move to error if the file exists in import dir
					boolean isMoved = FileUtils.moveFile (
						importFileFullPath,
						FileUtils.getFileFullPath( fileRootPath, errorDir,  workingFile.getName(), true )
					);

					if (isMoved) {
						logInfo ("File is moved successfully from " + FileUtils.getFileFullPath( fileRootPath, importDir, workingFile.getName(), true ) +
							" to " +  FileUtils.getFileFullPath( fileRootPath, errorDir, workingFile.getName(), true ) );
					} else {
						logWarn ("Fail to move file : " + FileUtils.getFileFullPath( fileRootPath, importDir, workingFile.getName(), true ) );
					}
				}
				logError("Fail to acknowledge file : " + workingFile.getName(), ex);

				throw ex;
			}
			} // psdrDownloadFlag
		}
	}

	private String loadFile(File workingFile, String messageGroupID)
			throws Exception {

		try {
			JTAHelper.beginTransaction(utx);

			// Validate psdr file
			PSDRSummaryFile psdrFile = null;

			try {
				psdrFile = validateFile(workingFile.getAbsolutePath());
				logInfo("Validate psdr file successfully : "
						+ workingFile.getName());
			} catch (Exception ex) {
				logError("Fail to validate psdr file : "
						+ workingFile.getName(), ex);
				throw new Exception(ex);
			}

			// Create/update psdr import log, mark status as DOWNLOADED
			try {
				createOrUpdatePSDRImportLog(psdrFile.getBatchID(), workingFile
						.getAbsolutePath(), messageGroupID);
				logInfo("Psdr import log is created/updated successfully : "
						+ workingFile.getName());
			} catch (Exception ex) {
				logError("Fail to create/update psdr import log : "
						+ workingFile.getName(), ex);
				throw new Exception(ex);
			}

			try {
				createOrUpdatePSDR(psdrFile);
				logInfo("Psdr record is created/updated successfully : "
						+ workingFile.getName());

			} catch (Exception ex) {
				logError("Fail to create/update psdr record : "
						+ workingFile.getName(), ex);
				throw new Exception(ex);
			}
			JTAHelper.commitTransaction(utx);

			return psdrFile.getBatchID();

		} catch (Exception ex) {
			logError("Fail to load psdr file " + workingFile.getName(), ex);
			JTAHelper.rollbackTransaction(utx);
			throw ex;
		}

	}

	private void acknowledgeFile(File workingFile, String batchID,
			String messageGroupID) throws Exception {
		try {

			if (messageGroupID != null) {

				JTAHelper.beginTransaction(utx);

				// get import log status
				//String importLogStatus = psdrDao
				//		.getPSDRImportLogStatusByBatchID(batchID);

				//Send ack to scopes
				if (wsType.equalsIgnoreCase("REST")) {
					ScopesUtils.sendAckToScopesViaRest(messageGroupID, recipientAppID,
							recipientAppType, largeFileRestfulReceiver);
				} else {
					ScopesUtils.sendAckToScopes(messageGroupID, recipientAppID,
							recipientAppType, largeFileReceiver);
				}
				logInfo("Ack sent to EGIS successfully with group id ["
						+ messageGroupID + "] : " + workingFile.getName());

				logInfo("Mark PSDR import log status to [" + IImportLogStatus.ACKED
					+ "] batchID [" + batchID + "]");
				psdrDao.updatePSDRImportLogStatus(batchID,
						IImportLogStatus.ACKED);

				JTAHelper.commitTransaction(utx);
			}
		} catch (Exception ex) {
			logError("Fail to acknowledge psdr file ", ex);
			JTAHelper.rollbackTransaction(utx);
			throw ex;
		}
	}

	private PSDRSummaryFile validateFile(String downloadFilePath)throws Exception {
		String errorMessage = null;

		PSDRSummaryFile psdrSummaryFile = null;
		File downloadFile = new File(downloadFilePath);

        try {
            String fileContentStr = Files.readString(downloadFile.toPath());
            psdrSummaryFile = RestfulUtils.xmlToJaxbObj(fileContentStr, PSDRSummaryFile.class);
            
        } catch (Exception ex) {
			errorMessage = "Not a correct psdr file :" + downloadFile.getName();
			logError(errorMessage, ex);
			throw new Exception(ex);
		}

		return psdrSummaryFile;
	}

	private void createOrUpdatePSDRImportLog(String batchID,
			String workingFilePath, String messageGroupID) throws Exception {

		PrPsdrImpLog importLog = new PrPsdrImpLog();
		importLog.setBatchId(batchID);
		importLog.setStartDt(new Date());
		importLog.setFileName(workingFilePath);
		importLog.setMessageGroupId(messageGroupID);
		importLog.setStatus(IImportLogStatus.DOWNLOADED);
		logInfo("Mark PSDR import log status to [" + IImportLogStatus.DOWNLOADED
				+ "] batchID [" + batchID + "]");
		psdrDao.createOrUpdatePSDRImportLog(importLog);

	}

	private void createOrUpdatePSDR(PSDRSummaryFile psdrSummaryFile)
			throws Exception {

        List<PSDR> psdrs = psdrSummaryFile.getPSDR();

		if (psdrs != null) {
			for (PSDR psdr : psdrs) {
				PrPsdr psdrLog = new PrPsdr();

				psdrLog.setTranId(psdr.getTransactionID());
				psdrLog.setAttemptNo(Long.valueOf(psdr.getAttemptNo()).intValue());
				psdrLog.setAppId(psdr.getApplicationID());
				psdrLog.setAppBranchCode(psdr.getBranchCode());
				psdrLog.setAppRefId(psdr.getApplicationRefID());
				psdrLog.setPaymentId(psdr.getPaymentID());
				psdrLog.setCurrencyCode(psdr.getCurrencyCode());
				psdrLog.setMerchantId(psdr.getMerchantID());
				psdrLog.setPaymentMtdCode(psdr.getPaymentMethodCode());
				psdrLog.setChannelType(psdr.getChannelType());
				psdrLog.setSubType(psdr.getSubType());
				psdrLog.setFiCode(psdr.getFiCode());
				psdrLog.setFiLinkKey(psdr.getFiLinkKey());
				psdrLog.setFiTraceKey(psdr.getFiTraceKey());
				psdrLog.setDrTranDt(Date.from(psdr.getTranDt()));
				psdrLog.setPaymentAmt(psdr.getPaymentAmount().intValue());
				psdrLog.setPaymentStatus(psdr.getPaymentStatus());
				psdrLog.setImportBatchId(psdrSummaryFile.getBatchID());
				psdrLog.setReconStatus(IReconStatus.PENDING);
				// Reset those reconciliation fields which cannot be retrieved from psdr file
				psdrLog.setReconFiFileId( null );
				psdrLog.setFiTranDt( null );
				psdrLog.setSettlementDate( null );
				psdrLog.setDeptBusDate( null );
				psdrLog.setPaymentCreditDate( null );

				psdrDao.createOrUpdatePSDR(psdrLog);

			}
		logInfo("Mark PSDR import log status to [" + IImportLogStatus.IMPORTED
				+ "] batchID [" + psdrSummaryFile.getBatchID() + "]");
			psdrDao.updatePSDRImportLogStatusRecordCount(psdrSummaryFile.getBatchID(), IImportLogStatus.IMPORTED, psdrs.size());
		}
	}

	private String formatFailToImportApplicationList (List<String[]> failToImportApplicationList) {

		if ( failToImportApplicationList == null || failToImportApplicationList.isEmpty() ) return "[ ]";

		StringBuffer tmpString = new StringBuffer();

		String[] reconActiveApplicationList        = null;
		String   currentAppID 	                   = null;
		String   currentBranchCode                 = null;

		tmpString.append('[');

		for (int i=0; i<failToImportApplicationList.size(); i++) {
			reconActiveApplicationList = failToImportApplicationList.get(i);
			currentAppID               = reconActiveApplicationList[0];
		    currentBranchCode          = reconActiveApplicationList[1];

		    tmpString
		    	.append(currentAppID)
		    	.append('-').append(currentBranchCode);

		    if (i != failToImportApplicationList.size()-1)
		    	tmpString.append(',').append(' ');
		}
		tmpString.append(']');

		return tmpString.toString();
	}


}
