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
import java.util.Enumeration;
import java.util.Properties;

import javax.naming.InitialContext;

import hk.gov.gcis.rm.common.javaee.LogBase;
import hk.gov.gcis.rm.common.utils.CommonPropertyNames;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import jakarta.jms.JMSException;
import jakarta.jms.MessageEOFException;
import jakarta.jms.Queue;
import jakarta.jms.QueueConnection;
import jakarta.jms.QueueConnectionFactory;
import jakarta.jms.QueueSender;
import jakarta.jms.QueueSession;
import jakarta.jms.Session;
import jakarta.jms.Topic;
import jakarta.jms.TopicConnection;
import jakarta.jms.TopicConnectionFactory;
import jakarta.jms.TopicPublisher;
import jakarta.jms.TopicSession;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import org.quartz.DisallowConcurrentExecution;
import org.quartz.ExecuteInJTATransaction;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.BytesMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.MapMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.Message;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.ObjectMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.StreamMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.TextMessage;
//import module package(s) -- END

/**
 * Job class used to en-queue the associated JMS message to a JMS destination.<br/>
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
@DisallowConcurrentExecution
@ExecuteInJTATransaction
public class QuartzJMSJob extends LogBase implements Job {
  //public constant(s) -- BEGIN
  /**
   * Job data map message key.
   */
  public static final String JOB_DATA_MAP_MESSAGE_KEY = "MESSAGE";
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public QuartzJMSJob() {}

  /**
   * Method triggered by the Quartz scheduler.  Extract the JMS message
   * from the Quartz context and en-queue the message to the appropriate
   * JMS destination.
   *
   * @param context the Quartz context.
   *
   * @throws JobExecutionException exception encountered during execution.
   */
  public void execute(JobExecutionContext context) throws JobExecutionException {
    InitialContext initialContext = null;

    try {
      JobDataMap map = context.getJobDetail().getJobDataMap();

      Message message = (Message) map.get(JOB_DATA_MAP_MESSAGE_KEY);

      Integer deliveryMode = (Integer) map.get(IJMSScheduler.JOB_DELIVERY_MODE_PROPERTY);
      Integer priority = (Integer) map.get(IJMSScheduler.JOB_PRIORITY_PROPERTY);
      Long timeToLive = (Long) map.get(IJMSScheduler.JOB_TIME_TO_LIVE_PROPERTY);

      String connectionFactoryJNDIName = map.getString(IJMSScheduler.CONNECTION_FACTORY_JNDI_NAME_PROPERTY);
      String destinationJNDIName = map.getString(IJMSScheduler.DESTINATION_JNDI_NAME_PROPERTY);
      String destinationType = map.getString(IJMSScheduler.DESTINATION_TYPE_PROPERTY);

      //check environment variables COMMON_PROPERTIES_FILENAME and
      //APP_PROPERTIES_FILENAME, if found, get runtime properties
      //get method getRuntimeProperties();
      String commonPropFile = map.getString(CommonPropertyNames.COMMON_PROPERTIES_FILENAME);

      String appPropFile = map.getString(CommonPropertyNames.APP_PROPERTIES_FILENAME);

      if (commonPropFile != null && commonPropFile.trim().length() > 0) {
        logDebug("COMMON_PROPERTIES_FILENAME : " + commonPropFile);
        logDebug("APP_PROPERTIES_FILENAME    : " + appPropFile);
      }

      Class destinationClass = null;
      try {
        destinationClass = Thread.currentThread().getContextClassLoader().loadClass(destinationType);
      } catch (Exception e) {
        destinationClass = Class.forName(destinationType);
      }

      if (commonPropFile != null)
        initialContext = new InitialContext(getRuntimeProperties(commonPropFile, appPropFile));
      else
        initialContext = new InitialContext();

      if (Queue.class.isAssignableFrom(destinationClass)) {
        QueueConnectionFactory queueConnectionFactory = (QueueConnectionFactory) initialContext.lookup(connectionFactoryJNDIName);
        Queue queue = (Queue) initialContext.lookup(destinationJNDIName);

        send(queueConnectionFactory, queue, message, deliveryMode, priority, timeToLive);
      } else if (Topic.class.isAssignableFrom(destinationClass)) {
        TopicConnectionFactory topicConnectionFactory = (TopicConnectionFactory) initialContext.lookup(connectionFactoryJNDIName);
        Topic topic = (Topic) initialContext.lookup(destinationJNDIName);

        publish(topicConnectionFactory, topic, message, deliveryMode, priority, timeToLive);
      } else
        throw new Exception("Destination type [" + destinationClass.getName() + "] is not supported");
    } catch (Exception e) {
      throw new JobExecutionException(e);
    } finally {
      try {
        if (initialContext != null) initialContext.close();
      } catch (Exception ignore) {}
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private void publish(TopicConnectionFactory factory, Topic topic, Message message, Integer deliveryMode, Integer priority, Long timeToLive) throws Exception {
    TopicConnection connection = null;
    TopicSession session = null;
    TopicPublisher publisher = null;

    try {
      connection = factory.createTopicConnection();
      connection.start();

      session = connection.createTopicSession(false, Session.AUTO_ACKNOWLEDGE);
      publisher = session.createPublisher(topic);

      int sendDeliveryMode = publisher.getDeliveryMode();
      if (deliveryMode != null) sendDeliveryMode = deliveryMode.intValue();

      int sendPriority = publisher.getPriority();
      if (priority != null) sendPriority = priority.intValue();

      long sendTimeToLive = publisher.getTimeToLive();
      if (timeToLive != null) sendTimeToLive = timeToLive.longValue();

      publisher.publish(transformMessage(message, session), sendDeliveryMode, sendPriority, sendTimeToLive);
    } finally {
      try {
        if (publisher != null) {
          publisher.close();
        }
      } catch (JMSException e) {}
      try {
        if (session != null) {
          session.close();
        }
      } catch (JMSException e) {}
      try {
        if (connection != null) {
          connection.close();
        }
      } catch (JMSException e) {}
    }
  }

  private void send(QueueConnectionFactory factory, Queue queue, Message message, Integer deliveryMode, Integer priority, Long timeToLive) throws Exception {
    QueueConnection connection = null;
    QueueSession session = null;
    QueueSender sender = null;

    try {
      connection = factory.createQueueConnection();
      connection.start();
      logDebug("createQueueConnection createQueueConnection createQueueConnection");
      session = connection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
      sender = session.createSender(queue);

      int sendDeliveryMode = sender.getDeliveryMode();
      if (deliveryMode != null) sendDeliveryMode = deliveryMode.intValue();

      int sendPriority = sender.getPriority();
      if (priority != null) sendPriority = priority.intValue();

      long sendTimeToLive = sender.getTimeToLive();
      if (timeToLive != null) sendTimeToLive = timeToLive.longValue();
      logDebug("$$$$$$$$$$$$$$$$$$$$$$$$$" + transformMessage(message, session) + "$$$$$$$$$$$$$$$$$$$$$$");
      sender.send(transformMessage(message, session), sendDeliveryMode, sendPriority, sendTimeToLive);
    } finally {
      try {
        if (sender != null) {
          sender.close();
        }
      } catch (JMSException e) {}
      try {
        if (session != null) {
          session.close();
        }
      } catch (JMSException e) {}
      try {
        if (connection != null) {
          connection.close();
        }
      } catch (JMSException e) {}
    }
  }

  private jakarta.jms.BytesMessage transformBytesMessage(BytesMessage message, Session session) throws Exception {
    jakarta.jms.BytesMessage transformedMessage = session.createBytesMessage();

    message.reset();

    int byteRead;
    byte[] buffer = new byte[BUFFER_SIZE];
    while ((byteRead = message.readBytes(buffer, BUFFER_SIZE)) > 0)
      transformedMessage.writeBytes(buffer, 0, byteRead);

    return transformedMessage;
  }

  private jakarta.jms.MapMessage transformMapMessage(MapMessage message, Session session) throws Exception {
    jakarta.jms.MapMessage transformedMessage = session.createMapMessage();

    Enumeration names = message.getMapNames();
    while (names.hasMoreElements()) {
      String name = (String) names.nextElement();
      transformedMessage.setObject(name, message.getObject(name));
    }

    return transformedMessage;
  }

  private jakarta.jms.Message transformMessage(Message message, Session session) throws Exception {
    jakarta.jms.Message transformedMessage = null;

    if (message instanceof MapMessage mapMessage)
      transformedMessage = transformMapMessage(mapMessage, session);
    else if (message instanceof TextMessage textMessage)
      transformedMessage = transformTextMessage(textMessage, session);
    else if (message instanceof StreamMessage streamMessage)
      transformedMessage = transformStreamMessage(streamMessage, session);
    else if (message instanceof BytesMessage bytesMessage)
      transformedMessage = transformBytesMessage(bytesMessage, session);
    else if (message instanceof ObjectMessage objectMessage)
      transformedMessage = transformObjectMessage(objectMessage, session);
    else
      transformedMessage = session.createMessage();

    Enumeration names = message.getPropertyNames();
    while (names.hasMoreElements()) {
      String name = (String) names.nextElement();
      transformedMessage.setObjectProperty(name, message.getObjectProperty(name));
    }

    transformedMessage.setJMSCorrelationID(message.getJMSCorrelationID());
    transformedMessage.setJMSType(message.getJMSType());

    return transformedMessage;
  }

  private jakarta.jms.ObjectMessage transformObjectMessage(ObjectMessage message, Session session) throws Exception {
    jakarta.jms.ObjectMessage transformedMessage = session.createObjectMessage();

    transformedMessage.setObject(message.getObject());

    return transformedMessage;
  }

  private jakarta.jms.StreamMessage transformStreamMessage(StreamMessage message, Session session) throws Exception {
    jakarta.jms.StreamMessage transformedMessage = session.createStreamMessage();

    message.reset();

    try {
      transformedMessage.writeObject(message.readObject());
    } catch (MessageEOFException e) {}

    return transformedMessage;
  }

  private jakarta.jms.TextMessage transformTextMessage(TextMessage message, Session session) throws Exception {
    jakarta.jms.TextMessage transformedMessage = session.createTextMessage();

    transformedMessage.setText(message.getText());

    return transformedMessage;
  }

  private Properties getRuntimeProperties(String commonPropFile, String appPropFile) throws Exception {
    Properties commonProp = null;
    Properties appProp = null;
    Properties runtimeProp = null;

    //read common properties
    String propFilePath = new CommonPropertyNames().PROPERTIES_FILEPATH;
    String commonPropFilePath = propFilePath + commonPropFile;

    commonProp = PropertiesUtils.loadPropertiesFile(commonPropFilePath);

    if (appPropFile != null) {
      String appPropFilePath = propFilePath + appPropFile;

      appProp = PropertiesUtils.loadPropertiesFile(appPropFilePath);

      runtimeProp = PropertiesUtils.combineProperties(commonProp, appProp);
    } else
      runtimeProp = commonProp;

    return runtimeProp;
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private static final int BUFFER_SIZE = 2048;
  //private constant(s) -- END
}
