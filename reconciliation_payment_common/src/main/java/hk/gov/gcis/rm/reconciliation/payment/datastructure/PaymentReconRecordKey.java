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
 * Data structure to hold payment recon record key.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:49:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:33:39  alexis
 * <br/>Modify javadoc comment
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
public class PaymentReconRecordKey implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long     serialVersionUID = 1L; //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended> //$IGN_Avoid_unread_fields$<Working as intended>
	
	private String                paymentMethodCode;
	
	private String                fiCode;
	
	private String                fiLinkKey;
	
	private String                merchantID;
	
	/**
	 * Constructor of payment recon record key.
	 * 
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	 * @param merchantID Merchant ID
	 * @param fiLinkKey Financial institution link key
	 * 
	 */
	public PaymentReconRecordKey(String paymentMethodCode, String fiCode, String merchantID, String fiLinkKey ) {
		this.paymentMethodCode = paymentMethodCode;
		this.fiCode            = fiCode;
		this.merchantID        = merchantID; 
		this.fiLinkKey         = fiLinkKey;
	}
	
	/**
	 * Retrieve the financial institution code.
	 * @return Financial institution code is returned.
	 */
	public String getFiCode() {
		return this.fiCode;
	}

	/**
	 * Retrieve the financial institution link key.
	 * @return Financial institution link key is returned.
	 */
	public String getFiLinkKey() {
		return this.fiLinkKey;
	}

	/**
	 * Retrieve the payment method code.
	 * @return Payment method code is returned.
	 */
	public String getPaymentMethodCode() {
		return this.paymentMethodCode;
	}
	
	/**
	 * Retrieve the merchant ID.
	 * @return Merchant ID is returned.
	 */
	public String getMerchantID() {
		return this.merchantID;
	}
	
	/**
	 * Compare the two <code>PaymentReconRecordKey</code> objects.
	 * @param other <code>PaymentReconRecordKey</code> object to compare
	 * @return Boolean to indicate if the two objects are equal.
	 */
	public boolean equals(Object other) { //$IGN_Check_for_equality_using_getClass$<Working as intended>
		if ( (this == other ) ) { //$IGN_Use_Equals_Instead_Equality_Operator$<Working as intended>
			return true;
		}
		if ( (other == null ) ) {
			return false;
		}
		if ( !(other instanceof PaymentReconRecordKey) ) {
			return false;
		}
		
		PaymentReconRecordKey castOther = ( PaymentReconRecordKey ) other;  //$IGN_Avoid_casting_without_check$<Working as intended>
	    
		/*
		return ( (this.getPaymentMethodCode()==castOther.getPaymentMethodCode()) || ( this.getPaymentMethodCode()!=null && castOther.getPaymentMethodCode()!=null && this.getPaymentMethodCode().equals(castOther.getPaymentMethodCode()) ) )
			&& ( (this.getFiCode()==castOther.getFiCode()) || ( this.getFiCode()!=null && castOther.getFiCode()!=null && this.getFiCode().equals(castOther.getFiCode()) ) )
			&& ( (this.getMerchantID()==castOther.getMerchantID()) || ( this.getMerchantID()!=null && castOther.getMerchantID()!=null && this.getMerchantID().equals(castOther.getMerchantID()) ) 
			&& ( (this.getFiLinkKey()==castOther.getFiLinkKey()) || ( this.getFiLinkKey()!=null && castOther.getFiLinkKey()!=null && this.getFiLinkKey().equals(castOther.getFiLinkKey()) ) ) );
		*/   
		return   this.getPaymentMethodCode()!=null && castOther.getPaymentMethodCode()!=null && this.getPaymentMethodCode().equals(castOther.getPaymentMethodCode()) 
		&&  this.getFiCode()!=null && castOther.getFiCode()!=null && this.getFiCode().equals(castOther.getFiCode()) 
		&&  this.getMerchantID()!=null && castOther.getMerchantID()!=null && this.getMerchantID().equals(castOther.getMerchantID())  
		&&  this.getFiLinkKey()!=null && castOther.getFiLinkKey()!=null && this.getFiLinkKey().equals(castOther.getFiLinkKey());
	
	 }
	   
	/**
	 * Compute the hash value of the <code>PaymentReconRecordKey</code> object.
	 * 
	 * @return Hash value of this object is returned.
	 */
	public int hashCode() {
	    int result = 17;
	         
	    result = 37 * result + ( getPaymentMethodCode() == null ? 0 : this.getPaymentMethodCode().hashCode() );
	    result = 37 * result + ( getFiCode() == null ? 0 : this.getFiCode().hashCode() );
	    result = 37 * result + ( getMerchantID() == null ? 0 : this.getMerchantID().hashCode() );
	    result = 37 * result + ( getFiLinkKey() == null ? 0 : this.getFiLinkKey().hashCode() );
	   
	    return result;
	}   
	
	
}
