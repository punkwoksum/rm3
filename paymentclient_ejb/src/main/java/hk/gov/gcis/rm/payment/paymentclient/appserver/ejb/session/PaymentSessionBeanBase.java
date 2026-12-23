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
package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session;

import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import hk.gov.gcis.rm.payment.jaxb.common.PSDR;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.client.IPaymentClientKit;
import hk.gov.gcis.rm.payment.paymentclient.jpa.auditTrail.AuditTrail;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranPK;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranSummary;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.Psdo;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.Psdr;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.IBackgroundRecoveryDAO;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment.IOnlinePaymentDAO;
import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.ComparisonUtils;
import hk.gov.gcis.rm.payment.utils.idgenerator.IDGenerator;

/**
 * Base class of online payment interface module.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.37  2017/08/22 08:16:50  marcus
 * <br/>store can_retry and reject_reason into pa_pos_pay_tran
 * <br/>
 * <br/>Revision 1.36  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.35  2017/06/13 09:21:00  marcus
 * <br/>add getMinAttempNoByTranId
 * <br/>
 * <br/>Revision 1.34.2.1  2017/06/08 08:39:16  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>Revision 1.34  2014/02/10 09:42:55  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.33  2014/02/10 09:34:06  kai
 * <br/>Change AuditIDGenerator as a CDI managed bean.
 * <br/>
 * <br/>Revision 1.32  2014/02/07 08:55:35  kai
 * <br/>Use @Inject to instantiate an object with CDI annotations.
 * <br/>
 * <br/>Revision 1.31  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.30  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.29.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.29  2007/01/18 09:47:10  alexis
 * <br/>Use java:/comp/env to lookup local EJB
 * <br/>
 * <br/>Revision 1.28  2006/12/21 08:44:55  alexis
 * <br/>Supports multiple endpoints
 * <br/>
 * <br/>Revision 1.27  2006/11/10 09:58:18  alexis
 * <br/>Enhancement:
 * <br/>1. Remove payment server friendly key alias property key
 * <br/>2. Add verification of trusted certificate (from key management module) property key
 * <br/>
 * <br/>Revision 1.26  2006/10/31 08:48:00  gary
 * <br/>Use updated API.
 * <br/>
 * <br/>Revision 1.25  2006/10/25 06:48:21  alexis
 * <br/>Use local interface for keyservice EJB
 * <br/>
 * <br/>Revision 1.24  2006/10/18 07:37:51  alexis
 * <br/>Add trust key alias for wss x509 certificate auth type
 * <br/>
 * <br/>Revision 1.23  2006/10/13 08:59:25  alexis
 * <br/>Bug fix : resolve class cast exception
 * <br/>
 * <br/>Revision 1.22  2006/10/09 04:17:33  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.21  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.20  2006/08/10 02:58:02  stanley
 * <br/>bug-fix: do not call mc.addAuthInformation() when log SOAP message
 * <br/>
 * <br/>Revision 1.19  2006/08/07 07:18:17  alexis
 * <br/>Add signature verification support
 * <br/>
 * <br/>Revision 1.18  2006/07/11 11:31:21  edmond
 * <br/>review inline comment
 * <br/>
 * <br/>Revision 1.17  2006/07/11 08:22:28  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.16  2006/06/30 03:32:47  stanley
 * <br/>add auth information before log SOAP request message
 * <br/>
 * <br/>Revision 1.15  2006/06/29 08:10:33  stanley
 * <br/>add perf stat and log SOAP msg
 * <br/>
 * <br/>Revision 1.14  2006/06/28 04:05:02  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.13  2006/06/27 12:33:58  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.12  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.11  2006/06/09 09:38:28  alexis
 * <br/>Revise payment source
 * <br/>
 * <br/>Revision 1.10  2006/06/09 08:34:55  alexis
 * <br/>Revise payment source
 * <br/>
 * <br/>Revision 1.9  2006/06/08 04:17:05  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.7  2006/05/17 12:59:35  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 *
 * Base class for all payment module service.
 */
