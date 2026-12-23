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
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.types;

/**
 * Activity code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8.2.3  2017/04/03 01:10:44  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.8.2.2  2017/03/28 09:18:12  marcus
 * <br/>update point to notes
 * <br/>
 * <br/>Revision 1.8.2.1  2017/03/27 02:18:51  marcus
 * <br/>from eric
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:35  alexis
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
public interface IActivityCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  /**
   * Payment activity prefix
   */
  public static final String PAYMENT_ACTIVITY_PREFIX = "ACT-PAY-"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  //Activity code at portal system
	
  /**
   * Activity code when PSDO is ready at Portal System
   */
  public static final String PSDO_READY_PORTAL_SYSTEM = "9000"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when PSDO signature is received at Portal System
   */
  public static final String PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM = "9001"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when Receipt token is received at Portal System
   */
  public static final String RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM = "9002"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when PSDR signature is received at Portal System
   */
  public static final String PSDR_SIG_RECEIVED_PORTAL_SYSTEM = "9003"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code for FPS order is ready at Portal System
   */
  public static final String FPS_ORDER_READY_PORTAL_SYSTEM = "9004"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when FPS order response is received at Portal System
   */
  public static final String FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM = "9005"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when FPS PSDR signature is received at Portal System
   */
  public static final String FPS_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = "9006"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when Cancel Payment PSDR signature is received at Portal System
   */
  public static final String CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = "9007"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when FPS QR Payload is being retrieved at Portal System
   */
  public static final String FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM = "9008"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code for LDW order is ready at Portal System
   */
  public static final String LDW_ORDER_READY_PORTAL_SYSTEM = "9009"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when LDW order response is received at Portal System
   */
  public static final String LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM = "9010"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when LDW PSDR signature is received at Portal System
   */
  public static final String LDW_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = "9011"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity code when LDW QR Payload is being retrieved at Portal System
   */
  public static final String LDW_LDW_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM = "9012"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  
  //Activity code at payment server
  /**
   * Activity code when PSDO is received at EGIS Payment Server
   */
  public static final String PSDO_RECEIVED_PAYMENT_SERVER = "9030"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when PSDO Signature and payment token are received at EGIS Payment Server
   */
  public static final String PSDO_SIG_PAYMENT_TOKEN_GENERATED_PAYMENT_SERVER = "9031"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when token can be verified at EGIS Payment Server
   */
  public static final String TOKEN_VERIFIED_PAYMENT_SERVER = "9032"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when FIDO is generated at EGIS Payment Server
   */
  public static final String FIDO_GENERATED_PAYMENT_SERVER = "9033"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when FIDR is received at EGIS Payment Server
   */
  public static final String FIDR_RECEIVED_PAYMENT_SERVER = "9034"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when receipt token is generated at EGIS Payment Server
   */
  public static final String RECEIPT_TOKEN_GENERATED_PAYMENT_SERVER = "9035"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when receipt token can be verified at EGIS Payment Server
   */
  public static final String RECEIPT_TOKEN_VERIFIED_PAYMENT_SERVER = "9036"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when PSDR signature is generated at EGIS Payment Server
   */
  public static final String PSDR_SIG_GENERATED_PAYMENT_SERVER = "9037"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Activity code when status enquiry is triggered at EGIS Payment Server
   */
  public static final String STATUS_ENQUIRY_TRIGGERED_PAYMENT_SERVER = "9038"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
   * Activity code when payment Authorization Order is received at EGIS Payment Server
   */
	public static final String PAO_RECEIVED_PAYMENT_SERVER 					= "9100"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
   * Activity code when payment Authorization Order is received at EGIS Payment Server
   */
	public static final String PAO_COMPLETE_PAYMENT_SERVER 					= "9101"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Activity code when PAR signature is generated at EGIS Payment Server
     */
	public static final String PAR_SIG_GENERATED_PAYMENT_SERVER 					= "9102"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
	 * Activity code for payment method selection
	 */
	public static final String PAYMENT_METHOD_SELECTION ="9201";//$IGN_Avoid_unnecessary_modifiers$<Working as intended>
}
