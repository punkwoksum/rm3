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

/**
 * Data structure to hold payment manual recon result.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9.2.1  2007/06/15 11:10:20  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.9  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/10/13 06:49:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/07/11 11:54:31  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:34:17  alexis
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
public class PaymentManualReconResult implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long  serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	private String             merchantID;
	
	private String             fiLinkKey;
	
	private String             txDate;
	
	private String             settlementDate;
	
	private String             fiPaymentAmount;
	
	private String             fiPaymentStatus;
	
	private String             psdrPaymentAmount;
	
	private String             psdrPaymentStatus;
	
	private String             errorParty;
	
	private String             refundByBD;
	
	private String             commissionFlag;
	
	private String             remarks;
	
	private String             errorType;
	
	private String             manualReconStatus;
	/**
	 * Retrieve the financial institution link key.
	 * @return Financial institution link key is returned.
	 */
	public String getFiLinkKey() {
		return fiLinkKey;
	}

	/**
	 * Set the financial institution link key.
	 * @param fiLinkKey Financial institution link key to set.
	 */
	public void setFiLinkKey(String fiLinkKey) {
		this.fiLinkKey = fiLinkKey;
	}

	/**
	 * Retrieve the financial institution payment amount.
	 * @return Financial institution payment amount is returned.
	 */
	public String getFiPaymentAmount() {
		return fiPaymentAmount;
	}

	/**
	 * Set the financial institution payment amount.
	 * @param fiPaymentAmount Financial institution payment amount to set.
	 */
	public void setFiPaymentAmount(String fiPaymentAmount) {
		this.fiPaymentAmount = fiPaymentAmount;
	}

	/**
	 * Retrieve the financial institution payment status.
	 * @return Financial institution payment status is returned.
	 */
	public String getFiPaymentStatus() {
		return fiPaymentStatus;
	}

	/**
	 * Set the financial institution payment status.
	 * @param fiPaymentStatus Financial institution payment status to set.
	 */
	public void setFiPaymentStatus(String fiPaymentStatus) {
		this.fiPaymentStatus = fiPaymentStatus;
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
	 * Retrieve the PSDR payment amount.
	 * @return PSDR payment amount is returned.
	 */
	public String getPsdrPaymentAmount() {
		return psdrPaymentAmount;
	}

	/**
	 * Set the PSDR payment amount.
	 * @param psdrPaymentAmount PSDR payment amount to set.
	 */
	public void setPsdrPaymentAmount(String psdrPaymentAmount) {
		this.psdrPaymentAmount = psdrPaymentAmount;
	}

	/**
	 * Retrieve the PSDR payment status.
	 * @return PSDR payment status is returned.
	 */
	public String getPsdrPaymentStatus() {
		return psdrPaymentStatus;
	}

	/**
	 * Set the PSDR payment status.
	 * @param psdrPaymentStatus PSDR payment status to set.
	 */
	public void setPsdrPaymentStatus(String psdrPaymentStatus) {
		this.psdrPaymentStatus = psdrPaymentStatus;
	}

	/**
	 * Retrieve the settlement date.
	 * @return Settlement date is returned.
	 */
	public String getSettlementDate() {
		return settlementDate;
	}

	/**
	 * Set the settlement date.
	 * @param settlementDate Settlement date to set.
	 */
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	/**
	 * Retrieve the transaction date.
	 * @return Transaction date is returned.
	 */
	public String getTxDate() {
		return txDate;
	}

	/**
	 * Set the transaction date.
	 * @param txDate Transaction date to set.
	 */
	public void setTxDate(String txDate) {
		this.txDate = txDate;
	}

	/**
	 * Retrieve the error party.
	 * @return Error party is returned.
	 */
	public String getErrorParty() {
		return errorParty;
	}

	/**
	 * Set the error party.
	 * @param errorParty Error party to set.
	 */
	public void setErrorParty(String errorParty) {
		this.errorParty = errorParty;
	}

	/**
	 * Retrieve the remark.
	 * @return Remark is returned.
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * Set the remark.
	 * @param remarks Remark to set.
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * Retrieve the refund by bureau/department indicator.
	 * @return Refund by bureau/department indicator is returned.
	 */
	public String getRefundByBD() {
		return refundByBD;
	}

	/**
	 * Set the refund by bureau/department indicator.
	 * @param refundByBD Refund by bureau/department indicator to set.
	 */
	public void setRefundByBD(String refundByBD) {
		this.refundByBD = refundByBD;
	}

	/**
	 * Retrieve the commission indicator.
	 * @return commission indicator is returned.
	 */
	public String getCommissionFlag() {
		return commissionFlag;
	}

	/**
	 * Set the commission indicator.
	 * @param commissionFlag commission to set.
	 */
	public void setCommissionFlag(String commissionFlag) {
		this.commissionFlag = commissionFlag;
	}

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
	 * Retrieve the manual recon status.
	 * @return Manual recon status is returned.
	 */
	public String getManualReconStatus() {
		return manualReconStatus;
	}

	/**
	 * Set the manual recon status.
	 * @param manualReconStatus Manual recon status to set.
	 */
	public void setManualReconStatus(String manualReconStatus) {
		this.manualReconStatus = manualReconStatus;
	}
			
}
