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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentAuthTxnInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthStatusInfo;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demonstrate how to use the enquire payment status API provided by PaymentClientKit helper class
 */
public class EnquirePaymentAuthStatusSample {

	private static Log logger = LogFactory.getLog(EnquirePaymentAuthStatusSample.class);

	public static void main(String args[]) throws Exception {
		if (args.length < 1) {
			System.out.println("Usage: " + EnquirePaymentAuthStatusSample.class.getName()
					+ " <property file> <list of outstanding txns> (Optional, in a form of paymentID or applicationID,branchCode,transactionID,walletTokenHash and separated by |)");
			System.out.println("       " + EnquirePaymentAuthStatusSample.class.getName()
					+ " config/paymentclientkit_test.properties TEST,00,TXN123456789,4Zx+nLUz4Is3BUn6llxayxFNRDw=|TEST,00,TXN123456789,4Zx+nLUz4Is3BUn6llxayxFNRDw=");
			System.exit(1);
		}

		try {
			EnquirePaymentAuthStatusSample sample = new EnquirePaymentAuthStatusSample();
			sample.enquirePaymentAuthStatus(args);
		} catch (Throwable t) {
			logger.error("Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

	public EnquirePaymentAuthStatusSample() {
		// do nothing
	}

	public List<PaymentAuthStatusInfo> enquirePaymentAuthStatus(String args[]) throws Exception {
		String outstandingPaymentTxnInfoListString = "";
		if (args.length > 1) {
			outstandingPaymentTxnInfoListString = args[1];
		}
		logger.debug("args[1] : " + outstandingPaymentTxnInfoListString);

		List<OutstandingPaymentAuthTxnInfo> outstandingPaymentAuthTxnInfoList = new ArrayList<OutstandingPaymentAuthTxnInfo>();
		if (outstandingPaymentTxnInfoListString != null && !"".equals(outstandingPaymentTxnInfoListString)) {
			StringTokenizer st = new StringTokenizer(outstandingPaymentTxnInfoListString, "|");
			while (st.hasMoreTokens()) {
				StringTokenizer tokenizer = new StringTokenizer(st.nextToken().trim(), ",");
				String token1 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
				String token2 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
				String token3 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
				String token4 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";

				String applicationID, branchCode, transactionID, timeToken;
				applicationID = branchCode = transactionID = timeToken = "";
				applicationID = token1;
				branchCode = token2;
				transactionID = token3;
				timeToken = token4;

				logger.debug("applicationID [" + applicationID + "] branchCode [" + branchCode + "] transactionID ["
						+ transactionID + "] timeToken [" + timeToken + "]");

				OutstandingPaymentAuthTxnInfo outstandingPaymentAuthTxnInfo = new OutstandingPaymentAuthTxnInfo();
				outstandingPaymentAuthTxnInfo.setApplicationID(applicationID);
				outstandingPaymentAuthTxnInfo.setBranchCode(branchCode);
				outstandingPaymentAuthTxnInfo.setTransactionID(transactionID);
				outstandingPaymentAuthTxnInfo.setTimeToken(timeToken);
				outstandingPaymentAuthTxnInfoList.add(outstandingPaymentAuthTxnInfo);

			}
		}

		IPaymentClientKit clientKit;
	    String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
	    if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
	    	clientKit = new DefaultPaymentClientKitRestImpl();
	    } else {
		    clientKit = new DefaultPaymentClientKitSoapImpl();
	    }
		clientKit.init(args[0]);
		List<PaymentAuthStatusInfo> returnList = clientKit.enquirePaymentAuthStatus(outstandingPaymentAuthTxnInfoList);
		if (returnList != null) {
			for (PaymentAuthStatusInfo entry : returnList) {
				PSDO psdo = entry.getPSDO();
				String paymentID = entry.getPaymentID();
				String paymentStatus = entry.getPaymentStatus();
				PSDR psdr = entry.getPSDR();
				String psdrSignature = entry.getPSDRSignature();
				Date psdrSignGenDateTime = entry.getPSDRSignGenDateTime();

				logger.info("TransactionID [" + psdo.getTransactionID() + "]\n" + "ApplicationID ["
						+ psdo.getApplicationID() + "]\n" + "BranchCode [" + psdo.getBranchCode() + "]\n"
						+ "paymentID [" + paymentID + "]\n" + "paymentStatus [" + paymentStatus + "]");
			} // end for
		} // end if
		return returnList;
	}
}