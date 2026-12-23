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
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Interface of JMS schedulers.<br/>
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
public interface IJMSScheduler extends IScheduler {
  //public constant(s) -- BEGIN
  /**
   * Job property used to specify the JNDI name of the JMS connection factory.
   */
  public final static String CONNECTION_FACTORY_JNDI_NAME_PROPERTY = "JMS_WRAPPER_CONNECTION_FACTORY_JNDI_NAME"; //$IGN_Avoid_unnecessary_modifiers$<readable>

  /**
   * Job property used to specify the JNDI name of the JMS destination.
   */
  public final static String DESTINATION_JNDI_NAME_PROPERTY = "JMS_WRAPPER_DESTINATION_JNDI_NAME"; //$IGN_Avoid_unnecessary_modifiers$<readable>

  /**
   * Job property used to specify the type, queue or topic, of the JMS destination.
   */
  public final static String DESTINATION_TYPE_PROPERTY = "JMS_WRAPPER_DESTINATION_TYPE"; //$IGN_Avoid_unnecessary_modifiers$<readable>
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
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
  public void setConnectionFactoryJNDIName(String name) throws Exception; //$IGN_Avoid_unnecessary_modifiers$<readable>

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
  public void setDestinationJNDIName(String name) throws Exception; //$IGN_Avoid_unnecessary_modifiers$<readable>

  /**
   * Set the JMS destination type.
   *
   * The destination type could by jakarta.jms.Queue or jakarta.jms.Topic.
   *
   * @param type class of the JMS destination.
   *
   * @throws Exception exception in operation.
   */
  public void setDestinationType(Class type) throws Exception; //$IGN_Avoid_unnecessary_modifiers$<readable>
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
