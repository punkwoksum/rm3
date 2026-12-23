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
 *  Business interface to schedule psdr import job.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.4  2014/02/07 08:50:30  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.4  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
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
public interface IPSDRImporterScheduleJobSession
{
  /**
   * Schedule PSDR import job.
   * @throws Exception Occurs when the PSDR import job cannot be scheduled successfully
   */
  public void schedulePSDRImporterScheduleJob()  throws Exception;

  /**
   * Unschedule PSDR import job.
   * @throws Exception Occurs when the PSDR import job cannot be unscheduled successfully
   */
  public void unschedulePSDRImporterScheduleJob() throws Exception;

}
