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
package hk.gov.gcis.rm.reconciliation.payment.portal.webserver.delegate;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import static hk.gov.gcis.rm.reconciliation.payment.portal.appserver.AppConstants.GCIS_RM_PAYMENT_RECONCILIATION_PORTAL_MODULE_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.portal.appserver.AppPropertyNames.PROPERTY_NAME_PSDR_EXPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session.IPSDRExporterScheduleJobSession;

import java.util.Properties;

import javax.naming.InitialContext;

/**
 * PSDR exporter schedule job delegate.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2014/03/13 11:04:01  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.6  2014/01/29 11:13:02  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.5  2011/08/29 06:12:33  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.3  2006/07/11 12:37:28  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/07/06 03:28:27  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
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
public class PSDRExporterScheduleJobDelegate {

	private IPSDRExporterScheduleJobSession psdrExporterScheduleJob = null;

	/**
	 * Constructor of PSDR exporter schedule job.
	 * @throws Exception Occurs when fail to initialize the PSDR exporter schedule job delegate.
	 *
	 */
	public PSDRExporterScheduleJobDelegate() throws Exception
	{
		init( null );
	}

	/**
	 * Constructor of PSDR exporter schedule job.
	 *
	 * @param props Runtime properties
	 * @throws Exception Occurs when fail to initialize the PSDR exporter schedule job delegate.
	 */
	public PSDRExporterScheduleJobDelegate( Properties props ) throws Exception
	{
		init( props );
	}

	/**
	 * Schedule PSDR export job.
	 * @throws Exception Occurs when the PSDR export job cannot be scheduled successfully
	 */
	public void schedulePSDRExporterScheduleJob() throws Exception
	{
		psdrExporterScheduleJob.schedulePSDRExporterScheduleJob();
	}

	/**
	 * Unschedule PSDR export job.
	 * @throws Exception Occurs when the PSDR export job cannot be unscheduled successfully
	 */
	public void unschedulePSDRExporterScheduleJob() throws Exception
	{
		psdrExporterScheduleJob.unschedulePSDRExporterScheduleJob();
	}

	private void init( Properties props ) throws Exception
	{
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String psdrExporterScheduleJobJNDIName = properties.getProperty(PROPERTY_NAME_PSDR_EXPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_PORTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_PORTAL_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PSDRExporterScheduleJobSessionEJB!hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session.IPSDRExporterScheduleJobSession");
      psdrExporterScheduleJob = (IPSDRExporterScheduleJobSession) context.lookup(psdrExporterScheduleJobJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
	}
}
