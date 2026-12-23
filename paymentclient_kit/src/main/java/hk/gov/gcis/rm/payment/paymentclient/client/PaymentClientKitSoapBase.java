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

import java.io.StringWriter;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.SimpleXPathUtils;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import javax.xml.transform.TransformerException;

import org.apache.xml.security.utils.Constants;
//import org.apache.xpath.XPathAPI;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

//import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.BackgroundRecoveryPaymentAuthRequest;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.BackgroundRecoveryPaymentAuthResponse;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.BackgroundRecoveryRequest;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.BackgroundRecoveryResponse;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.OutstandingPaymentAuthTxn;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.OutstandingPaymentTxn;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.PSDRSign;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.PSDRStatus;
//import hk.gov.gcis.rm.payment.castor.backgroundrecovery.PaymentAuthStatus;
//import hk.gov.gcis.rm.payment.castor.common.FPSOrder;
//import hk.gov.gcis.rm.payment.castor.common.LDWOrder;
//import hk.gov.gcis.rm.payment.castor.common.PSDO;
//import hk.gov.gcis.rm.payment.castor.common.PSDR;
//import hk.gov.gcis.rm.payment.castor.common.PaymentAuthOrder;
//import hk.gov.gcis.rm.payment.castor.common.PrefPaymentMethodList;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.ReceiveDigitalReceiptRequest;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.ReceiveDigitalReceiptResponse;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendDigitalOrderRequest;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendDigitalOrderResponse;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendFPSOrderRequest;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendFPSOrderResponse;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendLDWOrderRequest;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendLDWOrderResponse;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendPaymentAuthRequest;
//import hk.gov.gcis.rm.payment.castor.onlinepayment.SendPaymentAuthResponse;
//import hk.gov.gcis.rm.payment.castor.paymentconfigenquiry.AvailPaymentMethod;
//import hk.gov.gcis.rm.payment.castor.paymentconfigenquiry.PaymentConfigEnquiryRequest;
//import hk.gov.gcis.rm.payment.castor.paymentconfigenquiry.PaymentConfigEnquiryResponse;
//import hk.gov.gcis.rm.payment.castor.paymentconfigenquiry.PaymentMethodAvailStatus;
//import hk.gov.gcis.rm.payment.castor.paymentmanagement.CancelPaymentRequest;
//import hk.gov.gcis.rm.payment.castor.paymentmanagement.CancelPaymentResponse;
//import hk.gov.gcis.rm.payment.castor.paymentmanagement.VoidPaymentRequest;
//import hk.gov.gcis.rm.payment.castor.paymentmanagement.VoidPaymentResponse;
//import hk.gov.gcis.rm.payment.castor.paymentmethodselection.PaymentMethodSelectionRequest;
//import hk.gov.gcis.rm.payment.castor.paymentmethodselection.PaymentMethodSelectionResponse;
//import hk.gov.gcis.rm.payment.castor.paymentmethodselection.PointsToNote;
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
import hk.gov.gcis.rm.payment.jaxb.cancelpayment.CancelPaymentRequest;
import hk.gov.gcis.rm.payment.jaxb.cancelpayment.CancelPaymentResponse;
import hk.gov.gcis.rm.payment.jaxb.common.FPSOrder;
import hk.gov.gcis.rm.payment.jaxb.common.LDWOrder;
import hk.gov.gcis.rm.payment.jaxb.common.PSDO;
import hk.gov.gcis.rm.payment.jaxb.common.PSDO.PrefPaymentMethodList;
import hk.gov.gcis.rm.payment.jaxb.common.PSDR;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryRequest.AvailPaymentMethod;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentconfigenquiry.PaymentConfigEnquiryResponse.PaymentMethodAvailStatus;
import hk.gov.gcis.rm.payment.jaxb.paymentmanagement.VoidPaymentRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentmanagement.VoidPaymentResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse;
import hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse.PointsToNote;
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
import hk.gov.gcis.rm.payment.types.IPaymentQueryString;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.rm.payment.utils.PaymentSoapUtils;
import hk.gov.gcis.rm.payment.utils.PaymentValidator;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import hk.gov.gcis.ss.messaging.client.MessagingClient;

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

public abstract class PaymentClientKitSoapBase implements IPaymentClientKit {

	/**
	 * PamentLogger object
	 */
	protected static PaymentLogger logger = PaymentLogger.getLogger(PaymentClientKitSoapBase.class);

	/**
	 * Runtime properties
	 */
	protected Properties runtimeProperties;

	/**
	 * Version number of this payment client kit
	 */
	protected static final String PAYMENT_CLIENT_KIT_VERSION = "1.0";

	/**
	 * Socket time out exception class name.
	 */
	protected static final String SOCKET_TIMEOUT_EXCEPTION = "java.net.SocketTimeoutException";

	/**
	 * Signature property timestamp prefix.
	 */
	protected static final String SIGNATURE_PROPERTY_TIMESTAMP_PREFIX = "timestamp_";

	/**
	 * PSDO signature identifier constants
	 */
	public static final String PSDO_SIGNATURE_ID = "PSDOSignatureID";

	/**
	 * PSDR signature identifier constants.
	 */
	public static final String PSDR_SIGNATURE_ID = "PSDRSignatureID";

	/**
	 * FPSOR signature identifier constants.
	 */
	public static final String FPSOR_SIGNATURE_ID = "FPSORSignatureID";

	/**
	 * LDWOR signature identifier constants.
	 */
	public static final String LDWOR_SIGNATURE_ID = "LDWORSignatureID";

	/**
	 * Cancel response signature identifier constants
	 */
	public static final String CANCEL_SIGNATURE_ID = "CANCELSignatureID";

	/**
	 * Payment method selection message file key
	 */
	public static final String PAYMENT_METHOD_SELECTION_MSG_FILE_KEY = "PAYMENT_METHOD_SELECTION_MSG_FILE";

	/**
	 * FPS Notification ID key
	 */
	public static final String FPS_NOTIFICATION_ID = "FPS_NOTIFICATION_ID";

	/**
	 * LDW Notification ID key
	 */
	public static final String LDW_NOTIFICATION_ID = "LDW_NOTIFICATION_ID";

	/**
	 * Log soap message indicator.
	 */
	protected boolean logSoapMsg = false;

	/**
	 * Log performance statistics indicator.
	 */
	protected boolean logPerfStat = false;

	/**
	 * Retry on exception indicator.
	 */
	protected boolean retryOnExceptionFlag = false;

	/**
	 * Proximity configuration file path.
	 */
	protected String proximityConfigFile = null;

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
			logSoapMsg = Boolean.getBoolean(runtimeProperties.getProperty(PropertyNames.LOG_SOAP_MSG_PROPERTY, "false"));

			// Added to enable messaging client to support multiple endpoints - BEGIN
			retryOnExceptionFlag = "Y"
					.equalsIgnoreCase(runtimeProperties.getProperty(
							hk.gov.gcis.ss.common.client.PropertyNames.RETRY_ON_EXCEPTION_FLAG_PROPERTY, "N"))
					|| "true".equalsIgnoreCase(runtimeProperties.getProperty(
							hk.gov.gcis.ss.common.client.PropertyNames.RETRY_ON_EXCEPTION_FLAG_PROPERTY, "false"));
			proximityConfigFile = runtimeProperties.getProperty(
					hk.gov.gcis.ss.common.client.PropertyNames.PROXIMITY_CONFIG_FILE_PROPERTY,
					hk.gov.gcis.ss.common.client.ClientBase.DEFAULT_PROXIMITY_CONFIG_FILE);
			// Added to enable messaging client to support multiple endpoints - END

