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

import java.util.Collection;
import java.util.Date;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdrImpLog;

/**
 * Interface of psdr data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.7  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2006/11/03 07:42:11  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/09/15 06:12:47  alexis
 * <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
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
public interface IPSDRDAO extends IPaymentReconCommonDAO
{
	//PR_PSDR

	/**
	 * Create or update PSDR record.
	 *
	 * @param psdr PSDR details
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean createOrUpdatePSDR (PrPsdr psdr) throws Exception ;

	/**
	 * Batch Update PSDR recon status.
	 *
	 * @param reconciledRecords Reconciled records
	 * @param mismatchRecords Mismatched records
	 * @param notInPSDRRecords FI without PSDR records
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRStatusByBatch (List<PaymentReconRecord> reconciledRecords, List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInPSDRRecords) throws Exception ;

	/**
	 * Get PSDR records by fi link keys.
	 *
	 * @param recordKeys List recon record key fields
	 * @return List of PSDR records by fi link keys is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPsdr> getPSDRByFiLinkKeys (Collection<PaymentReconRecordKey> recordKeys) throws Exception ;

	/**
	 * Get overdue unreconciled PSDR records.
	 *
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Fi code
	 * @param cutOffThresholdDatetime Cutoff threshold datetime
	 * @return List of overdue unreconciled PSDR records is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPsdr> getOverdueUnreconciledPSDRRecord( String paymentMtdCode, String fiCode, Date cutOffThresholdDatetime  ) throws Exception ;

	//PR_PSDR_IMP_LOG

	/**
	 * Create or update PSDR import log.
	 *
	 * @param importLog PSDR import log details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdatePSDRImportLog (PrPsdrImpLog importLog) throws Exception ;

	/**
	 * Update PSDR import log record count.
	 *
	 * @param importBatchID PSDR import batch ID
	 * @param importStatus PSDR import batch status
	 * @param recordCount PSDR import record count
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRImportLogStatusRecordCount (String importBatchID, String importStatus, int recordCount) throws Exception ;

	/**
	 * Update PSDR import log status.
	 *
	 * @param importBatchID PSDR import batch ID
	 * @param importStatus PSDR import batch status
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRImportLogStatus (String importBatchID, String importStatus) throws Exception ;

	/**
	 * Get PSDR import log status of a particular batch.
	 *
	 * @param importBatchID PSDR import batch ID
	 * @return Import log status is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public String getPSDRImportLogStatusByBatchID(String importBatchID)  throws Exception ;

}
