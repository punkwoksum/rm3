/*
 * ******************************************
 * Copyright (c) 2020. The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Varmeego Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: egis rm common
 * ******************************************
 */

package hk.gov.gcis.rm.common.messaging.scopes;

import java.util.Arrays;
import java.util.Hashtable;
import java.util.Map;
import java.util.TreeMap;

import jakarta.ws.rs.core.Response;

import hk.gov.gcis.rm.common.exception.ApplicationException;
import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.ss.common.jaxb.ScopesFault;
import hk.gov.gcis.ss.messaging.client.PropertyNames;
import hk.gov.gcis.ss.messaging.client.restful.MessagingRestfulClient;
import hk.gov.gcis.ss.messaging.client.restful.vo.SinglePullResponseResult;
import hk.gov.gcis.ss.messaging.jaxb.pullack.MessagePullAcknowledgementResponse;
import hk.gov.gcis.ss.messaging.types.IMessagingConstants;
import hk.gov.gcis.ss.messaging.webserver.elements.asyncmessaging.AsyncRequest;


/**
 * Large file receiver.  This class helps to receive large files from EGIS.
 */
public class LargeFileRestfulReceiver {


    /**
     * Constructor for the class.
     * <p>
     * The Message client's default properties should include:
     * <p>
     * AUTH_TYPE<br>
     * WSS_USERNAME (if AUTH_TYPE is WSS_USERNAME_PASSWORD)<br>
     * WSS_PASSWORD (if AUTH_TYPE is WSS_USERNAME_PASSWORD)<br>
     * <br>
     * ASYN_MSG_END_POINT<br>
     * ASYN_MSG_SOAP_ACTION<br>
     * <br>
     * TEST_MSG_END_POINT<br>
     * TEST_MSG_SOAP_ACTION<br>
     * <br>
     * GRP_MSG_CONF_END_POINT<br>
     * GRP_MSG_CONF_SOAP_ACTION<br>
     * <br>
     * MSG_ENQ_END_POINT<br>
     * MSG_ENQ_SOAP_ACTION<br>
     * <br>
     * @param client Message client
     */
    public LargeFileRestfulReceiver(MessagingRestfulClient client) {
        log = Logger.getLogger(this.getClass());
        this.client = client;
    }

    /**
     * <p>Save large file to the directory specified by <code>savePath</code>.
     * The file name follows the original file name.
     *
     * @param senderAppType sender application type
     * @param rcptAppId recipient application ID
     * @param rcptAppType recipient application type
     * @param savePath The root directory of the large file destination
     *
     * @return The group message attributes map
     *
     * @throws Exception
     */
    public Map saveLargeFile(String senderAppType, String rcptAppId, String rcptAppType, String savePath)
            throws Exception {
        return saveLargeFile(senderAppType, rcptAppId, rcptAppType, savePath, null);
    }

    /**
     * Save large file to the file path specified by <code>fileName</code>.
     *
     * @param senderAppType sender application type
     * @param rcptAppId recipient application ID
     * @param rcptAppType recipient application type
     * @param savePath The root directory of the large file destination
     * @param fileName The file name of the saved file
     * @return The group message attributes map
     * @throws Exception
     */
    public Map saveLargeFile(String senderAppType,
                             String rcptAppId,
                             String rcptAppType,
                             String savePath,
                             String fileName)
            throws Exception {
    	Map msgAttrMap = null;

        Map inMap = new Hashtable();

        inMap.put(PropertyNames.LARGE_ATTACHMENT_SUPPORT_PROPERTY, "Y");

        if (rcptAppId != null) {
            inMap.put(IMessagingConstants.RECIPIENT_APP_ID, rcptAppId);
        } else {
            throw new Exception("Recipient APP ID cannot be null");
        }

        if (savePath != null && savePath.trim().length() > 0) {
            inMap.put(PropertyNames.LARGE_ATTACHMENT_DIR_PROPERTY, savePath);
        }

        if (fileName != null && fileName.trim().length() > 0) {
            inMap.put(PropertyNames.LARGE_ATTACHMENT_FILE_PROPERTY, fileName);
        }

        inMap.put(IMessagingConstants.SENDER_APP_TYPE, senderAppType);
        inMap.put(IMessagingConstants.RECIPIENT_APP_TYPE, rcptAppType);

        Response resp = client.sendSinglePullRequest(inMap);
//    System.setProperty("msgPropFile", msgPropFileSystemProp); //restore system property
        if (resp.getStatus() != Response.Status.OK.getStatusCode()) {
            ScopesFault fault = client.getScopesFault(resp);
            log.logDebug(client.getScopesFaultAsString(fault));
            String m_faultCode = fault.getCode();
            log.logDebug("faultCode:" + m_faultCode);
            log.logDebug("faultDesc:" + fault.getDescription());
            throw new ApplicationException(fault.getCode(), fault.getDescription());
        }
        
        SinglePullResponseResult result = client.getSinglePullResponseResult(resp);
        AsyncRequest request = client.getAsyncRequest(result.getMessage());

        String msgGrpId = null;
        
        if (request != null && request.isFormatB()) {
            log.logDebug("retrieve message attributes from SCOPES response");

            msgAttrMap = new Hashtable();
            msgGrpId = request.getGroupId();
            String convId = request.getConvserationId();
            String senderId = request.getSenderAppId();
            String retSenderAppType = request.getSenderAppType();
            String msgId = request.getMessageId();
            String filePath = client.getFilePath(msgGrpId);
            
            if (msgGrpId != null) {
              msgAttrMap.put(ReceiverConstants.MESSAGE_GROUP_ID, msgGrpId);
              log.logDebug(ReceiverConstants.MESSAGE_GROUP_ID + "=" + msgGrpId);
            }

            if (convId != null) {
              msgAttrMap.put(ReceiverConstants.CONVERSATION_ID, convId);
              log.logDebug(ReceiverConstants.CONVERSATION_ID + " = " + convId);
            }

            if (senderId != null) {
              msgAttrMap.put(ReceiverConstants.SCOPES_SENDER_ID, senderId);
              log.logDebug(ReceiverConstants.SCOPES_SENDER_ID + "=" + senderId);
            }

            if (retSenderAppType != null) {
              msgAttrMap.put(ReceiverConstants.SCOPES_SENDER_APP_TYPE, retSenderAppType);
              log.logDebug(ReceiverConstants.SCOPES_SENDER_APP_TYPE + "=" + retSenderAppType);
            }

            if (msgId != null) {
              msgAttrMap.put(ReceiverConstants.MESSAGE_ID, msgId);
              log.logDebug(ReceiverConstants.MESSAGE_ID + "=" + msgId);
            }

            if (filePath != null) {
              msgAttrMap.put(ReceiverConstants.FILE_PATH, filePath);
              log.logDebug(ReceiverConstants.FILE_PATH + "=" + filePath);
            }
          }

          if (msgAttrMap != null) {
            log.logInfo("group message " + msgGrpId + " received from SCOPES");
          } else {
            log.logInfo("no group message received from SCOPES");
          }

          return msgAttrMap;
    }

