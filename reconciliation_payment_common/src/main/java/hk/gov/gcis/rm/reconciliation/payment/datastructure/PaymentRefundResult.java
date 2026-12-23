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
 * Data structure to hold payment refund result.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1.2.1  2007/06/15 11:10:20  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentRefundResult implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long  serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	private String             merchantID;
	
	private String             fiLinkKey;

	private String             fiTraceKey;
	
	private String             txDate;
	
	private String             settlementDate;
	
	private String             fiFileId;
	
	private String             fiPaymentAmount;
		
	private String             refundStatus;
	
	private String             refundBy;
	
	private String             refundAckDate;
	
	private String             remarks;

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
	 * Retrieve the financial institution trace key.
	 * @return Financial institution trace key is returned.
	 */
	public String getFiTraceKey() {
		return fiTraceKey;
	}

	/**
	 * Set the financial institution trace key.
	 * @param fiTraceKey Financial institution trace key to set.
	 */
	public void setFiTraceKey(String fiTraceKey) {
		this.fiTraceKey = fiTraceKey;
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
	 * Retrieve the fi file id.
	 * @return fi file id is returned.
	 */
	public String getFiFileId() {
		return fiFileId;
	}

	/**
	 * Set the fi file id.
	 * @param fiFileId fi file id to set.
	 */
	public void setFiFileId(String fiFileId) {
		this.fiFileId = fiFileId;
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
	 * Retrieve the refund status.
	 * @return Refund status is returned.
	 */
	public String getRefundStatus() {
		return refundStatus;
	}

	/**
	 * Set the refund status.
	 * @param refundStatus Refund status to set.
	 */
	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	/**
	 * Retrieve the refund by entity
	 * @return Refund by entity is returned.
	 */
	public String getRefundBy() {
		return refundBy;
	}

	/**
	 * Set the refund by entity.
	 * @param refundBy Refund by entity to set.
	 */
	public void setRefundBy(String refundBy) {
		this.refundBy = refundBy;
	}

	/**
	 * Retrieve the refund ack date.
	 * @return refund ack date is returned.
	 */
	public String getRefundAckDate() {
		return refundAckDate;
	}

	/**
	 * Set the refund ack date.
	 * @param refundAckDate commission to set.
	 */
	public void setRefundAckDate(String refundAckDate) {
		this.refundAckDate = refundAckDate;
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
					
}
