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
package hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session;

import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import hk.gov.gcis.ss.common.utils.RestfulUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.transaction.UserTransaction;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulSender;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileSender;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranPK;
import hk.gov.gcis.rm.payment.types.IKeyServiceConstants;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDR;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDRSummaryFile;
import hk.gov.gcis.rm.reconciliation.payment.portal.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.portal.jpa.PrPsdrExpLog;
import hk.gov.gcis.rm.reconciliation.payment.portal.service.dao.IPSDRExporterDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IExportLogStatus;
import hk.gov.gcis.rm.reconciliation.payment.types.IExportStatus;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import hk.gov.gcis.rm.reconciliation.utils.JTAHelper;
import hk.gov.gcis.rm.reconciliation.utils.ScopesUtils;
import hk.gov.gcis.rm.reconciliation.utils.UUIDGenerator;

/**
 *  PSDR Exporter session bean.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.33  2015/01/29 08:07:09  lawman
 *  <br/>close filewriter properly
 *  <br/>
 *  <br/>Revision 1.32  2014/09/01 04:18:40  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.31  2014/02/27 09:05:26  kai
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.30  2014/02/21 04:44:12  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.29  2014/01/29 11:01:26  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.28  2013/09/06 06:53:37  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.27  2011/08/29 06:06:17  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.25.2.1  2007/09/13 08:29:13  stanley
 *  <br/>add PSDR_EXPORT_FLAG and PSDR_SENT_FLAG
 *  <br/>
 *  <br/>Revision 1.25  2007/02/15 10:26:46  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.24  2007/02/14 10:19:50  stanley
 *  <br/>remove weblogic cluster tag
 *  <br/>
 *  <br/>Revision 1.23  2006/12/27 07:30:09  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.22  2006/10/31 06:48:15  alexis
 *  <br/>Retrieve default maximum background reocvery day property from Payment module
 *  <br/>
 *  <br/>Revision 1.21  2006/10/26 07:01:14  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.20  2006/10/06 09:09:46  alexis
 *  <br/>Add table PR_APP_PROPERTIES, remove  PR_MERCHANT_PROPERTIES in portal
 *  <br/>
 *  <br/>Revision 1.19  2006/10/05 02:42:23  alexis
 *  <br/>Use merchant ID rather than application ID and branch code
 *  <br/>
 *  <br/>Revision 1.18  2006/08/01 08:19:08  alexis
 *  <br/>support SSL client authentication
 *  <br/>
 *  <br/>Revision 1.17  2006/07/31 04:42:42  alexis
 *  <br/>Add SSL client auth
 *  <br/>
 *  <br/>Revision 1.16  2006/07/25 03:37:51  stanley
 *  <br/>bug-fix: log message
 *  <br/>
 *  <br/>Revision 1.15  2006/07/19 11:40:33  alexis
 *  <br/>Revise package, use reconciliation util package
 *  <br/>
 *  <br/>Revision 1.14  2006/07/07 11:42:41  stanley
 *  <br/>add debug message
 *  <br/>
 *  <br/>Revision 1.13  2006/07/07 09:27:33  stanley
 *  <br/>remove duplicate error log
 *  <br/>
 *  <br/>Revision 1.12  2006/07/06 03:46:14  alexis
 *  <br/>Change error description
 *  <br/>
 *  <br/>Revision 1.11  2006/07/03 09:24:59  alexis
 *  <br/>Modify java comment
 *  <br/>
 *  <br/>Revision 1.10  2006/07/03 06:20:17  alexis
 *  <br/>Rename scopes to EGIS
 *  <br/>
 *  <br/>Revision 1.9  2006/07/03 06:09:22  alexis
 *  <br/>Rename scopes to EGIS
 *  <br/>
 *  <br/>Revision 1.8  2006/07/03 04:29:07  alexis
 *  <br/>Separate export and send psdr file to two proceses.
 *  <br/>
 *  <br/>Revision 1.7  2006/07/03 02:32:57  alexis
 *  <br/>Bug Fix
 *  <br/>
 *  <br/>Revision 1.6  2006/06/29 06:47:51  alexis
 *  <br/>Code revised
 *  <br/>
 *  <br/>Revision 1.5  2006/06/15 10:43:21  edmond
 *  <br/>Rename SCOPES to EGIS
 *  <br/>
 *  <br/>Revision 1.4  2006/06/09 08:09:20  alexis
 *  <br/>Revise payment recon source
 *  <br/>
 *  <br/>Revision 1.3  2006/06/09 08:02:51  alexis
 *  <br/>Revise payment recon source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 */
