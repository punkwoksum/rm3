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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Data structure to hold payment recon file.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.8  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:49:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/09 10:32:42  stanley
 * <br/>Remove payment method code and fi Code
 * <br/>
 * <br/>Revision 1.5  2006/07/11 11:33:39  alexis
 * <br/>Modify javadoc comment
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
public class PaymentReconFile implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long     serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	private String                merchantID;
	
	private Date                  settlementDate;
	
	private List<PaymentReconFileDetail>                  paymentReconFileDetails; //$IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<Working as intended> //$IGN_Use_interface_references_to_collection$<Working as intended>
	
	/**
	 * Constructor of payment recon file.
	 */
	public PaymentReconFile() {
		merchantID              = null;  
		settlementDate          = null;
		paymentReconFileDetails = new ArrayList<PaymentReconFileDetail>(); //$IGN_Define_initial_capacities$<Working as intended>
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
	 * Retrieve the payment recon file details.
	 * @return Payment recon file details is returned.
	 */
	public List<PaymentReconFileDetail> getPaymentReconFileDetails() { //$IGN_Use_interface_references_to_collection$<Working as intended>
		return paymentReconFileDetails; //$IGN_Do_not_expose_collection_type_fields$<Working as intended>
	}

	/**
	 * Set the payment recon file details.
	 * @param paymentReconFileDetails Payment recon file details to set.
	 */
	public void setPaymentReconFileDetails(List<PaymentReconFileDetail> paymentReconFileDetails) { //$IGN_Use_interface_references_to_collection$<Working as intended>
		this.paymentReconFileDetails = paymentReconFileDetails;
	}
	
	/**
	 * Add the payment recon file details.
	 * @param newPaymentReconFileDetail New payment recon file details to add.
	 * @return Boolean to indicate the payment recon file details is added
	 */
	public boolean addPaymentReconFileDetail(PaymentReconFileDetail newPaymentReconFileDetail) {
		return paymentReconFileDetails.add(newPaymentReconFileDetail);
	}

	
	/**
	 * Add a list of payment recon file details.
	 * @param newPaymentReconFileDetails List of new payment recon file details to add.
	 * @return Boolean to indicate list of the payment recon file details is added
	 */
	public boolean addPaymentReconFileDetails(List<PaymentReconFileDetail> newPaymentReconFileDetails) { //$IGN_Use_interface_references_to_collection$<Working as intended>
		return paymentReconFileDetails.addAll(newPaymentReconFileDetails);
	}
	
	
	/**
	 * Remove the payment recon file details.
	 * @param oldPaymentReconFileDetail Old payment recon file details to delete.
	 * @return Boolean to indicate the payment recon file details is removed
	 */
	public boolean removePaymentReconFileDetail(PaymentReconFileDetail oldPaymentReconFileDetail) {
		return paymentReconFileDetails.remove(oldPaymentReconFileDetail);
	}
	
	
	/**
	 * Remove a list of payment recon file details.
	 * @param oldPaymentReconFileDetails List of new payment recon file details to remove.
	 * @return Boolean to indicate list of the payment recon file details is removed
	 */
	public boolean removePaymentReconFileDetails(List<PaymentReconFileDetail> oldPaymentReconFileDetails) { //$IGN_Use_interface_references_to_collection$<Working as intended>
		return paymentReconFileDetails.removeAll(oldPaymentReconFileDetails);
	}
	
	/**
	 * Retrieve the settlement date.
	 * @return Settlement date is returned.
	 */
	public Date getSettlementDate() {
		return settlementDate;
	}

	/**
	 * Set the settlement date.
	 * @param settlementDate Settlement date to set.
	 */
	public void setSettlementDate(Date settlementDate) {
		this.settlementDate = settlementDate;
	}
	
}

