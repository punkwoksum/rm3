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

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.ss.common.jaxb.ScopesFault;
import hk.gov.gcis.ss.messaging.client.restful.MessagingRestfulClient;
import hk.gov.gcis.ss.messaging.jaxb.grpcfm.GrpMsgConfirmResponse;
import hk.gov.gcis.ss.messaging.types.IMessageType;
import hk.gov.gcis.ss.messaging.types.IMessagingConstants;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LargeFileRestfulSender {

    public LargeFileRestfulSender(MessagingRestfulClient client) {
        this.client = client;
        log = Logger.getLogger(this.getClass());
    }

    public String send(String senderAppID,
                       List<String> recipientAppIDList,
                       String conversationId,
                       String senderAppType,
                       List<String> rcptAppType,
                       String sourceFilePath)
            throws Exception {
        log.logInfo("==>LargeFileRestfulSender.send large file request for file " + senderAppType+","+ sourceFilePath);

        Map<String, Object> inMap = new MapGenerator()
                .setSenderAppId(senderAppID)
                .setSenderAppType(senderAppType)
                .setRecipientAppIdList(recipientAppIDList)
                .setConversationId(conversationId )
                .setFireAndForget()
                .setRecipientAppType(rcptAppType).getMap();
        log.logInfo("after generate map");

        Response respMsg = client.sendAsyncLargeAttachmentRequest(
                inMap,
                new java.util.Date().toString().getBytes(),
                MediaType.TEXT_PLAIN,
                sourceFilePath,
                null);


        String grpId = "";

        if (respMsg.getStatus() == Response.Status.OK.getStatusCode()) {
            GrpMsgConfirmResponse response = client.getGrpMsgConfirmResponse(respMsg);

            grpId = response.getGrpId();
            log.logDebug("groupId:" + grpId);


            client.showResponseAsString(response, GrpMsgConfirmResponse.class);

        } else {
            ScopesFault fault = client.getScopesFault(respMsg);
            log.logDebug(client.getScopesFaultAsString(fault));
            String m_faultCode = fault.getCode();
            log.logDebug("faultCode:" + m_faultCode);
            log.logDebug("faultDesc:" + fault.getDescription());
        }


        log.logInfo("response is received for the large file request (group ID = " + grpId + ")");

        return grpId;
    }

    private Logger log;
    MessagingRestfulClient client;



    private class  MapGenerator {
        Map <String, Object>  map ;

        public MapGenerator(){
            map = new HashMap<String, Object>();
        }

        public MapGenerator setFireAndForget(){
            map.put(IMessagingConstants.MESSAGE_TYPE, IMessageType.FIREFORGET);
            return this;
        }
        public MapGenerator setSenderAppId(String senderAppId){
            map.put (IMessagingConstants.SENDER_APP_ID, senderAppId);
            return this;
        }
        public MapGenerator setSenderAppType(String senderAppType){
            map.put (IMessagingConstants.SENDER_APP_TYPE, senderAppType);
            return this;
        }

        public MapGenerator setRecipientAppIdList(List<String> receiverAppIdList){
            map.put (IMessagingConstants.RECIPIENT_APP_ID_LIST, receiverAppIdList);
            return this;
        }

        public MapGenerator setRecipientAppType(List<String> receiverAppType){
            map.put(IMessagingConstants.RECIPIENT_APP_TYPE, receiverAppType);
            return this;
        }

        public MapGenerator setConversationId(String conversationId){
            map.put (IMessagingConstants.CONVERSATION_ID, conversationId);
            return this;
        }

        public Map<String, Object> getMap(){
            return map;
        }

    }

}
