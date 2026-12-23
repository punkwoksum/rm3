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

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IScheduler;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.portal.appserver.AppPropertyNames;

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
 *  PSDR exporter schedule job session bean.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.17  2014/01/29 11:01:26  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.16  2013/09/06 06:53:24  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.15  2011/08/29 06:06:17  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.13  2007/02/15 10:26:46  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.12  2007/02/14 10:19:50  stanley
 *  <br/>remove weblogic cluster tag
 *  <br/>
 *  <br/>Revision 1.11  2006/12/27 07:30:09  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.10  2006/10/26 07:01:13  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.9  2006/10/19 02:44:48  alexis
 *  <br/>do not init QueueScheduler property at EJB creation
 *  <br/>
 *  <br/>Revision 1.8  2006/07/11 12:49:53  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.7  2006/07/11 11:22:28  alexis
 *  <br/>Modify javadoc comment
 *  <br/>
 *  <br/>Revision 1.6  2006/07/07 09:27:33  stanley
 *  <br/>remove duplicate error log
 *  <br/>
 *  <br/>Revision 1.5  2006/07/06 08:17:08  alexis
 *  <br/>Update javadoc comment
 *  <br/>
 *  <br/>Revision 1.4  2006/07/04 03:08:15  alexis
 *  <br/>Modify quartz job name
 *  <br/>
 *  <br/>Revision 1.3  2006/06/28 04:16:30  alexis
 *  <br/>Update javadoc comment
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
@Stateless(name="PSDRExporterScheduleJobSessionEJB")
@PermitAll
public class PSDRExporterScheduleJobSessionEJB extends EJBBase implements ILocalPSDRExporterScheduleJobSession, IPSDRExporterScheduleJobSession
{

	//Internal constant used by PSDRExporterScheduleJobSessionEJB only
	private static final String JOB_PREFIX   = "JOB_RM_PAYRECON_";
	private Properties properties;
	private String psdrExporterScheduleJobQueueName;
	private String psdrExporterScheduleJobJMSConnectionFactory;
	private long   psdrExporterScheduleJobInterval;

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
	 * Schedule PSDR export job.
	 *
	 * @throws Exception Occurs when the PSDR export job cannot be scheduled successfully
	 */
	public void schedulePSDRExporterScheduleJob() throws Exception {

		String jobName = JOB_PREFIX + "PSDR_EXPORTER";

		try
		{
			initQueueScheduler();

			MapMessage message = (MapMessage) queueScheduler.createMessage(MapMessage.class);

			//Set JMS Message properties
			setMessageProperties(message);

			queueScheduler.scheduleJob(jobName, message);

			logInfo("PSDR exporter schedule job [" + jobName + "] is scheduled successfully");

		} catch (Exception ex) {

			logError("Fail to schedule PSDR exporter schedule job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

			throw ex;
		}

	}

	/**
	 * Unschedule PSDR export job.
	 *
	 * @throws Exception Occurs when the PSDR export job cannot be unscheduled successfully
	 */
	public void unschedulePSDRExporterScheduleJob() throws Exception {

		String jobName = JOB_PREFIX + "PSDR_EXPORTER";

		try
		{
			initQueueScheduler();

			queueScheduler.unscheduleJob(jobName);

			logInfo("PSDR exporter schedule job [" + jobName + "] is unscheduled successfully");

		} catch (Exception ex) {

			logError("Fail to unschedule PSDR exporter schedule job [" + jobName + "] ", ex);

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
		psdrExporterScheduleJobQueueName 			= getProperty(AppPropertyNames.PSDR_EXPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME_PROPERTY);
		psdrExporterScheduleJobJMSConnectionFactory = getProperty(AppPropertyNames.PSDR_EXPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY_PROPERTY);
		psdrExporterScheduleJobInterval             = Long.parseLong( getProperty(AppPropertyNames.PSDR_EXPORTER_SCHEDULE_JOB_INTERVAL_PROPERTY)) * 1000;

    queueScheduler.setConnectionFactoryJNDIName(psdrExporterScheduleJobJMSConnectionFactory);
    queueScheduler.setDestinationJNDIName(psdrExporterScheduleJobQueueName);
    queueScheduler.setDestinationType(Queue.class);
	}

	private void setMessageProperties(Message message) throws Exception
	{
		message.setIntProperty(IScheduler.JOB_REPEAT_COUNT_PROPERTY, IScheduler.JOB_REPEAT_COUNT_FOREVER);
		message.setLongProperty(IScheduler.JOB_REPEAT_INTERVAL_PROPERTY, psdrExporterScheduleJobInterval);

	}

  @PostConstruct
  private void pc() {
    try {
      queueScheduler.setRuntimeProperties(getRuntimeProperties());
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/portal/paymentrecon_portal_app.properties";

  @Resource
  private SessionContext m_sessionContext;

  @Inject
  private IJMSScheduler queueScheduler;
}


