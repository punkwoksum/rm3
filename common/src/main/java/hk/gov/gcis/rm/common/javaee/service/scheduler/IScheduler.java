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
package hk.gov.gcis.rm.common.javaee.service.scheduler;

//import Java standard package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import jakarta.jms.Message;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Interface of schedulers.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public interface IScheduler extends IDAO {
  //public constant(s) -- BEGIN
  /**
   * Job property used to specify JMS attribute - delivery mode.
   */
  public final static String JOB_DELIVERY_MODE_PROPERTY = "JMS_WRAPPER_JOB_DELIVERY_MODE";

  /**
   * Job property used to specify JMS attribute - priority.
   */
  public final static String JOB_PRIORITY_PROPERTY = "JMS_WRAPPER_JOB_PRIORITY";

  /**
   * Job property used to specify JMS attribute - time to live.
   */
  public final static String JOB_TIME_TO_LIVE_PROPERTY = "JMS_WRAPPER_JOB_TIME_TO_LIVE";

  /**
   * Job property used to specify when the job is ready to execute.
   */
  public final static String JOB_START_TIME_PROPERTY = "JMS_WRAPPER_JOB_START_TIME";

  /**
   * Job property used to specify the end time of a recursive job.
   *
   * This property is meaningful only for jobs repeated in a timely manner
   * such as daily or every 5 minutes.
   *
   * After this time, no more new job will be created.
   */
  public final static String JOB_END_TIME_PROPERTY = "JMS_WRAPPER_JOB_END_TIME";

  /**
   * Job property used to specify how many time a job should repeat.
   */
  public final static String JOB_REPEAT_COUNT_PROPERTY = "JMS_WRAPPER_JOB_REPEAT_COUNT";

  /**
   * Job property used to specify the interval between two consecutive executions of
   * an recursive job.
   */
  public final static String JOB_REPEAT_INTERVAL_PROPERTY = "JMS_WRAPPER_JOB_REPEAT_INTERVAL";

  /**
   * Job property used to specify the cron expression representing when to execute a cron job.
   */
  public final static String JOB_CRON_EXPRESSION_PROPERTY = "JMS_WRAPPER_JOB_CRON_EXPRESSION";

  /**
   * Set the job property <i>JOB_REPEAT_COUNT_PROPERTY</i> to this value for recursive jobs that should
   * run indefinitely.
   *
   * @see #JOB_REPEAT_COUNT_PROPERTY
   */
  public final static int JOB_REPEAT_COUNT_FOREVER = -1;
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Create a new job with the specified type.
   *
   * @param messageType type of the job that could be any JMS message type such as jakarta.jms.MapMessage.
   *
   * @return an empty job with the specified type.
   *
   * @throws Exception exception in operation.
   */
  public Message createMessage(Class messageType) throws Exception;

  /**
   * Schedule a job with auto-generated job name.
   *
   * @param message the job.
   *
   * @return the identifier of the scheduled job.
   *
   * @throws Exception exception in operation.
   */
  public String scheduleJob(Message message) throws Exception;

  /**
   * Schedule a job.
   *
   * @param jobName identifier of the scheduled job.
   * @param message the job.
   *
   * @return true if the job scheduled successfully, false otherwise.
   *
   * @throws Exception exception in operation.
   */
  public boolean scheduleJob(String jobName, Message message) throws Exception;

  /**
   * Remove a previously scheduled job.
   *
   * @param jobName identifier of the job to be removed.
   *
   * @return true if the scheduled job could be removed, false otherwise.
   *
   * @throws Exception exception in operation.
   */
  public boolean unscheduleJob(String jobName) throws Exception;
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
