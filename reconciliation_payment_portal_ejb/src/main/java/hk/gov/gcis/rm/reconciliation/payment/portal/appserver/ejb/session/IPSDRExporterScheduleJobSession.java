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
 *  Business interface of PSDR exporter schedule job.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.6  2011/08/29 06:06:17  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.4  2006/10/19 07:39:14  alexis
 *  <br/>AppPerfect recommendations
 *  <br/>
 *  <br/>Revision 1.3  2006/07/11 12:49:53  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.2  2006/06/09 08:02:50  alexis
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
public interface IPSDRExporterScheduleJobSession
{
  /**
   * Schedule PSDR export job.
   * @throws Exception Occurs when the PSDR export job cannot be scheduled successfully
   */
  public void schedulePSDRExporterScheduleJob() throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

  /**
   * Unschedule PSDR export job.
   * @throws Exception Occurs when the PSDR export job cannot be unscheduled successfully
   */
  public void unschedulePSDRExporterScheduleJob() throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
}
