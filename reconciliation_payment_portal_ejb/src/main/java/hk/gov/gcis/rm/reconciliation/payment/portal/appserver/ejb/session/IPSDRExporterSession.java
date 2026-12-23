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
package hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session;

import jakarta.ejb.Remote;

/**
 *
 *  Business interface of PSDR Exporter.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.7  2011/08/29 06:06:17  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.5  2006/07/11 12:49:53  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.4  2006/07/03 04:29:07  alexis
 *  <br/>Separate export and send psdr file to two proceses.
 *  <br/>
 *  <br/>Revision 1.3  2006/06/15 10:43:21  edmond
 *  <br/>Rename SCOPES to EGIS
 *  <br/>
 *  <br/>Revision 1.2  2006/06/09 08:02:51  alexis
 *  <br/>Revise payment recon source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 */
@Remote
public interface IPSDRExporterSession
{
  /**
   * Export psdr summary file.
   * <p>
   * <ol>
     * <li>Extract psdr records from Portal System and export to file.</li>
     * </ol>
   * <p>
   *
     * @throws Exception Occurs when fails to export psdr summary file.
   *
   *
   */
  public void exportPSDR () throws Exception;

  /**
   * Send psdr file to EGIS messaging system.
   * <p>
   * <ol>
     * <li>Send psdr file(s) to EGIS message system.</li>
     * </ol>
   * <p>
   *
     * @throws Exception Occurs when fails to send psdr file.
   *
   *
   */
  public void sendPSDR () throws Exception;
}
