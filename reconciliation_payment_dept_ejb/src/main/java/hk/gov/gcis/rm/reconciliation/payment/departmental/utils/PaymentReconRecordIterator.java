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

import hk.gov.gcis.rm.reconciliation.IReconRecordIterator;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrUnreconFiRec;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.inject.Inject;

/**
 * Payment reconciliation record iterator.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2014/02/24 08:29:52  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.7  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.5  2006/10/09 10:50:32  stanley
 * <br/>remove the FI status to EGIS status mapping logic
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:31:47  alexis
 * <br/>Modify javadoc comment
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
public class PaymentReconRecordIterator implements IReconRecordIterator<PaymentReconRecord> {

	private int currentIndex;
	private List<PaymentReconRecord> allFiRecords ;

	@Inject
	private IPaymentReconDAO paymentReconDAO;

	/**
	 * Retrieve and cache fi recon records.
	 *
	 */
	public void open() {
		currentIndex = 0;
		allFiRecords = new ArrayList<PaymentReconRecord>();

		try {
			List<PrUnreconFiRec> unreconFIRecordList = paymentReconDAO
					.getUnreconFiRecordsByPaymentMtdFiCode (getPaymentMtdCode(), getFiCode());

			for (int i=0; i<unreconFIRecordList.size(); i++) {

				PrUnreconFiRec unreconFiRec = unreconFIRecordList.get(i);

				PaymentReconRecord reconRecord = new PaymentReconRecord();
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE, getPaymentMtdCode());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_CODE,             getFiCode());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY,         unreconFiRec.getFiLinkKey());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY,        unreconFiRec.getFiTraceKey());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_MERCHANT_ID,         unreconFiRec.getMerchantId());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_CURRENCY_CODE,       null);
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT,      unreconFiRec.getPaymentAmt());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS,      unreconFiRec.getPaymentStatus());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_DR_TRAN_DT,          null);
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT,          unreconFiRec.getFiTranDt());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE,     unreconFiRec.getSettlementDate());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_FILE_ID,          unreconFiRec.getFiFileId());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_ID,          null);
				reconRecord.putFieldValue(PaymentReconRecord.KEY_APP_REF_ID,          null);

				allFiRecords.add(reconRecord);
			}
		} catch (Exception ex) {
			throw new RuntimeException("Exception caught at PaymentReconRecordIterator.open(): ", ex);
		}
	}

	/**
	 * Clean up fi record cache and reset current index
	 *
	 */
	public void close() {
		currentIndex = 0;
		allFiRecords = null;
	}

	/**
	 * Retrieve fi recon records from cache.
	 *
	 * @param  noOfRecords Maximum number of fi records to be fetched.
	 * @return List of fi recon records is returned.
	 */
	public Collection<PaymentReconRecord> getNextRecords (int noOfRecords) {

		List<PaymentReconRecord> results = new ArrayList<PaymentReconRecord>();

		if (currentIndex>=allFiRecords.size()) return results;

		int limit = Math.min(currentIndex + noOfRecords, allFiRecords.size());

		results = allFiRecords.subList(currentIndex, limit);

		currentIndex = limit;

		return results;

	}

	/**
	 * Retrieve the batch reference.
	 * @return Batch reference is returned.
	 */
	public String getBatchReference() {
		return null;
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

	private String paymentMtdCode;

	private String fiCode;

}
