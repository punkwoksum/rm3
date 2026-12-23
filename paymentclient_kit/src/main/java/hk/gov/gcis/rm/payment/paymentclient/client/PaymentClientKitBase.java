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

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo;
import hk.gov.gcis.rm.payment.datastructure.CancelResultInfo;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentAuthTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.VoidResultInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
//import module package(s) -- END

/**
 * Implementation base of payment client kit to provide APIs for B/D to use.<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>
 * $Log$ <br/>
 * Revision 1.15 2018/01/05 07:12:01 shing <br/>
 * added voidPaymentRequest <br/>
 * <br/>
 * Revision 1.14 2017/06/16 06:11:28 shing <br/>
 * fixed javadoc <br/>
 * <br/>
 * Revision 1.13 2017/06/13 09:30:11 marcus <br/>
 * background recovery for mobile payment <br/>
 * <br/>
 * <br/>
 * Revision 1.11.2.10 2017/04/28 09:29:27 marcus <br/>
 * add channelType, subType and supportedCardList <br/>
 * <br/>
 * Revision 1.11.2.9 2017/04/25 03:57:42 marcus <br/>
 * remove the preference payment method code <br/>
 * <br/>
 * Revision 1.11.2.8 2017/04/18 06:41:31 marcus <br/>
 * separate the message from paymentclient_app.properties <br/>
 * <br/>
 * Revision 1.11.2.7 2017/04/13 08:56:33 marcus <br/>
 * for mobile payment <br/>
 * <br/>
 * Revision 1.11.2.6 2017/03/30 04:57:38 marcus <br/>
 * handle null pointer <br/>
 * <br/>
 * Revision 1.11.2.5 2017/03/29 02:53:08 marcus <br/>
 * update point to notes <br/>
 * <br/>
 * Revision 1.11.2.4 2017/03/28 11:29:33 marcus <br/>
 * update point to notes <br/>
 * <br/>
 * Revision 1.11.2.3 2017/03/28 09:18:39 marcus <br/>
 * update point to notes <br/>
 * <br/>
 * Revision 1.11.2.2 2017/03/23 08:17:01 marcus <br/>
 * payment method selection <br/>
 * <br/>
 * Revision 1.11.2.1 2017/03/21 02:56:57 marcus <br/>
 * Support mobile payment <br/>
 * <br/>
 * Revision 1.11 2014/09/11 09:50:46 lawman <br/>
 * *** empty log message *** <br/>
 * <br/>
 * Revision 1.10 2014/08/28 08:12:09 lawman <br/>
 * *** empty log message *** <br/>
 * <br/>
 * Revision 1.9 2014/08/28 05:48:54 lawman <br/>
 * *** empty log message *** <br/>
 * <br/>
 * Revision 1.8 2014/08/26 05:18:32 lawman <br/>
 * *** empty log message *** <br/>
 * <br/>
 * Revision 1.7 2011/08/18 03:08:23 anson <br/>
 * synchronize local repository with CVS <br/>
 * <br/>
 * Revision 1.6.2.4 2007/07/30 10:19:44 stanley <br/>
 * remove DEFAULT_PROXIMITY_CONFIG_FILE property <br/>
 * <br/>
 * Revision 1.6.2.3 2007/07/30 09:22:39 stanley <br/>
 * align the default proximity config file with EGIS messaging service <br/>
 * <br/>
 * Revision 1.6.2.2 2007/05/23 06:41:23 alexis <br/>
 * Change payment client kit version to 1.0 <br/>
 * <br/>
 * Revision 1.6.2.1 2007/05/21 07:23:30 alexis <br/>
 * EGIS CS <br/>
 * <br/>
 * Revision 1.6 2007/02/22 10:42:13 stanley <br/>
 * 1) return PSDRStatusInfo instead of PSDR <br/>
 * 2) proximity config of SCOPES messaging client <br/>
 * 3) add getSignatureDate() <br/>
 * <br/>
 * Revision 1.5 2007/01/24 08:51:21 stanley <br/>
 * remove ComparisonUtils checking <br/>
 * <br/>
 * Revision 1.4 2007/01/23 11:53:13 stanley <br/>
 * amend javadoc <br/>
 * <br/>
 * Revision 1.3 2006/12/08 11:19:50 stanley <br/>
 * backward compatabile with jdk1.4 <br/>
 * <br/>
 * Revision 1.2 2006/12/08 10:16:06 stanley <br/>
 * change payment amount from double to integer <br/>
 * <br/>
 * Revision 1.1.1.1 2006/08/23 04:51:47 stanley <br/>
 * no message <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * 
 * @version $Revision$<br>
 *          <br>
 *          <br>
 */

