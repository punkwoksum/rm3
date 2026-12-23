/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.PaymentSessionBeanBase;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranPK;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranSummary;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.Psdr;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.IBackgroundRecoveryDAO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.Queue;
import jakarta.persistence.EntityManager;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IScheduler;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentAuthTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;

/**
 * Perform background recovery business logic.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.30  2017/08/22 08:16:50  marcus
 * <br/>store can_retry and reject_reason into pa_pos_pay_tran
 * <br/>
 * <br/>Revision 1.29  2017/06/13 09:21:27  marcus
 * <br/>change method to find min attemptNo
 * <br/>
 * <br/>Revision 1.27.2.4  2017/06/13 03:38:42  marcus
 * <br/>change method to find min attemptNo
 * <br/>
 * <br/>Revision 1.27.2.3  2017/06/09 03:20:34  marcus
 * <br/>sort the result at client side
 * <br/>
 * <br/>Revision 1.27.2.2  2017/06/08 08:40:01  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>Revision 1.27.2.1  2017/04/28 09:28:28  marcus
 * <br/>add selectedChannelType and selectedSubType
 * <br/>
 * <br/>Revision 1.27  2016/05/04 07:52:05  marcus
 * <br/>set batchSize default value to 500, and max 1000
 * <br/>
 * <br/>Revision 1.26  2016/05/04 07:44:37  marcus
 * <br/>set batchSize default value to 500, and max 1000
 * <br/>
 * <br/>Revision 1.25  2016/04/20 07:48:32  marcus
 * <br/>split background recovery to batch
 * <br/>
 * <br/>Revision 1.24  2014/10/09 09:37:56  kai
 * <br/>Align JPA beans property names to that of old RM entity beans
 * <br/>
 * <br/>Revision 1.23  2014/04/03 03:47:14  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.22  2014/02/27 08:59:47  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.21  2014/02/06 10:24:31  kai
 * <br/>Modeling of derived identities changed to adhere to the JPA specification.
 * <br/>
 * <br/>Revision 1.20  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.19  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.18.2.2  2008/01/29 02:49:52  stanley
 * <br/>update payment status only it is final payment state
 * <br/>
 * <br/>Revision 1.18.2.1  2007/05/21 07:20:13  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.18  2006/12/27 07:26:26  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.17  2006/12/21 08:44:26  alexis
 * <br/>Supports multiple endpoints
 * <br/>
 * <br/>Revision 1.16  2006/11/06 03:31:08  stanley
 * <br/>check nullable psdrSign
 * <br/>
 * <br/>Revision 1.15  2006/10/26 06:54:26  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.14  2006/10/19 02:44:12  alexis
 * <br/>do not init QueueScheduler property at EJB creation
 * <br/>
 * <br/>Revision 1.13  2006/10/18 07:47:38  alexis
 * <br/>Bug fix:
 * <br/>Use hk.gov.gcis.rm.common.utils.XmlUtils.createDomDocument() to create namespace aware document.
 * <br/>Remove org.apache.axis.utils.XMLUtils.newDocument() method because it is not namespace aware
 * <br/>
 * <br/>Revision 1.12  2006/10/16 02:36:51  alexis
 * <br/>remove redundant  packages
 * <br/>
 * <br/>Revision 1.11  2006/08/07 10:56:23  stanley
 * <br/>fix: Do not update not found payment transactions
 * <br/>
 * <br/>Revision 1.10  2006/06/29 08:09:23  stanley
 * <br/>add perf stat and change logInfo message in one line
 * <br/>
 * <br/>Revision 1.9  2006/06/28 04:05:56  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.8  2006/06/08 04:17:05  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
@Stateless(name="BackgroundRecoverySessionEJB")
@PermitAll
@RunAs("keyservice_readonly")
public class BackgroundRecoverySessionEJB extends PaymentSessionBeanBase implements ILocalBackgroundRecoverySession, IBackgroundRecoverySession {

  //Internal constant used by BackgroundRecoverySessionEJB only

  /**
   * Background job prefix name
   */
  private static final String JOB_PREFIX = "JOB_RM_PAY_BACKGROUND_RECOVERY";
  private static final int DEFAULT_BATCH_SIZE = 500;
  private static final int MAX_BATCH_SIZE = 1000;
  private static final int MIN_BATCH_SIZE = 1;
  
  private static final int DEFAULT_AUTH_BATCH_SIZE = 50;
  private static final int MAX_AUTH_BATCH_SIZE = 100;
  private static final int MIN_AUTH_BATCH_SIZE = 1;
  
  private String backgrondRecoveryQueueName;
  private String backgrondRecoveryJMSConnectionFactory;
  private long backgrondRecoveryInterval;
 
  /**
   * Enquire payment status from EGIS Payment Server to perform background recovery.
   * <p>
   * <ol>
   * <li>Retrieve outstanding payment transaction(s) from Portal System.</li>
   * <li>Submit background recovery request to EGIS Payment Server.</li>
   * <li>The result (PSDR) is updated to Portal System finally.</li>
   * </ol>
   * <p>
   *
   * @throws PaymentException Occurs when property keys cannot be retrieved, EGIS Payment Server is unavailable or fail to update Portal System database
   */
	public void enquirePaymentStatusFromPaymentServer() throws PaymentException {
		PaymentException e = null;
		
		try{
			enquirePaymentStatusFromPaymentServer4TxnInPayTran();
		}catch(PaymentException e1){
			e = e1;
			this.logWarn(e1.toString());
		}
		
		try{
			enquirePaymentStatusFromPaymentServer4TxnInTempTran();
		}catch(PaymentException e1){
			e = e1;
			this.logWarn(e1.toString());
		}
		
		if(e!=null){
			throw e;
		}
	}
	
	// for transaction in pa_pas_pay_tran
	//new transaction to make sure it will be committed 
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	private void enquirePaymentStatusFromPaymentServer4TxnInPayTran()
    throws PaymentException {

    try {
      long startTime = System.currentTimeMillis();

      String defaultMaxRecoveryCount = getProperty(AppPropertyNames.DEFAULT_MAX_BACKGROUND_RECOVERY_COUNT_PROPERTY, "").trim();
      String defaultMaxRecoveryDay = getProperty(AppPropertyNames.DEFAULT_MAX_BACKGROUND_RECOVERY_DAY_PROPERTY,"").trim();
      String defaultRecoveryTimeout = getProperty(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_TIMEOUT_PROPERTY,"").trim();
      String defaultBatchSize = getProperty(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY,"").trim();
      
      int batchSize = BackgroundRecoverySessionEJB.DEFAULT_BATCH_SIZE;
      try{
    	  batchSize = Integer.parseInt(defaultBatchSize);
      }catch(Exception e){
      }
      if(batchSize> BackgroundRecoverySessionEJB.MAX_BATCH_SIZE){
    	  logWarn(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY+" value is larger than the system acceptable value.  It is set to "+BackgroundRecoverySessionEJB.MAX_BATCH_SIZE );
    	  batchSize = BackgroundRecoverySessionEJB.MAX_BATCH_SIZE;
      }      
      if(batchSize<BackgroundRecoverySessionEJB.MIN_BATCH_SIZE){
    	  logWarn(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY+" value is smaller than the system acceptable value.  It is set to "+BackgroundRecoverySessionEJB.MIN_BATCH_SIZE );
    	  batchSize = BackgroundRecoverySessionEJB.MIN_BATCH_SIZE;   	  
      }
      
      //All outstanding payment transactions are retrieved
      List<OutstandingPaymentTxnInfo> paymentTxnRecoveryList = m_backgroundRecoveryDAO.getOutstandingPaymentIDList(Integer.parseInt(defaultMaxRecoveryCount),
        Integer.parseInt(defaultMaxRecoveryDay), Integer.parseInt(defaultRecoveryTimeout), batchSize);

      if (paymentTxnRecoveryList == null || paymentTxnRecoveryList.isEmpty()) {
        logInfo("No payment transaction to recover");
        return;
      }

      List<PSDRStatusInfo> psdrStatusInfoList = paymentClientKit.enquirePaymentStatus(paymentTxnRecoveryList);

      //Update those transactions found in EGIS Payment Server
      if (psdrStatusInfoList != null) {
    	  for(PSDRStatusInfo psdrStatusInfo: psdrStatusInfoList){

          //update payment status only it is final payment state
          if (!IPaymentStatus.IN_PROGRESS.equals(psdrStatusInfo.getPSDR().getPaymentStatus())
            && !IPaymentStatus.FI_ERROR.equals(psdrStatusInfo.getPSDR().getPaymentStatus())
            && !IPaymentStatus.TEMP_UNAVAILABLE.equals(psdrStatusInfo.getPSDR().getPaymentStatus())
            && !IPaymentStatus.PAYMENT_SERVER_ERROR.equals(psdrStatusInfo.getPSDR().getPaymentStatus())) {

            //Update payment transaction
            PayTran payTran = updatePaymentTran(psdrStatusInfo.getPSDR());
            //Create or update payment transaction summary
            createOrUpdatePaymentTranSummary(payTran, psdrStatusInfo.getPSDR());
            //Create or update psdr
            createOrUpdatePSDR(payTran, psdrStatusInfo.getPSDR(), psdrStatusInfo.getPSDRSignature(),
              psdrStatusInfo.getPSDRSignGenDateTime());

          } //end if
        } //end-for
      }

      long endTime = System.currentTimeMillis();
      if (logPerfStat) {
        logInfo("enquirePaymentStatusFromPaymentServer() perf stat : " + startTime + "," + endTime + "," + ( endTime - startTime ));
      }
    } catch (Exception ex) {

      m_sessionContext.setRollbackOnly();

      if (ex instanceof PaymentException exception) {
        throw exception;
      } else {
        //For other exception, treat it as system exception
        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
        throw pe;
      }
    }
  }
	//for transaction in temp tran
	private void enquirePaymentStatusFromPaymentServer4TxnInTempTran() throws PaymentException {
		try {
			long startTime = System.currentTimeMillis();

			//default time out
			String defaultTimeoutString = getProperty(
					AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_TIMEOUT_PROPERTY,"").trim();
			int timeOut = 60; //default 60 sec
			if (defaultTimeoutString != null && defaultTimeoutString.trim().length() > 0) {
				try {
					timeOut = Integer.parseInt(defaultTimeoutString);
				} catch (Exception e) {
					logInfo(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_TIMEOUT_PROPERTY
							+ " properties is invalid, please change it in the properties file.  System set to it default value="
							+ timeOut);
				}
			} else {
				logInfo(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_TIMEOUT_PROPERTY
						+ " properties is missing, please add it in the properties file.  System set to it default value="
						+ timeOut);
			}

			//default batch size 
			String batchSizeString = getProperty(
					AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_BATCH_SIZE_PROPERTY,"").trim();
			int batchSize = BackgroundRecoverySessionEJB.DEFAULT_AUTH_BATCH_SIZE;
			
			if (batchSizeString != null && batchSizeString.trim().length() > 0) {
				try {
					batchSize = Integer.parseInt(batchSizeString);
				} catch (Exception e) {
					logInfo(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_BATCH_SIZE_PROPERTY
							+ " properties is invalid, please change it in the properties file.  System set to it default value="
							+ batchSize);
				}
			} else {
				logInfo(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_BATCH_SIZE_PROPERTY
						+ " properties is missing, please add it in the properties file.  System set to it default value="
						+ batchSize);
			}

			if (batchSize > BackgroundRecoverySessionEJB.MAX_AUTH_BATCH_SIZE) {
				logWarn(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY
						+ " value is larger than the system acceptable value.  It is set to "
						+ BackgroundRecoverySessionEJB.MAX_AUTH_BATCH_SIZE);
				batchSize = BackgroundRecoverySessionEJB.MAX_AUTH_BATCH_SIZE;
			}
			if (batchSize < BackgroundRecoverySessionEJB.MIN_AUTH_BATCH_SIZE) {
				logWarn(AppPropertyNames.DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY
						+ " value is smaller than the system acceptable value.  It is set to "
						+ BackgroundRecoverySessionEJB.MIN_AUTH_BATCH_SIZE);
				batchSize = BackgroundRecoverySessionEJB.MIN_AUTH_BATCH_SIZE;
			}
			
 

			List<TempTran> recoveryListFromDb = m_backgroundRecoveryDAO.getTempTranList(timeOut, batchSize);

			if (recoveryListFromDb == null || recoveryListFromDb.isEmpty()) {
				logInfo("No temp payment transaction to recover");
				return;
			}

			//prepare the query list to call payment server
			List<OutstandingPaymentAuthTxnInfo> queryList = new ArrayList<OutstandingPaymentAuthTxnInfo>();
			for (TempTran tempTran : recoveryListFromDb) {
				OutstandingPaymentAuthTxnInfo outstandingPaymentAuthTxnInfo = new OutstandingPaymentAuthTxnInfo();
				outstandingPaymentAuthTxnInfo.setApplicationID(tempTran.getAppId());
				outstandingPaymentAuthTxnInfo.setBranchCode(tempTran.getBranchCode());
				outstandingPaymentAuthTxnInfo.setTimeToken(tempTran.getTimeToken());
				outstandingPaymentAuthTxnInfo.setTransactionID(tempTran.getTranId());
				queryList.add(outstandingPaymentAuthTxnInfo);
			}

			//call payment server to get the result
			List<PaymentAuthStatusInfo> result = paymentClientKit.enquirePaymentAuthStatus(queryList);
			if (result != null) {
				Collections.sort(result,new Comparator<PaymentAuthStatusInfo>() {
					@Override
					public int compare(PaymentAuthStatusInfo o1, PaymentAuthStatusInfo o2) {
						if(o1.getPSDO()!=null && o2.getPSDO()!=null){
							return o1.getPSDO().getTimeToken().compareTo(o2.getPSDO().getTimeToken());
						}else{
							return 0;
						}
					}
				});
				
				for (PaymentAuthStatusInfo info : result) {
					
					// update payment status only if it is in the final payment state
					String paymentStatus = info.getPaymentStatus();

					logDebug(info.getPaymentID() + ":" + paymentStatus);
					if (!IPaymentStatus.IN_PROGRESS.equals(paymentStatus)
							&& !IPaymentStatus.FI_ERROR.equals(paymentStatus)
							&& !IPaymentStatus.TEMP_UNAVAILABLE.equals(paymentStatus)
							&& !IPaymentStatus.PAYMENT_SERVER_ERROR.equals(paymentStatus)) {

						String paymentId = info.getPaymentID();
						PSDO psdo = info.getPSDO();
						PSDR psdr = info.getPSDR();
						String responseXml = info.getPSDRSignature();
						if (psdo == null) {
							//no psdo is found
							continue;
						}

						String appId = psdo.getApplicationID();
						String tranId = psdo.getTransactionID();
						String branchCode = psdo.getBranchCode();
						String timeToken = psdo.getTimeToken();

						TempTran tempTran = null;
						//find the walletToken in the recoveryList
						for (TempTran t : recoveryListFromDb) {
//							TempTranId id = t.getId();
							if (appId.equalsIgnoreCase(t.getAppId()) // 
									&& tranId.equalsIgnoreCase(t.getTranId()) //
									&& branchCode.equalsIgnoreCase(t.getBranchCode())//
									&& timeToken.equalsIgnoreCase(t.getTimeToken())) {
								tempTran = t;
								break;
							}
						}
						if (tempTran == null) {
							//can't find the match record
							continue;
						}

						//walletToken
						String walletToken = tempTran.getWalletToken();
						//channel type
						IChannelType selectedChannelType = null;
						try {
							selectedChannelType = IChannelType.parseString(tempTran.getSelectedChannelType());
						} catch (Exception e) {
						}
						//sub type
						ISubType selectedSubType = null;
						try {
							selectedSubType = ISubType.parseString(tempTran.getSelectedSubType());
						} catch (Exception e) {
						}
						
						int attemptNo = 0;
						if(psdr!=null){
							attemptNo = psdr.getAttemptNo();
						}

						if (isRecordInPayTran(tranId, attemptNo)) {
							Integer minAttempNo = this.getMinAttempNoByTranId(tranId);
							if(minAttempNo!=null){
								attemptNo = minAttempNo -1;
							}else{
								//should not have this case.
							}
						}else{
							//attempt number is not found in local database, directly use it.
						}
							
						//create database record
						createDbRecord(appId, branchCode, tranId, attemptNo, timeToken, tempTran.getApplicationRefID(),
								tempTran.getCurrencyCode(), tempTran.getPaymentAmount(), tempTran.getLocale(),
								walletToken, selectedChannelType, selectedSubType, paymentId, psdo, psdr,
								paymentStatus, responseXml);

						//remove record in temp database
						removeTempRecord(appId, branchCode, tranId, timeToken);
					}
				}
			}

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logInfo("enquirePaymentStatusFromPaymentServer() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
	}
  /**
   * Schedule background recovery job.
   * <p>
   * <ol>
   * <li>Create jms map message.</li>
   * <li>Set jms message properties.</li>
   * <li>Schedule background recovery job by sending the message to JMS queue.</li>
   * </ol>
   * <p>
   *
   * @throws PaymentException Occurs when jms message cannot be created, job already scheduled or job scheduler is down.
   */
  public void scheduleBackgroundRecoveryJob()
    throws PaymentException {

    String jobName = JOB_PREFIX;

    try {
      initQueueScheduler();

      MapMessage message = (MapMessage) m_queueScheduler.createMessage(MapMessage.class);

      //Set JMS Message properties
      setMessageProperties(message);

      m_queueScheduler.scheduleJob(jobName, message);

      logInfo("Background recovery job [" + jobName + "] is scheduled successfully");

    } catch (Exception ex) {

      logError("Fail to schedule background recovery job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

      if (ex instanceof PaymentException exception) {
        throw exception;
      } else {
        //For other exception, treat it as system exception
        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
        throw pe;
      }
    }

  }

  /**
   * Unschedule background recovery job.
   * <p>
   * <ol>
   * <li>Unschedule background recovery job by the job name.</li>
   * </ol>
   * <p>
   *
   * @throws PaymentException Occurs when the job scheduler is down
   */
  public void unscheduleBackgroundRecoveryJob()
    throws PaymentException {

    String jobName = JOB_PREFIX;

    try {
      initQueueScheduler();

      m_queueScheduler.unscheduleJob(jobName);

      logInfo("Background recovery job [" + jobName + "] is unscheduled successfully");

    } catch (Exception ex) {

      logError("Fail to unschedule background recovery job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

      if (ex instanceof PaymentException exception) {
        throw exception;
      } else {
        //For other exception, treat it as system exception
        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
        throw pe;
      }
    }

  }

  private PayTran updatePaymentTran(PSDR psdr)
    throws RuntimeException, Exception {

    logInfo(
      "Background recovery on payment transaction : " + " Transaction ID [" + psdr.getTransactionID() + "]"
      + " Application Reference ID [" + psdr.getApplicationRefID() + "]" + " Attempt No [" + psdr.getAttemptNo() + "]"
      + " Payment ID [" + psdr.getPaymentID() + "]" + " Latest Payment Status [" + psdr.getPaymentStatus() + "]");

    int attemptNo = psdr.getAttemptNo();

    PayTran payTran = m_entityManager.find(PayTran.class, new PayTranPK(psdr.getTransactionID(), attemptNo));
    Map<String, Object> requestMap = new HashMap<String, Object>();

    requestMap.put(AppConstants.ENTITY_BEAN_PAYMENT_STATUS, psdr.getPaymentStatus());
    requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_FI_CODE, psdr.getSelectedFiCode());
    requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_PAYMENT_METHOD_CODE, psdr.getSelectedPaymentMethodCode());
    requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_CHANNEL_TYPE, psdr.getSelectedChannelType());
    requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_SUB_TYPE, psdr.getSelectedSubType());
    requestMap.put(AppConstants.ENTITY_BEAN_MERCHANT_ID, psdr.getMerchantID());
    requestMap.put(AppConstants.ENTITY_BEAN_BRAND_NAME, psdr.getBrandName());
    requestMap.put(AppConstants.ENTITY_BEAN_RESPONSE_CODE, psdr.getResponseCode());
    requestMap.put(AppConstants.ENTITY_BEAN_FI_LINK_KEY, psdr.getFiLinkKey());
    requestMap.put(AppConstants.ENTITY_BEAN_FI_TRACE_KEY, psdr.getFiTraceKey());
    requestMap.put(AppConstants.ENTITY_BEAN_PSDR_GEN_DATE_TIME, psdr.getPsdrGenDateTime());
	if(psdr.getCanRetry()){
		requestMap.put(AppConstants.ENTITY_BEAN_CAN_RETRY, 1);
	}
	requestMap.put(AppConstants.ENTITY_BEAN_REJECT_REASON, psdr.getRejectReason());
	
    int recoveryNo = getNextRecoveryNoByTranIDAttemptNo(psdr.getTransactionID(), psdr.getAttemptNo());

    requestMap.put(AppConstants.ENTITY_BEAN_RECOVERY_RETRY_COUNT, Integer.valueOf(recoveryNo));

    List<Object> keyValueList = new ArrayList<Object>();
    keyValueList.add(psdr.getTransactionID());
    keyValueList.add(Integer.valueOf(attemptNo));

    logAuditTrail(payTran, new Date(), DB_PORTAL_SYSTEM_PAY_TRAN, //Table to be modified
      keyValueList, //Primary/composite key values
      requestMap);

    payTran.update(requestMap);

    return payTran;
  }

  private void createOrUpdatePaymentTranSummary(PayTran payTran, PSDR psdr)
    throws RuntimeException, Exception {

    if (!isPaymentTranSummaryExists(psdr.getTransactionID(), psdr.getAttemptNo())) {
      //Create record
      logInfo(
        "Create Payment Transaction Summary in Background recovery : " + " Transaction ID [" + psdr.getTransactionID() + "]"
        + " Application Reference ID [" + psdr.getApplicationRefID() + "]" + " Attempt No [" + psdr.getAttemptNo() + "]");

      PayTranSummary payTranSummary = new PayTranSummary();
      payTranSummary.setPayTran(payTran);
      String htmlPage = psdr.getPaymentSummaryHTML();
      if (htmlPage != null) {
        payTranSummary.setPaymentSummaryHTML(htmlPage.getBytes(ENCODING_UTF8));
      }

      String xmlPage = psdr.getPaymentSummaryXML();
      if (xmlPage != null) {
        payTranSummary.setPaymentSummaryXML(xmlPage.getBytes(ENCODING_UTF8));
      }

      payTranSummary.setCreateDateTime(new Date());

      m_entityManager.persist(payTranSummary);

    } else {

      //Update record
      logInfo(
        "Update Payment Transaction Summary in Background recovery : " + " Transaction ID [" + psdr.getTransactionID() + "]"
        + " Application Reference ID [" + psdr.getApplicationRefID() + "]" + " Attempt No [" + psdr.getAttemptNo() + "]");

      PayTranSummary payTranSummary = m_entityManager.find(PayTranSummary.class, new PayTranPK(psdr.getTransactionID(), psdr.getAttemptNo()));

      Map<String, Object>  requestMap = new HashMap<String, Object> ();

      String htmlPage = psdr.getPaymentSummaryHTML();
      if (htmlPage != null) {
        requestMap.put(AppConstants.ENTITY_BEAN_PAYMENT_SUMMARY_HTML, htmlPage.getBytes(ENCODING_UTF8));
      }

      String xmlPage = psdr.getPaymentSummaryXML();
      if (xmlPage != null) {
        requestMap.put(AppConstants.ENTITY_BEAN_PAYMENT_SUMMARY_XML, xmlPage.getBytes(ENCODING_UTF8));
      }

      List<Object> keyValueList = new ArrayList<Object>();
      keyValueList.add(psdr.getTransactionID());
      keyValueList.add(Integer.valueOf(psdr.getAttemptNo()));

      logAuditTrail(payTranSummary, new Date(), DB_PORTAL_SYSTEM_PAY_TRAN_SUMMARY, //Table to be modified
        keyValueList, //Primary/composite key values
        requestMap);

      payTranSummary.update(requestMap);

    }
  }

  private void createOrUpdatePSDR(PayTran payTran, PSDR psdr, String psdrSignature, Date psdrSignGenDateTime)
    throws RuntimeException, Exception {

    if (!isPSDRExists(psdr.getTransactionID(), psdr.getAttemptNo())) {
      //Create record
      logInfo(
        "Create PSDR in Background recovery : " + " Transaction ID [" + psdr.getTransactionID() + "]"
        + " Application Reference ID [" + psdr.getApplicationRefID() + "]" + " Attempt No [" + psdr.getAttemptNo() + "]");

      Psdr psdrEntity = new Psdr();
      psdrEntity.setPayTran(payTran);
      if (psdrSignature != null) {
        psdrEntity.setSignature(psdrSignature.getBytes(ENCODING_UTF8));
      }
      psdrEntity.setSignGenDateTime(psdrSignGenDateTime);
      psdrEntity.setCreateDateTime(new Date());

      m_entityManager.persist(psdrEntity);

    } else {
      //Update record
      logInfo(
        "Update PSDR in Background recovery : " + " Transaction ID [" + psdr.getTransactionID() + "]"
        + " Application Reference ID [" + psdr.getApplicationRefID() + "]" + " Attempt No [" + psdr.getAttemptNo() + "]");

      Map<String, Object>  requestMap = new HashMap<String, Object> ();

      Psdr psdrEntity = m_entityManager.find(Psdr.class, new PayTranPK(psdr.getTransactionID(), psdr.getAttemptNo()));
      if (psdrSignature != null) {
        requestMap.put(AppConstants.ENTITY_BEAN_SIGNATURE, psdrSignature.getBytes(ENCODING_UTF8));
      }
      requestMap.put(AppConstants.ENTITY_BEAN_SIGN_GEN_DATE_TIME, psdrSignGenDateTime);

      List<Object> keyValueList = new ArrayList<Object>();
      keyValueList.add(psdr.getTransactionID());
      keyValueList.add(Integer.valueOf(psdr.getAttemptNo()));

      logAuditTrail(psdrEntity, new Date(), DB_PORTAL_SYSTEM_PSDR, //Table to be modified
        keyValueList, //Primary/composite key values
        requestMap);

      psdrEntity.update(requestMap);
    }
  }

  private void initQueueScheduler()
    throws Exception {
    backgrondRecoveryQueueName = getProperty(AppPropertyNames.BACKGROUND_RECOVERY_JMS_QUEUE_JNDI_NAME_PROPERTY);
    backgrondRecoveryJMSConnectionFactory = getProperty(AppPropertyNames.BACKGROUND_RECOVERY_JMS_CONNECTION_FACTORY_PROPERTY);
    backgrondRecoveryInterval = Long.parseLong(getProperty(AppPropertyNames.BACKGROUND_RECOVERY_INTERVAL_PROPERTY)) * 1000;

    m_queueScheduler.setConnectionFactoryJNDIName(backgrondRecoveryJMSConnectionFactory);
    m_queueScheduler.setDestinationJNDIName(backgrondRecoveryQueueName);
    m_queueScheduler.setDestinationType(Queue.class);

  }

  private void setMessageProperties(Message message)
    throws Exception {
    message.setIntProperty(IScheduler.JOB_REPEAT_COUNT_PROPERTY, IScheduler.JOB_REPEAT_COUNT_FOREVER);
    message.setLongProperty(IScheduler.JOB_REPEAT_INTERVAL_PROPERTY, backgrondRecoveryInterval);
  }

  @PostConstruct
  private void pc() {
    try {
      m_queueScheduler.setRuntimeProperties(getRuntimeProperties());
      m_backgroundRecoveryDAO.setRuntimeProperties(getRuntimeProperties());
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  @Inject
  private IJMSScheduler m_queueScheduler;

  @Inject
  private IBackgroundRecoveryDAO m_backgroundRecoveryDAO;

  @Resource
  private SessionContext m_sessionContext;

  @Inject @RMResource
  private EntityManager m_entityManager;
}

