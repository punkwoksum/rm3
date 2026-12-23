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
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Interface for fowarding logging request to third party logging module.<br/>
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
public interface ILogger {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Check whether the logging of mesaages with debug level is enabled or not.
   *
   * @return true if the logging of mesaages with debug level is enabled, false otherwise.
   */
  public boolean isDebugEnabled();

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   */
  public void logDebug(String message);

  /**
   * Log a message with debug level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logDebug(String message, Throwable throwable);

  /**
   * Check whether the logging of mesaages with informative level is enabled or not.
   *
   * @return true if the logging of mesaages with informative level is enabled, false otherwise.
   */
  public boolean isInfoEnabled();

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   */
  public void logInfo(String message);

  /**
   * Log a message with informative level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logInfo(String message, Throwable throwable);

  /**
   * Check whether the logging of mesaages with warn level is enabled or not.
   *
   * @return true if the logging of mesaages with warn level is enabled, false otherwise.
   */
  public boolean isWarnEnabled();

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   */
  public void logWarn(String message);

  /**
   * Log a message with warn level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logWarn(String message, Throwable throwable);

  /**
   * Check whether the logging of mesaages with error level is enabled or not.
   *
   * @return true if the logging of mesaages with error level is enabled, false otherwise.
   */
  public boolean isErrorEnabled();

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   */
  public void logError(String message);

  /**
   * Log a message with error level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logError(String message, Throwable throwable);

  /**
   * Check whether the logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the logging of mesaages with fatal level is enabled, false otherwise.
   */
  public boolean isFatalEnabled();

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   */
  public void logFatal(String message);

  /**
   * Log a message with fatal level.
   *
   * @param message the message to be logged.
   * @param throwable the stacktrace to be logged alongside with the message.
   */
  public void logFatal(String message, Throwable throwable);

  /**
   * Check whether the centralized logging of mesaages with error level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with error level is enabled, false otherwise.
   */
  public boolean isNetworkErrorEnabled();

  /**
   * Log a message with error level to centralized destination.
   *
   * @param message the message to be logged.
   */
  public void logNetworkError(String message);

  /**
   * Check whether the centralized logging of mesaages with fatal level is enabled or not.
   *
   * @return true if the centralized logging of mesaages with fatal level is enabled, false otherwise.
   */
  public boolean isNetworkFatalEnabled();

  /**
   * Log a message with fatal level to centralized destination.
   *
   * @param message the message to be logged.
   */
  public void logNetworkFatal(String message);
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
