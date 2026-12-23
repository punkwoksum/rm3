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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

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
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.payment.datastructure.FiInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.IFiCodes;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.payment.utils.CurrencyUtils;
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconResult;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundResult;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrRefundLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrUnreconFiRec;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;

/**
 *
 *  Manual reconciliator session bean.<br>
 *  <br>
 *  Operation mode: Online<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.21  2017/06/26 08:21:08  marcus
 *  <br/>for BCMP
 *  <br/>
 *  <br/>Revision 1.20  2017/06/16 06:47:03  shing
 *  <br/>fixed javadoc
 *  <br/>
 *  <br/>Revision 1.19  2014/02/27 09:12:25  kai
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.18  2014/02/21 09:45:55  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.17  2014/02/07 08:45:56  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.16  2013/09/06 06:44:53  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.15  2013/06/19 01:50:50  ericau
 *  <br/>remove coding of SCB and ESD
 *  <br/>
 *  <br/>Revision 1.14  2012/12/28 02:37:05  ericau
 *  <br/>enhancement for new FI - BOC
 *  <br/>
 *  <br/>Revision 1.13  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.11.2.4  2008/02/27 02:16:55  stanley
 *  <br/>handle partial refund
 *  <br/>
 *  <br/>Revision 1.11.2.3  2008/02/20 08:47:05  stanley
 *  <br/>handle partial refund
 *  <br/>
 *  <br/>Revision 1.11.2.2  2007/07/10 02:11:34  stanley
 *  <br/>fix: add commission flag
 *  <br/>
 *  <br/>Revision 1.11.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.11  2007/02/15 10:26:07  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.10  2007/02/15 04:04:38  stanley
 *  <br/>remove weblogic.cluster xdoclet tag
 *  <br/>
 *  <br/>Revision 1.9  2006/12/27 07:29:41  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.8  2006/10/26 07:00:07  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.7  2006/09/05 07:19:34  alexis
 *  <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 *  <br/>
 *  <br/>Revision 1.6  2006/08/02 02:45:39  alexis
 *  <br/>Add audit log of manual reconciliation
 *  <br/>
 *  <br/>Revision 1.5  2006/07/11 11:03:54  stanley
 *  <br/>add errorType and manualReconStatus
 *  <br/>
 *  <br/>Revision 1.4  2006/06/28 04:14:32  alexis
 *  <br/>Update javadoc comment
 *  <br/>
 *  <br/>Revision 1.3  2006/06/08 10:19:30  alexis
 *  <br/>Revise Payment Recon Source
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
@Stateless(name="ManualReconciliatorSessionEJB")
@TransactionManagement( TransactionManagementType.BEAN )
@PermitAll
@RunAs("keyservice_readonly")
public class ManualReconciliatorSessionEJB extends EJBBase implements ILocalManualReconciliatorSession, IManualReconciliatorSession
{
	private Properties     runtimeProperties;

  @Inject
  private IPaymentReconDAO paymentReconDao;

  @Resource
  private UserTransaction utx;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

	/**
	 * Load the necessary properties used in manual reconciliation.
	 *
	 * @throws Exception Occurs when properties cannot be loaded.
	 */
  @PostConstruct
	private void pc() {
		try
		{
			runtimeProperties = getRuntimeProperties();
      paymentReconDao.setRuntimeProperties(runtimeProperties);
		}
		catch (RuntimeException e)
		{
      logError("Runtime exception raised in pc", e);
			throw e;
		}
		catch (Exception e)
		{
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
		}
	}

	/**
	 * Retrieve recon exception records by criteria.
	 *
	 * @param criteria Criteria for retrieving recon exception record used in manual recon.
	 * @return List of exception record satisfying the criteria is returned.
     * @throws Exception Occurs when fails to retrieve exception records.
	 */
	public List<PaymentManualReconResult> getReconExcpLogsByCriteria (PaymentManualReconCriteria criteria) throws Exception {
		try
		{
			List<PrReconExcpLog> tmpResultList = paymentReconDao.getReconExcpLogsByCriteria(criteria);

			List<PaymentManualReconResult> reconResultList = new ArrayList<PaymentManualReconResult>();

			if (tmpResultList != null) {

				for (int i=0; i<tmpResultList.size(); i++) {

					PrReconExcpLog reconExcpLog = tmpResultList.get(i);

					PaymentManualReconResult reconResult = new PaymentManualReconResult();
					reconResult.setMerchantID( reconExcpLog.getMerchantId() );
					reconResult.setFiLinkKey( reconExcpLog.getFiLinkKey() );
					reconResult.setTxDate( DatetimeUtils.formatDate(reconExcpLog.getFiTranDt(), "dd/MM/yyyy HH:mm:ss") );
					reconResult.setSettlementDate( DatetimeUtils.formatDate(reconExcpLog.getSettlementDate(), "dd/MM/yyyy") );

					String currencyCode   = reconExcpLog.getCurrencyCode();
					String currencySymbol;

					if (currencyCode == null) {
						currencyCode = ICurrencyCodes.HKD;
					}
					currencySymbol = 	CurrencyUtils.getCurrencySymbol(currencyCode);

					Integer fiAmount = reconExcpLog.getFiPaymentAmt();
					if (fiAmount == null) {
						reconResult.setFiPaymentAmount( "" );
					} else {
						reconResult.setFiPaymentAmount(
								currencySymbol + " " + PaymentAmountFormatter.getDisplayFormat(fiAmount.intValue())
						);
					}
					if (reconExcpLog.getFiPaymentStatus() == null) {
						reconResult.setFiPaymentStatus( "" );
					}
					else {
						reconResult.setFiPaymentStatus( reconExcpLog.getFiPaymentStatus() );
					}
					Integer psdrAmount = reconExcpLog.getDrPaymentAmt();
					if (psdrAmount == null) {
						reconResult.setPsdrPaymentAmount( "" );
					} else {
						reconResult.setPsdrPaymentAmount(
								currencySymbol + " " + PaymentAmountFormatter.getDisplayFormat(psdrAmount.intValue())
						);
					}
					if (reconExcpLog.getDrPaymentStatus() == null) {
						reconResult.setPsdrPaymentStatus( "" );
					}
					else {
						reconResult.setPsdrPaymentStatus( reconExcpLog.getDrPaymentStatus() );
					}

					reconResult.setErrorParty( reconExcpLog.getErrorParty() );
					reconResult.setRefundByBD( reconExcpLog.getRefundByBD().toString() );
					reconResult.setCommissionFlag ( reconExcpLog.getCommissionFlag().toString() );

					if (reconExcpLog.getRemarks() != null) {
						reconResult.setRemarks(
							new String(reconExcpLog.getRemarks(), "utf-8")
						);
					}

					reconResult.setErrorType( reconExcpLog.getErrorType() );
					reconResult.setManualReconStatus( Character.toString(reconExcpLog.getManualReconStatus()) );
					reconResultList.add(reconResult);
				}
			}
			return reconResultList;

		} catch (Exception ex) {
			logError("Fail to perform manual reconciliation ", ex);
			throw ex;
		}
	}

	/**
	 * Retrieve a recon exception record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment recon record key fields.
	 * @return The recon exception record is returned.
	 * @throws Exception Occurs when fails to retrieve exception record.
	 */
  public PaymentManualReconResult getReconExcpLogByRecordKey (PaymentReconRecordKey key) throws Exception {

		try
		{
			List<PrReconExcpLog> tmpResultList = paymentReconDao.getReconExcpLogByRecordKey(key);

			PaymentManualReconResult reconResult = new PaymentManualReconResult();

			if (tmpResultList != null && tmpResultList.size() > 0) {

				PrReconExcpLog reconExcpLog = (PrReconExcpLog)tmpResultList.get(0);

				reconResult.setMerchantID( reconExcpLog.getMerchantId() );
				reconResult.setFiLinkKey( reconExcpLog.getFiLinkKey() );
				reconResult.setTxDate( DatetimeUtils.formatDate(reconExcpLog.getFiTranDt(), "dd/MM/yyyy HH:mm:ss") );
				reconResult.setSettlementDate( DatetimeUtils.formatDate(reconExcpLog.getSettlementDate(), "dd/MM/yyyy") );

				String currencyCode   = reconExcpLog.getCurrencyCode();
				String currencySymbol;

				if (currencyCode == null) {
					currencyCode = ICurrencyCodes.HKD;
				}
				currencySymbol = 	CurrencyUtils.getCurrencySymbol(currencyCode);

				Integer fiAmount = reconExcpLog.getFiPaymentAmt();
				if (fiAmount == null) {
					reconResult.setFiPaymentAmount( "" );
				} else {
					reconResult.setFiPaymentAmount(
							currencySymbol + " " + PaymentAmountFormatter.getDisplayFormat(fiAmount.intValue())
					);
				}
				if (reconExcpLog.getFiPaymentStatus() == null) {
					reconResult.setFiPaymentStatus( "" );
				}
				else {
					reconResult.setFiPaymentStatus( reconExcpLog.getFiPaymentStatus() );
				}
				Integer psdrAmount = reconExcpLog.getDrPaymentAmt();
				if (psdrAmount == null) {
					reconResult.setPsdrPaymentAmount( "" );
				} else {
					reconResult.setPsdrPaymentAmount(
							currencySymbol + " " + PaymentAmountFormatter.getDisplayFormat(psdrAmount.intValue())
					);
				}
				if (reconExcpLog.getDrPaymentStatus() == null) {
					reconResult.setPsdrPaymentStatus( "" );
				}
				else {
					reconResult.setPsdrPaymentStatus( reconExcpLog.getDrPaymentStatus() );
				}

				reconResult.setErrorParty( reconExcpLog.getErrorParty() );
				reconResult.setRefundByBD( reconExcpLog.getRefundByBD().toString() );
				reconResult.setCommissionFlag ( reconExcpLog.getCommissionFlag().toString() );

				if (reconExcpLog.getRemarks() != null) {
					reconResult.setRemarks(
						new String(reconExcpLog.getRemarks(), "utf-8")
					);
				}

				reconResult.setErrorType( reconExcpLog.getErrorType() );
				reconResult.setManualReconStatus( Character.toString(reconExcpLog.getManualReconStatus()) );
			}

			return reconResult;

		} catch (Exception ex) {
			logError("Fail to perform manual reconciliation ", ex);
      throw ex;
		}
	}

	/**
	 * Mark the recon exception record as manually reconciled.
	 *
	 * @param key Payment recon record key fields.
	 * @param errorParty Party responsible for the exception.
	 * @param refundByBD Refund by BD indicator.
	 * @param remarks Remarks filled in for this manual reconciled record.
	 * @param manualReconBy Person to perform manual reconciliation.
	 * @param commissionFlag Included in commission calculation indicator.
	 * @throws Exception Occurs when fails to mark manual reconciled record.
	 */
  public void markManualReconciledStatus (PaymentReconRecordKey key, String errorParty, String refundByBD, String remarks, String manualReconBy, String commissionFlag) throws Exception {

		try
		{
			logInfo  ( "[Manual reconciliation audit log]  payment method code : " + key.getPaymentMethodCode() + ", " +
				"fi code : "  + key.getFiCode()    + ", "  +
				"merchant ID : "  + key.getMerchantID() + ", "  +
				"fi link key : "  + key.getFiLinkKey()  + ", "  +
				"responsible party : " + errorParty + ", "  +
				"refund by BD indicator : " + refundByBD + ", "  +
				"commission flag : " + commissionFlag + ", "  +
				"remarks : " + remarks + ", "  +
				"manual reconciliation by : " + manualReconBy + ", "  +
				"manual reconciliation date : " + DatetimeUtils.formatDate(new Date(), "dd/MM/yyyy HH:mm:ss")
			);

			utx.begin();
			paymentReconDao.markManualReconciledStatus(key, errorParty, refundByBD, remarks, manualReconBy, commissionFlag);
			utx.commit();

		} catch (Exception ex) {
			logError("Fail to perform manual reconciliation ", ex);
			try {
				utx.rollback();
			} catch (Exception ex2) {
				logError("Fail to rollback jta tx ", ex2);
			}
      throw ex;
		}
	}

	/**
	 * Get all payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get all payment method and financial institution.
	 *
	 */
  public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo () throws Exception {
		List<PaymentMethodFiInfo> result = new ArrayList<PaymentMethodFiInfo>();
		try {
			List<FiInfo> allFis =  paymentReconDao.getAllFi();

			if ( allFis!= null ) {
				for (int i=0; i<allFis.size(); i++) {
					PaymentMethodFiInfo paymentMethodFiInfo = new PaymentMethodFiInfo();

					FiInfo fiInfo = (FiInfo)allFis.get(i);
					paymentMethodFiInfo.setFiCode( fiInfo.getFiCode() );
					paymentMethodFiInfo.setFiName( fiInfo.getFiName() );
					paymentMethodFiInfo.setPaymentMethodInfoList(
						paymentReconDao.getPaymentMethodByFi( fiInfo.getFiCode() )
					);

					result.add( paymentMethodFiInfo );
				}
			}

			return result;
		} catch (Exception ex) {

      logError("Exception caught at getAllPaymentMethodFiInfo()", ex);
      throw ex;
		}
	}

	/**
	 * Get credit card payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get credit card payment method and financial institution.
	 *
	 */
  public List<PaymentMethodFiInfo> getCreditCardPaymentMethodFiInfo () throws Exception {
		List<PaymentMethodFiInfo> result = new ArrayList<PaymentMethodFiInfo>();
		try {

			// get BOCI credit payment method information
			String[] fiCodeList = {IFiCodes.BOCI, IFiCodes.BCMP};
			String[] paymentMtdCodeList = {IPaymentMethodCodes.METHOD_CODE_02, IPaymentMethodCodes.METHOD_CODE_03};
			List <FiInfo> allFis = paymentReconDao.getFiByFiCodePaymentMtdCode(fiCodeList, paymentMtdCodeList);
 

			if ( allFis!= null ) {
				for (int i=0; i<allFis.size(); i++) {
					PaymentMethodFiInfo paymentMethodFiInfo = new PaymentMethodFiInfo();

					FiInfo fiInfo = allFis.get(i);
					paymentMethodFiInfo.setFiCode( fiInfo.getFiCode() );
					paymentMethodFiInfo.setFiName( fiInfo.getFiName() );
					paymentMethodFiInfo.setPaymentMethodInfoList(
							paymentReconDao.getPaymentMethodByFi( fiInfo.getFiCode() )
					);

					result.add( paymentMethodFiInfo );
				}
			}

			return result;
		} catch (Exception ex) {
      logError("Exception caught at getCreditCardPaymentMethodFiInfo()", ex);
      throw ex;
		}
	}

	/**
	 * Retrieve refund records by criteria.
	 *
	 * @param criteria Criteria for retrieving refund record.
	 * @return List of exception record satisfying the criteria is returned.
   * @throws Exception Occurs when fails to retrieve records.
	 */
  public List<PaymentRefundResult> getRefundLogsByCriteria (PaymentRefundCriteria criteria) throws Exception {
		try
		{
			List<PrRefundLog> tmpResultList = paymentReconDao.getRefundLogsByCriteria(criteria);

			List<PaymentRefundResult> reconResultList = new ArrayList<PaymentRefundResult>();

			if (tmpResultList != null) {

				for (int i=0; i<tmpResultList.size(); i++) {

					PrRefundLog refundLog = (PrRefundLog)tmpResultList.get(i);

					PaymentRefundResult refundResult = new PaymentRefundResult();
					refundResult.setMerchantID( refundLog.getMerchantId() );
					refundResult.setFiLinkKey( refundLog.getFiLinkKey() );
					refundResult.setTxDate( DatetimeUtils.formatDate(refundLog.getFiTranDt(), "dd/MM/yyyy HH:mm:ss") );
					refundResult.setSettlementDate( DatetimeUtils.formatDate(refundLog.getSettlementDate(), "dd/MM/yyyy") );

					Integer fiAmount = refundLog.getPaymentAmt();
					refundResult.setFiPaymentAmount( fiAmount.toString() );

					if (refundLog.getFiTraceKey() == null) {
						refundResult.setFiTraceKey( "" );
					} else {
						refundResult.setFiTraceKey( refundLog.getFiTraceKey() );
					}

					if (refundLog.getFiFileId() == null) {
						refundResult.setFiFileId( "" );
					}	else {
						refundResult.setFiFileId( refundLog.getFiFileId() );
					}

					refundResult.setRefundStatus( Character.toString(refundLog.getRefundStatus()) );

					if (refundLog.getRefundBy() == null) {
						refundResult.setRefundBy( "" );
					}	else {
						refundResult.setRefundBy( refundLog.getRefundBy() );
					}

					if (refundLog.getRefundAckDate() == null) {
						refundResult.setRefundAckDate( "" );
					} else {
						refundResult.setRefundAckDate( DatetimeUtils.formatDate(refundLog.getRefundAckDate(), "dd/MM/yyyy") );
					}

					if (refundLog.getRemarks() != null) {
						refundResult.setRemarks(
							new String(refundLog.getRemarks(), "utf-8")
						);
					}
					reconResultList.add(refundResult);
				}
			}
			return reconResultList;

		} catch (Exception ex) {
			logError("Fail to perform refund operation ", ex);
      throw ex;
		}
	}

	/**
	 * Retrieve a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 * @return The refund record is returned.
   * @throws Exception Occurs when fails to retrieve exception record.
	 */
  public PaymentRefundResult getRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception {
		try
		{
			List<PrRefundLog> tmpResultList = paymentReconDao.getRefundLogByRecordKey(key);

			PaymentRefundResult refundResult = null;

			if (tmpResultList != null && tmpResultList.size() > 0) {

				refundResult = new PaymentRefundResult();

				PrRefundLog refundLog = (PrRefundLog)tmpResultList.get(0);

				refundResult.setMerchantID( refundLog.getMerchantId() );
				refundResult.setFiLinkKey( refundLog.getFiLinkKey() );
				refundResult.setTxDate( DatetimeUtils.formatDate(refundLog.getFiTranDt(), "dd/MM/yyyy HH:mm:ss") );
				refundResult.setSettlementDate( DatetimeUtils.formatDate(refundLog.getSettlementDate(), "dd/MM/yyyy") );

				Integer fiAmount = refundLog.getPaymentAmt();
				refundResult.setFiPaymentAmount( fiAmount.toString() );

				if (refundLog.getFiTraceKey() == null) {
					refundResult.setFiTraceKey( "" );
				} else {
					refundResult.setFiTraceKey( refundLog.getFiTraceKey() );
				}

				if (refundLog.getFiFileId() == null) {
					refundResult.setFiFileId( "" );
				}	else {
					refundResult.setFiFileId( refundLog.getFiFileId() );
				}

				refundResult.setRefundStatus( Character.toString(refundLog.getRefundStatus()) );

				if (refundLog.getRefundBy() == null) {
					refundResult.setRefundBy( "" );
				}	else {
					refundResult.setRefundBy( refundLog.getRefundBy() );
				}

				if (refundLog.getRefundAckDate() == null) {
					refundResult.setRefundAckDate( "" );
				} else {
					refundResult.setRefundAckDate( DatetimeUtils.formatDate(refundLog.getRefundAckDate(), "dd/MM/yyyy") );
				}

				if (refundLog.getRemarks() != null) {
					refundResult.setRemarks(
						new String(refundLog.getRemarks(), "utf-8")
					);
				}
			}

			return refundResult;

		} catch (Exception ex) {
			logError("Fail to perform refund operation ", ex);
      throw ex;
		}
	}

	/**
	 * Create or update the refund record.
	 *
	 * @param key Payment refund record key fields.
	 * @param result Payment refund record detail fields.
	 * @return A boolean indicating whether the refund record is newly created is returned.
   * @throws Exception Occurs when fails to mark reconciled record.
	 *
	 */
  public boolean createOrUpdateRefundLog (PaymentReconRecordKey key, PaymentRefundResult result) throws Exception {
		try
		{
			logInfo  ( "[Refund audit log]  payment method code : " + key.getPaymentMethodCode() + ", " +
				"fi code : "  + key.getFiCode()    + ", "  +
				"merchant ID : "  + key.getMerchantID() + ", "  +
				"fi link key : "  + key.getFiLinkKey()  + ", "  +
				"fi trace key : " + result.getFiTraceKey() + ", "  +
				"refund amount : " + result.getFiPaymentAmount() + ", "  +
				"refund status : " + result.getRefundStatus() + ", "  +
				"refund by : " + result.getRefundBy() + ", "  +
				"refund ack date : " + result.getRefundAckDate() + ", "  +
				"remarks : " + result.getRemarks()
			);

			PrRefundLog refundLog = new PrRefundLog();
			refundLog.setPaymentMtdCode( key.getPaymentMethodCode() );
			refundLog.setFiCode( key.getFiCode() );
			refundLog.setMerchantId( key.getMerchantID() );
			refundLog.setFiLinkKey( key.getFiLinkKey() );

			// usable on insert case only
			refundLog.setFiFileId( result.getFiFileId() );
			refundLog.setFiTranDt( new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").parse(result.getTxDate()) );
			refundLog.setFiTraceKey( result.getFiTraceKey() );
			refundLog.setSettlementDate( new SimpleDateFormat("dd/MM/yyyy").parse(result.getSettlementDate()) );
			refundLog.setPaymentAmt( Integer.valueOf(result.getFiPaymentAmount()) );

			// usable on insert/update case
			refundLog.setRefundStatus( "Y".equalsIgnoreCase(result.getRefundStatus()) ? Character.valueOf('Y') : Character.valueOf('N'));
			refundLog.setRefundBy( result.getRefundBy() );
			if (result.getRefundAckDate() != null && !"".equals(result.getRefundAckDate())) {
				refundLog.setRefundAckDate( new SimpleDateFormat("dd/MM/yyyy").parse(result.getRefundAckDate()) );
			}
			refundLog.setRemarks( result.getRemarks().getBytes( "utf-8" ) );

			utx.begin();
			boolean isNew = paymentReconDao.createOrUpdateRefundLog(refundLog);
			utx.commit();

			return isNew;
		} catch (Exception ex) {
			logError("Fail to perform refund operation ", ex);
			try {
				utx.rollback();
			} catch (Exception ex2) {
				logError("Fail to rollback jta tx ", ex2);
			}
      throw ex;
		}
	}

	/**
	 * Prepared a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 * @return The prepared refund record is returned.
   * @throws Exception Occurs when fails to retrieve exception record.
	 */
  public PaymentRefundResult prepareRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception {
		try
		{
			List<PrUnreconFiRec> tmpResultList = paymentReconDao.getUnreconFiRecordByRecordKey(key);

			PaymentRefundResult refundResult = null;

			if (tmpResultList != null && tmpResultList.size() > 0) {

				refundResult = new PaymentRefundResult();

				PrUnreconFiRec unreconFiRecs = (PrUnreconFiRec) tmpResultList.get(0);

				refundResult.setMerchantID( unreconFiRecs.getMerchantId() );
				refundResult.setFiLinkKey( unreconFiRecs.getFiLinkKey() );

				if (unreconFiRecs.getFiTranDt() == null) {
					refundResult.setTxDate( "" );
				} else {
					refundResult.setTxDate( DatetimeUtils.formatDate(unreconFiRecs.getFiTranDt(), "dd/MM/yyyy HH:mm:ss") );
				}

				if (unreconFiRecs.getSettlementDate() == null) {
					refundResult.setSettlementDate( "" );
				} else {
					refundResult.setSettlementDate( DatetimeUtils.formatDate(unreconFiRecs.getSettlementDate(), "dd/MM/yyyy") );
				}

				Integer fiAmount = unreconFiRecs.getPaymentAmt();
				refundResult.setFiPaymentAmount( fiAmount.toString() );

				if (unreconFiRecs.getFiTraceKey() == null) {
					refundResult.setFiTraceKey( "" );
				} else {
					refundResult.setFiTraceKey( unreconFiRecs.getFiTraceKey() );
				}

				if (unreconFiRecs.getFiFileId() == null) {
					refundResult.setFiFileId( "" );
				}	else {
					refundResult.setFiFileId( unreconFiRecs.getFiFileId() );
				}

				refundResult.setRefundStatus( "Y" );
				refundResult.setRefundBy( "" );
				refundResult.setRefundAckDate( "" );
				refundResult.setRemarks( "" );

			}
			return refundResult;
		} catch (Exception ex) {
			logError("Fail to perform refund operation ", ex);
      throw ex;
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
}