			String paymentMethodSelectionMsgFilePath = runtimeProperties
					.getProperty(PAYMENT_METHOD_SELECTION_MSG_FILE_KEY);
			paymentMethodMsgProperties = PropertiesUtils.loadPropertiesFile(paymentMethodSelectionMsgFilePath);

		} catch (Exception ex) {
			PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM,
					IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM, ex);
			throw pe;
		}
	}

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken) throws PaymentException {
		return submitPaymentAuthRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode,
				paymentAmount, locale, payOptionValue, walletPaymentToken, "" + new Date().getTime());
	}

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken, String timeToken) throws PaymentException {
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
			//pao.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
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

			// Data Marshalling
			// Document requestDocument = XmlUtils.createDomDocument();
			// CastorUtils.marshal(sendPaymentAuthRequest, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(sendPaymentAuthRequest, SendPaymentAuthRequest.class);

			// Log payment activity
			String digitalOrderXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity(pao.getApplicationID(), pao.getBranchCode(), pao.getTransactionID(),
					pao.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM, digitalOrderXML);

			String submitPaymentAuthRequestSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, submitPaymentAuthRequestSoapAction,
					PropertyNames.SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_END_POINT_PROPERTY);

			returnValue.setResponseXml(XmlUtils.DOMtoString(responseDocument));

			// Unmarshal PSDO
			SendPaymentAuthResponse sendPaymentAuthResponse = unmarshalPAOResponse(responseDocument);

			// Verify PAO response signature
			boolean signatureOK = verifyPAR(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED);

			// Return PSDO, payment ID, payment status, PSDR if processor handled
			PSDO responsePSDO = sendPaymentAuthResponse.getPSDO();
			returnValue.setPsdo(this.copyFrom(responsePSDO));

			String responsePaymentID = sendPaymentAuthResponse.getPaymentID();
			String responsePaymentStataus = sendPaymentAuthResponse.getPaymentStatus();
			PSDR responsePSDR = sendPaymentAuthResponse.getPSDR();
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

			returnValue.setPaymentId(sendPaymentAuthResponse.getPaymentID());
			returnValue.setPaymentStatus(sendPaymentAuthResponse.getPaymentStatus());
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
		}
	}

	private SendPaymentAuthResponse unmarshalPAOResponse(Document signedDocument) throws PaymentException {
		try {
			// Raw document
			logger.logInfo("unmarshalPAOResponse signedDocument :\n" + XmlUtils.DOMtoString(signedDocument));
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);
			return SoapUtils.documentToJaxb(signedDocument, SendPaymentAuthResponse.class);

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
			//psdo.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
			psdo.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			psdo.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			psdo.setReturnURL(returnURL);
			psdo.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			if (prefPaymentMethodList != null) {
				//hk.gov.gcis.rm.payment.castor.common.PrefPaymentMethodList prefPaymentMethods = new hk.gov.gcis.rm.payment.castor.common.PrefPaymentMethodList();
				//prefPaymentMethods.setPrefPaymentMethod(prefPaymentMethodList.toArray(new String[0]));
				//psdo.setPrefPaymentMethodList(prefPaymentMethods);
				PrefPaymentMethodList prefPaymentMethods = new PrefPaymentMethodList();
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

			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(sendDigitalOrderRequest, SendDigitalOrderRequest.class);

			// Log payment activity
			// String digitalOrderXML = XMLUtils.DocumentToString(requestDocument);
			String digitalOrderXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(), psdo.getTransactionID(),
					psdo.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM, digitalOrderXML);

			String submitPaymentRequestSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.SUBMIT_PAYMENT_REQUEST_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, submitPaymentRequestSoapAction,
					PropertyNames.SUBMIT_PAYMENT_REQUEST_SOAP_END_POINT_PROPERTY);

			// Unmarshal PSDO
			SendDigitalOrderResponse sendDigitalOrderResponse = unmarshalPSDO(responseDocument);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDO(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED);

			// Return PSDOStatusInfo
			// String psdoSignature = XMLUtils.DocumentToString(responseDocument);
			// StringWriter responseWriter = new StringWriter();
			// CastorUtils.marshal(sendDigitalOrderResponse, responseWriter);
			// String rawUnsignedPSDO = responseWriter.toString();
			String rawUnsignedPSDO = SoapUtils.jaxbToXml(sendDigitalOrderResponse, SendDigitalOrderResponse.class);

			String psdoSignature = XmlUtils.DOMtoString(responseDocument);
			Date psdoSignGenDateTime = getSignatureDate(responseDocument, PSDO_SIGNATURE_ID);

			String paymentID = sendDigitalOrderResponse.getPaymentID();
			String paymentToken = sendDigitalOrderResponse.getPaymentToken();
			//String[] availPaymentMethod = sendDigitalOrderResponse.getAvailPaymentMethodList().getAvailPaymentMethod();
			List<String> availPaymentMethod = sendDigitalOrderResponse.getAvailPaymentMethodList().getAvailPaymentMethod();
			List<String> availPaymentMethodList = new ArrayList<String>();
			//for (int i = 0; i < availPaymentMethod.length; i++) {
			//	availPaymentMethodList.add(availPaymentMethod[i]);
			//}
			if (availPaymentMethod != null && !availPaymentMethod.isEmpty()) {
				availPaymentMethodList.addAll(availPaymentMethod);
			}
			String paymentServerRedirectURL = sendDigitalOrderResponse.getPaymentServerRedirectURL();
			//String[] prefPaymentServerSiteID = sendDigitalOrderResponse.getPrefPaymentServerSiteIDList()
			//		.getPrefPaymentServerSiteID();
			List<String> prefPaymentServerSiteID = sendDigitalOrderResponse.getPrefPaymentServerSiteIDList().getPrefPaymentServerSiteID();
			List<String> prefPaymentServerSiteIDList = new ArrayList<String>();

			// for (int i=0; i<prefPaymentServerSiteID.length; i++)
			// prefPaymentServerSiteIDList.add(prefPaymentServerSiteID[i]);
			if (prefPaymentServerSiteID != null) {
				for (String id : prefPaymentServerSiteID) {
					prefPaymentServerSiteIDList.add(id);
				}
			}

			PSDOStatusInfo psdoStatusInfo = new PSDOStatusInfo(copyFrom(sendDigitalOrderResponse.getPSDO()),
					rawUnsignedPSDO, psdoSignature, psdoSignGenDateTime, paymentID, paymentToken,
					availPaymentMethodList, paymentServerRedirectURL, prefPaymentServerSiteIDList);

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
		}
	}

	@Override
	public PSDOStatusInfo submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			String payOptionValue) throws PaymentException {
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
			//psdo.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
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
            
			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(sendDigitalOrderRequest, SendDigitalOrderRequest.class);

			// Log payment activity
			// String digitalOrderXML = XMLUtils.DocumentToString(requestDocument);
			String digitalOrderXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(), psdo.getTransactionID(),
					psdo.getApplicationRefID(), IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_READY_PORTAL_SYSTEM, digitalOrderXML);

			String submitPaymentRequestSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.SUBMIT_PAYMENT_REQUEST_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, submitPaymentRequestSoapAction,
					PropertyNames.SUBMIT_PAYMENT_REQUEST_SOAP_END_POINT_PROPERTY);

			// Unmarshal PSDO
			SendDigitalOrderResponse sendDigitalOrderResponse = unmarshalPSDO(responseDocument);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDO(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED);

			// Return PSDOStatusInfo
			// String psdoSignature = XMLUtils.DocumentToString(responseDocument);
			// StringWriter responseWriter = new StringWriter();
			// CastorUtils.marshal(sendDigitalOrderResponse, responseWriter);
			// String rawUnsignedPSDO = responseWriter.toString();
			String rawUnsignedPSDO = SoapUtils.jaxbToXml(sendDigitalOrderResponse, SendDigitalOrderResponse.class);

			String psdoSignature = XmlUtils.DOMtoString(responseDocument);
			Date psdoSignGenDateTime = getSignatureDate(responseDocument, PSDO_SIGNATURE_ID);
			String paymentID = sendDigitalOrderResponse.getPaymentID();
			String paymentToken = sendDigitalOrderResponse.getPaymentToken();
			//String[] availPaymentMethod = sendDigitalOrderResponse.getAvailPaymentMethodList().getAvailPaymentMethod();
			List<String> availPaymentMethod = sendDigitalOrderResponse.getAvailPaymentMethodList().getAvailPaymentMethod();
			List<String> availPaymentMethodList = new ArrayList<String>();
			//for (int i = 0; i < availPaymentMethod.length; i++) {
			//	availPaymentMethodList.add(availPaymentMethod[i]);
			//}
			if (availPaymentMethod != null && !availPaymentMethod.isEmpty()) {
				availPaymentMethodList.addAll(availPaymentMethod);
			}
			String paymentServerRedirectURL = sendDigitalOrderResponse.getPaymentServerRedirectURL();
			//String[] prefPaymentServerSiteID = sendDigitalOrderResponse.getPrefPaymentServerSiteIDList()
			//		.getPrefPaymentServerSiteID();
			List<String> prefPaymentServerSiteID = sendDigitalOrderResponse.getPrefPaymentServerSiteIDList().getPrefPaymentServerSiteID();
			List<String> prefPaymentServerSiteIDList = new ArrayList<String>();
			if (prefPaymentServerSiteID != null) {
				for (String id : prefPaymentServerSiteID) {
					prefPaymentServerSiteIDList.add(id);
				}
			}
			// for (int i=0; i<prefPaymentServerSiteID.length; i++)
			// prefPaymentServerSiteIDList.add(prefPaymentServerSiteID[i]);

			PSDOStatusInfo psdoStatusInfo = new PSDOStatusInfo(copyFrom(sendDigitalOrderResponse.getPSDO()),
					rawUnsignedPSDO, psdoSignature, psdoSignGenDateTime, paymentID, paymentToken,
					availPaymentMethodList, paymentServerRedirectURL, prefPaymentServerSiteIDList);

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
	 * @param transactionID Transaction ID
	 * @param receiptToken  Receipt token
	 * @return Payment Receipt Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when receive payment result request cannot be
	 *                          sent to EGIS Payment Server.
	 */
	public PSDRStatusInfo receivePaymentResult(String transactionID, String receiptToken) throws PaymentException {
		try {
			logger.logDebug("Call receivePaymentResult [" + transactionID + "][" + receiptToken + "] -- BEGIN");

			// return null if receiptToken is empty
			if (receiptToken == null || "".equals(receiptToken))
				return null;

			long startTime = System.currentTimeMillis();

			// Create payment result enquiry request
			ReceiveDigitalReceiptRequest receiveDigitalReceiptRequest = new ReceiveDigitalReceiptRequest();
			receiveDigitalReceiptRequest.setReceiptToken(receiptToken);

			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(receiveDigitalReceiptRequest,
					ReceiveDigitalReceiptRequest.class);

			// Log payment activity
			String digitalReceiptXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity("", "", transactionID, "", IActivityCodes.RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM,
					PaymentLogger.NORMAL_PAYMENT, IActivityDesc.RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM,
					digitalReceiptXML);

			String receivePaymentResultSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.RECEIVE_PAYMENT_RESULT_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, receivePaymentResultSoapAction,
					PropertyNames.RECEIVE_PAYMENT_RESULT_SOAP_END_POINT_PROPERTY);

			// Unmarshal PSDR
			ReceiveDigitalReceiptResponse receiveDigitalReceiptResponse = unmarshalPSDR(responseDocument);

			// Verify PSDO signature
			boolean signatureOK = verifyPSDR(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED);

			// Return PSDRStatusInfo
			// String psdrSignature = XMLUtils.DocumentToString(responseDocument);
			// StringWriter responseWriter = new StringWriter();
			// CastorUtils.marshal(receiveDigitalReceiptResponse, responseWriter);
			// String rawUnsignedPSDO = responseWriter.toString();
			String rawUnsignedPSDO = SoapUtils.jaxbToXml(receiveDigitalReceiptResponse,
					ReceiveDigitalReceiptResponse.class);

			String psdrSignature = XmlUtils.DOMtoString(responseDocument);
			Date psdrSignGenDateTime = getSignatureDate(responseDocument, PSDR_SIGNATURE_ID);

			PSDRStatusInfo psdrStatusInfo = new PSDRStatusInfo(copyFrom(receiveDigitalReceiptResponse.getPSDR()),
					rawUnsignedPSDO, psdrSignature, psdrSignGenDateTime);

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
			// (castor)
			List<AvailPaymentMethod> availPaymentMethodList = new ArrayList<AvailPaymentMethod>();

			if (availPaymentMethodInfoList != null) {
				for (int j = 0; j < availPaymentMethodInfoList.size(); j++) {
					AvailPaymentMethodInfo availPaymentMethodInfo = availPaymentMethodInfoList.get(j);

					AvailPaymentMethod availPaymentMethod = new AvailPaymentMethod();
					availPaymentMethod.setPaymentMethodCode(availPaymentMethodInfo.getPaymentMethodCode());
					availPaymentMethod.setFICode(availPaymentMethodInfo.getFICode());
					availPaymentMethodList.add(availPaymentMethod);
				}
			}

			// Create payment config request
			PaymentConfigEnquiryRequest paymentConfigEnquiryRequest = new PaymentConfigEnquiryRequest();
			//paymentConfigEnquiryRequest.setAvailPaymentMethod(
			//		(AvailPaymentMethod[]) availPaymentMethodList.toArray(new AvailPaymentMethod[0]));
			paymentConfigEnquiryRequest.getAvailPaymentMethod().addAll(availPaymentMethodList);

			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(paymentConfigEnquiryRequest, PaymentConfigEnquiryRequest.class);

			String paymentConfigEnquirySoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.PAYMENT_METHOD_AVAIL_ENQ_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, paymentConfigEnquirySoapAction,
					PropertyNames.PAYMENT_METHOD_AVAIL_ENQ_SOAP_END_POINT_PROPERTY);

			// Data Unmarshalling
			//PaymentConfigEnquiryResponse paymentConfigEnquiryResponse = (PaymentConfigEnquiryResponse) CastorUtils
			//		.unmarshal(PaymentConfigEnquiryResponse.class, responseDocument);
			PaymentConfigEnquiryResponse paymentConfigEnquiryResponse = 
					SoapUtils.documentToJaxb(responseDocument, PaymentConfigEnquiryResponse.class);

			// Get results
			//PaymentMethodAvailStatus[] paymentMethodAvailStatusList = paymentConfigEnquiryResponse
			//		.getPaymentMethodAvailStatus();
			List<PaymentMethodAvailStatus> paymentMethodAvailStatusList = paymentConfigEnquiryResponse.getPaymentMethodAvailStatus();

			// Transform from PaymentMethodAvailStatus (castor) to
			// PaymentMethodAvailStatusInfo (datastructure)
			List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = new ArrayList<PaymentMethodAvailStatusInfo>();

			if (paymentMethodAvailStatusList != null) {
				//for (int j = 0; j < paymentMethodAvailStatusList.length; j++) {
				for (PaymentMethodAvailStatus paymentMethodAvailStatus : paymentMethodAvailStatusList) {
					//PaymentMethodAvailStatus paymentMethodAvailStatus = paymentMethodAvailStatusList[j];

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
			// OutstandingPaymentTxn (castor)
			List<OutstandingPaymentTxn> outstandingPaymentTxnList = new ArrayList<OutstandingPaymentTxn>();

			if (outstandingPaymentTxnInfoList != null) {
				for (int j = 0; j < outstandingPaymentTxnInfoList.size(); j++) {
					OutstandingPaymentTxnInfo outstandingPaymentTxnInfo = outstandingPaymentTxnInfoList.get(j);

					OutstandingPaymentTxn outstandingPaymentTxn = new OutstandingPaymentTxn();
					outstandingPaymentTxn.setPaymentID(outstandingPaymentTxnInfo.getPaymentID());
					outstandingPaymentTxn.setApplicationID(outstandingPaymentTxnInfo.getApplicationID());
					outstandingPaymentTxn.setBranchCode(outstandingPaymentTxnInfo.getBranchCode());
					outstandingPaymentTxn.setTransactionID(outstandingPaymentTxnInfo.getTransactionID());
					//outstandingPaymentTxn.setAttemptNo(outstandingPaymentTxnInfo.getAttemptNo());
					outstandingPaymentTxn.setAttemptNo(BigInteger.valueOf(outstandingPaymentTxnInfo.getAttemptNo()));

					outstandingPaymentTxnList.add(outstandingPaymentTxn);
				}
			}

			BackgroundRecoveryRequest backgroundRecoveryRequest = new BackgroundRecoveryRequest();
			//backgroundRecoveryRequest.setOutstandingPaymentTxn(outstandingPaymentTxnList.toArray(new OutstandingPaymentTxn[0]));
			backgroundRecoveryRequest.getOutstandingPaymentTxn().addAll(outstandingPaymentTxnList);

			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(backgroundRecoveryRequest, BackgroundRecoveryRequest.class);

			String backgroundRecoverySoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.BACKGROUND_RECOVERY_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, backgroundRecoverySoapAction,
					PropertyNames.BACKGROUND_RECOVERY_SOAP_END_POINT_PROPERTY);

			// Data Unmarshalling
			//BackgroundRecoveryResponse backgroundRecoveryResponse = (BackgroundRecoveryResponse) CastorUtils
			//		.unmarshal(BackgroundRecoveryResponse.class, responseDocument);
			BackgroundRecoveryResponse backgroundRecoveryResponse =
					SoapUtils.documentToJaxb(responseDocument, BackgroundRecoveryResponse.class);

			// Get results
			//PSDRStatus[] psdrStatusList = backgroundRecoveryResponse.getPSDRStatus();
			List<PSDRStatus> psdrStatusList = backgroundRecoveryResponse.getPSDRStatus();

			List<PSDRStatusInfo> psdrStatusInfoList = new ArrayList<PSDRStatusInfo>();

			if (psdrStatusList != null) {
				//for (int i = 0; i < psdrStatusList.length; i++) {
				for (PSDRStatus psdrStatus : psdrStatusList) {
					//PSDRStatus psdrStatus = (PSDRStatus) psdrStatusList[i];
					PSDRSign psdrSign = psdrStatus.getPSDRSign();
					hk.gov.gcis.rm.payment.datastructure.PSDR psdr = copyFrom(psdrStatus.getPSDR());

					psdrStatusInfoList.add(new PSDRStatusInfo(psdr, null, psdrSign.getPSDRSignature(),
							psdrSign.getPSDRSignGenDateTime()));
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

			List<OutstandingPaymentAuthTxn> outstandingPaymentAuthTxnList = new ArrayList<OutstandingPaymentAuthTxn>();

			if (outstandingPaymentAuthTxnInfoList != null) {
				for (OutstandingPaymentAuthTxnInfo outstandingPaymentAuthTxnInfo : outstandingPaymentAuthTxnInfoList) {
					OutstandingPaymentAuthTxn outstandingPaymentAuthTxn = new OutstandingPaymentAuthTxn();
					outstandingPaymentAuthTxn.setTimeToken(outstandingPaymentAuthTxnInfo.getTimeToken());
					outstandingPaymentAuthTxn.setApplicationID(outstandingPaymentAuthTxnInfo.getApplicationID());
					outstandingPaymentAuthTxn.setBranchCode(outstandingPaymentAuthTxnInfo.getBranchCode());
					outstandingPaymentAuthTxn.setTransactionID(outstandingPaymentAuthTxnInfo.getTransactionID());

					outstandingPaymentAuthTxnList.add(outstandingPaymentAuthTxn);
				}
			}

			BackgroundRecoveryPaymentAuthRequest backgroundRecoveryPaymentAuthRequest = new BackgroundRecoveryPaymentAuthRequest();
			//backgroundRecoveryPaymentAuthRequest.setOutstandingPaymentAuthTxn((OutstandingPaymentAuthTxn[]) outstandingPaymentAuthTxnList
			//				.toArray(new OutstandingPaymentAuthTxn[0]));
			backgroundRecoveryPaymentAuthRequest.getOutstandingPaymentAuthTxn().addAll(outstandingPaymentAuthTxnList);

			// Data Marshalling
			Document requestDocument = SoapUtils.jaxbToDocument(backgroundRecoveryPaymentAuthRequest, BackgroundRecoveryPaymentAuthRequest.class);

			String backgroundRecoverySoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.BACKGROUND_RECOVERY_PAY_AUTH_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, backgroundRecoverySoapAction,
					PropertyNames.BACKGROUND_RECOVERY_PAY_AUTH_SOAP_END_POINT_PROPERTY);

			// Data Unmarshalling
			//BackgroundRecoveryPaymentAuthResponse backgroundRecoveryPaymentAuthResponse = (BackgroundRecoveryPaymentAuthResponse) CastorUtils
			//		.unmarshal(BackgroundRecoveryPaymentAuthResponse.class, responseDocument);
			BackgroundRecoveryPaymentAuthResponse backgroundRecoveryPaymentAuthResponse =
					SoapUtils.documentToJaxb(responseDocument, BackgroundRecoveryPaymentAuthResponse.class);

			// Get results
			//PaymentAuthStatus[] paymentAuthStatusList = backgroundRecoveryPaymentAuthResponse.getPaymentAuthStatus();
			List<PaymentAuthStatus> paymentAuthStatusList = backgroundRecoveryPaymentAuthResponse.getPaymentAuthStatus();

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

	/**
	 * Unmarshal PSDO to ensure that the payment details is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Unmarshal the signed PSDO.</li>
	 * <li>Compare original PSDO details from the ones in digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedDocument Signed PSDO
	 * @return Send PSDO response in a form of SendDigitalOrderResponse object
	 * @throws PaymentException Occurs when the payment details are modified by
	 *                          another.
	 *
	 */
	private SendDigitalOrderResponse unmarshalPSDO(Document signedDocument) throws PaymentException {
		try {
			PSDO psdoResp = null;

			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//SendDigitalOrderResponse sendDigitalOrderResponse = (SendDigitalOrderResponse) CastorUtils
			//		.unmarshal(SendDigitalOrderResponse.class, rawDocument);
			SendDigitalOrderResponse sendDigitalOrderResponse =
					SoapUtils.documentToJaxb(rawDocument, SendDigitalOrderResponse.class);

			// Get results
			psdoResp = sendDigitalOrderResponse.getPSDO();

			// Log payment activity
			// String signatureInString = XMLUtils.DocumentToString(signedDocument);
			String signatureInString = XmlUtils.DOMtoString(signedDocument);

			logger.logPaymentActivity(psdoResp.getApplicationID(), psdoResp.getBranchCode(),
					psdoResp.getTransactionID(), psdoResp.getApplicationRefID(),
					IActivityCodes.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM, signatureInString);

			return sendDigitalOrderResponse;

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
	 * Unmarshal FPSOrder to ensure that the payment details is not modified by
	 * another.
	 * <p>
	 * <ol>
	 * <li>Unmarshal the signed FPSOrder.</li>
	 * <li>Compare original FPSOrder details from the ones in digital
	 * signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedDocument Signed FPSOrder
	 * @return Send FPSOrder response in a form of SendFPSOrderResponse object
	 * @throws PaymentException Occurs when the payment details are modified by
	 *                          another.
	 *
	 */
	private SendFPSOrderResponse unmarshalFPSOrder(Document signedDocument) throws PaymentException {
		try {
			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//SendFPSOrderResponse sendFPSOrderResponse = (SendFPSOrderResponse) CastorUtils
			//		.unmarshal(SendFPSOrderResponse.class, rawDocument);
			SendFPSOrderResponse sendFPSOrderResponse = 
					SoapUtils.documentToJaxb(rawDocument, SendFPSOrderResponse.class);

			return sendFPSOrderResponse;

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
	 * Unmarshal LDWOrder to ensure that the payment details is not modified by
	 * another.
	 * <p>
	 * <ol>
	 * <li>Unmarshal the signed LDWOrder.</li>
	 * <li>Compare original LDWOrder details from the ones in digital
	 * signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedDocument Signed LDWOrder
	 * @return Send LDWOrder response in a form of SendLDWOrderResponse object
	 * @throws PaymentException Occurs when the payment details are modified by
	 *                          another.
	 *
	 */
	private SendLDWOrderResponse unmarshalLDWOrder(Document signedDocument) throws PaymentException {
		try {
			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//SendLDWOrderResponse sendLDWOrderResponse = (SendLDWOrderResponse) CastorUtils
			//		.unmarshal(SendLDWOrderResponse.class, rawDocument);
			//return sendLDWOrderResponse;
			return SoapUtils.documentToJaxb(rawDocument, SendLDWOrderResponse.class);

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
	 * Unmarshal PSDR.
	 *
	 * @param signedDocument Signed PSDR
	 * @return Receive PSDR response in a form of ReceiveDigitalReceiptResponse
	 *         object
	 * @throws PaymentException Occurs when unexpected error encountered.
	 *
	 */
	private ReceiveDigitalReceiptResponse unmarshalPSDR(Document signedDocument) throws PaymentException {
		try {
			PSDR psdrResp = null;

			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//ReceiveDigitalReceiptResponse receiveDigitalReceiptResponse = (ReceiveDigitalReceiptResponse) CastorUtils
			//		.unmarshal(ReceiveDigitalReceiptResponse.class, rawDocument);
			ReceiveDigitalReceiptResponse receiveDigitalReceiptResponse =
					SoapUtils.documentToJaxb(rawDocument, ReceiveDigitalReceiptResponse.class);

			// Get results
			psdrResp = receiveDigitalReceiptResponse.getPSDR();

			// Log payment activity
			// String signatureInString = XMLUtils.DocumentToString(signedDocument);
			String signatureInString = XmlUtils.DOMtoString(signedDocument);

			logger.logPaymentActivity(psdrResp.getApplicationID(), psdrResp.getBranchCode(),
					psdrResp.getTransactionID(), psdrResp.getApplicationRefID(),
					IActivityCodes.PSDR_SIG_RECEIVED_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
					IActivityDesc.PSDR_SIG_RECEIVED_PORTAL_SYSTEM, signatureInString);

			return receiveDigitalReceiptResponse;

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

	private VoidResultInfo unmarshalVoidResponse(Document signedDocument) throws PaymentException {
		try {

			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//VoidPaymentResponse voidPaymentResponse = (VoidPaymentResponse) CastorUtils
			//		.unmarshal(VoidPaymentResponse.class, rawDocument);
			VoidPaymentResponse voidPaymentResponse =
					SoapUtils.documentToJaxb(rawDocument, VoidPaymentResponse.class);

			// Get results
			VoidResultInfo result = new VoidResultInfo(voidPaymentResponse.getResultCode(),
					voidPaymentResponse.getReason());

			// Log payment activity
			/*
			 * String signatureInString = XmlUtils.DOMtoString(signedDocument);
			 * 
			 * logger.logPaymentActivity(psdoResp.getApplicationID(),
			 * psdoResp.getBranchCode(), psdoResp.getTransactionID(),
			 * psdoResp.getApplicationRefID(),
			 * IActivityCodes.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			 * PaymentLogger.NORMAL_PAYMENT,
			 * IActivityDesc.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			 * signatureInString);
			 */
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
		}
	}

	private CancelPaymentResponse unmarshalCancelResponse(Document signedDocument) throws PaymentException {
		try {

			// Raw document
			Document rawDocument = (Document) signedDocument.cloneNode(true);
			Element dsElement = (Element) rawDocument
					.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
			dsElement.getParentNode().removeChild(dsElement);

			// Data Unmarshalling
			//CancelPaymentResponse cancelPaymentResponse = (CancelPaymentResponse) CastorUtils
			//		.unmarshal(CancelPaymentResponse.class, rawDocument);
			CancelPaymentResponse cancelPaymentResponse =
					SoapUtils.documentToJaxb(rawDocument, CancelPaymentResponse.class);

			// Get results
			PSDR psdrResp = cancelPaymentResponse.getPSDR();

			if (psdrResp != null) {

				// Log payment activity
				// String signatureInString = XMLUtils.DocumentToString(signedDocument);
				String signatureInString = XmlUtils.DOMtoString(signedDocument);

				logger.logPaymentActivity(psdrResp.getApplicationID(), psdrResp.getBranchCode(),
						psdrResp.getTransactionID(), psdrResp.getApplicationRefID(),
						IActivityCodes.CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM, PaymentLogger.CANCEL_PAYMENT,
						IActivityDesc.CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM, signatureInString);
			}

			// Get results

			// Log payment activity
			/*
			 * String signatureInString = XmlUtils.DOMtoString(signedDocument);
			 * 
			 * logger.logPaymentActivity(psdoResp.getApplicationID(),
			 * psdoResp.getBranchCode(), psdoResp.getTransactionID(),
			 * psdoResp.getApplicationRefID(),
			 * IActivityCodes.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			 * PaymentLogger.NORMAL_PAYMENT,
			 * IActivityDesc.PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM,
			 * signatureInString);
			 */
			return cancelPaymentResponse;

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
	 * Send SOAP message through EGIS messaging.
	 * <p>
	 * <ol>
	 * <li>Create SOAP body payload.</li>
	 * <li>Add SOAP action header.</li>
	 * <li>Add SOAP authentication header.</li>
	 * <li>Send this SOAP request to EGIS messaging service.</li>
	 * </ol>
	 * <p>
	 *
	 * @param requestDocument Request document
	 * @param soapAction      SOAP action identifier
	 * @param endpointProp    SOAP endpoint property name
	 * @return Response document is returned
	 * @throws PaymentException Occurs when SOAP message fails to send to EGIS
	 */
	private Document sendSOAPMessage(Document requestDocument, String soapAction, String endpointProp)
			throws PaymentException {

		if (soapAction == null || "".equals(soapAction))
			throw new PaymentException(IErrorCodes.NO_SOAP_ACTION_SPECIFIED, IErrorDesc.NO_SOAP_ACTION_SPECIFIED);

		// String endpoint = runtimeProperties.getProperty(endpointProp);

		if (endpointProp == null || "".equals(endpointProp)) {
			throw new PaymentException(IErrorCodes.NO_SOAP_ENDPOINT_SPECIFIED, IErrorDesc.NO_SOAP_ENDPOINT_SPECIFIED);
		}

		logger.logDebug("sendSOAPMessage endpointProp [" + endpointProp + "] soapAction [" + soapAction + "]");

		try {

			// Create an empty SOAP Message first
			SOAPMessage requestMessage = SoapUtils.emptyMessage();

			// Create SOAP body payload
			// SOAPEnvelope envelopeMessage = (SOAPEnvelope)
			// requestMessage.getSOAPPart().getEnvelope();
			SOAPEnvelope envelopeMessage = requestMessage.getSOAPPart().getEnvelope();
			// envelopeMessage.addBodyElement(new
			// SOAPBodyElement(requestDocument.getDocumentElement()));
			Document requestDocumentCopy = XmlUtils.copyDOM(requestDocument);
			envelopeMessage.getBody().addDocument(requestDocumentCopy);

			// Create SOAP action header
			// requestMessage.getMimeHeaders().addHeader(HTTPConstants.HEADER_SOAP_ACTION,
			// soapAction);
			requestMessage.getMimeHeaders().addHeader(SoapUtils.SOAP_ACTION, soapAction);

			SOAPMessage responseMessage = null;

			try {
				responseMessage = this.sendMessage(requestMessage, endpointProp);
			} catch (jakarta.xml.soap.SOAPException ex) {
				ex.printStackTrace();

				Throwable t = ex.getCause();

//				if (t instanceof AxisFault) {
//					AxisFault af = (AxisFault) t;
//					// if ( af != null && af.getFaultString().indexOf(SOCKET_TIMEOUT_EXCEPTION) > -1
//					// ) {
//					if (af != null && af.getReason().indexOf(SOCKET_TIMEOUT_EXCEPTION) > -1) {
//						throw new PaymentException(IErrorCodes.PAYMENT_WS_TIMEOUT, IErrorDesc.PAYMENT_WS_TIMEOUT);
//					} else {
//						throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
//					}
//
//				} else {
//					throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, t);
//				}
				throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, t);
			}

			if (responseMessage.getSOAPBody().hasFault()) {
				throw (PaymentException) PaymentSoapUtils.makeThrowable(responseMessage.getSOAPBody().getFault());
			}

			// MessageElement responseBody = (MessageElement)
			// SoapUtils.getFirstBodyElement(responseMessage);
			// return responseBody.getAsDocument();
			return XmlUtils.extractSoapBodyContent(responseMessage.getSOAPBody());

		} catch (Exception ex) {
			ex.printStackTrace();
			if (ex instanceof PaymentException exception)
				throw exception;
			else
				throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
		}
	}

	/**
	 * Send SOAP message through EGIS messaging.
	 * <p>
	 * <ol>
	 * <li>Add SOAP authentication header.</li>
	 * <li>Send this SOAP request to EGIS messaging service.</li>
	 * </ol>
	 * <p>
	 *
	 * @param requestMessage Request SOAP document
	 * @param endpointProp   SOAP endpoint property name
	 * @return Response SOAP document is returned
	 * @throws Exception Occurs when SOAP message fails to send to EGIS
	 */
	private SOAPMessage sendMessage(SOAPMessage requestMessage, String endpointProp) throws Exception {
		SOAPMessage responseMessage = null;

		// Create EGIS messaging client
		MessagingClient mc = getMessagingClient(runtimeProperties);

		// Set proximity properties
		if (retryOnExceptionFlag && proximityConfigFile != null) {
			mc.setProximityProperties(Helper.combineProximityProperties(proximityConfigFile, runtimeProperties));
		}

		long startTime = System.currentTimeMillis();
		if (logSoapMsg)
			// logger.logInfo("SOAP Request :\n" +
			// XMLUtils.DocumentToString(PaymentSoapUtils.messageToDocument(requestMessage)));
			logger.logInfo(
					"SOAP Request :\n" + XmlUtils.DOMtoString(PaymentSoapUtils.messageToDocument(requestMessage)));

		// Send message using EGIS Messaging API
		responseMessage = mc.sendMessageEx(requestMessage, endpointProp);

		long endTime = System.currentTimeMillis();
		if (logPerfStat)
			logger.logInfo("EGIS messaging perf stat : " + startTime + "," + endTime + "," + (endTime - startTime));

		if (logSoapMsg)
			// logger.logInfo("SOAP Response :\n" +
			// XMLUtils.DocumentToString(PaymentSoapUtils.messageToDocument(responseMessage)));
			logger.logInfo(
					"SOAP Response :\n" + XmlUtils.DOMtoString(PaymentSoapUtils.messageToDocument(responseMessage)));

		return responseMessage;
	}

	/**
	 * Convert hk.gov.gcis.rm.payment.castor.common.PSDR to
	 * hk.gov.gcis.rm.payment.datastructure.PSDR
	 *
	 * @param psdr hk.gov.gcis.rm.payment.castor.common.PSDR
	 * @return psdr hk.gov.gcis.rm.payment.datastructure.PSDR
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.PSDR copyFrom(PSDR psdr) {

		hk.gov.gcis.rm.payment.datastructure.PSDR returnValue = new hk.gov.gcis.rm.payment.datastructure.PSDR();
		returnValue.setTransactionID(psdr.getTransactionID());
		returnValue.setApplicationID(psdr.getApplicationID());
		returnValue.setBranchCode(psdr.getBranchCode());
		returnValue.setApplicationRefID(psdr.getApplicationRefID());
		//returnValue.setAttemptNo(new Long(psdr.getAttemptNo()).intValue());
		returnValue.setAttemptNo(psdr.getAttemptNo().intValue());
		returnValue.setCurrencyCode(psdr.getCurrencyCode());
		//returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(new Long(psdr.getPaymentAmount()).intValue()));
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(psdr.getPaymentAmount().intValue()));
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
		//returnValue.setCanRetry(psdr.getCanRetry());
		returnValue.setCanRetry(psdr.isCanRetry());
		returnValue.setResponseCode(psdr.getResponseCode());
		returnValue.setRejectReason(psdr.getRejectReason());
		return returnValue;
	}

	/**
	 * Convert hk.gov.gcis.rm.payment.castor.common.PSDO to
	 * hk.gov.gcis.rm.payment.datastructure.PSDO
	 *
	 * @param psdr hk.gov.gcis.rm.payment.castor.common.PSDO
	 * @return psdr hk.gov.gcis.rm.payment.datastructure.PSDO
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.PSDO copyFrom(PSDO psdo) {
		hk.gov.gcis.rm.payment.datastructure.PSDO returnValue = new hk.gov.gcis.rm.payment.datastructure.PSDO();
		returnValue.setTransactionID(psdo.getTransactionID());
		returnValue.setApplicationRefID(psdo.getApplicationRefID());
		returnValue.setApplicationID(psdo.getApplicationID());
		returnValue.setBranchCode(psdo.getBranchCode());
		returnValue.setCurrencyCode(psdo.getCurrencyCode());
		//returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(new Long(psdo.getPaymentAmount()).intValue()));
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(psdo.getPaymentAmount().intValue()));
		returnValue.setLocale(new Locale(psdo.getLocale()));
		returnValue.setReturnURL(psdo.getReturnURL());
		returnValue.setIPAddr(psdo.getIPAddr());
		returnValue.setPayOption(psdo.getPayOptionValue());
		returnValue.setTimeToken(psdo.getTimeToken());

		List<String> prefPaymentMethodList = new ArrayList<String>();
		PrefPaymentMethodList objList = psdo.getPrefPaymentMethodList();
		if (objList != null) {
			//String[] prefPaymentMethod = objList.getPrefPaymentMethod();
			List<String> prefPaymentMethod = objList.getPrefPaymentMethod();
			if (prefPaymentMethod != null) {
				for (String method : prefPaymentMethod) {
					prefPaymentMethodList.add(method);
				}
			}
		}

		returnValue.setPrefPaymentMethodList(prefPaymentMethodList);
		returnValue.setPSDOGenDateTime(psdo.getPSDOGenDateTime());

		return returnValue;
	}

	/**
	 * Convert hk.gov.gcis.rm.payment.castor.common.FPSOrder to
	 * hk.gov.gcis.rm.payment.datastructure.FPSOrder
	 *
	 * @param fpsOrder hk.gov.gcis.rm.payment.castor.common.FPSOrder
	 * @return hk.gov.gcis.rm.payment.datastructure.FPSOrder
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.FPSOrder copyFrom(FPSOrder fpsOrder) {
		hk.gov.gcis.rm.payment.datastructure.FPSOrder returnValue = new hk.gov.gcis.rm.payment.datastructure.FPSOrder();
		returnValue.setTransactionID(fpsOrder.getTransactionID());
		returnValue.setApplicationRefID(fpsOrder.getApplicationRefID());
		returnValue.setApplicationID(fpsOrder.getApplicationID());
		returnValue.setBranchCode(fpsOrder.getBranchCode());
		returnValue.setCurrencyCode(fpsOrder.getCurrencyCode());
		//returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(new Long(fpsOrder.getPaymentAmount()).intValue()));
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(fpsOrder.getPaymentAmount().intValue()));
		returnValue.setLocale(new Locale(fpsOrder.getLocale()));
		returnValue.setIPAddr(fpsOrder.getIPAddr());
		returnValue.setPayOption(fpsOrder.getPayOptionValue());
		returnValue.setFPSOrderGenDateTime(fpsOrder.getFPSOrderGenDateTime());

		return returnValue;
	}

	/**
	 * Convert hk.gov.gcis.rm.payment.castor.common.LDWOrder to
	 * hk.gov.gcis.rm.payment.datastructure.LDWOrder
	 *
	 * @param ldwOrder hk.gov.gcis.rm.payment.castor.common.LDWOrder
	 * @return hk.gov.gcis.rm.payment.datastructure.LDWOrder
	 *
	 */
	private hk.gov.gcis.rm.payment.datastructure.LDWOrder copyFrom(LDWOrder ldwOrder) {
		hk.gov.gcis.rm.payment.datastructure.LDWOrder returnValue = new hk.gov.gcis.rm.payment.datastructure.LDWOrder();
		returnValue.setTransactionID(ldwOrder.getTransactionID());
		returnValue.setApplicationRefID(ldwOrder.getApplicationRefID());
		returnValue.setApplicationID(ldwOrder.getApplicationID());
		returnValue.setBranchCode(ldwOrder.getBranchCode());
		returnValue.setCurrencyCode(ldwOrder.getCurrencyCode());
		//returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(new Long(ldwOrder.getPaymentAmount()).intValue()));
		returnValue.setPaymentAmount(Helper.getOriginalPaymentAmount(ldwOrder.getPaymentAmount().intValue()));
		returnValue.setLocale(new Locale(ldwOrder.getLocale()));
		returnValue.setIPAddr(ldwOrder.getIPAddr());
		returnValue.setPayOption(ldwOrder.getPayOptionValue());
		returnValue.setLDWOrderGenDateTime(ldwOrder.getLDWOrderGenDateTime());

		return returnValue;
	}

	/**
	 * This method retrieves the timestamp of the signature from the
	 * SignatureProperty tag, for the given signatureID.
	 *
	 * @param xmlMessage  XML document.
	 * @param signatureID The signature ID identifying the signature block which the
	 *                    timestamp should be retrieved.
	 * @return The date the signature was generated.
	 * @throws Exception exception in operation.
	 */
	private static Date getSignatureDate(Document xmlMessage, String signatureID) throws Exception {
		if (signatureID == null) {
			throw new Exception("Signature ID must be specified or empty.");
		}
		if (xmlMessage == null) {
			throw new Exception("XML document is null");
		}

		// Find the signature block with the correct signature id.
		Element sigElement = findSigBlockWithSignatureID(xmlMessage, signatureID);

		if (sigElement == null) {
			// no signature block was found
			throw new Exception("No signature found for signatureID [" + signatureID + "]");
		}

		// Get the signature namespace prefix
		String sigPrefix = sigElement.getPrefix();
		if (sigPrefix == null)
			sigPrefix = "";
		else
			sigPrefix += ":";

		// Find the <SignatureProperty> block
		String signatureDate = null;
		try {
            // "//ds:Object/ds:SignatureProperties/ds:SignatureProperty[@Id='timestamp_signatureID']"
            //StringBuilder xpath = new StringBuilder();
            //xpath.append("//").append(sigPrefix).append(Constants._TAG_OBJECT)
            //     .append("/").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTIES)
            //     .append("/").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTY)
            //     .append("[@").append(Constants._ATT_ID).append("='")
            //     .append(SIGNATURE_PROPERTY_TIMESTAMP_PREFIX)
            //     .append(signatureID).append("']");

            // "*[name()='ds:SignatureProperty'][@Id='timestamp_PSDOSignatureID']"
            StringBuilder xpath = new StringBuilder();
            xpath.append("//").append("*[name()='").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTY).append("']")
                 .append("[@").append(Constants._ATT_ID).append("='").append(SIGNATURE_PROPERTY_TIMESTAMP_PREFIX).append(signatureID).append("']");

            Optional<Node> signaturePropertyOpt = SimpleXPathUtils.selectSingleNode(sigElement, xpath.toString());
            if (signaturePropertyOpt.isEmpty()) {
				throw new Exception(
						Constants._TAG_SIGNATUREPROPERTY + " tag cannot be found. xpath:" + xpath.toString());
			}
			signatureDate = signaturePropertyOpt.get().getTextContent();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
			return sdf.parse(signatureDate);
		} catch (TransformerException e) {
			logger.logError("getSignatureDate: TransformerException", e);
			throw new Exception("TransformerException encountered", e);
		} catch (ParseException e) {
			logger.logError("getSignatureDate: ParseException", e);
			throw new Exception("ParseException: " + signatureDate, e);
		}
	}

	private static Element findSigBlockWithSignatureID(Document xmlMessage, String signatureID) {
		Element sigElement = null;

		NodeList sigNodes = xmlMessage.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE);
		for (int i = 0; i < sigNodes.getLength(); i++) {
			sigElement = (Element) sigNodes.item(i);
			String sigID = sigElement.getAttribute(Constants._ATT_ID);
			if (signatureID.equals(sigID)) {
				return sigElement;
			}
		}
		return null;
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
			//request.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
			request.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			request.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			request.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			request.setRequestDateTime(new Date());

			//Document requestDocument = XmlUtils.createDomDocument();
			//CastorUtils.marshal(request, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(request, PaymentMethodSelectionRequest.class);

			String xml = XmlUtils.DOMtoString(requestDocument);

			// FIXME: change the activity code
			logger.logPaymentActivity(request.getApplicationID(), request.getBranchCode(), "", "",
					IActivityCodes.PAYMENT_METHOD_SELECTION, PaymentLogger.PAYMENT_METHOD_SELECTION,
					IActivityDesc.PAYMENT_METHOD_SELECTION_SERVER, xml);

			String soapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.PAYMENT_METHOD_SELECTION_SOAP_ACTION_PROPERTY);
			logger.logDebug("soapAction=" + soapAction);
			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, soapAction,
					PropertyNames.PAYMENT_METHOD_SELECTION_SOAP_END_POINT_PROPERTY);

			// Data Unmarshalling
			//PaymentMethodSelectionResponse response = (PaymentMethodSelectionResponse) CastorUtils
			//		.unmarshal(PaymentMethodSelectionResponse.class, responseDocument);
			PaymentMethodSelectionResponse response =
					SoapUtils.documentToJaxb(responseDocument, PaymentMethodSelectionResponse.class);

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
		//hk.gov.gcis.rm.payment.castor.paymentmethodselection.PaymentMethodAvailStatus[] statusList = response
		//		.getPaymentMethodAvailStatus();
		List<hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse.PaymentMethodAvailStatus> statusList = response.getPaymentMethodAvailStatus();
		logger.logDebug(" start status ");
		// status
		if (statusList != null) {
			//for (hk.gov.gcis.rm.payment.castor.paymentmethodselection.PaymentMethodAvailStatus from : statusList) {
			for (hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse.PaymentMethodAvailStatus from : statusList) {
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
		//PointsToNote[] noteList = response.getPointsToNote();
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
				//to.setOrder(from.getOrder());
				to.setOrder(from.getOrder().longValue());

				logger.logDebug(" condition ");
				// condition
				//hk.gov.gcis.rm.payment.castor.paymentmethodselection.Condition fromCondition = from.getCondition();
				hk.gov.gcis.rm.payment.jaxb.paymentmethodselection.PaymentMethodSelectionResponse.PointsToNote.Condition fromCondition = from.getCondition();
				if (fromCondition != null) {
					hk.gov.gcis.rm.payment.datastructure.payselect.Condition toCondition;
					String testValue = fromCondition.getType();
					if (testValue == null || testValue.equalsIgnoreCase("and")) {
						toCondition = new hk.gov.gcis.rm.payment.datastructure.payselect.Condition(Condition.Type.AND);
					} else {
						toCondition = new hk.gov.gcis.rm.payment.datastructure.payselect.Condition(Condition.Type.OR);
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

		try {
			VoidPaymentRequest request = new VoidPaymentRequest();
			request.setApplicationID(applicationID);
			request.setBranchCode(branchCode);
			request.setPaymentID(paymentID);
			request.setIPAddr(InetAddress.getLocalHost().getHostAddress()); // localhost IP address for IP address
																			// checking

			//Document requestDocument = XmlUtils.createDomDocument();
			//CastorUtils.marshal(request, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(request, VoidPaymentRequest.class);

			// Log payment activity
			// String digitalOrderXML = XmlUtils.DOMtoString(requestDocument);

			/*
			 * logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(),
			 * psdo.getTransactionID(), psdo.getApplicationRefID(),
			 * IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
			 * IActivityDesc.PSDO_READY_PORTAL_SYSTEM, digitalOrderXML);
			 */

			String voidPaymentSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.VOID_PAYMENT_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, voidPaymentSoapAction,
					PropertyNames.VOID_PAYMENT_SOAP_END_POINT_PROPERTY);

			// Unmarshal VoidResultInfo
			VoidResultInfo voidPaymentResult = unmarshalVoidResponse(responseDocument);

			// Verify Void response signature
			boolean signatureOK = verifyVoid(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED);

			logger.logDebug("Call voidPaymentRequest [" + voidPaymentResult + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(paymentID + " - voidPaymentRequest() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return voidPaymentResult;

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
	 * Request to cancel payment request on EGIS Payment Server .
	 * <li>Request to cancel payment on EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <p>
	 *
	 * @param applicationID Application ID
	 * @param branchCode    Application Branch Code
	 * @param paymentID     EGIS Payment ID
	 * @return cancel result need to CancelResultInfo contains result code and
	 *         reason
	 * @throws PaymentException Occurs when send cancel request cannot be sent to
	 *                          EGIS Payment Server.
	 */
	public CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {
		logger.logDebug("Call cancelPaymentRequest [" + applicationID + "] [" + branchCode + "] [" + paymentID + "]");
		long startTime = System.currentTimeMillis();

		try {
			CancelPaymentRequest request = new CancelPaymentRequest();
			request.setApplicationID(applicationID);
			request.setBranchCode(branchCode);
			request.setPaymentID(paymentID);

			//Document requestDocument = XmlUtils.createDomDocument();
			//CastorUtils.marshal(request, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(request, CancelPaymentRequest.class);

			// Log payment activity
			// String digitalOrderXML = XmlUtils.DOMtoString(requestDocument);

			/*
			 * logger.logPaymentActivity(psdo.getApplicationID(), psdo.getBranchCode(),
			 * psdo.getTransactionID(), psdo.getApplicationRefID(),
			 * IActivityCodes.PSDO_READY_PORTAL_SYSTEM, PaymentLogger.NORMAL_PAYMENT,
			 * IActivityDesc.PSDO_READY_PORTAL_SYSTEM, digitalOrderXML);
			 */

			String cancelPaymentSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.CANCEL_PAYMENT_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, cancelPaymentSoapAction,
					PropertyNames.CANCEL_PAYMENT_SOAP_END_POINT_PROPERTY);

			// Unmarshal CancelResultInfo
			CancelPaymentResponse cancelPaymentResponse = unmarshalCancelResponse(responseDocument);

			// Verify Cancel response signature
			boolean signatureOK = verifyCancel(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED);

			CancelResultInfo cancelPaymentResult = new CancelResultInfo(cancelPaymentResponse.getResultCode(),
					cancelPaymentResponse.getReason());

			PSDR psdr = cancelPaymentResponse.getPSDR();

			if (psdr != null) {
				StringWriter responseWriter = new StringWriter();
				//CastorUtils.marshal(cancelPaymentResponse, responseWriter);
				//String rawUnsignedPSDR = responseWriter.toString();
				String rawUnsignedPSDR = SoapUtils.jaxbToXml(cancelPaymentResponse, CancelPaymentResponse.class);
				String psdrSignature = XmlUtils.DOMtoString(responseDocument);
				Date psdrSignGenDateTime = getSignatureDate(responseDocument, CANCEL_SIGNATURE_ID);

				PSDRStatusInfo psdrStatusInfo = new PSDRStatusInfo(copyFrom(cancelPaymentResponse.getPSDR()),
						rawUnsignedPSDR, psdrSignature, psdrSignGenDateTime);

				cancelPaymentResult.setPsdrStatusInfo(psdrStatusInfo);
			}

			logger.logDebug("Call cancelPaymentRequest [" + cancelPaymentResult + "] -- END");

			long endTime = System.currentTimeMillis();
			if (logPerfStat) {
				logger.logInfo(paymentID + " - cancelPaymentRequest() perf stat : " + startTime + "," + endTime + ","
						+ (endTime - startTime));
			}
			return cancelPaymentResult;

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
	 * Submit FPS order request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create FPS order request</li>
	 * <li>Submit FPS order request to EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <li>Verify FPS order Signature</li>
	 * <li>Verify FPS order details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID    Transaction ID
	 * @param applicationID    Application ID
	 * @param branchCode       Application Branch Code
	 * @param applicationRefID Application reference ID
	 * @param currencyCode     ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount    Payment Amount (in cents) (e.g. 12.80)
	 * @param locale           Application locale. Accepted constants are
	 *                         <code>Locale.ENGLISH</code>,
	 *                         <code>Locale.TRADITIONAL_CHINESE</code>,
	 *                         <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue   Pay Option Value
	 * @return Payment Request Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse
	 * @throws PaymentException Occurs when send payment request cannot be sent to
	 *                          EGIS Payment Server.
	 */
	public FPSOrderResponse submitFPSOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			throws PaymentException {
		try {
			logger.logDebug("Call submitFPSOrderRequest " + "[" + transactionID + "]" + "[" + applicationID + "]" + "["
					+ branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode + "]" + "[" + paymentAmount
					+ "]" + "[" + locale + "] -- BEGIN");

			long startTime = System.currentTimeMillis();

			FPSOrder fpsOrder = new FPSOrder();
			fpsOrder.setTransactionID(transactionID);
			fpsOrder.setApplicationID(applicationID);
			fpsOrder.setBranchCode(branchCode);
			fpsOrder.setApplicationRefID(applicationRefID);
			fpsOrder.setCurrencyCode(currencyCode);
			//fpsOrder.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
			fpsOrder.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			fpsOrder.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			fpsOrder.setPayOptionValue(payOptionValue);
			fpsOrder.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			fpsOrder.setFPSOrderGenDateTime(new Date());
			//fpsOrder.setNotificationID(Long.parseLong(runtimeProperties.getProperty(FPS_NOTIFICATION_ID, "1")));
			fpsOrder.setNotificationID(new BigInteger(runtimeProperties.getProperty(FPS_NOTIFICATION_ID, "1")));

			// Validate FPSOrder
			PaymentValidator.checkFPSOrderDataFormat(fpsOrder);

			// Create fps order request
			SendFPSOrderRequest sendFPSOrderRequest = new SendFPSOrderRequest();
			sendFPSOrderRequest.setVersion(PAYMENT_CLIENT_KIT_VERSION);
			sendFPSOrderRequest.setFPSOrder(fpsOrder);

			//Document requestDocument = XmlUtils.createDomDocument();
			//CastorUtils.marshal(sendFPSOrderRequest, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(sendFPSOrderRequest, SendFPSOrderRequest.class);

			String fpsOrderXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity(fpsOrder.getApplicationID(), fpsOrder.getBranchCode(),
					fpsOrder.getTransactionID(), fpsOrder.getApplicationRefID(),
					IActivityCodes.FPS_ORDER_READY_PORTAL_SYSTEM, PaymentLogger.FPS_PAYMENT,
					IActivityDesc.FPS_ORDER_READY_PORTAL_SYSTEM, fpsOrderXML);

			String submitFPSOrderRequestSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.SUBMIT_FPS_ORDER_REQUEST_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, submitFPSOrderRequestSoapAction,
					PropertyNames.SUBMIT_FPS_ORDER_REQUEST_SOAP_END_POINT_PROPERTY);

			FPSOrderResponse returnValue = new FPSOrderResponse();
			returnValue.setFPSOrderResponseSignature(XmlUtils.DOMtoString(responseDocument));
			returnValue.setFPSOrderResponseSignGenDateTime(getSignatureDate(responseDocument, FPSOR_SIGNATURE_ID));

			// Unmarshal FPSOR
			SendFPSOrderResponse sendFPSOrderResponse = unmarshalFPSOrder(responseDocument);

			fpsOrder = sendFPSOrderResponse.getFPSOrder();
			String signatureInString = XmlUtils.DOMtoString(responseDocument);
			logger.logPaymentActivity(fpsOrder.getApplicationID(), fpsOrder.getBranchCode(),
					fpsOrder.getTransactionID(), fpsOrder.getApplicationRefID(),
					IActivityCodes.FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, PaymentLogger.FPS_PAYMENT,
					IActivityDesc.FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, signatureInString);

			//StringWriter responseWriter = new StringWriter();
			//CastorUtils.marshal(sendFPSOrderResponse, responseWriter);
			//String rawUnsignedPSDO = responseWriter.toString();
			String rawUnsignedPSDO = SoapUtils.jaxbToXml(sendFPSOrderResponse, SendFPSOrderResponse.class);
			returnValue.setRawUnsignedFPSOrderResponse(rawUnsignedPSDO);

			// Verify FPSOR signature
			boolean signatureOK = verifyFPSOR(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED);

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
		}
	}

	/**
	 * Submit LDW order request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create LDW order request</li>
	 * <li>Submit LDW order request to EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <li>Verify LDW order Signature</li>
	 * <li>Verify LDW order details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID    Transaction ID
	 * @param applicationID    Application ID
	 * @param branchCode       Application Branch Code
	 * @param applicationRefID Application reference ID
	 * @param currencyCode     ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount    Payment Amount (in cents) (e.g. 12.80)
	 * @param locale           Application locale. Accepted constants are
	 *                         <code>Locale.ENGLISH</code>,
	 *                         <code>Locale.TRADITIONAL_CHINESE</code>,
	 *                         <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue   Pay Option Value
	 * @return Payment Request Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse
	 * @throws PaymentException Occurs when send payment request cannot be sent to
	 *                          EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			throws PaymentException {
		return submitLDWOrderRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode,
				paymentAmount, locale, payOptionValue, null);
	}

	/**
	 * Submit LDW order request to EGIS Payment Server .
	 * <p>
	 * <ol>
	 * <li>Create LDW order request</li>
	 * <li>Submit LDW order request to EGIS Payment Server via EGIS messaging
	 * service</li>
	 * <li>Verify LDW order Signature</li>
	 * <li>Verify LDW order details</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID    Transaction ID
	 * @param applicationID    Application ID
	 * @param branchCode       Application Branch Code
	 * @param applicationRefID Application reference ID
	 * @param currencyCode     ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount    Payment Amount (in cents) (e.g. 12.80)
	 * @param locale           Application locale. Accepted constants are
	 *                         <code>Locale.ENGLISH</code>,
	 *                         <code>Locale.TRADITIONAL_CHINESE</code>,
	 *                         <code>Locale.SIMPLIFIED_CHINESE</code>
	 * @param payOptionValue   Pay Option Value
	 * @param customParam      custom parameter, e.g. User IP for WeChatPay-Web,
	 *                         Redirection URL UnionPay-Web
	 * @return Payment Request Response in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse
	 * @throws PaymentException Occurs when send payment request cannot be sent to
	 *                          EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String customParam) throws PaymentException {
		try {
			logger.logDebug("Call submitLDWOrderRequest " + "[" + transactionID + "]" + "[" + applicationID + "]" + "["
					+ branchCode + "]" + "[" + applicationRefID + "]" + "[" + currencyCode + "]" + "[" + paymentAmount
					+ "]" + "[" + locale + "]" + "[" + payOptionValue + "]" + "[" + customParam + "]" + "  -- BEGIN");

			long startTime = System.currentTimeMillis();

			LDWOrder ldwOrder = new LDWOrder();
			ldwOrder.setTransactionID(transactionID);
			ldwOrder.setApplicationID(applicationID);
			ldwOrder.setBranchCode(branchCode);
			ldwOrder.setApplicationRefID(applicationRefID);
			ldwOrder.setCurrencyCode(currencyCode);
			//ldwOrder.setPaymentAmount(Helper.getMultipliedPaymentAmount(paymentAmount));
			ldwOrder.setPaymentAmount(BigInteger.valueOf(Helper.getMultipliedPaymentAmount(paymentAmount)));
			ldwOrder.setLocale(locale == null ? ILocaleCodes.EN : locale.toString());
			ldwOrder.setPayOptionValue(payOptionValue);
			ldwOrder.setIPAddr(InetAddress.getLocalHost().getHostAddress());
			ldwOrder.setLDWOrderGenDateTime(new Date());
			//ldwOrder.setNotificationID(Long.parseLong(runtimeProperties.getProperty(LDW_NOTIFICATION_ID, "1")));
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

			//Document requestDocument = XmlUtils.createDomDocument();
			//CastorUtils.marshal(sendLDWOrderRequest, requestDocument);
			Document requestDocument = SoapUtils.jaxbToDocument(sendLDWOrderRequest, SendLDWOrderRequest.class);

			String ldwOrderXML = XmlUtils.DOMtoString(requestDocument);

			logger.logPaymentActivity(ldwOrder.getApplicationID(), ldwOrder.getBranchCode(),
					ldwOrder.getTransactionID(), ldwOrder.getApplicationRefID(),
					IActivityCodes.LDW_ORDER_READY_PORTAL_SYSTEM, PaymentLogger.LDW_PAYMENT,
					IActivityDesc.LDW_ORDER_READY_PORTAL_SYSTEM, ldwOrderXML);

			String submitLDWOrderRequestSoapAction = PropertiesUtils.getMandatoryProperty(runtimeProperties,
					PropertyNames.SUBMIT_LDW_ORDER_REQUEST_SOAP_ACTION_PROPERTY);

			// Send message to EGIS messaging service
			Document responseDocument = sendSOAPMessage(requestDocument, submitLDWOrderRequestSoapAction,
					PropertyNames.SUBMIT_LDW_ORDER_REQUEST_SOAP_END_POINT_PROPERTY);

			LDWOrderResponse returnValue = new LDWOrderResponse();
			returnValue.setLDWOrderResponseSignature(XmlUtils.DOMtoString(responseDocument));
			returnValue.setLDWOrderResponseSignGenDateTime(getSignatureDate(responseDocument, LDWOR_SIGNATURE_ID));

			// Unmarshal LDWOR
			SendLDWOrderResponse sendLDWOrderResponse = unmarshalLDWOrder(responseDocument);

			ldwOrder = sendLDWOrderResponse.getLDWOrder();
			String signatureInString = XmlUtils.DOMtoString(responseDocument);
			logger.logPaymentActivity(ldwOrder.getApplicationID(), ldwOrder.getBranchCode(),
					ldwOrder.getTransactionID(), ldwOrder.getApplicationRefID(),
					IActivityCodes.LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, PaymentLogger.LDW_PAYMENT,
					IActivityDesc.LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM, signatureInString);

			//StringWriter responseWriter = new StringWriter();
			//CastorUtils.marshal(sendLDWOrderResponse, responseWriter);
			//String rawUnsignedPSDO = responseWriter.toString();
			String rawUnsignedPSDO = SoapUtils.jaxbToXml(sendLDWOrderResponse, SendLDWOrderResponse.class);
			returnValue.setRawUnsignedLDWOrderResponse(rawUnsignedPSDO);

			// Verify LDWOR signature
			boolean signatureOK = verifyLDWOR(responseDocument);
			if (!signatureOK)
				throw new PaymentException(IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED,
						IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED);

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
		}
	}

	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage Request message
	 * @return Payment Notification Request in a form of
	 *         hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
	 * @throws PaymentException Occurs when payment notification request cannot be
	 *                          processed normally.
	 */
	public PSDRStatusInfo processPaymentNotificationRequest(Object requestMessage) throws PaymentException {
		logger.logDebug(
				"Call processPaymentNotificationRequest with requestMessage[" + requestMessage + "]" + "-- BEGIN");
		throw new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, "Not supported");// SOAP is not supported
	}

	/**
	 * Retrieve FPS QR Code
	 * 
	 * @param fpsOrderResponseString Signed FPS Order Response
	 * @return FPS QR Code
	 * @throws Exception
	 */
	public String retrieveFPSQRCode(String fpsOrderResponseString) throws Exception {
		logger.logDebug("Call retrieveFPSQRCode " + "[" + fpsOrderResponseString + "] -- BEGIN");
		logger.logPaymentActivity("", "", "", "", IActivityCodes.FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM,
				PaymentLogger.FPS_PAYMENT, IActivityDesc.FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM,
				fpsOrderResponseString);
		SendFPSOrderResponse sendFPSOrderResponse = null;
		try {
			Document doc = XmlUtils.createDomDocument(fpsOrderResponseString);
			if (doc == null) {
				throw new PaymentException(IErrorCodes.INVALID_FPSDO_XML_FORMAT, IErrorDesc.INVALID_FPSDO_XML_FORMAT);
			}
			sendFPSOrderResponse = unmarshalFPSOrder(doc);
		} catch (Exception ex) {
			if (ex instanceof PaymentException) {
				throw ex;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				throw pe;
			}
		}
		logger.logDebug("Call retrieveFPSQRCode " + "[" + fpsOrderResponseString + "] -- END");
		return sendFPSOrderResponse.getFPSQRCode();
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
	 * Verify WS request or response.
	 *
	 * @param signedContent Signed request or response to be verified
	 * @param signatureID   Signature ID
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature verification in
	 *                   Key Services Module
	 */
	public boolean verifySignature(Object signedContent, String signatureID) throws Exception {
		return verifyXML((Document) signedContent, signatureID);
	}

	/**
	 * Get string content of a WS response object.
	 *
	 * @param object WS response object
	 * @return String string content is returned
	 * @throws Exception Occurs when retrieving the content
	 */
	public String getContent(Object object) throws Exception {
		return XmlUtils.DOMtoString((Document) object);
	}

	/**
	 * Get WS type.
	 *
	 * @return String WS type is returned
	 */
	public String getWSType() {
		return WEBSERVICE_TYPE_SOAP;
	}

	/**
	 * Create and return the Messaging Client Kit object.
	 *
	 * @param runtimeProperties Runtime properties
	 * @return Messaging Client Kit object
	 * @throws Exception Occurs when unexpected exception occur.
	 *
	 */
	public abstract MessagingClient getMessagingClient(Properties runtimeProperties) throws Exception;
}
