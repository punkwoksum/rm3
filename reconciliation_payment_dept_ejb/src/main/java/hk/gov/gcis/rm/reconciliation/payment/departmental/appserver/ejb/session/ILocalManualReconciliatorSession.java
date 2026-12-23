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

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundResult;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconResult;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;

import java.util.List;

import jakarta.ejb.Local;

/**
 *  Local business interface to perform manual reconciliation.<br>
 *  <br>
 *  Operation mode: Online<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.4  2014/02/07 08:50:30  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.6  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.4.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.4  2006/09/05 07:19:34  alexis
 *  <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 *  <br/>
 *  <br/>Revision 1.3  2006/06/28 04:14:32  alexis
 *  <br/>Update javadoc comment
 *  <br/>
 *  <br/>Revision 1.2  2006/06/08 10:19:30  alexis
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
 *
 */
@Local
public interface ILocalManualReconciliatorSession
{
  /**
   * Retrieve recon exception records by criteria.
   *
   * @param criteria Criteria for retrieving recon exception record used in manual recon.
   * @return List of exception record satisfying the criteria is returned.
   * @throws Exception Occurs when fails to retrieve exception records.
   *
   */
  public List<PaymentManualReconResult> getReconExcpLogsByCriteria (PaymentManualReconCriteria criteria) throws Exception;

  /**
   * Retrieve a recon exception record by key fields (payment method code, fi code, fi link key and merchant ID).
   *
   * @param key Payment recon record key fields.
   * @return The recon exception record is returned.
   * @throws Exception Occurs when fails to retrieve exception record.
   */
  public PaymentManualReconResult getReconExcpLogByRecordKey (PaymentReconRecordKey key) throws Exception;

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
   *
   */
  public void markManualReconciledStatus (PaymentReconRecordKey key, String errorParty, String refundByBD, String remarks, String manualReconBy, String commissionFlag) throws Exception;

  /**
   * Get credit card payment method and financial institution information.
   *
   * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get credit card payment method and financial institution.
   *
   */
  public List<PaymentMethodFiInfo> getCreditCardPaymentMethodFiInfo () throws Exception;

  /**
   * Get all payment method and financial institution information.
   *
   * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get all payment method and financial institution.
   *
   */
  public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo () throws Exception;

  /**
   * Retrieve refund records by criteria.
   *
   * @param criteria Criteria for retrieving refund record.
   * @return List of exception record satisfying the criteria is returned.
   * @throws Exception Occurs when fails to retrieve records.
   */
  public List<PaymentRefundResult> getRefundLogsByCriteria (PaymentRefundCriteria criteria) throws Exception;

  /**
   * Retrieve a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
   *
   * @param key Payment refund record key fields.
   * @return The refund record is returned.
   * @throws Exception Occurs when fails to retrieve exception record.
   */
  public PaymentRefundResult getRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception;

  /**
   * Create or update the refund record.
   *
   * @param key Payment refund record key fields.
   * @param result Payment refund record detail fields.
   * @return A boolean indicating whether the refund record is newly created is returned.
   * @throws Exception Occurs when fails to mark refundciled record.
   *
   */
  public boolean createOrUpdateRefundLog (PaymentReconRecordKey key, PaymentRefundResult result) throws Exception;

  /**
   * Prepared a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
   *
   * @param key Payment refund record key fields.
   * @return The prepared refund record is returned.
   * @throws Exception Occurs when fails to retrieve exception record.
   */
  public PaymentRefundResult prepareRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception;

}