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
 * Data structure to hold payment method information.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:55  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:36  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentMethodInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String paymentMethodCode;
  private String paymentMethodName;
  private String fiCode;
	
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
   * Retrieve the payment method name.
   * @return Payment method name is returned.
   */
  public String getPaymentMethodName() {
    return paymentMethodName;
  }
	
  /**
   * Set the payment method name.
   * @param paymentMethodName Payment method name to set.
   */
  public void setPaymentMethodName(String paymentMethodName) {
    this.paymentMethodName = paymentMethodName;
  }
	
}
