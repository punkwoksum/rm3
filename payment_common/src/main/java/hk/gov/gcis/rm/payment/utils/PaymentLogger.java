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
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.utils;

import java.util.HashMap;
import java.util.Map;
import java.net.InetAddress;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Utility to perform logging of payment activity and exception.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2017/05/08 09:17:02  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.9.2.1  2017/03/23 03:43:09  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.9  2014/08/01 10:58:53  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7.2.1  2008/01/15 09:12:11  stanley
 * <br/>add logPaymentActivity with throwable
 * <br/>
 * <br/>Revision 1.7  2006/10/27 03:41:01  stanley
 * <br/>fix: logPaymentWarn
 * <br/>
 * <br/>Revision 1.6  2006/08/08 09:32:47  stanley
 * <br/>add log functions and logPaymentWarn()
 * <br/>
 * <br/>Revision 1.5  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:35  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentLogger {

  //Request Type
  /**
   * Online payment request type
   */
  public static final String NORMAL_PAYMENT = "NORMAL PAYMENT";

  /**
   * Status enquiry request type
   */
  public static final String STATUS_ENQUIRY = "STATUS ENQUIRY";

  /**
	* Payment method selection type
	*/
  public static final String PAYMENT_METHOD_SELECTION = "PAYMENT_METHOD_SELECTION";
  
  /**
   * Void payment request type 
   */
  public static final String VOID_PAYMENT 	    = "VOID PAYMENT";
  
  /**
   * Cancel payment request type 
   */
  public static final String CANCEL_PAYMENT 	    = "CANCEL PAYMENT";
  
  /**
   * FPS payment request type
   */
  public static final String FPS_PAYMENT = "FPS PAYMENT";
  
  /**
   * LDW payment request type
   */
  public static final String LDW_PAYMENT = "LDW PAYMENT";
  
  /**
   * Activity log mutex
   */
  private static final String ACTIVITY_LOG_MUTEX = new String("ACTIVITY_LOG_MUTEX");

  /**
   * Error log mutex
   */
  private static final String ERROR_LOG_MUTEX = new String("ERROR_LOG_MUTEX");

  /**
   * Default payment log mutex
   */
  private static final String PAYMENT_LOG_MUTEX = new String("PAYMENT_LOG_MUTEX");

  /**
   * Map to store activity logger objects
   */
  private static Map activityLogs = new HashMap();

  /**
   * Map to store error logger objects
   */
  private static Map errorLogs = new HashMap();

  /**
   * Map to store payment logger objects
   */
  private static Map paymentLogs = new HashMap();

  /**
   * Class to be logged
   */
  private Class classObject;

  /**
   * local IP address
   */
  private static String m_IPAddress;

  /**
   * Constructor of PaymentLogger.
   * @param classObject Class to be logged
   */
  private PaymentLogger(Class classObject) {
    this.classObject = classObject;
  }

  /**
   * Retrieve logger of the class.
   * <p>
   *
   * @param classObject Class of this logger
   * @return Payment logger of this class is returned.
   */
  public static PaymentLogger getLogger(Class classObject) {
    PaymentLogger returnValue = new PaymentLogger(classObject); //this.classObject = classObject;
    return returnValue;
  }

  /**
   * Log payment activity.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param activityCode Activity code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   */
  public void logPaymentActivity(String applicationID, String branchCode, String uniqueID, String appReferenceID, String activityCode, String requestType, String logDesc, String logObject) {
    try {
      logPaymentActivity(applicationID, branchCode, uniqueID, appReferenceID, activityCode, requestType, logDesc, logObject, null);
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  /**
   * Log payment activity.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param activityCode Activity code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   * @param actualThrowable Actual throwable exception
   */
  public void logPaymentActivity(String applicationID, String branchCode, String uniqueID, String appReferenceID, String activityCode, String requestType, String logDesc, String logObject, Throwable actualThrowable) {
    try {
      Log log = getActivityLog(applicationID, branchCode);

      if (log.isInfoEnabled()) {
        log.info(
          getActivityLogMessage(applicationID, branchCode, uniqueID, appReferenceID, activityCode, requestType, logDesc, logObject),
          actualThrowable);
      }
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  /**
   * Log payment warning message.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param errorCode Error code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   */
  public void logPaymentWarn(String applicationID, String branchCode, String uniqueID, String appReferenceID, String errorCode, String requestType, String logDesc, String logObject) {
    try {
      logPaymentWarn(applicationID, branchCode, uniqueID, appReferenceID, errorCode, requestType, logDesc, logObject, null);
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  /**
   * Log payment warning message, with the actual throwable cause.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param errorCode Error code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   * @param actualThrowable Actual throwable exception
   */
  public void logPaymentWarn(String applicationID, String branchCode, String uniqueID, String appReferenceID, String errorCode, String requestType, String logDesc, String logObject, Throwable actualThrowable) {
    try {
      Log log = getErrorLog(applicationID, branchCode);

      if (log.isWarnEnabled()) {
        log.warn(getErrorLogMessage(applicationID, branchCode, uniqueID, appReferenceID, errorCode, requestType, logDesc, logObject),
          actualThrowable);
      }
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  /**
   * Log payment error.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param errorCode Error code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   */
  public void logPaymentError(String applicationID, String branchCode, String uniqueID, String appReferenceID, String errorCode, String requestType, String logDesc, String logObject) {
    try {
      logPaymentError(applicationID, branchCode, uniqueID, appReferenceID, errorCode, requestType, logDesc, logObject, null);
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  /**
   * Log payment error, with the actual throwable cause.
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param uniqueID   Unique ID is transaction ID in Portal System, payment ID in Payment Server
   * @param appReferenceID Application reference ID
   * @param errorCode Error code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   * @param actualThrowable Actual throwable exception
   */
  public void logPaymentError(String applicationID, String branchCode, String uniqueID, String appReferenceID, String errorCode, String requestType, String logDesc, String logObject, Throwable actualThrowable) {
    try {
      Log log = getErrorLog(applicationID, branchCode);

      if (log.isErrorEnabled()) {
        log.error(
          getErrorLogMessage(applicationID, branchCode, uniqueID, appReferenceID, errorCode, requestType, logDesc, logObject),
          actualThrowable);
      }
    } catch (Exception e) {
      e.printStackTrace(System.err);
    }
  }

  //method for logging message -- BEGIN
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

  //method for logging message -- END

  /**
   * Retrieve activity logger object.
   * <p>
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @return Activity logger is returned.
   *
   */
  private Log getActivityLog(String applicationID, String branchCode) {
    try {
      Class key = this.classObject;
      Log log = (Log) activityLogs.get(key);
      if (log == null) {
        synchronized (ACTIVITY_LOG_MUTEX) { //DLC
          log = (Log) activityLogs.get(key);
          if (log == null) {
            log = LogFactory.getLog(key);
            activityLogs.put(key, log);
          }
        }
      }
      return log;
    } catch (Exception e) {
      e.printStackTrace(System.err);
      return null;
    }
  }

  /**
   * Retrieve error logger object.
   * <p>
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @return Error logger is returned.
   *
   */
  private Log getErrorLog(String applicationID, String branchCode) {
    try {
      Class key = this.classObject;
      Log log = (Log) errorLogs.get(key);
      if (log == null) {
        synchronized (ERROR_LOG_MUTEX) { //DLC
          log = (Log) errorLogs.get(key);
          if (log == null) {
            log = LogFactory.getLog(key);
            errorLogs.put(key, log);
          }
        }
      }
      return log;
    } catch (Exception e) {
      e.printStackTrace(System.err);
      return null;
    }
  }

  /**
   * Retrieve activity logger message.
   * <p>
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param paymentID   Payment ID
   * @param appReferenceID Application reference ID
   * @param activityCode Activity code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   * @return Activity log message is returned.
   *
   */
  private String getActivityLogMessage(String applicationID, String branchCode, String paymentID, String appReferenceID, String activityCode, String requestType, String logDesc, String logObject) {

    StringBuffer logMessage = new StringBuffer();
    logMessage.append(applicationID).append(" ");
    logMessage.append(branchCode).append(" ");
    logMessage.append(paymentID).append(" ");
    logMessage.append(appReferenceID).append(" ");
    logMessage.append(activityCode).append(" ");
    logMessage.append(requestType).append(" ");
    logMessage.append(logDesc).append(" ");
    logMessage.append(logObject);

    return logMessage.toString();
  }

  /**
   * Retrieve error logger message.
   * <p>
   *
   * @param applicationID Application ID
   * @param branchCode  Application branch code
   * @param paymentID   Payment ID
   * @param appReferenceID Application reference ID
   * @param errorCode Error code
   * @param requestType Request type
   * @param logDesc Log description
   * @param logObject Log object content
   * @return Error log message is returned.
   *
   */
  private String getErrorLogMessage(String applicationID, String branchCode, String paymentID, String appReferenceID, String errorCode, String requestType, String logDesc, String logObject) {

    StringBuffer logMessage = new StringBuffer();
    logMessage.append(applicationID).append(" ");
    logMessage.append(branchCode).append(" ");
    logMessage.append(paymentID).append(" ");
    logMessage.append(appReferenceID).append(" ");
    logMessage.append(errorCode).append(" ");
    logMessage.append(requestType).append(" ");
    logMessage.append(logDesc).append(" ");
    logMessage.append(logObject);

    return logMessage.toString();
  }

  private String getLogPattern(String message) {
    return "[" + this.classObject.getName() + "] at [" + m_IPAddress + "] " + message;
  }

  /**
   * Retrieve error logger object.
   * <p>
   * @return Error logger is returned.
   *
   */
  private Log getLog() {
    try {
      Class key = this.classObject;
      Log log = (Log) paymentLogs.get(key);
      if (log == null) {
        synchronized (PAYMENT_LOG_MUTEX) { //DLC
          log = (Log) paymentLogs.get(key);
          if (log == null) {
            log = LogFactory.getLog(key);
            paymentLogs.put(key, log);
          }
        }
      }
      return log;
    } catch (Exception e) {
      e.printStackTrace(System.err);
      return null;
    }
  }

  static {
    try {
      m_IPAddress = InetAddress.getLocalHost().getHostName();
    } catch (Exception e) {
      m_IPAddress = "unknown host";
    }
  }

}
