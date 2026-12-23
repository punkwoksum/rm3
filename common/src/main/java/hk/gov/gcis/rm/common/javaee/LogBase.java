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
import hk.gov.gcis.rm.common.javaee.logging.ILogger;
import hk.gov.gcis.rm.common.javaee.logging.LegacyRMLogger;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.inject.Inject;
import javax.naming.InitialContext;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Base class providing logging facilities to child classes.<br/>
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
public abstract class LogBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected data member(s) -- BEGIN
  @Inject
  protected volatile transient ILogger m_logger; // declared as a protected transient variable to cope with the immature support of CDI in stateful bean environment
  //protected data member(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Check whether the logging of mesaages with debug level is enabled or not.
   *
   * @return true if the logging of mesaages with debug level is enabled, false otherwise.
   */
  protected boolean isDebugEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isDebugEnabled();
  }

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   */
  protected void logDebug(String message) {
    if (m_logger == null) getLogger();
    m_logger.logDebug(message);
  }

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  protected void logDebug(String message, Throwable throwable) {
    if (m_logger == null) getLogger();
    m_logger.logDebug(message, throwable);
  }

  /**
   * Check whether the logging of mesaages with informative level is enabled or not.
   *
   * @return true if the logging of mesaages with informative level is enabled, false otherwise.
   */
  protected boolean isInfoEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isInfoEnabled();
  }

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   */
  protected void logInfo(String message) {
    if (m_logger == null) getLogger();
    m_logger.logInfo(message);
  }

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  protected void logInfo(String message, Throwable throwable) {
    if (m_logger == null) getLogger();
    m_logger.logInfo(message, throwable);
  }

  /**
   * Check whether the logging of mesaages with warn level is enabled or not.
   *
   * @return true if the logging of mesaages with warn level is enabled, false otherwise.
   */
  protected boolean isWarnEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isWarnEnabled();
  }

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   */
  protected void logWarn(String message) {
    if (m_logger == null) getLogger();
    m_logger.logWarn(message);
  }

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  protected void logWarn(String message, Throwable throwable) {
    if (m_logger == null) getLogger();
    m_logger.logWarn(message, throwable);
  }

  /**
   * Check whether the logging of mesaages with error level is enabled or not.
   *
   * @return true if the logging of mesaages with error level is enabled, false otherwise.
   */
  protected boolean isErrorEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isErrorEnabled();
  }

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   */
  protected void logError(String message) {
    if (m_logger == null) getLogger();
    m_logger.logError(message);
  }

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  protected void logError(String message, Throwable throwable) {
    if (m_logger == null) getLogger();
    m_logger.logError(message, throwable);
  }

  /**
   * Check whether the logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the logging of mesaages with fatal level is enabled, false otherwise.
   */
  protected boolean isFatalEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isFatalEnabled();
  }

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   */
  protected void logFatal(String message) {
    if (m_logger == null) getLogger();
    m_logger.logFatal(message);
  }

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  protected void logFatal(String message, Throwable throwable) {
    if (m_logger == null) getLogger();
    m_logger.logFatal(message, throwable);
  }

  /**
   * Check whether the centralized logging of mesaages with error level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with error level is enabled, false otherwise.
   */
  protected boolean isNetworkErrorEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isNetworkErrorEnabled();
  }

  /**
   * Log a message with error level to centralized destination.
   *
   * @param message the message to be logged.
   */
  protected void logNetworkError(String message) {
    if (m_logger == null) getLogger();
    m_logger.logNetworkError(message);
  }

  /**
   * Check whether the centralized logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with fatal level is enabled, false otherwise.
   */
  protected boolean isNetworkFatalEnabled() {
    if (m_logger == null) getLogger();
    return m_logger.isNetworkFatalEnabled();
  }

  /**
   * Log a message with fatal level to centralized destination.
   *
   * @param message the message to be logged.
   */
  protected void logNetworkFatal(String message) {
    if (m_logger == null) getLogger();
    m_logger.logNetworkFatal(message);
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private void getLogger() {
    if (m_logger == null)
      synchronized (GET_LOGGER_MUTEX) {
        if (m_logger == null) {
          InitialContext context = null;
          try {
            context = new InitialContext();
            BeanManager beanManager = (BeanManager) context.lookup("java:comp/BeanManager");
            context.close(); context = null;

            Bean<ILogger> loggerBean = (Bean<ILogger>) beanManager.getBeans(ILogger.class).iterator().next();
            m_logger = (ILogger) beanManager.getReference(loggerBean, ILogger.class, beanManager.createCreationalContext(loggerBean));
          } catch (Exception e) {
            m_logger = new LegacyRMLogger(getClass());
          } finally {
            try {
              if (context != null) context.close();
            } catch (Exception ignore) {}
          }
        }
      }
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private final static String GET_LOGGER_MUTEX = new String("GET_LOGGER_MUTEX");
  //private constant(s) -- END
}
