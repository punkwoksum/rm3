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
import java.util.Date;

/**
 * Data structure to hold payment method availability status.<br>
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
 * <br/>Revision 1.3  2006/06/08 07:43:01  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:09:04  alexis
 * <br/>Revise Payment Source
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

public class PaymentMethodAvailStatusInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String paymentMethodCode;

  private String fiCode;
	 
  private char activeInd;
	
  private Date statusUpdateDateTime;

  /**
   * Retrieve the active indicator.
   * @return Active indicator is returned.
   */
  public char getActiveInd() {
    return activeInd;
  }

  /**
   * Set the active indicator. 
   * @param activeInd Active indicator to set.
   */
  public void setActiveInd(char activeInd) {
    this.activeInd = activeInd;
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
   * Retrieve the status update datetime.
   * @return Status update datetime is returned.
   */
  public Date getStatusUpdateDateTime() {
    return statusUpdateDateTime;
  }

  /**
   * Set the status update datetime.
   * @param statusUpdateDateTime Status update datetime to set.
   */
  public void setStatusUpdateDateTime(Date statusUpdateDateTime) {
    this.statusUpdateDateTime = statusUpdateDateTime;
  }

}

