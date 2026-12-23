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
package hk.gov.gcis.rm.common.utils.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.Properties;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.StringUtils;

/**
 * Opens a HTTPS (SSL) URL connection to a site.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2016/11/16 07:57:48  shing
 * <br/>SRAA 2016 Absolute Path Traversal : PATTERN read from System Property
 * <br/>
 * <br/>Revision 1.12  2016/11/16 03:49:17  shing
 * <br/>SRAA 2016 1560-1564 Absolute Path Traversal
 * <br/>
 * <br/>Revision 1.11  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2006/11/06 10:33:32  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/11/02 03:02:11  alexis
 * <br/>Remove system property java.protocol.handler.pkgs
 * <br/>
 * <br/>Revision 1.8  2006/09/15 04:15:25  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.7  2006/08/14 09:17:30  stanley
 * <br/>Change JSSE impl.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:57:32  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:01:25  gary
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
public class HttpsURLConnector extends HttpURLConnector {

	private static final String URL_PATTERN = "^https://.*";
	private static final String FILE_PATTERN = System.getProperty("FILE_PATTERN", "^/.*"); // TODO SRAA 2016 1562: Absolute Path Traversal source!!!

	/**
	 * Obtain an URLConnection to the given source.  HTTPS (SSL) is expected.
	 * @param urlString the URL string.
	 * @return URLConnection the instance of URLConnection.
	 * @throws MalformedURLException invalid url string.
	 * @throws IOException I/O exception.
	 */
	public URLConnection createURLConnection(String urlString)
			throws MalformedURLException, IOException {
		URLConnection urlConnect = null;
		try {
			//System.setProperty("java.protocol.handler.pkgs",
			//"com.sun.net.ssl.internal.www.protocol");
			setSystemPropertiesForProxy();
			TrustManager[] trustManager = {new RelaxedX509TrustManager()};
			SSLContext sslContext = SSLContext.getInstance(SSL_PROTOCOL_TLS);
			sslContext.init(null, trustManager, new SecureRandom());
			SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();

			URL httpURL = new URL(urlString);
			urlConnect = httpURL.openConnection();

			if (urlConnect instanceof HttpsURLConnection httpsURLConnect) {
				httpsURLConnect.setSSLSocketFactory(sslSocketFactory);
				httpsURLConnect.setHostnameVerifier(new RelaxedHostnameVerifier());
			}

		} catch (Exception e) {
			//e.printStackTrace(System.err);
			//all exception will be caught and IOException will be re-thrown
			//instead.
			throw new IOException(e.toString());
		}
		//set request header elements
		setRequestHeader(urlConnect);
		return urlConnect;
	}

	protected void setSystemPropertiesForProxy() {
		if (m_useHTTPProxy) {
			System.setProperty(SYSTEM_PROPERTY_HTTPS_PROXY_HOST_NAME, m_proxyHost);
			System.setProperty(SYSTEM_PROPERTY_HTTPS_PROXY_PORT_NAME, m_proxyPort);
		}
	}

	//main() for standlone testings -- BEGIN
	/**
	 * The test routine.
	 *
	 * @param args the argument array.
	 */
	public static void main(String[] args) { //$IGN_Always_comment_main_method$<working as intended> //$IGN_Do_not_hide_inherited_static_methods$<working as intended>
		try {
			//check number of parameters
			if (args.length > 0 && args[0].equalsIgnoreCase("-h")) {
				System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
				.println(" Usage: HttpsURLConnector [property file] [Https URL]");
				System.exit(0); //$IGN_Use_System_dot_exit_with_care$<working as intended>
			}

			HttpsURLConnector urlConnector = new HttpsURLConnector();
			if (args.length > 0) {
				if (!StringUtils.checkPath(args[0], FILE_PATTERN)) {
					System.out.println("path of [property file] is not permitted.");
					return;
				}
				Properties runTimeProperties = PropertiesUtils.loadPropertiesFile(args[0]);
				urlConnector.init(runTimeProperties);
			}

			String urlStr = null;
			if (args.length > 1) {
				if (!StringUtils.checkPath(args[1], URL_PATTERN)) {
					System.out.println("path of [Https URL] is not permitted.");
					return;
				}
				urlStr = args[1];
			} else {
				InputStreamReader inStreamReader = null;
				BufferedReader bufReader = null;
				try {
					inStreamReader = new InputStreamReader(System.in); //$IGN_Avoid_standard_output_input_error$<working as intended>
					bufReader = new BufferedReader(inStreamReader);
					System.out.print("input URL (https) : "); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
					urlStr = bufReader.readLine();
				} finally {
					if (bufReader != null) {
						bufReader.close();
					} //$IGN_Always_use_braces_with_if_or_else$<readable>
					if (inStreamReader != null) {
						inStreamReader.close();
					} //$IGN_Always_use_braces_with_if_or_else$<readable>
				}
			}

			HttpURLConnection httpURLConnect = (HttpURLConnection) urlConnector.createURLConnection(urlStr);
			httpURLConnect.setRequestMethod(HTTP_REQUEST_METHOD_GET_NAME);
			URLConnection urlConnect = httpURLConnect;

			//need to call connect() explicitly;
			//otherwise, exception will NOT be thrown in some cases.
			urlConnect.connect();
			System.out.println("urlConnect [" + urlConnect + "]"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

			String respHeader = urlConnect.getHeaderField(0); //get the first line of HTTP response
			System.out.println("respHeader [" + respHeader + "]"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

			if (respHeader != null //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
					&& respHeader.indexOf(String//$IGN_Avoid_using_valueOf_on_java_lang_String$<working as intended>
							.valueOf(HttpURLConnection.HTTP_OK)) > -1) {
				InputStream urlInputStream = urlConnect.getInputStream();
				InputStreamReader urlInputStreamReader = new InputStreamReader(urlInputStream);
				BufferedReader urlBufReader = new BufferedReader(urlInputStreamReader);
				try {
					urlConnector.dumpContent(urlBufReader, System.out); //$IGN_Avoid_standard_output_input_error$<working as intended>
				} finally {
					urlBufReader.close();
					urlInputStreamReader.close();
					urlInputStream.close();
				}
			}
		} catch (IOException ioEx) {
			ioEx.printStackTrace(System.err); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Avoid_calling_printStackTrace_method_of_Throwable_objects$<working as intended>
		} catch (Exception ex) {
			ex.printStackTrace(System.err); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Avoid_calling_printStackTrace_method_of_Throwable_objects$<working as intended>
		}
	}

	private static final String SYSTEM_PROPERTY_HTTPS_PROXY_HOST_NAME = "https.proxyHost";

	private static final String SYSTEM_PROPERTY_HTTPS_PROXY_PORT_NAME = "https.proxyPort";

	private static final String SSL_PROTOCOL_TLS = "TLS";
}
