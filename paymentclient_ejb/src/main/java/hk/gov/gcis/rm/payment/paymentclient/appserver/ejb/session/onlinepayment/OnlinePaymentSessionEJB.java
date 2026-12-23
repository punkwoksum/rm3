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

import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import hk.gov.gcis.rm.payment.jaxb.common.FPSOrder;
import hk.gov.gcis.rm.payment.jaxb.common.LDWOrder;
import hk.gov.gcis.rm.payment.jaxb.common.PSDO;
import hk.gov.gcis.rm.payment.jaxb.common.PSDR;
import hk.gov.gcis.rm.payment.jaxb.paymentnotification.PaymentNotificationRequest;
import hk.gov.gcis.rm.payment.jaxb.paymentnotification.PaymentNotificationResponse;
import hk.gov.gcis.rm.payment.jaxb.receivepaymentresult.ReceiveDigitalReceiptResponse;
import hk.gov.gcis.rm.payment.jaxb.submitfpsorderrequest.SendFPSOrderResponse;
import hk.gov.gcis.rm.payment.jaxb.submitldworderrequest.SendLDWOrderResponse;
import hk.gov.gcis.rm.payment.jaxb.submitpaymentrequest.SendDigitalOrderResponse;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.PaymentSessionBeanBase;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.exception.VerifyTokenFailedException;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.Psdo;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment.IOnlinePaymentDAO;
import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.IPayNotificationCodes;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.ComparisonUtils;
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;

/**
 * Implementation to perform online payment business logic.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.36  2017/08/22 08:16:50  marcus
 * <br/>store can_retry and reject_reason into pa_pos_pay_tran
 * <br/>
 * <br/>Revision 1.35  2017/08/18 02:24:37  marcus
 * <br/>loop for all subType
 * <br/>
 * <br/>Revision 1.34  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.33  2017/06/13 09:22:03  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>
 * <br/>Revision 1.31.2.7  2017/04/28 09:28:28  marcus
 * <br/>add selectedChannelType and selectedSubType
 * <br/>
 * <br/>Revision 1.31.2.6  2017/04/25 03:57:42  marcus
 * <br/>remove the preference payment method code
 * <br/>
 * <br/>Revision 1.31.2.5  2017/04/20 08:24:01  marcus
 * <br/>check application id and branch id with database record
 * <br/>
 * <br/>Revision 1.31.2.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.31.2.3  2017/03/28 11:29:15  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.31.2.2  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.31.2.1  2017/03/21 02:57:07  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.31  2014/10/09 09:37:56  kai
 * <br/>Align JPA beans property names to that of old RM entity beans
 * <br/>
 * <br/>Revision 1.30  2014/08/28 08:11:37  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.29  2014/08/27 10:44:28  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.28  2014/08/26 05:17:46  lawman
 * <br/>to castor 1.3.3
 * <br/>
 * <br/>Revision 1.27  2014/08/01 10:58:54  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.26  2014/02/27 08:59:47  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.25  2014/02/12 08:24:29  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.24  2014/02/06 10:24:31  kai
 * <br/>Modeling of derived identities changed to adhere to the JPA specification.
 * <br/>
 * <br/>Revision 1.23  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.22  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.21.2.2  2007/07/31 09:43:44  stanley
 * <br/>fix: use payment server returned psdr date time instead of sysdate
 * <br/>
 * <br/>Revision 1.21.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.21  2006/12/27 07:26:26  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.20  2006/12/21 08:44:27  alexis
 * <br/>Supports multiple endpoints
 * <br/>
 * <br/>Revision 1.19  2006/10/26 06:54:26  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.18  2006/10/18 07:47:38  alexis
 * <br/>Bug fix:
 * <br/>Use hk.gov.gcis.rm.common.utils.XmlUtils.createDomDocument() to create namespace aware document.
 * <br/>Remove org.apache.axis.utils.XMLUtils.newDocument() method because it is not namespace aware
 * <br/>
 * <br/>Revision 1.17  2006/10/16 02:36:51  alexis
 * <br/>remove redundant  packages
 * <br/>
 * <br/>Revision 1.16  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.15  2006/08/07 07:18:42  alexis
 * <br/>Add signature verification support
 * <br/>
 * <br/>Revision 1.14  2006/06/28 04:06:31  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.13  2006/06/27 12:34:25  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.12  2006/06/20 04:11:23  alexis
 * <br/>Add new payment client method
 * <br/>
 * <br/>Revision 1.11  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.10  2006/06/09 10:57:00  alexis
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.9  2006/06/09 08:34:55  alexis
 * <br/>Revise payment source
 * <br/>
 * <br/>Revision 1.8  2006/06/08 11:18:59  alexis
 * <br/>Bug fix
 * <br/>
 * <br/>Revision 1.7  2006/06/08 04:17:06  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.5  2006/05/17 12:43:07  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 *          <br>
 *          <br>
 */
@Stateless(name = "OnlinePaymentSessionEJB")
@PermitAll
@RunAs("keyservice_readonly")
public class OnlinePaymentSessionEJB extends PaymentSessionBeanBase implements ILocalOnlinePaymentSession, IOnlinePaymentSession {

