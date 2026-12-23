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

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.security.Key;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import com.fasterxml.jackson.core.JsonProcessingException;
import hk.gov.gcis.ss.common.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.LocatorAdapter;
import io.jsonwebtoken.MalformedJwtException;

import io.jsonwebtoken.ProtectedHeader;
import io.jsonwebtoken.SupportedJwtVisitor;
import io.jsonwebtoken.impl.DefaultClaims;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.xml.bind.JAXBContext;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

//import org.codehaus.jackson.map.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectMapper;

import hk.gov.gcis.rm.common.utils.DatetimeUtils;
//import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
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
import hk.gov.gcis.rm.payment.datastructure.payselect.Condition;
import hk.gov.gcis.rm.payment.datastructure.payselect.Field;
import hk.gov.gcis.rm.payment.datastructure.payselect.Message;
import hk.gov.gcis.rm.payment.datastructure.payselect.Message.Type;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionEntry;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecovery.BackgroundRecoveryRequest;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecovery.BackgroundRecoveryRequest.OutstandingPaymentTxn;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecovery.BackgroundRecoveryResponse;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecovery.BackgroundRecoveryResponse.PSDRStatus;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecovery.BackgroundRecoveryResponse.PSDRStatus.PSDRSign;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecoverypaymentauth.BackgroundRecoveryPaymentAuthRequest;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecoverypaymentauth.BackgroundRecoveryPaymentAuthRequest.OutstandingPaymentAuthTxn;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecoverypaymentauth.BackgroundRecoveryPaymentAuthResponse;
import hk.gov.gcis.rm.payment.jaxb.backgroundrecoverypaymentauth.BackgroundRecoveryPaymentAuthResponse.PaymentAuthStatus;
import hk.gov.gcis.rm.payment.jaxb.common.FPSOrder;
import hk.gov.gcis.rm.payment.jaxb.common.LDWOrder;
import hk.gov.gcis.rm.payment.jaxb.common.PSDO;
import hk.gov.gcis.rm.payment.jaxb.common.PSDO.PrefPaymentMethodList;
import hk.gov.gcis.rm.payment.jaxb.common.PSDR;
import hk.gov.gcis.rm.payment.jaxb.common.PaymentFaultResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryRequest.AvailPaymentMethod;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryResponse.PaymentMethodAvailStatus;
import hk.gov.gcis.rm.payment.jaxb.cancelpayment.CancelPaymentRequest;
import hk.gov.gcis.rm.payment.jaxb.cancelpayment.CancelPaymentResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentmanagement.VoidPaymentRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentmanagement.VoidPaymentResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse.PointsToNote;
import hk.gov.gcis.rm.payment.jaxb.paymentnotification.PaymentNotificationRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentnotification.PaymentNotificationResponse;
import hk.gov.gcis.rm.payment.jaxb.receivepaymentresult.ReceiveDigitalReceiptRequest;
import hk.gov.gcis.rm.payment.jaxb.receivepaymentresult.ReceiveDigitalReceiptResponse;
import hk.gov.gcis.rm.payment.jaxb.submitfpsorderrequest.SendFPSOrderRequest;
import hk.gov.gcis.rm.payment.jaxb.submitfpsorderrequest.SendFPSOrderResponse;
import hk.gov.gcis.rm.payment.jaxb.submitldworderrequest.SendLDWOrderRequest;
import hk.gov.gcis.rm.payment.jaxb.submitldworderrequest.SendLDWOrderResponse;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PaymentAuthOrder;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.SendPaymentAuthRequest;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.SendPaymentAuthResponse;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentrequest.SendDigitalOrderRequest;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentrequest.SendDigitalOrderResponse;
import hk.gov.gcis.rm.payment.types.IActivityCodes;
import hk.gov.gcis.rm.payment.types.IActivityDesc;
import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.ILocaleCodes;
import hk.gov.gcis.rm.payment.types.IPayNotificationCodes;
import hk.gov.gcis.rm.payment.types.IPaymentQueryString;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.rm.payment.utils.PaymentValidator;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.ss.common.client.restful.RestfulClientBase;
import hk.gov.gcis.ss.common.utils.RestfulUtils;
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

public abstract class PaymentClientKitRestBase implements IPaymentClientKit {

	/**
	 * PamentLogger object
	 */
	protected static PaymentLogger logger = PaymentLogger.getLogger(PaymentClientKitRestBase.class);

    /**
     * ObjectMapper
     */
    protected static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    /**
	 * Runtime properties
	 */
	protected Properties runtimeProperties;

	/**
	 * Version number of this payment client kit
	 */
	protected static final String PAYMENT_CLIENT_KIT_VERSION = "1.0";

	/**
	 * Payment method selection message file key
	 */
	public static final String PAYMENT_METHOD_SELECTION_MSG_FILE_KEY = "PAYMENT_METHOD_SELECTION_MSG_FILE";
	
	/**
	 * Notification ID key for FPS
	 */
	public static final String FPS_NOTIFICATION_ID = "FPS_NOTIFICATION_ID";

	/**
	 * Notification ID key for LDW
	 */
	public static final String LDW_NOTIFICATION_ID = "LDW_NOTIFICATION_ID";
	
	/**
	 * Log REST message indicator.
	 */
	protected boolean logRestMsg = false;

	/**
	 * Log performance statistics indicator.
	 */
	protected boolean logPerfStat = false;

	/**
	 * Payment method message properties.
	 */
	protected Properties paymentMethodMsgProperties = null;
	
