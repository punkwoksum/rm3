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
package hk.gov.gcis.rm.reconciliation.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Data structure to hold payment manual recon criteria.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:49:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:36:58  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/07/11 11:03:01  stanley
 * <br/>add errorType and manualReconStatus
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:13:43  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/08 05:44:26  alexis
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
public class PaymentManualReconCriteria implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>
	
	@Serial
	private static final long   serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	private Date                txDateFrom;
	
	private Date                txDateTo;
	
	private String              paymentMethodCode;
	
	private String              fiCode;
	
	private String              merchantID;
	
	private String              errorType;
	
	private String              manualReconStatus;

	/**
	 * Retrieve the error type.
	 * @return Error type is returned.
	 */
	public String getErrorType() {
		return errorType;
	}

	/**
	 * Set the error type.
	 * @param errorType Error type to set.
	 */
	public void setErrorType(String errorType) {
		this.errorType = errorType;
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
	 * Retrieve the manually reconciled indicator.
	 * 
	 * @return Manually reconciled status is returned.
	 */
	public String getManualReconStatus() {
		return manualReconStatus;
	}

	/**
	 * Set the manually reconciled status.
	 * 
	 * @param manualReconStatus Manually reconciled status to set.
	 */
	public void setManualReconStatus(String manualReconStatus) {
		this.manualReconStatus = manualReconStatus;
	}

	/**
	 * Retrieve the merchant ID.
	 * @return Merchant ID is returned.
	 */
	public String getMerchantID() {
		return merchantID;
	}

	/**
	 * Set the merchant ID.
	 * @param merchantID Merchant ID to set.
	 */
	public void setMerchantID(String merchantID) {
		this.merchantID = merchantID;
	}

	/**
	 * Retrieve the payment method code.
	 * @return Payment method code is returned.
	 */
	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	/**
	 * Set the payment method code.
	 * @param paymentMethodCode Payment method code to set.
	 */
	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	/**
	 * Retrieve the transaction from date.
	 * @return Transaction from date is returned.
	 */
	public Date getTxDateFrom() {
		return txDateFrom;
	}

	/**
	 * Set the transaction from date.
	 * @param txDateFrom Transaction from date to set.
	 */
	public void setTxDateFrom(Date txDateFrom) {
		this.txDateFrom = txDateFrom;
	}

	/**
	 * Retrieve the transaction to date.
	 * @return Transaction to date is returned.
	 */
	public Date getTxDateTo() {
		return txDateTo;
	}

	/**
	 * Set the transaction to date.
	 * @param txDateTo Transaction to date to set.
	 */
	public void setTxDateTo(Date txDateTo) {
		this.txDateTo = txDateTo;
	}

	
}
