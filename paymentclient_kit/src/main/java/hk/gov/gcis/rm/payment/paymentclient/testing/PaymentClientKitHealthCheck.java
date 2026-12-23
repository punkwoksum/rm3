package hk.gov.gcis.rm.payment.paymentclient.testing; /********************************************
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

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.StringTokenizer;

import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.network.HttpURLConnector;
import hk.gov.gcis.rm.common.utils.network.HttpsURLConnector;
import hk.gov.gcis.rm.common.utils.network.IURLConnector;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentAuthTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionEntry;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.client.DefaultPaymentClientKitRestImpl;
import hk.gov.gcis.rm.payment.paymentclient.client.DefaultPaymentClientKitSoapImpl;
import hk.gov.gcis.rm.payment.paymentclient.client.IPaymentClientKit;
import hk.gov.gcis.rm.payment.paymentclient.client.PropertyNames;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
import hk.gov.gcis.rm.payment.utils.PaymentLogBase;

/**
 * EGIS payment server health check program
 */
public class PaymentClientKitHealthCheck extends PaymentLogBase {

	public static final String HEALTH_CHECK_RETRY_COUNT_PROPERTY = "HEALTH_CHECK_RETRY_COUNT";
	public static final String HEALTH_CHECK_RETRY_WAIT_TIME_PROPERTY = "HEALTH_CHECK_RETRY_WAIT_TIME";
	public static final String HEALTH_CHECK_MOBILE_PROPERTY = "HEALTH_CHECK_MOBILE";
	public static final String HEALTH_CHECK_SITE_PROPERTY = "HEALTH_CHECK_SITE";

	public static final int DEFAULT_HEALTH_CHECK_RETRY_COUNT = 2;
	public static final int DEFAULT_HEALTH_CHECK_RETRY_WAIT_TIME = 120;
	public static final String DEFAULT_HEALTH_CHECK_SITE = "SIT";

	private IPaymentClientKit clientKit;
	private Properties runtimeProperties;
	private int retryCount = DEFAULT_HEALTH_CHECK_RETRY_COUNT;
	private int sleepTimeInSecs = DEFAULT_HEALTH_CHECK_RETRY_WAIT_TIME;
	private static final int DEFAULT_HTTP_TIMEOUT_IN_SECS = 60;
	private String healthCheckSite = DEFAULT_HEALTH_CHECK_SITE;

