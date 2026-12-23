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

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

import hk.gov.gcis.rm.payment.datastructure.payselect.Message;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionEntry;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demonstrate how to use the submit payment request API
 * provided by PaymentClientKit helper class
 */
public class EnquirePaymentMethodSelectionSample {
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	private static Log logger = LogFactory.getLog(EnquirePaymentMethodSelectionSample.class);

	// public method(s) -- BEGIN
	public static void main(String args[]) throws Exception {
		if (args.length < 6) {
			System.out.println("Usage: " + EnquirePaymentMethodSelectionSample.class.getName()
					+ " <property file> <applicationID> <branchCode> <currencyCode> <paymentAmount> <locale>");
			System.out.println("e.g.   " + EnquirePaymentMethodSelectionSample.class.getName()
					+ " config/paymentclientkit_test.properties TEST 00 HKD 9.99 en");
 
			System.exit(1);
		}

		try {
			EnquirePaymentMethodSelectionSample sample = new EnquirePaymentMethodSelectionSample();
			sample.enquirePaymentMethodSelectionRequest(args);
		} catch (Throwable t) {
			logger.error("Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

	public void enquirePaymentMethodSelectionRequest(String args[]) throws Exception {

		try {
			IPaymentClientKit clientKit;
		    String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
		    if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
		    	clientKit = new DefaultPaymentClientKitRestImpl();
		    } else {
			    clientKit = new DefaultPaymentClientKitSoapImpl();
		    }
			clientKit.init(args[0]);

			SelectionPageInfo selectionPageInfo = clientKit.getPaymentMethodSelection(args[1], // applicationID
					args[2], // branchCode
					args[3], // currencyCode
					Double.parseDouble(args[4]), // paymentAmountString
					LocaleConverter.convertLocale(args[5]));
			dumpSelectionPageInfo(selectionPageInfo);
		} catch (PaymentException ex) {

			throw ex;
		}
	}
	
	
	private void dumpSelectionPageInfo(SelectionPageInfo returnData) {
		System.out.println("=====================\nList of Selection Entry =");
		List<SelectionEntry> selectListSet = returnData.getSelectionEntryList();
		for (SelectionEntry selection : selectListSet) {
			StringBuffer sb = new StringBuffer();
			sb.append("paymentMethodCode=[").append(selection.getPaymentMethodCode());
			sb.append("], fiCode=[").append(selection.getFiCode());
			sb.append("], channelType=[").append(selection.getChannelType());
			sb.append("], subType=[").append(selection.getSubType());
			sb.append("], supportedCardList=[").append(selection.getSupportedCardList());
			sb.append("], activeInd=[").append(selection.getActiveInd());
			sb.append("], payOption=[").append(selection.getPayOption());
			sb.append("]");

			System.out.println(sb.toString());
		}

		System.out.println("List of Message =");
		Message[] msgArr = returnData.getFilteredMessages();
		for (int i = 0; i < msgArr.length; i++) {
			Message msg = msgArr[i];

			StringBuffer sb = new StringBuffer();
			sb.append("Order=[").append(msg.getOrder());
			sb.append("], Type=[").append(msg.getMessageType());
			sb.append("], Content=[").append(msg.getMessageContent());
			sb.append("], Condition=[");
			if (msg.getCondition() != null)
				sb.append(msg.getCondition().toString());

			sb.append("]");

			System.out.println(sb.toString());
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