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
package hk.gov.gcis.rm.payment.paymentclient.client;

import java.util.List;
import java.util.Locale;
import java.util.Properties;

//import third-party package(s) -- END
import hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo;
import hk.gov.gcis.rm.payment.datastructure.CancelResultInfo;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentAuthTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.VoidResultInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END

/**
 * Interface of payment client kit to provide APIs for B/D to use.<br>
 *
 * Functions include : <br>
 * 1) Submit payment request to EGIS Payment Server<br>
 * 2) Receive payment result from EGIS Payment Server<br>
 * 3) Enquire payment method availability from EGIS Payment Server<br>
 * 4) Enquire payment status from EGIS Payment Server<br>
 * 5) Verify the PSDO signature<br>
 * 6) Verify the PSDR signature<br>
 *
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2017/06/16 06:11:28  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.7  2017/06/13 09:29:38  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>
 * <br/>Revision 1.5.8.5  2017/04/25 03:57:42  marcus
 * <br/>remove the preference payment method code
 * <br/>
 * <br/>Revision 1.5.8.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.5.8.3  2017/03/28 09:18:39  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.5.8.2  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.5.8.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.5  2007/02/22 10:42:13  stanley
 * <br/>1) return PSDRStatusInfo instead of PSDR
 * <br/>2) proximity config of SCOPES messaging client
 * <br/>3) add getSignatureDate()
 * <br/>
 * <br/>Revision 1.4  2007/01/23 11:53:13  stanley
 * <br/>amend javadoc
 * <br/>
 * <br/>Revision 1.3  2006/12/08 11:20:02  stanley
 * <br/>backward compatabile with jdk1.4
 * <br/>
 * <br/>Revision 1.2  2006/12/08 10:16:06  stanley
 * <br/>change payment amount from double to integer
 * <br/>
 * <br/>Revision 1.1.1.1  2006/08/23 04:51:47  stanley
 * <br/>no message
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */

public interface IPaymentClientKit {
	
  /**
   * Webservice type REST.
   */
  public final static String WEBSERVICE_TYPE_REST = "REST";

  /**
   * Webservice type SOAP.
   */
  public final static String WEBSERVICE_TYPE_SOAP = "SOAP";

  /**
   *  Initialize of payment client kit.
   *
   * @param propertiesFile  Runtime properties file path
   * @throws PaymentException Occurs when any error found in initialization process
   */
  public void init(String propertiesFile) throws PaymentException;

  /**
   *  Initialize of payment client kit.
   *
   * @param runtimeProperties  Runtime properties
   * @throws PaymentException Occurs when any error found in initialization process
   */
  public void init(Properties runtimeProperties) throws PaymentException;

  
  
  /**
   * Submit payment request to EGIS Payment Server .
   * <p>
   * <ol>
   * <li>Create PSDO payment request</li>
   * <li>Submit payment request to EGIS Payment Server via EGIS messaging service</li>
   * <li>Verify PSDO Signature</li>
   * <li>Verify PSDO details</li>
   * </ol>
   * <p>
   *
   * @param transactionID          Transaction ID
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param applicationRefID       Application reference ID
   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
   * @param paymentAmount          Payment Amount (in cents) (e.g. 12.80)
   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
   * @param prefPaymentMethodList  Preferred payment method code list
   * @return Payment Request Response in a form of hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo
   * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
   */
  public PSDOStatusInfo submitPaymentRequest(
      String transactionID,
      String applicationID,
      String branchCode,
      String applicationRefID,
      String currencyCode,
      double paymentAmount,
      Locale locale,
      String returnURL,
      List<String> prefPaymentMethodList) throws PaymentException;