@Stateless(name="PSDRExporterSessionEJB")
@TransactionManagement( TransactionManagementType.BEAN )
@PermitAll
@RunAs("keyservice_readonly")
public class PSDRExporterSessionEJB extends EJBBase implements ILocalPSDRExporterSession, IPSDRExporterSession {

	private static final String EXPORT_FILE_EXT           = ".xml";
	private static final int    PSDR_RETRY_MOVE_SCAN_DAYS = 30;

	private Properties runtimeProperties;

  @Resource
	private UserTransaction utx;

  @Inject
	private IPSDRExporterDAO psdrExporterDao;

	private LargeFileSender largeFileSender     ;
	private LargeFileRestfulSender largeFileRestfulSender;
	private String wssAuthType                  ;
	private String wssUser                      ;
	private String friendlyKeyAlias             ;
	private String trustKeyAlias                ;
	private String senderAppID                  ;
	private String senderAppType                ;
	private String recipientAppID               ;
	private String recipientAppType             ;
	private String fileRootPath                 ;
	private String workingDir                   ;
	private String sentDir                      ;
	private String wsType                       ;
	private int    batchSize                    ;
	private int    defaultMaxRecoveryDay        ;

	private boolean psdrExportFlag = true;
	private boolean psdrSentFlag = true;

	/**
	 * Load the necessary properties used in PSDR export.
	 *
	 * @throws Exception Occurs when properties cannot be loaded.
	 */
  @PostConstruct
	private void pc() {
		try {
			runtimeProperties = getRuntimeProperties();

      psdrExporterDao.setRuntimeProperties(runtimeProperties);

			fileRootPath = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_FILE_ROOT_PATH_PROPERTY);
			workingDir = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_WORKING_DIR_PROPERTY);
			sentDir = runtimeProperties
					.getProperty(AppPropertyNames.PSDR_SENT_DIR_PROPERTY);
			batchSize = Integer.parseInt( runtimeProperties
					.getProperty(AppPropertyNames.BATCH_SIZE_PROPERTY));
			defaultMaxRecoveryDay = Integer.parseInt( runtimeProperties
					.getProperty( hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames.DEFAULT_MAX_BACKGROUND_RECOVERY_DAY_PROPERTY, "1" )
			);
			logInfo( "DEFAULT_MAX_BACKGROUND_RECOVERY_DAY [" + defaultMaxRecoveryDay + "]");
			wsType = runtimeProperties
					.getProperty(AppPropertyNames.PAYMENT_WS_TYPE, "SOAP");

