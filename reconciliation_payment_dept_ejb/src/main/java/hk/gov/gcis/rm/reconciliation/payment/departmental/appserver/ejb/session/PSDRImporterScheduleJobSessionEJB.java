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

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IScheduler;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;

import java.util.Properties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.Queue;

/**
 *
 *  PSDR importer schedule job session bean.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.17  2014/02/07 08:45:56  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.16  2013/09/06 06:46:23  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.15  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.13  2007/02/15 10:26:07  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.12  2007/02/15 04:04:38  stanley
 *  <br/>remove weblogic.cluster xdoclet tag
 *  <br/>
 *  <br/>Revision 1.11  2006/12/27 07:29:41  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.10  2006/10/26 07:00:07  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.9  2006/10/19 02:44:33  alexis
 *  <br/>do not init QueueScheduler property at EJB creation
 *  <br/>
 *  <br/>Revision 1.8  2006/07/11 12:54:55  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.7  2006/07/11 11:31:24  alexis
 *  <br/>Modify javadoc comment
 *  <br/>
 *  <br/>Revision 1.6  2006/07/06 08:16:15  alexis
 *  <br/>Update javadoc comment
 *  <br/>
 *  <br/>Revision 1.5  2006/07/05 10:32:07  stanley
 *  <br/>remove print stacktrace on exception
 *  <br/>
 *  <br/>Revision 1.4  2006/07/04 03:07:26  alexis
 *  <br/>Modify quartz job name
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
 */
@Stateless(name="PSDRImporterScheduleJobSessionEJB")
@PermitAll
public class PSDRImporterScheduleJobSessionEJB extends EJBBase implements ILocalPSDRImporterScheduleJobSession, IPSDRImporterScheduleJobSession
{

	//Internal constant used by PSDRImporterScheduleJobSessionEJB only
	private static final String JOB_PREFIX   = "JOB_RM_PAYRECON_";
	private Properties properties;
	private String psdrImporterScheduleJobQueueName;
	private String psdrImporterScheduleJobJMSConnectionFactory;
	private long   psdrImporterScheduleJobInterval;

  @Inject
  private IJMSScheduler queueScheduler;

  @Resource
  private SessionContext m_sessionContext;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

	/**
	 * Load the necessary properties used in schedule PSDR import job.
	 *
	 * @throws Exception Occurs when properties cannot be loaded.
	 */
  @PostConstruct
	private void pc()
	{
		try
		{
			Properties runtimeProperties = getRuntimeProperties();

      queueScheduler.setRuntimeProperties(runtimeProperties);

		}
		catch (RuntimeException e)
		{
			logError("Runtime exception raised in pc", e);
			throw e;
		}
		catch (Exception e)
		{
			logError("General exception raised in pc", e);
      throw new RuntimeException(e);
		}
	}

	/**
	 * Retrieve the runtime properties.
	 *
	 * @param prop Runtime properties
	 * @return Property value is returned
	 * @throws Exception Occurs when fail to retrieve the runtime properties.
	 */
	protected String getProperty(String prop) throws Exception {

		if (properties == null) {
			properties = getRuntimeProperties();
		}
		String value = properties.getProperty(prop);
		if (value == null) {
			logError("Missing property: " + prop);
			throw new Exception("Missing property: " + prop);
		}
		return value;
	}

	/**
	 * Schedule PSDR import job.
	 * @throws Exception Occurs when the PSDR import job cannot be scheduled successfully
	 */
	public void schedulePSDRImporterScheduleJob() throws Exception {

		String jobName = JOB_PREFIX + "PSDR_IMPORTER";

		try
		{
			initQueueScheduler();

			MapMessage message = (MapMessage) queueScheduler.createMessage(MapMessage.class);

			//Set JMS Message properties
			setMessageProperties(message);

			queueScheduler.scheduleJob(jobName, message);

			logInfo("PSDR Importer schedule job [" + jobName + "] is scheduled successfully");

		} catch (Exception ex) {

			logError("Fail to schedule PSDR Importer schedule job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

			throw ex;
		}

	}

	/**
	 * Unschedule PSDR import job.
	 * @throws Exception Occurs when the PSDR import job cannot be unscheduled successfully
	 */
	public void unschedulePSDRImporterScheduleJob() throws Exception {

		String jobName = JOB_PREFIX + "PSDR_IMPORTER";

		try
		{
			initQueueScheduler();

			queueScheduler.unscheduleJob(jobName);

			logInfo("PSDR Importer schedule job [" + jobName + "] is unscheduled successfully");

		} catch (Exception ex) {

			logError("Fail to unschedule PSDR Importer schedule job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

			throw ex;
		}

	}

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  @Override
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }

	private void initQueueScheduler() throws Exception
	{
		psdrImporterScheduleJobQueueName 			= getProperty(AppPropertyNames.PSDR_IMPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME_PROPERTY);
		psdrImporterScheduleJobJMSConnectionFactory = getProperty(AppPropertyNames.PSDR_IMPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY_PROPERTY);
		psdrImporterScheduleJobInterval             = Long.parseLong( getProperty(AppPropertyNames.PSDR_IMPORTER_SCHEDULE_JOB_INTERVAL_PROPERTY)) * 1000;

    queueScheduler.setConnectionFactoryJNDIName(psdrImporterScheduleJobJMSConnectionFactory);
    queueScheduler.setDestinationJNDIName(psdrImporterScheduleJobQueueName);
    queueScheduler.setDestinationType(Queue.class);
	}

	private void setMessageProperties(Message message) throws Exception
	{
		message.setIntProperty(IScheduler.JOB_REPEAT_COUNT_PROPERTY, IScheduler.JOB_REPEAT_COUNT_FOREVER);
		message.setLongProperty(IScheduler.JOB_REPEAT_INTERVAL_PROPERTY, psdrImporterScheduleJobInterval);
	}

}


