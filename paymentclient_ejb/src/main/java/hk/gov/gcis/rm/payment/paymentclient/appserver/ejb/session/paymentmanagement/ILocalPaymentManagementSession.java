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
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentmanagement;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import jakarta.ejb.Local;

import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Local business interface to perform payment management business logic.<br>
 * <br>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
@Local
public interface ILocalPaymentManagementSession {

  /**
   * Submit void payment request to EGIS Payment Server (through EGIS messaging).
   *
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param paymentID       	   Payment ID
   * @return Signed PSDO is returned.
   * @throws PaymentException Occurs when void payment request cannot be sent to EGIS Payment Server.
   */
  public hk.gov.gcis.rm.payment.datastructure.VoidResultInfo voidPaymentRequest(String applicationID, String branchCode, String paymentID)
    throws PaymentException;
  
  /**
   * Submit cancel payment request to EGIS Payment Server (through EGIS messaging).
   *
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param paymentID       	   Payment ID
   * @return Signed PSDO is returned.
   * @throws PaymentException Occurs when cancel payment request cannot be sent to EGIS Payment Server.
   */
  public hk.gov.gcis.rm.payment.datastructure.CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
    throws PaymentException;
}
