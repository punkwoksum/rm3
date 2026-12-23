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
package hk.gov.gcis.rm.common.utils;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Common log base.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/11 07:23:05  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/13 08:50:17  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:46:06  gary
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
public abstract class UtilLogBase {

  /**
   * Log
   */
  protected static Log log = LogFactory.getLog(UtilLogBase.class);
	
  /**
   * Log a trace.
   * @param o Object to log
   */
  protected static void logTrace(Object o) {
    if (log.isTraceEnabled()) {
      log.trace(o);
    }
  }
	
  /**
   * Log a trace with cause.
   * @param o Object to log
   * @param t Cause of exception.
   */
  protected static void logTrace(Object o, Throwable t) {
    if (log.isTraceEnabled()) {
      log.trace(o, t);
    }
  }	
	
  /**
   * Log a debug.
   * @param o Object to log
   */
  protected static void logDebug(Object o) {
    if (log.isDebugEnabled()) {
      log.debug(o);
    }
  }
	
  /**
   * Log a debug with exception cause.
   * @param o Object to log
   * @param t Cause of exception.
   */
  protected static void logDebug(Object o, Throwable t) {
    if (log.isDebugEnabled()) {
      log.debug(o, t);
    }
  }	
	
  /**
   * Log an info.
   * @param o Object to log.
   */
  protected static void logInfo(Object o) {
    if (log.isInfoEnabled()) {
      log.info(o);
    }
  }
	
  /**
   * Log an info with exception cause.
   * @param o Object to log
   * @param t Cause of exception.
   */
  protected static void logInfo(Object o, Throwable t) {
    if (log.isInfoEnabled()) {
      log.info(o, t);
    }
  }	
	
  /**
   * Log a warn.
   * @param o Object to log
   */
  protected static void logWarn(Object o) {
    if (log.isWarnEnabled()) {
      log.warn(o);
    }
  }
	
  /**
   * Log a warn with exception cause.
   * @param o Object to log
   * @param t Cause of exception.
   */
  protected static void logWarn(Object o, Throwable t) {
    if (log.isWarnEnabled()) {
      log.warn(o, t);
    }
  }	
	
  /**
   * Log an error.
   * @param o Object to log
   */
  protected static void logError(Object o) {
    if (log.isErrorEnabled()) {
      log.error(o);
    }
  }
	
  /**
   * Log an error with exception cause.
   * @param o Object to log.
   * @param t Cause of exception.
   */
  protected static void logError(Object o, Throwable t) {
    if (log.isErrorEnabled()) {
      log.error(o, t);
    }
  }	
	
  /**
   * Log a fatal.
   * @param o Object to log.
   */
  protected static void logFatal(Object o) {
    if (log.isFatalEnabled()) {
      log.fatal(o);
    }
  }
	
  /**
   * Log a fatal with exception cause.
   * @param o Object to log.
   * @param t Cause of exception.
   */
  protected static void logFatal(Object o, Throwable t) {
    if (log.isFatalEnabled()) {
      log.fatal(o, t);
    }
  }
}
