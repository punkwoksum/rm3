/*
 * ******************************************
 * Copyright (c) 2020. The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Varmeego Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Recon Comment
 * ******************************************
 */

package hk.gov.gcis.rm.reconciliation.utils;

import hk.gov.gcis.rm.common.messaging.scopes.LargeFileReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulReceiver;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileRestfulSender;
import hk.gov.gcis.rm.common.messaging.scopes.LargeFileSender;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations;
import hk.gov.gcis.ss.common.client.PropertyNames;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.messaging.client.restful.MessagingRestfulClient;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import javax.naming.InitialContext;
import java.io.File;
import java.util.*;

import static hk.gov.gcis.rm.common.javaee.Constants.*;
import static hk.gov.gcis.rm.keyservice.appserver.AppPropertyNames.PROPERTY_NAME_KEY_OPERATIONS_EJB_REMOTE_JNDI_NAME;
import static hk.gov.gcis.rm.keyservice.appserver.AppPropertyNames.PROPERTY_NAME_PASSWORD_OPERATIONS_EJB_REMOTE_JNDI_NAME;
import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

/**
 * Utility to send/download/acknowledge file from/to the EGIS messaging system.<br>
 */
public class ScopesUtils {

	/**
	 * Logger.
	 */
	protected static Log logger = LogFactory.getLog(ScopesUtils.class);