  /**
   * Submit payment request to EGIS Payment Server .
   * <p>
   * <ol>
   * <li>Create PSDO payment request</li>
   * <li>Submit payment request to EGIS Payment Server via EGIS messaging service</li>
   * <li>Verify PSDO Signature</li>
   * <li>Verify PSDO details</li>
   * </ol>
   * <p>
   *
   * @param transactionID          Transaction ID
   * @param applicationID          Application ID
   * @param branchCode             Application Branch Code
   * @param applicationRefID       Application reference ID
   * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
   * @param paymentAmount          Payment Amount (in cents) (e.g. 12.80)
   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
   * @param payOptionValue         Pay Option Value
   * @return Payment Request Response in a form of hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo
   * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
   */
  public PSDOStatusInfo submitPaymentRequest(
      String transactionID,
      String applicationID,
      String branchCode,
      String applicationRefID,
      String currencyCode,
      double paymentAmount,
      Locale locale,
      String returnURL,
      String payOptionValue) throws PaymentException;
  
  /**
   * Submit payment auth request
   * @param transactionID         Transaction ID
   * @param applicationID         Application ID
   * @param branchCode            Application Branch Code
   * @param applicationRefID      Application reference ID
   * @param currencyCode          ISO 4217 currency code (HKD, USD, JPY etc)
   * @param paymentAmount         Payment Amount (in cents) (e.g. 12.80)
   * @param locale                Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param payOptionValue        Pay Option Value
   * @param walletPaymentToken    Wallet payment token
   * @return the PaymentAuthResponse
   * @throws PaymentException     Occurs when send payment request cannot be sent to EGIS Payment Server.
   */
  public PaymentAuthResponse submitPaymentAuthRequest(
	      String transactionID,
	      String applicationID,
	      String branchCode,
	      String applicationRefID,
	      String currencyCode,
	      double paymentAmount,
	      Locale locale,	  
	      String payOptionValue,
		  String walletPaymentToken ) throws PaymentException ;
  
  /**
	 * Submit payment auth request
	 * 
	 * @param transactionID
	 *          Transaction ID
	 * @param applicationID
	 *          Application ID
	 * @param branchCode
	 *          Application Branch Code
	 * @param applicationRefID
	 *          Application reference ID
	 * @param currencyCode
	 *          ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount
	 *          Payment Amount (in cents) (e.g. 12.80)
	 * @param locale
	 *          Application locale. Accepted constants are
	 *          <code>Locale.ENGLISH</code>,
	 *          <code>Locale.TRADITIONAL_CHINESE</code>,
	 *          <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue
	 *          Pay Option Value
	 * @param walletPaymentToken
	 *          Wallet payment token
	 * @param timeToken
	 *          Time token for recovery used
	 * @return the PaymentAuthResponse
	 * @throws PaymentException
	 *           Occurs when send payment request cannot be sent to EGIS Payment
	 *           Server.
	 */
  public PaymentAuthResponse submitPaymentAuthRequest(
	      String transactionID,
	      String applicationID,
	      String branchCode,
	      String applicationRefID,
	      String currencyCode,
	      double paymentAmount,
	      Locale locale,	  
	      String payOptionValue,
		  String walletPaymentToken,
		  String timeToken) throws PaymentException ;
  
  
  /**
	 * Submit FPS order request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create FPS order request</li>
	 * <li>Submit FPS order request to EGIS Payment Server via EGIS messaging service</li>
	 * <li>Verify FPS order Signature</li>
	 * <li>Verify FPS order details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID          Transaction ID
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code
	 * @param applicationRefID       Application reference ID
	 * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents) (e.g. 12.80)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue         Pay Option Value
	 * @return Payment Request Response in a form of hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse
	 * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
	 */
  public FPSOrderResponse submitFPSOrderRequest(
      String transactionID,
      String applicationID,
      String branchCode,
      String applicationRefID,
      String currencyCode,
      double paymentAmount,
      Locale locale,
      String payOptionValue) throws PaymentException;
  
  /**
 	 * Submit LDW order request to EGIS Payment Server .
 	 * <p>
 	 * <ol>
 	 * <li>Create LDW order request</li>
 	 * <li>Submit LDW order request to EGIS Payment Server via EGIS messaging service</li>
 	 * <li>Verify LDW order Signature</li>
 	 * <li>Verify LDW order details</li>
 	 * </ol>
 	 * <p>
 	 *
 	 * @param transactionID          Transaction ID
 	 * @param applicationID          Application ID
 	 * @param branchCode             Application Branch Code
 	 * @param applicationRefID       Application reference ID
 	 * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
 	 * @param paymentAmount          Payment Amount (in cents) (e.g. 12.80)
 	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
 	 * @param payOptionValue         Pay Option Value
 	 * @return Payment Request Response in a form of hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse
 	 * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
 	 */
   public LDWOrderResponse submitLDWOrderRequest(
       String transactionID,
       String applicationID,
       String branchCode,
       String applicationRefID,
       String currencyCode,
       double paymentAmount,
       Locale locale,
       String payOptionValue) throws PaymentException;
   
