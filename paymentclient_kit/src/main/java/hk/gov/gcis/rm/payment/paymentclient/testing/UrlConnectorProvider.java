package hk.gov.gcis.rm.payment.paymentclient.testing;

import java.util.Properties;

import hk.gov.gcis.rm.common.exception.InvalidPropertyException;
import hk.gov.gcis.rm.common.exception.MissingPropertyException;
import hk.gov.gcis.rm.common.utils.network.HttpURLConnector;
import hk.gov.gcis.rm.common.utils.network.HttpsURLConnector;
import hk.gov.gcis.rm.common.utils.network.IURLConnector;

public class UrlConnectorProvider {
	private final Properties properties;

	private IURLConnector httpConnector;
	private IURLConnector httpsConnector;

	/**
	 * Instantiates a new UrlCheck
	 *
	 * @param properties the properties file
	 */
	public UrlConnectorProvider(Properties properties) {
		this.properties = properties;
	}


	/**
	 * Get connector for HTTP/HTTPS.
	 *
	 * @param url the url
	 * @return IURLConnector
	 * @throws MissingPropertyException the missing property exception.
	 * @throws InvalidPropertyException the invalid property exception.
	 */
	public IURLConnector getConnector(String url)
			throws InvalidPropertyException, MissingPropertyException {
		if (url.length() > 5 && url.substring(0, 5).equalsIgnoreCase("https")) {
			if (httpsConnector == null) {
				httpsConnector = new HttpsURLConnector();
				httpsConnector.init(properties);
			}
			return httpsConnector;
		} else {
			if (httpConnector == null) {
				httpConnector = new HttpURLConnector();
				httpConnector.init(properties);
			}
			return httpConnector;
		}
	}
}
