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
package hk.gov.gcis.rm.reconciliation.payment.departmental.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import jakarta.inject.Inject;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.reconciliation.IReconResultHandler;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPSDRDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconErrorStatus;

/**
 * Payment reconciliation result handler.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.14  2014/02/24 08:29:52  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.13  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.12  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.10.2.4  2007/07/18 10:33:36  stanley
 * <br/>update exception message
 * <br/>
 * <br/>Revision 1.10.2.3  2007/07/13 11:03:52  stanley
 * <br/>fix: use drTranDt
 * <br/>
 * <br/>Revision 1.10.2.2  2007/07/10 02:13:54  stanley
 * <br/>bug fix: add commission flag
 * <br/>
 * <br/>Revision 1.10.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.10  2007/02/15 04:16:58  stanley
 * <br/>comment out useless APIs and add recon result log
 * <br/>
 * <br/>Revision 1.9  2006/10/09 10:50:32  stanley
 * <br/>remove the FI status to EGIS status mapping logic
 * <br/>
 * <br/>Revision 1.8  2006/08/28 11:15:19  stanley
 * <br/>add PAYMENT_MTD_CODE to PR_FI and PR_FI_CUTOFF table
 * <br/>
 * <br/>Revision 1.7  2006/07/13 11:15:53  stanley
 * <br/>update recon fields on recon exception log
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:31:47  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/07/03 02:32:32  alexis
 * <br/>Bug Fix
 * <br/>
 * <br/>Revision 1.4  2006/06/29 06:46:58  alexis
 * <br/>Close scrollable result set
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:35  alexis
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
public class PaymentReconResultHandler implements IReconResultHandler<PaymentReconRecord> {

	private static Log logger = LogFactory.getLog( PaymentReconResultHandler.class );

	private List<PaymentReconRecord> reconciledRecords  = null;
	private List<PaymentReconRecord[]> mismatchRecords    = null;
	private List<PaymentReconRecord> notInFIRecords     = null;
	private List<PaymentReconRecord> notInPSDRRecords   = null;

	private String fiFileID         = null;
	private String paymentMtdCode   = null;
	private String fiCode           = null;

	@Inject
	private IPaymentReconDAO paymentReconDAO;

	@Inject
	private IPSDRDAO psdrDAO;

	/**
	 * Perform initialization of data access object.
	 *
	 * @param params Input parameters used for initialization
	 */
	public void init(Object[] params) {
		try {
			paymentReconDAO.setRuntimeProperties((Properties) params[0]);

			psdrDAO.setRuntimeProperties((Properties) params[0]);
		} catch (Exception ex) {
			throw new RuntimeException("Exception caught at PaymentReconResultHandler.init(): ", ex);
		}
	}

	/**
	 * Open and start the result handler.
	 *
	 */
	public void open()  {
		mismatchRecords   = new ArrayList<PaymentReconRecord[]>();
		reconciledRecords = new ArrayList<PaymentReconRecord>();
		notInFIRecords    = new ArrayList<PaymentReconRecord>();
		notInPSDRRecords  = new ArrayList<PaymentReconRecord>();
	}

	/**
	 * Close and end the result handler.
	 *
	 */
	public void close()  {
		mismatchRecords   = null;
		reconciledRecords = null;
		notInFIRecords    = null;
		notInPSDRRecords  = null;
	}

	/**
	 * Add mismatched records to the list.
	 * @param recordFromFI FI record details.
	 * @param recordFromPortal PSDR record details.
	 *
	 */
	public void addMismatchRecord( PaymentReconRecord recordFromFI,  PaymentReconRecord recordFromPortal) {
		PaymentReconRecord[] mismatchRecordPair = new PaymentReconRecord[] {recordFromFI, recordFromPortal};
		mismatchRecords.add( mismatchRecordPair );
	}

	/**
	 * Add reconciled records to the list.
	 * @param reconciledRecord reconciled record details.
	 *
	 */
	public void addReconciledRecord(PaymentReconRecord reconciledRecord) {
		reconciledRecords.add( reconciledRecord );
	}

	/**
	 * Add those psdr records without corresponding fi records to the list.
	 * @param recordFromPSDR PSDR record details.
	 *
	 */
	public void addNotInDetailsRecord(PaymentReconRecord recordFromPSDR) {
		notInFIRecords.add( recordFromPSDR );
	}

	/**
	 * Add those fi records without corresponding psdr records to the list.
	 * @param recordFromFi Fi record details.
	 *
	 */
	public void addNotInSummaryRecord(PaymentReconRecord recordFromFi) {
		notInPSDRRecords.add( recordFromFi );
	}

	/**
	 * Get mismatched records.
	 * @return List of mismatched records is returned.
	 *
	 */
	public Collection<PaymentReconRecord[]> getMismatchRecords(){
		return mismatchRecords;
	}

	/**
	 * Get reconciled records.
	 * @return List of reconciled records is returned.
	 *
	 */
	public Collection<PaymentReconRecord> getReconciledRecords() {
		return reconciledRecords;
	}

	/**
	 * Get those fi records without corresponding psdr records
	 * @return List of fi records is returned.
	 *
	 */
	public Collection<PaymentReconRecord> getNotInSummaryRecords() {
		return notInPSDRRecords;
	}

	/**
	 * Get those psdr records without corresponding fi records to the list.
	 * @return List of psdr records is returned.
	 *
	 */
	public Collection<PaymentReconRecord> getNotInDetailsRecords() {
		return notInFIRecords;
	}

	/**
	 * Write the recon result to the database.
	 * <p>
	 * <ol>
	 * <li>Write exception records.</li>
	 * <li>Update psdr recon status.</li>
	 * <li>Delete (logically) those reconciled(completed) records.</li>
	 * <li>Update fi recon log status count.</li>
	 * </ol>
	 * <p>
	 *
	 */
	public void writeBatch() throws Exception {

		try {
			//Create recon exception log
			if (mismatchRecords.size()>0) {
				writeMismatchExceptionRecords(mismatchRecords, getFiFileID());
			}
			if (notInFIRecords.size()>0) {
				writeNotInFiExceptionRecords(notInFIRecords, getFiFileID());
			}
			if (notInPSDRRecords.size()>0) {
				writeNotInPsdrExceptionRecords(notInPSDRRecords, getFiFileID());
			}

			//Update psdr recon status
			updatePSDRStatus( reconciledRecords, mismatchRecords, notInFIRecords );

			//Delete unrecon fi record
			deleteUnreconFiRecords ( reconciledRecords, mismatchRecords, notInPSDRRecords );

			//Update fi recon log status count
			/*
			updatePaymentReconLogCount( reconciledRecords.size(),
					mismatchRecords.size(),
					notInPSDRRecords.size() );
			 */

			if (getFiFileID() != null)
				updatePaymentReconLogCount( getFiFileID() );

			String fiFileID = getFiFileID();
			if (fiFileID == null)
				fiFileID = getFiCode() + "_" + getPaymentMtdCode();

			String logMsg = "Recon Result [" + fiFileID + "]"
					+ " mismatchRecords [" + mismatchRecords.size() + "]"
					+ " notInFIRecords [" + notInFIRecords.size() + "]"
					+ " notInPSDRRecords [" + notInPSDRRecords.size() + "]";

			if (mismatchRecords.size()>0 || notInFIRecords.size()>0 || notInPSDRRecords.size()>0)
				logger.error(logMsg);
			else
				logger.info(logMsg);

		} catch (Exception ex) {
			throw new RuntimeException("Exception caught at PaymentReconResultHandler.writeBatch(): ", ex);
		}


	}

	
	private void writeMismatchExceptionRecords(List<PaymentReconRecord[]> records,  String fiFileID) throws Exception {

		for (int i=0; i<records.size(); i++) {
			PrReconExcpLog excpLog = new PrReconExcpLog();
 

			PaymentReconRecord[] mismatchRecords = records.get(i);

			PaymentReconRecord mismatchRecordsFromFI     = mismatchRecords[0];
			PaymentReconRecord mismatchRecordsFromPortal = mismatchRecords[1];

			excpLog.setPaymentMtdCode(getPaymentMtdCode());
			excpLog.setFiCode(getFiCode());
			excpLog.setMerchantId((String) mismatchRecordsFromPortal.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
			excpLog.setFiLinkKey((String) mismatchRecordsFromPortal.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));
			excpLog.setErrorType(IReconErrorStatus.ERROR_TYPE_MISMATCH);
			excpLog.setAppRefId(
					(String)mismatchRecordsFromPortal.getFieldValue(PaymentReconRecord.KEY_APP_REF_ID)
					);
			excpLog.setCurrencyCode (
					(String)mismatchRecordsFromPortal.getFieldValue(PaymentReconRecord.KEY_CURRENCY_CODE)
					);
			excpLog.setFiTranDt(
					(Date) mismatchRecordsFromFI
					.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT)
					);
			excpLog.setFiTraceKey(
					(String) mismatchRecordsFromFI
					.getFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY)
					);
			excpLog.setSettlementDate(
					(Date) mismatchRecordsFromFI
					.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE)
					);
			excpLog.setFiFileId(fiFileID);
			excpLog.setFiPaymentAmt(
					(Integer)mismatchRecordsFromFI
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT)
					);
			excpLog.setFiPaymentStatus(
					(String) mismatchRecordsFromFI
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS)
					);
			excpLog.setDrPaymentAmt(
					(Integer)mismatchRecordsFromPortal
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT)
					);
			excpLog.setDrPaymentStatus(
					(String) mismatchRecordsFromPortal
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS)
					);
			excpLog.setPaymentId(
					(String) mismatchRecordsFromPortal
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID)
					);
		
			excpLog.setRefundByBD(Character.valueOf('N'));
			excpLog.setCommissionFlag(Character.valueOf('N'));
			excpLog.setManualReconStatus(Character.valueOf('N'));
			excpLog.setManualReconBy(new String(""));
			excpLog.setManualReconDt(null);
			excpLog.setErrorParty(new String(""));
			excpLog.setRemarks(null);

			createOrUpdateReconExcpLog ( excpLog );

		} //end for

	}
	private void writeNotInFiExceptionRecords(List<PaymentReconRecord > records  ,String fiFileID) throws Exception {

		for (int i=0; i<records.size(); i++) {
			PrReconExcpLog excpLog = new PrReconExcpLog();
			PaymentReconRecord notInFIRecords =  records.get(i);
			excpLog.setPaymentMtdCode(getPaymentMtdCode());
			excpLog.setFiCode(getFiCode());
			excpLog.setMerchantId((String) notInFIRecords.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
			excpLog.setFiLinkKey((String) notInFIRecords.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));
			excpLog.setErrorType(IReconErrorStatus.ERROR_TYPE_NOT_IN_FI);
			excpLog.setAppRefId(
					(String)notInFIRecords.getFieldValue(PaymentReconRecord.KEY_APP_REF_ID)
					);
			excpLog.setCurrencyCode (
					(String)notInFIRecords.getFieldValue(PaymentReconRecord.KEY_CURRENCY_CODE)
					);
			excpLog.setFiTranDt(
					(Date) notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_DR_TRAN_DT)
					);
			excpLog.setFiTraceKey(
					(String) notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY)
					);
			excpLog.setSettlementDate(
					(Date) notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE)
					);
			excpLog.setFiFileId(fiFileID);
			excpLog.setDrPaymentAmt(
					(Integer)notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT)
					);
			excpLog.setDrPaymentStatus(
					(String) notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS)
					);
			excpLog.setPaymentId(
					(String) notInFIRecords
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID)
					);
 
			excpLog.setRefundByBD(Character.valueOf('N'));
			excpLog.setCommissionFlag(Character.valueOf('N'));
			excpLog.setManualReconStatus(Character.valueOf('N'));
			excpLog.setManualReconBy(new String(""));
			excpLog.setManualReconDt(null);
			excpLog.setErrorParty(new String(""));
			excpLog.setRemarks(null);

			createOrUpdateReconExcpLog ( excpLog );

		} //end for

	}
		
	private void writeNotInPsdrExceptionRecords(List<PaymentReconRecord > records,  String fiFileID) throws Exception {

		for (int i=0; i<records.size(); i++) {
			PrReconExcpLog excpLog = new PrReconExcpLog();
			PaymentReconRecord notInPSDRRecords = records.get(i);
			excpLog.setPaymentMtdCode(getPaymentMtdCode());
			excpLog.setFiCode(getFiCode());
			excpLog.setMerchantId((String) notInPSDRRecords.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
			excpLog.setFiLinkKey((String) notInPSDRRecords.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));
			excpLog.setErrorType(IReconErrorStatus.ERROR_TYPE_NOT_IN_FI);
			excpLog.setErrorType(IReconErrorStatus.ERROR_TYPE_NOT_IN_PSDR);
			excpLog.setFiTranDt(
					(Date) notInPSDRRecords
					.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT)
					);
			excpLog.setFiTraceKey(
					(String) notInPSDRRecords
					.getFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY)
					);
			excpLog.setSettlementDate(
					(Date) notInPSDRRecords
					.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE)
					);
			excpLog.setFiFileId(fiFileID);
			excpLog.setFiPaymentAmt(
					(Integer)notInPSDRRecords
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT)
					);
			excpLog.setFiPaymentStatus(
					(String) notInPSDRRecords
					.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS)
					);
			excpLog.setRefundByBD(Character.valueOf('N'));
			excpLog.setCommissionFlag(Character.valueOf('N'));
			excpLog.setManualReconStatus(Character.valueOf('N'));
			excpLog.setManualReconBy(new String(""));
			excpLog.setManualReconDt(null);
			excpLog.setErrorParty(new String(""));
			excpLog.setRemarks(null);

			createOrUpdateReconExcpLog ( excpLog );

		} //end for
	}
 

	private void updatePaymentReconLogCount (String fiFileID) throws Exception {
		paymentReconDAO.updatePaymentReconLogCount( fiFileID );
	}



	private void updatePSDRStatus (List<PaymentReconRecord> reconciledRecords, List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInFIRecords) throws Exception {
		psdrDAO.updatePSDRStatusByBatch(reconciledRecords, mismatchRecords, notInFIRecords);
	}

	private void deleteUnreconFiRecords (List<PaymentReconRecord> reconciledRecords, List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInPSDRRecords ) throws Exception {
		paymentReconDAO.deleteUnreconFiRecordByBatch(reconciledRecords, mismatchRecords, notInPSDRRecords );
	}

	private void createOrUpdateReconExcpLog (PrReconExcpLog reconExcpLog) throws Exception {
		if ( reconExcpLog.getSettlementDate() != null ) {
			reconExcpLog.setPaymentCreditDate( paymentReconDAO
					.getPaymentCreditDate(reconExcpLog.getFiCode(), reconExcpLog.getPaymentMtdCode(), reconExcpLog.getSettlementDate() )
					);
		}
		paymentReconDAO.createOrUpdateReconExcpLog ( reconExcpLog );
	}

	/**
	 * Retrieve the financial institution code.
	 * @return Financial institution code is returned.
	 */
	public String getFiCode() {
		return fiCode;
	}

	/**
	 * Set the financial institution code.
	 * @param fiCode Financial institution code to set.
	 */
	public void setFiCode(String fiCode) {
		this.fiCode = fiCode;
	}

	/**
	 * Retrieve the financial institution file ID.
	 * @return Financial institution file ID is returned.
	 */
	public String getFiFileID() {
		return fiFileID;
	}

	/**
	 * Set the financial institution file ID.
	 * @param fiFileID Financial institution file ID to set.
	 */
	public void setFiFileID(String fiFileID) {
		this.fiFileID = fiFileID;
	}

	/**
	 * Retrieve the payment method code.
	 * @return Payment method code is returned.
	 */
	public String getPaymentMtdCode() {
		return paymentMtdCode;
	}

	/**
	 * Set the payment method code.
	 * @param paymentMtdCode Payment method code to set.
	 */
	public void setPaymentMtdCode(String paymentMtdCode) {
		this.paymentMtdCode = paymentMtdCode;
	}

 

	 
}
