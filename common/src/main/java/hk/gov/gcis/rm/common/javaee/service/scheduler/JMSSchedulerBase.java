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
import java.util.Enumeration;

import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import jakarta.jms.MessageEOFException;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.BytesMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.MapMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.Message;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.ObjectMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.StreamMessage;
import hk.gov.gcis.rm.common.javaee.service.scheduler.message.TextMessage;
//import module package(s) -- END

/**
 * Base class for all JMS schedulers.<br/>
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
public abstract class JMSSchedulerBase extends DAOBase implements IJMSScheduler {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public JMSSchedulerBase() {}

  /**
   * Create a new job with the specified type.
   *
   * @param messageType type of the job that could be any JMS message type such as jakarta.jms.MapMessage.
   *
   * @return an empty job with the specified type.
   *
   * @throws Exception exception in operation.
   */
  public jakarta.jms.Message createMessage(Class messageType) throws Exception {
    if (messageType.equals(jakarta.jms.Message.class))
      return new Message();
    else if (messageType.equals(jakarta.jms.MapMessage.class))
      return new MapMessage();
    else if (messageType.equals(jakarta.jms.StreamMessage.class))
      return new StreamMessage();
    else if (messageType.equals(jakarta.jms.TextMessage.class))
      return new TextMessage();
    else if (messageType.equals(jakarta.jms.BytesMessage.class))
      return new BytesMessage();
    else if (messageType.equals(jakarta.jms.ObjectMessage.class))
      return new ObjectMessage();
    else {
      if (isErrorEnabled()) logError("[" + messageType.getName() + "] is an invalid or not supported message type");
      throw new Exception("[" + messageType.getName() + "] is an invalid or not supported message type");
    }
  }

  /**
   * Set the JMS connection factory JNDI name.
   *
   * This scheduler will use this name to look up the JMS connection factory
   * and place the job to the specified JMS destination when the job is
   * ready to execute.
   *
   * @param name JNDI name of the JMS connection factory.
   *
   * @throws Exception exception in operation.
   */
  public void setConnectionFactoryJNDIName(String name) throws Exception {
    m_connectionFactoryJNDIName = name;
  }

  /**
   * Set the JMS destination JNDI name.
   *
   * This scheduler will use this name to look up the JMS destination
   * to where to add the job when the job is ready to execute.
   *
   * @param name JNDI name of the JMS destination.
   *
   * @throws Exception exception in operation.
   */
  public void setDestinationJNDIName(String name) throws Exception {
    m_destinationJNDIName = name;
  }

  /**
   * Set the JMS destination type.
   *
   * The destination type could by jakarta.jms.Queue or jakarta.jms.Topic.
   *
   * @param type class of the JMS destination.
   *
   * @throws Exception exception in operation.
   */
  public void setDestinationType(Class type) throws Exception {
    m_destinationType = type;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Get the JMS connection factory JNDI name.
   *
   * @return JNDI name of the JMS connection factory.
   */
  protected String getConnectionFactoryJNDIName() {
    return m_connectionFactoryJNDIName;
  }

  /**
   * Get the JMS destination JNDI name.
   *
   * @return JNDI name of the JMS destination.
   */
  protected String getDestinationJNDIName() {
    return m_destinationJNDIName;
  }

  /**
   * Get the JMS destination type.
   *
   * @return class of the JMS destination.
   */
  protected Class getDestinationType() {
    return m_destinationType;
  }

  /**
   * Transforms JMS byte message to schedulable one.
   *
   * @param message a generic JMS byte message.
   *
   * @return the corresponding schedulable byte message.
   *
   * @throws Exception exception in operation.
   */
  protected BytesMessage transformBytesMessage(jakarta.jms.BytesMessage message) throws Exception {
    BytesMessage transformedMessage = new BytesMessage();

    message.reset();

    int byteRead;
    byte[] buffer = new byte[BUFFER_SIZE];
    while ((byteRead = message.readBytes(buffer, BUFFER_SIZE)) > 0)
      transformedMessage.writeBytes(buffer, 0, byteRead);

    return transformedMessage;
  }

  /**
   * Transforms JMS map message to schedulable one.
   *
   * @param message a generic JMS map message.
   *
   * @return the corresponding schedulable map message.
   *
   * @throws Exception exception in operation.
   */
  protected MapMessage transformMapMessage(jakarta.jms.MapMessage message) throws Exception {
    MapMessage transformedMessage = new MapMessage();

    Enumeration names = message.getMapNames();
    while (names.hasMoreElements()) {
      String name = (String) names.nextElement();
      transformedMessage.setObject(name, message.getObject(name));
    }

    return transformedMessage;
  }

  /**
   * Transforms JMS message to schedulable one.
   *
   * @param message a generic JMS message.
   *
   * @return the corresponding schedulable message.
   *
   * @throws Exception exception in operation.
   */
  protected Message transformMessage(jakarta.jms.Message message) throws Exception {
    if (message instanceof Message message1)
      return message1;

    Message transformedMessage = null;

    if (message instanceof jakarta.jms.MapMessage mapMessage)
      transformedMessage = transformMapMessage( mapMessage);
    else if (message instanceof jakarta.jms.TextMessage textMessage)
      transformedMessage = transformTextMessage( textMessage);
    else if (message instanceof jakarta.jms.StreamMessage streamMessage)
      transformedMessage = transformStreamMessage( streamMessage);
    else if (message instanceof jakarta.jms.BytesMessage bytesMessage)
      transformedMessage = transformBytesMessage( bytesMessage);
    else if (message instanceof jakarta.jms.ObjectMessage objectMessage)
      transformedMessage = transformObjectMessage( objectMessage);
    else
      transformedMessage = new Message();

    Enumeration names = message.getPropertyNames();
    while (names.hasMoreElements()) {
      String name = (String) names.nextElement();
      transformedMessage.setObjectProperty(name, message.getObjectProperty(name));
    }

    transformedMessage.setJMSCorrelationID(message.getJMSCorrelationID());
    transformedMessage.setJMSType(message.getJMSType());

    return transformedMessage;
  }

  /**
   * Transforms JMS object message to schedulable one.
   *
   * @param message a generic JMS object message.
   *
   * @return the corresponding schedulable object message.
   *
   * @throws Exception exception in operation.
   */
  protected ObjectMessage transformObjectMessage(jakarta.jms.ObjectMessage message) throws Exception {
    ObjectMessage transformedMessage = new ObjectMessage();

    transformedMessage.setObject(message.getObject());

    return transformedMessage;
  }

  /**
   * Transforms JMS stream message to schedulable one.
   *
   * @param message a generic JMS stream message.
   *
   * @return the corresponding schedulable stream message.
   *
   * @throws Exception exception in operation.
   */
  protected StreamMessage transformStreamMessage(jakarta.jms.StreamMessage message) throws Exception {
    StreamMessage transformedMessage = new StreamMessage();

    message.reset();

    try {
      transformedMessage.writeObject(message.readObject());
    } catch (MessageEOFException e) {}

    return transformedMessage;
  }

  /**
   * Transforms JMS text message to schedulable one.
   *
   * @param message a generic JMS text message.
   *
   * @return the corresponding schedulable text message.
   *
   * @throws Exception exception in operation.
   */
  protected TextMessage transformTextMessage(jakarta.jms.TextMessage message) throws Exception {
    TextMessage transformedMessage = new TextMessage();

    transformedMessage.setText(message.getText());

    return transformedMessage;
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_connectionFactoryJNDIName;

  private String m_destinationJNDIName;

  private Class m_destinationType;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private static final int BUFFER_SIZE = 2048;
  //private constant(s) -- END
}
