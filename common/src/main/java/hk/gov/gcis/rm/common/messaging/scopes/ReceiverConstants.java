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

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Constants used by LargeFileReceiver.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/09/13 03:49:20  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.8  2006/07/11 09:07:22  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.6  2006/06/16 08:39:52  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.5  2006/05/29 06:20:29  gary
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
public class ReceiverConstants {

  private ReceiverConstants() {}
	
  /**
   * Scopes sender id.
   */
  public final static String SCOPES_SENDER_ID = "SCOPES_SENDER_ID";

  /**
   * Scopes sender application type.
   */
  public final static String SCOPES_SENDER_APP_TYPE = "SCOPES_SENDER_APP_TYPE";

  /**
   * Message group id.
   */
  public final static String MESSAGE_GROUP_ID = "MESSAGE_GROUP_ID";

  /**
   * Conversation id.
   */
  public final static String CONVERSATION_ID = "CONVERSATION_ID";

  /**
   * Message id.
   */
  public final static String MESSAGE_ID = "MESSAGE_ID";

  /**
   * File path.
   */
  public final static String FILE_PATH = "FILE_PATH";

}
