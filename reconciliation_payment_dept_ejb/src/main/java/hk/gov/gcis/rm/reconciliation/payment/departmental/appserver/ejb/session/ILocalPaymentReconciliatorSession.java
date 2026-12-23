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
 *  Local business interface to perform payment reconciliation.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.5  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.3  2006/07/11 12:18:13  alexis
 *  <br/>Revise javadoc comment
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
public interface ILocalPaymentReconciliatorSession
{
  /**
   * Perform payment reconciliation.
   * <p>
   * <ol>
     * <li>Initialize the reconciliation agent.</li>
     * <li>Start the reconciliation agent and perform payment reconciliation.</li>
     * </ol>
   * <p>
   *
   * @param paymentMethodCode Payment method code
   * @param fiCode FI code
   * @throws Exception Occurs when fails to perform payment reconciliation.
   *
   *
   */
  public void performPaymentReconciliation (String paymentMethodCode, String fiCode) throws Exception;

}