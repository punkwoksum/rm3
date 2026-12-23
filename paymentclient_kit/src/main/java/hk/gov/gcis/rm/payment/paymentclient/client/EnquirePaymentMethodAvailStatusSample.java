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
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

import java.util.ArrayList;
import java.util.List;
//import Java standard package(s) -- END
import java.util.StringTokenizer;



//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


//import third-party package(s) -- END
//import internal library package(s) -- BEGIN
//import internal library package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo;
//import module package(s) -- END

/**
 * A sample program to demonstrate how to use the payment method availability enquire API provided by PaymentClientKit helper class
 */
public class EnquirePaymentMethodAvailStatusSample {
  // public constant(s) -- BEGIN
  // public constant(s) -- END

  // public data member(s) -- BEGIN
  // public data member(s) -- END

  private static Log logger = LogFactory.getLog( EnquirePaymentMethodAvailStatusSample.class );

  // public method(s) -- BEGIN
  public static void main(String args[]) throws Exception {
    if (args.length < 1) {
        System.out.println("Usage: " + EnquirePaymentMethodAvailStatusSample.class.getName()
          + " <property file> <list of payment methods> (Optional, in a form of paymentMethodCode,fiCode and separated by |)");
        System.out.println("e.g.   " + EnquirePaymentMethodAvailStatusSample.class.getName()
          + " config/paymentclientkit_test.properties 01,F001|02,F002");
        System.exit(1);
    }

    try {
      EnquirePaymentMethodAvailStatusSample sample = new EnquirePaymentMethodAvailStatusSample();
      sample.enquirePaymentMethodAvailStatus(args);
    } catch (Throwable t) {
      logger.error("Exception raised: ", t);
      System.exit(1);
    }
    System.exit(0);
  }

//  public EnquirePaymentMethodAvailStatusSample() {
//    // do nothing
//  }

  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus(String args[]) throws Exception {
    String availPaymentMethodInfoListString = "";
    if (args.length > 1) availPaymentMethodInfoListString = args[1];
    logger.debug("args[1] : " + availPaymentMethodInfoListString);

    List <AvailPaymentMethodInfo> availPaymentMethodInfoList = new ArrayList<AvailPaymentMethodInfo>();
    if (availPaymentMethodInfoListString != null && !"".equals(availPaymentMethodInfoListString)) {
      StringTokenizer st = new StringTokenizer(availPaymentMethodInfoListString, "|");
      while (st.hasMoreTokens()) {
        StringTokenizer tokenizer = new StringTokenizer(st.nextToken().trim(), ",");
        String paymentMethodCode = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
        String fiCode = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";

        logger.debug("paymentMethodCode [" + paymentMethodCode + "][" + fiCode + "]");

        if (!"".equals(paymentMethodCode) && !"".equals(fiCode)) {
          AvailPaymentMethodInfo availPaymentMethodInfo = new AvailPaymentMethodInfo();
          availPaymentMethodInfo.setPaymentMethodCode(paymentMethodCode);
          availPaymentMethodInfo.setFICode(fiCode);
          availPaymentMethodInfoList.add(availPaymentMethodInfo);
        }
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
    List <PaymentMethodAvailStatusInfo>paymentMethodAvailStatusInfoList = clientKit.enquirePaymentMethodAvailStatus(availPaymentMethodInfoList);
    if (paymentMethodAvailStatusInfoList != null) {
      for (int j=0; j<paymentMethodAvailStatusInfoList.size(); j++) {
        if (j==0) logger.info("=== Payment Method Available Status Info ===");
        PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo =  paymentMethodAvailStatusInfoList.get(j);
        logger.info("Result " + (j+1) + " : "
          + paymentMethodAvailStatusInfo.getPaymentMethodCode() + ","
          + paymentMethodAvailStatusInfo.getFiCode() + ","
          + paymentMethodAvailStatusInfo.getActiveInd() + ","
          + paymentMethodAvailStatusInfo.getStatusUpdateDateTime());
      } // end for
    } // end if
    return paymentMethodAvailStatusInfoList;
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