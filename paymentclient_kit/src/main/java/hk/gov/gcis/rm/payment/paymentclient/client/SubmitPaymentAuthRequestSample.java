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

import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END


//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demonstrate how to use the submit payment request API provided by PaymentClientKit helper class
 */
public class SubmitPaymentAuthRequestSample {
  // public constant(s) -- BEGIN
  // public constant(s) -- END

  // public data member(s) -- BEGIN
  // public data member(s) -- END

  private static Log logger = LogFactory.getLog( SubmitPaymentAuthRequestSample.class );

  // public method(s) -- BEGIN
  public static void main(String args[]) throws Exception {
    if (args.length < 9) {
        System.out.println("Usage: " + SubmitPaymentAuthRequestSample.class.getName()
          + " <property file> <transactionID> <applicationID> <branchCode>"
          + " <applicationRefID> <currencyCode> <paymentAmount> <locale> <payOptionValue> <walletPaymentToken>"
          + " <preferred payment method code list> (optional, separated by comma)");
        System.out.println("e.g.   " + SubmitPaymentAuthRequestSample.class.getName()
          + " config/paymentclientkit_test.properties TXN123456789 TEST 00"
          + " APPREF123456789 HKD 9.99 en 01,PPSB,PPS walletPaymentToken ");
        System.out.println("or     " + SubmitPaymentAuthRequestSample.class.getName()
          + " config/paymentclientkit_test.properties TXN123456789 TEST 00"
          + " APPREF123456789 HKD 9.99 en  01,PPSB,PPS walletPaymentToken"
          + " 01,02");
        System.exit(1);
    }

    try {
      SubmitPaymentAuthRequestSample sample = new SubmitPaymentAuthRequestSample();
 
      sample.submitPaymentAuthRequest(args);
    } catch (Throwable t) {
      logger.error("Exception raised: ", t);
      System.exit(1);
    }
    System.exit(0);
  }

  public SubmitPaymentAuthRequestSample() {
    // do nothing
  }

  public PaymentAuthResponse submitPaymentAuthRequest(String args[]) throws Exception {
    String prefPaymentMethodListString = "";
    if (args.length > 9) prefPaymentMethodListString = args[9];

	/*
    List<String> prefPaymentMethodList = new ArrayList<String>();
    if (prefPaymentMethodListString != null && !"".equals(prefPaymentMethodListString)) {
      StringTokenizer st = new StringTokenizer(prefPaymentMethodListString, ",");
      while (st.hasMoreTokens()) {
        prefPaymentMethodList.add(st.nextToken().trim());
      }
    }
*/
    try {
      IPaymentClientKit clientKit;
      String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
      if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
       	clientKit = new DefaultPaymentClientKitRestImpl();
      } else {
    	clientKit = new DefaultPaymentClientKitSoapImpl();
      }
      clientKit.init(args[0]);
      //PSDOStatusInfo psdoStatusInfo = clientKit.submitPaymentAuthRequest(

      PaymentAuthResponse paymentAuthResponse = clientKit.submitPaymentAuthRequest(
        args[1], // transactionID
        args[2], // applicationID
        args[3], // branchCode
        args[4], // applicationRefID
        args[5], // currencyCode
        Double.parseDouble(args[6]), // paymentAmountString
		LocaleConverter.convertLocale(args[7]), // localeString
        args[8], // payOptionValue e.g. "02,BCMP,ApplePay"
		args[9], // wallet payment token
		Long.toString(new Date().getTime()));
		
	  PSDO psdo = paymentAuthResponse.getPsdo();
	  String paymentID = paymentAuthResponse.getPaymentId();
      String paymentStatus = paymentAuthResponse.getPaymentStatus();
	  PSDR psdr = paymentAuthResponse.getPsdr();
	  
      logger.info("Transaction ID : " + psdo.getTransactionID() + "\n" +
              "Application ID : " + psdo.getApplicationID() + "\n" +
              "Branch Code : " + psdo.getBranchCode() + "\n" +
              "Application Ref ID : " + psdo.getApplicationRefID() + "\n" +
              "Currency Code : " + psdo.getCurrencyCode() + "\n" +
              "Payment Amount : " + psdo.getPaymentAmount() + "\n" +
              "Locale : " + psdo.getLocale() + "\n" +
              "IPAddr : " + psdo.getIPAddr() + "\n" +
              "PSDOGenDateTime : " + psdo.getPSDOGenDateTime() + "\n");
      logger.info("Payment ID : " + paymentID + "\n" +
              "Payment Status : " + paymentStatus + "\n");
	  if (psdr != null) {
		  logger.info("PSDR : \n" +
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
			"CanRetry [" + psdr.getCanRetry() + "] ");
	  }			  
	  return paymentAuthResponse;

	} catch (PaymentException ex) {
      if (IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(ex.getErrorCode())) {
        // the portal application may determine whether to allow the user
        // to select another payment method by submitting the payment request again
        logger.warn("No payment method is available", ex);
        throw ex;
      }
      else if (IErrorCodes.SYSTEM_EXCEPTION.equals(ex.getErrorCode())) {
        // performs another appropriate application logic to cater the problem
        logger.error("Payment system exception caught", ex);
        throw ex;
      }
      else throw ex;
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