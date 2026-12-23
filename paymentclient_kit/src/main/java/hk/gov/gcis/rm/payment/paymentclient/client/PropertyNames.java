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

/**
 * Online Payment Interfaces property keys used.<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2017/06/13 09:30:30  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>
 * <br/>Revision 1.3.2.2  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.3.2.1  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.3  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2.2.1  2007/06/22 06:15:05  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2007/02/22 10:42:13  stanley
 * <br/>1) return PSDRStatusInfo instead of PSDR
 * <br/>2) proximity config of SCOPES messaging client
 * <br/>3) add getSignatureDate()
 * <br/>
 * <br/>Revision 1.1.1.1  2006/08/23 04:51:47  stanley
 * <br/>no message
 * <br/>
 * <br>
 * <br>
  * @version $Revision$<br>
 * <br>
 * <br>
 */

public class PropertyNames {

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
   * Background recovery for payment authorization SOAP action property key
   */
  public final static String BACKGROUND_RECOVERY_PAY_AUTH_SOAP_ACTION_PROPERTY = "BACKGROUND_RECOVERY_PAY_AUTH_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Background recovery for payment authorization SOAP endpoint property key
   */
  public final static String BACKGROUND_RECOVERY_PAY_AUTH_SOAP_END_POINT_PROPERTY = "BACKGROUND_RECOVERY_PAY_AUTH_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Payment method availability enquiry SOAP action property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_SOAP_ACTION_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability enquiry SOAP endpoint property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_SOAP_END_POINT_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method selection SOAP action property key
   */
  public final static String PAYMENT_METHOD_SELECTION_SOAP_ACTION_PROPERTY = "PAYMENT_METHOD_SELECTION_SOAP_ACTION";//$IGN_Always_define_constants_in_an_interface$<Working as intended>
  /**
   * Payment method selection SOAP endpoint property key
   */
  public final static String PAYMENT_METHOD_SELECTION_SOAP_END_POINT_PROPERTY  = "PAYMENT_METHOD_SELECTION_SOAP_END_POINT";//$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
	 * Void payment SOAP action property key
	 */
	public final static String VOID_PAYMENT_SOAP_ACTION_PROPERTY = "VOID_PAYMENT_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Void payment SOAP endpoint property key
	 */
	public final static String VOID_PAYMENT_SOAP_END_POINT_PROPERTY = "VOID_PAYMENT_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
  /**
	 * Cancel payment SOAP action property key
	 */
	public final static String CANCEL_PAYMENT_SOAP_ACTION_PROPERTY = "CANCEL_PAYMENT_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Cancel payment SOAP endpoint property key
	 */
	public final static String CANCEL_PAYMENT_SOAP_END_POINT_PROPERTY = "CANCEL_PAYMENT_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Log performance statistic property key
	 */
  public static final String LOG_PERF_STAT_PROPERTY = "LOG_PERF_STAT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Log SOAP message property key
   */
  public static final String LOG_SOAP_MSG_PROPERTY = "LOG_SOAP_MSG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit payment request SOAP action property key
   */
  public final static String SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_ACTION_PROPERTY = "SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit payment request SOAP endpoint property key
   */
  public final static String SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_END_POINT_PROPERTY = "SUBMIT_PAYMENT_AUTH_REQUEST_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>  
  
  /**
   * Submit fps order request SOAP action property key
   */
  public final static String SUBMIT_FPS_ORDER_REQUEST_SOAP_ACTION_PROPERTY = "SUBMIT_FPS_ORDER_REQUEST_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit fps payment request SOAP endpoint property key
   */
  public final static String SUBMIT_FPS_ORDER_REQUEST_SOAP_END_POINT_PROPERTY = "SUBMIT_FPS_ORDER_REQUEST_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended> 
  
  /**
   * Submit ldw order request SOAP action property key
   */
  public final static String SUBMIT_LDW_ORDER_REQUEST_SOAP_ACTION_PROPERTY = "SUBMIT_LDW_ORDER_REQUEST_SOAP_ACTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Submit ldw payment request SOAP endpoint property key
   */
  public final static String SUBMIT_LDW_ORDER_REQUEST_SOAP_END_POINT_PROPERTY = "SUBMIT_LDW_ORDER_REQUEST_SOAP_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended> 
  
  /**
   * Submit payment auth request REST endpoint property key
   */
  public final static String SUBMIT_PAYMENT_AUTH_REQUEST_REST_END_POINT_PROPERTY = "SUBMIT_PAYMENT_AUTH_REQUEST_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Submit payment request REST endpoint property key
   */
  public final static String SUBMIT_PAYMENT_REQUEST_REST_END_POINT_PROPERTY = "SUBMIT_PAYMENT_REQUEST_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Receive payment result REST endpoint property key
   */
  public final static String RECEIVE_PAYMENT_RESULT_REST_END_POINT_PROPERTY = "RECEIVE_PAYMENT_RESULT_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Payment method availability enquiry REST endpoint property key
   */
  public final static String PAYMENT_METHOD_AVAIL_ENQ_REST_END_POINT_PROPERTY = "PAYMENT_METHOD_AVAIL_ENQ_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Background recovery REST endpoint property key
   */
  public final static String BACKGROUND_RECOVERY_REST_END_POINT_PROPERTY = "BACKGROUND_RECOVERY_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Background recovery payment auth REST endpoint property key
   */
  public final static String BACKGROUND_RECOVERY_PAY_AUTH_REST_END_POINT_PROPERTY = "BACKGROUND_RECOVERY_PAY_AUTH_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Void payment REST endpoint property key
   */
  public final static String VOID_PAYMENT_REST_END_POINT_PROPERTY = "VOID_PAYMENT_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Cancel payment REST endpoint property key
   */
  public final static String CANCEL_PAYMENT_REST_END_POINT_PROPERTY = "CANCEL_PAYMENT_REST_END_POINT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Payment method selection REST endpoint property key
   */
  public final static String PAYMENT_METHOD_SELECTION_REST_END_POINT_PROPERTY = "PAYMENT_METHOD_SELECTION_REST_END_POINT";//$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Submit fps order REST endpoint property key
   */
  public final static String SUBMIT_FPS_ORDER_REST_END_POINT_PROPERTY = "SUBMIT_FPS_ORDER_REQUEST_REST_END_POINT";//$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Submit ldw order REST endpoint property key
   */
  public final static String SUBMIT_LDW_ORDER_REST_END_POINT_PROPERTY = "SUBMIT_LDW_ORDER_REQUEST_REST_END_POINT";//$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  
  /**
   * Log SOAP message property key
   */
  public final static String LOG_REST_MSG_PROPERTY = "LOG_REST_MSG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
  * Payment webservice type
  */
  public final static String PAYMENT_WS_TYPE = "PAYMENT_WS_TYPE";
}
