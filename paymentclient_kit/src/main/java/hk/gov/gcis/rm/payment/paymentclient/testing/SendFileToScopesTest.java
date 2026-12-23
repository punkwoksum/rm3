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

//import Java standard package(s) -- BEGIN
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
//import Java standard package(s) -- END

import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulSender;
//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileSender;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.payment.paymentclient.client.PropertyNames;
import hk.gov.gcis.rm.payment.utils.PaymentLogBase;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.messaging.client.restful.MessagingRestfulClient;

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * EGIS payment server health check program
 */
public class SendFileToScopesTest extends PaymentLogBase {

	private static Properties runtimeProperties;

    // public constant(s) -- BEGIN
    // public constant(s) -- END

    // public data member(s) -- BEGIN
    // public data member(s) -- END

    // public method(s) -- BEGIN
	public static void main(String args[]) throws Exception {
		if (args.length < 6) {
			System.out.println(
					"Usage: " + SendFileToScopesTest.class.getName() + " <property file> <senderAppID> <senderAppType>"
							+ " <recipientAppID> <recipientAppType> <fileFullPath>");
			System.exit(1);
		}

		try {
			SendFileToScopesTest testClient = new SendFileToScopesTest();
			testClient.init(SendFileToScopesTest.class);
			runtimeProperties = PropertiesUtils.loadPropertiesFile(args[0]);
			String wsType = runtimeProperties.getProperty(PropertyNames.PAYMENT_WS_TYPE);
			if (wsType != null && wsType.equalsIgnoreCase("REST")) {
				testClient.doSendFileRest(args);
			} else {
				testClient.doSendFileSoap(args);
			}
		} catch (Throwable t) {
			logError("SendFileToScopesTest() Exception raised: ", t);
			System.exit(1);
		}
		System.exit(0);
	}

    public SendFileToScopesTest() {
			// do nothing
    }

	public void doSendFileSoap(String args[]) throws Exception {
		MessagingClient messagingClient = new MessagingClient(runtimeProperties);
		LargeFileSender largeFileSender = new LargeFileSender(messagingClient);

		String senderAppID = args[1];
		String senderAppType = args[2];
		String recipientAppID = args[3];
		String recipientAppType = args[4];
		String fileFullPath = args[5];

		String messageGroupID = sendFileToScopesViaSoap(fileFullPath, senderAppID, senderAppType, recipientAppID,
				recipientAppType, largeFileSender);
	}

	public void doSendFileRest(String args[]) throws Exception {
		MessagingRestfulClient messagingRestfulClient = new MessagingRestfulClient(runtimeProperties);
		LargeFileRestfulSender largeFileRestfulSender = new LargeFileRestfulSender(messagingRestfulClient);

		String senderAppID = args[1];
		String senderAppType = args[2];
		String recipientAppID = args[3];
		String recipientAppType = args[4];
		String fileFullPath = args[5];

		String messageGroupID = sendFileToScopesViaRest(fileFullPath, senderAppID, senderAppType, recipientAppID,
				recipientAppType, largeFileRestfulSender);
	}

		//
		// The following method(s) is adopted from
		// hk.gov.gcis.rm.reconciliation.utils.ScopesUtils
		//

  	/**
  	 * Send file to EGIS messaging system via SOAP.
  	 *
  	 * @param fileFullPath Location of the file
  	 * @param senderAppID  Sender Application ID
  	 * @param senderAppType Sender Application Type
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileSender Large file sender instance
  	 * @return Message group ID is returned.
  	 * @throws Exception Occurs when fails to send file to EGIS messaging system.
  	 */
  	public String sendFileToScopesViaSoap(String fileFullPath, String senderAppID, String senderAppType,
  		String recipientAppID, String recipientAppType, LargeFileSender largeFileSender) throws Exception {
  
  		List<String> recipientAppIDList = new ArrayList<String>();
  		recipientAppIDList.add( recipientAppID );
  
  		List<String> recipientAppTypeList = new ArrayList<String>();
  		recipientAppTypeList.add( recipientAppType );
  
//  		Map<String, Object> inMap = new HashMap<String, Object>();
//  		inMap.put(IMessagingConstants.SENDER_APP_ID, senderAppID);
//  		inMap.put(IMessagingConstants.RECIPIENT_APP_ID_LIST, recipientAppIDList);
//  		inMap.put(IMessagingConstants.CONVERSATION_ID, new File(fileFullPath).getName() );
  
  		logInfo("sendFileToScopesViaSoap:"
  		+ " fileFullPath [" + fileFullPath + "]"
  		+ " senderAppID [" + senderAppID + "]"
  		+ " senderAppType [" + senderAppType + "]"
  		+ " recipientAppID ["   + recipientAppID + "]"
  		+ " recipientAppType [" + recipientAppType + "]");

		return largeFileSender.send(
				senderAppID,
				recipientAppIDList,
				null,
				senderAppType,
				recipientAppTypeList,
				new File(fileFullPath).getAbsolutePath());
  	}
  	

  	/**
  	 * Send file to EGIS messaging system via REST.
  	 *
  	 * @param fileFullPath Location of the file
  	 * @param senderAppID  Sender Application ID
  	 * @param senderAppType Sender Application Type
  	 * @param recipientAppID Recipient Application ID
  	 * @param recipientAppType Recipient Application Type
  	 * @param largeFileRestfulSender Large file restful sender instance
  	 * @return Message group ID is returned.
  	 * @throws Exception Occurs when fails to send file to EGIS messaging system.
  	 */
  	public String sendFileToScopesViaRest(String fileFullPath, String senderAppID, String senderAppType,
  		String recipientAppID, String recipientAppType, LargeFileRestfulSender largeFileRestfulSender) throws Exception {
  		
  		List<String> recipientAppIDList = new ArrayList<String>();
  		recipientAppIDList.add( recipientAppID );
  
  		List<String> recipientAppTypeList = new ArrayList<String>();
  		recipientAppTypeList.add( recipientAppType );
  		
  		logInfo("sendFileToScopesViaRest:"
				+ " fileFullPath [" + fileFullPath + "]"
				+ " senderAppID [" + senderAppID + "]"
				+ " senderAppType [" + senderAppType + "]"
				+ " recipientAppID ["   + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		return largeFileRestfulSender.send(
				senderAppID,
				recipientAppIDList,
				null,
				senderAppType,
				recipientAppTypeList,
				new File(fileFullPath).getAbsolutePath());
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