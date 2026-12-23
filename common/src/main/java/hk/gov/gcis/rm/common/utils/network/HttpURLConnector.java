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
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;

import hk.gov.gcis.rm.common.exception.InvalidPropertyException;
import hk.gov.gcis.rm.common.exception.MissingPropertyException;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.encoder.EncoderUtils;
import hk.gov.gcis.rm.common.utils.file.WriterUtils;

/**
 * Provides functions for HTTP URL connection.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2016/11/16 03:49:17  shing
 * <br/>SRAA 2016 1560-1564 Absolute Path Traversal
 * <br/>
 * <br/>Revision 1.14  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.13  2006/11/06 10:29:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.12  2006/10/05 02:46:18  stanley
 * <br/>fix: java.lang.IllegalMonitorStateException: current thread not owner
 * <br/>
 * <br/>Revision 1.11  2006/09/15 04:15:25  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.10  2006/07/11 12:38:33  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.8  2006/07/07 10:52:02  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.7  2006/07/06 09:42:22  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/30 02:52:47  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.4  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:58:53  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:04:29  gary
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
 */
public class HttpURLConnector implements IURLConnector { //$IGN_Do_not_declare_unnecessary_constructor$<readable>

	/**
	 * HTTP REQUEST METHOD GET NAME.
	 */
	public static final String HTTP_REQUEST_METHOD_GET_NAME = "GET";

	/**
	 * HTTP REQUEST METHOD PUT NAME.
	 */
	public static final String HTTP_REQUEST_METHOD_PUT_NAME = "PUT";

	/**
	 * HTTP REQUEST METHOD HEAD NAME.
	 */
	public static final String HTTP_REQUEST_METHOD_HEAD_NAME = "HEAD";

	/**
	 * HTTP REQUEST METHOD DELETE NAME.
	 */
	public static final String HTTP_REQUEST_METHOD_DELETE_NAME = "DELETE";

	/**
	 * HTTP REQUEST METHOD POST NAME.
	 */
	public static final String HTTP_REQUEST_METHOD_POST_NAME = "POST";

	/**
	 * HTTP proxy host property.
	 */
	public static final String HTTP_PROXY_HOST_PROPERTY = "HTTP_PROXY_HOST";

	/**
	 * HTTP proxy port property.
	 */
	public static final String HTTP_PROXY_PORT_PROPERTY = "HTTP_PROXY_PORT";

	/**
	 * HTTP proxy user property.
	 */
	public static final String HTTP_PROXY_USER_PROPERTY = "HTTP_PROXY_USER";

	/**
	 * HTTP proxy password property.
	 */
	public static final String HTTP_PROXY_PASSWORD_PROPERTY = "HTTP_PROXY_PASSWORD";

	/**
	 * HTTP user property.
	 */
	public static final String HTTP_USER_PROPERTY = "HTTP_USER";

	/**
	 * HTTP password property.
	 */
	public static final String HTTP_PASSWORD_PROPERTY = "HTTP_PASSWORD";

	/**
	 * Request header.
	 */
	protected Hashtable<String, String> m_requestHeader = new Hashtable<String, String>(); //$IGN_Always_declare_instance_fields_private$<working as intended> //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended> //$IGN_Define_initial_capacities$<working as intended>

	/**
	 * Http user.
	 */
	protected String m_httpUser = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Http password.
	 */
	protected char[] m_httpPassword = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Http proxy.
	 */
	protected boolean m_useHTTPProxy = false; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Proxy host.
	 */
	protected String m_proxyHost = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Proxy port.
	 */
	protected String m_proxyPort = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Proxy user.
	 */
	protected String m_proxyUser = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	/**
	 * Proxy password.
	 */
	protected char[] m_proxyPassword = null; //$IGN_Always_declare_instance_fields_private$<working as intended>

	private static final String SYSTEM_PROPERTY_PROXY_SET_NAME = "proxySet";

	private static final String SYSTEM_PROPERTY_PROXY_HOST_NAME = "proxyHost";

	private static final String SYSTEM_PROPERTY_PROXY_PORT_NAME = "proxyPort";

	private static final String SYSTEM_PROPERTY_PROXY_AUTHENTICATION_NAME = "Proxy-Authentication";

	private static final String SYSTEM_PROPERTY_AUTHORIZATION_NAME = "Authorization";

