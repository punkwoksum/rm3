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
package hk.gov.gcis.rm.common.javaee;

//import Java standard package(s) -- BEGIN
import java.util.Properties;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Base class for all classes accepting runtime properties from callers, mainly extended by non-EE components.<br/>
 * This class extends the LogBase class to provide logging facilities to child classes.
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3><br/>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/28 10:21:26  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public abstract class ClientPropertiesBase extends LogBase implements IClientPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Set the runtime configurable properties for child classes to use.
   *
   * @param properties the runtime configurable properties.
   */
  public void setRuntimeProperties(Properties properties) {
    m_properties = properties;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Get the runtime configurable properties.
   *
   * @return the runtime configurable properties.
   */
  protected Properties getRuntimeProperties() {
    Properties properties = new Properties();
    properties.putAll(m_properties);
    return properties;
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Properties m_properties = new Properties();
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
