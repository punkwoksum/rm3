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
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.messaging.client.PropertyNames;
import hk.gov.gcis.ss.messaging.types.IMessagingConstants;
import hk.gov.gcis.ss.messaging.webserver.elements.asyncmessaging.AsyncRequest;
import hk.gov.gcis.ss.messaging.webserver.elements.pullack.PullAckResponse;

import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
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
 * Large file receiver.  This class helps to receive large files from EGIS.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.22  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.21  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.20  2006/06/30 10:05:55  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.19  2006/06/30 02:36:56  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.18  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.17  2006/06/15 11:10:41  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.16  2006/06/15 10:37:25  edmond
 * <br/>Rename SCOPES to EGIS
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
public class LargeFileReceiver {
  //public constant(s) -- BEGIN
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
  public LargeFileReceiver(MessagingClient client) {
    log = Logger.getLogger(this.getClass());

    this.rcptClient = client;
  }

  /**
   * @param rcptAppId Recipient application ID
   * @param rcptAppType Recipient application type
   *
   * @return List of message group ID with message status "sent" in EGIS
   *
   * @throws Exception
   */
  //public String [] enquireMsgGrpInQueue(String rcptAppId, String rcptAppType) throws Exception {
  //SOAPMessage requestMsg = SoapUtils.emptyMessage();
  //SOAPMessage responseMsg;
  //
  //Map inMap = new HashMap();
  //inMap.put(IMessagingConstants.RECIPIENT_APP_ID, rcptAppId);
  //
  //if(rcptAppType != null)
  //inMap.put(IMessagingConstants.RECIPIENT_APP_TYPE, rcptAppType);
  //
  //rcptClient.addMessageEnquiryRequest(requestMsg, inMap);
  //responseMsg = rcptClient.sendMessageEnquiryRequest(requestMsg);
  //
  //if(responseMsg.getSOAPBody().hasFault()) {
  //FaultEntry fault = SoapUtils.getFaultEntry(responseMsg);
  //
  //log.logError("fault from SCOPES: "+fault.getDetailCode()+" -- "+fault.getDetailDescription());
  //throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
  //}
  //
  //MessageStatusResponse res = rcptClient.getMessageStatusEnquiryResponse(responseMsg);
  //MessageStatus [] status = res.getMessageStatus();
  //
  //Vector blackList = new Vector();
  //Vector candidate = new Vector();
  //
  //System.out.println("status list = "+status.length);
  //
  //for(int i=0; i<status.length; i++) {
  //String grpId = status[i].getGrpId();
  //System.out.println("grpId = "+grpId);
  //
  //if(blackList.contains(grpId)) {
  //continue;
  //
  //} else {
  //MsgStatEnum e = status[i].getMsgStat();
  //System.out.println("status = "+e.toString());
  //
  //// add message to black list if status is not
  //// "sent"
  //if(e.getType() != MsgStatEnum.R_TYPE) {
  //blackList.add(grpId);
  //
  //// remove from candidate if one of
  //// the message in the group is not sent
  //// to SCOPES
  //if(candidate.contains(grpId))
  //candidate.remove(candidate.indexOf(grpId));
  //
  //} else {
  //// check black list to see whether
  //// the message group is black listed
  //// or not
  //if(!blackList.contains(grpId)) {
  //if(!candidate.contains(grpId))
  //candidate.add(grpId);
  //}
  //}
  //}
  //}
  //
  //System.out.println("blackList = "+blackList.size());
  //System.out.println("candidate = "+candidate.size());
  //
  //String [] list = new String [candidate.size()];
  //candidate.toArray(list);
  //
  //return list;
  //}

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
  public Map saveLargeFile(String senderAppType, String rcptAppId, String rcptAppType, String savePath, String fileName)
    throws Exception {
    Map msgAttrMap = null;

    SOAPMessage requestMsg = SoapUtils.emptyMessage();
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

    rcptClient.addSinglePullRequest(requestMsg, inMap, senderAppType, rcptAppType);
    SOAPMessage response = rcptClient.sendSinglePullRequest(requestMsg);

    if (response.getSOAPBody().hasFault()) {
      SOAPFault sfault = response.getSOAPBody().getFault();
      FaultEntry fault = SoapUtils.getFaultEntry(response);

      log.logError("SOAP fault: " + sfault.getFaultCode() + " -- " + sfault.getFaultString());
      log.logError("fault from SCOPES: " + fault.getDetailCode() + " -- " + fault.getDetailDescription());
      throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
    }

    AsyncRequest request = rcptClient.getAsyncRequest(response);
    String msgGrpId = null;

    if (request != null && request.isFormatB()) {
      log.logDebug("retrieve message attributes from SCOPES response");

      msgAttrMap = new Hashtable();
      msgGrpId = request.getGroupId();
      String convId = request.getConvserationId();
      String senderId = request.getSenderAppId();
      String retSenderAppType = request.getSenderAppType();
      String msgId = request.getMessageId();
      String filePath = rcptClient.getFilePath(msgGrpId);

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

  //public String [] saveLargeFiles(String savePath) throws Exception {
  //SOAPMessage requestMsg = SoapUtils.emptyMessage();
  //
  //Map inMap = new HashMap();
  //
  //inMap.put(PropertyNames.LARGE_ATTACHMENT_SUPPORT_PROPERTY, "Y");
  //inMap.put(PropertyNames.LARGE_ATTACHMENT_DIR_PROPERTY, savePath);
  //
  //rcptClient.addBatchPullRequest(requestMsg, inMap);
  //SOAPMessage response = rcptClient.sendBatchPullRequest(requestMsg);
  //
  //if(response.getSOAPBody().hasFault()) {
  //SOAPFault sfault = response.getSOAPBody().getFault();
  //FaultEntry fault = SoapUtils.getFaultEntry(response);
  //
  //log.logError("SOAP fault: "+sfault.getFaultCode()+" -- "+sfault.getFaultString());
  //log.logError("fault from SCOPES: "+fault.getDetailCode()+" -- "+fault.getDetailDescription());
  //throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
  //}
  //
  //SOAPMessage[] msgs = rcptClient.getMsgsFromResponse(response);
  //int size = (msgs == null) ? 0 : msgs.length;
  //Vector grpList = new Vector();
  //
  //for (int i = 0; i < size; i++) {
  //AsyncRequest request = rcptClient.getAsyncRequest(msgs[i]);
  //
  //if (request != null && request.isFormatB()) {
  //String grpId = request.getGroupId();
  //
  //if(!grpList.contains(grpId))
  //grpList.add(grpId);
  //}
  //}
  //
  //log.logInfo(""+grpList.size()+" files received from SCOPES");
  //String [] list = new String [grpList.size()];
  //grpList.toArray(list);
  //
  //return list;
  //}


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
    SOAPMessage requestMsg = SoapUtils.emptyMessage();

    Map inMap = new HashMap();
    if (rcptAppId != null) {
      inMap.put(IMessagingConstants.RECIPIENT_APP_ID, rcptAppId);
    }
    //if (rcptAppType != null) inMap.put(IMessagingConstants.RECIPIENT_APP_TYPE, rcptAppType);
    //if (msgId!=null) inMap.put(IMessagingConstants.MESSAGE_ID, msgId);
    if (msgGrpId != null) {
      inMap.put(IMessagingConstants.GROUP_ID, msgGrpId);
    }

    rcptClient.addPullAckRequest(requestMsg, inMap, rcptAppType);
    SOAPMessage response = rcptClient.sendPullAckRequest(requestMsg);

    if (response.getSOAPBody().hasFault()) {
      SOAPFault sfault = response.getSOAPBody().getFault();
      FaultEntry fault = SoapUtils.getFaultEntry(response);

      log.logError("SOAP fault: " + sfault.getFaultCode() + " -- " + sfault.getFaultString());
      log.logError("fault from SCOPES: " + fault.getDetailCode() + " -- " + fault.getDetailDescription());
      throw new ApplicationException(fault.getDetailCode(), fault.getDetailDescription());
    }

    PullAckResponse objRes = rcptClient.getPullAckResponse(response);
    Date ackTS = objRes.getAckTs();

    log.logInfo("pull acknowledgement is received by SCOPES at " + ackTS);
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
  private MessagingClient rcptClient;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