	/**
	 * Logger used by online payment session bean.
	 */
	private static final PaymentLogger logger = PaymentLogger.getLogger(OnlinePaymentSessionEJB.class);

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
   * @return Payment server redirect URL is returned.
   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
 	 */
	  public String submitPaymentRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL, List<String> prefPaymentMethodList)
			    throws PaymentException {
		  
		try {
			//Check if application ID and branch code are correct
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_ID,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_ID, applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_BRANCH_CODE,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_BRANCH_CODE, branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			//Call payment client kit to submit payment request
		      PSDOStatusInfo psdoStatusInfo = paymentClientKit.submitPaymentRequest(transactionID, applicationID, branchCode,
		    	        applicationRefID, currencyCode, paymentAmount, locale, returnURL, prefPaymentMethodList);

			//Compare PSDO details
			ComparisonUtils.compare(applicationID, psdoStatusInfo.getPSDO().getApplicationID());
			ComparisonUtils.compare(branchCode, psdoStatusInfo.getPSDO().getBranchCode());
			ComparisonUtils.compare(PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount),
					PaymentAmountFormatter.getMultipliedPaymentAmount(psdoStatusInfo.getPSDO().getPaymentAmount()));
			ComparisonUtils.compare(transactionID, psdoStatusInfo.getPSDO().getTransactionID());
			ComparisonUtils.compare(applicationRefID, psdoStatusInfo.getPSDO().getApplicationRefID());
			ComparisonUtils.compare(returnURL, psdoStatusInfo.getPSDO().getReturnURL());

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(psdoStatusInfo.getRawUnsignedPSDO());

			//Data Unmarshalling (SendDigitalOrderResponse)
			SendDigitalOrderResponse sendDigitalOrderResponse = SoapUtils.documentToJaxb(rawDocument, SendDigitalOrderResponse.class);

			//Create payment transaction
			PayTran payTran = createPaymentTran(sendDigitalOrderResponse);

			//Create payment token and signature, signature generation time
			createPSDO(sendDigitalOrderResponse, psdoStatusInfo, payTran);

			return psdoStatusInfo.getPaymentServerRedirectURL();

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}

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
	   * @param payOptionValue         Payment Option Value
	   * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
	 
	   * @return Payment server redirect URL is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	   */
	@Override
	public String submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			String payOptionValue) 
					throws PaymentException {

		try {
			//Check if application ID and branch code are correct
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
				logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_ID,
						PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_ID, applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
				logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_BRANCH_CODE,
						PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_BRANCH_CODE, branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			//Call payment client kit to submit payment request
			PSDOStatusInfo psdoStatusInfo = paymentClientKit.submitPaymentRequest(transactionID, applicationID, branchCode, 
					applicationRefID, currencyCode, paymentAmount, locale, returnURL, payOptionValue);

			//Compare PSDO details
			ComparisonUtils.compare(applicationID, psdoStatusInfo.getPSDO().getApplicationID());
			ComparisonUtils.compare(branchCode, psdoStatusInfo.getPSDO().getBranchCode());
			ComparisonUtils.compare(PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount),
					PaymentAmountFormatter.getMultipliedPaymentAmount(psdoStatusInfo.getPSDO().getPaymentAmount()));
			ComparisonUtils.compare(transactionID, psdoStatusInfo.getPSDO().getTransactionID());
			ComparisonUtils.compare(applicationRefID, psdoStatusInfo.getPSDO().getApplicationRefID());
			ComparisonUtils.compare(returnURL, psdoStatusInfo.getPSDO().getReturnURL());

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(psdoStatusInfo.getRawUnsignedPSDO());

			//Data Unmarshalling (SendDigitalOrderResponse)
			SendDigitalOrderResponse sendDigitalOrderResponse = SoapUtils.documentToJaxb(rawDocument, SendDigitalOrderResponse.class);

			//Create payment transaction
			PayTran payTran = createPaymentTran(sendDigitalOrderResponse);

			//Create payment token and signature, signature generation time
			createPSDO(sendDigitalOrderResponse, psdoStatusInfo, payTran);

			return psdoStatusInfo.getPaymentServerRedirectURL();

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}

	  /**
	   * Receive PSDR from EGIS Payment Server (through EGIS messaging)
	   * <p>
	   * <ol>
	   * <li>Receive PSDR by sending enquiry request to EGIS Payment Server through EGIS messaging api.</li>
	   * </ol>
	   *
	   * @param transactionID          Transaction ID
	   * @param receiptToken           Receipt token
	   * @return Signed PSDR is returned.
	   * @throws PaymentException Occurs when payment result cannot be sent to EGIS Payment Server.
	   */
	public hk.gov.gcis.rm.payment.datastructure.PSDR receivePaymentResult(String transactionID, String receiptToken) 
			throws PaymentException {

		try {

			//Call payment client kit to receive payment result
			PSDRStatusInfo psdrStatusInfo = paymentClientKit.receivePaymentResult(transactionID, receiptToken);

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(psdrStatusInfo.getRawUnsignedPSDR());

			//Data Unmarshalling (ReceiveDigitalReceiptResponse)
			ReceiveDigitalReceiptResponse receiveDigitalReceiptResponse = SoapUtils.documentToJaxb(rawDocument, ReceiveDigitalReceiptResponse.class);

			//Update selected FI, payment method and payment status and PSDR fields
			PayTran payTran = updatePaymentTran(receiveDigitalReceiptResponse.getPSDR());

			//Create PSDR
			createPSDR(receiptToken, psdrStatusInfo, payTran);

			//Create payment transaction summary page
			createPaymentTranSummary(receiveDigitalReceiptResponse.getPSDR(), payTran);

			return psdrStatusInfo.getPSDR();

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
		        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);

				logError("System Exception", pe);
				throw pe;
			}
		}
	}

	  /**
	   * Retrieve available payment method list from Portal System.
	   * <p>
	   * <ol>
	   * <li>Get available payment method list from Portal System database.</li>
	   * </ol>
	   *
	   * @param applicationID Application ID
	   * @param branchCode Application branch code
	   * @param currencyCode Currency code
	   * @return List of available payment method is returned.
	   * @throws PaymentException Occurs when fails to retrieve payment methods from database.
	   */
	public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode)
			throws PaymentException {

		try {

			return m_onlinePaymentDAO.getAvailablePaymentMethodList(applicationID, branchCode, currencyCode);

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			//For other exception, treat it as system exception
			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
			logError("System Exception", pe);
			throw pe;
		}
	}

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
					throws PaymentException {

		try {

			return m_onlinePaymentDAO.getAvailablePaymentMethodList(applicationID, branchCode, currencyCode, paymentAmt);

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			//For other exception, treat it as system exception
			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
			logError("System Exception", pe);
			throw pe;
		}
	}

	  /**
	   * Retrieve payment methods and their availability status from Portal System.
	   *
	   * @param applicationID         Application ID
	   * @param branchCode            Application branch Code
	   * @return Mapping of payment method code and its corresponding availability status is returned
	   * @throws PaymentException Occurs when fails to retrieve payment methods and availability status from database.
	   */
	public Map<String, String> getPaymentMethodStatusMap(String applicationID, String branchCode)
			throws PaymentException {

		try {
			Map<String, String> paymentMethodStatusMap = new HashMap<String, String>();

			List<Object[]> paymentMethodStatusList = m_onlinePaymentDAO.getPaymentMethodStatusList(applicationID, branchCode);

			if (paymentMethodStatusList != null) {

				for (int i = 0; i < paymentMethodStatusList.size(); i++) {

					Object[] paymentMethodStatus = paymentMethodStatusList.get(i);
					String paymentMethodCode = (String) paymentMethodStatus[0];
					Character activeInd = (Character) paymentMethodStatus[1];
					Date paymentMethodStartDt = (Date) paymentMethodStatus[2];
					Date paymentMethodEndDt = (Date) paymentMethodStatus[3];
					Date now = new Date();

					if (activeInd.charValue() == 'Y'
							&& ((now.equals(paymentMethodStartDt) || now.after(paymentMethodStartDt))
									&& (now.equals(paymentMethodEndDt) || now.before(paymentMethodEndDt)))) {
						paymentMethodStatusMap.put(paymentMethodCode, "Y");
					} else {
						String previousValue = paymentMethodStatusMap.get(paymentMethodCode);
						if (previousValue != null && previousValue.equalsIgnoreCase("Y")) {
							//same payment method provided by other FI is available, no need to set value to "N"
						} else {
							paymentMethodStatusMap.put(paymentMethodCode, "N");
						}
					}

				}
			}

			return paymentMethodStatusMap;

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			//For other exception, treat it as system exception
			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
			logError("System Exception", pe);
			throw pe;
		}

	}

