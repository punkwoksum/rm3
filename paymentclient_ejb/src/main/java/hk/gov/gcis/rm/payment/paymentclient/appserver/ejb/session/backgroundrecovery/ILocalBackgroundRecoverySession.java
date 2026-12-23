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

package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery;

import jakarta.ejb.Local;

import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Local business interface to perform background recovery business logic.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:05  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:43:21  alexis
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
@Local
public interface ILocalBackgroundRecoverySession {

  /**
   * Enquire payment status from EGIS Payment Server to perform background recovery.
   *
   * @throws PaymentException Occurs when payment status cannot be enquired through EGIS Payment Server
   */
  public void enquirePaymentStatusFromPaymentServer()
    throws PaymentException;

  /**
   * Schedule background recovery job.
   *
   * @throws PaymentException Occurs job cannot be scheduled.
   */
  public void scheduleBackgroundRecoveryJob()
    throws PaymentException;

  /**
   * Unschedule background recovery job.
   *
   * @throws PaymentException Occurs job cannot be unscheduled.
   */
  public void unscheduleBackgroundRecoveryJob()
    throws PaymentException;
}
