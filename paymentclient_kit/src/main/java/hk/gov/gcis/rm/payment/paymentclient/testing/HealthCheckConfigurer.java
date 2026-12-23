package hk.gov.gcis.rm.payment.paymentclient.testing;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;

import static hk.gov.gcis.rm.common.utils.StringUtils.isEmpty;
import static java.lang.Integer.parseInt;

/**
 * The Class Configuring Health Check for FI.
 */
public class HealthCheckConfigurer {
	/**
	 * The logger.
	 */
	private static final Log logger = LogFactory.getLog(HealthCheckConfigurer.class);

	private final Properties properties;

	private final Map<String, HealthCheckConfig> healthCheckConfigCache = new HashMap<String, HealthCheckConfig>();

	public HealthCheckConfigurer(Properties properties) {
		this.properties = properties;
	}

	private static String trimToNull(String str) {
		String ts = str == null ? null : str.trim();
		return isEmpty(ts) ? null : ts;
	}

	private String getString(String propKey, String fiCode) {
		String prop = propKey.formatted(fiCode);
		return trimToNull(properties.getProperty(prop));
	}

	private Integer getInteger(String propKey, String fiCode, Integer defaultValue) {
		String prop = propKey.formatted(fiCode);
		String propValue = trimToNull(properties.getProperty(prop));
		if (propValue == null) {
			return defaultValue;
		}

		try {
			return parseInt(propValue);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	/**
	 * @param info PaymentMethodAvailStatusInfo from IPaymentClientKit
	 * @return Health Check Config
	 */
	public HealthCheckConfig getConfig(PaymentMethodAvailStatusInfo info) {
		String fiCode = info.getFiCode();
		char activeInd = info.getActiveInd();
		if (activeInd != 'Y' && activeInd != 'y') {
			logger.info("Health check of %s is disabled".formatted(fiCode));
			return null;
		}

		logger.info("Health check of %s is enabled".formatted(fiCode));
		HealthCheckConfig healthCheckConfig = healthCheckConfigCache.get(fiCode);
		if (healthCheckConfig == null) {
			return prepareConfig(fiCode);
		} else {
			return healthCheckConfig;
		}
	}

	private HealthCheckConfig prepareConfig(String fiCode) {
		String url = trimToNull(getString("HTTP_TEST_%s_URL", fiCode));
		if (url == null) {
			logger.error("Can't find HTTP_TEST_%s_URL from the properties file".formatted(fiCode));
			return null;
		}

		String expectedResponseCode = getString("HTTP_TEST_%s_EXPECTED_RESPONSE_CODE", fiCode);
		int expectedResponseCodeValue = 200;
		if (expectedResponseCode != null) {
			try {
				expectedResponseCodeValue = parseInt(expectedResponseCode);
			} catch (NumberFormatException e) {
				logger.error("Can't find proper formatted HTTP_TEST_%s_EXPECTED_RESPONSE_CODE from the properties file".formatted(fiCode));
				return null;
			}
		}

		String expectedPattern = getString("HTTP_TEST_%s_EXPECTED_PATTERN", fiCode);
		if (expectedPattern == null) {
			logger.error("Can't find HTTP_TEST_%s_EXPECTED_PATTERN from the properties file".formatted(fiCode));
			return null;
		}
		logger.info("Health check pattern of %s: %s".formatted(fiCode, expectedPattern));

		Integer timeoutInSeconds = getInteger("HTTP_TEST_%s_TIMEOUT", fiCode, 60);
		Integer maxTrial = getInteger("HTTP_TEST_%s_MAX_TRIAL", fiCode, 3);
		Integer trialIdle = getInteger("HTTP_TEST_%s_TRIAL_IDLE", fiCode, 5);

		HealthCheckConfig healthCheckConfig = new HealthCheckConfig(url, expectedResponseCodeValue, expectedPattern,
				timeoutInSeconds, maxTrial, trialIdle);
		healthCheckConfigCache.put(fiCode, healthCheckConfig);

		return healthCheckConfig;
	}
}
