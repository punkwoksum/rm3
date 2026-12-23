/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.javaee.service.scheduler.quartz;

//import Java standard package(s) -- BEGIN
import java.util.Date;
import java.util.Properties;

import hk.gov.gcis.rm.common.javaee.service.sequencegenerator.ISequenceGenerator;
import jakarta.inject.Inject;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.quartz.impl.StdSchedulerFactory;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.JMSSchedulerBase;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.Message;
//import module package(s) -- END

/**
 * JMS scheduler using Quartz as the underlying scheduling engine.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2014/03/04 09:29:00  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/01/28 10:45:18  kai
 * PostConstruct method could not throws checked exception.
 *
 * Revision 1.1  2014/01/28 10:21:26  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class QuartzJMSScheduler extends JMSSchedulerBase implements IJMSScheduler {
  //public constant(s) -- BEGIN
  /**
   * Property name of the sequence name of Quartz Job identifiers.
   */
  public static final String QUARTZ_JOB_ID_SEQUENCE_NAME_PROPERTY = "QUARTZ_JOB_ID_SEQUENCE_NAME";

  /**
   * Prefix for Quartz Job details.
   */
  public static final String JOB_DETAIL_PREFIX = "JD_";
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public QuartzJMSScheduler() {
    super();
  }

  /**
   * Schedule a job with auto-generated job name.
   *
   * @param message the job.
   *
   * @return the identifier of the scheduled job.
   *
   * @throws Exception exception in scheduling.
   */
  public String scheduleJob(jakarta.jms.Message message) throws Exception {
    try {
      String jobID = m_sequenceGenerator.getNext(m_sequenceName, true);

      if (scheduleJob(jobID, message))
        return jobID;
      else
        return null;
    } catch (RuntimeException e) {
      logError("Runtime exception raised in scheduleJob", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in scheduleJob", e);
      throw e;
    }
  }

  /**
   * Schedule a job.
   *
   * @param jobName identifier of the scheduled job.
   * @param message the job.
   *
   * @return true if the job scheduled successfully, false otherwise.
   *
   * @throws Exception exception in scheduling.
   */
  public boolean scheduleJob(String jobName, jakarta.jms.Message message) throws Exception {
    try {
      Message serializableMessage = null;
      if (message instanceof Message message1)
        serializableMessage = message1;
      else
        serializableMessage = transformMessage(message);

      Integer deliveryMode = (Integer) serializableMessage.removeProperty(JOB_DELIVERY_MODE_PROPERTY);
      Integer priority = (Integer) serializableMessage.removeProperty(JOB_PRIORITY_PROPERTY);
      Long timeToLive = (Long) serializableMessage.removeProperty(JOB_TIME_TO_LIVE_PROPERTY);

      Long startTime = (Long) serializableMessage.removeProperty(JOB_START_TIME_PROPERTY);
      Long endTime = (Long) serializableMessage.removeProperty(JOB_END_TIME_PROPERTY);
      Integer repeatCount = (Integer) serializableMessage.removeProperty(JOB_REPEAT_COUNT_PROPERTY);
      Long repeatInterval = (Long) serializableMessage.removeProperty(JOB_REPEAT_INTERVAL_PROPERTY);
      String cronExpression = (String) serializableMessage.removeProperty(JOB_CRON_EXPRESSION_PROPERTY);

      JobDetail jobDetail = JobBuilder.newJob(QuartzJMSJob.class).withIdentity(JOB_DETAIL_PREFIX + jobName, Scheduler.DEFAULT_GROUP).requestRecovery(true).storeDurably(false).build();

      JobDataMap map = jobDetail.getJobDataMap();
      map.put(QuartzJMSJob.JOB_DATA_MAP_MESSAGE_KEY, serializableMessage);
      if (deliveryMode != null) map.put(JOB_DELIVERY_MODE_PROPERTY, deliveryMode);
      if (priority != null) map.put(JOB_PRIORITY_PROPERTY, priority);
      if (timeToLive != null) map.put(JOB_TIME_TO_LIVE_PROPERTY, timeToLive);
      map.put(CONNECTION_FACTORY_JNDI_NAME_PROPERTY, getConnectionFactoryJNDIName());
      map.put(DESTINATION_JNDI_NAME_PROPERTY, getDestinationJNDIName());
      map.put(DESTINATION_TYPE_PROPERTY, getDestinationType().getName());

      logInfo("jobName: The job with ID [" + jobName + "]");

      TriggerBuilder triggerBuilder = TriggerBuilder.newTrigger().withIdentity(jobName, Scheduler.DEFAULT_GROUP);
      if (startTime != null) triggerBuilder.startAt(new Date(startTime.longValue()));
      if (endTime != null) triggerBuilder.endAt(new Date(endTime.longValue()));

      if (cronExpression == null) {
        SimpleScheduleBuilder simpleScheduleBuilder = SimpleScheduleBuilder.simpleSchedule();
        simpleScheduleBuilder.withMisfireHandlingInstructionFireNow();
        if (repeatCount != null) simpleScheduleBuilder.withRepeatCount(repeatCount.intValue());
        if (repeatInterval != null) simpleScheduleBuilder.withIntervalInMilliseconds(repeatInterval.longValue());

        triggerBuilder.withSchedule(simpleScheduleBuilder);
      } else {
        CronScheduleBuilder cronScheduleBuilder = CronScheduleBuilder.cronScheduleNonvalidatedExpression(cronExpression);
        cronScheduleBuilder.withMisfireHandlingInstructionFireAndProceed();

        triggerBuilder.withSchedule(cronScheduleBuilder);
      }

      return m_scheduler.scheduleJob(jobDetail, triggerBuilder.build()) != null;
    } catch (RuntimeException e) {
      logError("Runtime exception raised in scheduleJob", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in scheduleJob", e);
      throw e;
    }
  }

  /**
   * Remove a previously scheduled job.
   *
   * @param jobName identifier of the job to be removed.
   *
   * @return true if the scheduled job could be removed, false otherwise.
   *
   * @throws Exception exception in un-scheduling.
   */
  public boolean unscheduleJob(String jobName) throws Exception {
    try {
      return m_scheduler.unscheduleJob(new TriggerKey(jobName, Scheduler.DEFAULT_GROUP));
    } catch (RuntimeException e) {
      logError("Runtime exception raised in unscheduleJob", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in unscheduleJob", e);
      throw e;
    }
  }

  @Override
  public void setRuntimeProperties(Properties properties) {
    super.setRuntimeProperties(properties);
    m_sequenceGenerator.setRuntimeProperties(properties);
    try {
      if (!m_initialized)
        synchronized (SCHEDULER_MUTEX) {
          if (!m_initialized) {
            m_scheduler = new StdSchedulerFactory(getRuntimeProperties()).getScheduler();
            m_scheduler.start();

            m_sequenceName = properties.getProperty(QUARTZ_JOB_ID_SEQUENCE_NAME_PROPERTY);

            m_initialized = true;
          }
        }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in setRuntimeProperties", e);
    } catch (Exception e) {
      logError("General exception raised in setRuntimeProperties", e);
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject ISequenceGenerator m_sequenceGenerator;

  private static String m_sequenceName;

  private static Scheduler m_scheduler = null;

  private static String SCHEDULER_MUTEX = new String("SCHEDULER_MUTEX");

  private static volatile boolean m_initialized = false;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
