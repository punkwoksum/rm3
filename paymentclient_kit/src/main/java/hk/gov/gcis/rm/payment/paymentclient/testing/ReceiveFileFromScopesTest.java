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

import java.util.Map;
import java.util.Properties;

import hk.gov.gcis.rm.common.messaging.scopes.LargeFileReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.ReceiverConstants;
//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.payment.paymentclient.client.PropertyNames;
import hk.gov.gcis.rm.payment.utils.PaymentLogBase;
//import internal library package(s) -- END
//import third-party package(s) -- BEGIN
import hk.gov.gcis.ss.messaging.client.MessagingClient;
//import third-party package(s) -- END
import hk.gov.gcis.ss.messaging.client.restful.MessagingRestfulClient;

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * EGIS payment server health check program
 */
public class ReceiveFileFromScopesTest extends PaymentLogBase {
	
	private static Properties runtimeProperties;

    // public constant(s) -- BEGIN
    // public constant(s) -- END

    // public data member(s) -- BEGIN
    // public data member(s) -- END

    // public method(s) -- BEGIN
    public static void main(String args[]) throws Exception {
      if (args.length < 6) {
          System.out.println("Usage: " + ReceiveFileFromScopesTest.class.getName()
          	+ " <property file> <senderAppID> <senderAppType>"
          	+ " <recipientAppID> <recipientAppType> <downloadPath>");
          System.exit(1);
      }

			try {
	      ReceiveFileFromScopesTest testClient = new ReceiveFileFromScopesTest();
	      testClient.init(ReceiveFileFromScopesTest.class);
	      runtimeProperties = PropertiesUtils.loadPropertiesFile(args[0]);
			String wsType = runtimeProperties.getProperty(PropertyNames.PAYMENT_WS_TYPE);
			if (wsType != null && wsType.equalsIgnoreCase("REST")) {
				testClient.doReceiveFileRest(args);
			} else {
				testClient.doReceiveFileSoap(args);
			}
  		} catch (Throwable t) {
  			logError("ReceiveFileFromScopesTest Exception raised: ", t);
  			System.exit(1);
  		}
  		System.exit(0);
    }

    public ReceiveFileFromScopesTest() {
			// do nothing
    }

    public void doReceiveFileSoap(String args[]) throws Exception {
			MessagingClient messagingClient = new MessagingClient(runtimeProperties);
			LargeFileReceiver largeFileReceiver = new LargeFileReceiver(messagingClient);

			String senderAppID = args[1];	// no use currently
			String senderAppType = args[2];
			String recipientAppID = args[3];
			String recipientAppType = args[4];
			String downloadPath = args[5];
				
			Map downloadResultMap = downloadFileFromScopesViaSoap(downloadPath, senderAppType,
				recipientAppID, recipientAppType, largeFileReceiver);				
			logDebug("Download result map : " + downloadResultMap);

			if (downloadResultMap == null) return;
							
			String messageGroupID = (String)downloadResultMap.get(ReceiverConstants.MESSAGE_GROUP_ID);								
			sendAckToScopesViaSoap(messageGroupID, recipientAppID, recipientAppType, largeFileReceiver);			
    }
    
    public void doReceiveFileRest(String args[]) throws Exception {
    	MessagingRestfulClient messagingRestfulClient = new MessagingRestfulClient(runtimeProperties);
		LargeFileRestfulReceiver largeFileRestfulReceiver = new LargeFileRestfulReceiver(messagingRestfulClient);

		String senderAppID = args[1];	// no use currently
		String senderAppType = args[2];
		String recipientAppID = args[3];
		String recipientAppType = args[4];
		String downloadPath = args[5];
			
		Map downloadResultMap = downloadFileFromScopesViaRest(downloadPath, senderAppType,
			recipientAppID, recipientAppType, largeFileRestfulReceiver);				
		logDebug("Download result map : " + downloadResultMap);

		if (downloadResultMap == null) return;
						
		String messageGroupID = (String)downloadResultMap.get(ReceiverConstants.MESSAGE_GROUP_ID);								
		sendAckToScopesViaRest(messageGroupID, recipientAppID, recipientAppType, largeFileRestfulReceiver);			
}
		
