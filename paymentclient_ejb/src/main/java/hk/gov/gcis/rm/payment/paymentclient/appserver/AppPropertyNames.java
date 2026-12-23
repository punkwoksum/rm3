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

package hk.gov.gcis.rm.payment.paymentclient.appserver;

/**
 * Online Payment Interfaces property keys used in application layer.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.23  2018/03/28 07:54:35  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.22  2018/03/26 16:36:28  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.21  2017/06/13 09:20:31  marcus
 * <br/>add time token
 * <br/>
 * <br/>Revision 1.20  2016/04/20 07:48:32  marcus
 * <br/>split background recovery to batch
 * <br/>
 * <br/>Revision 1.19  2014/08/01 10:58:54  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.18  2014/03/13 09:35:12  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.17  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.16.2.1  2007/06/22 06:07:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.16  2006/11/10 09:57:56  alexis
 * <br/>Enhancement:
 * <br/>1. Remove payment server friendly key alias property key
 * <br/>2. Add verification of trusted certificate (from key management module) property key
 * <br/>
 * <br/>Revision 1.15  2006/10/13 06:44:32  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.14  2006/08/07 07:17:35  alexis
 * <br/>Add signature verification support
 * <br/>
 * <br/>Revision 1.13  2006/07/03 02:25:03  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.12  2006/06/29 09:00:09  stanley
 * <br/>add perf stat and log SOAP msg properties
 * <br/>
 * <br/>Revision 1.11  2006/06/28 04:00:57  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.10  2006/06/27 12:33:17  alexis
 * <br/>Add new property key
 * <br/>
 * <br/>Revision 1.9  2006/06/27 09:13:34  stanley
 * <br/>revised
 * <br/>
 * <br/>Revision 1.8  2006/06/09 09:38:28  alexis
 * <br/>Revise payment source
 * <br/>
 * <br/>Revision 1.7  2006/06/09 08:34:55  alexis
 * <br/>Revise payment source
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:16:32  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 13:02:04  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */


public final class AppPropertyNames {

  //Properties are used in Portal System
  /**
   * WS Timeout property key
   */
  public final static String WS_TIMEOUT_PROPERTY = "WS_TIMEOUT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * WS maximum retry count property key
   */
  public final static String WS_MAX_RETRY_COUNT_PROPERTY = "WS_MAX_RETRY_COUNT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * WS authentication type property key
   */
  public final static String WS_AUTH_TYPE_PROPERTY = "WS_AUTH_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * WSS user property key
   */
  public final static String WS_WSS_USER_PROPERTY = "WS_WSS_USER"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Portal system friendly key alias property key
   */
  public final static String PORTAL_SYSTEM_FRIENDLY_KEY_ALIAS_PROPERTY = "PORTAL_SYSTEM_FRIENDLY_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Portal system trust key alias property key
   */
  public final static String PORTAL_SYSTEM_TRUST_KEY_ALIAS_PROPERTY = "PORTAL_SYSTEM_TRUST_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit payment request SOAP action property key
   */
  public final static String SUBMIT_PAYMENT_REQUEST_SOAP_ACTION_PROPERTY = "SUBMIT_PAYMENT_REQUEST_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit payment request SOAP endpoint property key
   */
  public final static String SUBMIT_PAYMENT_REQUEST_SOAP_END_POINT_PROPERTY = "SUBMIT_PAYMENT_REQUEST_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Receive payment result SOAP action property key
   */
  public final static String RECEIVE_PAYMENT_RESULT_SOAP_ACTION_PROPERTY = "RECEIVE_PAYMENT_RESULT_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Receive payment result SOAP endpoint property key
   */
  public final static String RECEIVE_PAYMENT_RESULT_SOAP_END_POINT_PROPERTY = "RECEIVE_PAYMENT_RESULT_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery SOAP action property key
   */
  public final static String BACKGROUND_RECOVERY_SOAP_ACTION_PROPERTY = "BACKGROUND_RECOVERY_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery SOAP endpoint property key
   */
  public final static String BACKGROUND_RECOVERY_SOAP_END_POINT_PROPERTY = "BACKGROUND_RECOVERY_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery interval property key
   */
  public final static String BACKGROUND_RECOVERY_INTERVAL_PROPERTY = "BACKGROUND_RECOVERY_INTERVAL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery JMS queue jndi name property key
   */
  public final static String BACKGROUND_RECOVERY_JMS_QUEUE_JNDI_NAME_PROPERTY = "BACKGROUND_RECOVERY_JMS_QUEUE_JNDI_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery JMS connection factory name property key
   */
  public final static String BACKGROUND_RECOVERY_JMS_CONNECTION_FACTORY_PROPERTY = "BACKGROUND_RECOVERY_JMS_CONNECTION_FACTORY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Default background recovery timeout property key
   */
  public final static String DEFAULT_BACKGROUND_RECOVERY_TIMEOUT_PROPERTY = "DEFAULT_BACKGROUND_RECOVERY_TIMEOUT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Default background recovery timeout properties key (for mobile transaction)
	 */
	public final static String DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_TIMEOUT_PROPERTY 	          = "DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_TIMEOUT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Default payment token expiration in seconds property key
	 */
	public final static String DEFAULT_PAYMENT_TOKEN_EXPIRATION_IN_SECS_PROPERTY = "DEFAULT_PAYMENT_TOKEN_EXPIRATION_IN_SECS"; // $IGN_Always_define_constants_in_an_interface$<Working as intended>
	
