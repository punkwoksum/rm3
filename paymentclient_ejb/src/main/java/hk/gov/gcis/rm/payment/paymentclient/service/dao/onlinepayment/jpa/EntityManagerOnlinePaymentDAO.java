/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment.jpa;

import static jakarta.persistence.TemporalType.TIMESTAMP;

//import Java standard package(s) -- BEGIN
import java.util.Date;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
//import internal library package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment.IOnlinePaymentDAO;
//import module package(s) -- END

/**
 * Implementation of online payment data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.8  2017/06/16 06:21:48  shing
 * fixed javadoc
 *
 * Revision 1.7  2017/06/13 09:25:42  marcus
 * add getMinAttempNoByTranId
 *
 * Revision 1.5.2.2  2017/06/08 08:42:49  marcus
 * background recovery for mobile payment
 *
 * Revision 1.5.2.1  2017/04/20 08:24:01  marcus
 * check application id and branch id with database record
 *
 * Revision 1.5  2014/10/09 09:37:56  kai
 * Align JPA beans property names to that of old RM entity beans
 *
 * Revision 1.4  2014/02/14 07:06:46  lawman
 * *** empty log message ***
 *
 * Revision 1.3  2014/02/12 08:24:29  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/06 10:24:31  kai
 * Modeling of derived identities changed to adhere to the JPA specification.
 *
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerOnlinePaymentDAO extends DAOBase implements IOnlinePaymentDAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	/**
	 * Constructor of online payment data access object
	 */
	public EntityManagerOnlinePaymentDAO() {}

	/**
	 * Check if the application ID exists.
	 * <p>
	 * <ol>
	 * <li>Get application ID from Portal System database.</li>
	 * </ol>
	 *
	 * @param applicationID Application ID
	 *
	 * @return A boolean showing existence of the application ID is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean checkApplicationID(String applicationID) throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_APP_ID_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			List<String> result = query.setMaxResults(1).getResultList();
			return result != null && result.size() != 0;
		} catch (RuntimeException e) {
			logError("Runtime exception raised in checkApplicationID", e);
			throw e;
		}
	}

	/**
	 * Check if the application branch code exists.
	 * <p>
	 * <ol>
	 * <li>Get application branch code from Portal System database.</li>
	 * </ol>
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 *
	 * @return A boolean showing existence of the application branch code of this application is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean checkBranchCode(String applicationID, String branchCode) throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_APP_BRANCH_CODE_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			List<String> result = query.setMaxResults(1).getResultList();
			return result != null && result.size() != 0;
		} catch (RuntimeException e) {
			logError("Runtime exception raised in checkBranchCode", e);
			throw e;
		}
	}

	/**
	 * Check if the settings exist in merchant table. 
	 *
	 * @param fiCode the FI code
	 * @param paymentMtdCode the payment method code
	 * @param applicationID the application identity
	 * @param branchCode the branch code
	 * @return true, if successful
	 * @throws Exception the exception
	 */
	public boolean checkSettingInMerchantTable(String fiCode, String paymentMtdCode, String applicationID,
			String branchCode) throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_APP_ID_BY_INFO_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			List<String> result = query.setMaxResults(1).getResultList();
			return result != null && result.size() != 0;
		} catch (RuntimeException e) {
			logError("Runtime exception raised in checkBranchCode", e);
			throw e;
		}
	}

	/**
	 * Check if the settings exist in pay method table. 
	 *
	 * @param fiCode the FI code
	 * @param paymentMtdCode the payment method code
	 * @return true, if successful
	 * @throws Exception the exception
	 */
	public boolean checkSettingInPayMethod(String fiCode, String paymentMtdCode) throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_FI_CODE_FROM_PAY_METHOD_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			List<String> result = query.setMaxResults(1).getResultList();
			return result != null && result.size() != 0;
		} catch (RuntimeException e) {
			logError("Runtime exception raised in checkBranchCode", e);
			throw e;
		}
	}

	/**
	 * Get payment transaction details by transaction ID.
	 * <p>
	 * <ol>
	 * <li>Get payment transaction details by transaction ID from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID Transaction ID
	 *
	 * @return List of payment transaction details is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List getPayTranInfoByTranID(String tranID) throws Exception {
		try {
			Query query = m_entityManager.createQuery(SELECT_PAY_TRAN_INFO_BY_TRAN_ID_JPQL);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranID);
			return query.getResultList();
		} catch (RuntimeException e) {
			logError("Runtime exception raised in getPayTranInfoByTranID", e);
			throw e;
		}
	}

	/**
	 * Get next attempt count by transaction ID.
	 * <p>
	 * <ol>
	 * <li>Get next attempt count by transaction ID from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID Transaction ID
	 *
	 * @return Next attempt count is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getNextAttemptNoByTranID(String tranID) throws Exception {
		try {
			TypedQuery<Integer> query = m_entityManager.createQuery(SELECT_NEXT_ATTEMPT_NO_BY_TRAN_ID_JPQL,	Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranID);
			List<Integer> attemptNo = query.setMaxResults(1).getResultList();
			if (attemptNo == null || attemptNo.isEmpty() || attemptNo.get(0) == null)
				return 1;
			else
				return attemptNo.get(0).intValue();
		} catch (RuntimeException e) {
			logError("tranID:" + tranID);
			logError("Runtime exception raised in getNextAttemptNoByTranID", e);
			throw e;
		}
	}

	/**
	 * Get last attempt count by transaction ID.
	 * <p>
	 * <ol>
	 * <li>Get last attempt count by transaction ID from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID Transaction ID
	 *
	 * @return Last attempt count is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getLastAttemptNoByTranID(String tranID) throws Exception {
		try {
			TypedQuery<Integer> query = m_entityManager.createQuery(SELECT_LAST_ATTEMPT_NO_BY_TRAN_ID_JPQL, Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranID);
			List<Integer> attemptNo = query.setMaxResults(1).getResultList();
			if (attemptNo == null || attemptNo.isEmpty() || attemptNo.get(0) == null)
				return 1;
			else
				return attemptNo.get(0).intValue();
		} catch (RuntimeException e) {
			logError("tranID:" + tranID);
			logError("Runtime exception raised in getLastAttemptNoByTranID", e);
			throw e;
		}
	}
	

	/**
	 * Get minimum attempt count by transaction ID.
	 * <p>
	 * <ol>
	 * <li>Get last attempt count by transaction ID from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranId Transaction ID
	 *
	 * @return Last attempt count is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Integer getMinAttempNoByTranId(String tranId) throws Exception {
		Integer returnValue = null;
		try {
			TypedQuery<Integer> query = m_entityManager.createQuery(SELECT_MIN_ATTEMPT_NO_BY_TRAN_ID_JPQL,
					Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranId);
			List<Integer> attemptNo = query.setMaxResults(1).getResultList();
			if (attemptNo == null || attemptNo.isEmpty() || attemptNo.get(0) == null) {
				//record not found
			} else {
				returnValue = attemptNo.get(0).intValue();
			}
		} catch (RuntimeException e) {
			logError("tranID:" + tranId);
			logError("Runtime exception raised in getMinAttempNoByTranId", e);
			throw e;
		}
		return returnValue;
	}

	/**
	 * Get list of available payment method.
	 * <p>
	 * <ol>
	 * <li>Get list of available payment method from Portal System database.</li>
	 * </ol>
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 * @param currencyCode Currency code
	 *
	 * @return List of available payment method is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode)	throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_AVAIL_PAYMENT_METHOD_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CURRENCY_CODE, currencyCode);
			query.setParameter(SELECT_JPQL_PARAMETER_NOW, new Date(), TIMESTAMP);
			return query.getResultList();
		} catch (RuntimeException e) {
			logError("Runtime exception raised in getAvailablePaymentMethodList", e);
			throw e;
		}
	}

	/**
	 * Get list of available payment method which is below the given payment amount.
	 * <p>
	 * <ol>
	 * <li>Get list of available payment method below the given payment amount from Portal System database.</li>
	 * </ol>
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 * @param currencyCode Currency code
	 * @param paymentAmt Payment Amount
	 *
	 * @return List of available payment method is returned
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode, int paymentAmt) throws Exception {
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_AVAIL_PAYMENT_METHOD_BY_PAYMENT_AMT_JPQL,	String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CURRENCY_CODE, currencyCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_AMT, paymentAmt);
			query.setParameter(SELECT_JPQL_PARAMETER_NOW, new Date(), TIMESTAMP);
			return query.getResultList();
		} catch (RuntimeException e) {
			logError("Runtime exception raised in getAvailablePaymentMethodList", e);
			throw e;
		}
	}

	/**
	 * Get list of payment method status info.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch Code
	 *
	 * @return List of payment method status info is returned
	 *
	 * @throws PaymentException Occurs when fails to retrieve payment methods and availability status from database.
	 */
	public List getPaymentMethodStatusList(String applicationID, String branchCode) throws Exception {
		try {
			Query query = m_entityManager.createQuery(SELECT_PAYMENT_METHOD_STATUS_JPQL);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			return query.getResultList();
		} catch (RuntimeException e) {
			logError("Runtime exception raised in getPaymentMethodStatusList", e);
			throw e;
		}
	}

