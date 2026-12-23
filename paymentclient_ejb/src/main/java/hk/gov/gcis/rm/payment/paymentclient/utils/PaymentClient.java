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

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;
import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants.GCIS_RM_PAYMENT_CLIENT_MODULE_NAME;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import javax.naming.InitialContext;

import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinepayment.IOnlinePaymentSession;
import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.javaee.ClientPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinestatusenquiry.IOnlineStatusEnquirySession;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentconfigenquiry.IPaymentConfigEnquirySession;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentmanagement.IPaymentManagementSession;
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import hk.gov.gcis.rm.payment.utils.PaymentValidator;

/**
 * Implementation of payment client to provide APIs for B/D to use<br>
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
 * <br/>Revision 1.32  2018/03/26 16:45:57  roger
 * <br/>void initial checkin clean up
 * <br/>
 * <br/>Revision 1.31  2018/03/26 16:36:28  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.30  2018/03/26 13:53:02  roger
 * <br/>void initial checkin clean up
 * <br/>
 * <br/>Revision 1.29  2018/03/26 10:38:35  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.28  2017/11/03 09:00:30  marcus
 * <br/>change checkPaymentAmountMethodName to checkPaymentAmoutInRealDoubleFormat and checkPaymentAmountInDbFormat
 * <br/>
 * <br/>Revision 1.27  2017/08/22 08:16:50  marcus
 * <br/>store can_retry and reject_reason into pa_pos_pay_tran
 * <br/>
 * <br/>Revision 1.26  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.25  2017/06/13 09:26:45  marcus
 * <br/>add enquirePaymentStatus
 * <br/>
 * <br/>
 * <br/>Revision 1.23.2.6  2017/04/28 09:28:56  marcus
 * <br/>add selectedChannelType and selectedSubType
 * <br/>
 * <br/>Revision 1.23.2.5  2017/04/25 03:57:42  marcus
 * <br/>remove the preference payment method code
 * <br/>
 * <br/>Revision 1.23.2.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.23.2.3  2017/03/28 11:29:15  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.23.2.2  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.23.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.23  2014/08/26 05:17:46  lawman
 * <br/>to castor 1.3.3
 * <br/>
 * <br/>Revision 1.22  2014/03/20 08:12:46  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.21  2014/03/13 09:35:12  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.20  2014/02/10 09:58:09  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.19  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.18  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.17.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.17  2006/10/23 09:45:04  stanley
 * <br/>move logic to session bean, new API enquirePaymentMethodAvailStatus()
 * <br/>
 * <br/>Revision 1.16  2006/10/09 04:18:36  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.15  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.14  2006/07/06 08:13:37  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.13  2006/07/03 02:25:34  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.12  2006/06/30 03:34:29  stanley
 * <br/>1. remove validator checking on submitPaymentRequest()
 * <br/>2. change default locale to ILocaleCodes.EN
 * <br/>
 * <br/>Revision 1.11  2006/06/30 02:03:47  stanley
 * <br/>checkCurrencyCode before submit payment request
 * <br/>
 * <br/>Revision 1.10  2006/06/29 08:11:34  stanley
 * <br/>add perf stat and simplify log msg
 * <br/>
 * <br/>Revision 1.9  2006/06/27 12:35:04  alexis
 * <br/>Add timing statements
 * <br/>
 * <br/>Revision 1.8  2006/06/20 04:08:45  alexis
 * <br/>Add new payment client method
 * <br/>
 * <br/>Revision 1.7  2006/06/08 04:17:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.5  2006/05/17 12:42:13  alexis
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
public class PaymentClient extends ClientPropertiesBase implements IPaymentClient {

  /**
   * Online payment session bean remote interface
   */
  private IOnlinePaymentSession onlinePaymentSession;

  /**
   * Online status enquiry bean remote interface
   */
  private IOnlineStatusEnquirySession onlineStatusEnquirySession;

  /**
   * Payment config enquiry session bean remote interface
   */
  private IPaymentConfigEnquirySession paymentConfigEnquirySession;
  
  /**
   * Online payment session bean remote interface
   */
  private IPaymentManagementSession paymentManagementSession;

  /**
   * Log performance statistic indicator
   */
  private boolean logPerfStat = false;

  /**
   * Constructor of payment client.
   */
  public PaymentClient()
    throws PaymentException {
    this(null);
  }

  /**
   * Constructor of payment client.
   *  @param props Properties file
   */
  public PaymentClient(Properties props)
    throws PaymentException {
    try {
      init(props);
    } catch (Throwable ex) {

      PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM, IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM,
        ex);

      throw pe;
    }
  }

  /**
   * Submit payment request to EGIS Payment Server .
   * <p>
   * <ol>
   * <li>Create PSDO payment request</li>
   * <li>Submit payment request to EGIS Payment Server</li>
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
   * @param paymentAmount          Payment Amount (in cents)
   * @param locale                 Application locale. Accepted constants are <code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>
   * @param returnURL              Portal System URL to indicate EGIS Payment Server where to redirect. (for displaying payment transaction summary page, error page etc)
   * @param prefPaymentMethodList  Preferred payment method code list
   * @return Payment Server Redirect URL with the payment token are returned
   * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
   */
  public String submitPaymentRequest(String transactionID, String applicationID, String branchCode, String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL, List<String> prefPaymentMethodList)
    throws PaymentException {

    long startTime = System.currentTimeMillis();

    String redirectURL = onlinePaymentSession.submitPaymentRequest(transactionID, applicationID, branchCode, applicationRefID,
      currencyCode, paymentAmount, locale, returnURL, prefPaymentMethodList);

    long endTime = System.currentTimeMillis();
    if (logPerfStat) {
      logInfo(
        transactionID + " - submitPaymentRequest() perf stat : " + startTime + "," + endTime + "," + ( endTime - startTime ));
    }
    return redirectURL;
  }
  
  
  
  /**
   * Submit payment request to EGIS Payment Server .
   * <p>
   * <ol>
   * <li>Create PSDO payment request</li>
   * <li>Submit payment request to EGIS Payment Server</li>
   * </ol>
   * <p>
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
   * @return Payment Server Redirect URL with the payment token are returned
   * @throws PaymentException Occurs when send payment request cannot be sent to EGIS Payment Server.
   */
	@Override
	public String submitPaymentRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
			String payOptionValue)
			throws PaymentException {
		long startTime = System.currentTimeMillis();

		String redirectURL = onlinePaymentSession.submitPaymentRequest(transactionID, applicationID, branchCode,
				applicationRefID, currencyCode, paymentAmount, locale, returnURL, payOptionValue);

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo(transactionID + " - submitPaymentRequest() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return redirectURL;
 
	}


	/**
	 * Receive payment result from EGIS Payment Server.
	 * <p>
	 * <ol>
	 * <li>Record and save receipt token and transaction ID</li>
	 * <li>Create receive payment result request</li>
	 * <li>Submit receive payment result to EGIS Payment Server</li>
	 * <li>Verify returned PSDR signature</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID
	 *            Transaction ID
	 * @param receiptToken
	 *            Receipt token
	 * @return Payment receipt is returned
	 * @throws PaymentException
	 *             Occurs when payment receive result request cannot be sent to
	 *             EGIS Payment Server.
	 */
	public PSDR receivePaymentResult(String transactionID, String receiptToken) throws PaymentException {
		return this.receivePaymentResult(transactionID, receiptToken, false);
 	}
	
	/**
	 * Receive payment result from EGIS Payment Server.
	 * <p>
	 * <ol>
	 * <li>Record and save receipt token and transaction ID</li>
	 * <li>Create receive payment result request</li>
	 * <li>Submit receive payment result to EGIS Payment Server</li>
	 * <li>Verify returned PSDR signature</li>
	 * </ol>
	 * <p>
	 *
	 * @param transactionID
	 *            Transaction ID
	 * @param receiptToken
	 *            Receipt token
   	 * @param dataOnly set to true if paymentSummaryXML and paymentSummaryHTML fields are not required
	 * @return Payment receipt is returned
	 * @throws PaymentException
	 *             Occurs when payment receive result request cannot be sent to
	 *             EGIS Payment Server.
	 */
	public PSDR receivePaymentResult(String transactionID, String receiptToken, boolean dataOnly) throws PaymentException {
		long startTime = System.currentTimeMillis();
		PSDR psdr = onlineStatusEnquirySession.enquirePaymentStatus(transactionID, receiptToken, dataOnly);
		if (psdr == null) {
			psdr = onlinePaymentSession.receivePaymentResult(transactionID, receiptToken);
			if(dataOnly){
				psdr.setPaymentSummaryHTML(null);
				psdr.setPaymentSummaryXML(null);
			}
		}

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo(transactionID + " - receivePaymentResult() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return psdr;
	}	

  /**
   * An overloaded method to retrieve available payment methods from Portal System locally. Currency is default to be Hong Kong Dollar (HKD).
   * <p>
   * <ol>
   * <li>Retrieve list of available payment method from Portal System database.</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @return List of available payment method code are returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode)
    throws PaymentException {

    return this.getAvailablePaymentMethodList(applicationID, branchCode, ICurrencyCodes.HKD);
  }

  /**
   * An overloaded method to retrieve available payment methods from Portal System locally.
   * <p>
   * <ol>
   * <li>Retrieve list of available payment method from Portal System database.</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @param currencyCode          Currency Code
   * @return List of available payment method code are returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List <String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode)
    throws PaymentException {

    PaymentValidator.checkCurrencyCode(currencyCode);

    return onlinePaymentSession.getAvailablePaymentMethodList(applicationID, branchCode, currencyCode);
  }

  /**
   * An overloaded method to retrieve available payment methods from Portal System locally and the payment amount should be within the range of that payment method. Currency is default to be Hong Kong Dollar (HKD).
   * <p>
   * <ol>
   * <li>Retrieve list of available payment method from Portal System database under the given payment amount.</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @param paymentAmount         Payment Amount (in cents)
   * @return List of available payment method code are returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, double paymentAmount)
    throws PaymentException {

    PaymentValidator.checkPaymentAmountInRealDoubleFormat(paymentAmount);
    return this.getAvailablePaymentMethodList(applicationID, branchCode, ICurrencyCodes.HKD, paymentAmount);
  }

  /**
   * An overloaded method to retrieve available payment methods from Portal System locally and the payment amount should be within the range of that payment method.
   * <p>
   * <ol>
   * <li>Retrieve list of available payment method from Portal System database.</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @param currencyCode          Currency Code
   * @param paymentAmount         Payment Amount (in cents)
   * @return List of available payment method code is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode, double paymentAmount)
    throws PaymentException {

    PaymentValidator.checkCurrencyCode(currencyCode);
    PaymentValidator.checkPaymentAmountInRealDoubleFormat(paymentAmount);

    int multipliedPaymentAmount = PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount);

    return onlinePaymentSession.getAvailablePaymentMethodList(applicationID, branchCode, currencyCode, multipliedPaymentAmount);
  }

  /**
   * Retrieve payment methods and their availability status from Portal System locally.
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @return Mapping of payment method code and its corresponding availability status is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public Map<String, String> getPaymentMethodStatusMap(String applicationID, String branchCode)
    throws PaymentException {

    return onlinePaymentSession.getPaymentMethodStatusMap(applicationID, branchCode);
  }

  /**
   * Enquire payment method availability status (those registered in Portal System)
   * from EGIS Payment Server. The status would then be updated to Portal System database.
   *
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server is returned.
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server or there is database related error in Portal System
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus()
    throws PaymentException {
    long startTime = System.currentTimeMillis();

    List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = paymentConfigEnquirySession.enquirePaymentMethodAvailStatus();

    long endTime = System.currentTimeMillis();
    if (logPerfStat) {
      logInfo("enquirePaymentMethodAvailStatus() perf stat : " + startTime + "," + endTime + "," + ( endTime - startTime ));
    }
    return paymentMethodAvailStatusInfoList;
  }

  /**
   * Enquire payment status from Portal System.
   * <p>
   * <ol>
   * <li>Retrieve payment status from Portal System database</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @param applicationRefID      Application reference ID
   * @return Payment receipt is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID)
    throws PaymentException {
    return onlineStatusEnquirySession.enquirePaymentStatus(applicationID, branchCode, applicationRefID);
  }

  
  /**
   * Enquire payment status history from Portal System.
   * <p>
   * <ol>
   * <li>Retrieve payment status from Portal System database</li>
   * </ol>
   * <p>
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @param applicationRefID      Application reference ID
   * @return List of payment receipt is returned
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
	public List<PSDR> enquirePaymentStatusHistory(String applicationID,
			String branchCode, String applicationRefID) throws PaymentException {
		return onlineStatusEnquirySession.enquirePaymentStatusHistory(applicationID, branchCode, applicationRefID);
	}
  /**
   * Initialize the properties and create session bean remote objects.
   * <p>
   * <ol>
   * <li>Load property values from configuration file.</li>
   * <li>Retrieve online payment and status enquiry session bean remote interfaces.</li>
   * </ol>
   * <p>
   *
   * @param props Properties file
   * @throws Exception Occurs when properties cannot be loaded or remote objects cannot be located.
   */
  private void init(Properties props)
    throws Exception {
    Properties properties = null;
    if (props == null) {
      properties = getRuntimeProperties();
    } else {
      properties = new Properties();
      properties.putAll(props);
    }
    logPerfStat = properties.getProperty(AppPropertyNames.LOG_PERF_STAT_PROPERTY, "false").equalsIgnoreCase("true");
    InitialContext context = null;
    try {
      context = new InitialContext(properties);
      String onlinePaymentSessionJNDIName = properties.getProperty(AppPropertyNames.PROPERTY_NAME_ONLINE_PAYMENT_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "OnlinePaymentSessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinepayment.IOnlinePaymentSession");
      onlinePaymentSession = (IOnlinePaymentSession) context.lookup(onlinePaymentSessionJNDIName);
      String onlineStatusEnquirySessionJNDIName = properties.getProperty(AppPropertyNames.PROPERTY_NAME_ONLINE_STATUS_ENQUIRY_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "OnlineStatusEnquirySessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinestatusenquiry.IOnlineStatusEnquirySession");
      onlineStatusEnquirySession = (IOnlineStatusEnquirySession) context.lookup(onlineStatusEnquirySessionJNDIName);
      String paymentConfigEnquirySessionJNDIName = properties.getProperty(AppPropertyNames.PROPERTY_NAME_PAYMENT_CONFIG_ENQUIRY_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PaymentConfigEnquirySessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentconfigenquiry.IPaymentConfigEnquirySession");
      paymentConfigEnquirySession = (IPaymentConfigEnquirySession) context.lookup(paymentConfigEnquirySessionJNDIName);
      String paymentManagementSessionJNDIName = properties.getProperty(AppPropertyNames.PROPERTY_NAME_PAYMENT_MANAGEMENT_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PaymentManagementSessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentmanagement.IPaymentManagementSession");
      paymentManagementSession = (IPaymentManagementSession) context.lookup(paymentManagementSessionJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

	public PaymentAuthResponse submitPaymentAuthRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
			String walletPaymentToken) throws PaymentException {

		PaymentAuthResponse returnValue = onlinePaymentSession.submitPaymentAuthRequest(transactionID, applicationID,
				branchCode, applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, walletPaymentToken);
		return returnValue;

	}

	public SelectionPageInfo getPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
			double paymentAmount, Locale locale) throws PaymentException {
		PaymentValidator.checkCurrencyCode(currencyCode);
		return onlinePaymentSession.getPaymentMethodSelection(applicationID, branchCode, currencyCode, paymentAmount,
				locale);

	}
	
	public hk.gov.gcis.rm.payment.datastructure.VoidResultInfo voidPaymentRequest(
		String applicationID, 
		String branchCode,
		String paymentID) 
		throws PaymentException {
		return paymentManagementSession.voidPaymentRequest(applicationID, branchCode, paymentID);
	}
	
	public hk.gov.gcis.rm.payment.datastructure.CancelResultInfo cancelPaymentRequest(
		String applicationID, 
		String branchCode,
		String paymentID) 
		throws PaymentException {
		return paymentManagementSession.cancelPaymentRequest(applicationID, branchCode, paymentID);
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
	   * @param payOptionValue         Pay Option Value
	   * @return FPSOrderResponse is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public FPSOrderResponse submitFPSOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)	    throws PaymentException {
		long startTime = System.currentTimeMillis();

		FPSOrderResponse fpsOrderResponse = onlinePaymentSession.submitFPSOrderRequest(transactionID, applicationID, branchCode,
				applicationRefID, currencyCode, paymentAmount, locale, payOptionValue);

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo(transactionID + " - submitFPSOrderRequest() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return fpsOrderResponse;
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
	   * @param payOptionValue         Pay Option Value
	   * @return LDWOrderResponse is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue)	    throws PaymentException {
		long startTime = System.currentTimeMillis();

		LDWOrderResponse ldwOrderResponse = onlinePaymentSession.submitLDWOrderRequest(transactionID, applicationID, branchCode,
				applicationRefID, currencyCode, paymentAmount, locale, payOptionValue);

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo(transactionID + " - submitLDWOrderRequest() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return ldwOrderResponse;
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
	   * @param payOptionValue         Pay Option Value
	   * @param customParam			   custom parameter, e.g. User IP for WeChatPay-Web, Redirection URL UnionPay-Web
	   * @return LDWOrderResponse is returned.
	   * @throws PaymentException Occurs when payment request cannot be sent to EGIS Payment Server.
	 */
	public LDWOrderResponse submitLDWOrderRequest(String transactionID, String applicationID, String branchCode,
			String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue, String customParam)	    throws PaymentException {
		long startTime = System.currentTimeMillis();

		LDWOrderResponse ldwOrderResponse = onlinePaymentSession.submitLDWOrderRequest(transactionID, applicationID, branchCode,
				applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, customParam);

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo(transactionID + " - submitLDWOrderRequest() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return ldwOrderResponse;
	}

	/**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return PaymentNotificationResponse in a form of
	 *         org.w3c.dom.Document
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public Document processPaymentNotificationRequest(Object requestMessage) throws PaymentException {
		long startTime = System.currentTimeMillis();

		Document fpsOrderResponse = onlinePaymentSession.processPaymentNotificationRequest(requestMessage);

		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo("processPaymentNotificationRequest() perf stat : " + startTime + "," + endTime + "," + ( endTime - startTime ));
		}
		return fpsOrderResponse;
	}
	
	 /**
	   * Retrieve FPS QR payload.
	   *
	   * @param paymentToken Payment Token
	   * @return FPS QR Payload
	   * @throws PaymentException Occurs when there is database related error in Portal System
	   */
	public String retrieveFPSQRPayload(String paymentToken) throws PaymentException {
		long startTime = System.currentTimeMillis();
		String fpsQRPayload = onlinePaymentSession.retrieveFPSQRPayload(paymentToken);
		long endTime = System.currentTimeMillis();
		if (logPerfStat) {
			logInfo("processPaymentNotificationRequest() perf stat : " + startTime + "," + endTime + ","
					+ (endTime - startTime));
		}
		return fpsQRPayload;
	}
}

