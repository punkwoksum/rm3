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

import jakarta.ejb.Remote;

/**
 *  Business interface to import FI recon file.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.4  2014/02/07 08:50:30  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.6  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.4  2006/07/11 12:18:14  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.3  2006/06/28 04:14:32  alexis
 *  <br/>Update javadoc comment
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
@Remote
public interface IFIReconFileImporterSession
{
  /**
   * Download and import fi recon file to Departmental System.
   *
   * @param paymentMethodCode Payment method code
   * @param fiCode FI code
   * @throws Exception Occurs when fails to download or import fi recon file.
   */
  public void importFIReconFile (String paymentMethodCode, String fiCode) throws Exception;
}