//	/**
//	 * Get list of preferred receive payment result application url.
//	 *
//	 * @param transactionID Transaction ID
//	 *
//	 * @return List of preferred receive payment result application url is returned
//	 *
//	 * @throws PaymentException Occurs when fails to retrieve preferred receive payment result application url from database.
//	 */
//	public List getPrefReceivePaymentResultApplicationUrlList(String transactionID) throws Exception {
//		try {
//			String applicationID = null;
//			String branchCode = null;
//			List<String> prefPaymentServerSiteIDList = null;
//
//			List tmpList = getPrefPaymentServerSiteIDList(transactionID);
//
//			if (tmpList != null && tmpList.size() == 3) {
//				applicationID = (String) tmpList.get(0);
//				branchCode = (String) tmpList.get(1);
//				prefPaymentServerSiteIDList = (List<String>) tmpList.get(2);
//			}
//
//			List<String> result = new ArrayList<String>();
//
//			if (prefPaymentServerSiteIDList != null) {
//				TypedQuery<String> query = m_entityManager.createQuery(SELECT_PREF_RECEIVE_PAYMENT_RESULT_APPLICATION_URL_JPQL, String.class);
//
//				for (String prefPaymentServerSiteID : prefPaymentServerSiteIDList) {
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
//					query.setParameter(SELECT_JPQL_PARAMETER_SITE_ID, prefPaymentServerSiteID);
//
//					List<String> applicationUrls = query.setMaxResults(1).getResultList();
//					if (applicationUrls != null && !applicationUrls.isEmpty()) result.add(applicationUrls.get(0));
//				}
//			}
//
//			return result;
//		} catch (RuntimeException e) {
//			logError("Runtime exception raised in getPrefReceivePaymentResultEndpointList", e);
//			throw e;
//		}
//	}

