/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;

/**
 * Stores available payment method request info.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/08/08 09:31:41  stanley
 * <br/>For new payment client kit package
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class AvailPaymentMethodInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  /**
   * Field _paymentMethodCode
   */
  private String _paymentMethodCode;

  /**
   * Field _FICode
   */
  private String _FICode;

  /**
   * Returns the value of field 'FICode'.
   * 
   * @return String
   * @return the value of field 'FICode'.
   */
  public String getFICode() {
    return this._FICode;
  } //-- String getFICode() 

  /**
   * Returns the value of field 'paymentMethodCode'.
   * 
   * @return String
   * @return the value of field 'paymentMethodCode'.
   */
  public String getPaymentMethodCode() {
    return this._paymentMethodCode;
  } //-- String getPaymentMethodCode() 

  /**
   * Sets the value of field 'FICode'.
   * 
   * @param FICode the value of field 'FICode'.
   */
  public void setFICode(String FICode) {
    this._FICode = FICode;
  } //-- void setFICode(String) 

  /**
   * Sets the value of field 'paymentMethodCode'.
   * 
   * @param paymentMethodCode the value of field
   * 'paymentMethodCode'.
   */
  public void setPaymentMethodCode(String paymentMethodCode) {
    this._paymentMethodCode = paymentMethodCode;
  } //-- void setPaymentMethodCode(String) 
    
}
