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

//import Java standard package(s) -- BEGIN
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.List;
//import Java standard package(s) -- END


//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END


//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import module package(s) -- END

/**
 * A sample program to demostrate how to use the submit payment request API provided by PaymentClientKit helper class
 */
public class SubmitPaymentRequestSample {
  // public constant(s) -- BEGIN
  // public constant(s) -- END

  // public data member(s) -- BEGIN
  // public data member(s) -- END

  private static Log logger = LogFactory.getLog( SubmitPaymentRequestSample.class );

  // public method(s) -- BEGIN
  public static void main(String args[]) throws Exception {
    if (args.length < 9) {
        System.out.println("Usage: " + SubmitPaymentRequestSample.class.getName()
          + " <property file> <transactionID> <applicationID> <branchCode>"
          + " <applicationRefID> <currencyCode> <paymentAmount> <locale> <returnURL>"
          + " <preferred payment method code list> (optional, separated by comma)");
        System.out.println("e.g.   " + SubmitPaymentRequestSample.class.getName()
          + " config/paymentclientkit_test.properties TXN123456789 TEST 00"
          + " APPREF123456789 HKD 9.99 en http://localhost/dummy.jsp");
        System.out.println("or     " + SubmitPaymentRequestSample.class.getName()
          + " config/paymentclientkit_test.properties TXN123456789 TEST 00"
          + " APPREF123456789 HKD 9.99 en http://localhost/dummy.jsp"
          + " 01,02");
        System.exit(1);
    }

    try {
      SubmitPaymentRequestSample sample = new SubmitPaymentRequestSample();
      sample.submitPaymentRequest(args);
    } catch (Throwable t) {
      logger.error("Exception raised: ", t);
      System.exit(1);
    }
    System.exit(0);
  }

  public SubmitPaymentRequestSample() {
    // do nothing
  }

  public PSDOStatusInfo submitPaymentRequest(String args[]) throws Exception {
    String prefPaymentMethodListString = "";
    if (args.length > 9) prefPaymentMethodListString = args[9];

    List<String> prefPaymentMethodList = new ArrayList<String>();
    if (prefPaymentMethodListString != null && !"".equals(prefPaymentMethodListString)) {
      StringTokenizer st = new StringTokenizer(prefPaymentMethodListString, ",");
      while (st.hasMoreTokens()) {
        prefPaymentMethodList.add(st.nextToken().trim());
      }
    }

    try {
      IPaymentClientKit clientKit;
      String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
       if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
       	clientKit = new DefaultPaymentClientKitRestImpl();
      } else {
    	clientKit = new DefaultPaymentClientKitSoapImpl();
      }
      clientKit.init(args[0]);
      PSDOStatusInfo psdoStatusInfo = clientKit.submitPaymentRequest(
        args[1], // transactionID
        args[2], // applicationID
        args[3], // branchCode
        args[4], // applicationRefID
        args[5], // currencyCode
        Double.parseDouble(args[6]), // paymentAmountString
        LocaleConverter.convertLocale(args[7]), // localeString
        args[8], // returnURL
        prefPaymentMethodList);

      PSDO psdo = psdoStatusInfo.getPSDO();
      String paymentServerRedirectURL = psdoStatusInfo.getPaymentServerRedirectURL();
      String paymentID = psdoStatusInfo.getPaymentID();
      String paymentToken = psdoStatusInfo.getPaymentToken();
      List availPaymentMethodList = psdoStatusInfo.getAvailPaymentMethodList();

      for (int i=0; i<availPaymentMethodList.size(); i++)
        logger.info("Available payment method " + (i+1) + " : " + (String) availPaymentMethodList.get(i));

      logger.info("Payment Server Redirect URL : " + paymentServerRedirectURL + "\n" +
              "Payment ID : " + paymentID + "\n" +
              "Payment Token : " + paymentToken + "\n" +
              "Transaction ID : " + psdo.getTransactionID() + "\n" +
              "Application ID : " + psdo.getApplicationID() + "\n" +
              "Branch Code : " + psdo.getBranchCode() + "\n" +
              "Application Ref ID : " + psdo.getApplicationRefID() + "\n" +
              "Currency Code : " + psdo.getCurrencyCode() + "\n" +
              "Payment Amount : " + psdo.getPaymentAmount() + "\n" +
              "Locale : " + psdo.getLocale() + "\n" +
              "Return URL : " + psdo.getReturnURL() + "\n" +
              "IPAddr : " + psdo.getIPAddr() + "\n" +
              "PSDOGenDateTime : " + psdo.getPSDOGenDateTime() + "\n" +
              "Available payment method list : " + availPaymentMethodList);
      return psdoStatusInfo;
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