//	/**
//	 * Get list of preferred payment server site ID.
//	 *
//	 * @param  transactionID Transaction ID
//	 *
//	 * @return List of preferred payment server site ID is returned
//	 *
//	 * @throws PaymentException Occurs when fails to retrieve preferred payment server site ID from database.
//	 */
//	private List getPrefPaymentServerSiteIDList(String transactionID) throws Exception {
//		List result = new ArrayList();
//		try {
//			Query query = m_entityManager.createQuery(SELECT_PREF_PAYMENT_SERVER_SITE_ID_LIST_JPQL);
//			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, transactionID);
//			query.setParameter(SELECT_JPQL_PARAMETER_ATTEMPT_NO, getLastAttemptNoByTranID(transactionID));
//
//			List<Object[]> tmpList = query.setMaxResults(1).getResultList();
//
//			if (tmpList != null && !tmpList.isEmpty()) {
//				Object[] tmpObject = tmpList.get(0);
//
//				result.add(tmpObject[0]); //appId
//				result.add(tmpObject[1]); //appBranchCode
//
//				String prefPaymentServerSiteIDStr = (String) tmpObject[2]; //prefPaymentServerSiteIDList
//				if (prefPaymentServerSiteIDStr != null) result.add(Arrays.asList(prefPaymentServerSiteIDStr.split(",")));
//			}
//		} catch (RuntimeException e) {
//			logError("Runtime exception raised in getPrefPaymentServerSiteIDList", e);
//			throw e;
//		}
//
//		return result;
//	}

	public int removeTempTran(String appId, String branchCode, String tranId, String timeToken) throws Exception {
		logDebug("==>EntityManagerOnlinePaymentDAO.removeTempTran( appId=" + appId + ", branchCode=" + branchCode
				+ " , tranId=" + tranId + ", timetoken=" + timeToken + ")");
		Query query = m_entityManager.createQuery(DELETE_JPQL_TIME_TOKEN);

		query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, appId);
		query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
		query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranId);
		query.setParameter(SELECT_JPQL_PARAMETER_TIME_TOKEN, timeToken);

		int returnValue = query.executeUpdate();

		logDebug("<==EntityManagerOnlinePaymentDAO.removeTempTran( " + returnValue + ")");

		return returnValue;
	}

	public boolean isRecordInPayTran(String tranId, int attemptNo) throws Exception {
		boolean returnValue = false;
		logDebug("==> EntityManagerOnlinePaymentDAO.isRecordInPayTran( " + tranId + "," + attemptNo + ")");
		try {
			TypedQuery<PayTran> query = m_entityManager.createQuery(SELECT_PAY_TRAN_JPQL, PayTran.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, tranId);
			query.setParameter(SELECT_JPQL_PARAMETER_ATTEMPT_NO, attemptNo);
			List<PayTran> result = query.setMaxResults(1).getResultList();
			if (result != null && result.size() != 0) {
				returnValue = true;
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in isRecordInPayTran", e);
			throw e;
		}
		logDebug("<== EntityManagerOnlinePaymentDAO.isRecordInPayTran( " + returnValue + ")");
		return returnValue;
	}

	public FPSOrderResponse retrieveFPSOrderResponseSignature(String paymentToken) throws Exception {
		FPSOrderResponse fpsOrderResponse = null;
		try {
			Query query = m_entityManager.createQuery(SELECT_PAYMENT_TOKEN_JPQL);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_TOKEN, paymentToken);
			
			List<Object[]> result = query.getResultList();
			
			if(!result.isEmpty()) {
				Object[] objArray = result.get(0);
				fpsOrderResponse = new FPSOrderResponse();
				byte[] fpsOrderResponseSignature = (byte[]) objArray[0];
				fpsOrderResponse.setFPSOrderResponseSignature(new String(fpsOrderResponseSignature, "UTF-8"));
				fpsOrderResponse.setCreateDateTime((Date) objArray[1]);
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in retrieveFPSOrderResponseSignature", e);
			throw e;
		}
		return fpsOrderResponse;
	}

	//public method(s) -- END

	//protected constant(s) -- BEGIN
	//protected constant(s) -- END

	//protected method(s) -- BEGIN
	//protected method(s) -- END

	//private method(s) -- BEGIN
	//private method(s) -- END

	//private data member(s) -- BEGIN
	@Inject	@RMResource
	private EntityManager m_entityManager;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	/**
	 * Select application ID query
	 */
	private final static String SELECT_APP_ID_JPQL = "SELECT m.appId FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m WHERE m.appId =:appId";

	/**
	 * Select application branch code query
	 */
	private final static String SELECT_APP_BRANCH_CODE_JPQL = "SELECT m.appBranchCode FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m WHERE m.appId =:appId AND m.appBranchCode =:appBranchCode";

	/**
	 * Select application branch code query
	 */
	private final static String SELECT_APP_ID_BY_INFO_JPQL = "SELECT m.appBranchCode FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m WHERE m.appId =:appId AND m.appBranchCode =:appBranchCode AND m.payMtd.fiCode=:fiCode AND m.payMtd.paymentMethodCode=:paymentMethodCode";

	/**
	 *	Select application branch code query
	 */
	private final static String SELECT_FI_CODE_FROM_PAY_METHOD_JPQL = 
			" select m.fiCode from hk_gov_gcis_rm_payment_paymentclient_jpa_paymentMethod_PaymentMethod m where m.fiCode =:fiCode and m.paymentMethodCode =:paymentMethodCode";
	/**
	 * Select payment transaction by transaction ID query
	 */
	private final static String SELECT_PAY_TRAN_INFO_BY_TRAN_ID_JPQL = "SELECT p.transactionID, p.applicationRefID, p.applicationID, p.branchCode FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.transactionID=:tranId";

	/**
	 * Select next attempt count by transaction ID query
	 */
	private final static String SELECT_NEXT_ATTEMPT_NO_BY_TRAN_ID_JPQL = "SELECT MAX(p.attemptNo) + 1 FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.transactionID=:tranId";

	/**
	 * Select last attempt count by transaction ID query
	 */
	private final static String SELECT_LAST_ATTEMPT_NO_BY_TRAN_ID_JPQL = "SELECT MAX(p.attemptNo) FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.transactionID=:tranId";

	/**
	 * Select last attempt count by transaction ID query
	 */
	private final static String SELECT_MIN_ATTEMPT_NO_BY_TRAN_ID_JPQL = "SELECT MIN(p.attemptNo) FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.transactionID=:tranId";

	/**
	 * Select list of available payment method query
	 */
	private final static String SELECT_AVAIL_PAYMENT_METHOD_JPQL = "SELECT p.paymentMethodCode FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m JOIN m.payMtd p WHERE m.appId = :appId AND m.appBranchCode = :appBranchCode AND m.currencyCode = :currencyCode AND m.paymentMtdStartDt <= :now AND m.paymentMtdEndDt >= :now AND p.activeInd = 'Y' ORDER BY p.paymentMethodCode DESC";

	/**
	 * Select list of available payment method by payment amount query
	 */
	private final static String SELECT_AVAIL_PAYMENT_METHOD_BY_PAYMENT_AMT_JPQL = "SELECT p.paymentMethodCode FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m JOIN m.payMtd p WHERE m.appId = :appId AND m.appBranchCode = :appBranchCode AND m.currencyCode = :currencyCode AND m.paymentMtdStartDt <= :now AND m.paymentMtdEndDt >= :now AND m.minPaymentAmt <= :paymentAmt AND m.maxPaymentAmt >= :paymentAmt AND p.activeInd = 'Y' ORDER BY p.paymentMethodCode DESC";

	/**
	 * Select list of payment method and its status query
	 */
	private final static String SELECT_PAYMENT_METHOD_STATUS_JPQL = "SELECT p.paymentMethodCode, p.activeInd, m.paymentMtdStartDt, m.paymentMtdEndDt FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant m JOIN m.payMtd p WHERE m.appId = :appId AND m.appBranchCode = :appBranchCode ORDER BY p.paymentMethodCode DESC";

	/**
	 * Select PSDO by payment token
	 */
	private final static String SELECT_PAYMENT_TOKEN_JPQL = " select psdo.signature, psdo.createDt from hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_Psdo psdo where psdo.paymentToken = :paymentToken ";
	
//	/**
//	 * Select list of payment server site ID query
//	 */
//	private final static String SELECT_PREF_PAYMENT_SERVER_SITE_ID_LIST_JPQL = "SELECT p.applicationID, p.branchCode, p.prefPaymentServerSiteIDList FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.transactionID = :tranId AND p.attemptNo = :attemptNo";
//
//	/**
//	 * Select list of receive payment result application url query
//	 */
//	private final static String SELECT_PREF_RECEIVE_PAYMENT_RESULT_APPLICATION_URL_JPQL = "SELECT s.applicationUrl FROM hk_gov_gcis_rm_payment_paymentclient_jpa_site_SiteMap s WHERE s.appId = :appId AND s.appBranchCode = :appBranchCode AND s.siteId = :siteId AND s.activeInd = 'Y'";

	/**
	 * Transaction ID parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_TRAN_ID = "tranId";

	/**
	 * Time token parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_TIME_TOKEN = "timeToken";

	/**
	 * Attempt no parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_ATTEMPT_NO = "attemptNo";

	/**
	 * Application ID parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_APP_ID = "appId";

	/**
	 * Application branch code parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE = "appBranchCode";
	/**
	 * Fi code parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_FI_CODE = "fiCode";

	/**
	 * Payment method code parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE = "paymentMethodCode";
	/**
	 * Currency code parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_CURRENCY_CODE = "currencyCode";

	/**
	 * Payment amount parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_AMT = "paymentAmt";
	
	/**
	 * Payment token parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_TOKEN = "paymentToken";

	/**
	 * Current date parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_NOW = "now";

	/**
	 * Site ID parameter
	 */
	private final static String SELECT_JPQL_PARAMETER_SITE_ID = "siteId";

	private final static String DELETE_JPQL_TIME_TOKEN = "delete from hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_TempTran p "
			+ "where p.appId=:" + SELECT_JPQL_PARAMETER_APP_ID //
			+ " AND p.branchCode = :" + SELECT_JPQL_PARAMETER_APP_BRANCH_CODE //
			+ " AND p.tranId= :" + SELECT_JPQL_PARAMETER_TRAN_ID //
			+ " AND p.timeToken= :" + SELECT_JPQL_PARAMETER_TIME_TOKEN; //

	private final static String SELECT_PAY_TRAN_JPQL = "SELECT m FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran m WHERE m.transactionID =:"
			+ SELECT_JPQL_PARAMETER_TRAN_ID + " and m.attemptNo=:" + SELECT_JPQL_PARAMETER_ATTEMPT_NO;

	//private constant(s) -- END
}