public abstract class PaymentClientKitBase implements IPaymentClientKit {

	/**
	 * PaymentLogger object
	 */
	protected static PaymentLogger logger = PaymentLogger.getLogger(PaymentClientKitBase.class);

	/**
	 * Runtime properties
	 */
	protected Properties runtimeProperties;

	/**
	 * Is SOAP
	 */
	private boolean isWSTypeSOAP = true;

	/**
	 * IPaymentClientKit object.
	 */
	private IPaymentClientKit paymentClientKit;
	
	/**
	 * IPaymentClientKit object used for processPaymentNotificationRequest and retrieveFPSQRCode.
	 */
	private IPaymentClientKit restPaymentClientKit;
	
	/**
	 * IPaymentClientKit object used for retrieveFPSQRCode.
	 */
	private IPaymentClientKit soapPaymentClientKit;

	/**
	 * Initialization of payment client kit.
	 *
	 * @param propertiesFile Runtime properties file path
	 * @throws PaymentException Occurs when any error found in initialization
	 *                          process
	 */
	public void init(String propertiesFile) throws PaymentException {
		try {
			Properties props = PropertiesUtils.loadPropertiesFile(propertiesFile);
			init(props);
		} catch (Exception ex) {
			PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM,
					IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM, ex);
			throw pe;
		}
	}

	/**
	 * Initialization of payment client kit.
	 *
	 * @param props Runtime properties
	 * @throws PaymentException Occurs when any error found in initialization
	 *                          process
	 */
	public void init(Properties props) throws PaymentException {
		try {
			runtimeProperties = props;
			isWSTypeSOAP = !WEBSERVICE_TYPE_REST.equalsIgnoreCase(runtimeProperties.getProperty(PropertyNames.PAYMENT_WS_TYPE, WEBSERVICE_TYPE_SOAP));

			if (isWSTypeSOAP) {
				paymentClientKit = new PaymentClientKitSoapBaseImpl();
				paymentClientKit.init(props);
				soapPaymentClientKit = paymentClientKit;
				restPaymentClientKit = new PaymentClientKitRestBaseImpl();//used for processPaymentNotificationRequest and retrieveFPSQRCode
				restPaymentClientKit.init(props);
			} else {
				paymentClientKit = new PaymentClientKitRestBaseImpl();
				paymentClientKit.init(props);
				restPaymentClientKit = paymentClientKit;
				soapPaymentClientKit = new PaymentClientKitSoapBaseImpl();//used for retrieveFPSQRCode
				soapPaymentClientKit.init(props);
			}
			
		} catch (Exception ex) {
			PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM,
					IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM, ex);
			throw pe;
		}
	}

	public class PaymentClientKitSoapBaseImpl extends PaymentClientKitSoapBase {

		@Override
		public boolean verifyPSDO(Object signedPSDO) throws PaymentException {
			return PaymentClientKitBase.this.verifyPSDO(signedPSDO);
		}

		@Override
		public boolean verifyPAR(Object signedPAR) throws PaymentException {
			return PaymentClientKitBase.this.verifyPAR(signedPAR);
		}

		@Override
		public boolean verifyPSDR(Object signedPSDR) throws PaymentException {
			return PaymentClientKitBase.this.verifyPSDR(signedPSDR);
		}

		@Override
		public boolean verifyVoid(Object signedVoid) throws PaymentException {
			return PaymentClientKitBase.this.verifyVoid(signedVoid);
		}
		
		@Override
		public boolean verifyCancel(Object signedCancel) throws PaymentException {
			return PaymentClientKitBase.this.verifyCancel(signedCancel);
		}
		
		@Override
		public boolean verifyFPSOR(Object signedFPSOrderResponse) throws PaymentException {
			return PaymentClientKitBase.this.verifyFPSOR(signedFPSOrderResponse);
		}
		
		@Override
		public boolean verifyNotiPSDR(Object signedFPSPSDR) throws PaymentException {
			return PaymentClientKitBase.this.verifyNotiPSDR(signedFPSPSDR);
		}
		
		@Override
		public boolean verifyLDWOR(Object signedLDWOrderResponse) throws PaymentException {
			return PaymentClientKitBase.this.verifyLDWOR(signedLDWOrderResponse);
		}

		@Override
		public MessagingClient getMessagingClient(Properties runtimeProperties) throws Exception {
			return PaymentClientKitBase.this.getMessagingClient(runtimeProperties);
		}

		@Override
		protected boolean verifyXML(Document signedDocument, String signatureID) throws Exception {
			return PaymentClientKitBase.this.verifyXML(signedDocument, signatureID);
		}
	}

	public class PaymentClientKitRestBaseImpl extends PaymentClientKitRestBase {

		@Override
		public boolean verifyPSDO(Object signedPSDO) throws PaymentException {
			return PaymentClientKitBase.this.verifyPSDO(signedPSDO);
		}

		@Override
		public boolean verifyPAR(Object signedPAR) throws PaymentException {
			return PaymentClientKitBase.this.verifyPAR(signedPAR);
		}

		@Override
		public boolean verifyPSDR(Object signedPSDR) throws PaymentException {
			return PaymentClientKitBase.this.verifyPSDR(signedPSDR);
		}

		@Override
		public boolean verifyVoid(Object signedVoid) throws PaymentException {
			return PaymentClientKitBase.this.verifyVoid(signedVoid);
		}
		
		@Override
		public boolean verifyCancel(Object signedCancel) throws PaymentException {
			return PaymentClientKitBase.this.verifyCancel(signedCancel);
		}
		
		@Override
		public boolean verifyFPSOR(Object signedFPSOrderResponse) throws PaymentException {
			return PaymentClientKitBase.this.verifyFPSOR(signedFPSOrderResponse);
		}
		
		@Override
		public boolean verifyNotiPSDR(Object signedFPSPSDR) throws PaymentException {
			return PaymentClientKitBase.this.verifyNotiPSDR(signedFPSPSDR);
		}
		
		@Override
		public boolean verifyLDWOR(Object signedLDWOrderResponse) throws PaymentException {
			return PaymentClientKitBase.this.verifyLDWOR(signedLDWOrderResponse);
		}

		@Override
		public boolean verifyJWS(String signedContent, String signatureID) throws Exception {
			return PaymentClientKitBase.this.verifyJWS(signedContent, signatureID);
		}

		@Override
		public Properties getSSLClientAuthProp(Properties runtimeProperties) throws Exception {
			return PaymentClientKitBase.this.getSSLClientAuthProp(runtimeProperties);
		}
	}

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken) throws PaymentException {
		return submitPaymentAuthRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode,
				paymentAmount, locale, payOptionValue, walletPaymentToken, "" + new Date().getTime());
	}

	public abstract Properties getSSLClientAuthProp(Properties runtimeProperties) throws Exception;

	public abstract MessagingClient getMessagingClient(Properties runtimeProperties) throws Exception;

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken, String timeToken) throws PaymentException {
		return paymentClientKit.submitPaymentAuthRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, payOptionValue, walletPaymentToken, timeToken);

	}

	/**
	 * Submit payment request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create PSDO payment request</li>
	 * <li>Submit payment request to EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <li>Verify PSDO Signature</li>
	 * <li>Verify PSDO details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID         Transaction ID
	 * @param applicationID         Application ID
	 * @param branchCode            Application Branch Code
	 * @param applicationRefID      Application reference ID
	 * @param currencyCode          ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount         Payment Amount (in cents) (e.g. 12.80)
	 * @param locale                Application locale. Accepted constants are
	 *                              <code>Locale.ENGLISH</code>,
	 *                              <code>Locale.TRADITIONAL_CHINESE</code>,
	 *                              <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param returnURL             Portal System URL to indicate EGIS Payment
	 *                              Server where to redirect. (for displaying
	 *                              payment transaction summary page, error page
	 *                              etc)
	 * @param prefPaymentMethodList Preferred payment method code list
	 * @return Payment Request Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo
	 * @throws PaymentException Occurs when send payment request cannot be sent to
	 *                          EGIS Payment Server.
	 */
	public PSDOStatusInfo submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			List<String> prefPaymentMethodList) throws PaymentException {
		return paymentClientKit.submitPaymentRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, returnURL, prefPaymentMethodList);
	}

	@Override
	public PSDOStatusInfo submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			String payOptionValue) throws PaymentException {

		return paymentClientKit.submitPaymentRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, returnURL, payOptionValue);
	}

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
	 * @param queryString The queryString is expected in a form of
	 *                    TRANSACTION_ID=XXXXX&RECEIPT_TOKEN=YYYYY
	 * @return Payment Receipt Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when receive payment result request cannot be
	 *                          sent to EGIS Payment Server.
	 */
	public PSDRStatusInfo receivePaymentResult(String queryString) throws PaymentException {

		return paymentClientKit.receivePaymentResult(queryString);
	}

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
	 * @param transactionID Transaction ID
	 * @param receiptToken  Receipt token
	 * @return Payment Receipt Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when receive payment result request cannot be
	 *                          sent to EGIS Payment Server.
	 */
	public PSDRStatusInfo receivePaymentResult(String transactionID, String receiptToken) throws PaymentException {

		return paymentClientKit.receivePaymentResult(transactionID, receiptToken);
	}

	/**
	 * Enquire payment method availability status from EGIS Payment Server.
	 *
	 * @param availPaymentMethodInfoList List of payment method code and fi code in
	 *                                   a form of
	 *                                   hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo
	 * @return List of payment method code, fi code, active status and status update
	 *         time in EGIS Payment Server in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo
	 * @throws PaymentException Occurs when fails to enquire availability status
	 *                          from EGIS Payment Server.
	 */
	public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus(
			List<AvailPaymentMethodInfo> availPaymentMethodInfoList) throws PaymentException {

		return paymentClientKit.enquirePaymentMethodAvailStatus(availPaymentMethodInfoList);
	}

	/**
	 * Enquire payment status from EGIS payment server.
	 *
	 * @param outstandingPaymentTxnInfoList List of outstanding payment transactions
	 *                                      in a form of
	 *                                      hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo
	 * @return List of payment receipt in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when fails to enquire availability status
	 *                          from EGIS Payment Server.
	 */
	public List<PSDRStatusInfo> enquirePaymentStatus(List<OutstandingPaymentTxnInfo> outstandingPaymentTxnInfoList)
			throws PaymentException {

		return paymentClientKit.enquirePaymentStatus(outstandingPaymentTxnInfoList);
	}

	/**
	 * Enquire payment status from EGIS payment server.
	 *
	 * @param outstandingPaymentAuthTxnInfoList List of outstanding payment
	 *                                          transactions in a form of
	 *                                          hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo
	 * @return List of payment receipt in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo
	 * @throws PaymentException Occurs when fails to enquire availability status
	 *                          from EGIS Payment Server.
	 */
	public List<PaymentAuthStatusInfo> enquirePaymentAuthStatus(
			List<OutstandingPaymentAuthTxnInfo> outstandingPaymentAuthTxnInfoList) throws PaymentException {

		return paymentClientKit.enquirePaymentAuthStatus(outstandingPaymentAuthTxnInfoList);
	}

	/**
	 * Request to void payment request on EGIS Payment Server .
	 * <li>Request to void payment on EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <p>
	 *
	 * @param applicationID Application ID
	 * @param branchCode    Application Branch Code
	 * @param paymentID     EGIS Payment ID
	 * @return void result need to VoidResultInfo contains result code and reason ??
	 * @throws PaymentException Occurs when send void request cannot be sent to EGIS
	 *                          Payment Server.
	 */
	public VoidResultInfo voidPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {

		return paymentClientKit.voidPaymentRequest(applicationID, branchCode, paymentID);
	}
	
	/**
	 * Request to cancel payment request on EGIS Payment Server .
	 * <li>Request to cancel payment on EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <p>
	 *
	 * @param applicationID Application ID
	 * @param branchCode    Application Branch Code
	 * @param paymentID     EGIS Payment ID
	 * @return cancel result need to CancelResultInfo contains result code and reason ??
	 * @throws PaymentException Occurs when send cancel request cannot be sent to EGIS
	 *                          Payment Server.
	 */
	public CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {

		return paymentClientKit.cancelPaymentRequest(applicationID, branchCode, paymentID);
	}
	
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
	public FPSOrderResponse submitFPSOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			throws PaymentException {
		return paymentClientKit.submitFPSOrderRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, payOptionValue);
	}
	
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
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			throws PaymentException {
		return paymentClientKit.submitLDWOrderRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, payOptionValue);
	}
	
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
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue, String customParam)
			throws PaymentException {
		return paymentClientKit.submitLDWOrderRequest(transactionID, applicationID, branchCode, applicationRefID,
				currencyCode, paymentAmount, locale, payOptionValue, customParam);
	}
	
	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return Payment Notification Request in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public PSDRStatusInfo processPaymentNotificationRequest(Object requestMessage) throws PaymentException {
		return restPaymentClientKit.processPaymentNotificationRequest(requestMessage);
	}
	
	/**
	 * Retrieve FPS QR Code
	 * @param fpsOrderResponseString Signed FPS Order Response
	 * @return FPS QR Code
	 * @throws Exception 
	 */
	public String retrieveFPSQRCode(String fpsOrderResponseString) throws Exception {
		try {
			return paymentClientKit.retrieveFPSQRCode(fpsOrderResponseString);
		} catch (PaymentException ex) {
			if(IErrorCodes.INVALID_FPSDO_XML_FORMAT.equals(ex.getErrorCode())) {
				if (isWSTypeSOAP) {
					logger.logWarn("retrieveFPSQRCode failed. Now trying SOAP format.");
					return restPaymentClientKit.retrieveFPSQRCode(fpsOrderResponseString);
				} else {
					logger.logWarn("retrieveFPSQRCode failed. Now trying REST format");
					return soapPaymentClientKit.retrieveFPSQRCode(fpsOrderResponseString);
				}
			}
			throw ex;
		}
	}

	/**
	 * Verify WS request or response.
	 *
	 * @param signedContent Request or response to be verified
	 * @param signatureID    Signature ID appended in XML Signature (To identify the
	 *                       signature block )
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during XML Signature
	 *                   verification in Key Services Module
	 */
	public boolean verifySignature(Object signedContent, String signatureID) throws Exception {
		if (isWSTypeSOAP && signedContent instanceof String)
			return restPaymentClientKit.verifySignature(signedContent, signatureID);
		return paymentClientKit.verifySignature(signedContent, signatureID);
	}

	/**
	 * Get string content of a WS response object.
	 *
	 * @param object WS response object
	 * @return String string content is returned
	 * @throws Exception Occurs when retrieving the content
	 */
	public String getContent(Object object) throws Exception {
		if (isWSTypeSOAP && object instanceof String)
			return restPaymentClientKit.getContent(object);
		return paymentClientKit.getContent(object);
	}
	
	/**
	 * Get WS type.
	 *
	 * @return String WS type is returned
	 */
	public String getWSType() {
		return paymentClientKit.getWSType();
	}

	public SelectionPageInfo getPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
			double paymentAmount, Locale locale) throws PaymentException {
		return paymentClientKit.getPaymentMethodSelection(applicationID, branchCode, currencyCode, paymentAmount,
				locale);
	}

	/**
	 * Verify XML Signature which bases on W3C XML Signature Specification.
	 *
	 * @param signedDocument Signed Document to be verified
	 * @param signatureID    Signature ID appended in XML Signature (To identify the
	 *                       signature block )
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during XML Signature
	 *                   verification in Key Services Module
	 */
	protected boolean verifyXML(Document signedDocument, String signatureID) throws Exception {
		return true;
	}

	/**
	 * Verify a JWS.
	 * @param signedContent The JWS to be verified
	 * @param signatureID   A string to identify which signature ID is to be verified.
	 *                      Multiple signatures can exist in a single XML document, the signatureID
	 *                      identifies which signature block is to be verified.
	 *                      If null value is given, all signatures within the XML will be verified.
	 *
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature verification
	 */
	public boolean verifyJWS(String signedContent, String signatureID) throws Exception {
		return true;
	}
}
