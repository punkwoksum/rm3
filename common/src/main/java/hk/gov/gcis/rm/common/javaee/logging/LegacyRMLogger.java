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
import java.util.concurrent.ConcurrentHashMap;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMInternal;
import jakarta.enterprise.inject.Alternative;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.InjectionPoint;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.logging.Logger;
//import module package(s) -- END

/**
 * Fowarding log request to legacy logging facility.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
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
@Alternative
@RMInternal
public class LegacyRMLogger extends LoggerBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public LegacyRMLogger(Class clazz) {
    m_log = Logger.getLogger(clazz);
  }

  /**
   * Check whether the logging of mesaages with debug level is enabled or not.
   *
   * @return true if the logging of mesaages with debug level is enabled, false otherwise.
   */
  public boolean isDebugEnabled() {
    return m_log.isDebugEnabled();
  }

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   */
  public void logDebug(String message) {
    if (m_log.isDebugEnabled()) m_log.logDebug(getLogPattern(message));
  }

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logDebug(String message, Throwable throwable) {
    if (m_log.isDebugEnabled()) m_log.logDebug(getLogPattern(message), throwable);
  }


  /**
   * Check whether the logging of mesaages with informative level is enabled or not.
   *
   * @return true if the logging of mesaages with informative level is enabled, false otherwise.
   */
  public boolean isInfoEnabled() {
    return m_log.isInfoEnabled();
  }

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   */
  public void logInfo(String message) {
    if (m_log.isInfoEnabled()) m_log.logInfo(getLogPattern(message));
  }

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logInfo(String message, Throwable throwable) {
    if (m_log.isInfoEnabled()) m_log.logInfo(getLogPattern(message), throwable);
  }

  /**
   * Check whether the logging of mesaages with warn level is enabled or not.
   *
   * @return true if the logging of mesaages with warn level is enabled, false otherwise.
   */
  public boolean isWarnEnabled() {
    return m_log.isWarnEnabled();
  }

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   */
  public void logWarn(String message) {
    if (m_log.isWarnEnabled()) m_log.logWarn(getLogPattern(message));
  }

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logWarn(String message, Throwable throwable) {
    if (m_log.isWarnEnabled()) m_log.logWarn(getLogPattern(message), throwable);
  }

  /**
   * Check whether the logging of mesaages with error level is enabled or not.
   *
   * @return true if the logging of mesaages with error level is enabled, false otherwise.
   */
  public boolean isErrorEnabled() {
    return m_log.isErrorEnabled();
  }

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   */
  public void logError(String message) {
    if (m_log.isErrorEnabled()) m_log.logError(getLogPattern(message));
  }

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logError(String message, Throwable throwable) {
    if (m_log.isErrorEnabled()) m_log.logError(getLogPattern(message), throwable);
  }

  /**
   * Check whether the logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the logging of mesaages with fatal level is enabled, false otherwise.
   */
  public boolean isFatalEnabled() {
    return m_log.isFatalEnabled();
  }

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   */
  public void logFatal(String message) {
    if (m_log.isFatalEnabled()) m_log.logFatal(getLogPattern(message));
  }

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logFatal(String message, Throwable throwable) {
    if (m_log.isFatalEnabled()) m_log.logFatal(getLogPattern(message), throwable);
  }

  /**
   * Check whether the centralized logging of mesaages with error level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with error level is enabled, false otherwise.
   */
  public boolean isNetworkErrorEnabled() {
    return m_log.isNetworkLogErrorEnabled();
  }

  /**
   * Log a message with error level to centralized destination.
   *
   * @param message the message to be logged.
   */
  public void logNetworkError(String message) {
    if (m_log.isNetworkLogErrorEnabled()) m_log.logNetworkError(getLogPattern(message));
  }

  /**
   * Check whether the centralized logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with fatal level is enabled, false otherwise.
   */
  public boolean isNetworkFatalEnabled() {
    return m_log.isNetworkLogFatalEnabled();
  }

  /**
   * Log a message with fatal level to centralized destination.
   *
   * @param message the message to be logged.
   */
  public void logNetworkFatal(String message) {
    if (m_log.isNetworkLogFatalEnabled()) m_log.logNetworkFatal(getLogPattern(message));
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Add common logging pattern to the message to be logged.
   *
   * @return message with common logging pattern added.
   */
  @Override
  protected String getLogPattern(String message) {
    if (m_logClassname)
      return "[" + getClass().getName() + "] " + super.getLogPattern(message);
    else
      return super.getLogPattern(message);
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private LegacyRMLogger() {
  }

  @Produces
  private ILogger create(InjectionPoint injectionPoint) {
    Class clazz;
    Bean bean = injectionPoint.getBean();
    if (bean == null) {
      clazz = injectionPoint.getMember().getDeclaringClass();
      m_logClassname = true;
    } else
      clazz = bean.getBeanClass();

    String name = clazz.getName();

    try {
      ILogger logger = m_loggers.get(name);
      if (logger == null)
      {
        synchronized (LOGGER_MUTEX)
        {
          logger = m_loggers.get(name);
          if (logger == null)
          {
            logger = new LegacyRMLogger(clazz);
            m_loggers.put(name, logger);
          }
        }
      }

      return logger;
    }
    catch (Exception e)
    {
      System.err.println("Error !! Failed to initial logger for class [" + name + "]");
      e.printStackTrace(System.err);
      return null;
    }
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Logger m_log;

  private boolean m_logClassname = false;

  private static volatile ConcurrentHashMap<String, ILogger> m_loggers = new ConcurrentHashMap<String, ILogger>();
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private static final String LOGGER_MUTEX = new String("LOGGER_MUTEX");
  //private constant(s) -- END
}
