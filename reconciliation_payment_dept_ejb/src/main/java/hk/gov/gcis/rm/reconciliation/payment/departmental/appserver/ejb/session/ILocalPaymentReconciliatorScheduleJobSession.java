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
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session;

import jakarta.ejb.Local;

/**
 *  Local business interface to schedule payment reconciliation job.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.5  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.3  2006/10/19 07:38:49  alexis
 *  <br/>AppPerfect recommendations
 *  <br/>
 *  <br/>Revision 1.2  2006/06/08 10:19:30  alexis
 *  <br/>Revise Payment Recon Source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 *
 */
@Local
public interface ILocalPaymentReconciliatorScheduleJobSession
{
  /**
   * Schedule payment reconciliation job.
   * @param paymentMethodCode Payment method code
   * @param fiCode  Fi code
   * @throws Exception Occurs when the payment reconciliation job cannot be scheduled successfully
   */
  public void schedulePaymentReconciliatorScheduleJob(String paymentMethodCode, String fiCode)  throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

  /**
   * Unschedule payment reconciliation job.
   * @param paymentMethodCode Payment method code
   * @param fiCode  Fi code
   * @throws Exception Occurs when the payment reconciliation job cannot be unscheduled successfully
   */
  public void unschedulePaymentReconciliatorScheduleJob(String paymentMethodCode, String fiCode) throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
}
