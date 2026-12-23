package hk.gov.gcis.rm.payment.paymentclient.testing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.common.exception.InvalidPropertyException;
import hk.gov.gcis.rm.common.exception.MissingPropertyException;
import hk.gov.gcis.rm.common.utils.network.IURLConnector;
import hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.client.DefaultPaymentClientKitRestImpl;
import hk.gov.gcis.rm.payment.paymentclient.client.DefaultPaymentClientKitSoapImpl;
import hk.gov.gcis.rm.payment.paymentclient.client.IPaymentClientKit;
import hk.gov.gcis.rm.payment.paymentclient.client.PropertyNames;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * The Class Health Check for FI.
 */
public class FiHealthCheck {
	static {
		System.setProperty("https.protocols", "TLSv1.1,TLSv1.2");
	}

	/**
	 * The logger.
	 */
	private static final Log logger = LogFactory.getLog(FiHealthCheck.class);

	private final IPaymentClientKit clientKit;
	private final UrlCheck urlCheck;
	private final UrlConnectorProvider urlConnectorProvider;
	private final HealthCheckConfigurer healthCheckConfigurer;

	/**
	 * Instantiates a new fi health check.
	 *
	 * @param propertiesFilePath the properties file path
	 */
	public FiHealthCheck(String propertiesFilePath)
			throws IOException, PaymentException {
		Properties properties = PropertiesUtils.loadPropertiesFile(propertiesFilePath);
		this.clientKit = getClientKit(properties);
		this.urlConnectorProvider = new UrlConnectorProvider(properties);
		this.urlCheck = new UrlCheck();
		this.healthCheckConfigurer = new HealthCheckConfigurer(properties);
	}

	/**
	 * The main method.
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		try {
			FiHealthCheck pgm = new FiHealthCheck(args[0]);
			pgm.start();
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
		}
	}

	/**
	 * Start.
	 *
	 * @throws PaymentException the payment exception
	 * @throws IOException      Signals that an I/O exception has occurred.
	 */
	public void start() throws PaymentException, IOException {
		List<PaymentMethodAvailStatusInfo> infoList = clientKit.enquirePaymentMethodAvailStatus(new ArrayList<AvailPaymentMethodInfo>());
		if (infoList == null || infoList.isEmpty()) {
			return;
		}
		logger.info("=== Payment Method Available Status Info ===");
		for (PaymentMethodAvailStatusInfo info : infoList) {
			checkPaymentMethodAvailability(info);
		}
	}

	private static IPaymentClientKit getClientKit(Properties properties) throws PaymentException {
		IPaymentClientKit paymentClientKit;
		String wsType = properties.getProperty(PropertyNames.PAYMENT_WS_TYPE);
		if (wsType != null && wsType.equalsIgnoreCase("REST")) {
			paymentClientKit = new DefaultPaymentClientKitRestImpl();
		} else {
			paymentClientKit = new DefaultPaymentClientKitSoapImpl();
		}
		paymentClientKit.init(properties);
		return paymentClientKit;
	}

	private void checkPaymentMethodAvailability(PaymentMethodAvailStatusInfo info) {
		HealthCheckConfig config = healthCheckConfigurer.getConfig(info);
		if (config == null) {
			return;
		}

		logger.info("== Test url: %s ==".formatted(config.url));
		IURLConnector connector;
		try {
			connector = urlConnectorProvider.getConnector(config.url);
		} catch (InvalidPropertyException e) {
			logger.error("Can't find proper IURLConnector for url %s".formatted(config.url));
			return;
		} catch (MissingPropertyException e) {
			logger.error("Can't find proper IURLConnector for url %s".formatted(config.url));
			return;
		}

		boolean isFound = false;
		List<UrlCheck.UrlCheckResult> failedResults = new ArrayList<UrlCheck.UrlCheckResult>();
		for (int trial = 0; trial < config.maxTrial; trial++) {
			try {
				UrlCheck.UrlCheckResult urlCheckResult = urlCheck.checkPattern(connector, config);
				if (urlCheckResult.successful) {
					isFound = true;
					break;
				}

				failedResults.add(urlCheckResult);
				Thread.sleep(config.trialIdle * 1000L);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			} catch (Exception e) {
				logger.warn("Fail to test url :%s %s".formatted(config.url, e.getMessage()), e);
			}
		}

		String fiCode = info.getFiCode();
		if (isFound) {
			logger.info("== PASS! The health check of %s passed ==".formatted(fiCode));
			return;
		}

		logger.info("Configuration of health check of %s: %s".formatted(fiCode, config));
		for (int trial = 0; trial < failedResults.size(); trial++) {
			UrlCheck.UrlCheckResult failedResult = failedResults.get(trial);
			logger.info("Result from health check trial #%d: %s".formatted(trial, failedResult));
		}
		logger.error("== FAIL! The health check of %s failed ==".formatted(fiCode));
	}
}
