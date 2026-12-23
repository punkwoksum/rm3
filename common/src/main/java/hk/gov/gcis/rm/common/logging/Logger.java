/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.logging;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Logging utility class.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/10 09:18:07  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/27 08:41:31  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.4  2006/06/16 08:22:20  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.3  2006/06/05 10:36:02  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 04:32:24  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class Logger {

  Class classObject;

  private Logger(Class classObject) {
    this.classObject = classObject;
  }

  /**
   * Get logger for the class.
   * 
   * @param classObject The instance of input class (class where the log messages originate from).
   * @return the logger instance
   */
  public static Logger getLogger(Class classObject) {
    Logger returnValue = new Logger(classObject); //this.classObject = classObject;
    return returnValue;
  }

  //public constant(s) -- BEGIN
  //public constant(s) -- END
  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END
  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //public method(s) -- BEGIN

  //method for logging message
  /**
   * Log a message with FATAL level.
   *
   *	@param message the message to be logged.
   */
  public void logFatal(String message) {
    Log log = getLog();

    if (log.isFatalEnabled()) {
      log.fatal(getLogPattern(message));
    }
  }

  /**
   * Log a message with FATAL level including the stack trace of second parameter.
   *
   *	@param message the message to be logged.
   *	@param t the exception, including the stack trace, to be logged.
   */
  public void logFatal(String message, Throwable t) {
    Log log = getLog();

    if (log.isFatalEnabled()) {
      log.fatal(getLogPattern(message), t);
    }
  }

  /**
   * Log a message with ERROR level.
   *
   *	@param message the message to be logged.
   */
  public void logError(String message) {
    Log log = getLog();

    if (log.isErrorEnabled()) {
      log.error(getLogPattern(message));
    }
  }

  /**
   * Log a message with ERROR level including the stack trace of second parameter.
   *
   *	@param message the message to be logged.
   *	@param t the exception, including the stack trace, to be logged.
   */
  public void logError(String message, Throwable t) {
    Log log = getLog();

    if (log.isErrorEnabled()) {
      log.error(getLogPattern(message), t);
    }
  }

  /**
   * Log a message with WARN level.
   *
   *	@param message the message to be logged.
   */
  public void logWarn(String message) {
    Log log = getLog();

    if (log.isWarnEnabled()) {
      log.warn(getLogPattern(message));
    }
  }

  /**
   * Log a message with WARN level including the stack trace of second parameter.
   *
   *	@param message the message to be logged.
   *	@param t the exception, including the stack trace, to be logged.
   */
  public void logWarn(String message, Throwable t) {
    Log log = getLog();

    if (log.isWarnEnabled()) {
      log.warn(getLogPattern(message), t);
    }
  }

  /**
   * Log a message with INFO level.
   *
   *	@param message the message to be logged.
   */
  public void logInfo(String message) {
    Log log = getLog();

    if (log.isInfoEnabled()) {
      log.info(getLogPattern(message));
    }
  }

  /**
   * Log a message with INFO level including the stack trace of second parameter.
   *
   *	@param message the message to be logged.
   *	@param t the exception, including the stack trace, to be logged.
   */
  public void logInfo(String message, Throwable t) {
    Log log = getLog();

    if (log.isInfoEnabled()) {
      log.info(getLogPattern(message), t);
    }
  }

  /**
   * Log a message with DEBUG level.
   *
   *	@param message the message to be logged.
   */
  public void logDebug(String message) {
    Log log = getLog();

    if (log.isDebugEnabled()) {
      log.debug(getLogPattern(message));
    }
  }

  /**
   * Log a message with DEBUG level including the stack trace of second parameter.
   *
   *	@param message the message to be logged.
   *	@param t the exception, including the stack trace, to be logged.
   */
  public void logDebug(String message, Throwable t) {
    Log log = getLog();

    if (log.isDebugEnabled()) {
      log.debug(getLogPattern(message), t);
    }
  }

  /**
   * Check whether message with FATAL level will be logged.
   *
   *	@return true if FATAL level message will be logged, false otherwise.
   */
  public boolean isFatalEnabled() {
    return getLog().isFatalEnabled();
  }

  /**
   * Check whether message with ERROR level will be logged.
   *
   *	@return true if ERROR level message will be logged, false otherwise.
   */
  public boolean isErrorEnabled() {
    return getLog().isErrorEnabled();
  }

  /**
   * Check whether message with WARN level will be logged.
   *
   *	@return true if WARN level message will be logged, false otherwise.
   */
  public boolean isWarnEnabled() {
    return getLog().isWarnEnabled();
  }

  /**
   * Check whether message with INFO level will be logged.
   *
   *	@return true if INFO level message will be logged, false otherwise.
   */
  public boolean isInfoEnabled() {
    return getLog().isInfoEnabled();
  }

  /**
   * Check whether message with DEBUG level will be logged.
   *
   *	@return true if DEBUG level message will be logged, false otherwise.
   */
  public boolean isDebugEnabled() {
    return getLog().isDebugEnabled();
  }

  //method for logging error that would be captured by network manager
  /**
   * Log a message with FATAL level to the centralized log repository.
   *
   *	@param message the message to be logged.
   */
  public void logNetworkFatal(String message) {
    try {
      Log log = getNetworkLog();

      if (log.isFatalEnabled()) {
        log.fatal(getLogPattern(message));
      }
    } catch (Exception e) {
      logError("Failed to log fatal message to network manager.", e);
    }
  }

  /**
   * Log a message with ERROR level to the centralized log repository.
   *
   *	@param message the message to be logged.
   */
  public void logNetworkError(String message) {
    try {
      Log log = getNetworkLog();

      if (log.isErrorEnabled()) {
        log.error(getLogPattern(message));
      }
    } catch (Exception e) {
      logError("Failed to log error message to network manager.", e);
    }
  }

  /**
   * Check whether message with FATAL level will be logged to the
   *	centralized log repository.
   *
   *	@return true if FATAL level message will be logged, false otherwise.
   */
  public boolean isNetworkLogFatalEnabled() {
    try {
      return getNetworkLog().isFatalEnabled();
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Check whether message with ERROR level will be logged to the
   *	centralized log repository.
   *
   *	@return true if ERROR level message will be logged, false otherwise.
   */
  public boolean isNetworkLogErrorEnabled() {
    try {
      return getNetworkLog().isErrorEnabled();
    } catch (Exception e) {
      return false;
    }
  }

  //public methods -- END

  //private methods -- BEGIN
  private String getLogPattern(String message) {
    return "[" + this.classObject.getName() + "] at [" + m_IPAddress + "] " + message;
    //return "[" + getClass().getName() + "] at [" + m_IPAddress + "] "
    //+ message;
  }

  private Log getLog() {
    //String name = getClass().getName();
    String name = this.classObject.getName();
    try {
      Log log = (Log) m_logs.get(name);
      if (log == null) {
        synchronized (LOG_MUTEX) {
          log = (Log) m_logs.get(name);
          if (log == null) {
            log = LogFactory.getLog(this.classObject);
            //log = LogFactory.getLog(getClass());
            m_logs.put(name, log);
          }
        }
      }

      return log;
    } catch (Exception e) {
      System.err.println("Error !! Failed to initial logger for class [" + name + "]");
      e.printStackTrace(System.err);
      return null;
    }
  }

  private Log getNetworkLog()
    throws Exception {
    try {
      //String name = getClass().getName();
      String name = this.classObject.getName();

      Log log = (Log) m_networkLogs.get(name);
      if (log == null) {
        synchronized (NETWORK_LOG_MUTEX) {
          log = (Log) m_networkLogs.get(name);
          if (log == null) {
            log = LogFactory.getLog("network." + name);
            m_networkLogs.put(name, log);
          }
        }
      }

      return log;
    } catch (Exception e) {
      logError("Failed to initial the logger for logging message monitored by network manager.", e);
      throw e;
    }
  }

  //private methods -- END

  //private data members -- BEGIN
  private Properties m_runtimeProperties = null;

  private static String m_IPAddress;

  private static HashMap m_logs = new HashMap();

  private static HashMap m_networkLogs = new HashMap();

  private static final String LOG_MUTEX = new String("LOG_MUTEX");

  private static final String NETWORK_LOG_MUTEX = new String("NETWORK_LOG_MUTEX");
  //private data members -- END

  //private constants -- BEGIN
  //private constants -- END

  static {
    try {
      m_IPAddress = InetAddress.getLocalHost().getHostName();
    } catch (Exception e) {
      m_IPAddress = "unknown host";
    }
  }
}