	private static final String URL_PATTERN = "^http://.*";
	private static final String FILE_PATTERN = System.getProperty("FILE_PATTERN", "^/.*"); // SRAA 2016 1561: Absolute Path Traversal source!!!

	/**
	 * Constructor.
	 */
	public HttpURLConnector() {}

	/**
	 * Init the instance variables.
	 * @param appProperties application properties
	 * @throws MissingPropertyException
	 * @throws InvalidPropertyException
	 */
	public void init(Properties appProperties)
			throws MissingPropertyException, InvalidPropertyException {
		m_useHTTPProxy = false;
        try {
		m_proxyHost = appProperties.getProperty(HTTP_PROXY_HOST_PROPERTY);
		if (m_proxyHost != null) { //not found. Assume no proxy authentication required

			m_proxyPort = appProperties.getProperty(HTTP_PROXY_PORT_PROPERTY);
			if (m_proxyPort == null) {
				throw new MissingPropertyException(
						"Missing property [" + HTTP_PROXY_PORT_PROPERTY + "] when property [" + HTTP_PROXY_HOST_PROPERTY + "] is present",
						HTTP_PROXY_PORT_PROPERTY);
			}

			m_proxyUser = appProperties.getProperty(HTTP_PROXY_USER_PROPERTY);
			if (m_proxyUser != null) {
				m_proxyPassword = appProperties.getProperty(HTTP_PROXY_PASSWORD_PROPERTY).toCharArray();
				if (m_proxyPassword == null) {
					throw new MissingPropertyException(
							"Missing property [" + HTTP_PROXY_PASSWORD_PROPERTY + "] when property [" + HTTP_PROXY_USER_PROPERTY + "] is present",
							HTTP_PROXY_PASSWORD_PROPERTY);
				}

				//set proxy authorization header
				addProxyAuthorization(m_proxyUser, new String(m_proxyPassword));
			}
			m_useHTTPProxy = true;
		}

		m_httpUser = appProperties.getProperty(HTTP_USER_PROPERTY);
		if (m_httpUser != null) //not found. Assume no basic authentication required
		{
			m_httpPassword = appProperties.getProperty(HTTP_PASSWORD_PROPERTY).toCharArray();
			if (m_httpPassword == null) {
				throw new MissingPropertyException(
						"Missing property [" + HTTP_PASSWORD_PROPERTY + "] when property [" + HTTP_USER_PROPERTY + "] is present",
						HTTP_PASSWORD_PROPERTY);
			}

			//set basic authorization header
			addBasicAuthorization(m_httpUser, new String(m_httpPassword));
		}
        } finally {
			if(m_httpPassword!=null) {
				Arrays.fill(m_httpPassword, ' ');
			}
			if(m_proxyPassword!=null) {
				Arrays.fill(m_proxyPassword, ' ');
			}
        }
	}

	/**
	 * Create URLConnection object.
	 * @param urlString url string
	 * @return URLConnection
	 * @throws MalformedURLException
	 * @throws IOException
	 */
	public URLConnection createURLConnection(String urlString)
			throws MalformedURLException, IOException {
		setSystemPropertiesForProxy();
		URL httpURL = new URL(urlString);
		URLConnection httpURLConn = httpURL.openConnection();
		//set request header elements
		setRequestHeader(httpURLConn);
		return httpURLConn;
	}

