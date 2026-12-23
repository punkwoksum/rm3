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

import hk.gov.gcis.rm.reconciliation.IReconRecordMatcher;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;

/**
 * Payment reconciliation matcher which matches PSDR records with FI recon records.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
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
public class PaymentReconMatcher implements IReconRecordMatcher<PaymentReconRecord> {
	
	
	/**
	 * Match those FI records with PSDR records. 
	 * <p>
	 * <ol>
	 * <li>Retrieve PSDR record payment status and payment amount.</li>
     * <li>Retrieve Fi record payment status and payment amount.</li>
     * <li>Check if payment status and payment amount of two records are matched.</li>
     * </ol>
	 * <p> 
	 *  
	 * @param fiReconRecord Financial institution payment recon record
	 * @param psRecord PSDR payment recon record
	 * @return A boolean indicating whether the two records are matched is returned. 
	 */
	public boolean match (PaymentReconRecord fiReconRecord, PaymentReconRecord psRecord) {
		
		//PS Payment Status
		String psPaymentStatus   =  (String)psRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS);
		
		//PS Payment Amount
		Integer psPaymentAmount  = 	(Integer)psRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT);
		
		// FI Payment Status		
		String fiPaymentStatus   = (String)fiReconRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS);
		
		// FI Payment Amount
		Integer fiPaymentAmount  = (Integer)fiReconRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT);
						
		return psPaymentStatus.equals( fiPaymentStatus ) && 
			psPaymentAmount.intValue() == fiPaymentAmount.intValue();
		
	}
	
}