public abstract class PaymentSessionBeanBase extends EJBBase {

  /**
   * Default encoding method UTF-8.
   */
  protected static final String ENCODING_UTF8 = "utf-8";

  /**
   * Database table name PA_POS_PAY_TRAN.
   */
  protected static final String DB_PORTAL_SYSTEM_PAY_TRAN = "PA_POS_PAY_TRAN";

  /**
   * Database table name PA_POS_PAY_TRAN_SUMMARY.
   */
  protected static final String DB_PORTAL_SYSTEM_PAY_TRAN_SUMMARY = "PA_POS_PAY_TRAN_SUMMARY";

  /**
   * Database table name PA_POS_PSDO.
   */
  protected static final String DB_PORTAL_SYSTEM_PSDO = "PA_POS_PSDO";

  /**
   * Database table name PA_POS_PSDR.
   */
  protected static final String DB_PORTAL_SYSTEM_PSDR = "PA_POS_PSDR";

  /**
   * Database table name PA_POS_PAY_MTD.
   */
  protected static final String DB_PORTAL_SYSTEM_PAY_METHOD = "PA_POS_PAY_MTD";

  /**
   * Properties.
   */
  protected Properties properties;

  /**
   * Log performance statistics indicator.
   */
  protected boolean logPerfStat = false;

  /**
   * Payment client kit.
   */
  @Inject
  protected IPaymentClientKit paymentClientKit;

  /**
   * Utility to get property value.
   * <p>
   * <ol>
   * <li>Load properties from configuration file.
   * Searches for the property with the specified key in this property list.
   * If the key is not found in this property list, the default property list, and its defaults, recursively, are then checked.
   * The method returns the default value argument if the property is not found.</li>
   * </ol>
   * <p>
   *
   * @param prop Property key
   * @param defaultValue a default value
   * @return Property value is returned
   * @throws Exception Occurs when fail to load properties from configuration file
   */
  protected String getProperty(String prop, String defaultValue)
    throws Exception {
    if (properties == null) {
      properties = getRuntimeProperties();
    }
    return properties.getProperty(prop, defaultValue);
  }

  /**
   * Utility to get property value.
   * <p>
   * <ol>
   * <li>Load properties from configuration file.</li>
   * <li>Retrieve property value from key.</li>
   * </ol>
   * <p>
   *
   * @param prop Property key
   * @return Property value is returned
   * @throws Exception Occurs when fail to load properties from configuration file
   */
  protected String getProperty(String prop)
    throws Exception {
    if (properties == null) {
      properties = getRuntimeProperties();
    }
    return properties.getProperty(prop);
  }

  /**
   * Get next attempt count by transaction ID.
   *
   * @param tranID Transaction ID
   * @return Next attempt count is returned
   * @throws Exception Occurs when there is database related error.
   */
  protected int getNextAttemptNoByTranID(String tranID)
    throws Exception {
    return m_onlinePaymentDAO.getNextAttemptNoByTranID(tranID);
  }

  /**
   * Get last attempt count by transaction ID.
   *
   * @param tranID Transaction ID
   * @return Last attempt count is returned
   * @throws Exception Occurs when there is database related error.
   */
  protected int getLastAttemptNoByTranID(String tranID)
    throws Exception {
    return m_onlinePaymentDAO.getLastAttemptNoByTranID(tranID);

  }
  
	/**
	 * Get minimum attempt number by transaction id
	 * @param transactionID
   * @return the minimum attempt number
	 * @throws RuntimeException
	 * @throws Exception
	 */
	protected Integer getMinAttempNoByTranId(String transactionID) throws RuntimeException, Exception {
 		return  m_onlinePaymentDAO.getMinAttempNoByTranId(transactionID);
	}
  

