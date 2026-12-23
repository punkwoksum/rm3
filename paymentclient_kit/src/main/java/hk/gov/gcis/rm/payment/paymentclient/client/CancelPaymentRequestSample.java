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

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

import hk.gov.gcis.rm.payment.datastructure.CancelResultInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demostrate how to use the submit payment request API
 * provided by PaymentClientKit helper class
 */
public final class CancelPaymentRequestSample {
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	private static Log logger = LogFactory.getLog(CancelPaymentRequestSample.class);

	// public method(s) -- BEGIN
	public static void main(String args[]) throws Exception {
		if (args.length < 4) {
			System.out.println("Usage: " + CancelPaymentRequestSample.class.getName()
					+ " <property file> <applicationID> <branchCode>"
					+ " <paymentID>");
			System.out.println("or     " + CancelPaymentRequestSample.class.getName()
					+ " config/paymentclientkit_test.properties TEST 00 PAY123456789");
			System.exit(1);
		}

		try {
			CancelPaymentRequestSample sample = new CancelPaymentRequestSample();
			sample.cancelPaymentRequest(args);
		} catch (Throwable t) {
			logger.error("Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

	public CancelPaymentRequestSample() {
		// do nothing
	}

	public CancelResultInfo cancelPaymentRequest(String args[]) throws Exception {

		try {
			IPaymentClientKit clientKit;
		    String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
		    if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
		    	clientKit = new DefaultPaymentClientKitRestImpl();
		    } else {
			    clientKit = new DefaultPaymentClientKitSoapImpl();
		    }
			clientKit.init(args[0]);
			CancelResultInfo cancelResultInfo = clientKit.cancelPaymentRequest(
					args[1], // applicationID
					args[2], // branchCode
					args[3] // paymentID
					);

			String resultCode = cancelResultInfo.getResultCode();
			String reason = cancelResultInfo.getReason();

			logger.info("Result Code : " + resultCode
					+ "\n" + "Reason : " + reason + "\n");
			
			PSDRStatusInfo psdrStatusInfo = cancelResultInfo.getPsdrStatusInfo();
	        PSDR psdr = psdrStatusInfo.getPSDR();
	        String psdrSignature = psdrStatusInfo.getPSDRSignature();
	        Date psdrSignGenDateTime = psdrStatusInfo.getPSDRSignGenDateTime();

	        logger.info("PSDR " + " : \n" +
	       // "PSDR : \n" +
	          "TransactionID [" + psdr.getTransactionID() + "]\n" +
	          "ApplicationID [" + psdr.getApplicationID() + "]\n" +
	          "BranchCode [" + psdr.getBranchCode() + "]\n" +
	          "ApplicationRefID [" + psdr.getApplicationRefID() + "]\n" +
	          "AttemptNo [" + psdr.getAttemptNo() + "]\n" +
	          "CurrencyCode [" + psdr.getCurrencyCode() + "]\n" +
	          "PaymentAmount [" + psdr.getPaymentAmount() + "]\n" +
	          "Locale [" + psdr.getLocale() + "]\n" +
	          "PaymentID [" + psdr.getPaymentID() + "]\n" +
	          "PaymentStatus [" + psdr.getPaymentStatus() + "]\n" +
	          "SelectedFiCode [" + psdr.getSelectedFiCode() + "]\n" +
	          "SelectedPaymentMethodCode [" + psdr.getSelectedPaymentMethodCode() + "]\n" +
	          "SelectedChannelType [" + psdr.getSelectedChannelType() + "]\n" +
	          "SelectedSubType [" + psdr.getSelectedSubType() + "]\n" +
	          "MerchantID [" + psdr.getMerchantID() + "]\n" +
	          "BrandName [" + psdr.getBrandName() + "]\n" +
	          "FiLinkKey [" + psdr.getFiLinkKey() + "]\n" +
	          "FiTraceKey [" + psdr.getFiTraceKey() + "]\n" +
	          "PSDRGenDateTime [" + psdr.getPsdrGenDateTime() + "]\n" +
	          "ResponseCode [" + psdr.getResponseCode() + "]\n" +
	          "RejectReason [" + psdr.getRejectReason() + "]\n" +
	          "CanRetry [" + psdr.getCanRetry() + "]\n" +
	          "PSDRSignature [" + psdrSignature + "]\n" +
	          "PSDRSignGenDateTime [" + psdrSignGenDateTime + "]");
	        
			return cancelResultInfo;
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