			psdrExportFlag = runtimeProperties.getProperty(AppPropertyNames.PSDR_EXPORT_FLAG_PROPERTY, "true").equalsIgnoreCase("true");
      psdrSentFlag = runtimeProperties.getProperty(AppPropertyNames.PSDR_SENT_FLAG_PROPERTY, "true").equalsIgnoreCase("true");

		} catch (RuntimeException ex) {
			logError("Runtime exception raised in pc", ex);
			throw ex;
		} catch (Exception ex) {
			logError("General exception raised in pc", ex);
      throw new RuntimeException(ex);
		}
	}

	/**
	 * Export psdr summary file.
	 * <p>
	 * <ol>
	 * <li>Extract psdr records from Portal System and export to file.</li>
	 * </ol>
	 * <p>
	 *
	 * @throws Exception Occurs when fails to export psdr summary file.
	 */
	public void exportPSDR() throws Exception {

		if (!psdrExportFlag) {
			logInfo("Export PSDR process skipped");
			return;
		}
		//INITIATED -> EXPORTED
		List<String[]>       failToExportApplicationList     = new ArrayList<String[]> ();
		List<Object[]>       reconActiveApplicationList      = new ArrayList<Object[]>();
		Object[]   reconActiveApplication          = null;
		String     currentAppID 	               = null;
		String     currentBranchCode               = null;

			reconActiveApplicationList  =  psdrExporterDao.getReconActiveApplicationList();

			if ( reconActiveApplicationList != null ) {

				for ( int i=0; i<reconActiveApplicationList.size(); i++ ) {
					try {

						reconActiveApplication     =  (Object[]) reconActiveApplicationList.get(i);
						currentAppID               =  (String)reconActiveApplication[0];
						currentBranchCode          =  (String)reconActiveApplication[1];

						logInfo("Exporting psdr file for " +
							" application [" + currentAppID + "-" + currentBranchCode + "] "
						);

						//Start the exporting process
						String batchID = "";
						String filename = "";
						List <PSDR>  psdr = new ArrayList<PSDR> ();
						PSDRSummaryFile psdrSummaryFile = null;
						PrPsdrExpLog exportLog = null;

						psdr = psdrExporterDao.getPSDRExportList(
								currentAppID,
								currentBranchCode,
								batchSize,
								defaultMaxRecoveryDay
						);

						while (psdr != null && psdr.size() > 0) {

							try {
								JTAHelper.beginTransaction(utx);

								//Generate batch ID for psdr file
								batchID = generateBatchID();

								//Create PSDR export log record, mark status as INITIATED
								exportLog = new PrPsdrExpLog();
								exportLog.setBatchId(batchID);
								exportLog.setStartDt(new Date());
								exportLog.setStatus(IExportLogStatus.INITIATED);
								psdrExporterDao.createExportLog(exportLog);

								JTAHelper.commitTransaction(utx);

								logInfo("Success to init psdr export process : "
										+ batchID);

							} catch (Exception ex) {
								logError("Fail to init psdr export process : "
										+ batchID, ex);
								throw ex;
							}

							try {
								JTAHelper.beginTransaction(utx);

								psdrSummaryFile = new PSDRSummaryFile();

								//Create batch ID
								psdrSummaryFile.setBatchID(batchID);

								//Create file name (using batch ID as the file name)
								filename = FileUtils.getFileFullPath(fileRootPath,
										workingDir, batchID + EXPORT_FILE_EXT);
								psdrSummaryFile.setFileName(batchID
										+ EXPORT_FILE_EXT);
								psdrSummaryFile.setRecordCount(psdr.size());
								psdrSummaryFile.setExportDt(new Date().toInstant());

								//Export psdr to file
								psdrSummaryFile.setPSDR(psdr);

                                String xmlStr = RestfulUtils.toXml(psdrSummaryFile, PSDRSummaryFile.class);
                                Files.writeString(Path.of(filename), xmlStr);

								//Update psdr export log record, mark status as EXPORTED
								exportLog.setFileName(filename);
								exportLog.setRecordCount(psdrSummaryFile.getRecordCount());
								exportLog.setStatus(IExportLogStatus.EXPORTED);
								psdrExporterDao.updateExportLog(exportLog);

								//Update payment record, mark status as EXPORTED
								psdrExporterDao.updateExportStatusByBatch(
										getPayTranIds (psdr), psdrSummaryFile
												.getBatchID(),
										IExportStatus.EXPORTED);

								logInfo("Success to export psdr records : "
										+ psdrSummaryFile.getFileName());

								JTAHelper.commitTransaction(utx);

							} catch (Exception ex) {

								JTAHelper.rollbackTransaction(utx);

								try {
									JTAHelper.beginTransaction(utx);

									//Update export log record, mark status as ABORTED
									psdrExporterDao.updateExportLogStatus(
											psdrSummaryFile.getBatchID(),
											IExportLogStatus.ABORTED);

									JTAHelper.commitTransaction(utx);

									logInfo("Fail to export psdr records : "
											+ psdrSummaryFile.getFileName(), ex);

								} catch (Exception ex2) {

									JTAHelper.rollbackTransaction(utx);

									logError("Fail to update export log status to ABORTED : "
											+ psdrSummaryFile.getFileName(), ex2);
								}

								//Delete not exported summary file
								boolean isDeleted = new File(filename).delete();

								if (isDeleted) {
									logInfo("File : " + filename + " is deleted.");
								} else {
									logWarn("Fail to delete file : " + filename);
								}

								throw ex;
							}

							psdr = psdrExporterDao.getPSDRExportList(
									currentAppID,
									currentBranchCode,
									batchSize,
									defaultMaxRecoveryDay
							);
						}

					} catch (Exception ex) {
						logError("Fail to export psdr file for application [" + currentAppID + "-" + currentBranchCode + "]", ex);
						failToExportApplicationList.add( new String[] {currentAppID, currentBranchCode} );
						continue;
					}
				}
			}

			if (!failToExportApplicationList.isEmpty()) {
				throw new Exception(
						"Fail to export psdr file for application(s) "
								+ formatFailToExportApplicationList (failToExportApplicationList)
								+ ". Export process is terminated for these application(s). Please consult the error log for details.");
			}

			logInfo("Export PSDR process done");
	}

	/**
	 * Sent psdr file to EGIS messaging system.
	 * <p>
	 * <ol>
	 * <li>Sent psdr file(s) to EGIS messaging system.</li>
	 * </ol>
	 * <p>
	 *
	 * @throws Exception Occurs when fails to send psdr summary file.
	 */
	public void sendPSDR() throws Exception {

		if (!psdrSentFlag) {
			logInfo("Sent PSDR process skipped");
			return;
		}
		//EXPORTED -> SENT
			//Retrieve psdr summary files with export log status marked as EXPORTED
			List <String> psdrFilenames = psdrExporterDao
					.getPSDRFilenameByExportStatus(IExportLogStatus.EXPORTED);

			if (psdrFilenames.size() == 0)
				logInfo("No psdr file is required to sent");

			List<String> failToSendPsdrFilenameList = new ArrayList<>();
			List<String> fileToMovePsdrFilenameList = new ArrayList<>();

			//Sent/resent those psdr summary files to EGIS
			for (int i = 0; i < psdrFilenames.size(); i++) {
				String psdrFilename =  psdrFilenames.get(i);
				logInfo("Prepare to sent psdr file to EGIS : " + psdrFilename);

				File psdrFile = new File(psdrFilename);
				if (psdrFile.exists()) {
                    try {
                        String psdrFileContent = Files.readString(psdrFile.toPath());
                        PSDRSummaryFile psdrSummaryFile = RestfulUtils.xmlToJaxbObj(psdrFileContent, PSDRSummaryFile.class);
						if (psdrSummaryFile.getRecordCount() == 0) {
							logInfo("File does not contains psdr records : " + psdrFilename);
							continue;
						}

						PSDR psdr = psdrSummaryFile.getPSDR().get(0);
						String currentAppID             = psdr.getApplicationID();
						String currentBranchCode        = psdr.getBranchCode();

						wssAuthType      =  psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.WS_AUTH_TYPE_PROPERTY );
						wssUser 	     =	psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.WS_WSS_USER_PROPERTY );
						friendlyKeyAlias = 	psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.FRIENDLY_KEY_ALIAS_PROPERTY );
						trustKeyAlias    =  psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.TRUST_KEY_ALIAS_PROPERTY );
						senderAppID      =  psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_SENDER_APP_ID_PROPERTY );
						senderAppType 	 =	psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_SENDER_APP_TYPE_PROPERTY );
						recipientAppID 	 = 	psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_RECIPIENT_APP_ID_PROPERTY );
						recipientAppType =  psdrExporterDao.getApplicationProperties ( currentAppID, currentBranchCode, AppPropertyNames.PSDR_SCOPES_RECIPIENT_APP_TYPE_PROPERTY );

						logInfo("wssAuthType [" + wssAuthType + "]"
							+ " wssUser [" + wssUser + "]"
							+ " friendlyKeyAlias [" + friendlyKeyAlias + "]"
							+ " trustKeyAlias [" + trustKeyAlias + "]"
							+ " senderAppID [" + senderAppID + "]"
							+ " senderAppType [" + senderAppType + "]"
							+ " recipientAppID [" + recipientAppID + "]"
							+ " recipientAppType [" + recipientAppType + "]");
						
						String messageGroupID;
						
						if (wsType.equalsIgnoreCase("REST")) {
							largeFileRestfulSender = ScopesUtils.getLargeFileRestfulSender(
									wssAuthType, wssUser,
									IKeyServiceConstants.PASSWORD_USAGE_TYPE,
									friendlyKeyAlias, trustKeyAlias, runtimeProperties);
							
							messageGroupID = ScopesUtils.sendFileToScopesViaRest(
									psdrFilename, senderAppID, senderAppType,
									recipientAppID, recipientAppType,
									largeFileRestfulSender);
						} else {
							largeFileSender = ScopesUtils.getLargeFileSender(
									wssAuthType, wssUser,
									IKeyServiceConstants.PASSWORD_USAGE_TYPE,
									friendlyKeyAlias, trustKeyAlias, runtimeProperties);

							messageGroupID = ScopesUtils.sendFileToScopes(
									psdrFilename, senderAppID, senderAppType,
									recipientAppID, recipientAppType,
									largeFileSender);
						}

						logInfo("File is sent to EGIS successfully with group id ["
								+ messageGroupID + "] : " + psdrFilename);

						JTAHelper.beginTransaction(utx);

						//Update PSDR export log record
						psdrExporterDao.updateExportLogStatus(psdrSummaryFile
								.getBatchID(), messageGroupID,
								IExportLogStatus.SENT);

						JTAHelper.commitTransaction(utx);

						//Move to SENT dir, indicating the file is sent successfully
						boolean isMoved = FileUtils.moveFile(psdrFilename,
								FileUtils.getFileFullPath(fileRootPath,
										sentDir, psdrFile.getName(), true));
						if (isMoved) {
							logInfo("File is moved successfully from "
									+ psdrFilename
									+ " to "
									+ FileUtils.getFileFullPath(fileRootPath,
											sentDir, psdrFile.getName(), true));
						} else {
							logWarn("Fail to move file : " + psdrFilename);
						}

					} catch (Exception ex) {
						logError("Fail to sent psdr file ["
								+ psdrFile.getName() + "] to EGIS ", ex);
						failToSendPsdrFilenameList.add(psdrFile.getName());
						JTAHelper.rollbackTransaction(utx);
						continue; //try sending next file

					} //end try-catch

				} // end if

			} // end for

			//Move sent psdr files to SENT directory if fail to move these files in previous rounds
			//(only files not earlier than 30 days are processed)
			psdrFilenames = psdrExporterDao.getPSDRFilenameByExportStatus(
					IExportLogStatus.SENT, PSDR_RETRY_MOVE_SCAN_DAYS);

			for (int j = 0; j < psdrFilenames.size(); j++) {

				String psdrFilename = (String) psdrFilenames.get(j);
				File psdrFile = new File(psdrFilename);

				if (psdrFile.exists()) {
					logInfo("Prepare to move psdr file : " + psdrFilename);

					//Move to SENT dir
					boolean isMoved = FileUtils.moveFile(psdrFilename,
							FileUtils.getFileFullPath(fileRootPath, sentDir,
									psdrFile.getName(), true));
					if (isMoved) {
						logInfo("File is moved successfully from "
								+ psdrFilename
								+ " to "
								+ FileUtils.getFileFullPath(fileRootPath,
										sentDir, psdrFile.getName(), true));
					} else {
						logWarn("Fail to move file : " + psdrFilename);
						fileToMovePsdrFilenameList.add(psdrFile.getName());
					}
				}

			} // end for

			String errorMessage = "";
			if (!failToSendPsdrFilenameList.isEmpty() || !fileToMovePsdrFilenameList.isEmpty()) {

				if (!failToSendPsdrFilenameList.isEmpty()) {
					errorMessage += "Fail to sent psdr file(s) "
							+ failToSendPsdrFilenameList + " to EGIS. ";
				}

				if (!fileToMovePsdrFilenameList.isEmpty()) {
					errorMessage += "Fail to move psdr file(s) "
							+ fileToMovePsdrFilenameList + " to " + sentDir + " directory.";
				}
				errorMessage += "Please consult the error log for details.";

				throw new Exception(errorMessage);
			}

			logInfo("Sent PSDR process done");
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

	private String generateBatchID() throws Exception {

		return UUIDGenerator.getNext( runtimeProperties );
	}

	private PayTranPK[] getPayTranIds(List<PSDR> psdrList) {
		List<PayTranPK> payTranIdList = new ArrayList<PayTranPK>();
		for (int i = 0; i < psdrList.size(); i++) {
			PSDR psdr    = psdrList.get(i);
			PayTranPK id =  new PayTranPK(psdr.getTransactionID(), Long.valueOf(psdr.getAttemptNo()).intValue());
			payTranIdList.add(id);
		}
    return (PayTranPK[]) payTranIdList.toArray(new PayTranPK[0]);
	}

	private String formatFailToExportApplicationList (List<String[]> failToExportApplicationList) {

		if ( failToExportApplicationList == null || failToExportApplicationList.isEmpty() ) return "[ ]";

		StringBuffer tmpString = new StringBuffer();

		String[] reconActiveApplicationList        = null;
		String   currentAppID 	                   = null;
		String   currentBranchCode                 = null;

		tmpString.append('[');

		for (int i=0; i<failToExportApplicationList.size(); i++) {
			reconActiveApplicationList = failToExportApplicationList.get(i);
			currentAppID               = reconActiveApplicationList[0];
		    currentBranchCode          = reconActiveApplicationList[1];


		    tmpString
		    	.append(currentAppID)
		    	.append('-').append(currentBranchCode);

		    if (i != failToExportApplicationList.size()-1)
		    	tmpString.append(',').append(' ');
		}
		tmpString.append(']');

		return tmpString.toString();
	}

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/portal/paymentrecon_portal_app.properties";
}
