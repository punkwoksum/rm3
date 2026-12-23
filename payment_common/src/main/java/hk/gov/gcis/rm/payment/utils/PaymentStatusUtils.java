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
package hk.gov.gcis.rm.payment.utils;

import hk.gov.gcis.rm.payment.types.IPaymentStatus;

/**
 * Utility to perform payemnt status checking.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1.2.1  2007/05/21 07:53:34  alexis
 * <br/>EGIS CS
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
public final class PaymentStatusUtils {
	
  private PaymentStatusUtils() {}
	
  /**
   * Utility method to check if the payment status is in intermediate state.
   *  
   * @param paymentStatus Payment status
   * @return Boolean to show whether the payment status is in intermediate state 
   */
  public static boolean isIntermediatePaymentState(String paymentStatus) {
    return ( paymentStatus == null || paymentStatus.length() == 0 ) || IPaymentStatus.IN_PROGRESS.equalsIgnoreCase(paymentStatus)
      || IPaymentStatus.PAYMENT_SERVER_ERROR.equalsIgnoreCase(paymentStatus)
      || IPaymentStatus.FI_ERROR.equalsIgnoreCase(paymentStatus) || IPaymentStatus.TEMP_UNAVAILABLE.equalsIgnoreCase(paymentStatus);
  }
	
  /**
   * Utility method to check if the payment status is in final state.
   *  
   * @param paymentStatus Payment status
   * @return Boolean to show whether the payment status is in final state 
   */
  public static boolean isFinalPaymentState(String paymentStatus) {
    return !isIntermediatePaymentState(paymentStatus);
  }
	
}
