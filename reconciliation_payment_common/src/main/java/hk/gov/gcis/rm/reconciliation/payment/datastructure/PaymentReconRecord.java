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

import hk.gov.gcis.rm.reconciliation.datastructure.ReconRecord;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;


/**
 * Data structure to hold payment recon record.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2017/05/08 08:36:49  marcus
 * <br/>For mobile payment, add channel type and sub type in the psdr
 * <br/>
 * <br/>Revision 1.7.2.1  2017/05/05 09:31:30  marcus
 * <br/>add channel type and sub type
 * <br/>
 * <br/>Revision 1.7  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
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
public class PaymentReconRecord extends HashMap<String, Object> implements ReconRecord< PaymentReconRecordKey,Object> , Serializable {

	@Serial
	private static final long   serialVersionUID = 1L;
	/**
     * Payment method code
     */
	public static final String  KEY_PAYMENT_METHOD_CODE = "PAYMENT_METHOD_CODE";
	
	/**
     * Financial institution code
     */
	public static final String  KEY_FI_CODE             = "FI_CODE"; 
	
	/**
     * Financial institution link key
     */
	public static final String  KEY_FI_LINK_KEY         = "FI_LINK_KEY";
	
	/**
     * Financial institution trace key
     */
	public static final String  KEY_FI_TRACE_KEY        = "FI_TRACE_KEY";
	
	/**
     * Merchant ID
     */
	public static final String  KEY_MERCHANT_ID         = "MERCHANT_ID";
	
	/**
     * Currency code
     */
	public static final String  KEY_CURRENCY_CODE      	= "CURRENCY_CODE";
	
	/**
     * Payment amount
     */
	public static final String  KEY_PAYMENT_AMOUNT      = "PAYMENT_AMOUNT";
	
	/**
     * Payment status
     */
	public static final String  KEY_PAYMENT_STATUS      = "PAYMENT_STATUS";
	
	/**
     * PSDR transaction date time
     */
	public static final String  KEY_DR_TRAN_DT          = "DR_TRAN_DT";
	
	/**
     * Financial institution transaction date time
     */
	public static final String  KEY_FI_TRAN_DT          = "FI_TRAN_DT";
	
	/**
     * Settlement date
     */
	public static final String  KEY_SETTLEMENT_DATE     = "SETTLEMENT_DATE";
	
	/**
     * Financial institution file ID
     */
	public static final String  KEY_FI_FILE_ID          = "KEY_FI_FILE_ID";
	
	/**
     * Payment ID
     */
	public static final String  KEY_PAYMENT_ID          = "PAYMENT_ID";
	
	/**
     * Application reference ID
     */
	public static final String  KEY_APP_REF_ID          = "APP_REF_ID";
	
	/**
	 * Channel type
	 */
	public static final String KEY_CHANNEL_TYPE = "CHANNEL_TYPE";
	
	/**
	 * Sub type
	 */
	public static final String KEY_SUB_TYPE = "SUB_TYPE";
		
	//PaymentReconRecord Key : Payment Method Code + FI Code + Merchant ID + FI Link Key
	
	/**
	 * Retrieve the key of payment recon record.
	 * @return Key of payment recon record is returned.
	 */
	public PaymentReconRecordKey getKeyValue() {
		return new PaymentReconRecordKey(
			(String)get(KEY_PAYMENT_METHOD_CODE), 
			(String)get(KEY_FI_CODE), 
			(String)get(KEY_MERCHANT_ID),
			(String)get(KEY_FI_LINK_KEY)
		);
	}
	
	/**
	 * Add a field value to the payment recon record.
	 * 
	 * @param fieldName Key field of the payment recon record.
	 * @param fieldValue Value field of the payment recon record.
	 */
	public void putFieldValue(  String fieldName, Object fieldValue ) {
		put(fieldName, fieldValue);
	}
	
	/**
	 * Retrieve record field value by the field name.
	 * 
	 * @param fieldName Key field of the payment recon record.
	 * @return Value field of the payment recon record is returned.
	 */
	public Object getFieldValue( String fieldName ) {
		return get(fieldName);
	}
	
	/**
	 * Generate base64 hash value of the payment recon record.
	 * 
	 */
	public void generateRecordBase64HashValue() {
		//Not applicable to Payment Recon
	}
	
	/**
	 * Retrieve base64 hash value of the payment recon record.
	 * 
	 * @return Base64 hash value the payment recon record is returned.
	 */
	public String getRecordBase64HashValue() {
		//Not applicable to Payment Recon
		return null ;
	}
	
	/**
	 * Retrieve reference date time of the payment recon record.
	 * 
	 * @return Reference date time of the payment recon record is returned.
	 */
	public Date getReferenceDatetime() {
		//Not applicable to Payment Recon
		return null;
	}



	
}
