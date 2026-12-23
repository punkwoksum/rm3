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
 * Creation Date: 2008/03/04 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Data structure to hold payment method downtime information.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentMethodDowntimeInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String paymentMethodCode;
  private String fiCode;

  private Date effStartDt;
  private Date effEndDt;
     	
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
   * Retrieve effective start dt
   * @return effective start dt is returned.
   */
  public Date getEffStartDt() {
    return this.effStartDt;
  }

  /**
   * Set the effective start dt
   * @param effStartDt effective start dt to set.
   */
  public void setEffStartDt(Date effStartDt) {
    this.effStartDt = effStartDt;
  }

  /**
   * Retrieve effective end dt
   * @return effective end dt is returned.
   */
  public Date getEffEndDt() {
    return this.effEndDt;
  }

	/**
	 * Set effective end dt
	 * @param effEndDt effective end dt to set.
	 */
  public void setEffEndDt(Date effEndDt) {
    this.effEndDt = effEndDt;
  }
	
}
