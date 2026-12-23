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
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao;

import java.util.Date;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrRefundLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrUnreconFiRec;

/**
 * Interface of payment recon data access object.<br>
 * <br>	
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2017/06/26 08:22:37  marcus
 * <br/>specify the list generic type
 * <br/>
 * <br/>Revision 1.10  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.9  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.7.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.7  2007/02/15 04:16:39  stanley
 * <br/>comment out useless APIs
 * <br/>
 * <br/>Revision 1.6  2007/01/08 08:52:24  alexis
 * <br/>change getLastReconRecTxDt by payment mtd code and fi code
 * <br/>
 * <br/>Revision 1.5  2006/09/15 06:12:47  alexis
 * <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:15:10  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:34  alexis
 * <br/>Revise Payment Recon Source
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
public interface IPaymentReconDAO extends IPaymentReconCommonDAO {

	//PR_RECON_LOG

	/**
	 * Create or update the recon log.
	 *
	 * @param reconLog Recon log details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateReconLog (PrReconLog reconLog) throws Exception ;

	/**
	 * Update the recon process status.
	 *
	 * @param fiFileID Fi file ID
	 * @param processStatus Recon process log status
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateReconLogStatus (String fiFileID, String processStatus)  throws Exception ;

	/**
	 * Update the payment recon summary count for each fi file (the record count is retrieved in database).
	 *
	 * @param fiFileID Fi file ID
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePaymentReconLogCount (String fiFileID)  throws Exception ;

	/**
	 * Update the unreconciled record count for a particular fi file.
	 *
	 * @param fiFileID Fi file ID
	 * @param unreconciledRecordsCount Unreconciled record count
	 * @throws Exception Occurs when there is database related error.
	 */
/*
	public void updateUnreconciledRecordLogCount (String fiFileID, int unreconciledRecordsCount )  throws Exception ;
*/

	/**
	 * Get recon status for a particular fi file.
	 *
	 * @param fiFileID Fi file ID
	 * @return The recon status is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
/*
	public String getReconStatusByFiFileID(String fiFileID)  throws Exception ;
*/

	/**
	 * Create or update unreconciled fi record.
	 *
	 * @param unreconFiRec Unreconciled fi record details.
	 * @return A boolean indicating whether the fi record is newly created is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean createOrUpdateUnreconFiRecord (PrUnreconFiRec unreconFiRec)  throws Exception ;

	/**
	 * Batch delete fi records (logical delete) in unreconciled table.
	 * @param reconciledRecords Reconciled records
	 * @param mismatchRecords Mismatched records
	 * @param notInPSDRRecords PSDR without fi records
	 * @throws Exception Occurs when there is database related error.
	 */
	public void deleteUnreconFiRecordByBatch (List<PaymentReconRecord> reconciledRecords, List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInPSDRRecords)  throws Exception ;
	
	/**
	 * Get fi records in unreconciled table for payment reconciliation.
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Fi code
	 * @return List of fi records in unreconciled table is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrUnreconFiRec> getUnreconFiRecordsByPaymentMtdFiCode (String paymentMtdCode, String fiCode)  throws Exception ;


	/**
	 * Get last reconciled record's transaction datetime.
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Fi code
	 * @return Last reconciled record's transaction datetime is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getLastReconRecTxDt(String paymentMtdCode, String fiCode)  throws Exception ;

	//PR_RECON_EXCP_LOG

	/**
	 * Create or update the recon exception log.
	 *
	 * @param reconExcpLog Recon exception log details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateReconExcpLog (PrReconExcpLog reconExcpLog)  throws Exception ;

	/**
	 * Get recon exception logs by criteria.
	 *
	 * @param criteria Criteria used to retrieve the exception log
	 * @return List of recon exception logs is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getReconExcpLogsByCriteria (PaymentManualReconCriteria criteria) throws Exception ;

	/**
	 * Get recon exception logs by record key fields.
	 *
	 * @param key Payment recon record key fields
	 * @return List of recon exception logs is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getReconExcpLogByRecordKey (PaymentReconRecordKey key) throws Exception ;

	/**
	 * Mark the recon exception record as manually reconciled.
	 *
	 * @param key Payment recon record key fields.
	 * @param errorParty Party responsible for the exception.
	 * @param refundByBD Refund by BD indicator.
	 * @param remarks Remarks filled in for this manual reconciled record.
	 * @param manualReconBy Person to perform manual reconciliation.
	 * @param commissionFlag Included in commission calculation indicator.
	 * @throws Exception Occurs when there is database related error.
	 *
	 */
	public void markManualReconciledStatus (PaymentReconRecordKey key, String errorParty, String refundByBD, String remarks, String manualReconBy, String commissionFlag) throws Exception ;

	/**
	 * Retrieve refund records by criteria.
	 *
	 * @param criteria Criteria for retrieving refund record.
	 * @return List of exception record satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrRefundLog> getRefundLogsByCriteria (PaymentRefundCriteria criteria) throws Exception ;

	/**
	 * Retrieve a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 * @return The refund record is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrRefundLog> getRefundLogByRecordKey (PaymentReconRecordKey key) throws Exception ;

	/**
	 * Create or update the refund record.
	 *
	 * @param refundLog Payment refund record details
	 * @return A boolean indicating whether the refund record is newly created is returned.
	 * @throws Exception Occurs when there is database related error.
	 *
	 */
	public boolean createOrUpdateRefundLog (PrRefundLog refundLog) throws Exception ;

	/**
	 * Get unrecon fi rec by record key fields.
	 *
	 * @param key Payment recon record key fields
	 * @return List of unrecon fi rec is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrUnreconFiRec> getUnreconFiRecordByRecordKey (PaymentReconRecordKey key) throws Exception ;

}
