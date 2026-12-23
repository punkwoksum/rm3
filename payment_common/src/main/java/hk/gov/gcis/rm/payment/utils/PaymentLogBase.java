/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.utils;

import java.net.InetAddress;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Base class of payment batch job.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1.2.1  2007/06/15 09:22:28  stanley
 * <br/>no message
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public abstract class PaymentLogBase {
  private static Log m_logger = LogFactory.getLog(PaymentLogBase.class);
	
  private static String m_className;
  private static String m_hostname;
  private static String m_IPAddress;
    		
  public PaymentLogBase() {}
	
  public void init(Class clazz)
    throws Exception {
    m_logger = LogFactory.getLog(clazz);
    m_className = clazz.getName();
  }
	
  //method for logging message
  protected static void logFatal(String message) {
    if (m_logger.isFatalEnabled()) {
      m_logger.fatal(getLogPattern(message));
    }
  }

  protected static void logFatal(String message, Throwable t) {
    if (m_logger.isFatalEnabled()) {
      m_logger.fatal(getLogPattern(message), t);
    }
  }

  protected static void logError(String message) {
    if (m_logger.isErrorEnabled()) {
      m_logger.error(getLogPattern(message));
    }
  }

  protected static void logError(String message, Throwable t) {
    if (m_logger.isErrorEnabled()) {
      m_logger.error(getLogPattern(message), t);
    }
  }

  protected static void logWarn(String message) {
    if (m_logger.isWarnEnabled()) {
      m_logger.warn(getLogPattern(message));
    }
  }

  protected static void logWarn(String message, Throwable t) {
    if (m_logger.isWarnEnabled()) {
      m_logger.warn(getLogPattern(message), t);
    }
  }

  protected static void logInfo(String message) {
    if (m_logger.isInfoEnabled()) {
      m_logger.info(getLogPattern(message));
    }
  }

  protected static void logInfo(String message, Throwable t) {
    if (m_logger.isInfoEnabled()) {
      m_logger.info(getLogPattern(message), t);
    }
  }

  protected static void logDebug(String message) {
    if (m_logger.isDebugEnabled()) {
      m_logger.debug(getLogPattern(message));
    }
  }

  protected static void logDebug(String message, Throwable t) {
    if (m_logger.isDebugEnabled()) {
      m_logger.debug(getLogPattern(message), t);
    }
  }
	
  protected static String getLogPattern(String message) {
    return "[" + m_className + "] at [" + m_hostname + "] [" + m_IPAddress + "] " + message;
  }
  
  static {
    try {
      m_hostname = InetAddress.getLocalHost().getHostName();
      m_IPAddress = InetAddress.getLocalHost().getHostAddress();
    } catch (Exception e) {
      m_hostname = "unknown host";
      m_IPAddress = "";
    }
  }	
}
