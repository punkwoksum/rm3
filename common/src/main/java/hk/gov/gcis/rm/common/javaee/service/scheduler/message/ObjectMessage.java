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
package hk.gov.gcis.rm.common.javaee.service.scheduler.message;

//import Java standard package(s) -- BEGIN
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import jakarta.jms.JMSException;
import jakarta.jms.MessageFormatException;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Simulated JMS ObjectMessage for schedulers.<br/>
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
public class ObjectMessage extends Message implements jakarta.jms.ObjectMessage, Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public ObjectMessage() {}

  /**
   * Set the object stored in this object message.
   *
   * @param object Serializable object to be stored in this object message.
   *
   * @throws JMSException exception in operation.
   */
  public void setObject(Serializable object) throws JMSException {
    ObjectOutputStream outStream = null;

    try {
      outStream = new ObjectOutputStream(new ByteArrayOutputStream());
      outStream.writeObject(object);
      m_object = object;
    } catch (Exception e) {
      MessageFormatException exception = new MessageFormatException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } finally {
      try {
        if (outStream != null) {
          outStream.close();
        }
      } catch (IOException e) {}
    }
  }

  /**
   * Returns the object stored in this object message.
   *
   * @return the serializable object stored in this object message.
   *
   * @throws JMSException exception in operation.
   */
  public Serializable getObject() throws JMSException {
    return m_object;
  }

  /**
   * Clear the message body.
   *
   * Remove the object stored in this object message.
   *
   * @throws JMSException exception in operation.
   */
  public void clearBody() throws JMSException {
    m_object = null;
  }

    @Override
    public long getJMSDeliveryTime() throws JMSException {
        return 0;
    }

    @Override
    public void setJMSDeliveryTime(long l) throws JMSException {

    }

    @Override
    public <T> T getBody(Class<T> aClass) throws JMSException {
        return null;
    }

    @Override
    public boolean isBodyAssignableTo(Class aClass) throws JMSException {
        return false;
    }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Serializable m_object = null;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