  /**
   * Get next recovery count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  protected int getNextRecoveryNoByPaymentID(String paymentID)
    throws Exception {
    return m_backgroundRecoveryDAO.getNextRecoveryNoByPaymentID(paymentID);

  }

  /**
   * Get next recovery count by transaction ID and attempt no.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt no
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  protected int getNextRecoveryNoByTranIDAttemptNo(String tranID, int attemptNo)
    throws Exception {
    return m_backgroundRecoveryDAO.getNextRecoveryNoByTranIDAttemptNo(tranID, attemptNo);

  }

  /**
   * Get current recovery count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Current recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  protected int getRecoveryNoByPaymentID(String paymentID)
    throws Exception {
    return m_backgroundRecoveryDAO.getRecoveryNoByPaymentID(paymentID);

  }

  /**
   * Get current attempt count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Current attempt count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  protected int getAttemptNoByPaymentID(String paymentID)
    throws Exception {
    return m_backgroundRecoveryDAO.getAttemptNoByPaymentID(paymentID);
  }

  /**
   * Check if the payment transaction exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction is returned
   * @throws Exception Occurs when there is database related error.
   */
  protected boolean isPaymentTranExists(String tranID, int attemptNo)
    throws Exception {
    return m_backgroundRecoveryDAO.isPaymentTranExists(tranID, attemptNo);
  }

  /**
   * Check if the payment transaction summary exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction summary is returned
   * @throws Exception Occurs when there is database related error.
   */
  protected boolean isPaymentTranSummaryExists(String tranID, int attemptNo)
    throws Exception {
    return m_backgroundRecoveryDAO.isPaymentTranSummaryExists(tranID, attemptNo);
  }

  /**
   * Check if the PSDR exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the PSDR is returned
   * @throws Exception Occurs when there is database related error.
   */
  protected boolean isPSDRExists(String tranID, int attemptNo)
    throws Exception {
    return m_backgroundRecoveryDAO.isPSDRExists(tranID, attemptNo);
  }

  /**
	 * Utility to perform audit logging.
	 *
	 * <p>
	 * <ol>
   * <li>Compare the update field with the field stored in database one by one.</li>
   * <li>If they are different, create a audit log with audit ID. The changes are marked in the audit log table.</li>
	 * </ol>
	 * <p>
   * @param entityBase Entity bean to store the update fields
	 * @param modifyDateTime Modified datetime
	 * @param pkList Field name(s) of the changed value(s)
	 * @param newValueMap Update field names and values stored in hashtable
	 * @throws Exception Occurs when audit ID cannot be generated or there is database related error.
	 */
  protected void logAuditTrail(EntityBase entityBase, Date modifyDateTime, String modifyTable, List pkList, Map<String, Object> newValueMap)
    throws Exception {

    StringBuffer oldValue = new StringBuffer();
    StringBuffer newValue = new StringBuffer();

    m_entityManager.flush();
    m_entityManager.refresh(entityBase);
    Map<String, Object> oldValueMap = entityBase.retrieve(newValueMap.keySet());

    Iterator it = oldValueMap.entrySet().iterator();
    while (it.hasNext()) {
      Map.Entry pairs = (Map.Entry) it.next();

      ComparisonUtils.compare(oldValue, newValue, pairs.getKey(), pairs.getValue(), newValueMap.get(pairs.getKey()));
    }

    String oldValueStr = oldValue.toString().trim();
    if (oldValueStr.length() > 0) {
      oldValueStr = oldValueStr.substring(0, oldValueStr.lastIndexOf(","));
    }

    String newValueStr = newValue.toString().trim();
    if (newValueStr.length() > 0) {
      newValueStr = newValueStr.substring(0, newValueStr.lastIndexOf(","));
    }

    if (!"".equals(oldValueStr) || !"".equals(newValueStr)) {
      //Generate trail ID
      m_idGenerator.initialize();

      String trailID = m_idGenerator.getNext();
      String keyValueString = ComparisonUtils.toString(pkList);

      AuditTrail auditTrail = new AuditTrail(trailID, modifyDateTime, modifyTable, keyValueString, oldValueStr.getBytes(ENCODING_UTF8), newValueStr.getBytes(ENCODING_UTF8));
      m_entityManager.persist(auditTrail);
    }
  }
  