    /**
     * Send large file received acknowledge to the EGIS.
     *
     * @param msgGrpId message group id
     * @param rcptAppId recipient application id
     * @param rcptAppType recipient application type
     * @throws Exception exception in sending acknowledge.
     */
    public void sendAckReceived(String msgGrpId, String rcptAppId, String rcptAppType)
            throws Exception {
//    SOAPMessage requestMsg = SoapUtils.emptyMessage();

//    Map inMap = new HashMap();
//    if (rcptAppId != null) {
//      inMap.put(IMessagingConstants.RECIPIENT_APP_ID, rcptAppId);
//    }
//    //if (rcptAppType != null) inMap.put(IMessagingConstants.RECIPIENT_APP_TYPE, rcptAppType);
//    //if (msgId!=null) inMap.put(IMessagingConstants.MESSAGE_ID, msgId);
//    if (msgGrpId != null) {
//      inMap.put(IMessagingConstants.GROUP_ID, msgGrpId);
//    }

//    client.addPullAckRequest(requestMsg, inMap, rcptAppType);
        Map inMap = this.preparePullAckMap(rcptAppId, rcptAppType, null, null, msgGrpId);
        Response resp = client.sendPullAckRequest(inMap);

        if (resp.getStatus() == Response.Status.OK.getStatusCode()) {

            MessagePullAcknowledgementResponse messagePullAcknowledgementResponse = client.getPullAckResponse(resp);
//      m_singlePullResult = client.getSinglePullResponseResult(resp);
//      if (showResponse) {
//            log.logDebug("resp_hdr:" + resp.getHeaders());
            client.showResponseAsString(messagePullAcknowledgementResponse, MessagePullAcknowledgementResponse.class);
            //
            //    }
            String ackTS = messagePullAcknowledgementResponse.getAckTs();
            log.logInfo("pull acknowledgement is received by SCOPES at " + ackTS);
            //  messagePullAcknowledgementResponse.getAckTs();
        } else {
            ScopesFault fault = client.getScopesFault(resp);
            log.logDebug(client.getScopesFaultAsString(fault));
            String m_faultCode = fault.getCode();
            log.logDebug("faultCode:" + m_faultCode);
            log.logDebug("faultDesc:" + fault.getDescription());
            throw new ApplicationException(fault.getCode(), fault.getDescription());
        }


    }


    protected Map preparePullAckMap(String rcptAppId, String rcptAppType, String msgId, String convId, String grpId) {
        Map map = new TreeMap();

        map.put(IMessagingConstants.RECIPIENT_APP_ID, rcptAppId);
        map.put(IMessagingConstants.RECIPIENT_APP_TYPE, rcptAppType);
        if (msgId != null) {
            map.put(IMessagingConstants.MESSAGE_ID, Arrays.asList(msgId.split(",")));
        }
        if (convId != null) {
            map.put(IMessagingConstants.CONVERSATION_ID, convId);
        }

        if (grpId != null) {
            map.put(IMessagingConstants.GROUP_ID, grpId);
        }

        return map;
    }


    //public method(s) -- END

    //protected constant(s) -- BEGIN
    //protected constant(s) -- END

    //protected method(s) -- BEGIN
    //protected method(s) -- END

    //private method(s) -- BEGIN
    //private method(s) -- END

    //private data member(s) -- BEGIN
    private Logger log;
    private MessagingRestfulClient client;
    //private data member(s) -- END

    //private constant(s) -- BEGIN
    //private constant(s) -- END
}
