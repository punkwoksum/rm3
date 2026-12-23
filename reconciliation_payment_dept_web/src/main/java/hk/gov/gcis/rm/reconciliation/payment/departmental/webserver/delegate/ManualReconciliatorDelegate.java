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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundResult;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconResult;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppConstants.GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames.PROPERTY_NAME_MANUAL_RECONCILIATOR_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IManualReconciliatorSession;

import java.util.List;
import java.util.Properties;

import javax.naming.InitialContext;

/**
 * Manual reconciliator delegate.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2014/03/20 09:57:03  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.10  2014/03/13 11:03:38  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.9  2014/02/07 09:44:55  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.8  2011/08/29 03:24:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.6.2.1  2007/06/15 11:19:04  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.6  2006/11/03 07:42:28  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/09/05 07:21:29  alexis
 * <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 * <br/>
 * <br/>Revision 1.4  2006/07/06 03:27:48  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.3  2006/06/28 04:16:00  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:13  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:57:57  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class ManualReconciliatorDelegate {

private IManualReconciliatorSession manualReconciliator = null;

	/**
	 * Constructor of manual reconciliator delegate.
	 *
	 */
	public ManualReconciliatorDelegate() throws Exception
	{
		init( null );
	}

	/**
	 * Constructor of manual reconciliator delegate.
	 *
	 * @param props Runtime properties
	 */
	public ManualReconciliatorDelegate( Properties props ) throws Exception
	{
		init( props );
	}

	private void init( Properties props ) throws Exception
	{
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String manualReconciliatorJNDIName = properties.getProperty(PROPERTY_NAME_MANUAL_RECONCILIATOR_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "ManualReconciliatorSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IManualReconciliatorSession");
      manualReconciliator = (IManualReconciliatorSession) context.lookup(manualReconciliatorJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
	}

	/**
	 * Retrieve recon exception records by criteria.
	 *
	 * @param key Payment recon record key fields.
	 * @return List of exception record satisfying the criteria is returned.
	 * @throws Exception Occurs when fails to retrieve exception records.
	 */
	public PaymentManualReconResult getReconExcpLogByRecordKey (PaymentReconRecordKey key) throws Exception {
		return manualReconciliator.getReconExcpLogByRecordKey(key);
	}

	/**
	 * Retrieve a recon exception record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param criteria Payment recon record criteria
	 * @return Recon exception records are returned.
	 * @throws Exception Occurs when fails to retrieve exception record.
	 */
	public List<PaymentManualReconResult> getReconExcpLogsByCritieria (PaymentManualReconCriteria criteria) throws Exception {
		return manualReconciliator.getReconExcpLogsByCriteria(criteria);
	}

	/**
	 * Mark the recon exception record as manually reconciled.
	 *
	 * @param key Payment recon record key fields.
	 * @param errorParty Party responsible for the exception.
	 * @param refundByBD Refund by B/D indicator.
	 * @param remarks Remarks filled in for this manual reconciled record.
	 * @param manualReconBy Person to perform manual reconciliation.
	 * @param commissionFlag Included in commission calculation indicator.
	 * @throws Exception Occurs when fails to mark manual reconcilied record.
	  */
	public void markManualReconciledStatus (PaymentReconRecordKey key, String errorParty, String refundByBD, String remarks, String manualReconBy, String commissionFlag) throws Exception {
		manualReconciliator.markManualReconciledStatus(key, errorParty, refundByBD, remarks, manualReconBy, commissionFlag);
	}

	/**
	 * Get credit card payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
	 * @throws Exception Occurs when fails to get credit card payment method and financial institution.
	 *
	 */
	public List<PaymentMethodFiInfo> getCreditCardPaymentMethodFiInfo () throws Exception {
		return manualReconciliator.getCreditCardPaymentMethodFiInfo();
	}

	/**
	 * Get all payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
	 * @throws Exception Occurs when fails to get all payment method and financial institution.
	 *
	 */
	public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo () throws Exception {
		return manualReconciliator.getAllPaymentMethodFiInfo();
	}


	/**
	 * Retrieve refund records by criteria.
	 *
	 * @param criteria Criteria for retrieving refund record.
	 * @return List of exception record satisfying the criteria is returned.
	 * @throws Exception Occurs when fails to mark manual reconcilied record.
	 */
	public List<PaymentRefundResult>  getRefundLogsByCriteria (PaymentRefundCriteria criteria) throws Exception {
		return manualReconciliator.getRefundLogsByCriteria(criteria);
	}

	/**
	 * Retrieve a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 * @return The refund record is returned.
	 * @throws Exception Occurs when fails to mark manual reconcilied record.
	 */
	public PaymentRefundResult getRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception {
		return manualReconciliator.getRefundLogByRecordKey(key);
	}

	/**
	 * Create or update the refund record.
	 *
	 * @param key Payment refund record key fields.
	 * @param result Payment refund record detail fields.
	 * @return A boolean indicating whether the refund record is newly created is returned.
	 * @throws Exception Occurs when fails to mark manual reconcilied record.
	 *
	 */
	public boolean createOrUpdateRefundLog (PaymentReconRecordKey key, PaymentRefundResult result) throws Exception {
		return manualReconciliator.createOrUpdateRefundLog(key, result);
	}

	/**
	 * Prepared a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 * @return The prepared refund record is returned.
	 * @throws EJBException Occurs when fails to retrieve exception record.
	 */
	public PaymentRefundResult prepareRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception {
		return manualReconciliator.prepareRefundLogByRecordKey(key);
	}

}
