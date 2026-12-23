/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.messaging.scopes;

import hk.gov.gcis.rm.common.exception.ApplicationException;
import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import hk.gov.gcis.ss.common.webserver.elements.FaultEntry;
import hk.gov.gcis.ss.messaging.jaxb.msgenq.MsgStatEnum;
import hk.gov.gcis.ss.messaging.jaxb.msgenq.MessageStatusEnquiryResponse;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.messaging.types.IMessageType;
import hk.gov.gcis.ss.messaging.types.IMessagingConstants;
import hk.gov.gcis.ss.messaging.webserver.elements.grpmsgconfirm.GrpMsgConfirmResponse;
import hk.gov.gcis.ss.messaging.webserver.elements.testmsg.TestMsgRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.xml.soap.SOAPFault;
import jakarta.xml.soap.SOAPMessage;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END


/**
 * Large file sender.  This class helps to sender large files
 * from EGIS<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.14  2007/02/02 09:44:07  andrew
 * <br/>change message type to fire-and-forget.
 * <br/>
 * <br/>Revision 1.13  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.12  2006/07/11 08:32:09  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.11  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.10  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.9  2006/06/15 11:10:41  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.8  2006/06/15 10:37:25  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.7  2006/05/29 06:19:51  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.15  2006/05/29 05:58:45  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class LargeFileSender {
  //public constant(s) -- BEGIN

  /**
   * Message group status in progress.
   */
  public final static int MSG_GRP_STATUS_IN_PROGRESS = 0;

  /**
   * Message group status received.
   */
  public final static int MSG_GRP_STATUS_RECEIVED_BY_CLIENT = 1;

  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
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
  public LargeFileSender(MessagingClient client) {
    log = Logger.getLogger(this.getClass());

    this.senderClient = client;
  }

  /**
   * Send a large file to EGIS Messaging Service.
   *
   * @param inMap properties that will be added to the SOAP header,
   *				the following properties must be included:
   *
   *				IMessagingConstants.RECIPIENT_APP_ID_LIST -- Vector of the recipient list
   *
   * @param senderAppType The sender application type
   *
   * @param rcptAppType The list of recipient application type
   *
   * @param sourceFilePath The file to be sent
   *
   * @return Message group ID that referencing the large file
   * @deprecated use {@link #send(String, List, String, String, List, String)} instead
   * @throws Exception exception in sending.
   */
  public String send(Map inMap, String senderAppType, List rcptAppType, String sourceFilePath)
    throws Exception {
    log.logInfo("send large file request for file " + sourceFilePath);
    SOAPMessage soapMsg = SoapUtils.emptyMessage();
    TestMsgRequest request = new TestMsgRequest();
    request.setMessage(new java.util.Date().toString());

    SoapUtils.addBody(soapMsg, request);

    //ensure the message type is correct
    //inMap.put(IMessagingConstants.MESSAGE_TYPE, IMessageType.REQUEST);
    inMap.put(IMessagingConstants.MESSAGE_TYPE, IMessageType.FIREFORGET);

    SOAPMessage respMsg = null;
    GrpMsgConfirmResponse response = null;

    respMsg = senderClient.sendAsyncLargeAttachmentRequest(soapMsg, inMap, senderAppType, rcptAppType, sourceFilePath);

    if (respMsg.getSOAPBody().hasFault()) {
      SOAPFault sfault = respMsg.getSOAPBody().getFault();
      FaultEntry fault = SoapUtils.getFaultEntry(respMsg);

      log.logError("SOAP fault: " + sfault.getFaultCode() + " -- " + sfault.getFaultString());
      log.logError("fault from SCOPES: " + fault.getDetailCode() + " -- " + fault.getDetailDescription());
      throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
    }

    response = senderClient.getGrpMsgConfirmResponse(respMsg);
    String grpId = response.getGroupId();

    log.logInfo("response is received for the large file request (group ID = " + grpId + ")");

    return grpId;
  }

  /**
   * Send a large file to EGIS Messaging Service.
   *
   * @param senderAppID The sender app id
   * @param recipientAppIDList recipient app id list
   * @param conversationId conversation id
   * @param senderAppType The sender application type
   * @param rcptAppType The list of recipient application type
   * @param sourceFilePath The file to be sent
   * @return Message group ID that referencing the large file
   * @throws Exception exception in sending.
   */
  public String send(String senderAppID,
                     List<String> recipientAppIDList,
                     String conversationId,
                     String senderAppType,
                     List<String> rcptAppType,
                     String sourceFilePath)
          throws Exception {
    log.logInfo("==>LargeFileSender.send large file request for file "  +senderAppType+","+  sourceFilePath);

    SOAPMessage soapMsg = SoapUtils.emptyMessage();
    TestMsgRequest request = new TestMsgRequest();
    request.setMessage(new java.util.Date().toString());

    SoapUtils.addBody(soapMsg, request);

    Map<String, Object> inMap = new HashMap<String, Object>();
    inMap.put(IMessagingConstants.SENDER_APP_ID, senderAppID);
    inMap.put(IMessagingConstants.RECIPIENT_APP_ID_LIST, recipientAppIDList);
    inMap.put(IMessagingConstants.CONVERSATION_ID, conversationId);

    //ensure the message type is correct
    inMap.put(IMessagingConstants.MESSAGE_TYPE, IMessageType.FIREFORGET);

    SOAPMessage respMsg = null;
    GrpMsgConfirmResponse response = null;

    respMsg = senderClient.sendAsyncLargeAttachmentRequest(soapMsg, inMap, senderAppType, rcptAppType, sourceFilePath);

    if (respMsg.getSOAPBody().hasFault()) {
      SOAPFault sfault = respMsg.getSOAPBody().getFault();
      FaultEntry fault = SoapUtils.getFaultEntry(respMsg);

      log.logError("SOAP fault: " + sfault.getFaultCode() + " -- " + sfault.getFaultString());
      log.logError("fault from SCOPES: " + fault.getDetailCode() + " -- " + fault.getDetailDescription());
      throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
    }

    response = senderClient.getGrpMsgConfirmResponse(respMsg);
    String grpId = response.getGroupId();

    log.logInfo("response is received for the large file request (group ID = " + grpId + ")");

    return grpId;
  }


  /**
   * Enquire message status.
   * @param senderAppId Sender application ID
   * @param senderAppType Sender application type
   * @param msgGrpId Message group ID
   * @return int status of the message.  MSG_GRP_STATUS_IN_PROGRESS or MSG_GRP_STATUS_RECEIVED_BY_CLIENT
   * @throws Exception
   */
  public int enquireMessageStatus(String senderAppId, String senderAppType, String msgGrpId)
    throws Exception {
    SOAPMessage requestMsg = SoapUtils.emptyMessage();
    SOAPMessage responseMsg;

    Map inMap = new HashMap();
    inMap.put(IMessagingConstants.SENDER_APP_ID, senderAppId);

    if (senderAppType != null) {
      inMap.put(IMessagingConstants.SENDER_APP_TYPE, senderAppType);
    }

    inMap.put(IMessagingConstants.GROUP_ID, msgGrpId);

    senderClient.addMessageEnquiryRequest(requestMsg, inMap);
    responseMsg = senderClient.sendMessageEnquiryRequest(requestMsg);

    if (responseMsg.getSOAPBody().hasFault()) {
      SOAPFault sfault = responseMsg.getSOAPBody().getFault();
      FaultEntry fault = SoapUtils.getFaultEntry(responseMsg);

      log.logError("SOAP fault: " + sfault.getFaultCode() + " -- " + sfault.getFaultString());
      log.logError("fault from SCOPES: " + fault.getDetailCode() + " -- " + fault.getDetailDescription());
      throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
    }

      MessageStatusEnquiryResponse res = senderClient.getMessageStatusEnquiryResponse(responseMsg);
      List<MessageStatusEnquiryResponse.MessageStatus> status = res.getMessageStatus();

    int overallStatus = MSG_GRP_STATUS_RECEIVED_BY_CLIENT;

      for (MessageStatusEnquiryResponse.MessageStatus messageStatus : status) {
          MsgStatEnum e = messageStatus.getMsgStat();

          if (!e.value().equals(MsgStatEnum.S.value())) {
              overallStatus = MSG_GRP_STATUS_IN_PROGRESS;
              break;
          }
      }

    return overallStatus;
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
  private MessagingClient senderClient;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