	/**
	 * Get input stream from http connection.
	 * @param urlConnection URLConnection.
	 * @param timeout time out in seconds.
	 * @return input stream.
	 * @throws InterruptedIOException Interrupted I/O exception in operation.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream getInputStream(URLConnection urlConnection, int timeout)
			throws InterruptedIOException, IOException {
		InputStreamThread inputStreamThread = new InputStreamThread(urlConnection);
		inputStreamThread.start();
		long elaspedTime = 0L;
		long timeoutValue = timeout * 1000L;
		InputStream inputStream = null;
		do {
			if (inputStreamThread.isInputStream()) {
				inputStream = inputStreamThread.getInputStream();
				break;
			}
			if (inputStreamThread.isIOException()) {
				throw inputStreamThread.getIOException();
			}
			try { //$IGN_Place_try_catch_out_of_loop$<working as intended>
				synchronized (this) { //$IGN_Avoid_Synchronized_blocks$<working as intended> //$IGN_Avoid_synchronized_blocks_in_loop$<working as intended>
					this.wait(100L); //0.1 second //$IGN_Avoid_public_semaphores$
				}
			} catch (InterruptedException ex) {//$IGN_Always_use_caught_exception$<working as intended>
			}
			if ( ( elaspedTime += 100L ) > timeoutValue && timeoutValue > 0L) { //$IGN_Avoid_assignment_in_if$<readable>
				throw new InterruptedIOException("Timeout while trying to connect " + urlConnection.getURL());
			}
		} while (true);
		return inputStream;
	}

	/**
	 * Get input stream from http get method.
	 * @param urlConnection HttpURLConnection.
	 * @return InputStream of the response using HTTP GET.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream httpMethodGet(HttpURLConnection urlConnection)
			throws IOException {
		return httpMethodGet(urlConnection, 0);
	}

	/**
	 * Get input stream from http get method.
	 * @param urlConnection HttpURLConnection.
	 * @param timeoutInSeconds timeout seconds.
	 * @return InputStream the input stream.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream httpMethodGet(HttpURLConnection urlConnection, int timeoutInSeconds)
			throws IOException {
		urlConnection.setUseCaches(false);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_GET_NAME);
		return getInputStream(urlConnection, timeoutInSeconds);
	}

	/**
	 * Get the response code from http get method.
	 * @param urlConnection HttpURLConnection.
	 * @param fileNameToSave file name to save the response using HTTP GET method.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodGet(HttpURLConnection urlConnection, String fileNameToSave)
			throws IOException {
		return httpMethodGet(urlConnection, fileNameToSave, 0);
	}

	/**
	 * Get the response code from http get method.
	 * @param urlConnection HttpURLConnection.
	 * @param fileNameToSave file name to save the response using HTTP GET method.
	 * @param timeoutInSeconds timeout seconds.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodGet(HttpURLConnection urlConnection, String fileNameToSave, int timeoutInSeconds)
			throws IOException {
		InputStream urlInputStream = httpMethodGet(urlConnection, timeoutInSeconds);
		try {
			WriterUtils.saveInputStreamToFile(urlInputStream, fileNameToSave, false);
			return urlConnection.getResponseCode();
		} finally {
			if (urlInputStream!=null) {
				urlInputStream.close();
			}
		}
	}

	/**
	 * Get the response code from HTTP PUT method.
	 * @param urlConnection HttpURLConnection.
	 * @param fileNameToPut file name to save the response using HTTP PUT method.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodPut(HttpURLConnection urlConnection, String fileNameToPut)
			throws IOException {
		urlConnection.setDoOutput(true);
		urlConnection.setDoInput(true);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_PUT_NAME);

		OutputStream urlOutputStream = urlConnection.getOutputStream();
		try {
			WriterUtils.saveFileToOutputStream(fileNameToPut, urlOutputStream);
			return urlConnection.getResponseCode();
		} finally {
			if (urlOutputStream != null) {
				urlOutputStream.close();
			}
		}
	}

	/**
	 * Get the response code from http delete method.
	 * @param urlConnection HttpURLConnection.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodDelete(HttpURLConnection urlConnection)
			throws IOException {
		urlConnection.setDoInput(true);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_DELETE_NAME);
		return urlConnection.getResponseCode();
	}

	/**
	 * Get the response code from http post method.
	 * @param urlConnection HttpURLConnection.
	 * @param formElements hashtable of (form name, value) pair.
	 * @return input stream of response.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements)
			throws IOException { //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
		return httpMethodPost(urlConnection, formElements, 0);
	}

	/**
	 * Get the input stream from http post method.
	 * @param urlConnection HttpURLConnection.
	 * @param formElements hashtable of (form name, value) pair.
	 * @param timeoutInSeconds timeout seconds.
	 * @return input stream of response.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream httpMethodPost(HttpURLConnection urlConnection, //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended>
			Hashtable formElements, int timeoutInSeconds)
					throws IOException { //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
		urlConnection.setUseCaches(false);
		urlConnection.setDoOutput(true);
		urlConnection.setDoInput(true);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_POST_NAME);
		urlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
		//write the form elements as post data
		DataOutputStream dataOutputStream = new DataOutputStream(urlConnection//$IGN_Use_buffered_IO$<working as intended>
				.getOutputStream());
		try {
			dataOutputStream.writeBytes(toEncodedString(formElements));
		} finally {
			dataOutputStream.flush();
			dataOutputStream.close();
		}
		return getInputStream(urlConnection, timeoutInSeconds);
	}

	/**
	 * Get the input stream from http post method.
	 * @param urlConnection HttpURLConnection.
	 * @param inStream input stream of content to upload using POST method.
	 * @param timeoutInSeconds timeout seconds.
	 * @return input stream of the response.
	 * @throws IOException I/O exception in operation.
	 */
	public InputStream httpMethodPost(HttpURLConnection urlConnection, //$IGN_Use_buffered_IO$<working as intended>
			InputStream inStream, int timeoutInSeconds)
					throws IOException {

		urlConnection.setUseCaches(false);
		urlConnection.setDoOutput(true);
		urlConnection.setDoInput(true);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_POST_NAME);
		urlConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
		//write the byte array as post data

