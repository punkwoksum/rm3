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
package hk.gov.gcis.rm.common.webserver.servlet;

import hk.gov.gcis.rm.common.utils.CommonPropertyNames;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.webserver.WebPropertyNames;

import java.io.IOException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Properties;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Base class of all http servlets.  This class set up the
 *	environment variables and logging facility for the child classes.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.6  2006/06/30 02:54:52  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.5  2006/06/05 12:17:49  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.4  2006/05/29 13:16:11  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 *
 *	@web.servlet-init-param
 *		name = "COMMON_PROPERTIES_FILENAME"
 *		value = "/config/common_web.properties"
 */
public abstract class HttpServletBase extends HttpServlet {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Get name-value pairs of all runtime properties (environment variables).
   *
   *	The runtime properties is based on two different sets of properties,
   *	a common one and an application specific one, respectively.  For all
   *	properties exist in both sets, the properties specified in the application
   *	specific set will override that in the common set.
   *
   *	Both common properties and application specific properties are stored in
   *	files.  The filename of these properties files are specified as initialization
   *	parameters of the corresponding servlet in the web.xml deployment descriptor,
   *	keyed by WebPropertyNames.COMMON_PROPERTIES_FILENAME for common properties and
   *	WebPropertyNames.APP_PROPERTIES_FILENAME for application specific properties,
   *	respectively.
   *
   *	@see WebPropertyNames#COMMON_PROPERTIES_FILENAME
   *	@see WebPropertyNames#APP_PROPERTIES_FILENAME
   *
   *	@return name-value pairs of runtime properties.
   *  @throws IOException I/O exception in operation.
   *  @throws Exception exception in operation.
   */
  public Properties getRuntimeProperties()
    throws IOException, Exception {
    if (m_runtimeProperties == null) {
      String commonPropFilename = getInitParameter(WebPropertyNames.COMMON_PROPERTIES_FILENAME);

      Properties commonProperties = null;
      if (commonPropFilename != null) {
        String commonPropFilepath = new CommonPropertyNames().PROPERTIES_FILEPATH;
        String commonPropFilepathAndName = ( commonPropFilepath == null )
          ? commonPropFilename
          : commonPropFilepath + commonPropFilename;
        commonProperties = PropertiesUtils.loadPropertiesFile(commonPropFilepathAndName);
      } else {
        commonProperties = new Properties();
      }

      Properties appProperties = new Properties();
      try {
        String appPropFilename = getInitParameter(WebPropertyNames.APP_PROPERTIES_FILENAME);
        String commonPropFilepath = new CommonPropertyNames().PROPERTIES_FILEPATH;
        String appPropFilepathAndName = ( commonPropFilepath == null ) ? appPropFilename : commonPropFilepath + appPropFilename;

        if (appPropFilename != null) {
          appProperties = PropertiesUtils.loadPropertiesFile(appPropFilepathAndName);
        }
      } catch (Exception e) {}

      m_runtimeProperties = PropertiesUtils.combineProperties(commonProperties, appProperties);
    }

    return m_runtimeProperties;
  }

  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //method for logging message
  /**
   * Log a message with FATAL level.
   *
   *	@param message the message to be logged.
   */
  protected void logFatal(String message) {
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
  protected void logFatal(String message, Throwable t) {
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
  protected void logError(String message) {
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
  protected void logError(String message, Throwable t) {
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
  protected void logWarn(String message) {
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
  protected void logWarn(String message, Throwable t) {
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
  protected void logInfo(String message) {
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
  protected void logInfo(String message, Throwable t) {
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
  protected void logDebug(String message) {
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
  protected void logDebug(String message, Throwable t) {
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
  protected boolean isFatalEnabled() {
    return getLog().isFatalEnabled();
  }

  /**
   * Check whether message with ERROR level will be logged.
   *
   *	@return true if ERROR level message will be logged, false otherwise.
   */
  protected boolean isErrorEnabled() {
    return getLog().isErrorEnabled();
  }

  /**
   * Check whether message with WARN level will be logged.
   *
   *	@return true if WARN level message will be logged, false otherwise.
   */
  protected boolean isWarnEnabled() {
    return getLog().isWarnEnabled();
  }

  /**
   * Check whether message with INFO level will be logged.
   *
   *	@return true if INFO level message will be logged, false otherwise.
   */
  protected boolean isInfoEnabled() {
    return getLog().isInfoEnabled();
  }

  /**
   * Check whether message with DEBUG level will be logged.
   *
   *	@return true if DEBUG level message will be logged, false otherwise.
   */
  protected boolean isDebugEnabled() {
    return getLog().isDebugEnabled();
  }

  //method for logging error that would be captured by network manager
  /**
   * Log a message with FATAL level to the centralized log repository.
   *
   *	@param message the message to be logged.
   */
  protected void logNetworkFatal(String message) {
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
  protected void logNetworkError(String message) {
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
  protected boolean isNetworkLogFatalEnabled() {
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
  protected boolean isNetworkLogErrorEnabled() {
    try {
      return getNetworkLog().isErrorEnabled();
    } catch (Exception e) {
      return false;
    }
  }

  //protected methods -- END

  //private methods -- BEGIN
  private String getLogPattern(String message) {
    return "[" + getClass().getName() + "] at [" + m_IPAddress + "] " + message;
  }

  private Log getLog() {
    String name = getClass().getName();

    try {
      Log log = (Log) m_logs.get(name);
      if (log == null) {
        synchronized (LOG_MUTEX) {
          log = (Log) m_logs.get(name);
          if (log == null) {
            log = LogFactory.getLog(getClass());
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
      String name = getClass().getName();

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
  /**
   * @uml.property  name="m_runtimeProperties"
   */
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