//	  /**
//	   * Get a list of preferred receive payment result application url.
//	   *
//	   * @param transactionID Transaction ID
//	   * @return List of preferred receive payment result application url is returned
//	   * @throws PaymentException Occurs when fails to retrieve preferred receive payment result application url from database.
//	   */
//	public List<String> getPrefReceivePaymentResultEndpointList(String transactionID) 
//			throws PaymentException {
//		try {
//
//			return m_onlinePaymentDAO.getPrefReceivePaymentResultApplicationUrlList(transactionID);
//
//		} catch (Exception ex) {
//
//			m_sessionContext.setRollbackOnly();
//
//			//For other exception, treat it as system exception
//			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
//			logError("System Exception", pe);
//			throw pe;
//		}
//	}

	private PayTran createPaymentTran(SendDigitalOrderResponse sendDigitalOrderResponse)
            throws Exception {

		PayTran payTran = new PayTran();

		PSDO psdo = sendDigitalOrderResponse.getPSDO();
		payTran.setApplicationID(psdo.getApplicationID());
		payTran.setBranchCode(psdo.getBranchCode());
		payTran.setTransactionID(psdo.getTransactionID());
		payTran.setApplicationRefID(psdo.getApplicationRefID());
		payTran.setCurrencyCode(psdo.getCurrencyCode());
		payTran.setPaymentAmount(psdo.getPaymentAmount().intValue());
		payTran.setLocale(psdo.getLocale());
		payTran.setReturnURL(psdo.getReturnURL());
		payTran.setIpAddr(psdo.getIPAddr());

		//Preferred payment method list
		PSDO.PrefPaymentMethodList prefPaymentMethodList = psdo.getPrefPaymentMethodList();

		StringBuilder prefPaymentMethodStr = new StringBuilder();

		if (prefPaymentMethodList != null) {
			List<String> prefPaymentMethods = prefPaymentMethodList.getPrefPaymentMethod();

			if (prefPaymentMethods != null) {
				for (int i = 0; i < prefPaymentMethods.size(); i++) {
					if (i == prefPaymentMethods.size()- 1) {
						prefPaymentMethodStr.append(prefPaymentMethods.get(i));
					} else {
						prefPaymentMethodStr.append(prefPaymentMethods.get(i)).append(",");
					}
				}
			}
		}
		payTran.setPrefPaymentMethodList(prefPaymentMethodStr.toString());
		payTran.setPsdoGenDateTime(psdo.getPSDOGenDateTime());
		payTran.setPaymentStatus(IPaymentStatus.IN_PROGRESS);
		payTran.setAttemptNo(getNextAttemptNoByTranID(psdo.getTransactionID()));
		payTran.setRecoveryRetryCount(0);
		payTran.setCreateDateTime(new Date());
		payTran.setExportStatus("PEND");
		payTran.setReconStatus("PN");
		payTran.setPaymentID(sendDigitalOrderResponse.getPaymentID());
		payTran.setCanRetry(0);

		StringBuilder availPaymentMethodStr = new StringBuilder();
		SendDigitalOrderResponse.AvailPaymentMethodList availPaymentMethodList = sendDigitalOrderResponse.getAvailPaymentMethodList();
		if (availPaymentMethodList != null) {
            List<String> availPaymentMethods = availPaymentMethodList.getAvailPaymentMethod();

			if (availPaymentMethods != null) {
				for (int i = 0; i < availPaymentMethods.size(); i++) {
					if (i == availPaymentMethods.size() - 1) {
						availPaymentMethodStr.append(availPaymentMethods.get(i));
					} else {
						availPaymentMethodStr.append(availPaymentMethods.get(i)).append(",");
					}
				}
			}
		}
		payTran.setAvailPaymentMethodList(availPaymentMethodStr.toString());

		//Preferred payment server site ID list
		StringBuilder prefPaymentServerSiteIDStr = new StringBuilder();
		SendDigitalOrderResponse.PrefPaymentServerSiteIDList prefPaymentServerSiteIDList = sendDigitalOrderResponse.getPrefPaymentServerSiteIDList();
		if (prefPaymentServerSiteIDList != null) {
			List<String> prefPaymentServerSites = prefPaymentServerSiteIDList.getPrefPaymentServerSiteID();

			if (prefPaymentServerSites != null) {
				for (int i = 0; i < prefPaymentServerSites.size(); i++) {
					if (i == prefPaymentServerSites.size() - 1) {
						prefPaymentServerSiteIDStr.append(prefPaymentServerSites.get(i));
					} else {
						prefPaymentServerSiteIDStr.append(prefPaymentServerSites.get(i)).append(",");
					}
				}
			}
		}
		payTran.setPrefPaymentServerSiteIDList(prefPaymentServerSiteIDStr.toString());

		m_entityManager.persist(payTran);

		return payTran;
	}
	
	private PayTran createPaymentTran(SendFPSOrderResponse sendFPSOrderResponse, IChannelType selectedChannelType,
                                      ISubType selectedSubType)
            throws Exception {

		PayTran payTran = new PayTran();

		FPSOrder fpsOrder = sendFPSOrderResponse.getFPSOrder();
		payTran.setApplicationID(fpsOrder.getApplicationID());
		payTran.setBranchCode(fpsOrder.getBranchCode());
		payTran.setTransactionID(fpsOrder.getTransactionID());
		payTran.setApplicationRefID(fpsOrder.getApplicationRefID());
		payTran.setCurrencyCode(fpsOrder.getCurrencyCode());
		payTran.setPaymentAmount(fpsOrder.getPaymentAmount().intValue());
		payTran.setLocale(fpsOrder.getLocale());
		payTran.setReturnURL("N/A");
		payTran.setIpAddr(fpsOrder.getIPAddr());

		payTran.setPsdoGenDateTime(fpsOrder.getFPSOrderGenDateTime());
		payTran.setPaymentStatus(sendFPSOrderResponse.getPaymentStatus());
		payTran.setAttemptNo(getNextAttemptNoByTranID(fpsOrder.getTransactionID()));
		payTran.setRecoveryRetryCount(0);
		payTran.setCreateDateTime(new Date());
		payTran.setExportStatus("PEND");
		payTran.setReconStatus("PN");
		String paymentId = sendFPSOrderResponse.getPaymentID();
		payTran.setPaymentID(paymentId);
		payTran.setCanRetry(0);
		payTran.setPrefPaymentServerSiteIDList("");
		if (paymentId != null && paymentId.length() > 1) {
			payTran.setPrefPaymentServerSiteIDList(paymentId.substring(0, 1));
		}
		if (selectedChannelType != null) {
			payTran.setSelectedChannelType(selectedChannelType.getFriendlyName());
		}
		if (selectedSubType != null) {
			payTran.setSelectedSubType(selectedSubType.getFriendlyName());
		}
		
		payTran.setPrefPaymentMethodList("");
		payTran.setAvailPaymentMethodList("");
		
		String payOptions = fpsOrder.getPayOptionValue();
		if (payOptions != null) {
			String[] payOption = payOptions.split(",");
			if (payOption.length > 1) {
				payTran.setPrefPaymentMethodList(payOption[0]);
				payTran.setAvailPaymentMethodList(payOption[0]);
			}
		}
		
		PSDR psdr = sendFPSOrderResponse.getPSDR();
		if (psdr != null) {
			payTran.setSelectedFiCode(psdr.getSelectedFICode());
			payTran.setSelectedPaymentMethodCode(psdr.getSelectedPaymentMethodCode());
			payTran.setMerchantID(psdr.getMerchantID());
			payTran.setBrandName(psdr.getBrandName());
			payTran.setResponseCode(psdr.getResponseCode());
			payTran.setFiLinkKey(psdr.getFILinkKey());
			payTran.setFiTraceKey(psdr.getFITraceKey());
			payTran.setPsdrGenDateTime(psdr.getPSDRGenDateTime());
			if(psdr.isCanRetry()){
				payTran.setCanRetry(1);
			}
			payTran.setRejectReason(psdr.getRejectReason());
		}

		m_entityManager.persist(payTran);

		return payTran;
	}
	
	private PayTran createPaymentTran(SendLDWOrderResponse sendLDWOrderResponse, IChannelType selectedChannelType,
                                      ISubType selectedSubType)
            throws Exception {

		PayTran payTran = new PayTran();

		LDWOrder ldwOrder = sendLDWOrderResponse.getLDWOrder();
		payTran.setApplicationID(ldwOrder.getApplicationID());
		payTran.setBranchCode(ldwOrder.getBranchCode());
		payTran.setTransactionID(ldwOrder.getTransactionID());
		payTran.setApplicationRefID(ldwOrder.getApplicationRefID());
		payTran.setCurrencyCode(ldwOrder.getCurrencyCode());
		payTran.setPaymentAmount(ldwOrder.getPaymentAmount().intValue());
		payTran.setLocale(ldwOrder.getLocale());
		payTran.setReturnURL("N/A");
		payTran.setIpAddr(ldwOrder.getIPAddr());

		payTran.setPsdoGenDateTime(ldwOrder.getLDWOrderGenDateTime());
		payTran.setPaymentStatus(sendLDWOrderResponse.getPaymentStatus());
		payTran.setAttemptNo(getNextAttemptNoByTranID(ldwOrder.getTransactionID()));
		payTran.setRecoveryRetryCount(0);
		payTran.setCreateDateTime(new Date());
		payTran.setExportStatus("PEND");
		payTran.setReconStatus("PN");
		String paymentId = sendLDWOrderResponse.getPaymentID();
		payTran.setPaymentID(paymentId);
		payTran.setCanRetry(0);
		payTran.setPrefPaymentServerSiteIDList("");
		if (paymentId != null && paymentId.length() > 1) {
			payTran.setPrefPaymentServerSiteIDList(paymentId.substring(0, 1));
		}
		if (selectedChannelType != null) {
			payTran.setSelectedChannelType(selectedChannelType.getFriendlyName());
		}
		if (selectedSubType != null) {
			payTran.setSelectedSubType(selectedSubType.getFriendlyName());
		}
		payTran.setPrefPaymentMethodList("");
		payTran.setAvailPaymentMethodList("");
		
		String payOptions = ldwOrder.getPayOptionValue();
		if (payOptions != null) {
			String[] payOption = payOptions.split(",");
			if (payOption.length > 1) {
				payTran.setPrefPaymentMethodList(payOption[0]);
				payTran.setAvailPaymentMethodList(payOption[0]);
			}
		}
		
		PSDR psdr = sendLDWOrderResponse.getPSDR();
		if (psdr != null) {
			payTran.setSelectedFiCode(psdr.getSelectedFICode());
			payTran.setSelectedPaymentMethodCode(psdr.getSelectedPaymentMethodCode());
			payTran.setMerchantID(psdr.getMerchantID());
			payTran.setBrandName(psdr.getBrandName());
			payTran.setResponseCode(psdr.getResponseCode());
			payTran.setFiLinkKey(psdr.getFILinkKey());
			payTran.setFiTraceKey(psdr.getFITraceKey());
			payTran.setPsdrGenDateTime(psdr.getPSDRGenDateTime());
			if(psdr.isCanRetry()){
				payTran.setCanRetry(1);
			}
			payTran.setRejectReason(psdr.getRejectReason());
		}

		m_entityManager.persist(payTran);

		return payTran;
	}

	private void createPSDO(SendDigitalOrderResponse sendDigitalOrderResponse, PSDOStatusInfo psdoStatusInfo, PayTran payTran)
            throws Exception {

		Psdo psdo = new Psdo();

		psdo.setPayTran(payTran);
		psdo.setPaymentToken(sendDigitalOrderResponse.getPaymentToken());
		psdo.setSignature(psdoStatusInfo.getPSDOSignature().getBytes(StandardCharsets.UTF_8));
		psdo.setSignGenDt(psdoStatusInfo.getPSDOSignGenDateTime());
		psdo.setCreateDt(new Date());

		payTran.getPsdos().add(psdo);

		m_entityManager.persist(psdo);
	}
	
	private void createPSDO(SendFPSOrderResponse sendFPSOrderResponse, FPSOrderResponse fpsOrderResponse, PayTran payTran)
            throws Exception {

			Psdo psdo = new Psdo();

			psdo.setPayTran(payTran);
			psdo.setPaymentToken(sendFPSOrderResponse.getPaymentToken());
			psdo.setSignature(fpsOrderResponse.getFPSOrderResponseSignature().getBytes(StandardCharsets.UTF_8));
			psdo.setSignGenDt(fpsOrderResponse.getFPSOrderResponseSignGenDateTime());
			psdo.setCreateDt(new Date());

			payTran.getPsdos().add(psdo);

			m_entityManager.persist(psdo);
		}
	
	private void createPSDO(SendLDWOrderResponse sendLDWOrderResponse, LDWOrderResponse ldwOrderResponse, PayTran payTran)
            throws Exception {

			Psdo psdo = new Psdo();

			psdo.setPayTran(payTran);
			psdo.setPaymentToken(sendLDWOrderResponse.getPaymentToken());
			psdo.setSignature(ldwOrderResponse.getLDWOrderResponseSignature().getBytes(StandardCharsets.UTF_8));
			psdo.setSignGenDt(ldwOrderResponse.getLDWOrderResponseSignGenDateTime());
			psdo.setCreateDt(new Date());

			payTran.getPsdos().add(psdo);

			m_entityManager.persist(psdo);
		}

	@PostConstruct
	private void pc() {
		try {
			m_onlinePaymentDAO.setRuntimeProperties(getRuntimeProperties());
		} catch (RuntimeException e) {
			logError("Runtime exception raised in pc", e);
			throw e;
		} catch (Exception e) {
			logError("General exception raised in pc", e);
			throw new RuntimeException(e);
		}
	}

	@Inject
	private IOnlinePaymentDAO m_onlinePaymentDAO;

	@Resource
	private SessionContext m_sessionContext;

	@Inject @RMResource
	private EntityManager m_entityManager;

	@Override
	/**
	 * Submit Payment Auth Request to EGIS Payment Server (through EGIS messaging).
	 * 
	 * @param transactionID          Transaction ID
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code 
	 * @param applicationRefID       Application reference ID
	 * @param currencyCode           ISO 4217 currency code (HKD, USD, JPY etc)
	 * @param paymentAmount          Payment Amount (in cents)
	 * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code> 
	 * @param payOptionValue         Payment Option Value
	 * @param prefPaymentMethodList  Preferred payment method code list 
	 * @param walletPaymentToken     Wallet Payment Token
	 * @return Payment Auth Response
	 * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 *
	 *	@ejb.interface-method
	 */
	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletToken) throws PaymentException {

		try {
			logDebug("==>submitPaymentAuthRequest");
			if(walletToken!=null){
				walletToken = walletToken.trim();
			}

			//Check if application ID and branch code are correct
			//			IOnlinePaymentDAO dao = (IOnlinePaymentDAO) factory.getDAO(AppConstants.ONLINE_PAYMENT_DAO_NAME);
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
				logger.logPaymentError(applicationID,
						branchCode,
						transactionID,
						applicationRefID,
						IErrorCodes.INVALID_APP_ID,
						PaymentLogger.NORMAL_PAYMENT, 
						IErrorDesc.INVALID_APP_ID,
						applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			logDebug(" success check payment id");

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
				logger.logPaymentError(applicationID,
						branchCode, 
						transactionID,
						applicationRefID,
						IErrorCodes.INVALID_APP_BRANCH_CODE,
						PaymentLogger.NORMAL_PAYMENT,
						IErrorDesc.INVALID_APP_BRANCH_CODE,
						branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			logDebug(" success check branch code");


			logDebug(" create temp record");

			String timeToken =Long.toString(System.currentTimeMillis());
			
			ISubType subType = null;

			for (ISubType type : ISubType.values()) {
				if (payOptionValue.indexOf(type.getFriendlyName()) >= 0) {
					subType = type;
					break;
				}
			}
			IChannelType channelType = IChannelType.MOBILE_WALLET;
			
			TempTran tempRecord =
					createTempRecord(//
							applicationID, //
							branchCode, //
							applicationRefID, //
							transactionID, //
							walletToken, //
							timeToken, currencyCode, locale.toString(), channelType,
							subType, paymentAmount);
 

			logDebug(" try to call payment client kit");
			
			PaymentAuthResponse response = paymentClientKit.submitPaymentAuthRequest(//
					transactionID,//
					applicationID,//
					branchCode, //
					applicationRefID, //
					currencyCode,//
					paymentAmount, //
					locale, //
					payOptionValue,//
					walletToken,//
					timeToken);
			
			//Create payment transaction
			String paymentId = response.getPaymentId();
			hk.gov.gcis.rm.payment.datastructure.PSDO psdo = response.getPsdo();
			hk.gov.gcis.rm.payment.datastructure.PSDR psdr = response.getPsdr();

			//Store the database record to paytran if there is the response have psdr. 
			//Otherwise, leave the record in temp table for recovery
			if (psdr != null) {
				String responseXml = response.getResponseXml();
				String paymentStatus = response.getPaymentStatus();

				int attemptNo = psdr.getAttemptNo();
				createDbRecord(//
						applicationID, //
						branchCode, //
						transactionID, //
						attemptNo,//
						timeToken, //
						applicationRefID, //
						currencyCode, //
						getMultipliedPaymentAmount(paymentAmount), //
						locale.toString(), //
						walletToken, //
						channelType, //
						subType, //
						paymentId, //
						psdo, //
						psdr, //
						paymentStatus, //
						responseXml);
 
				//remove temp record
				removeTempRecord(applicationID, branchCode, transactionID, timeToken);
			}
 
			return response; 

		} catch (Exception ex) {

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}
	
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
   * @param payOptionValue         Payment Option Value
   * @return FPSOrderResponse
   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
 	 */
	@Override
	  public FPSOrderResponse submitFPSOrderRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			    throws PaymentException {
		  
		try {
			//Check if application ID and branch code are correct
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_ID,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_ID, applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_BRANCH_CODE,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_BRANCH_CODE, branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			//Call payment client kit to submit FPS order request
			FPSOrderResponse fpsOrderResponse = paymentClientKit.submitFPSOrderRequest(transactionID, applicationID, branchCode,
		    	        applicationRefID, currencyCode, paymentAmount, locale, payOptionValue);

			//Compare FPS order details
			ComparisonUtils.compare(applicationID, fpsOrderResponse.getFPSOrder().getApplicationID());
			ComparisonUtils.compare(branchCode, fpsOrderResponse.getFPSOrder().getBranchCode());
			ComparisonUtils.compare(PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount),
					PaymentAmountFormatter.getMultipliedPaymentAmount(fpsOrderResponse.getFPSOrder().getPaymentAmount()));
			ComparisonUtils.compare(transactionID, fpsOrderResponse.getFPSOrder().getTransactionID());
			ComparisonUtils.compare(applicationRefID, fpsOrderResponse.getFPSOrder().getApplicationRefID());

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(fpsOrderResponse.getRawUnsignedFPSOrderResponse());

			//Data Unmarshalling (SendFPSOrderResponse)
			SendFPSOrderResponse sendFPSOrderResponse = SoapUtils.documentToJaxb(rawDocument, SendFPSOrderResponse.class);
			
			ISubType subType = null;
			for (ISubType type : ISubType.values()) {
				if (payOptionValue.indexOf(type.getFriendlyName()) >= 0) {
					subType = type;
					break;
				}
			}
			//Create payment transaction
			PayTran payTran = createPaymentTran(sendFPSOrderResponse, IChannelType.MOBILE_WALLET, subType);

			//Create payment token and signature, signature generation time
			createPSDO(sendFPSOrderResponse, fpsOrderResponse, payTran);

			return fpsOrderResponse;

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}
	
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
   * @return LDWOrderResponse
   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
 	 */
	@Override
	  public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)
			    throws PaymentException {
		return submitLDWOrderRequest(transactionID, applicationID, branchCode, applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, null);
	}
	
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
	@Override
	  public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue, String customParam)
			    throws PaymentException {
		  
		try {
			//Check if application ID and branch code are correct
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_ID,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_ID, applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
		        logger.logPaymentError(applicationID, branchCode, transactionID, applicationRefID, IErrorCodes.INVALID_APP_BRANCH_CODE,
		                PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_BRANCH_CODE, branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			//Call payment client kit to submit LDW order request
			LDWOrderResponse ldwOrderResponse = paymentClientKit.submitLDWOrderRequest(transactionID, applicationID, branchCode,
		    	        applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, customParam);

			//Compare LDW order details
			ComparisonUtils.compare(applicationID, ldwOrderResponse.getLDWOrder().getApplicationID());
			ComparisonUtils.compare(branchCode, ldwOrderResponse.getLDWOrder().getBranchCode());
			ComparisonUtils.compare(PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount),
					PaymentAmountFormatter.getMultipliedPaymentAmount(ldwOrderResponse.getLDWOrder().getPaymentAmount()));
			ComparisonUtils.compare(transactionID, ldwOrderResponse.getLDWOrder().getTransactionID());
			ComparisonUtils.compare(applicationRefID, ldwOrderResponse.getLDWOrder().getApplicationRefID());

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(ldwOrderResponse.getRawUnsignedLDWOrderResponse());

			//Data Unmarshalling (SendLDWOrderResponse)
			SendLDWOrderResponse sendLDWOrderResponse = SoapUtils.documentToJaxb(rawDocument, SendLDWOrderResponse.class);
			
			ISubType subType = null;
			for (ISubType type : ISubType.values()) {
				if (payOptionValue.indexOf(type.getFriendlyName()) >= 0) {
					subType = type;
					break;
				}
			}
			//Create payment transaction
			PayTran payTran = createPaymentTran(sendLDWOrderResponse, IChannelType.MOBILE_WALLET, subType);

			//Create payment token and signature, signature generation time
			createPSDO(sendLDWOrderResponse, ldwOrderResponse, payTran);

			return ldwOrderResponse;

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}
	
	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return PaymentNotificationResponse in a form of
	 *         org.w3c.dom.Document
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	@Override
	public Document processPaymentNotificationRequest(Object requestMessage) throws PaymentException {

		try {

			//Call payment client kit to receive payment result
			PSDRStatusInfo psdrStatusInfo = paymentClientKit.processPaymentNotificationRequest(requestMessage);

			//Raw document
			Document rawDocument = XmlUtils.createDomDocument(psdrStatusInfo.getRawUnsignedPSDR());

			//Data Unmarshalling (ReceiveDigitalReceiptResponse)
			PaymentNotificationRequest paymentNotificationRequest = SoapUtils.documentToJaxb(rawDocument, PaymentNotificationRequest.class);

			//Update selected FI, payment method and payment status and PSDR fields
			PayTran payTran = updatePaymentTran(paymentNotificationRequest.getPSDR());

			//Create PSDR
			createPSDR("N/A", psdrStatusInfo, payTran);

			//Create payment transaction summary page
			createPaymentTranSummary(paymentNotificationRequest.getPSDR(), payTran);
			
			PaymentNotificationResponse paymentNotificationResponse = new PaymentNotificationResponse();
			paymentNotificationResponse.setResultCode(IPayNotificationCodes.MESG_RECEIVED);
			
            String payNotiRespXMLStr = SoapUtils.jaxbToXml(paymentNotificationResponse, PaymentNotificationResponse.class);
			Document responseDocument = XmlUtils.createDomDocument(payNotiRespXMLStr);
			
			logDebug("XML Response :\n" + XmlUtils.DOMtoString(responseDocument));

			return responseDocument;

		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
		        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);

				logError("System Exception", pe);
				throw pe;
			}
		}
	}

	/**
	 * Retrieve FPS QR payload.
	 *
	 * @param paymentToken Payment Token
	 * @return FPS QR Payload
	 * @throws PaymentException Occurs when there is a problem retrieving the Payment Token
	 */
	public String retrieveFPSQRPayload(String paymentToken) throws PaymentException {
		try {
			// Check if application ID and branch code are correct
			FPSOrderResponse fpsOrderResponse = m_onlinePaymentDAO.retrieveFPSOrderResponseSignature(paymentToken);
			if (fpsOrderResponse==null||fpsOrderResponse.getFPSOrderResponseSignature()==null) {
				VerifyTokenFailedException verifyTokenFailedException = new VerifyTokenFailedException("Payment Token is not valid");
				logger.logPaymentWarn("", "", "", "", IErrorCodes.PAYMENT_TOKEN_VERIFY_FAILED,
						PaymentLogger.FPS_PAYMENT, IErrorDesc.PAYMENT_TOKEN_VERIFY_FAILED, paymentToken, verifyTokenFailedException);
				throw new PaymentException(IErrorCodes.PAYMENT_TOKEN_VERIFY_FAILED, IErrorDesc.PAYMENT_TOKEN_VERIFY_FAILED, verifyTokenFailedException);
			}

			int tokenExpirationInSecs = Integer
					.parseInt(getProperty(AppPropertyNames.DEFAULT_PAYMENT_TOKEN_EXPIRATION_IN_SECS_PROPERTY,
					"3600"));
			
			if (new Date().getTime() - fpsOrderResponse.getCreateDateTime().getTime() > tokenExpirationInSecs * 1000L) {
				VerifyTokenFailedException verifyTokenFailedException = new VerifyTokenFailedException("Payment token is too old");
				logger.logPaymentWarn("", "", "", "", IErrorCodes.PAYMENT_TOKEN_VERIFY_FAILED,
						PaymentLogger.FPS_PAYMENT, IErrorDesc.PAYMENT_TOKEN_VERIFY_FAILED, paymentToken, verifyTokenFailedException);
				throw new PaymentException(IErrorCodes.PAYMENT_TOKEN_VERIFY_FAILED, IErrorDesc.PAYMENT_TOKEN_VERIFY_FAILED, verifyTokenFailedException);
			}

			String fpsQRPayload = "{\n  \"payload\":\n \"" + paymentClientKit.retrieveFPSQRCode(fpsOrderResponse.getFPSOrderResponseSignature()) + "\"\n}";
			logger.logDebug("fpsQRPayload[" + fpsQRPayload + "] retrieved for paymentToken[" + paymentToken + "]");
			return fpsQRPayload;
		} catch (Exception ex) {
			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
	}


	@Override
	public SelectionPageInfo getPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
			double paymentAmount, Locale locale) throws PaymentException {
		try {
			// Check if application ID and branch code are correct
			if (!m_onlinePaymentDAO.checkApplicationID(applicationID)) {
				logger.logPaymentError(applicationID, branchCode, "", "", IErrorCodes.INVALID_APP_ID,
						PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_ID, applicationID);
				throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
			}

			if (!m_onlinePaymentDAO.checkBranchCode(applicationID, branchCode)) {
				logger.logPaymentError(applicationID, branchCode, "", "", IErrorCodes.INVALID_APP_BRANCH_CODE,
						PaymentLogger.NORMAL_PAYMENT, IErrorDesc.INVALID_APP_BRANCH_CODE, branchCode);
				throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE);
			}

			SelectionPageInfo info = paymentClientKit.getPaymentMethodSelection(applicationID, branchCode, currencyCode, paymentAmount,
					locale);

			return info;
		} catch (Exception ex) {

			m_sessionContext.setRollbackOnly();

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				// For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION,
						ex);
				logError("System Exception", pe);
				throw pe;
			}
		}
		// return null;
	}

	
 
}