		//
		// The following method(s) is adopted from
		// hk.gov.gcis.rm.reconciliation.utils.ScopesUtils
		//
		
  	/**
  	 * Download file from EGIS messaging system via SOAP.
  	 *
  	 * @param downloadPath Download file location
  	 * @param senderAppType Sender Application Type
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileReceiver Large file receiver instance
  	 * @return Map containing the downloaded information is returned.
  	 * @throws Exception Occurs when fails to download file from EGIS messaging system.
  	 */
  	public Map downloadFileFromScopesViaSoap(String downloadPath, String senderAppType,
  		String recipientAppID, String recipientAppType, LargeFileReceiver largeFileReceiver)
  		throws Exception {
  
  		logInfo("downloadFileFromScopes:"
  		+ " downloadPath [" + downloadPath + "]"
  		+ " senderAppType [" + senderAppType + "]"
  		+ " recipientAppID [" + recipientAppID + "]"
  		+ " recipientAppType [" + recipientAppType + "]");
  
  		return largeFileReceiver.saveLargeFile(senderAppType, recipientAppID,  recipientAppType, downloadPath);
  	}
  	
  	/**
  	 * Download file from EGIS messaging system via REST.
  	 *
  	 * @param downloadPath Download file location
  	 * @param senderAppType Sender Application Type
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileRestfulReceiver Large file restful receiver instance
  	 * @return Map containing the downloaded information is returned.
  	 * @throws Exception Occurs when fails to download file from EGIS messaging system.
  	 */
  	public Map downloadFileFromScopesViaRest(String downloadPath, String senderAppType,
  		String recipientAppID, String recipientAppType, LargeFileRestfulReceiver largeFileRestfulReceiver)
  		throws Exception {
  
  		logInfo("downloadFileFromScopes:"
  		+ " downloadPath [" + downloadPath + "]"
  		+ " senderAppType [" + senderAppType + "]"
  		+ " recipientAppID [" + recipientAppID + "]"
  		+ " recipientAppType [" + recipientAppType + "]");
  
  		return largeFileRestfulReceiver.saveLargeFile(senderAppType, recipientAppID,  recipientAppType, downloadPath);
  	}
  
  	/**
  	 * Send acknowledgement to EGIS messaging system via SOAP after the file is downloaded.
  	 *
  	 * @param grpId Message group ID
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileReceiver Large file receiver instance
  	 * @throws Exception Occurs when fails to acknowledge file to EGIS messaging system.
  	 */
  	public void sendAckToScopesViaSoap(String grpId, String recipientAppID, 
  		String recipientAppType, LargeFileReceiver largeFileReceiver)
  	 	throws Exception {
  
  		logInfo("sendAckToScopes:"
  		+ " grpId [" + grpId + "]"
  		+ " recipientAppID [" + recipientAppID + "]"
  		+ " recipientAppType [" + recipientAppType + "]");
  
  		largeFileReceiver.sendAckReceived(grpId, recipientAppID, recipientAppType);
  	}
  	
  	/**
  	 * Send acknowledgement to EGIS messaging system via REST after the file is downloaded.
  	 *
  	 * @param grpId Message group ID
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileRestfulReceiver Large file receiver instance
  	 * @throws Exception Occurs when fails to acknowledge file to EGIS messaging system.
  	 */
  	public void sendAckToScopesViaRest(String grpId, String recipientAppID, 
  		String recipientAppType, LargeFileRestfulReceiver largeFileRestfulReceiver)
  	 	throws Exception {
  
  		logInfo("sendAckToScopes:"
  		+ " grpId [" + grpId + "]"
  		+ " recipientAppID [" + recipientAppID + "]"
  		+ " recipientAppType [" + recipientAppType + "]");
  
  		largeFileRestfulReceiver.sendAckReceived(grpId, recipientAppID, recipientAppType);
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