   /**
	 * Submit LDW order request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create LDW order request</li>
	 * <li>Submit LDW order request to EGIS Payment Server via EGIS messaging service</li>
	 * <li>Verify LDW order Signature</li>
	 * <li>Verify LDW order details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID          Transaction ID
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code
	 * @param applicationRefID       Application reference ID
	 * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents) (e.g. 12.80)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue         Pay Option Value
	 * @param customParam			 custom parameter, e.g. User IP for WeChatPay-Web, Redirection URL UnionPay-Web
	 * @return Payment Request Response in a form of hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse
	 * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String customParam) throws PaymentException;
  
  /**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return Payment Notification Request in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public PSDRStatusInfo processPaymentNotificationRequest(Object requestMessage) throws PaymentException;
	
	/**
	 * Retrieve FPS QR Code
	 * @param fpsOrderResponseString Signed FPS Order Response
	 * @return FPS QR Code
	 * @throws Exception 
	 */
	public String retrieveFPSQRCode(String fpsOrderResponseString) throws Exception;
  
  
  /**
   * Verify PSDO to ensure that the payment details is not modified by another.
   * <p>
   * <ol>
   * <li>Extract PSDO digital signature from the document.</li>
   * <li>Verify PSDO digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedPSDO Signed PSDO
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occurs.
   *
   */
  public boolean verifyPSDO(Object signedPSDO) throws PaymentException;
  
  /**
   * Verify FPS Order to ensure that the payment details were not modified.
   * <p>
   * <ol>
   * <li>Extract FPS Order digital signature from the document.</li>
   * <li>Verify FPS Order digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedFPSOrderResponse Signed FPS Order
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occur.
   *
   */
  public boolean verifyFPSOR(Object signedFPSOrderResponse) throws PaymentException;
  
  
  /**
   * Verify PSDR from payment notification request to ensure that it was not modified.
   * <p>
   * <ol>
   * <li>Extract PSDR digital signature from the document.</li>
   * <li>Verify PSDR digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedFPSPSDR Signed PSDR
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when the payment details are modified by another.
   *
   */
  public boolean verifyNotiPSDR(Object signedFPSPSDR) throws PaymentException;

  /**
   * Verify LDW Order to ensure that the payment details were not modified.
   * <p>
   * <ol>
   * <li>Extract LDW Order digital signature from the document.</li>
   * <li>Verify LDW Order digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedLDWOrderResponse Signed LDW Order
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occur.
   *
   */
  public boolean verifyLDWOR(Object signedLDWOrderResponse) throws PaymentException;
  
  /**
   * Receive payment result from EGIS Payment Server.
   * <p>
   * <ol>
   * <li>Create receive payment result request</li>
   * <li>Submit receive payment result to EGIS Payment Server</li>
   * <li>Verify returned PSDR signature</li>
   * </ol>
   * <p>
   *
   * @param queryString     The queryString is expected in a form of TRANSACTION_ID=XXXXX&RECEIPT_TOKEN=YYYYY
   * @return Payment receipt in a form of hk.gov.gcis.rm.payment.datastructure.PSDR
   * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
   */
  public PSDRStatusInfo receivePaymentResult(String queryString) throws PaymentException;
  
