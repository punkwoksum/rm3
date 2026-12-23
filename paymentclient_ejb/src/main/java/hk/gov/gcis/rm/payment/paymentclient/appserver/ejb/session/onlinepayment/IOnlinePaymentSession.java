/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinepayment;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import jakarta.ejb.Remote;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Local business interface to perform online payment business logic.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.3  2017/05/08 09:18:28  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.2.2.5  2017/04/25 03:57:42  marcus
 * <br/>remove the preference payment method code
 * <br/>
 * <br/>Revision 1.2.2.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.2.2.3  2017/03/28 11:29:15  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.2.2.2  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.2.2.1  2017/03/21 02:57:07  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.2  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.10  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.9.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.9  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.8  2006/06/20 04:11:23  alexis
 * <br/>Add new payment client method
 * <br/>
 * <br/>Revision 1.7  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:06  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:43:07  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
@Remote
public interface IOnlinePaymentSession {

  /**
   * Submit PSDO to EGIS Payment Server (through EGIS messaging).
   *
   * @param transactionID          Transaction ID
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param applicationRefID       Application reference ID
   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
   * @param paymentAmount          Payment Amount (in cents)
   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
   * @param prefPaymentMethodList  Preferred payment method code list
   * @return Signed PSDO is returned.
   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
   */
  public String submitPaymentRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL, List<String> prefPaymentMethodList)
    throws PaymentException;

  /**
   * Receive PSDR from EGIS Payment Server (through EGIS messaging).
   *
   * @param transactionID          Transaction ID
   * @param receiptToken           Receipt token
   * @return PSDR is returned.
   * @throws PaymentException Occurs when payment result cannot be sent to EGIS Payment Server.
   */
  public hk.gov.gcis.rm.payment.datastructure.PSDR receivePaymentResult(String transactionID, String receiptToken)
    throws PaymentException;

  /**
   * Retrieve available payment method list from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param currencyCode Currency code
   * @return List of available payment method is returned.
   * @throws PaymentException Occurs when fails to retrieve payment methods from database.
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode)
    throws PaymentException;

  /**
   * Retrieve available payment method list from Portal System and the payment amount should be within the range of that payment method.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param currencyCode Currency code
   * @param paymentAmt Payment Amount
   * @return List of available payment method is returned.
   * @throws PaymentException Occurs when fails to retrieve payment methods from database.
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode, int paymentAmt)
    throws PaymentException;

  /**
   * Retrieve payment methods and their availability status from Portal System.
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @return Mapping of payment method code and its corresponding availability status is returned
   * @throws PaymentException Occurs when fails to retrieve payment methods and availability status from database.
   */
  public Map<String, String> getPaymentMethodStatusMap(String applicationID, String branchCode)
    throws PaymentException;

//  /**
//   * Get list of preferred receive payment result application url.
//   *
//   * @param transactionID         			 Transaction ID
//   * @return List of preferred receive payment result application url is returned
//   * @throws PaymentException Occurs when fails to retrieve preferred receive payment result application url from database.
//   */
//  public List<String> getPrefReceivePaymentResultEndpointList(String transactionID)
//    throws PaymentException;

// The following methods are for the mobile payment flow
	/**
	 * Retrieve available payment method list and the corresponding points to note, and any downtime information (if any) from EGIS payment server 
	 * and the payment amount should be within the range of that payment method.
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
     * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code> 
	 * @return Mapping of available payment method list and the corresponding points to note, and downtime inforamtion (if any) is returned
	 * @throws PaymentException Occurs when fails to retrieve payment methods from database.
	 */
	public SelectionPageInfo getPaymentMethodSelection(
		String applicationID, 
		String branchCode,
		String currencyCode,
		double paymentAmount, 
		Locale locale) 
		throws PaymentException;	

	/**
	 * Submit PSDO to EGIS Payment Server (for the case payment method selection happens at merchant website).
	 * 
	 * @param transactionID          Transaction ID
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
	 * @param applicationRefID       Application reference ID
     * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code> 
	 * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
	 * @param payOptionValue         Payment option value
	 * @return Signed PSDO is returned.
	 * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public String submitPaymentRequest(
		String transactionID, 
		String applicationID, 
		String branchCode, 
		String applicationRefID, 
		String currencyCode,
		double paymentAmount, 
		Locale locale,
		String returnURL,
		String payOptionValue) 
		throws PaymentException;

	/**
	 * Submit PSDO to EGIS Payment Server (for the case payment method selection happens at merchant website).
	 * 
	 * @param transactionID          Transaction ID
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
	 * @param applicationRefID       Application reference ID
     * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code> 
	 * @param payOptionValue      The payment server assigned value for that particular payment option
	 * @param walletPaymentToken     The wallet payment token for FI/Payment Processor to process
	 * @return Signed PSDO (and PSDR) is/are returned. PSDR is returned if the payment authorization has been processed by the FI/Payment Processor.
	 * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public PaymentAuthResponse submitPaymentAuthRequest(
			String transactionID, //
			String applicationID, //
			String branchCode,//
			String applicationRefID,//
			String currencyCode, //
			double paymentAmount, //
			Locale locale, //
			String payOptionValue, //
			String walletPaymentToken) 
		throws PaymentException;
	
	/**
	   * Submit FPS order request to EGIS Payment Server (through EGIS messaging).
	   *
	   * @param transactionID          Transaction ID
	   * @param applicationID          Application ID
	   * @param branchCode             Application Branch Code
	   * @param applicationRefID       Application reference ID
	   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	   * @param paymentAmount          Payment Amount (in cents)
	   * @param payOptionValue         The payment server assigned value for that particular payment option
	   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	   * @return Payment server redirect URL is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
 	 */
	public FPSOrderResponse submitFPSOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue) throws PaymentException;

	/**
	   * Submit LDW order request to EGIS Payment Server (through EGIS messaging).
	   *
	   * @param transactionID          Transaction ID
	   * @param applicationID          Application ID
	   * @param branchCode             Application Branch Code
	   * @param applicationRefID       Application reference ID
	   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	   * @param paymentAmount          Payment Amount (in cents)
	   * @param payOptionValue         The payment server assigned value for that particular payment option
	   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	   * @return Payment server redirect URL is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue) throws PaymentException;
	
	/**
	 * Submit LDW order request to EGIS Payment Server (through EGIS messaging).
	 *
   * @param transactionID          Transaction ID
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param applicationRefID       Application reference ID
   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
   * @param paymentAmount          Payment Amount (in cents)
   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param payOptionValue         Payment Option Value
   * @param customParam			   custom parameter, e.g. User IP for WeChatPay-Web, Redirection URL UnionPay-Web
   * @return LDWOrderResponse
   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
 	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue, String customParam)
			    throws PaymentException;

	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return PaymentNotificationResponse in a form of
	 *         org.w3c.dom.Document
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public Document processPaymentNotificationRequest(Object requestMessage) throws PaymentException;
	
	/**
	   * Retrieve FPS QR payload.
	   *
	   * @param paymentToken Payment Token
	   * @return FPS QR Payload
	   * @throws PaymentException Occurs when there is database related error in Portal System
	   */
	  public String retrieveFPSQRPayload(String paymentToken) throws PaymentException;
 }
