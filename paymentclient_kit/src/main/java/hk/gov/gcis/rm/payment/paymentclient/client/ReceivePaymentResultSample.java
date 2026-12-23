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
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END


//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

/**
 * A sample program to demonstrate how to use the receive payment result API provided by PaymentClientKit helper class
 */
public class ReceivePaymentResultSample {
  // public constant(s) -- BEGIN
  // public constant(s) -- END

  // public data member(s) -- BEGIN
  // public data member(s) -- END

  private static Log logger = LogFactory.getLog( ReceivePaymentResultSample.class );

  // public method(s) -- BEGIN
  public static void main(String args[]) throws Exception {
    if (args.length < 2) {
        System.out.println("Usage: " + ReceivePaymentResultSample.class.getName()
          + " <property file> <query string>");
        System.out.println("e.g.   " + ReceivePaymentResultSample.class.getName()
          + " config/paymentclientkit_test.properties TRANSACTION_ID=TXN123456789&RECEIPT_TOKEN=xszc%2FxVphlqO18zAFAE%2FZMddwdI%3D");
        System.exit(1);
    }

    try {
      ReceivePaymentResultSample sample = new ReceivePaymentResultSample();
      sample.receivePaymentResult(args);
    } catch (Throwable t) {
      logger.error("Exception raised: ", t);
      System.exit(1);
    }
    System.exit(0);
  }

  public ReceivePaymentResultSample() {
    // do nothing
  }

  public PSDR receivePaymentResult(String args[]) throws Exception {
    IPaymentClientKit clientKit;
    String wsType = PropertiesUtils.loadPropertiesFile(args[0]).getProperty(PropertyNames.PAYMENT_WS_TYPE);
    if(wsType!=null && wsType.equalsIgnoreCase("REST")) {
    	clientKit = new DefaultPaymentClientKitRestImpl();
    } else {
	    clientKit = new DefaultPaymentClientKitSoapImpl();
    }
    clientKit.init(args[0]);
    PSDRStatusInfo psdrStatusInfo = clientKit.receivePaymentResult(args[1]);
    PSDR psdr = psdrStatusInfo.getPSDR();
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
    return psdr;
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