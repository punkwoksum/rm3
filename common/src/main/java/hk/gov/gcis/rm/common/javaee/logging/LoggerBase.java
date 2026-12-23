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
package hk.gov.gcis.rm.common.javaee.logging;

//import Java standard package(s) -- BEGIN
import java.net.InetAddress;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Base class for all logging forwarding classes.<br/>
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
public abstract class LoggerBase implements ILogger {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Add common logging pattern to the message to be logged.
   *
   * @return message with common logging pattern added.
   */
  protected String getLogPattern(String message) {
    if (message == null)
      return "at [" + m_IPAddress + "]";
    else
      return message + " at [" + m_IPAddress + "]";
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private static String m_IPAddress;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END

  static {
    try	{
      m_IPAddress = InetAddress.getLocalHost().getHostName();
    } catch (Exception e) {
      m_IPAddress = "unknown host";
    }
  }
}