  /**
   * Default background recovery batch size property key
   */
  public final static String DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE_PROPERTY ="DEFAULT_BACKGROUND_RECOVERY_BATCH_SIZE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  /**
   * Default maximum background recovery day property key
   */
  public final static String DEFAULT_MAX_BACKGROUND_RECOVERY_DAY_PROPERTY = "DEFAULT_MAX_BACKGROUND_RECOVERY_DAY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Default maximum background recovery count property key
   */
  public final static String DEFAULT_MAX_BACKGROUND_RECOVERY_COUNT_PROPERTY = "DEFAULT_MAX_BACKGROUND_RECOVERY_COUNT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
 
	/**
	 * Default maximum background recovery batch size property key
	 */
	public final static String DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_BATCH_SIZE_PROPERTY       = "DEFAULT_BACKGROUND_RECOVERY_PAY_AUTH_BATCH_SIZE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
  /**
   * Payment method availability enquiry SOAP action property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_SOAP_ACTION_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability enquiry SOAP endpoint property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_SOAP_END_POINT_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability enquiry interval property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_INTERVAL_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_INTERVAL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability enquiry JMS queue jndi name property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_JMS_QUEUE_JNDI_NAME_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_JMS_QUEUE_JNDI_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability enquiry JMS connection factory name property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_JMS_CONNECTION_FACTORY_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_JMS_CONNECTION_FACTORY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Log performance statistic property key
   */
  public static final String LOG_PERF_STAT_PROPERTY = "LOG_PERF_STAT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Log SOAP message property key
   */
  public static final String LOG_SOAP_MSG_PROPERTY = "LOG_SOAP_MSG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Verify PSDO signature indicator property key
   */
  public static final String VERIFY_PSDO_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_PSDO_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Verify PSDR signature indicator property key
   */
  public static final String VERIFY_PSDR_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_PSDR_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Verify void payment signature indicator property key
   */
  public static final String VERIFY_VOID_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_VOID_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Verify FPS order request signature indicator property key (obsolete)
   */
  public static final String VERIFY_FPSOR_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_FPSOR_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Verify NOTI PSDR signature indicator property key
   */
  public static final String VERIFY_NOTI_PSDR_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_NOTI_PSDR_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Verify FPS PSDR signature indicator property key
   */
  public static final String VERIFY_FPSPSDR_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_FPSPSDR_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Verify LDW order request signature indicator property key
   */
  public static final String VERIFY_LDWOR_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_LDWOR_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Verify cancel payment signature indicator property key
   */
  public static final String VERIFY_CANCEL_SIGNATURE_INDICATOR_PROPERTY = "VERIFY_CANCEL_SIGNATURE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Verify certificates between the one found from PSDO/PSDR's signature and the trusted certificate stored in Key Management Module indicator property key
   */
  public static final String VERIFY_TRUSTED_CERTIFICATE_INDICATOR_PROPERTY = "VERIFY_TRUSTED_CERTIFICATE_INDICATOR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

//  /**
//   * Use the URL in the proximity file
//   */
//  public static final String PAYMENT_STATUS_ENQUIRY_USE_PROXIMITY_FILE = "PAYMENT_STATUS_ENQUIRY_USE_PROXIMITY_FILE";

  /**
   * Background recovery EJB remote JNDI name property.
   */
  public static final String PROPERTY_NAME_BACKGROUND_RECOVERY_EJB_REMOTE_JNDI_NAME = "BACKGROUND_RECOVERY_EJB_REMOTE_JNDI_NAME";

  /**
   * Online payment EJB remote JNDI name property.
   */
  public static final String PROPERTY_NAME_ONLINE_PAYMENT_EJB_REMOTE_JNDI_NAME = "ONLINE_PAYMENT_EJB_REMOTE_JNDI_NAME";

  /**
   * Online status enquiry EJB remote JNDI name property.
   */
  public static final String PROPERTY_NAME_ONLINE_STATUS_ENQUIRY_EJB_REMOTE_JNDI_NAME = "ONLINE_STATUS_ENQUIRY_EJB_REMOTE_JNDI_NAME";

  /**
   * Payment config enquiry EJB remote JNDI name property.
   */
  public static final String PROPERTY_NAME_PAYMENT_CONFIG_ENQUIRY_EJB_REMOTE_JNDI_NAME = "PAYMENT_CONFIG_ENQUIRY_EJB_REMOTE_JNDI_NAME";

  /**
   * Payment config enquiry EJB remote JNDI name property.
   */
  public static final String PROPERTY_NAME_PAYMENT_MANAGEMENT_EJB_REMOTE_JNDI_NAME = "PAYMENT_MANAGEMENT_EJB_REMOTE_JNDI_NAME";
  
  private AppPropertyNames() {}
}