  protected PayTran updatePaymentTran(PSDR psdr) throws Exception {
		int attemptNo = getLastAttemptNoByTranID(psdr.getTransactionID());
		PayTran payTran = m_entityManager.find(PayTran.class, new PayTranPK(psdr.getTransactionID(), attemptNo));

		Map<String, Object> requestMap = new HashMap<>();
		requestMap.put(AppConstants.ENTITY_BEAN_PAYMENT_STATUS, psdr.getPaymentStatus());
		requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_FI_CODE, psdr.getSelectedFICode());
		requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_PAYMENT_METHOD_CODE, psdr.getSelectedPaymentMethodCode());
		requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_CHANNEL_TYPE, psdr.getSelectedChannelType());
		requestMap.put(AppConstants.ENTITY_BEAN_SELECTED_SUB_TYPE, psdr.getSelectedSubType());
		requestMap.put(AppConstants.ENTITY_BEAN_MERCHANT_ID, psdr.getMerchantID());
		requestMap.put(AppConstants.ENTITY_BEAN_BRAND_NAME, psdr.getBrandName());
		requestMap.put(AppConstants.ENTITY_BEAN_RESPONSE_CODE, psdr.getResponseCode());
		requestMap.put(AppConstants.ENTITY_BEAN_FI_LINK_KEY, psdr.getFILinkKey());
		requestMap.put(AppConstants.ENTITY_BEAN_FI_TRACE_KEY, psdr.getFITraceKey());
		requestMap.put(AppConstants.ENTITY_BEAN_PSDR_GEN_DATE_TIME, psdr.getPSDRGenDateTime());
        if (psdr.isCanRetry()) {
			requestMap.put(AppConstants.ENTITY_BEAN_CAN_RETRY, 1);
		}
		requestMap.put(AppConstants.ENTITY_BEAN_REJECT_REASON, psdr.getRejectReason());

		List<Object> keyValueList = new ArrayList<>();
		keyValueList.add(psdr.getTransactionID());
		keyValueList.add(attemptNo);

		logAuditTrail(payTran, new Date(), 
                      DB_PORTAL_SYSTEM_PAY_TRAN, //Table to be modified
				      keyValueList, //Primary/composite key values
				      requestMap);

		payTran.update(requestMap);
        
		return payTran;
	}
  
	protected void createPSDR(String receiptToken, PSDRStatusInfo psdrStatusInfo, PayTran payTran)
			throws RuntimeException, Exception {

		Psdr psdr = new Psdr();

		psdr.setPayTran(payTran);
		psdr.setReceiptToken(receiptToken);
		psdr.setSignature(psdrStatusInfo.getPSDRSignature().getBytes(ENCODING_UTF8));
		psdr.setSignGenDateTime(psdrStatusInfo.getPSDRSignGenDateTime());
		psdr.setCreateDateTime(new Date());

		payTran.getPsdrs().add(psdr);

		m_entityManager.persist(psdr);
	}

	protected void createPaymentTranSummary(PSDR psdr, PayTran payTran) throws RuntimeException, Exception {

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
	}

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	protected void createDbRecord(//
			String appId, //
			String appBranchCode, //
			String tranId, //
			int attemptNo,//
			String timeToken, //
			String appRefId, //
			String currencyCode, //
			int paymentAmount, // 
			String locale, //
			String walletToken, //
			IChannelType selectedChannelType, //
			ISubType selectedSubType,
			//the following from response
			String paymentId, //
			hk.gov.gcis.rm.payment.datastructure.PSDO psdo, //
			hk.gov.gcis.rm.payment.datastructure.PSDR psdr, //
			String paymentStatus, //
			String responseXml) throws RuntimeException, Exception {

		PayTran payTranMap = new PayTran();
		//appId
		payTranMap.setApplicationID(appId);
		//branchCode
		payTranMap.setBranchCode(appBranchCode);
		//tranId
		payTranMap.setTransactionID(tranId);
		//timeToken
		payTranMap.setTimeToken(timeToken);
		//appRefId
		payTranMap.setApplicationRefID(appRefId);
		//currencyCode
		payTranMap.setCurrencyCode(currencyCode);
		//paymentAmount
		payTranMap.setPaymentAmount(paymentAmount);
		//locale
		payTranMap.setLocale(locale);
		//paymentId
		payTranMap.setPaymentID(paymentId);
		if (paymentId != null && paymentId.length() > 1) {
			payTranMap.setPrefPaymentServerSiteIDList(paymentId.substring(0, 1));
		}

		//walletToken
		if (walletToken != null) {
			payTranMap.setWalletToken(walletToken);
		}

		//channelType
		if (selectedChannelType != null) {
			payTranMap.setSelectedChannelType(selectedChannelType.getFriendlyName());
		}
		//subType
		if (selectedSubType != null) {
			payTranMap.setSelectedSubType(selectedSubType.getFriendlyName());
		}

		//payment status
		payTranMap.setPaymentStatus(paymentStatus);

		if (psdo != null) {
			payTranMap.setReturnURL(psdo.getReturnURL());
			payTranMap.setIpAddr(psdo.getIPAddr());

			//parse the pay option
			String payOptions = psdo.getPayOption();
			if (payOptions != null) {
				String[] payOption = payOptions.split(",");
				if (payOption.length > 1) {
					payTranMap.setPrefPaymentMethodList(payOption[0]);
					payTranMap.setAvailPaymentMethodList(payOption[0]);
				}
			}
			payTranMap.setPsdoGenDateTime(psdo.getPSDOGenDateTime());
			payTranMap.setCreateDateTime(new Date());
			payTranMap.setRecoveryRetryCount(0);
			payTranMap.setExportStatus("PEND");
			payTranMap.setReconStatus("PN");
			payTranMap.setAttemptNo(attemptNo);
			payTranMap.setCanRetry(0);
			
			if (psdr != null) {
				payTranMap.setSelectedFiCode(psdr.getSelectedFiCode());
				payTranMap.setSelectedPaymentMethodCode(psdr.getSelectedPaymentMethodCode());
				payTranMap.setMerchantID(psdr.getMerchantID());
				payTranMap.setBrandName(psdr.getBrandName());
				payTranMap.setResponseCode(psdr.getResponseCode());
				payTranMap.setFiLinkKey(psdr.getFiLinkKey());
				payTranMap.setFiTraceKey(psdr.getFiTraceKey());
				payTranMap.setPsdrGenDateTime(psdr.getPsdrGenDateTime());
				if(psdr.getCanRetry()){
					payTranMap.setCanRetry(1);
				}
				payTranMap.setRejectReason(psdr.getRejectReason());
			}

			logDebug("Create pay_tran");
			m_entityManager.persist(payTranMap);
			logDebug("Finished to create pay_tran");

			//create psdo
			Psdo psdoMap = new Psdo();
			psdoMap.setPayTran(payTranMap);
			psdoMap.setCreateDt(new Date());
			psdoMap.setSignGenDt(psdo.getPSDOGenDateTime());

			logDebug("Create psdo");
			m_entityManager.persist(psdoMap);
			logDebug("Finished to create psdo");

			if (psdr != null) {
				Psdr psdrMap = new Psdr();
				psdrMap.setPayTran(payTranMap);
				psdrMap.setReceiptToken("N/A");
				if (responseXml != null) {
					psdrMap.setSignature(responseXml.getBytes(StandardCharsets.UTF_8));
				}
				psdrMap.setSignGenDateTime(psdr.getPsdrGenDateTime());
				psdrMap.setCreateDateTime(new Date());

				logDebug("Create psdr");
				m_entityManager.persist(psdrMap);
				logDebug("Finished to create psdr");

				//create payment tran summary
				PayTranSummary payTranSumMap = new PayTranSummary();
				payTranSumMap.setPayTran(payTranMap);

				String htmlPage = psdr.getPaymentSummaryHTML();
				if (htmlPage != null) {
					payTranSumMap.setPaymentSummaryHTML(htmlPage.getBytes(StandardCharsets.UTF_8));
				}

				String xmlPage = psdr.getPaymentSummaryXML();
				if (xmlPage != null) {
					payTranSumMap.setPaymentSummaryXML(xmlPage.getBytes(StandardCharsets.UTF_8));
				}

				payTranSumMap.setCreateDateTime(new Date());
				logDebug("Create paymentTranSummary");
				m_entityManager.persist(payTranSumMap);
				logDebug("Finished to create paymentTranSummary");
			}
		}
	}

	protected int getMultipliedPaymentAmount(double amount) {
		BigDecimal bd1 = new BigDecimal(amount);
		bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
		BigDecimal bd2 = new BigDecimal("100");
		bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
		bd1 = bd1.multiply(bd2);

		return bd1.intValue();
	}
	
	//new transaction to make sure it will be committed 
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	protected TempTran createTempRecord(//
			String appId, //
			String branchCode, //
			String appRefId, //
			String tranId, //
			String walletToken, //
			String timeToken, //
			String currencyCode, //
			String locale, //
			IChannelType channelType, //
			ISubType subType, //
			double paymentAmount//
	) throws RuntimeException, Exception {

		TempTran tempTran = new TempTran();
		tempTran.setAppId(appId);
		tempTran.setBranchCode(branchCode);
		tempTran.setApplicationRefID(appRefId);
		tempTran.setTranId(tranId);
		tempTran.setWalletToken(walletToken);
		tempTran.setTimeToken(timeToken);
		tempTran.setCurrencyCode(currencyCode);
		tempTran.setLocale(locale);

		if (channelType != null) {
			tempTran.setSelectedChannelType(channelType.getFriendlyName());
		}
		if (subType != null) {
			tempTran.setSelectedSubType(subType.getFriendlyName());
		}
		tempTran.setPaymentAmount(this.getMultipliedPaymentAmount(paymentAmount));

		logDebug("Create createTempRecord");
		m_entityManager.persist(tempTran);
		logDebug("Finished to create temp tran record");
		return tempTran;
	}
	
	
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	protected void removeTempRecord(String appId, //
			String branchCode, //
			String tranId, //
			String timeToken) throws RuntimeException, Exception {
		 m_onlinePaymentDAO.removeTempTran(appId, branchCode, tranId, timeToken);
	}

	protected boolean isRecordInPayTran(String transactionID, int attemptNo) throws RuntimeException, Exception {
 		return  m_onlinePaymentDAO.isRecordInPayTran(transactionID, attemptNo);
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

  @PostConstruct
  private void pc() {
    try {
      properties = getRuntimeProperties();

      logPerfStat = getProperty(AppPropertyNames.LOG_PERF_STAT_PROPERTY, "false").equalsIgnoreCase("true");

      paymentClientKit.init(properties);

      m_idGenerator.setRuntimeProperties(properties);
      m_backgroundRecoveryDAO.setRuntimeProperties(properties);
      m_onlinePaymentDAO.setRuntimeProperties(properties);
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/payment/paymentclient/paymentclient_app.properties";

  @Inject @RMResource
  private EntityManager m_entityManager;

  @Inject
  private IDGenerator m_idGenerator;

  @Inject
  private IBackgroundRecoveryDAO m_backgroundRecoveryDAO;

  @Inject
  private IOnlinePaymentDAO m_onlinePaymentDAO;
}
