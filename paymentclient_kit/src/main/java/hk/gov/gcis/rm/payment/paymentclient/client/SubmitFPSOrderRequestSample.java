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

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

import hk.gov.gcis.rm.payment.datastructure.FPSOrder;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demostrate how to use the submit payment request API
 * provided by PaymentClientKit helper class
 */
public final class SubmitFPSOrderRequestSample {
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	private static Log logger = LogFactory.getLog(SubmitFPSOrderRequestSample.class);

	// public method(s) -- BEGIN
	public static void main(String args[]) throws Exception {
		if (args.length < 9) {
			System.out.println("Usage: " + SubmitFPSOrderRequestSample.class.getName()
					+ " <property file> <transactionID> <applicationID> <branchCode>"
					+ " <applicationRefID> <currencyCode> <paymentAmount> <locale> <payOption>");
			System.out.println("or     " + SubmitFPSOrderRequestSample.class.getName()
					+ " config/paymentclientkit_test.properties TXN123456789 TEST 00"
					+ " APPREF123456789 HKD 9.99 en 04,BCFP,FPS");
			System.exit(1);
		}

		try {
			SubmitFPSOrderRequestSample sample = new SubmitFPSOrderRequestSample();
			sample.submitFPSOrderRequest(args);
		} catch (Throwable t) {
			logger.error("Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

	public SubmitFPSOrderRequestSample() {
		// do nothing
	}

	public FPSOrderResponse submitFPSOrderRequest(String args[]) throws Exception {

		try {
			IPaymentClientKit clientKit;
		    String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
		    if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
		    	clientKit = new DefaultPaymentClientKitRestImpl();
		    } else {
			    clientKit = new DefaultPaymentClientKitSoapImpl();
		    }
			clientKit.init(args[0]);
			FPSOrderResponse fpsOrderResponse = clientKit.submitFPSOrderRequest(args[1], // transactionID
					args[2], // applicationID
					args[3], // branchCode
					args[4], // applicationRefID
					args[5], // currencyCode
					Double.parseDouble(args[6]), // paymentAmountString
					LocaleConverter.convertLocale(args[7]), // localeString
					args[8]); //payOption

			FPSOrder fpsOrder = fpsOrderResponse.getFPSOrder();
			String paymentID = fpsOrderResponse.getPaymentId();
			String paymentToken = fpsOrderResponse.getPaymentToken();

			logger.info("Payment ID : " + paymentID
					+ "\n" + "Payment Token : " + paymentToken + "\n" + "Transaction ID : " + fpsOrder.getTransactionID()
					+ "\n" + "Application ID : " + fpsOrder.getApplicationID() + "\n" + "Branch Code : "
					+ fpsOrder.getBranchCode() + "\n" + "Application Ref ID : " + fpsOrder.getApplicationRefID() + "\n"
					+ "Currency Code : " + fpsOrder.getCurrencyCode() + "\n" + "Payment Amount : " + fpsOrder.getPaymentAmount()
					+ "\n" + "Locale : " + fpsOrder.getLocale() + "\n"
					+ "IPAddr : " + fpsOrder.getIPAddr() + "\n" + "PSDOGenDateTime : " + fpsOrder.getFPSOrderGenDateTime() + "\n");
			return fpsOrderResponse;
		} catch (PaymentException ex) {
			if (IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(ex.getErrorCode())) {
				// the portal application may determine whether to allow the user
				// to select another payment method by submitting the payment request again
				logger.warn("No payment method is available", ex);
				throw ex;
			} else if (IErrorCodes.SYSTEM_EXCEPTION.equals(ex.getErrorCode())) {
				// performs another appropriate application logic to cater the problem
				logger.error("Payment system exception caught", ex);
				throw ex;
			} else
				throw ex;
		}
	}
	// public method(s) -- END

	// protected constant(s) -- BEGIN
	// protected constant(s) -- END

	// protected data member(s) -- BEGIN
	// protected data member(s) -- END

	// protected method(s) -- BEGIN
	// protected method(s) -- END

	// private method(s) -- BEGIN
	// private method(s) -- END

	// private data member(s) -- BEGIN
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}