	/**
	 * Initialize of payment client kit.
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
	 * Initialize of payment client kit.
	 *
	 * @param props Runtime properties
	 * @throws PaymentException Occurs when any error found in initialization
	 *                          process
	 */
	public void init(Properties props) throws PaymentException {
		try {
			runtimeProperties = props;

			logPerfStat = Boolean.getBoolean(runtimeProperties.getProperty(PropertyNames.LOG_PERF_STAT_PROPERTY, "false"));
			logRestMsg = Boolean.getBoolean(runtimeProperties.getProperty(PropertyNames.LOG_REST_MSG_PROPERTY, "false"));

			String paymentMethodSelectionMsgFilePath = runtimeProperties
					.getProperty(PAYMENT_METHOD_SELECTION_MSG_FILE_KEY);
			paymentMethodMsgProperties = PropertiesUtils.loadPropertiesFile(paymentMethodSelectionMsgFilePath);
		} catch (Exception ex) {
			PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM,
					IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM, ex);
			throw pe;
		}
	}

	/**
	 * Get properties for SSL Client Auth
	 * @param props Properties to merge with
	 * @return Properties
	 * @throws Exception Occurs when retrieving properties.
	 *
	 */
	public abstract Properties getSSLClientAuthProp(Properties props) throws Exception;

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken) throws PaymentException {
		return submitPaymentAuthRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode,
				paymentAmount, locale, payOptionValue, walletPaymentToken, "" + new Date().getTime());
	}

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken, String timeToken) throws PaymentException {
		Response response = null;
		try {
			logger.logDebug("Call submitPaymentAuthRequest " + "[" + transactionID + "]" + "[" + applicationID + "]"
					+ "[" + branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode + "]" + "["
					+ paymentAmount + "]" + "[" + locale + "]" + "[" + payOptionValue + "]" + "[" + walletPaymentToken
					+ "[" + timeToken + "] -- BEGIN");

			long startTime = System.currentTimeMillis();
			PaymentAuthResponse returnValue = new PaymentAuthResponse();

			PaymentAuthOrder pao = new PaymentAuthOrder();
			pao.setTransactionID(transactionID);
			pao.setApplicationRefID(applicationRefID);
			pao.setApplicationID(applicationID);
			pao.setBranchCode(branchCode);
			pao.setCurrencyCode(currencyCode);
			pao.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			pao.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			pao.setPayOptionValue(payOptionValue);
			//String encodedWalletPaymentToken = new String(BASE64Coder.encode(walletPaymentToken.getBytes()));
			String encodedWalletPaymentToken = Base64.getEncoder().encodeToString(walletPaymentToken.getBytes());
			pao.setWalletPaymentToken(encodedWalletPaymentToken);
			pao.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			pao.setTimeToken(timeToken);
			pao.setPaymentAuthOrderGenDateTime(new Date());

			PaymentValidator.checkPaymentAuthOrderDataFormat(pao);

			// Create payment request
			SendPaymentAuthRequest sendPaymentAuthRequest = new SendPaymentAuthRequest();
			sendPaymentAuthRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendPaymentAuthRequest.setPaymentAuthOrder(pao);

			logger.logPaymentActivity(pao.getApplicationID(), pao.getBranchCode(), pao.getTransactionID(),
					pao.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM,
					toJSON(sendPaymentAuthRequest, SendPaymentAuthRequest.class));

			response = sendRESTMessage(PropertyNames.SUBMIT_PAYMENT_AUTH_REQUEST_REST_END_POINT_PROPERTY,
					sendPaymentAuthRequest, SendPaymentAuthRequest.class);
			
			String encodedJWT = response.readEntity(String.class);
			returnValue.setResponseXml(encodedJWT);
			
			// Verify PAO response signature
			boolean signatureOK = verifyPAR(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED);
			
			SendPaymentAuthResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(getClaimsFromJWT(encodedJWT)), SendPaymentAuthResponse.class);

			// Return PSDO, payment ID, payment status, PSDR if processor handled
			PSDO responsePSDO = responseEntity.getPSDO();
			returnValue.setPsdo(this.copyFrom(responsePSDO));

			String responsePaymentID = responseEntity.getPaymentID();
			String responsePaymentStataus = responseEntity.getPaymentStatus();
			PSDR responsePSDR = responseEntity.getPSDR();
			if (responsePSDR != null) {
				returnValue.setPsdr(this.copyFrom(responsePSDR));
			}

			logger.logDebug("submitPaymentAuthRequest Response (paymentID, status) = [" + responsePaymentID + ","
					+ responsePaymentStataus + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - submitPaymentAuthRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}

			returnValue.setPaymentId(responseEntity.getPaymentID());
			returnValue.setPaymentStatus(responseEntity.getPaymentStatus());
			return returnValue;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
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
		Response response = null;
		try {
			logger.logDebug("Call submitPaymentRequest " + "[" + transactionID + "]" + "[" + applicationID + "]" + "["
					+ branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode + "]" + "[" + paymentAmount
					+ "]" + "[" + locale + "]" + "[" + returnURL + "]" + "[" + prefPaymentMethodList + "] -- BEGIN");

			long startTime = System.currentTimeMillis();

			PSDO psdo = new PSDO();
			psdo.setTransactionID(transactionID);
			psdo.setApplicationID(applicationID);
			psdo.setBranchCode(branchCode);
			psdo.setApplicationRefID(applicationRefID);
			psdo.setCurrencyCode(currencyCode);
			psdo.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			psdo.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			psdo.setReturnURL(returnURL);
			psdo.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			if (prefPaymentMethodList != null) {
				PSDO.PrefPaymentMethodList prefPaymentMethods = new PSDO.PrefPaymentMethodList();
				prefPaymentMethods.getPrefPaymentMethod().addAll(prefPaymentMethodList);
				psdo.setPrefPaymentMethodList(prefPaymentMethods);
			}
			psdo.setPSDOGenDateTime(new Date());

			// Validate PSDO
			PaymentValidator.checkPSDODataFormat(psdo);

			// Create payment request
			SendDigitalOrderRequest sendDigitalOrderRequest = new SendDigitalOrderRequest();
			sendDigitalOrderRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendDigitalOrderRequest.setPSDO(psdo);

			logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(), psdo.getTransactionID(),
					psdo.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM,
					toJSON(sendDigitalOrderRequest, SendDigitalOrderRequest.class));

			response = sendRESTMessage(PropertyNames.SUBMIT_PAYMENT_REQUEST_REST_END_POINT_PROPERTY,
					sendDigitalOrderRequest, SendDigitalOrderRequest.class);

			String encodedJWT = response.readEntity(String.class);
			
			logger.logPaymentActivity(psdo.getApplicationID(),
					psdo.getBranchCode(),
					psdo.getTransactionID(),
					psdo.getApplicationRefID(),
			         IActivityCodes.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			         PaymentLogger.NORMAL_PAYMENT,
			         IActivityDesc.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			         encodedJWT
			);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDO(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED);
			
			Claims claims = getClaimsFromJWT(encodedJWT);

			SendDigitalOrderResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(claims), SendDigitalOrderResponse.class);

			// Return PSDOStatusInfo
			// String psdoSignature = XMLUtils.DocumentToString(responseDocument);
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(SendDigitalOrderResponse.class);
			//context.createMarshaller().marshal(responseEntity, doc);
			//String rawUnsignedPSDO = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDO = toRawXmlStr(responseEntity, SendDigitalOrderResponse.class);
			
			Date psdoSignGenDateTime = getSignatureDateFromClaims(claims);
			String paymentID = responseEntity.getPaymentID();
			String paymentToken = responseEntity.getPaymentToken();
			List<String> availPaymentMethodList = responseEntity.getAvailPaymentMethodList().getAvailPaymentMethod();
			String paymentServerRedirectURL = responseEntity.getPaymentServerRedirectURL();
			List<String> prefPaymentServerSiteIDList = responseEntity.getPrefPaymentServerSiteIDList()
					.getPrefPaymentServerSiteID();

			PSDOStatusInfo psdoStatusInfo = new PSDOStatusInfo(copyFrom(responseEntity.getPSDO()), rawUnsignedPSDO, encodedJWT,
					psdoSignGenDateTime, paymentID, paymentToken, availPaymentMethodList, paymentServerRedirectURL,
					prefPaymentServerSiteIDList);

			logger.logDebug("Call submitPaymentRequest [" + psdoStatusInfo + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - submitPaymentRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return psdoStatusInfo;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
	}

	@Override
	public PSDOStatusInfo submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			String payOptionValue) throws PaymentException {
		Response response = null;
		try {
			logger.logDebug("Call submitPaymentRequest with selected fi" + "[" + transactionID + "]" + "["
					+ applicationID + "]" + "[" + branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode
					+ "]" + "[" + paymentAmount + "]" + "[" + locale + "]" + "[" + returnURL + "]" + "["
					+ payOptionValue + "] " + "-- BEGIN");

			long startTime = System.currentTimeMillis();

			PSDO psdo = new PSDO();
			psdo.setTransactionID(transactionID);
			psdo.setApplicationID(applicationID);
			psdo.setBranchCode(branchCode);
			psdo.setApplicationRefID(applicationRefID);
			psdo.setCurrencyCode(currencyCode);
			psdo.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			psdo.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			psdo.setReturnURL(returnURL);
			psdo.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			psdo.setPSDOGenDateTime(new Date());
			psdo.setPayOptionValue(payOptionValue);

			// Validate PSDO
			PaymentValidator.checkPSDODataFormat(psdo);

			// Create payment request
			SendDigitalOrderRequest sendDigitalOrderRequest = new SendDigitalOrderRequest();
			sendDigitalOrderRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendDigitalOrderRequest.setPSDO(psdo);

			logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(), psdo.getTransactionID(),
					psdo.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM,
					toJSON(sendDigitalOrderRequest, SendDigitalOrderRequest.class));

			response = sendRESTMessage(PropertyNames.SUBMIT_PAYMENT_REQUEST_REST_END_POINT_PROPERTY,
					sendDigitalOrderRequest, SendDigitalOrderRequest.class);

			String encodedJWT = response.readEntity(String.class);
			
			logger.logPaymentActivity(psdo.getApplicationID(),
					psdo.getBranchCode(),
					psdo.getTransactionID(),
					psdo.getApplicationRefID(),
			         IActivityCodes.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			         PaymentLogger.NORMAL_PAYMENT,
			         IActivityDesc.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			         encodedJWT
			);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDO(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED);
			
			Claims claims = getClaimsFromJWT(encodedJWT);

			SendDigitalOrderResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(claims), SendDigitalOrderResponse.class);

			// Return PSDOStatusInfo
			// String psdoSignature = XMLUtils.DocumentToString(responseDocument);
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(SendDigitalOrderResponse.class);
			//context.createMarshaller().marshal(responseEntity, doc);
			//String rawUnsignedPSDO = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDO = toRawXmlStr(responseEntity, SendDigitalOrderResponse.class);
			
			Date psdoSignGenDateTime = getSignatureDateFromClaims(claims);
			String paymentID = responseEntity.getPaymentID();
			String paymentToken = responseEntity.getPaymentToken();
			List<String> availPaymentMethodList = responseEntity.getAvailPaymentMethodList().getAvailPaymentMethod();
			String paymentServerRedirectURL = responseEntity.getPaymentServerRedirectURL();
			List<String> prefPaymentServerSiteIDList = responseEntity.getPrefPaymentServerSiteIDList()
					.getPrefPaymentServerSiteID();

			// for (int i=0; i<prefPaymentServerSiteID.length; i++)
			// prefPaymentServerSiteIDList.add(prefPaymentServerSiteID[i]);

			PSDOStatusInfo psdoStatusInfo = new PSDOStatusInfo(copyFrom(responseEntity.getPSDO()), rawUnsignedPSDO, encodedJWT,
					psdoSignGenDateTime, paymentID, paymentToken, availPaymentMethodList, paymentServerRedirectURL,
					prefPaymentServerSiteIDList);

			logger.logDebug("Call submitPaymentRequest [" + psdoStatusInfo + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - submitPaymentRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return psdoStatusInfo;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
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
		try {
			logger.logDebug("Call receivePaymentResult [" + queryString + "]");
			String transactionID = Helper.getQueryStringValue(queryString, IPaymentQueryString.TRANSACTION_ID);
			String receiptToken = URLDecoder
					.decode(Helper.getQueryStringValue(queryString, IPaymentQueryString.RECEIPT_TOKEN), "UTF-8");
			return receivePaymentResult(transactionID, receiptToken);
		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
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
	 * @param transactionID          Transaction ID
	 * @param receiptToken           Receipt token
	 * @return Payment Receipt Response in a form of hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
	 */
	public PSDRStatusInfo receivePaymentResult(String transactionID, String receiptToken) throws PaymentException {
		Response response = null;
		try {
			logger.logDebug("Call receivePaymentResult [" + transactionID + "][" + receiptToken + "] -- BEGIN");

			// return null if receiptToken is empty
			if (receiptToken == null || "".equals(receiptToken))
				return null;

			long startTime = System.currentTimeMillis();

			// Create payment result enquiry request
			ReceiveDigitalReceiptRequest receiveDigitalReceiptRequest = new ReceiveDigitalReceiptRequest();
			receiveDigitalReceiptRequest.setReceiptToken(receiptToken);

			logger.logPaymentActivity("", "", transactionID, "", IActivityCodes.RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM,
					PaymentLogger.NORMAL_PAYMENT, IActivityDesc.RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM,
					toJSON(receiveDigitalReceiptRequest, ReceiveDigitalReceiptRequest.class));

			response = sendRESTMessage(PropertyNames.RECEIVE_PAYMENT_RESULT_REST_END_POINT_PROPERTY,
					receiveDigitalReceiptRequest, ReceiveDigitalReceiptRequest.class);
			
			String encodedJWT = response.readEntity(String.class);
			
			Claims claims = getClaimsFromJWT(encodedJWT);

			ReceiveDigitalReceiptResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(claims), ReceiveDigitalReceiptResponse.class);
			
			PSDR psdr = responseEntity.getPSDR();
			
			logger.logPaymentActivity(psdr.getApplicationID(),
					psdr.getBranchCode(),
					psdr.getTransactionID(),
					psdr.getApplicationRefID(),
			        IActivityCodes.PSDR_SIG_RECEIVED_PORTAL_SYSTEM,
			        PaymentLogger.NORMAL_PAYMENT,
			        IActivityDesc.PSDR_SIG_RECEIVED_PORTAL_SYSTEM,
			        encodedJWT
			);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDR(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED);
			
			// Return PSDRStatusInfo
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(ReceiveDigitalReceiptResponse.class);
			//context.createMarshaller().marshal(responseEntity, doc);
			//String rawUnsignedPSDR = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDR = toRawXmlStr(responseEntity, ReceiveDigitalReceiptResponse.class);
			Date psdrSignGenDateTime = getSignatureDateFromClaims(claims);

			PSDRStatusInfo psdrStatusInfo = new PSDRStatusInfo(copyFrom(responseEntity.getPSDR()), rawUnsignedPSDR, encodedJWT,
					psdrSignGenDateTime);

			logger.logDebug("Call receivePaymentResult [" + psdrStatusInfo + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - receivePaymentResult() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return psdrStatusInfo;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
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
		try {
			logger.logDebug("Call enquirePaymentMethodAvailStatus [" + availPaymentMethodInfoList + "] -- BEGIN");

			long startTime = System.currentTimeMillis();

			// Transform from AvailPaymentMethodInfo (datastructure) to AvailPaymentMethod
			// (jaxb)
			PaymentConfigEnquiryRequest paymentConfigEnquiryRequest = new PaymentConfigEnquiryRequest();

			if (availPaymentMethodInfoList != null) {
				for (int j = 0; j < availPaymentMethodInfoList.size(); j++) {
					AvailPaymentMethodInfo availPaymentMethodInfo = availPaymentMethodInfoList.get(j);

					AvailPaymentMethod availPaymentMethod = new AvailPaymentMethod();
					availPaymentMethod.setPaymentMethodCode(availPaymentMethodInfo.getPaymentMethodCode());
					availPaymentMethod.setFICode(availPaymentMethodInfo.getFICode());
					paymentConfigEnquiryRequest.getAvailPaymentMethod().add(availPaymentMethod);
				}
			}

			PaymentConfigEnquiryResponse response = sendRESTMessage(
					PropertyNames.PAYMENT_METHOD_AVAIL_ENQ_REST_END_POINT_PROPERTY, paymentConfigEnquiryRequest,
					PaymentConfigEnquiryRequest.class, PaymentConfigEnquiryResponse.class);

			// Get results
			List<PaymentMethodAvailStatus> paymentMethodAvailStatusList = response.getPaymentMethodAvailStatus();

			// Transform from PaymentMethodAvailStatus (jaxb) to
			// PaymentMethodAvailStatusInfo (datastructure)
			List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = new ArrayList<PaymentMethodAvailStatusInfo>();

			if (paymentMethodAvailStatusList != null) {
				for (int j = 0; j < paymentMethodAvailStatusList.size(); j++) {
					PaymentMethodAvailStatus paymentMethodAvailStatus = paymentMethodAvailStatusList.get(j);

					PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo = new PaymentMethodAvailStatusInfo();
					paymentMethodAvailStatusInfo.setPaymentMethodCode(paymentMethodAvailStatus.getPaymentMethodCode());
					paymentMethodAvailStatusInfo.setFiCode(paymentMethodAvailStatus.getFICode());
					paymentMethodAvailStatusInfo.setActiveInd(paymentMethodAvailStatus.getActiveInd().charAt(0));
					paymentMethodAvailStatusInfo
							.setStatusUpdateDateTime(paymentMethodAvailStatus.getStatusUpdateDateTime());

					paymentMethodAvailStatusInfoList.add(paymentMethodAvailStatusInfo);
				}
			}

			logger.logDebug("Call enquirePaymentMethodAvailStatus [" + paymentMethodAvailStatusInfoList + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo("enquirePaymentMethodAvailStatus() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return paymentMethodAvailStatusInfoList;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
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
		try {
			logger.logDebug("Call enquirePaymentStatus [" + outstandingPaymentTxnInfoList + "] -- BEGIN");

			long startTime = System.currentTimeMillis();

			// Transform from OutstandingPaymentTxnInfo (datastructure) to
			// OutstandingPaymentTxn (jaxb)
			BackgroundRecoveryRequest backgroundRecoveryRequest = new BackgroundRecoveryRequest();

			if (outstandingPaymentTxnInfoList != null) {
				for (int j = 0; j < outstandingPaymentTxnInfoList.size(); j++) {
					OutstandingPaymentTxnInfo outstandingPaymentTxnInfo = outstandingPaymentTxnInfoList.get(j);

					OutstandingPaymentTxn outstandingPaymentTxn = new OutstandingPaymentTxn();
					outstandingPaymentTxn.setPaymentID(outstandingPaymentTxnInfo.getPaymentID());
					outstandingPaymentTxn.setApplicationID(outstandingPaymentTxnInfo.getApplicationID());
					outstandingPaymentTxn.setBranchCode(outstandingPaymentTxnInfo.getBranchCode());
					outstandingPaymentTxn.setTransactionID(outstandingPaymentTxnInfo.getTransactionID());
					outstandingPaymentTxn.setAttemptNo(BigInteger.valueOf(outstandingPaymentTxnInfo.getAttemptNo()));

					backgroundRecoveryRequest.getOutstandingPaymentTxn().add(outstandingPaymentTxn);
				}
			}

			BackgroundRecoveryResponse response = sendRESTMessage(
					PropertyNames.BACKGROUND_RECOVERY_REST_END_POINT_PROPERTY, backgroundRecoveryRequest,
					BackgroundRecoveryRequest.class, BackgroundRecoveryResponse.class);

			// Get results
			List<PSDRStatus> psdrStatusList = response.getPSDRStatus();

			List<PSDRStatusInfo> psdrStatusInfoList = new ArrayList<PSDRStatusInfo>();

			if (psdrStatusList != null) {
				for (int i = 0; i < psdrStatusList.size(); i++) {
					PSDRStatus psdrStatus = (PSDRStatus) psdrStatusList.get(i);
					PSDRSign psdrSign = psdrStatus.getPSDRSign();
					hk.gov.gcis.rm.payment.datastructure.PSDR psdr = copyFrom(psdrStatus.getPSDR());

					psdrStatusInfoList.add(
							new PSDRStatusInfo(psdr, null, psdrSign.getPSDRSignature(), psdrSign.getPSDRSignGenDateTime()));
				}
			}

			logger.logDebug("Call enquirePaymentStatus [" + psdrStatusInfoList + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo("enquirePaymentStatus() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return psdrStatusInfoList;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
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
		try {
			logger.logDebug("Call enquirePaymentAuthStatus [" + outstandingPaymentAuthTxnInfoList + "] -- BEGIN");

			long startTime = System.currentTimeMillis();

			BackgroundRecoveryPaymentAuthRequest backgroundRecoveryPaymentAuthRequest = new BackgroundRecoveryPaymentAuthRequest();

			if (outstandingPaymentAuthTxnInfoList != null) {
				for (OutstandingPaymentAuthTxnInfo outstandingPaymentAuthTxnInfo : outstandingPaymentAuthTxnInfoList) {
					OutstandingPaymentAuthTxn outstandingPaymentAuthTxn = new OutstandingPaymentAuthTxn();
					outstandingPaymentAuthTxn.setTimeToken(outstandingPaymentAuthTxnInfo.getTimeToken());
					outstandingPaymentAuthTxn.setApplicationID(outstandingPaymentAuthTxnInfo.getApplicationID());
					outstandingPaymentAuthTxn.setBranchCode(outstandingPaymentAuthTxnInfo.getBranchCode());
					outstandingPaymentAuthTxn.setTransactionID(outstandingPaymentAuthTxnInfo.getTransactionID());

					backgroundRecoveryPaymentAuthRequest.getOutstandingPaymentAuthTxn().add(outstandingPaymentAuthTxn);
				}
			}

			BackgroundRecoveryPaymentAuthResponse response = sendRESTMessage(
					PropertyNames.BACKGROUND_RECOVERY_PAY_AUTH_REST_END_POINT_PROPERTY,
					backgroundRecoveryPaymentAuthRequest, BackgroundRecoveryPaymentAuthRequest.class,
					BackgroundRecoveryPaymentAuthResponse.class);

			// Get results
			List<PaymentAuthStatus> paymentAuthStatusList = response.getPaymentAuthStatus();

			List<PaymentAuthStatusInfo> paymentAuthStatusInfoList = new ArrayList<PaymentAuthStatusInfo>();

			if (paymentAuthStatusList != null) {
				for (PaymentAuthStatus paymentAuthStatus : paymentAuthStatusList) {

					hk.gov.gcis.rm.payment.datastructure.PSDO psdo = copyFrom(paymentAuthStatus.getPSDO());

					String paymentID = paymentAuthStatus.getPaymentID();
					String paymentStatus = paymentAuthStatus.getPaymentStatus();

					hk.gov.gcis.rm.payment.datastructure.PSDR psdr = null;
					hk.gov.gcis.rm.payment.jaxb.backgroundrecoverypaymentauth.BackgroundRecoveryPaymentAuthResponse.PaymentAuthStatus.PSDRSign psdrSign = null;
					if (!IPaymentStatus.IN_PROGRESS.equals(paymentStatus)) {
						psdr = copyFrom(paymentAuthStatus.getPSDR());
						psdrSign = paymentAuthStatus.getPSDRSign();
						paymentAuthStatusInfoList.add(new PaymentAuthStatusInfo(psdo, paymentID, paymentStatus, psdr,
								psdrSign.getPSDRSignature(), psdrSign.getPSDRSignGenDateTime()));

					} else {
						paymentAuthStatusInfoList
								.add(new PaymentAuthStatusInfo(psdo, paymentID, paymentStatus, null, null, null));
					}
				}
			}

			logger.logDebug("Call enquirePaymentStatus [" + paymentAuthStatusInfoList + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo("enquirePaymentStatus() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return paymentAuthStatusInfoList;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
	}

	private <S,T> T sendRESTMessage(String targetUrlPropertyName, Object jaxbRequestObject, Class<S> requestClazz, Class<T> responseClazz) throws PaymentException {
		Response response = sendRESTMessage(targetUrlPropertyName, jaxbRequestObject, requestClazz);
		if (response.getHeaderString(RestfulClientBase.CONTENT_TYPE).indexOf(MediaType.APPLICATION_JSON) < 0) {
			throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, new Exception("Response content was not of type " + MediaType.APPLICATION_JSON));
		}
		return response.readEntity(responseClazz);
	}

	private <T> Response sendRESTMessage(String targetUrlPropertyName, Object jaxbRequestObject, Class<T> requestClazz) throws PaymentException {
		logger.logDebug("sendRESTMessage targetUrlPropertyName [" + targetUrlPropertyName + "]");
		try {
			Response response = null;
			try {
				long startTime = System.currentTimeMillis();
				if (logRestMsg) {
					logger.logInfo("REST Request :\n"
							+ toJSON(jaxbRequestObject, requestClazz));
				}
				
				RestfulClient restfulClient = new RestfulClient(getSSLClientAuthProp(runtimeProperties));

				response = restfulClient.sendPlainTextsRequest(jaxbRequestObject, targetUrlPropertyName);
				response.bufferEntity();
				
				long endTime = System.currentTimeMillis();
				if (logPerfStat)
					logger.logInfo("EGIS messaging perf stat : " + startTime + "," + endTime + "," + (endTime - startTime));

				if (logRestMsg)
					logger.logInfo("REST Response :\n" + response.readEntity(String.class));

			} catch (ProcessingException ex) {
				ex.printStackTrace();
				Throwable t = ex.getCause();
				if (t instanceof SocketTimeoutException) {
					throw new PaymentException(IErrorCodes.PAYMENT_WS_TIMEOUT, IErrorDesc.PAYMENT_WS_TIMEOUT);
				} else {
					throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, t);
				}
			}
			int responseStatus = response.getStatus();
			logger.logDebug("sendRESTMessage responseStatus [" + responseStatus + "]");
			if (responseStatus != Response.Status.OK.getStatusCode()) {
				if (response.hasEntity()) {
					PaymentFaultResponse fault = response.readEntity(PaymentFaultResponse.class);
					throw faultToPaymentException(fault);
				}
				throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						new Exception("response status not OK: " + responseStatus));
			}
			return response;
		} catch (Exception ex) {
			ex.printStackTrace();
			if (ex instanceof PaymentException exception)
				throw exception;
			else
				throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
		}
	}
	
	/**
	 * Convert PaymentFaultResponse to throwable exception.
	 * <p>
	 *
	 * @param paymentFaultResponse The PaymentFaultResponse
	 * @throws Exception
	 */
	private PaymentException faultToPaymentException(PaymentFaultResponse paymentFaultResponse) throws Exception {
		String exceptionTimestampStr = paymentFaultResponse.getTimestamp();

		Date exceptionTimestamp = null;

		if (exceptionTimestampStr != null) {
			exceptionTimestamp = new SimpleDateFormat(DatetimeUtils.RM_DATE_FORMAT_WITH_SECOND)
					.parse(exceptionTimestampStr);
		}

		String errorCode = paymentFaultResponse.getErrorCode();
		String errorMessage = paymentFaultResponse.getErrorMessage();
		String canRetry = paymentFaultResponse.getCanRetry();
		String actualCause = paymentFaultResponse.getActualCause();

		PaymentException pe = new PaymentException(errorCode, errorMessage, Boolean.valueOf(canRetry),
				new Exception(actualCause), exceptionTimestamp, false);

		return pe;
	}
	
	private <T> String toJSON(Object jaxbObject, Class<T> jaxbClazz) throws Exception {
		try {
			StringWriter sw = new StringWriter();
			OBJECT_MAPPER.writeValue(sw, jaxbObject);
			return sw.toString();
		} catch (Exception ex) {
			throw new Exception("jaxbToJSON: cannot convert jaxb object into JSON", ex);
		}
	}

//	private static <T> String toXML(Object request, Class<T> clazz) throws Exception {
//		JAXBContext jaxbContext = JAXBContext.newInstance(clazz);
//		Marshaller marshaller = jaxbContext.createMarshaller();
//		StringWriter sw = new StringWriter();
//		marshaller.marshal(request, sw);
//		return sw.toString();
//	}

	/**
	 * Convert hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PSDR to
	 * hk.gov.gcis.rm.payment.datastructure.PSDR
	 *
	 * @param psdr hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PSDR
	 * @return psdr hk.gov.gcis.rm.payment.datastructure.PSDR
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.PSDR copyFrom(PSDR psdr) {
		hk.gov.gcis.rm.payment.datastructure.PSDR returnValue = new hk.gov.gcis.rm.payment.datastructure.PSDR();
		returnValue.setTransactionID(psdr.getTransactionID());
		returnValue.setApplicationID(psdr.getApplicationID());
		returnValue.setBranchCode(psdr.getBranchCode());
		returnValue.setApplicationRefID(psdr.getApplicationRefID());
		returnValue.setAttemptNo(psdr.getAttemptNo() != null ? psdr.getAttemptNo().intValue() : 0);
		returnValue.setCurrencyCode(psdr.getCurrencyCode());
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(psdr.getPaymentAmount() != null ? psdr.getPaymentAmount().intValue() : 0));
		returnValue.setLocale(psdr.getLocale());
		returnValue.setPaymentID(psdr.getPaymentID());
		returnValue.setPaymentStatus(psdr.getPaymentStatus());
		returnValue.setSelectedFiCode(psdr.getSelectedFICode());
		returnValue.setSelectedPaymentMethodCode(psdr.getSelectedPaymentMethodCode());
		returnValue.setSelectedChannelType(psdr.getSelectedChannelType());
		returnValue.setSelectedSubType(psdr.getSelectedSubType());
		returnValue.setMerchantID(psdr.getMerchantID());
		returnValue.setBrandName(psdr.getBrandName());
		returnValue.setFiLinkKey(psdr.getFILinkKey());
		returnValue.setFiTraceKey(psdr.getFITraceKey());
		returnValue.setPaymentSummaryHTML(psdr.getPaymentSummaryHTML());
		returnValue.setPaymentSummaryXML(psdr.getPaymentSummaryXML());
		returnValue.setPsdrGenDateTime(psdr.getPSDRGenDateTime());
        returnValue.setCanRetry(psdr.isCanRetry() != null ? psdr.isCanRetry() : false);
		returnValue.setResponseCode(psdr.getResponseCode());
		returnValue.setRejectReason(psdr.getRejectReason());
		return returnValue;
	}

	/**
	 * Convert hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PSDO to
	 * hk.gov.gcis.rm.payment.datastructure.PSDO
	 *
	 * @param psdo hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PSDO
	 * @return psdo hk.gov.gcis.rm.payment.datastructure.PSDO
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.PSDO copyFrom(PSDO psdo) {
		hk.gov.gcis.rm.payment.datastructure.PSDO returnValue = new hk.gov.gcis.rm.payment.datastructure.PSDO();
		returnValue.setTransactionID(psdo.getTransactionID());
		returnValue.setApplicationRefID(psdo.getApplicationRefID());
		returnValue.setApplicationID(psdo.getApplicationID());
		returnValue.setBranchCode(psdo.getBranchCode());
		returnValue.setCurrencyCode(psdo.getCurrencyCode());
		returnValue.setPaymentAmount(Helper
				.getOriginalPaymentAmount(psdo.getPaymentAmount() != null ? psdo.getPaymentAmount().intValue() : 0));
		returnValue.setLocale(new Locale(psdo.getLocale()));
		returnValue.setReturnURL(psdo.getReturnURL());
		returnValue.setIPAddr(psdo.getIPAddr());
		returnValue.setPayOption(psdo.getPayOptionValue());
		returnValue.setTimeToken(psdo.getTimeToken());

		List<String> prefPaymentMethodList = new ArrayList<String>();
		PrefPaymentMethodList objList = psdo.getPrefPaymentMethodList();
		if (objList != null) {
			prefPaymentMethodList.addAll(objList.getPrefPaymentMethod());
		}

		returnValue.setPrefPaymentMethodList(prefPaymentMethodList);
		returnValue.setPSDOGenDateTime(psdo.getPSDOGenDateTime());

		return returnValue;
	}
	
	/**
	 * Convert hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PSDO to
	 * hk.gov.gcis.rm.payment.datastructure.PSDO
	 *
	 * @param fpsOrder hk.gov.gcis.rm.payment.jaxb.common.FPSOrder
	 * @return fpsOrder hk.gov.gcis.rm.payment.datastructure.FPSOrder
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.FPSOrder copyFrom(FPSOrder fpsOrder) {
		hk.gov.gcis.rm.payment.datastructure.FPSOrder returnValue = new hk.gov.gcis.rm.payment.datastructure.FPSOrder();
		returnValue.setTransactionID(fpsOrder.getTransactionID());
		returnValue.setApplicationRefID(fpsOrder.getApplicationRefID());
		returnValue.setApplicationID(fpsOrder.getApplicationID());
		returnValue.setBranchCode(fpsOrder.getBranchCode());
		returnValue.setCurrencyCode(fpsOrder.getCurrencyCode());
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(fpsOrder.getPaymentAmount() != null ? fpsOrder.getPaymentAmount().intValue() : 0));
		returnValue.setLocale(new Locale(fpsOrder.getLocale()));
		returnValue.setIPAddr(fpsOrder.getIPAddr());
		returnValue.setPayOption(fpsOrder.getPayOptionValue());
		returnValue.setFPSOrderGenDateTime(fpsOrder.getFPSOrderGenDateTime());

		return returnValue;
	}
	
	private hk.gov.gcis.rm.payment.datastructure.LDWOrder copyFrom(LDWOrder ldwOrder) {
		hk.gov.gcis.rm.payment.datastructure.LDWOrder returnValue = new hk.gov.gcis.rm.payment.datastructure.LDWOrder();
		returnValue.setTransactionID(ldwOrder.getTransactionID());
		returnValue.setApplicationRefID(ldwOrder.getApplicationRefID());
		returnValue.setApplicationID(ldwOrder.getApplicationID());
		returnValue.setBranchCode(ldwOrder.getBranchCode());
		returnValue.setCurrencyCode(ldwOrder.getCurrencyCode());
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(ldwOrder.getPaymentAmount() != null ? ldwOrder.getPaymentAmount().intValue() : 0));
		returnValue.setLocale(new Locale(ldwOrder.getLocale()));
		returnValue.setIPAddr(ldwOrder.getIPAddr());
		returnValue.setPayOption(ldwOrder.getPayOptionValue());
		returnValue.setLDWOrderGenDateTime(ldwOrder.getLDWOrderGenDateTime());

		return returnValue;
	}

	public SelectionPageInfo getPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
			double paymentAmount, Locale locale) throws PaymentException {
		long startTime = System.currentTimeMillis();
		logger.logDebug("==> getPaymentMethodSelection ");
		SelectionPageInfo returnValue = new SelectionPageInfo();
		try {
			PaymentMethodSelectionRequest request = new PaymentMethodSelectionRequest();

			request.setApplicationID(applicationID);
			request.setBranchCode(branchCode);
			request.setCurrencyCode(currencyCode);
			request.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			request.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			request.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			request.setRequestDateTime(new Date());

			// FIXME: change the activity code
			logger.logPaymentActivity(request.getApplicationID(), request.getBranchCode(), "", "",
					IActivityCodes.PAYMENT_METHOD_SELECTION, PaymentLogger.PAYMENT_METHOD_SELECTION,
					IActivityDesc.PAYMENT_METHOD_SELECTION_SERVER,
					toJSON(request, PaymentMethodSelectionRequest.class));

			PaymentMethodSelectionResponse response = sendRESTMessage(
					PropertyNames.PAYMENT_METHOD_SELECTION_REST_END_POINT_PROPERTY, request,
					PaymentMethodSelectionRequest.class, PaymentMethodSelectionResponse.class);

			returnValue = convert(response);

			// add local msg
			Message[] localMsgs = Helper.getLocalMsg(request.getLocale(), paymentMethodMsgProperties);
			if (localMsgs != null) {
				for (Message msg : localMsgs) {
					returnValue.add(msg);
				}
			}

			logger.logDebug("<== getPaymentMethodSelection ");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo("enquirePaymentMethodAvailStatus() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
		} catch (Exception e) {
			if (e instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						e);
				throw pe;
			}
		}
		return returnValue;

	}

	private SelectionPageInfo convert(PaymentMethodSelectionResponse response) {
		logger.logDebug("==> convert ");
		SelectionPageInfo returnValue = new SelectionPageInfo();
		List<PaymentMethodSelectionResponse.PaymentMethodAvailStatus> statusList = response
				.getPaymentMethodAvailStatus();
		logger.logDebug(" start status ");
		// status
		if (statusList != null) {
			for (PaymentMethodSelectionResponse.PaymentMethodAvailStatus from : statusList) {
				SelectionEntry to = new SelectionEntry();
				to.setActiveInd(from.getActiveInd());
				try {
					if (from.getSubType() != null) {
						to.setSubType(ISubType.parseString(from.getSubType()));
					}
				} catch (IllegalArgumentException e) {
				}
				try {
					if (from.getChannelType() != null) {
						to.setChannelType(IChannelType.parseString(from.getChannelType()));
					}
				} catch (IllegalArgumentException e) {
				}
				to.setSupportedCardList(from.getSupportedCardList());
				to.setDownEndDt(from.getDownEndDt());
				to.setFiCode(from.getFICode());
				to.setPaymentMethodCode(from.getPaymentMethodCode());
				to.setPayOption(from.getPayOptionValue());
				to.setStatusUpdateDateTime(from.getStatusUpdateDateTime());
				returnValue.add(to);
			}
		}
		logger.logDebug(" start message ");
		// message
		List<PointsToNote> noteList = response.getPointsToNote();
		if (noteList != null) {
			for (PointsToNote from : noteList) {
				Message to = new Message();
				logger.logDebug(" message type ");
				// message type
				if (from.getType() == null) {
					to.setMessageType(Type.INFO);
				} else if (from.getType().equalsIgnoreCase("error")) {
					to.setMessageType(Type.ERROR);
				} else if (from.getType().equalsIgnoreCase("warn")) {
					to.setMessageType(Type.WARN);
				} else if (from.getType().equalsIgnoreCase("info")) {
					to.setMessageType(Type.INFO);
				} else {
					to.setMessageType(Type.INFO);
				}

				logger.logDebug("  message content");
				// message content
				to.setMessageContent(from.getMessageContent());
				to.setOrder(from.getOrder() != null ? from.getOrder().longValue() : 0L);

				logger.logDebug(" condition ");
				// condition
				PaymentMethodSelectionResponse.PointsToNote.Condition fromCondition = from.getCondition();
				if (fromCondition != null) {
					hk.gov.gcis.rm.payment.datastructure.payselect.Condition toCondition;
					String testValue = fromCondition.getType();
					if (testValue == null || testValue.equalsIgnoreCase("and")) {
						toCondition = new hk.gov.gcis.rm.payment.datastructure.payselect.Condition(
								Condition.Type.AND);
					} else {
						toCondition = new hk.gov.gcis.rm.payment.datastructure.payselect.Condition(
								Condition.Type.OR);
					}
					// fi code
					testValue = fromCondition.getFICode();
					if (testValue != null && testValue.trim().length() > 0) {
						toCondition.addCondition(Field.FI_CODE, testValue.trim());
					}
					// payment method code
					testValue = fromCondition.getPaymentMethodCode();
					if (testValue != null && testValue.trim().length() > 0) {
						toCondition.addCondition(Field.PAYMENT_METHOD_CODE, testValue.trim());
					}

					// channel type
					testValue = fromCondition.getChannelType();
					if (testValue != null && testValue.trim().length() > 0) {
						toCondition.addCondition(Field.CHANNEL_TYPE, testValue.trim());
					}
					to.setCondition(toCondition);

					// sub type
					testValue = fromCondition.getSubType();
					if (testValue != null && testValue.trim().length() > 0) {
						toCondition.addCondition(Field.SUB_TYPE, testValue.trim());
					}
					to.setCondition(toCondition);

				}

				returnValue.add(to);
			}
		}
		logger.logDebug("<== convert ");

		return returnValue;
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
	 * @return void result need to VoidResultInfo contains result code and reason
	 * @throws PaymentException Occurs when send void request cannot be sent to EGIS
	 *                          Payment Server.
	 */
	public VoidResultInfo voidPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {
		logger.logDebug("Call voidPaymentRequest [" + applicationID + "] [" + branchCode + "] [" + paymentID + "]");
		long startTime = System.currentTimeMillis();
		Response response = null;
		try {
			VoidPaymentRequest request = new VoidPaymentRequest();
			request.setApplicationID(applicationID);
			request.setBranchCode(branchCode);
			request.setPaymentID(paymentID);
			request.setIPAddr(InetAddress.getLocalHost().getHostAddress()); // localhost IP address for IP address
																			// checking
			response = sendRESTMessage(PropertyNames.VOID_PAYMENT_REST_END_POINT_PROPERTY, request, VoidPaymentRequest.class);

			String encodedJWT = response.readEntity(String.class);

			// Verify Void response signature
			boolean signatureOK = verifyVoid(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED);

			VoidPaymentResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(getClaimsFromJWT(encodedJWT)), VoidPaymentResponse.class);

			VoidResultInfo result = new VoidResultInfo(responseEntity.getResultCode(), responseEntity.getReason());

			logger.logDebug("Call voidPaymentRequest [" + result + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(paymentID + " - voidPaymentRequest() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return result;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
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
	 * @return cancel result need to CancelResultInfo contains result code and reason 
	 * @throws PaymentException Occurs when send cancel request cannot be sent to EGIS
	 *                          Payment Server.
	 */
	public CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {
		logger.logDebug("Call cancelPaymentRequest [" + applicationID + "] [" + branchCode + "] [" + paymentID + "]");
		long startTime = System.currentTimeMillis();
		Response response = null;
		try {
			CancelPaymentRequest request = new CancelPaymentRequest();
			request.setApplicationID(applicationID);
			request.setBranchCode(branchCode);
			request.setPaymentID(paymentID);
			
			response = sendRESTMessage(PropertyNames.CANCEL_PAYMENT_REST_END_POINT_PROPERTY, request, CancelPaymentRequest.class);

			String encodedJWT = response.readEntity(String.class);
			
			Claims claims = getClaimsFromJWT(encodedJWT);

			CancelPaymentResponse responseEntity = RestfulUtils
					.jsonToJaxbObj(getContentFromClaims(claims), CancelPaymentResponse.class);
			
			PSDR psdr = responseEntity.getPSDR();
			
			logger.logPaymentActivity(psdr.getApplicationID(),
					psdr.getBranchCode(),
					psdr.getTransactionID(),
					psdr.getApplicationRefID(),
			        IActivityCodes.CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM,
			        PaymentLogger.CANCEL_PAYMENT,
			        IActivityDesc.CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM,
			        encodedJWT
			);

			// Verify Cancel response signature
			boolean signatureOK = verifyCancel(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED);
			
			CancelResultInfo result = new CancelResultInfo(responseEntity.getResultCode(), responseEntity.getReason());
			
			if (responseEntity.getPSDR() != null) {
				// Return PSDRStatusInfo
				//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				//Document doc = dbf.newDocumentBuilder().newDocument();
				//JAXBContext context = JAXBContext.newInstance(CancelPaymentResponse.class);
				//context.createMarshaller().marshal(responseEntity, doc);
				//String rawUnsignedPSDR = XmlUtils.DOMtoString(doc);
				String rawUnsignedPSDR = toRawXmlStr(responseEntity, CancelPaymentResponse.class);
				Date psdrSignGenDateTime = getSignatureDateFromClaims(claims);
	
				PSDRStatusInfo psdrStatusInfo = new PSDRStatusInfo(copyFrom(responseEntity.getPSDR()), rawUnsignedPSDR, encodedJWT,
						psdrSignGenDateTime);
			
				result.setPsdrStatusInfo(psdrStatusInfo);
			}

			logger.logDebug("Call cancelPaymentRequest [" + result + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(paymentID + " - cancelPaymentRequest() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return result;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if(response!=null) try {response.close();} catch(Exception e) {}
		}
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

		Response response = null;
		try {
			logger.logDebug("Call submitFPSOrderRequest with selected fi" + "[" + transactionID + "]" + "["
					+ applicationID + "]" + "[" + branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode
					+ "]" + "[" + paymentAmount + "]" + "[" + locale + "]" + "[" + payOptionValue + "]" + "-- BEGIN");

			long startTime = System.currentTimeMillis();

			FPSOrder fpsOrder = new FPSOrder();
			fpsOrder.setTransactionID(transactionID);
			fpsOrder.setApplicationID(applicationID);
			fpsOrder.setBranchCode(branchCode);
			fpsOrder.setApplicationRefID(applicationRefID);
			fpsOrder.setCurrencyCode(currencyCode);
			fpsOrder.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			fpsOrder.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			fpsOrder.setPayOptionValue(payOptionValue);
			fpsOrder.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			fpsOrder.setFPSOrderGenDateTime(new Date());
			fpsOrder.setNotificationID(new BigInteger(runtimeProperties.getProperty(FPS_NOTIFICATION_ID, "1")));

			// Validate FPSOrder
			PaymentValidator.checkFPSOrderDataFormat(fpsOrder);

			// Create fps order request
			SendFPSOrderRequest sendFPSOrderRequest = new SendFPSOrderRequest();
			sendFPSOrderRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendFPSOrderRequest.setFPSOrder(fpsOrder);

			logger.logPaymentActivity(fpsOrder.getApplicationID(), fpsOrder.getBranchCode(), fpsOrder.getTransactionID(),
					fpsOrder.getApplicationRefID(), IActivityCodes.FPS_ORDER_READY_PORTAL_SYSTEM, PaymentLogger.FPS_PAYMENT,
					IActivityCodes.FPS_ORDER_READY_PORTAL_SYSTEM,
					toJSON(sendFPSOrderRequest, SendFPSOrderRequest.class));

			response = sendRESTMessage(PropertyNames.SUBMIT_FPS_ORDER_REST_END_POINT_PROPERTY,
					sendFPSOrderRequest, SendDigitalOrderRequest.class);

			String encodedJWT = response.readEntity(String.class);
			
			logger.logPaymentActivity(fpsOrder.getApplicationID(), fpsOrder.getBranchCode(),
					fpsOrder.getTransactionID(), fpsOrder.getApplicationRefID(),
					IActivityCodes.FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, PaymentLogger.FPS_PAYMENT,
					IActivityDesc.FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, encodedJWT);

			// Verify FPSOR signature
			boolean signatureOK = verifyFPSOR(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED);

			Claims claims = getClaimsFromJWT(encodedJWT);

			SendFPSOrderResponse sendFPSOrderResponse = RestfulUtils.jsonToJaxbObj(getContentFromClaims(claims),
					SendFPSOrderResponse.class);

			FPSOrderResponse returnValue = new FPSOrderResponse();
			
			Date psdoSignGenDateTime = getSignatureDateFromClaims(claims);

			returnValue.setFPSOrderResponseSignature(encodedJWT);
			returnValue.setFPSOrderResponseSignGenDateTime(psdoSignGenDateTime);
			
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(SendFPSOrderResponse.class);
			//context.createMarshaller().marshal(sendFPSOrderResponse, doc);
			//String rawUnsignedPSDO = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDO = toRawXmlStr(sendFPSOrderResponse, SendFPSOrderResponse.class);
			returnValue.setRawUnsignedFPSOrderResponse(rawUnsignedPSDO);
			
			FPSOrder responseFPSOrder = sendFPSOrderResponse.getFPSOrder();
			returnValue.setFPSOrder(this.copyFrom(responseFPSOrder));
			
			String responsePaymentID = sendFPSOrderResponse.getPaymentID();
			String responsePaymentStatus = sendFPSOrderResponse.getPaymentStatus();
			PSDR responsePSDR = sendFPSOrderResponse.getPSDR();
			if (responsePSDR != null) {
				returnValue.setPsdr(this.copyFrom(responsePSDR));
			}
			
			logger.logDebug("submitFPSOrderRequest Response (paymentID, status) = [" + responsePaymentID + ","
					+ responsePaymentStatus + "] -- END");
			
			returnValue.setPaymentId(sendFPSOrderResponse.getPaymentID());
			returnValue.setPaymentStatus(sendFPSOrderResponse.getPaymentStatus());
			returnValue.setFPSMerchantTimeoutDateTime(sendFPSOrderResponse.getFPSMerchantTimeoutDateTime());
			returnValue.setFPSQRCode(sendFPSOrderResponse.getFPSQRCode());
			returnValue.setPaymentToken(sendFPSOrderResponse.getPaymentToken());

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - submitFPSOrderRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return returnValue;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if (response != null)
				try {
					response.close();
				} catch (Exception e) {
				}
		}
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
		return submitLDWOrderRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, null);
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

		Response response = null;
		try {
			logger.logDebug("Call submitLDWOrderRequest with selected fi" + "[" + transactionID + "]" + "["
					+ applicationID + "]" + "[" + branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode
					+ "]" + "[" + paymentAmount + "]" + "[" + locale + "]" + "[" + payOptionValue + "]" + "[" + customParam + "]" + "-- BEGIN");

			long startTime = System.currentTimeMillis();

			LDWOrder ldwOrder = new LDWOrder();
			ldwOrder.setTransactionID(transactionID);
			ldwOrder.setApplicationID(applicationID);
			ldwOrder.setBranchCode(branchCode);
			ldwOrder.setApplicationRefID(applicationRefID);
			ldwOrder.setCurrencyCode(currencyCode);
			ldwOrder.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			ldwOrder.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			ldwOrder.setPayOptionValue(payOptionValue);
			ldwOrder.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			ldwOrder.setLDWOrderGenDateTime(new Date());
			ldwOrder.setNotificationID(new BigInteger(runtimeProperties.getProperty(LDW_NOTIFICATION_ID, "1")));
			if (payOptionValue.endsWith(ISubType.WECHATPAY_WEB2APP.getFriendlyName())) {
				ldwOrder.setUserIP(customParam);
			}
			if (payOptionValue.endsWith(ISubType.UNIONPAY_WEB2APP.getFriendlyName())) {
				ldwOrder.setCallbackURL(customParam);
			}

			// Validate LDWOrder
			PaymentValidator.checkLDWOrderDataFormat(ldwOrder);

			// Create ldw order request
			SendLDWOrderRequest sendLDWOrderRequest = new SendLDWOrderRequest();
			sendLDWOrderRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendLDWOrderRequest.setLDWOrder(ldwOrder);

			logger.logPaymentActivity(ldwOrder.getApplicationID(), ldwOrder.getBranchCode(), ldwOrder.getTransactionID(),
					ldwOrder.getApplicationRefID(), IActivityCodes.LDW_ORDER_READY_PORTAL_SYSTEM, PaymentLogger.LDW_PAYMENT,
					IActivityCodes.LDW_ORDER_READY_PORTAL_SYSTEM,
					toJSON(sendLDWOrderRequest, SendLDWOrderRequest.class));

			response = sendRESTMessage(PropertyNames.SUBMIT_LDW_ORDER_REST_END_POINT_PROPERTY,
					sendLDWOrderRequest, SendDigitalOrderRequest.class);

			String encodedJWT = response.readEntity(String.class);
			
			logger.logPaymentActivity(ldwOrder.getApplicationID(), ldwOrder.getBranchCode(),
					ldwOrder.getTransactionID(), ldwOrder.getApplicationRefID(),
					IActivityCodes.LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, PaymentLogger.LDW_PAYMENT,
					IActivityDesc.LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, encodedJWT);

			// Verify LDWOR signature
			boolean signatureOK = verifyLDWOR(encodedJWT);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED);

			Claims claims = getClaimsFromJWT(encodedJWT);

			SendLDWOrderResponse sendLDWOrderResponse = RestfulUtils.jsonToJaxbObj(getContentFromClaims(claims),
					SendLDWOrderResponse.class);

			LDWOrderResponse returnValue = new LDWOrderResponse();
			
			Date psdoSignGenDateTime = getSignatureDateFromClaims(claims);

			returnValue.setLDWOrderResponseSignature(encodedJWT);
			returnValue.setLDWOrderResponseSignGenDateTime(psdoSignGenDateTime);
			
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(SendLDWOrderResponse.class);
			//context.createMarshaller().marshal(sendLDWOrderResponse, doc);
			//String rawUnsignedPSDO = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDO = toRawXmlStr(sendLDWOrderResponse, SendLDWOrderResponse.class);
			returnValue.setRawUnsignedLDWOrderResponse(rawUnsignedPSDO);
			
			LDWOrder responseLDWOrder = sendLDWOrderResponse.getLDWOrder();
			returnValue.setLDWOrder(this.copyFrom(responseLDWOrder));
			
			String responsePaymentID = sendLDWOrderResponse.getPaymentID();
			String responsePaymentStatus = sendLDWOrderResponse.getPaymentStatus();
			PSDR responsePSDR = sendLDWOrderResponse.getPSDR();
			if (responsePSDR != null) {
				returnValue.setPsdr(this.copyFrom(responsePSDR));
			}
			
			logger.logDebug("submitLDWOrderRequest Response (paymentID, status) = [" + responsePaymentID + ","
					+ responsePaymentStatus + "] -- END");
			
			returnValue.setPaymentId(sendLDWOrderResponse.getPaymentID());
			returnValue.setPaymentStatus(sendLDWOrderResponse.getPaymentStatus());
			returnValue.setLDWMerchantTimeoutDateTime(sendLDWOrderResponse.getLDWMerchantTimeoutDateTime());
			returnValue.setLDWPaymentData(sendLDWOrderResponse.getLDWPaymentData());
			returnValue.setPaymentToken(sendLDWOrderResponse.getPaymentToken());

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(transactionID + " - submitLDWOrderRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return returnValue;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if (response != null)
				try {
					response.close();
				} catch (Exception e) {
				}
		}
	}
	
	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return Payment Notification Request in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public PSDRStatusInfo processPaymentNotificationRequest(Object requestMessage)
			throws PaymentException {

		String rawRequestMessage = (String)requestMessage;
		Response response = null;
		try {
			logger.logDebug("Call processPaymentNotificationRequest with requestMessage[" + rawRequestMessage + "]" + "-- BEGIN");

			long startTime = System.currentTimeMillis();
			
			Claims claims = getClaimsFromJWT(rawRequestMessage);

			PaymentNotificationRequest paymentNotificationRequest = RestfulUtils.jsonToJaxbObj(getContentFromClaims(claims),
					PaymentNotificationRequest.class);
			
			PSDR psdr = paymentNotificationRequest.getPSDR();
			
			logger.logPaymentActivity(psdr.getApplicationID(), psdr.getBranchCode(), psdr.getTransactionID(),
					psdr.getApplicationRefID(), IActivityCodes.FPS_PSDR_SIG_RECEIVED_PORTAL_SYSTEM, PaymentLogger.FPS_PAYMENT,
					IActivityCodes.FPS_PSDR_SIG_RECEIVED_PORTAL_SYSTEM,
					toJSON(paymentNotificationRequest, PaymentNotificationRequest.class));
			
			// Verify FPSPSDR signature
			boolean signatureOK = verifyNotiPSDR(rawRequestMessage);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED);
			
			//TODO process request
			//if error :
			//paymentNotificationResponse.setResultCode(IPayNotificationCodes.INVALID_MESG);
			
			PaymentNotificationResponse paymentNotificationResponse = new PaymentNotificationResponse();
			paymentNotificationResponse.setResultCode(IPayNotificationCodes.MESG_RECEIVED);
			
			// Return PSDRStatusInfo
			//DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			//Document doc = dbf.newDocumentBuilder().newDocument();
			//JAXBContext context = JAXBContext.newInstance(PaymentNotificationRequest.class);
			//context.createMarshaller().marshal(paymentNotificationRequest, doc);
			//String rawUnsignedPSDR = XmlUtils.DOMtoString(doc);
			String rawUnsignedPSDR = toRawXmlStr(paymentNotificationRequest, PaymentNotificationRequest.class);
			Date psdrSignGenDateTime = getSignatureDateFromClaims(claims);

			PSDRStatusInfo psdrStatusInfo = new PSDRStatusInfo(copyFrom(psdr), rawUnsignedPSDR, rawRequestMessage,
					psdrSignGenDateTime);

			logger.logDebug("Call processPaymentNotificationRequest [" + psdrStatusInfo + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(psdr.getTransactionID() + " - processPaymentNotificationRequest() perf stat : " + startTime + "," + endTime
						+ "," + (endTime - startTime));
			}
			return psdrStatusInfo;

		} catch (Exception ex) {
			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		} finally {
			if (response != null)
				try {
					response.close();
				} catch (Exception e) {
				}
		}
	}
	
	/**
	 * Retrieve FPS QR Code
	 * @param fpsOrderResponseString Signed FPS Order Response
	 * @return FPS QR Code
	 * @throws Exception
	 */
	public String retrieveFPSQRCode(String fpsOrderResponseString) throws Exception {
		logger.logDebug("Call retrieveFPSQRCode " + "[" + fpsOrderResponseString + "] -- BEGIN");
		logger.logPaymentActivity("", "", "", "", IActivityCodes.FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM,
				PaymentLogger.FPS_PAYMENT, IActivityDesc.FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM, fpsOrderResponseString);

		SendFPSOrderResponse sendFPSOrderResponse;
		try {
			Claims claims = getClaimsFromJWT(fpsOrderResponseString);
			sendFPSOrderResponse = RestfulUtils.jsonToJaxbObj(getContentFromClaims(claims),
					SendFPSOrderResponse.class);
		} catch (MalformedJwtException ex) {
			throw new PaymentException(IErrorCodes.INVALID_FPSDO_XML_FORMAT, IErrorDesc.INVALID_FPSDO_XML_FORMAT, ex);
		} catch (Exception ex) {
			// For other exception, treat it as system exception
			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
			throw pe;
		}
		logger.logDebug("Call retrieveFPSQRCode " + "[" + fpsOrderResponseString + "] -- END");
		return sendFPSOrderResponse.getFPSQRCode();
	}
	
	/**
	 * Verify WS request or response.
	 *
	 * @param signedContent Signed request or response to be verified
	 * @param signatureID    Signature ID
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature verification
	 */
	public boolean verifySignature(Object signedContent, String signatureID) throws Exception {
		return verifyJWS((String)signedContent, signatureID);
	}
	
	/**
	 * Verify a JWS.
	 * @param jws The JWS to be verified
	 * @param signatureID   A string to identify which signature ID is to be verified.
	 *                      Multiple signatures can exist in a single XML document, the signatureID
	 *                      identifies which signature block is to be verified.
	 *                      If null value is given, all signatures within the XML will be verified.
	 *
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature verification
	 */
	public boolean verifyJWS(String jws, String signatureID) throws Exception {
		return true;
	}
	
	/**
	 * Get string content of a WS response object.
	 *
	 * @param object WS response object
	 * @return String string content is returned
	 * @throws Exception Occurs when retrieving the content
	 */
	public String getContent(Object object) throws Exception {
		return (String) object;
	}
	
	/**
	 * Get the claims from JWT
	 * @param encodedJWT encoded JWT
	 * @return
	 */
	private Claims getClaimsFromJWT(String encodedJWT) throws JsonProcessingException, CertificateException {
        return Jwts.claims().add(JwtUtil.decodePayload(encodedJWT)).build();
	}
	
	/**
	 * Get the content from claims
	 * @param claims claims
	 * @return content
	 */
	private String getContentFromClaims(Claims immutableClaims) throws Exception{
        logger.logDebug("calling new JJWT APIs");
        Map<String, Object> mutableClaims = new HashMap<>(immutableClaims);
        
		Object iat = mutableClaims.remove("iat");
		String content = (String) mutableClaims.get("content");
		if (content == null) {
			content = OBJECT_MAPPER.writeValueAsString(mutableClaims); 
		}

		return content;
	}
	
	/**
	 * Get the signature date from claims
	 * @param claims claims
	 * @return signature date
	 */
	private Date getSignatureDateFromClaims(Claims claims) {
		Date issuedAt = claims.getIssuedAt();
		logger.logDebug("getSignatureDateFromClaims issuedAt:[" + issuedAt + "]");
		return issuedAt;
	}

	/**
	 * Get WS type.
	 *
	 * @return String WS type is returned
	 */
	public String getWSType() {
		return WEBSERVICE_TYPE_REST;
	}
	
	private String toRawXmlStr(Object obj, Class cls) throws Exception {
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		Document doc = dbf.newDocumentBuilder().newDocument();
		JAXBContext context = JAXBContext.newInstance(cls);
		context.createMarshaller().marshal(obj, doc);
		return XmlUtils.DOMtoString(doc);
	}

	private class RestfulClient extends RestfulClientBase {

		public RestfulClient(Properties prop) {
			super(prop);
		}
	}
}
