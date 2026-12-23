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
package hk.gov.gcis.rm.payment.paymentclient.utils;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Interface of payment client to provide APIs for B/D to use<br>
 * Functions include : <br> 
 * 1) Submit payment request to EGIS Payment Server<br> 
 * 2) Receive payment result from EGIS Payment Server<br> 
 * 3) Retrieve list of available payment method from Portal System<br>  
 * 4) Retrieve mapping of payment method and its availability status from Portal System<br>  
 * 5) Enquire payment method availability from EGIS Payment Server<br>  
 * 6) Enquire payment status from Portal System.<br>  
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2017/08/22 08:16:50  marcus
 * <br/>store can_retry and reject_reason into pa_pos_pay_tran
 * <br/>
 * <br/>Revision 1.11  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.10  2017/06/13 09:26:27  marcus
 * <br/>add enquirePaymentStatus
 * <br/>
 * <br/>
 * <br/>Revision 1.8.2.5  2017/04/25 03:57:42  marcus
 * <br/>remove the preference payment method code
 * <br/>
 * <br/>Revision 1.8.2.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.8.2.3  2017/03/28 11:29:15  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.8.2.2  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.8.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7  2006/06/20 04:08:45  alexis
 * <br/>Add new payment client method
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:42:13  alexis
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
public interface IPaymentClient {
	
  /**
   * Submit payment request to EGIS Payment Server. 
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
   * @return Payment Server Redirect URL with the payment token are returned
   * @throws PaymentException Occurs when submit payment request cannot be sent to EGIS Payment Server.
   */
  public String submitPaymentRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL, List<String> prefPaymentMethodList)
    throws PaymentException;
	
  /**
   * Receive payment result from EGIS Payment Server. 
   * 
   * @param transactionID          Transaction ID
   * @param receiptToken           Receipt token
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
   */
  public PSDR receivePaymentResult(String transactionID, String receiptToken)
    throws PaymentException;
	
  /**
   * Receive payment result from EGIS Payment Server. 
   * 
   * @param transactionID          Transaction ID
   * @param receiptToken           Receipt token
   * @param dataOnly set to true if paymentSummaryXML and paymentSummaryHTML fields are not required
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
   */
  public PSDR receivePaymentResult(String transactionID, String receiptToken, boolean dataOnly)
    throws PaymentException;
  
  /**
   * An overloaded method to retrieve available payment methods from Portal System locally. Currency is default to be Hong Kong Dollar (HKD).
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @return List of available payment method code are returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode) 
    throws PaymentException;
	
  /**
   * An overloaded method to retrieve available payment methods from Portal System locally.
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @param currencyCode          Currency Code 
   * @return List of available payment method code are returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode) 
    throws PaymentException;
	
  /**
   * An overloaded method to retrieve available payment methods from Portal System locally and the payment amount should be within the range of the given payment method. Currency is default to be Hong Kong Dollar (HKD).
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @param paymentAmount         Payment Amount (in cents)
   * @return List of available payment method code is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, double paymentAmount) 
    throws PaymentException;
	
  /**
   * An overloaded method to retrieve available payment methods from Portal System locally and the payment amount should be within the range of the given payment method.
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @param currencyCode          Currency Code 
   * @param paymentAmount         Payment Amount (in cents)
   * @return List of available payment method code is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode, double paymentAmount) 
    throws PaymentException;
	
  /**
   * Retrieve payment methods and their availability status from Portal System locally.
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @return Mapping of payment method code and its corresponding availability status is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public Map<String, String> getPaymentMethodStatusMap(String applicationID, String branchCode) 
    throws PaymentException;
	
  /**
   * Enquire payment method availability status (those registered in Portal System)
   * from EGIS Payment Server. The status would then be updated to Portal System database.
   * 
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server is returned.
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server or there is database related error in Portal System
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus() 
    throws PaymentException;
	
  /**
   * Enquire payment status from Portal System locally.
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @param applicationRefID      Application reference ID
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID) 
		    throws PaymentException;
  
  /**
   * Enquire payment history status from Portal System locally.
   * 
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code 
   * @param applicationRefID      Application reference ID
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<PSDR> enquirePaymentStatusHistory(String applicationID, String branchCode, String applicationRefID) 
		    throws PaymentException;
	
//The following methods are for the mobile payment flow
	/**
	 * Retrieve available payment method list and any downtime information (if any) from EGIS payment server 
	 * and the payment amount should be within the range of that payment method.
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
     * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code> 
	 * @return PaymentMethodSelectionResponse and the corresponding points to note, and downtime information (if any) is returned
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
	 * Submit void payment request to EGIS Payment Server.
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
     * @param paymentID              Payment ID of the payment to be voided
	 * @return PaymentMethodSelectionResponse and the corresponding points to note, and downtime information (if any) is returned
	 * @throws PaymentException Occurs when fails to retrieve payment methods from database.
	 */
	public hk.gov.gcis.rm.payment.datastructure.VoidResultInfo voidPaymentRequest(
		String applicationID, 
		String branchCode,
		String paymentID) 
		throws PaymentException;
	
	/**
	 * Submit cancel payment request to EGIS Payment Server.
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
     * @param paymentID              Payment ID of the payment to be canceled
	 * @return CancelResultInfo is returned
	 * @throws PaymentException Occurs when fails to retrieve payment methods from database.
	 */
	public hk.gov.gcis.rm.payment.datastructure.CancelResultInfo cancelPaymentRequest(
		String applicationID, 
		String branchCode,
		String paymentID) 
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
	 * @return payment server return url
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
		String transactionID, 
		String applicationID, 
		String branchCode, 
		String applicationRefID, 
		String currencyCode,
		double paymentAmount, 
		Locale locale,
		String payOptionValue,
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
	   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	   * @param payOptionValue         Pay Option Value
	   * @return FPSOrderResponse is returned.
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
	   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
	   * @param payOptionValue         Pay Option Value
	   * @return LDWOrderResponse is returned.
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
	   * @param payOptionValue         Pay Option Value
	   * @param customParam			   custom parameter, e.g. User IP for WeChatPay-Web, Redirection URL UnionPay-Web
	   * @return LDWOrderResponse is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue, String customParam) throws PaymentException;
	
	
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
	 * @throws PaymentException Occurs when there is database related error in
	 *                          Portal System
	 */
	public String retrieveFPSQRPayload(String paymentToken) throws PaymentException;
}
