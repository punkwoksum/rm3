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

import jakarta.ejb.Local;

/**
 *
 *  Local business interface of PSDR exporter schedule job.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.4  2011/08/29 06:06:17  stanley
 *  <br/>move cvs CS branch to HEAD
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
@Local
public interface ILocalPSDRExporterScheduleJobSession
{
  /**
   * Schedule PSDR export job.
   * @throws Exception Occurs when the PSDR export job cannot be scheduled successfully
   */
  public void schedulePSDRExporterScheduleJob() throws Exception;

  /**
   * Unschedule PSDR export job.
   * @throws Exception Occurs when the PSDR export job cannot be unscheduled successfully
   */
  public void unschedulePSDRExporterScheduleJob() throws Exception;

}
