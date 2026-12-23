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
import java.util.Date;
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
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;

/**
 * A sample program to demonstrate how to use the enquire payment status API provided by PaymentClientKit helper class
 */
public class EnquirePaymentStatusSample {
  // public constant(s) -- BEGIN
  // public constant(s) -- END

  // public data member(s) -- BEGIN
  // public data member(s) -- END

  private static Log logger = LogFactory.getLog( EnquirePaymentStatusSample.class );

  // public method(s) -- BEGIN
  public static void main(String args[]) throws Exception {
    if (args.length < 1) {
        System.out.println("Usage: " + EnquirePaymentStatusSample.class.getName()
          + " <property file> <list of outstanding txns> (Optional, in a form of paymentID or applicationID,branchCode,transactionID,attemptNo and separated by |)");
        System.out.println("       " + EnquirePaymentStatusSample.class.getName()
          + " config/paymentclientkit_test.properties PAY123456789|TEST,00,TXN123456789,1|PAY123456789,TEST,00,TXN123456789,1");
        System.exit(1);
    }

    try {
      EnquirePaymentStatusSample sample = new EnquirePaymentStatusSample();
      sample.enquirePaymentStatus(args);
    } catch (Throwable t) {
      logger.error("Exception raised: ", t);
      System.exit(1);
    }
    System.exit(0);
  }

  public EnquirePaymentStatusSample() {
    // do nothing
  }

  public List <PSDRStatusInfo> enquirePaymentStatus(String args[]) throws Exception {
    String outstandingPaymentTxnInfoListString = "";
    if (args.length > 1) outstandingPaymentTxnInfoListString = args[1];
    logger.debug("args[1] : " + outstandingPaymentTxnInfoListString);

    List<OutstandingPaymentTxnInfo> outstandingPaymentTxnInfoList = new ArrayList<OutstandingPaymentTxnInfo>();
    if (outstandingPaymentTxnInfoListString != null && !"".equals(outstandingPaymentTxnInfoListString)) {
      StringTokenizer st = new StringTokenizer(outstandingPaymentTxnInfoListString, "|");
      while (st.hasMoreTokens()) {
        StringTokenizer tokenizer = new StringTokenizer(st.nextToken().trim(), ",");
        String token1 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
        String token2 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
        String token3 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
        String token4 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";
        String token5 = tokenizer.hasMoreTokens() ? tokenizer.nextToken().trim() : "";

        String paymentID, applicationID, branchCode, transactionID, attemptNo;
        paymentID = applicationID = branchCode = transactionID = attemptNo = "";
        
        if (!"".equals(token5)) {
					paymentID = token1;
          applicationID = token2;
          branchCode = token3;
          transactionID = token4;
          attemptNo = token5;
          logger.debug("paymentID [" + paymentID + "] applicationID [" + applicationID  + "] branchCode [" + branchCode
            + "] transactionID [" + transactionID + "] attemptNo [" + attemptNo + "]");					
				} else {
	        // if token2 is not empty, assume transaction ID is used for enquiry
	        if ("".equals(token2)) {
	          paymentID = token1;
	          logger.debug("paymentID [" + paymentID + "]");
	        } else {
	          applicationID = token1;
	          branchCode = token2;
	          transactionID = token3;
	          attemptNo = token4;
	          logger.debug("applicationID [" + applicationID  + "] branchCode [" + branchCode
	            + "] transactionID [" + transactionID + "] attemptNo [" + attemptNo + "]");
	        }
      	}
        // either paymentID is not null
        // or applicationID, branchCode, transactionID and attemptNo is not null
        if (!"".equals(paymentID) ||
            (!"".equals(applicationID) &&
             !"".equals(branchCode) &&
             !"".equals(transactionID) &&
             !"".equals(attemptNo))) {
          OutstandingPaymentTxnInfo outstandingPaymentTxnInfo = new OutstandingPaymentTxnInfo();
          if (!"".equals(paymentID)) outstandingPaymentTxnInfo.setPaymentID(paymentID);
          if (!"".equals(applicationID)) outstandingPaymentTxnInfo.setApplicationID(applicationID);
          if (!"".equals(branchCode)) outstandingPaymentTxnInfo.setBranchCode(branchCode);
          if (!"".equals(transactionID)) outstandingPaymentTxnInfo.setTransactionID(transactionID);
          if (!"".equals(attemptNo)) outstandingPaymentTxnInfo.setAttemptNo(Integer.parseInt(attemptNo));
          outstandingPaymentTxnInfoList.add(outstandingPaymentTxnInfo);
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
    List<PSDRStatusInfo> psdrStatusInfoList = clientKit.enquirePaymentStatus(outstandingPaymentTxnInfoList);
    if (psdrStatusInfoList != null) {
      for (int j=0; j<psdrStatusInfoList.size(); j++) {
        if (j==0) logger.info("=== List of PSDRStatusInfo ===");
        PSDRStatusInfo psdrStatusInfo =  psdrStatusInfoList.get(j);
        PSDR psdr = psdrStatusInfo.getPSDR();
        String psdrSignature = psdrStatusInfo.getPSDRSignature();
        Date psdrSignGenDateTime = psdrStatusInfo.getPSDRSignGenDateTime();

        logger.info("Result " + (j+1) + " : \n" +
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
      } // end for
    } // end if
    return psdrStatusInfoList;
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