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
package hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinestatusenquiry.jpa;

import java.nio.charset.Charset;
import java.util.ArrayList;
//import Java standard package(s) -- BEGIN
import java.util.List;

import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinestatusenquiry.IOnlineStatusEnquiryDAO;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
//import internal library package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranSummary;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.Psdr;
//import module package(s) -- END
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;

/**
 * Implementation of online status enquiry data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.8  2017/08/25 09:09:16  marcus
 * store can_retry and reject_reason into pa_pos_pay_tran
 *
 * Revision 1.7  2017/08/22 08:16:50  marcus
 * store can_retry and reject_reason into pa_pos_pay_tran
 *
 * Revision 1.6  2017/07/31 06:43:17  marcus
 * fix payment amount problem
 *
 * Revision 1.5  2017/06/13 09:26:10  marcus
 * add enquirePaymentStatusHistory
 *
 *
 * Revision 1.3.2.1  2017/04/28 09:28:47  marcus
 * add selectedChannelType and selectedSubType
 *
 * Revision 1.3  2014/10/09 09:37:56  kai
 * Align JPA beans property names to that of old RM entity beans
 *
 * Revision 1.2  2014/08/26 05:17:46  lawman
 * to castor 1.3.3
 *
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerOnlineStatusEnquiryDAO extends DAOBase implements IOnlineStatusEnquiryDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor of online status enquiry data access object
   */
  public EntityManagerOnlineStatusEnquiryDAO() {}

  /**
   * Enquire payment status from Portal System.
   * <p>
   * <ol>
   * <li>Get payment status from Portal System database</li>
   * </ol>
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   *
   * @return PSDR is returned
   *
   * @throws Exception Occurs when there is database related error.
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID) throws Exception {
    List<PayTran> result = null;
    PSDR psdr = new PSDR();

    try {
      TypedQuery<PayTran> query = m_entityManager.createQuery(SELECT_PAYMENT_STATUS_BY_APP_REF_ID_JPQL, PayTran.class);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_REF_ID, applicationRefID);

      result = query.setMaxResults(1).getResultList();

      PayTran payTran = null;

      if (result != null && !result.isEmpty()) {
        payTran = result.get(0);
        psdr.setTransactionID(payTran.getTransactionID());
        psdr.setAttemptNo( payTran.getAttemptNo());
        psdr.setApplicationID(payTran.getApplicationID());
        psdr.setBranchCode(payTran.getBranchCode());
        psdr.setApplicationRefID(payTran.getApplicationRefID());
        psdr.setCurrencyCode(payTran.getCurrencyCode());
        psdr.setPaymentAmount(PaymentAmountFormatter.getOriginalPaymentAmount( payTran.getPaymentAmount()));
        psdr.setLocale(payTran.getLocale());
        psdr.setPaymentID(payTran.getPaymentID());
        psdr.setPaymentStatus(payTran.getPaymentStatus());
        psdr.setSelectedFiCode(payTran.getSelectedFiCode());
        psdr.setSelectedPaymentMethodCode(payTran.getSelectedPaymentMethodCode());
        psdr.setSelectedChannelType(payTran.getSelectedChannelType());
        psdr.setSelectedSubType(payTran.getSelectedSubType());        
        psdr.setMerchantID(payTran.getMerchantID());
        psdr.setBrandName(payTran.getBrandName());
        psdr.setResponseCode(payTran.getResponseCode());
        psdr.setFiLinkKey(payTran.getFiLinkKey());
        psdr.setFiTraceKey(payTran.getFiTraceKey());
        psdr.setPsdrGenDateTime(payTran.getPsdrGenDateTime());
		if(payTran.getCanRetry()==1){
			psdr.setCanRetry(true);
		}
		psdr.setRejectReason(payTran.getRejectReason());
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in enquirePaymentStatus", e);
      throw e;
    }

    return psdr;
  }
  /**
   * Enquire payment status full history from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   *
   * @return List of PSDR is returned
   *
   * @throws Exception Occurs when there is database related error.
   */
  @Override
	public List<PSDR> enquirePaymentStatusHistory(String applicationID, String branchCode, String applicationRefID)
			throws Exception {
		List<PayTran> result = null;
		List<PSDR> returnValue = new ArrayList<PSDR>();

		try {
			TypedQuery<PayTran> query = m_entityManager.createQuery(SELECT_PAYMENT_STATUS_BY_APP_REF_ID_JPQL,
					PayTran.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_REF_ID, applicationRefID);

			result = query.getResultList();

			if (result != null) {
				for (PayTran payTran : result) {
					PSDR psdr = new PSDR();
					psdr.setTransactionID(payTran.getTransactionID());
					psdr.setAttemptNo(payTran.getAttemptNo());
					psdr.setApplicationID(payTran.getApplicationID());
					psdr.setBranchCode(payTran.getBranchCode());
					psdr.setApplicationRefID(payTran.getApplicationRefID());
					psdr.setCurrencyCode(payTran.getCurrencyCode());
			        psdr.setPaymentAmount(PaymentAmountFormatter.getOriginalPaymentAmount( payTran.getPaymentAmount()));
					psdr.setLocale(payTran.getLocale());
					psdr.setPaymentID(payTran.getPaymentID());
					psdr.setPaymentStatus(payTran.getPaymentStatus());
					psdr.setSelectedFiCode(payTran.getSelectedFiCode());
					psdr.setSelectedPaymentMethodCode(payTran.getSelectedPaymentMethodCode());
					psdr.setSelectedChannelType(payTran.getSelectedChannelType());
					psdr.setSelectedSubType(payTran.getSelectedSubType());
					psdr.setMerchantID(payTran.getMerchantID());
					psdr.setBrandName(payTran.getBrandName());
					psdr.setResponseCode(payTran.getResponseCode());
					psdr.setFiLinkKey(payTran.getFiLinkKey());
					psdr.setFiTraceKey(payTran.getFiTraceKey());
					psdr.setPsdrGenDateTime(payTran.getPsdrGenDateTime());
					if(payTran.getCanRetry()==1){
						psdr.setCanRetry(true);
					}
					psdr.setRejectReason(payTran.getRejectReason());
					returnValue.add(psdr);
				}
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in enquirePaymentStatus", e);
			throw e;
		}

		return returnValue;
	}
  
	@Override
	public PSDR enquirePaymentStatus(String transactionID, String receiptToken, boolean dataOnly) throws Exception {
		List<Psdr> result = null;
		PSDR returnValue = null;

		try {
			TypedQuery<Psdr> query = m_entityManager
					.createQuery(SELECT_PAYMENT_STATUS_BY_TRAN_ID_AND_RECEIVE_TOKEN_JPQL, Psdr.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, transactionID);
			query.setParameter(SELECT_JPQL_PARAMETER_RECEIPT_TOKEN, receiptToken);
			result = query.setMaxResults(1).getResultList();

			PayTran payTran = null;

			if (result != null && !result.isEmpty()) {
				Psdr psdr = result.get(0);
				if (psdr != null) {
					logDebug("find psdr");
					payTran = psdr.getPayTran();

					if (payTran != null) {
						logDebug("find related payTran");
						returnValue = new PSDR();
						returnValue.setTransactionID(payTran.getTransactionID());
						returnValue.setAttemptNo(payTran.getAttemptNo());
						returnValue.setApplicationID(payTran.getApplicationID());
						returnValue.setBranchCode(payTran.getBranchCode());
						returnValue.setApplicationRefID(payTran.getApplicationRefID());
						returnValue.setCurrencyCode(payTran.getCurrencyCode());
						returnValue.setPaymentAmount(
								PaymentAmountFormatter.getOriginalPaymentAmount(payTran.getPaymentAmount()));
						returnValue.setLocale(payTran.getLocale());
						returnValue.setPaymentID(payTran.getPaymentID());
						returnValue.setPaymentStatus(payTran.getPaymentStatus());
						returnValue.setSelectedFiCode(payTran.getSelectedFiCode());
						returnValue.setSelectedPaymentMethodCode(payTran.getSelectedPaymentMethodCode());
						returnValue.setSelectedChannelType(payTran.getSelectedChannelType());
						returnValue.setSelectedSubType(payTran.getSelectedSubType());
						returnValue.setMerchantID(payTran.getMerchantID());
						returnValue.setBrandName(payTran.getBrandName());
						returnValue.setResponseCode(payTran.getResponseCode());
						returnValue.setFiLinkKey(payTran.getFiLinkKey());
						returnValue.setFiTraceKey(payTran.getFiTraceKey());
						returnValue.setPsdrGenDateTime(payTran.getPsdrGenDateTime());
						if (payTran.getCanRetry() == 1) {
							returnValue.setCanRetry(true);
						}
						returnValue.setRejectReason(payTran.getRejectReason());
						
						//find the html and xml file
						if (dataOnly == false) {
							PayTranSummary payTranSummary = this.enquirePaymentTranSummary(payTran.getTransactionID() , payTran.getAttemptNo());
							if(payTranSummary!=null){
								if(payTranSummary.getPaymentSummaryHTML()!=null){
									returnValue.setPaymentSummaryHTML(new String(payTranSummary.getPaymentSummaryHTML(),UTF8_CHARSET));
								}
								if(payTranSummary.getPaymentSummaryXML()!=null){
									returnValue.setPaymentSummaryXML(new String(payTranSummary.getPaymentSummaryXML(),UTF8_CHARSET));
								}
							}
						}
						
					}else{
						//can't find related payTran
					}
				}else{
					//can't find psdr
				}
			}
		} catch (RuntimeException e) {
			e.printStackTrace();
			logError("Runtime exception raised in enquirePaymentStatus", e);
			throw e;
		}
 
		return returnValue;
	}
	
	
	private PayTranSummary enquirePaymentTranSummary(String transactionId, Integer attemptNo) throws Exception {
		List<PayTranSummary> result = null;
		PayTranSummary returnValue = null;

		try {
			TypedQuery<PayTranSummary> query = m_entityManager.createQuery(SELECT_PAY_TRAN_SUMMARY_JPQL,
					PayTranSummary.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, transactionId);
			query.setParameter(SELECT_JPQL_PARAMETER_ATTEMPT_NO, attemptNo);
			result = query.setMaxResults(1).getResultList();

			if (result != null && !result.isEmpty()) {
				returnValue = result.get(0);
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in enquirePaymentStatus", e);
			throw e;
		}

		return returnValue;
	}
	
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;
  //private data member(s) -- END

  //private constant(s) -- BEGIN

  /**
   * Application ID parameter
   */
  private final static String SELECT_JPQL_PARAMETER_APP_ID = "appId";

  /**
   * Application branch code parameter
   */
  private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE = "appBranchCode";

  /**
   * Application reference ID parameter
   */
  private final static String SELECT_JPQL_PARAMETER_APP_REF_ID = "appRefId";
  
  /**
   * Transaction ID parameter
   */
  private final static String SELECT_JPQL_PARAMETER_TRAN_ID         = "tranId";
	
  /**
   * Receipt token parameter
   */
  private final static String SELECT_JPQL_PARAMETER_RECEIPT_TOKEN   = "receiptToken";
  
  /**
   * Attempt number parameter
   */
  private final static String SELECT_JPQL_PARAMETER_ATTEMPT_NO = "attemptNo";
  //private constant(s) -- END
  
  private final Charset UTF8_CHARSET = Charset.forName("UTF-8");


  /**
   * Select payment status by application reference ID query
   */
  private final static String SELECT_PAYMENT_STATUS_BY_APP_REF_ID_JPQL = "SELECT p FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran p WHERE p.applicationID =:"+SELECT_JPQL_PARAMETER_APP_ID+" AND p.branchCode =:"+SELECT_JPQL_PARAMETER_APP_BRANCH_CODE+" AND p.applicationRefID =:"+SELECT_JPQL_PARAMETER_APP_REF_ID+" ORDER BY p.psdoGenDateTime DESC";

  private final static String SELECT_PAYMENT_STATUS_BY_TRAN_ID_AND_RECEIVE_TOKEN_JPQL = 
			" select p from hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_Psdr p where p.payTran.transactionID =:"+SELECT_JPQL_PARAMETER_TRAN_ID+" and p.receiptToken =:"+SELECT_JPQL_PARAMETER_RECEIPT_TOKEN;

  private final static String SELECT_PAY_TRAN_SUMMARY_JPQL = 
			" select p from hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTranSummary p where p.payTran.transactionID =:"+SELECT_JPQL_PARAMETER_TRAN_ID+" and p.payTran.attemptNo =:"+SELECT_JPQL_PARAMETER_ATTEMPT_NO;

}