  /**
   * Verify PA response to ensure that the payment details is not modified by another.
   * <p>
   * <ol>
   * <li>Extract PA Response digital signature from the document.</li>
   * <li>Verify PA Response digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedPAR Signed PA Response
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occur.
   *
   */  
  public boolean verifyPAR(Object signedPAR) throws PaymentException;
  /**
   * Receive payment result from EGIS Payment Server.
   * <p>
   * <ol>
   * <li>Create receive payment result request</li>
   * <li>Submit receive payment result to EGIS Payment Server</li>
   * <li>Verify returned PSDR signature</li>
   * </ol>
   * <p>
   *
   * @param transactionID          Transaction ID
   * @param receiptToken           Receipt token
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
   */
  public PSDRStatusInfo receivePaymentResult(String transactionID, String receiptToken) throws PaymentException;

  /**
   * Verify PSDR to ensure that the payment receipt is not modified by another.
   * <p>
   * <ol>
   * <li>Extract PSDR digital signature from the document.</li>
   * <li>Verify PSDR digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedPSDR Signed PSDR
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occur.
   *
   */
  public boolean verifyPSDR(Object signedPSDR) throws PaymentException;
	
	/**
	 * Verify void response to ensure that the payment details is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract Void digital signature from the document.</li>
	 * <li>Verify Void digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedVoid Signed Void response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyVoid(Object signedVoid) throws PaymentException;
	
	 /**
	 * Verify Cancellation Response to ensure that the response details are not modified by someone else.
	 * <p>
	 * <ol>
	 * <li>Extract Cancellation Response digital signature from the document.</li>
	 * <li>Verify Cancellation Response digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedCancel Signed Cancellation Response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyCancel(Object signedCancel) throws PaymentException;
	
  /**
   * Enquire payment method availability status from EGIS Payment Server.
   *
   * @param availPaymentMethodInfoList List of payment method code and fi code in a form of
   *        hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server
   *         in a form of hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server.
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus(List<AvailPaymentMethodInfo> availPaymentMethodInfoList) throws PaymentException;

  /**
   * Enquire payment status from EGIS payment server.
   *
   * @param outstandingPaymentTxnInfoList List of outstanding payment transactions in a form of
   *        hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo
   * @return List of payment receipt in a form of
   *        hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server.
   */
  public List<PSDRStatusInfo> enquirePaymentStatus(List<OutstandingPaymentTxnInfo> outstandingPaymentTxnInfoList) throws PaymentException;

  public SelectionPageInfo getPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
			double paymentAmount, Locale locale)throws PaymentException;
  
  /**
	 * Enquire payment status from EGIS payment server.
	 *
	 * @param outstandingPaymentAuthTxnInfoList
	 *          List of outstanding payment transactions in a form of
	 *          hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo
	 * @return List of payment receipt in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException
	 *           Occurs when fails to enquire availability status from EGIS
	 *           Payment Server.
	 */
  public List<PaymentAuthStatusInfo> enquirePaymentAuthStatus(List<OutstandingPaymentAuthTxnInfo> outstandingPaymentAuthTxnInfoList) throws PaymentException;
  
	/**
	 * Submit void payment request
	 * @param applicationID
	 *          Application ID
	 * @param branchCode
	 *          Application Branch Code
	 * @param paymentID
	 * 					Payment ID
	 * @return VoidResultInfo
	 * @throws PaymentException
	 */
	public VoidResultInfo voidPaymentRequest(String applicationID, String branchCode, String paymentID)
	    throws PaymentException;
	
	/**
	 * Submit cancel payment request
	 * @param applicationID
	 *          Application ID
	 * @param branchCode
	 *          Application Branch Code
	 * @param paymentID
	 * 					Payment ID
	 * @return CancelResultInfo
	 * @throws PaymentException
	 */
	public CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
	    throws PaymentException;
	
	/**
	 * Verify WS request or response.
	 *
	 * @param signedContent Request or response to be verified
	 * @param signatureID    Signature ID
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature
	 *                   verification in Key Services Module
	 */
	public boolean verifySignature(Object signedContent, String signatureID) throws Exception;
	
	/**
	 * Get string content of a WS response object.
	 *
	 * @param object WS response object
	 * @return String string content is returned
	 * @throws Exception Occurs when retrieving the content
	 */
	public String getContent(Object object) throws Exception;
	
	/**
	 * Get WS type.
	 *
	 * @return String WS type is returned
	 */
	public String getWSType();
}