	public static void main(String[] args) throws Exception {
		if (args.length < 7) {
			System.out.println("Usage: " + PaymentClientKitHealthCheck.class.getName()
					+ " <property file> <applicationID> <branchCode>"
					+ " <currencyCode> <paymentAmount> <locale> <returnURL>"
					+ " <preferred payment method code list> (optional, separated by comma)");
			System.out.println("e.g.   " + PaymentClientKitHealthCheck.class.getName()
					+ " config/paymentclientkit_health-check.properties TEST 00"
					+ " HKD 9.99 en http://localhost/dummy.jsp");
			System.out.println("or     " + PaymentClientKitHealthCheck.class.getName()
					+ " config/paymentclientkit_health-check.properties TEST 00"
					+ " HKD 9.99 en http://localhost/dummy.jsp 01,02");
			System.exit(1);
		}

		try {
			PaymentClientKitHealthCheck sample = new PaymentClientKitHealthCheck();
			sample.init(PaymentClientKitHealthCheck.class);
			sample.init(args[0]);
			sample.runJob(args);
		} catch (PaymentException ex) {
			logError("Health Check Exception raised: [" + ex.getMessage() + "]", ex);
			System.exit(1);
		} catch (Throwable t) {
			logError("Health Check Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

	public PaymentClientKitHealthCheck() {
		// do nothing
	}

	public void init(String propertiesFile) throws Exception {
		runtimeProperties = PropertiesUtils.loadPropertiesFile(propertiesFile);

		try {
			retryCount = Integer.parseInt(runtimeProperties.getProperty(HEALTH_CHECK_RETRY_COUNT_PROPERTY,
					Integer.toString(DEFAULT_HEALTH_CHECK_RETRY_COUNT)));
		} catch (NumberFormatException ex) {
			retryCount = DEFAULT_HEALTH_CHECK_RETRY_COUNT;
		}
		try {
			sleepTimeInSecs = Integer.parseInt(runtimeProperties.getProperty(HEALTH_CHECK_RETRY_WAIT_TIME_PROPERTY,
					Integer.toString(DEFAULT_HEALTH_CHECK_RETRY_WAIT_TIME)));
		} catch (NumberFormatException ex) {
			sleepTimeInSecs = DEFAULT_HEALTH_CHECK_RETRY_WAIT_TIME;
		}

		healthCheckSite = runtimeProperties.getProperty(HEALTH_CHECK_SITE_PROPERTY, DEFAULT_HEALTH_CHECK_SITE).trim();

		logInfo("retry count [" + retryCount + "] retry wait time [" + sleepTimeInSecs + "] secs");
	}

	public void runJob(String[] args) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		boolean withError = false;
		Date startTime = new Date();
		for (int count = 1; count <= retryCount + 1; count++) {
			// reset error flag for retry
			withError = false;
			try {
				logInfo("doHealthCheck() -- BEGIN attempt #" + count);
				doHealthCheck(args);
				logInfo("doHealthCheck() -- END attempt #" + count);
				break;
			} catch (Exception ex) {
				withError = true;
				if (count >= retryCount + 1) {
					Date endTime = new Date();
					logInfo("SCRIPT_EXEC_RESULT=STATUS_NOTOK|" + sdf.format(startTime) + "-" + sdf.format(endTime));
					throw ex;
				} else {
					logWarn("Exception caught, waiting " + sleepTimeInSecs + " secs to retry ... attempt #" + count,
							ex);
					waitUntilNextTry();
				}
			}
		}
		Date endTime = new Date();

		if (withError) {
			logInfo("SCRIPT_EXEC_RESULT=STATUS_NOTOK|" + sdf.format(startTime) + "-" + sdf.format(endTime));
		} else {
			logInfo("SCRIPT_EXEC_RESULT=STATUS_OK|" + sdf.format(startTime) + "-" + sdf.format(endTime));
		}
	}

	public void waitUntilNextTry()
	{
		try {
			Thread.sleep(sleepTimeInSecs * 1000L);
		}
		catch (InterruptedException iex) {
			logError("Fail to sleep thread");
		}
	}

	public void doHealthCheck(String[] args) throws Exception {

		String propertiesFile = args[0];
		String applicationID = args[1];
		String transactionID = (applicationID + getCurrentTimestampStr() + getRandomChar() + getRandomChar() + "_"
				+ healthCheckSite).toUpperCase();
		String branchCode = args[2];
		logDebug("applicationRefID=" + transactionID);
		String currencyCode = args[3];
		double paymentAmount = Double.parseDouble(args[4]);
		Locale locale = LocaleConverter.convertLocale(args[5]);
		String returnURL = args[6];

		logDebug("returnURL=" + returnURL);
		String prefPaymentMethodListString = "";
		if (args.length > 7) {
			prefPaymentMethodListString = args[7];
		}

		List<String> prefPaymentMethodList = new ArrayList<String>();
		if (prefPaymentMethodListString != null && !"".equals(prefPaymentMethodListString)) {
			StringTokenizer st = new StringTokenizer(prefPaymentMethodListString, ",");
			while (st.hasMoreTokens()) {
				prefPaymentMethodList.add(st.nextToken().trim());
			}
		}
		String wsType = runtimeProperties.getProperty(PropertyNames.PAYMENT_WS_TYPE);
		if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
			clientKit = new DefaultPaymentClientKitRestImpl();
		} else {
			clientKit = new DefaultPaymentClientKitSoapImpl();
		}
		clientKit.init(propertiesFile);

		// Submit PSDO
		PSDOStatusInfo psdoStatusInfo = this.submitPaymentRequest(transactionID, applicationID, branchCode,
				transactionID, currencyCode, paymentAmount, locale, returnURL, prefPaymentMethodList);
		String paymentServerRedirectURL = psdoStatusInfo.getPaymentServerRedirectURL();
		String paymentID = psdoStatusInfo.getPaymentID();

		// Call generate payment selection page
		this.callGenPaymentSelectionPageAndCallCancel(paymentID, paymentServerRedirectURL, returnURL);

		// Enquire PSDR
		List<OutstandingPaymentTxnInfo> queryList = new ArrayList<OutstandingPaymentTxnInfo>();
		OutstandingPaymentTxnInfo queryInfo = new OutstandingPaymentTxnInfo();
		queryInfo.setApplicationID(applicationID);
		queryInfo.setBranchCode(branchCode);
		queryInfo.setTransactionID(transactionID);
		queryInfo.setAttemptNo(1);
		queryList.add(queryInfo);
		List<PSDRStatusInfo> psdrStatusInfoList = this.enquirePaymentStatus(queryList);
		if (psdrStatusInfoList != null) {
			for (PSDRStatusInfo psdr : psdrStatusInfoList) {
				logDebug("Expected CANC, result = " + psdr.getPSDR().getPaymentStatus());
				if (!psdr.getPSDR().getPaymentStatus().equalsIgnoreCase("CANC")) {
					logError("the payment status is not CANC==>" + psdr.getPSDR().getPaymentStatus());
				}
			}
		}

		// Enquire payment method available status
		List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = this
				.enquirePaymentMethodAvailStatus();
		if (paymentMethodAvailStatusInfoList != null) {
			for (PaymentMethodAvailStatusInfo info : paymentMethodAvailStatusInfoList) {
				logDebug("info:" + info.getActiveInd() + "," + info.getFiCode() + "," + info.getPaymentMethodCode()
						+ "," + info.getStatusUpdateDateTime());
			}
		}

		String isHealthCheckMobileString = runtimeProperties.getProperty(HEALTH_CHECK_MOBILE_PROPERTY, "FALSE");
		if (isHealthCheckMobileString != null && isHealthCheckMobileString.trim().equalsIgnoreCase("true")) {
			// check mobile
			logInfo("Start to check mobile payment");
			// test mobile payment
			String test2TranId = (applicationID + getCurrentTimestampStr() + getRandomChar() + getRandomChar() + "_"
					+ healthCheckSite).toUpperCase();
			// test AndriodPay
			String payOptionValue = "02,BCMP,AndroidPay";
			// test walletPaymentToken
			String walletPaymentToken = "dummy";
			String timeToken = getCurrentTimestampStr();
			testMobilePayment(test2TranId, applicationID, branchCode, test2TranId, currencyCode, paymentAmount,
					locale, payOptionValue, walletPaymentToken, timeToken);

			// test payment method selection
			testPaymentMethodSelection(applicationID, branchCode, currencyCode, paymentAmount, locale);
		} else {
			// skip
			logInfo("Skip to check mobile payment, if want to enable it, set HEALTH_CHECK_MOBILE=TRUE in properties files");
		}
	}

	private void testPaymentMethodSelection(String applicationID, String branchCode, String currencyCode,
											double paymentAmount, Locale locale) throws PaymentException {
		SelectionPageInfo info = this.clientKit.getPaymentMethodSelection(applicationID, branchCode, currencyCode,
				paymentAmount, locale);
		if (info != null) {
			List<SelectionEntry> selectionEntryList = info.getSelectionEntryList();
			if (selectionEntryList != null) {
				for (SelectionEntry entry : selectionEntryList) {
					// logDebug("entry:"+entry.getActiveInd()+entry.getFiCode()+entry.getPaymentMethodCode()+entry.getPayOption()+entry)
					logInfo("SelectionEntry [fiCode=" + entry.getFiCode() + ", paymentMethodCode="
							+ entry.getPaymentMethodCode() + ", subType=" + entry.getSubType() + ", channelType="
							+ entry.getChannelType() + ", supportedCardList=" + entry.getSupportedCardList()
							+ ", activeInd=" + entry.getActiveInd() + ", downEndDt=" + entry.getDownEndDt()
							+ ", statusUpdateDateTime=" + entry.getStatusUpdateDateTime() + ", payOption="
							+ entry.getPayOption() + "]");
				}

			}

		}
	}

	private void testMobilePayment(String transactionID, String applicationID, String branchCode,
								   String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String payOptionValue,
								   String walletPaymentToken, String timeToken) {
		// test auth

		PaymentAuthResponse response;
		try {
			response = this.clientKit.submitPaymentAuthRequest(transactionID, applicationID, branchCode,
					applicationRefID, currencyCode, paymentAmount, locale, payOptionValue, walletPaymentToken,
					timeToken);
			logDebug(response.getPaymentStatus());
		} catch (PaymentException e) {

			// Expected to throw the PaymentException
			logDebug(
					"expected to throw the PaymentException:ERR-PAY-9011-No Available Payment Method: " + e);
		}

		// test auth history
		logInfo("call to get payment auth history");
		List<OutstandingPaymentAuthTxnInfo> outstandingPaymentAuthTxnInfoList = new ArrayList<OutstandingPaymentAuthTxnInfo>();
		OutstandingPaymentAuthTxnInfo outstandingPaymentAuthTxnInfo = new OutstandingPaymentAuthTxnInfo();
		outstandingPaymentAuthTxnInfo.setApplicationID(applicationID);
		outstandingPaymentAuthTxnInfo.setTransactionID(transactionID);
		outstandingPaymentAuthTxnInfo.setBranchCode(branchCode);
		outstandingPaymentAuthTxnInfo.setTimeToken(timeToken);
		outstandingPaymentAuthTxnInfoList.add(outstandingPaymentAuthTxnInfo);
		try {
			List<PaymentAuthStatusInfo> authStatusResult = this.clientKit
					.enquirePaymentAuthStatus(outstandingPaymentAuthTxnInfoList);
			if (authStatusResult != null) {
				for (PaymentAuthStatusInfo paymentAuthStatusInfo : authStatusResult) {

					logDebug("PaymentID:" + paymentAuthStatusInfo.getPaymentID());
					logDebug("PaymentStatus:" + paymentAuthStatusInfo.getPaymentStatus());
					// expcected NOTF
					if (paymentAuthStatusInfo.getPaymentStatus().equalsIgnoreCase("NOTF")) {
						logDebug("expected status='NOTF', return status from server="
								+ paymentAuthStatusInfo.getPaymentStatus());
					} else {
						logError("expected status='NOTF', return status from server="
								+ paymentAuthStatusInfo.getPaymentStatus());
					}

				}
			}
		} catch (PaymentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private String getCurrentTimestampStr() {
		return new SimpleDateFormat("yyyyMMddHHmmss").format(Calendar.getInstance().getTime());
	}

	private char getRandomChar() {
		Random r = new Random();
		return (char) (r.nextInt(26) + 'a');
	}

	private void callGenPaymentSelectionPageAndCallCancel(String paymentID, String paymentServerRedirectURL,
														  String returnURL) throws Exception {
		BufferedReader br = null;

		try {
			// Creating an object of Cookie Manager Class

			// Creating an object of CookieManager Class
			CookieManager cookieManager = new CookieManager();

			// Pre-defined policy that accepts cookies from original server.
			CookiePolicy cookiePolicy = CookiePolicy.ACCEPT_ALL;

			// Setting the cookie policy of the cookieManager class using the setCookiePolicy() method
			cookieManager.setCookiePolicy(cookiePolicy);

			// Setting and unsetting system wide Cookie Handler using the setDefault() method
			CookieHandler.setDefault(cookieManager);


			// use HTTP GET to enter payment server selection page
			IURLConnector urlConnector;
			if (paymentServerRedirectURL.length() > 5
					&& paymentServerRedirectURL.substring(0, 5).equalsIgnoreCase("https")) {
				urlConnector = new HttpsURLConnector();
			} else {
				urlConnector = new HttpURLConnector();
			}
			urlConnector.init(runtimeProperties);

			logDebug("Connecting to payment server redirection URL [" + paymentServerRedirectURL + "]");

			HttpURLConnection urlConnection = (HttpURLConnection) urlConnector
					.createURLConnection(paymentServerRedirectURL);
			InputStream is = urlConnector.httpMethodGet(urlConnection, DEFAULT_HTTP_TIMEOUT_IN_SECS);
			br = new BufferedReader(new InputStreamReader(is));

			StringBuilder stringBuilder = new StringBuilder();
			String lineContent;
			int idx;
			boolean paymentIDFound = false;
			while ((lineContent = br.readLine()) != null) {
				stringBuilder.append(lineContent);
				stringBuilder.append("\n");

				// check the existence of payment ID from the HTML page
				// e.g. <input type="hidden" name="PAYMENT_ID"
				// value="AYYYYMMDDNNNNNNN">
				if (lineContent.contains(paymentID)) {
					paymentIDFound = true;
				}
			}
			logDebug(stringBuilder.toString());

			int responseCode = urlConnection.getResponseCode();
			logInfo("HTTP response code [" + responseCode + "]");

			if (!paymentIDFound) {
				throw new Exception("Payment Method Selection Page may not be properly generated");
			}

			if (responseCode == HttpURLConnection.HTTP_OK) {
				// Close connection
				urlConnection.disconnect();
				is.close();
				br.close();
				br = null;

				// Simulate cancel payment action
				idx = paymentServerRedirectURL.lastIndexOf("/");
				logInfo("paymentID=" + paymentID);
				String cancelPaymentURL = paymentServerRedirectURL.substring(0, idx + 1)
						+ "cancelPayment.do?PAYMENT_ID=" + paymentID;
				logInfo("Connecting to Cancel Payment URL [" + cancelPaymentURL + "]");

				urlConnection = (HttpURLConnection) urlConnector.createURLConnection(cancelPaymentURL);
				String newLocationHeader;

				logDebug("orignal url: " + urlConnection.getURL());
				urlConnection.connect();
				urlConnection.setInstanceFollowRedirects(false);
				responseCode = urlConnection.getResponseCode();
				logDebug("response code:"+ responseCode);
				if ((responseCode / 100) == 3) {
					newLocationHeader = urlConnection.getHeaderField("Location");
					responseCode = urlConnection.getResponseCode();
					logDebug("Redirected Location " + newLocationHeader);
					logDebug("Response code:" + responseCode);
					logDebug("Return url :" + returnURL);

					String receiptTokenQueryString = newLocationHeader.substring(returnURL.length() + 1);
					logDebug("receiptTokenQueryString:" + receiptTokenQueryString);

				}else if( (responseCode / 100) == 5){
					throw new Exception("Cancel Page may not be properly generated");
				}

				responseCode = urlConnection.getResponseCode();
				logInfo("HTTP response code [" + responseCode + "]");

			} // end if

		} catch (PaymentException ex) {
			if (IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(ex.getErrorCode())) {
				logWarn("No payment method is available", ex);
			} else
				throw ex;
		} finally {
			if (br != null) {
				br.close();
			}
		}
	}

	private PSDOStatusInfo submitPaymentRequest(String transactionID, String applicationID, String branchCode,
												String applicationRefID, String currencyCode, double paymentAmount, Locale locale, String returnURL,
												List<String> prefPaymentMethodList) throws Exception {

		try {
			PSDOStatusInfo psdoStatusInfo = clientKit.submitPaymentRequest(transactionID, applicationID, branchCode,
					applicationRefID, currencyCode, paymentAmount, locale, returnURL, prefPaymentMethodList);
			PSDO psdo = psdoStatusInfo.getPSDO();
			String paymentServerRedirectURL = psdoStatusInfo.getPaymentServerRedirectURL();
			String paymentID = psdoStatusInfo.getPaymentID();
			String paymentToken = psdoStatusInfo.getPaymentToken();
			List<String> availPaymentMethodList = psdoStatusInfo.getAvailPaymentMethodList();

			for (int i = 0; i < availPaymentMethodList.size(); i++)
				logInfo("Available payment method " + (i + 1) + " : " + availPaymentMethodList.get(i));

			logInfo("Payment Server Redirect URL : " + paymentServerRedirectURL + "\n" + "Payment ID : " + paymentID
					+ "\n" + "Payment Token : " + paymentToken + "\n" + "Transaction ID : " + psdo.getTransactionID()
					+ "\n" + "Application ID : " + psdo.getApplicationID() + "\n" + "Branch Code : "
					+ psdo.getBranchCode() + "\n" + "Application Ref ID : " + psdo.getApplicationRefID() + "\n"
					+ "Currency Code : " + psdo.getCurrencyCode() + "\n" + "Payment Amount : " + psdo.getPaymentAmount()
					+ "\n" + "Locale : " + psdo.getLocale() + "\n" + "Return URL : " + psdo.getReturnURL() + "\n"
					+ "IPAddr : " + psdo.getIPAddr() + "\n" + "PSDOGenDateTime : " + psdo.getPSDOGenDateTime() + "\n"
					+ "Available payment method list : " + availPaymentMethodList);
			return psdoStatusInfo;
		} catch (PaymentException ex) {
			if (IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(ex.getErrorCode())) {
				logWarn("No payment method is available", ex);
				throw ex;
			} else if (IErrorCodes.SYSTEM_EXCEPTION.equals(ex.getErrorCode())) {
				logError("Payment system exception caught", ex);
				throw ex;
			} else
				throw ex;
		}
	}

	private List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus() throws Exception {

		List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = clientKit
				.enquirePaymentMethodAvailStatus(null);
		if (paymentMethodAvailStatusInfoList != null) {
			for (int j = 0; j < paymentMethodAvailStatusInfoList.size(); j++) {
				if (j == 0)
					logInfo("=== Payment Method Available Status Info ===");
				PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo = paymentMethodAvailStatusInfoList.get(j);
				logInfo("Result " + (j + 1) + " : " + paymentMethodAvailStatusInfo.getPaymentMethodCode() + ","
						+ paymentMethodAvailStatusInfo.getFiCode() + "," + paymentMethodAvailStatusInfo.getActiveInd()
						+ "," + paymentMethodAvailStatusInfo.getStatusUpdateDateTime());
			} // end for
		} // end if
		return paymentMethodAvailStatusInfoList;
	}

	private List<PSDRStatusInfo> enquirePaymentStatus(List<OutstandingPaymentTxnInfo> outstandingPaymentTxnInfoList)
			throws Exception {

		List<PSDRStatusInfo> psdrStatusInfoList = this.clientKit.enquirePaymentStatus(outstandingPaymentTxnInfoList);
		if (psdrStatusInfoList != null) {
			for (int j = 0; j < psdrStatusInfoList.size(); j++) {
				if (j == 0)
					logInfo("=== List of PSDRStatusInfo ===");
				PSDRStatusInfo psdrStatusInfo = psdrStatusInfoList.get(j);
				PSDR psdr = psdrStatusInfo.getPSDR();
				String psdrSignature = psdrStatusInfo.getPSDRSignature();
				Date psdrSignGenDateTime = psdrStatusInfo.getPSDRSignGenDateTime();

				logInfo("Result " + (j + 1) + " : \n" +
						// "PSDR : \n" +
						"TransactionID [" + psdr.getTransactionID() + "]\n" + "ApplicationID ["
						+ psdr.getApplicationID() + "]\n" + "BranchCode [" + psdr.getBranchCode() + "]\n"
						+ "ApplicationRefID [" + psdr.getApplicationRefID() + "]\n" + "AttemptNo ["
						+ psdr.getAttemptNo() + "]\n" + "CurrencyCode [" + psdr.getCurrencyCode() + "]\n"
						+ "PaymentAmount [" + psdr.getPaymentAmount() + "]\n" + "Locale [" + psdr.getLocale() + "]\n"
						+ "PaymentID [" + psdr.getPaymentID() + "]\n" + "PaymentStatus [" + psdr.getPaymentStatus()
						+ "]\n" + "SelectedFiCode [" + psdr.getSelectedFiCode() + "]\n" + "SelectedPaymentMethodCode ["
						+ psdr.getSelectedPaymentMethodCode() + "]\n" + "SelectedChannelType ["
						+ psdr.getSelectedChannelType() + "]\n" + "SelectedSubType [" + psdr.getSelectedSubType()
						+ "]\n" + "MerchantID [" + psdr.getMerchantID() + "]\n" + "BrandName [" + psdr.getBrandName()
						+ "]\n" + "FiLinkKey [" + psdr.getFiLinkKey() + "]\n" + "FiTraceKey [" + psdr.getFiTraceKey()
						+ "]\n" + "PSDRGenDateTime [" + psdr.getPsdrGenDateTime() + "]\n" + "ResponseCode ["
						+ psdr.getResponseCode() + "]\n" + "RejectReason [" + psdr.getRejectReason() + "]\n"
						+ "CanRetry [" + psdr.getCanRetry() + "]\n" + "PSDRSignature [" + psdrSignature + "]\n"
						+ "PSDRSignGenDateTime [" + psdrSignGenDateTime + "]");
			} // end for
		} // end if
		return psdrStatusInfoList;
	}

}
