package hk.gov.gcis.rm.payment.paymentclient.testing;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.common.utils.network.HttpsURLConnector;
import hk.gov.gcis.rm.common.utils.network.IURLConnector;

import static java.lang.Integer.parseInt;

/**
 * Utility class to check URL
 */
public class UrlCheck {
	/**
	 * The logger.
	 */
	private static final Log logger = LogFactory.getLog(UrlCheck.class);

	/**
	 * Check pattern.
	 *
	 * @param urlConnector the url connector
	 * @param config       the url check config
	 * @return true, if successful
	 */
	public UrlCheckResult checkPattern(IURLConnector urlConnector, HealthCheckConfig config) {
		HttpURLConnection urlConnection;
		try {
			urlConnection = (HttpURLConnection) urlConnector.createURLConnection(config.url);
		} catch (IOException e) {
			return new UrlCheckResult(false, -1, e.getMessage());
		}

		InputStream is;
		try {
			is = urlConnector.httpMethodGet(urlConnection, config.timeoutInSeconds);
		} catch (InterruptedIOException e) {
			// Customized exception while timeout
			return new UrlCheckResult(false, -1, e.getMessage());
		} catch (IOException e) {
			is = urlConnection.getErrorStream();
		}

		String entity;
		try {
			entity = read(is);
		} catch (IOException e) {
			return new UrlCheckResult(false, -1, e.getMessage());
		}

		int responseCode;
		try {
			responseCode = urlConnection.getResponseCode();
		} catch (IOException e) {
			return new UrlCheckResult(false, -1, entity);
		}

		if (config.expectedResponseCode != responseCode) {
			return new UrlCheckResult(false, responseCode, entity);
		}

		Pattern p = Pattern.compile(config.expectedPattern);
		Matcher m = p.matcher(entity);
		if (m.find()) {
			logger.debug(">>> health check pattern: '%s' is found".formatted(config.expectedPattern));
			return new UrlCheckResult(true, responseCode, entity);
		} else {
			return new UrlCheckResult(false, responseCode, entity);
		}
	}

	private static String read(InputStream inputStream) throws IOException {
		BufferedInputStream bis = new BufferedInputStream(inputStream);
		ByteArrayOutputStream buf = new ByteArrayOutputStream();
		for (int result = bis.read(); result != -1; result = bis.read()) {
			buf.write((byte) result);
		}
		return buf.toString("UTF-8");
	}

	/**
	 * The main method.
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		try {
			UrlCheck urlCheck = new UrlCheck();
			HealthCheckConfig config = new HealthCheckConfig(args[0], parseInt(args[1]), args[2], parseInt(args[3]), 3, 5);
			UrlCheckResult isFound = urlCheck.checkPattern(new HttpsURLConnector(), config);
			logger.info(">>>> result = " + isFound);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
		}
	}

	static class UrlCheckResult {
		final boolean successful;

		final int code;

		final String entity;

		private UrlCheckResult(boolean successful, int code, String entity) {
			this.successful = successful;
			this.code = code;
			this.entity = entity;
		}

		@Override
		public String toString() {
			return "UrlCheckResult{" +
					"successful=" + successful +
					", code=" + code +
					", entity='" + entity + '\'' +
					'}';
		}
	}
}
