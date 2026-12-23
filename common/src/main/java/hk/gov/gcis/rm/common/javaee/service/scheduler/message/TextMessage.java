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
import java.io.Serializable;

import jakarta.jms.JMSException;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Simulated JMS TextMessage for schedulers.<br/>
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
public class TextMessage extends Message implements jakarta.jms.TextMessage, Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public TextMessage() {}

  /**
   * Set the text of this text message.
   *
   * @param text set this text to this text message.
   *
   * @throws JMSException exception in operation.
   */
  public void setText(String text) throws JMSException {
    m_text = text;
  }

  /**
   * Get the text of this text message.
   *
   * @return the text contained in this text message.
   *
   * @throws JMSException exception in operation.
   */
  public String getText() throws JMSException {
    return m_text;
  }

  /**
   * Clear the body of this text message.  Remove the text stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void clearBody() throws JMSException {
    m_text = null;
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
  private String m_text = null;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
