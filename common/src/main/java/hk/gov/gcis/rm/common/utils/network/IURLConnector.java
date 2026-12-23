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

import hk.gov.gcis.rm.common.exception.InvalidPropertyException;
import hk.gov.gcis.rm.common.exception.MissingPropertyException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.util.Hashtable;
import java.util.Properties;

/**
 * Interface for URL connection. <br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2006/11/06 10:30:52  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.10  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/07 10:53:10  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.8  2006/07/06 09:35:38  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.6  2006/06/28 05:59:51  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.5  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 07:28:24  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:59:40  gary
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
public interface IURLConnector {

  /**
   * Init the instance variables.
   * @param appProperties the application properties.
   * @throws MissingPropertyException missing property.
   * @throws InvalidPropertyException invalid property.
   */
  void init(Properties appProperties)
    throws MissingPropertyException, InvalidPropertyException;

  /**
   * Create URLConnection object.
   * @param urlString the url string.
   * @return URLConnection.
   * @throws MalformedURLException invalid url string.
   * @throws IOException I/O exception in operation.
   */
  URLConnection createURLConnection(String urlString)
    throws MalformedURLException, IOException;

  /**
   * Get input stream from http connection.
   * @param urlConnection the active URL connection.
   * @param timeout time out seconds.
   * @return input stream of the response.
   * @throws InterruptedIOException Interrupted I/O exception in operation.
   * @throws IOException I/O exception in operation.
   */
  InputStream getInputStream(URLConnection urlConnection, int timeout)
    throws InterruptedIOException, IOException;

  /**
   * Get input stream from http get method.
   * @param urlConnection HttpURLConnection.
   * @return input stream of the response.
   * @throws IOException  I/O exception in operation.
   */
  InputStream httpMethodGet(HttpURLConnection urlConnection)
    throws IOException;

  /**
   * Get input stream from http get method.
   * @param urlConnection HttpURLConnection.
   * @param timeoutInSeconds Timeout in seconds.
   * @return input stream of the response.
   * @throws IOException  I/O exception in operation.
   */
  InputStream httpMethodGet(HttpURLConnection urlConnection, int timeoutInSeconds)
    throws IOException;

  /**
   * Get the response code from http get method.
   * @param urlConnection HttpURLConnection.
   * @param fileNameToSave Filename to save.
   * @return response code.
   * @throws IOException  I/O exception in operation.
   */
  int httpMethodGet(HttpURLConnection urlConnection, String fileNameToSave)
    throws IOException;

  /**
   * Get the response code from http get method.
   * @param urlConnection HttpURLConnection.
   * @param fileNameToSave Filename to save.
   * @param timeoutInSeconds Timeout in seconds.
   * @return response code.
   * @throws IOException  I/O exception in operation.
   */
  int httpMethodGet(HttpURLConnection urlConnection, String fileNameToSave, int timeoutInSeconds)
    throws IOException;

  /**
   * Get the response code from http put method.
   * @param urlConnection HttpURLConnection.
   * @param fileNameToPut Filename to save after put method.
   * @return response code.
   * @throws IOException I/O exception in operation.
   */
  int httpMethodPut(HttpURLConnection urlConnection, String fileNameToPut)
    throws IOException;

  /**
   * Get the response code from http delete method.
   * @param urlConnection HttpURLConnection.
   * @return response code.
   * @throws IOException  I/O exception in operation.
   */
  int httpMethodDelete(HttpURLConnection urlConnection)
    throws IOException;

  /**
   * Get the response code from http post method.
   * @param urlConnection HttpURLConnection.
   * @param formElements Hashtable of form elements.
   * @return input stream.
   * @throws IOException  I/O exception in operation.
   */
  InputStream httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements)
    throws IOException; //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  /**
   * Get the input stream from http post method.
   * @param urlConnection HttpURLConnection.
   * @param formElements Hashtable of form elements.
   * @param timeoutInSeconds Timeout in seconds.
   * @return input stream.
   * @throws IOException  I/O exception in operation.
   */
  InputStream httpMethodPost(HttpURLConnection urlConnection, //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended>
    Hashtable formElements, int timeoutInSeconds)
    throws IOException; //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  /**
   * Get the input stream from http post method.
   * @param urlConnection HttpURLConnection.
   * @param inStream Input stream to send with post method (application/x-www-form-urlencoded).
   * @param timeoutInSeconds Time out in seconds.
   * @return input stream of response.
   * @throws IOException  I/O exception in operation.
   */
  InputStream httpMethodPost(HttpURLConnection urlConnection, InputStream inStream, int timeoutInSeconds)
    throws IOException;

  /**
   * Get the input stream from http post method.
   * @param urlConnection HttpURLConnection.
   * @param formElements  Hashtable of form elements.
   * @param fileNameToSave File name to save the response.
   * @return response code.
   * @throws IOException  I/O exception in operation.
   */
  int httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements, String fileNameToSave)
    throws IOException; //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  /**
   * Get the response code from http post method.
   * @param urlConnection HttpURLConnection.
   * @param formElements  Hashtable of form elements.
   * @param fileNameToSave File name to save the response.
   * @param timeoutInSeconds Time out in seconds.
   * @return response code.
   * @throws IOException I/O exception in operation.
   */
  int httpMethodPost(HttpURLConnection urlConnection, Hashtable formElements, String fileNameToSave, int timeoutInSeconds)//$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
    throws IOException;

  /**
   * Set the request header for url connection.
   * @param urlConnection URLConnection.
   */
  void setRequestHeader(URLConnection urlConnection);

  /**
   * Set the request header.
   * @param urlConnection URLConnection.
   * @param requestHeader Request header to set.
   */
  void setRequestHeader(URLConnection urlConnection, Hashtable requestHeader); //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  /**
   * Add request header to hashtable.
   * @param name header name.
   * @param value header value.
   */
  void addRequestHeader(String name, String value);

  /**
   * Add the authorization information for the HTTP request using BASIC authentication.
   * @param name login name.
   * @param password password.
   */
  void addBasicAuthorization(String name, String password);

  /**
   * Add the proxy authorization information for the HTTP request.
   * @param name proxy login name.
   * @param password proxy password.
   */
  void addProxyAuthorization(String name, String password);

  /**
   * Converts a name-value pair Hashtable to a URL-encoded query string.
   * @param hashtable Hashtable of (form-field-name, value) pairs.
   * @return Encoded string (query string)
   */
  String toEncodedString(Hashtable hashtable); //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  /**
   * Dump the streams data to print stream.
   * @param bufReader Input stream of contents.
   * @param prStream Output print stream.
   * @throws IOException  I/O exception in operation.
   */
  void dumpContent(BufferedReader bufReader, PrintStream prStream)
    throws IOException;

  /**
   * Return the hashtable for http get method.
   * @param urlConnection HttpURLConnection.
   * @return hashtable HTTP header received using get method.
   * @throws IOException  I/O exception in operation.
   */
  Hashtable httpHeaderGet(HttpURLConnection urlConnection)//$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
    throws IOException;

  /**
   * Return the hashtable for http get method.
   * @param urlConnection HttpURLConnection.
   * @param timeoutInSeconds Time out in seconds.
   * @return hashtable HTTP header received using get method.
   * @throws IOException I/O exception in operation.
   */
  Hashtable httpHeaderGet(HttpURLConnection urlConnection, //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
    int timeoutInSeconds)
    throws IOException;

  /**
   * Get headers from url connection.
   * @param urlConnection HttpURLConnection.
   * @param timeoutInSeconds Time out in seconds.
   * @return Hashtable of html headers.
   * @throws IOException I/O exception in operation.
   */
  Hashtable getHeader(HttpURLConnection urlConnection, //$IGN_Use_hashMap_inplace_of_hashTable$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
    int timeoutInSeconds)
    throws IOException;

}