		byte[] readBuffer = new byte[10240];

		OutputStream outputStream = urlConnection.getOutputStream();
		int readSize;

		while ( ( readSize = inStream.read(readBuffer) ) > 0) {
			outputStream.write(readBuffer, 0, readSize);
		}

		outputStream.flush();
		outputStream.close();
		return getInputStream(urlConnection, timeoutInSeconds);
	}

	/**
	 * Get the response code from http post method.
	 * @param urlConnection HttpURLConnection.
	 * @param formElements hashtable of (form name, value) pair.
	 * @param fileNameToSave file name to save the response.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements, String fileNameToSave)
			throws IOException { //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
		return httpMethodPost(urlConnection, formElements, fileNameToSave, 0);
	}

	/**
	 * Get the response code from http post method.
	 * @param urlConnection HttpURLConnection.
	 * @param formElements hashtable of (form name, value) pair.
	 * @param fileNameToSave file name to save the response.
	 * @param timeoutInSeconds seconds.
	 * @return response code.
	 * @throws IOException I/O exception in operation.
	 */
	public int httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements, String fileNameToSave, int timeoutInSeconds)//$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
			throws IOException {

		InputStream urlInputStream = httpMethodPost(urlConnection, formElements, timeoutInSeconds);
		try  {
			WriterUtils.saveInputStreamToFile(urlInputStream, fileNameToSave, false);
			return urlConnection.getResponseCode();
		} finally {
			urlInputStream.close();
		}
	}

	/**
	 * Set the request header for http connection.
	 * @param urlConnection URLConnection.
	 */
	public void setRequestHeader(URLConnection urlConnection) {
		setRequestHeader(urlConnection, m_requestHeader);
	}

	/**
	 * Set the request header.
	 * @param urlConnection URLConnection.
	 * @param requestHeader request header.
	 */
	public void setRequestHeader(URLConnection urlConnection, Hashtable requestHeader) { //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
		if (requestHeader != null) {
			String name = null;
			String value = null;
			Enumeration enumeration = requestHeader.keys();
			while (enumeration.hasMoreElements()) {
				name = (String) enumeration.nextElement();
				value = (String) requestHeader.get(name);
				urlConnection.setRequestProperty(name, value);
			} //end while
		}
	}

	/**
	 * Add request header to hashtable.
	 * @param name header name.
	 * @param value the header value.
	 */
	public void addRequestHeader(String name, String value) {
		if (m_requestHeader == null) {
			m_requestHeader = new Hashtable<String, String>(); //$IGN_Define_initial_capacities$<working as intended>
		}
		m_requestHeader.put(name, value);
	}

	/**
	 * Add the authorization information for the HTTP request using BASIC
	 * authentication via the HTTP Authorization header.
	 *
	 * @param name user name for the BASIC authentication.
	 * @param password password for the BASIC authentication.
	 */
	public void addBasicAuthorization(String name, String password) {
		String authorization = EncoderUtils.base64Encode(name + ':' + password); //$IGN_Use_constants_for_char_literals$<readable>
		addRequestHeader(SYSTEM_PROPERTY_AUTHORIZATION_NAME, "Basic " + authorization);
	}

	/**
	 * Add the proxy authorization information for the HTTP request.
	 *
	 * @param name user name for proxy authorization.
	 * @param password password for proxy authorization.
	 */
	public void addProxyAuthorization(String name, String password) {
		String proxyAuthorization = EncoderUtils.base64Encode(name + ':' //$IGN_Use_constants_for_char_literals$<readable>
				+ password);
		addRequestHeader(SYSTEM_PROPERTY_PROXY_AUTHENTICATION_NAME, proxyAuthorization);
	}

	/**
	 * Converts a name-value pair Hashtable to a URL-encoded query string.
	 *
	 * @param hashtable the hashtable that contains name-value pairs for
	 * 		  constructing the URL query string.
	 * @return the query string.
	 */
	public String toEncodedString(Hashtable hashtable) { //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
		StringBuffer buffer = new StringBuffer();
		if (hashtable != null) {
			String name = null;
			String value = null;
			Enumeration enumeration = hashtable.keys();
			try {
				while (enumeration.hasMoreElements()) {
					name = (String) enumeration.nextElement();
					value = (String) hashtable.get(name);
					buffer.append(URLEncoder.encode(name, "UTF-8")).append('=')//$IGN_Use_constants_for_char_literals$<readable>
					.append(URLEncoder.encode(value, "UTF-8"));
					if (enumeration.hasMoreElements()) {
						buffer.append('&'); //$IGN_Use_constants_for_char_literals$<readable>
					}
				} //end while
			} catch (UnsupportedEncodingException e) {//$IGN_Always_use_caught_exception$<working as intended>
				//constant encoding UTF8, exception does not happen.
			}
		}
		return buffer.toString();
	}

	/**
	 * Dump the stream data into the print stream.
	 * @param bufReader BufferedReader.
	 * @param prStream PrintStream.
	 * @throws IOException I/O exception in operation.
	 */
	public void dumpContent(BufferedReader bufReader, PrintStream prStream)//$IGN_Use_buffered_IO$<working as intended>
			throws IOException {
		String lineContent;
		while ( ( lineContent = bufReader.readLine() ) != null) {
			prStream.println(lineContent);
		}
	}

	/**
	 * Return the http header using get method.
	 * @param urlConnection HttpURLConnection.
	 * @return Hashtable of http header.
	 * @throws IOException I/O exception in operation.
	 */
	public Hashtable<String, Number> httpHeaderGet(HttpURLConnection urlConnection)//$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
			throws IOException {
		return httpHeaderGet(urlConnection, 0);
	}

	/**
	 * Return the http header using get method.
	 * @param urlConnection HttpURLConnection.
	 * @param timeoutInSeconds timeout seconds.
	 * @return Hashtable of http header.
	 * @throws IOException I/O exception in operation.
	 */
	public Hashtable<String, Number> httpHeaderGet(HttpURLConnection urlConnection, //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
			int timeoutInSeconds)
					throws IOException {
		urlConnection.setUseCaches(false);
		urlConnection.setRequestMethod(HTTP_REQUEST_METHOD_HEAD_NAME);
		return getHeader(urlConnection, timeoutInSeconds);
	}

	/**
	 * Get headers from url connection.
	 * @param urlConnection HttpURLConnection.
	 * @param timeoutInSeconds timeout seconds.
	 * @return Hashtable of http header.
	 * @throws InterruptedIOException  Interrupted I/O exception in operation.
	 * @throws IOException I/O exception in operation.
	 */
	public Hashtable<String, Number> getHeader(HttpURLConnection urlConnection, //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
			int timeoutInSeconds)
					throws InterruptedIOException, IOException {

		long elaspedTime = 0L;
		long timeoutValue = timeoutInSeconds * 1000L;
		long modifiedDate = 0L;
		int contentLength = -1;
		Hashtable<String, Number> outputHash = new Hashtable<String, Number>(); //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended> //$IGN_Define_initial_capacities$<working as intended>
		do {
			modifiedDate = urlConnection.getLastModified();
			contentLength = urlConnection.getContentLength();
			if (contentLength == -1 || modifiedDate == 0L) {
				try { //$IGN_Place_try_catch_out_of_loop$<working as intended>
					synchronized (this) { //$IGN_Avoid_Synchronized_blocks$<working as intended> //$IGN_Avoid_synchronized_blocks_in_loop$<working as intended>
						this.wait(100L); //0.1 second //$IGN_Avoid_public_semaphores$
					}
				} catch (InterruptedException ex) {//$IGN_Always_use_caught_exception$<working as intended>
				}

				if ( ( elaspedTime += 100L ) > timeoutValue && timeoutValue > 0L) { //$IGN_Avoid_assignment_in_if$<readable>
					throw new InterruptedIOException("Timeout while trying to connect " + urlConnection.getURL());
				}
			} else {
				break;
			}
		} while (true);

		outputHash.put("LAST-MODIFIED", modifiedDate);
		outputHash.put("CONTENT-LENGTH", contentLength);

		//should implement other header fields here
		return outputHash;
	}

	/**
	 * Set system properties
	 */
	protected void setSystemPropertiesForProxy() {
		if (m_useHTTPProxy) {
			System.setProperty(SYSTEM_PROPERTY_PROXY_SET_NAME, "true");
			System.setProperty(SYSTEM_PROPERTY_PROXY_HOST_NAME, m_proxyHost);
			System.setProperty(SYSTEM_PROPERTY_PROXY_PORT_NAME, m_proxyPort);
		}
	}

	/**
	 * Main method.
	 * New a HttpURLConnector object and get the http connection.
	 * @param args [HTTP property file] [Http URL].
	 */
	public static void main(String[] args) { //$IGN_Always_comment_main_method$<working as intended>
		try {
			//check number of parameters
			if (args.length > 0 && args[0].equalsIgnoreCase("-h")) {
				System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
				.println(" Usage: HttpsURLConnector [HTTP property file] [Http URL]");
				System.exit(0); //$IGN_Use_System_dot_exit_with_care$<working as intended>
			}

			HttpURLConnector urlConnector = new HttpURLConnector();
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
					System.out.println("path of [Http URL] is not permitted.");
					return;
				}
				urlStr = args[1];
			} else {
				InputStreamReader inStreamReader = null;
				BufferedReader bufReader = null;
				try {
					inStreamReader = new InputStreamReader(System.in); //$IGN_Avoid_standard_output_input_error$<working as intended>
					bufReader = new BufferedReader(inStreamReader);
					System.out.print("input URL (http) : "); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
					urlStr = bufReader.readLine();
				} finally {
					if (bufReader != null) {
						try {
							bufReader.close();
						} catch (Exception ignored) {}
					} //$IGN_Always_use_braces_with_if_or_else$<readable> //$IGN_Always_use_caught_exception$<working as intended>
					if (inStreamReader != null) {
						try {
							inStreamReader.close();
						} catch (Exception ignored) {}
					} //$IGN_Always_use_braces_with_if_or_else$<readable> //$IGN_Always_use_caught_exception$<working as intended>
				}

			}

			if (urlStr==null) {
				System.out.println("urlStr is null!");
				System.exit(0);
			}
			HttpURLConnection urlConnect = (HttpURLConnection) urlConnector.createURLConnection(urlStr);
			urlConnect.connect();
			System.out.println("urlConnect [" + urlConnect + "]"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

			String respHeader = urlConnect.getHeaderField(0); //get the first line of HTTP response
			System.out.println("respHeader [" + respHeader + "]"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

			int responseCode = urlConnect.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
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

	//a simple thread private class to get InputStream from URLConnection continuesly
	static class InputStreamThread extends Thread { //$IGN_Avoid_subclassing_java_lang_Thread$ //$IGN_Inspect_package_scope_access$<working as intended>

		public InputStreamThread(URLConnection urlConnection) { //$IGN_Avoid_declaring_constructors_public_for_non_public_classes$<working as intended>
			m_inputStream = null;
			m_ioEx = null;
			m_urlConnection = urlConnection;
		}

		public InputStream getInputStream() {
			return m_inputStream;
		}

		public IOException getIOException() {
			return m_ioEx;
		}

		public boolean isInputStream() {
			return m_inputStream != null;
		}

		public boolean isIOException() {
			return m_ioEx != null;
		}

		public void run() { //$IGN_Declare_Runnable_run_as_synchronized$
			InputStream inputStream = null;
			try {
				inputStream = m_urlConnection.getInputStream();
			} catch (IOException ioEx) {
				m_ioEx = ioEx;
				return;
			}
			m_inputStream = inputStream;
		}

		private volatile InputStream m_inputStream;

		private IOException m_ioEx;

		private URLConnection m_urlConnection;
	}

}