	public static MessagingRestfulClient getMessagingRestfulClient(String wssAuthType,
																   String wssUser,
																   String usageType,
																   String friendlyKeyAlias,
																   String trustAlias,
																   Properties runtimeProperties )
			throws Exception {
		logger.debug("==>ScopesUtils.getMessagingRestfulClient("+ wssAuthType+","+ wssUser+","+ usageType+","+friendlyKeyAlias+","+trustAlias+")");

		InitialContext context = null;
		Properties properties = new Properties();
		if (runtimeProperties != null) properties.putAll(runtimeProperties);

		try {
			MessagingRestfulClient mc =null;

			if ( wssAuthType == null )
				throw new Exception("No WSS auth type specified");

			context = new InitialContext(properties);
			if ( PropertyNames.AUTH_WSS_USERNAME_PASSWORD.equals(wssAuthType) ) {

				throw new Exception("Auth type : " + wssAuthType + " is not supported for REST API");

			} else if( PropertyNames.AUTH_WSS_X509_CERTIFICATE.equals(wssAuthType) ) {

				throw new Exception("Auth type : " + wssAuthType + " is not supported for REST API");

			} else if ( PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE.equals(wssAuthType) ) {

				String keyOpsJNDIName = properties.getProperty(PROPERTY_NAME_KEY_OPERATIONS_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations");
				logger.debug("keyOpsJNDIName="+keyOpsJNDIName);
				IKeyOperations keyOps = (IKeyOperations) context.lookup(keyOpsJNDIName);
				Properties prop = keyOps.getSSLClientAuthPropWithFriendlyAlias(friendlyKeyAlias,trustAlias,properties);
				logger.debug("prop="+prop);
				mc = new MessagingRestfulClient(prop );

			} else {

				throw new Exception("Auth type : " + wssAuthType + " is not supported.");

			}
			logger.debug("<==ScopesUtils.getMessagingRestfulClient");

			return mc;
		} finally {
			try {
				if (context != null) context.close();
			} catch (Exception ignore) {}
		}
	}

	/**
	 * Create messaging client instance
	 *
	 * @param wssAuthType WSS authentication type
	 * @param wssUser WSS user
	 * @param usageType Password usage type
	 * @param friendlyKeyAlias Friendly key alias
	 * @param trustAlias Trust alias (Only required for SSL client authentication type).
	 * @param runtimeProperties Properties object
	 * @return MessagingClient instance is returned.
	 * @throws Exception Occurs when fails to authenticate/authorize through EGIS messaging system.
	 */
	public static MessagingClient getMessagingClient(String wssAuthType,
													 String wssUser, String usageType,
													 String friendlyKeyAlias,
													 String trustAlias,
													 Properties runtimeProperties )
			throws Exception {

		InitialContext context = null;
		Properties properties = new Properties();
		if (runtimeProperties != null) properties.putAll(runtimeProperties);

		try {
			MessagingClient mc = null;

			if ( wssAuthType == null )
				throw new Exception("No WSS auth type specified");

			context = new InitialContext(properties);

			if ( PropertyNames.AUTH_WSS_USERNAME_PASSWORD.equals(wssAuthType) ) {

				String pwdOpsJNDIName = properties.getProperty(PROPERTY_NAME_PASSWORD_OPERATIONS_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations");

				IPasswordOperations pwdOps = (IPasswordOperations) context.lookup(pwdOpsJNDIName);

				mc = pwdOps.getMessagingClientWithIDUsage(wssUser, usageType, trustAlias, properties);

			} else if( PropertyNames.AUTH_WSS_X509_CERTIFICATE.equals(wssAuthType) ) {

				String keyOpsJNDIName = properties.getProperty(PROPERTY_NAME_KEY_OPERATIONS_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations");

				IKeyOperations keyOps = (IKeyOperations) context.lookup(keyOpsJNDIName);

				mc = keyOps.getMessagingClientWithFriendlyAlias(
						friendlyKeyAlias,
						trustAlias,
						properties);

			} else if ( PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE.equals(wssAuthType) ) {

				String keyOpsJNDIName = properties.getProperty(PROPERTY_NAME_KEY_OPERATIONS_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations");

				IKeyOperations keyOps = (IKeyOperations) context.lookup(keyOpsJNDIName);

				mc = keyOps.getSSLClientAuthMessagingClientWithFriendlyAlias(
						friendlyKeyAlias,
						trustAlias,
						properties);

			} else {

				throw new Exception("Auth type : " + wssAuthType + " is not supported.");

			}
			return mc;
		} finally {
			try {
				if (context != null) context.close();
			} catch (Exception ignore) {}
		}
	}

	/**
	 * Create large file sender instance which is used to send file to EGIS messaging system.
	 *
	 * @param wssAuthType WSS authentication type
	 * @param wssUser WSS user
	 * @param usageType Password usage type
	 * @param friendlyKeyAlias Friendly key alias
	 * @param trustAlias Trust alias (only for SSL client authentication, null for others).
	 * @param runtimeProperties Properties object
	 * @return Large file sender instance is returned.
	 * @throws Exception Occurs when fails to authenticate/authorize through EGIS messaging system.
	 */
	public static LargeFileSender getLargeFileSender(String wssAuthType,
													 String wssUser, String usageType,
													 String friendlyKeyAlias,
													 String trustAlias,
													 Properties runtimeProperties )
			throws Exception {
		return new LargeFileSender(getMessagingClient(wssAuthType, wssUser, usageType, friendlyKeyAlias, trustAlias, runtimeProperties));
	}

	/**
	 * Create large file receiver instance which is used to download file from EGIS messaging system.
	 *
	 * @param wssAuthType WSS authentication type
	 * @param wssUser WSS user
	 * @param usageType Password usage type
	 * @param friendlyKeyAlias Friendly key alias
	 * @param trustAlias Trust alias (only for SSL client authentication, null for others).
	 * @param runtimeProperties Properties object
	 * @return Large file receiver instance is returned.
	 * @throws Exception Occurs when fails to authenticate/authorize through EGIS messaging system.
	 */
	public static LargeFileReceiver getLargeFileReceiver( String wssAuthType,
														  String wssUser, String usageType, String friendlyKeyAlias, String trustAlias, Properties runtimeProperties )
			throws Exception {
		return new LargeFileReceiver(getMessagingClient(wssAuthType, wssUser, usageType, friendlyKeyAlias, trustAlias, runtimeProperties));
	}

	/**
	 * Create large file sender instance which is used to send file to EGIS messaging system.
	 *
	 * @param wssAuthType WSS authentication type
	 * @param wssUser WSS user
	 * @param usageType Password usage type
	 * @param friendlyKeyAlias Friendly key alias
	 * @param trustAlias Trust alias (only for SSL client authentication, null for others).
	 * @param runtimeProperties Properties object
	 * @return Large file sender instance is returned.
	 * @throws Exception Occurs when fails to authenticate/authorize through EGIS messaging system.
	 */
	public static LargeFileRestfulSender getLargeFileRestfulSender(String wssAuthType,
																   String wssUser, String usageType,
																   String friendlyKeyAlias,
																   String trustAlias,
																   Properties runtimeProperties )
			throws Exception {
		return new LargeFileRestfulSender(getMessagingRestfulClient(wssAuthType, wssUser, usageType, friendlyKeyAlias, trustAlias, runtimeProperties));
	}

	/**
	 * Create large file receiver instance which is used to download file from EGIS messaging system.
	 *
	 * @param wssAuthType WSS authentication type
	 * @param wssUser WSS user
	 * @param usageType Password usage type
	 * @param friendlyKeyAlias Friendly key alias
	 * @param trustAlias Trust alias (only for SSL client authentication, null for others).
	 * @param runtimeProperties Properties object
	 * @return Large file receiver instance is returned.
	 * @throws Exception Occurs when fails to authenticate/authorize through EGIS messaging system.
	 */
	public static LargeFileRestfulReceiver getLargeFileRestfulReceiver( String wssAuthType,
																		String wssUser, String usageType, String friendlyKeyAlias, String trustAlias, Properties runtimeProperties )
			throws Exception {
		return new LargeFileRestfulReceiver(getMessagingRestfulClient(wssAuthType, wssUser, usageType, friendlyKeyAlias, trustAlias, runtimeProperties));
	}

	/**
	 * Send file to EGIS messaging system.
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
	public static String sendFileToScopes(String fileFullPath, String senderAppID, String senderAppType,
										  String recipientAppID, String recipientAppType, LargeFileSender largeFileSender) throws Exception {

		List<String> recipientAppIDList = new ArrayList<String>();
		recipientAppIDList.add( recipientAppID );

		List<String> recipientAppTypeList = new ArrayList<String>();
		recipientAppTypeList.add( recipientAppType );

//		Map<String, Object> inMap = new HashMap<String, Object>();
//		inMap.put(IMessagingConstants.SENDER_APP_ID, senderAppID);
//		inMap.put(IMessagingConstants.RECIPIENT_APP_ID_LIST, recipientAppIDList);
//		inMap.put(IMessagingConstants.CONVERSATION_ID, new File(fileFullPath).getName() );

		logger.info("sendFileToScopes:"
				+ " fileFullPath [" + fileFullPath + "]"
				+ " senderAppID [" + senderAppID + "]"
				+ " senderAppType [" + senderAppType + "]"
				+ " recipientAppID ["   + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

//		return largeFileSender.send( inMap, null, recipientAppTypeList, new File(fileFullPath).getAbsolutePath() );
		return largeFileSender.send(senderAppID, recipientAppIDList,new File(fileFullPath).getName() , null, recipientAppTypeList, new File(fileFullPath).getAbsolutePath() );
	}

	/**
	 * Send file to EGIS messaging system in rest.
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


	public static String sendFileToScopesViaRest(String fileFullPath,
												 String senderAppID,
												 String senderAppType,
												 String recipientAppID,
												 String recipientAppType,
												 LargeFileRestfulSender largeFileSender) throws Exception {

		List<String> recipientAppIDList = new ArrayList<String>();
		recipientAppIDList.add( recipientAppID );

		List<String> recipientAppTypeList = new ArrayList<String>();
		recipientAppTypeList.add( recipientAppType );


		logger.info("sendFileToScopesViaRest:"
				+ " fileFullPath [" + fileFullPath + "]"
				+ " senderAppID [" + senderAppID + "]"
				+ " senderAppType [" + senderAppType + "]"
				+ " recipientAppID ["   + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		return largeFileSender.send(
				senderAppID,
				recipientAppIDList,
				new File(fileFullPath).getName(),
				null,
				recipientAppTypeList,
				new File(fileFullPath).getAbsolutePath() );
	}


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
	public static Map<?,?> downloadFileFromScopes(String downloadPath, String senderAppType,
												  String recipientAppID, String recipientAppType, LargeFileReceiver largeFileReceiver)
			throws Exception {

		logger.info("downloadFileFromScopes:"
				+ " downloadPath [" + downloadPath + "]"
				+ " senderAppType [" + senderAppType + "]"
				+ " recipientAppID [" + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		return largeFileReceiver.saveLargeFile(senderAppType, recipientAppID,  recipientAppType, downloadPath );

	}
	
	/**
	 * Download file from EGIS messaging system via REST.
	 *
	 * @param downloadPath Download file location
	 * @param senderAppType Sender Application Type
	 * @param recipientAppID Recipient Application ID
	 * @param recipientAppType Recipient Application Type
	 * @param largeFileReceiver Large file restful receiver instance
	 * @return Map containing the downloaded information is returned.
	 * @throws Exception Occurs when fails to download file from EGIS messaging system.
	 */
	public static Map<?,?> downloadFileFromScopesViaRest(String downloadPath, String senderAppType,
												  String recipientAppID, String recipientAppType, LargeFileRestfulReceiver largeFileReceiver)
			throws Exception {

		logger.info("downloadFileFromScopes:"
				+ " downloadPath [" + downloadPath + "]"
				+ " senderAppType [" + senderAppType + "]"
				+ " recipientAppID [" + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		return largeFileReceiver.saveLargeFile(senderAppType, recipientAppID,  recipientAppType, downloadPath );

	}


	/**
	 * Send acknowledgement to EGIS messaging system after the file is downloaded via SOAP.
	 *
	 * @param grpId Message group ID
	 * @param recipientAppID Recipient Application ID
	 * @param recipientAppType Recipient Application Type
	 * @param largeFileReceiver Large file receiver instance
	 * @throws Exception Occurs when fails to acknowledge file to EGIS messaging system.
	 */
	public static void sendAckToScopes(String grpId,
									   String recipientAppID, String recipientAppType , LargeFileReceiver largeFileReceiver)
			throws Exception {

		logger.info("sendAckToScopes:"
				+ " grpId [" + grpId + "]"
				+ " recipientAppID [" + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		largeFileReceiver.sendAckReceived(grpId, recipientAppID, recipientAppType);
	}

	/**
	 * Send acknowledgement to EGIS messaging system after the file is downloaded via REST.
	 *
	 * @param grpId Message group ID
	 * @param recipientAppID Recipient Application ID
	 * @param recipientAppType Recipient Application Type
	 * @param largeFileReceiver Large file restful receiver instance
	 * @throws Exception Occurs when fails to acknowledge file to EGIS messaging system.
	 */
	public static void sendAckToScopesViaRest(String grpId,
									   String recipientAppID, String recipientAppType , LargeFileRestfulReceiver largeFileReceiver)
			throws Exception {

		logger.info("sendAckToScopes:"
				+ " grpId [" + grpId + "]"
				+ " recipientAppID [" + recipientAppID + "]"
				+ " recipientAppType [" + recipientAppType + "]");

		largeFileReceiver.sendAckReceived(grpId, recipientAppID, recipientAppType);
	}

}
