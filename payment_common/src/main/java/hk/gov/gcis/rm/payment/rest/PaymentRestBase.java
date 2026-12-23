package hk.gov.gcis.rm.payment.rest;

import java.net.InetAddress;
import java.util.HashMap;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.common.utils.StringUtils;

public class PaymentRestBase {
	protected void logFatal(String message) {
		Log log = getLog();

		if (log.isFatalEnabled())
			log.fatal(getLogPattern(message));
	}

	/**
	 * Log a message with FATAL level including the stack trace of second parameter.
	 *
	 * @param message the message to be logged.
	 * @param t       the exception, including the stack trace, to be logged.
	 */
	protected void logFatal(String message, Throwable t) {
		Log log = getLog();

		if (log.isFatalEnabled())
			log.fatal(getLogPattern(message), t);
	}

	/**
	 * Log a message with ERROR level.
	 *
	 * @param message the message to be logged.
	 */
	protected void logError(String message) {
		Log log = getLog();

		if (log.isErrorEnabled())
			log.error(getLogPattern(message));
	}

	/**
	 * Log a message with ERROR level including the stack trace of second parameter.
	 *
	 * @param message the message to be logged.
	 * @param t       the exception, including the stack trace, to be logged.
	 */
	protected void logError(String message, Throwable t) {
		Log log = getLog();

		if (log.isErrorEnabled())
			log.error(getLogPattern(message), t);
	}

	/**
	 * Log a message with WARN level.
	 *
	 * @param message the message to be logged.
	 */
	protected void logWarn(String message) {
		Log log = getLog();

		if (log.isWarnEnabled())
			log.warn(getLogPattern(message));
	}

	/**
	 * Log a message with WARN level including the stack trace of second parameter.
	 *
	 * @param message the message to be logged.
	 * @param t       the exception, including the stack trace, to be logged.
	 */
	protected void logWarn(String message, Throwable t) {
		Log log = getLog();

		if (log.isWarnEnabled())
			log.warn(getLogPattern(message), t);
	}

	/**
	 * Log a message with INFO level.
	 *
	 * @param message the message to be logged.
	 */
	protected void logInfo(String message) {
		Log log = getLog();

		if (log.isInfoEnabled())
			log.info(getLogPattern(message));
	}

	/**
	 * Log a message with INFO level including the stack trace of second parameter.
	 *
	 * @param message the message to be logged.
	 * @param t       the exception, including the stack trace, to be logged.
	 */
	protected void logInfo(String message, Throwable t) {
		Log log = getLog();

		if (log.isInfoEnabled())
			log.info(getLogPattern(message), t);
	}

	/**
	 * Log a message with DEBUG level.
	 *
	 * @param message the message to be logged.
	 */
	protected void logDebug(String message) {
		Log log = getLog();

		if (log.isDebugEnabled())
			log.debug(getLogPattern(message));
	}

	/**
	 * Log a message with DEBUG level including the stack trace of second parameter.
	 *
	 * @param message the message to be logged.
	 * @param t       the exception, including the stack trace, to be logged.
	 */
	protected void logDebug(String message, Throwable t) {
		Log log = getLog();

		if (log.isDebugEnabled())
			log.debug(getLogPattern(message), t);
	}

	/**
	 * Check whether message with FATAL level will be logged.
	 *
	 * @return true if FATAL level message will be logged, false otherwise.
	 */
	protected boolean isFatalEnabled() {
		return getLog().isFatalEnabled();
	}

	/**
	 * Check whether message with ERROR level will be logged.
	 *
	 * @return true if ERROR level message will be logged, false otherwise.
	 */
	protected boolean isErrorEnabled() {
		return getLog().isErrorEnabled();
	}

	/**
	 * Check whether message with WARN level will be logged.
	 *
	 * @return true if WARN level message will be logged, false otherwise.
	 */
	protected boolean isWarnEnabled() {
		return getLog().isWarnEnabled();
	}

	/**
	 * Check whether message with INFO level will be logged.
	 *
	 * @return true if INFO level message will be logged, false otherwise.
	 */
	protected boolean isInfoEnabled() {
		return getLog().isInfoEnabled();
	}

	/**
	 * Check whether message with DEBUG level will be logged.
	 *
	 * @return true if DEBUG level message will be logged, false otherwise.
	 */
	protected boolean isDebugEnabled() {
		return getLog().isDebugEnabled();
	}

	// method for logging error that would be captured by network manager
	/**
	 * Log a message with FATAL level to the centralized log repository.
	 *
	 * @param message the message to be logged.
	 */
	protected void logNetworkFatal(String message) {
		try {
			Log log = getNetworkLog();

			if (log.isFatalEnabled())
				log.fatal(getLogPattern(message));
		} catch (Exception e) {
			logError("Failed to log fatal message to network manager.", e);
		}
	}

	/**
	 * Log a message with ERROR level to the centralized log repository.
	 *
	 * @param message the message to be logged.
	 */
	protected void logNetworkError(String message) {
		try {
			Log log = getNetworkLog();

			if (log.isErrorEnabled())
				log.error(getLogPattern(message));
		} catch (Exception e) {
			logError("Failed to log error message to network manager.", e);
		}
	}

	/**
	 * Check whether message with FATAL level will be logged to the centralized log
	 * repository.
	 *
	 * @return true if FATAL level message will be logged, false otherwise.
	 */
	protected boolean isNetworkLogFatalEnabled() {
		try {
			return getNetworkLog().isFatalEnabled();
		} catch (Exception e) {
			return false;
		}
	}

	/**
	 * Check whether message with ERROR level will be logged to the centralized log
	 * repository.
	 *
	 * @return true if ERROR level message will be logged, false otherwise.
	 */
	protected boolean isNetworkLogErrorEnabled() {
		try {
			return getNetworkLog().isErrorEnabled();
		} catch (Exception e) {
			return false;
		}
	}
	// protected methods -- END

	// private methods -- BEGIN
	private String getLogPattern(String message) {
		return "[" + getClass().getName() + "] at [" + m_IPAddress + "] " + StringUtils.escapeLog(message);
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

	private Log getNetworkLog() throws Exception {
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
	// private methods -- END

	// private data members -- BEGIN
	private static String m_IPAddress;
	private static HashMap m_logs = new HashMap();
	private static HashMap m_networkLogs = new HashMap();
	// private data members -- END

	// private constants -- BEGIN
	private static final String LOG_MUTEX = new String("LOG_MUTEX");
	private static final String NETWORK_LOG_MUTEX = new String("NETWORK_LOG_MUTEX");
	// private constants -- END

	static {
		try {
			m_IPAddress = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			m_IPAddress = "unknown host";
		}
	}
}