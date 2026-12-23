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
 * Activity description constants.<br>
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
public interface IActivityDesc { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  //Activity description at portal system
  /**
   * Activity description when PSDO is ready at Portal System
   */
  public static final String PSDO_READY_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Payment Server Digital Order (PSDO) is ready at Portal System";
	
  /**
   * Activity description when PSDO signature is received at Portal System
   */
  public static final String PSDO_SIG_PAYMENT_TOKEN_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Signature and Payment Token of PSDO are received at Portal System successfully";
	
  /**
   * Activity description when Receipt token is received at Portal System
   */
  public static final String RECEIPT_TOKEN_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Receipt Token of PSDR is received at Portal System successfully";
	
  /**
   * Activity description when PSDR signature is received at Portal System
   */
  public static final String PSDR_SIG_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Signature of PSDR is received at Portal System successfully";
  
  /**
   * Activity description when FPS order is received at Portal System
   */
  public static final String FPS_ORDER_READY_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "FPS Order is ready at Portal System";
  
  /**
    when FPS order response is received at Portal System
   */
  public static final String FPS_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "FPS Order Response received at Portal System";
  
  /**
   * Activity description when FPS PSDR signature is received at Portal System
   */
  public static final String FPS_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	"Signature of FPS PSDR is received at Portal System successfully";
  
  /**
   * Activity description when Cancel Payment PSDR signature is received at Portal System
   */
  public static final String CANCEL_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = "Signature of Cancel Payment is received at Portal System successfully";; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity description when FPS QR Payload is being retrieved at Portal System
   */
  public static final String FPS_FPS_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM = "FPS QR Payload retrieval at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * Activity description when LDW order is received at Portal System
   */
  public static final String LDW_ORDER_READY_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "LDW Order is ready at Portal System";
  
  /**
   * Activity description when LDW order response is received at Portal System
   */
  public static final String LDW_ORDER_RESPONSE_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "LDW Order Response received at Portal System";
  
  /**
   * Activity description when LDW PSDR signature is received at Portal System
   */
  public static final String LDW_PSDR_SIG_RECEIVED_PORTAL_SYSTEM = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	"Signature of LDW PSDR is received at Portal System successfully";
  
  /**
   * Activity description when LDW QR Payload is being retrieved at Portal System
   */
  public static final String LDW_LDW_QR_PAYLOAD_RETRIEVAL_PORTAL_SYSTEM = "LDW QR Payload retrieval at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	
  //Activity description at payment server
  /**
   * Activity description when PSDO is received at EGIS Payment Server
   */
  public static final String PSDO_RECEIVED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Payment Server Digital Order (PSDO) received at EGIS Payment Server";
	
  /**
   * Activity description when PSDO Signature and payment token are received at EGIS Payment Server
   */
  public static final String PSDO_SIG_PAYMENT_TOKEN_GENERATED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Signature and Payment Token of PSDO are generated at EGIS Payment Server successfully";
	
  /**
   * Activity description when token can be verified at EGIS Payment Server
   */
  public static final String TOKEN_VERIFIED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Verification of the Payment Token at EGIS Payment Server is successful";
	
  /**
   * Activity description when FIDO is generated at EGIS Payment Server
   */
  public static final String FIDO_GENERATED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Financial Insititution Digital Order (FIDO) is generated at EGIS Payment Server successfully";
	
  /**
   * Activity description when FIDR is received at EGIS Payment Server
   */
  public static final String FIDR_RECEIVED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Financial Insititution Digital Order (FIDR) is received and decrypted at EGIS Payment Server successfully";
	
  /**
   * Activity description when receipt token is generated at EGIS Payment Server
   */
  public static final String RECEIPT_TOKEN_GENERATED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Receipt Token of PSDR is generated at EGIS Payment Server successfully";
	
  /**
   * Activity description when receipt token can be verified at EGIS Payment Server
   */
  public static final String RECEIPT_TOKEN_VERIFIED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Verification of the Receipt Token at EGIS Payment Server is successful";
	
  /**
   * Activity description when PSDR signature is generated at EGIS Payment Server
   */
  public static final String PSDR_SIG_GENERATED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Signature of PSDR is generated at EGIS Payment Server successfully";
	
  /**
   * Activity description when status enquiry is triggered at EGIS Payment Server
   */
  public static final String STATUS_ENQUIRY_TRIGGERED_PAYMENT_SERVER = //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
    "Status Enquiry is triggered at EGIS Payment Server";

	/**
   * Activity description when payment authoization order is received at EGIS Payment Server
   */
	public static final String PAO_RECEIVED_PAYMENT_SERVER 	=  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
		"Payment Aurthorization is received at EGIS Payment Server";
		
	/**
   * Activity description when payment authoization order is received at EGIS Payment Server
   */
	public static final String PAO_COMPLETE_PAYMENT_SERVER 	=  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
		"Payment Aurthorization is completed at EGIS Payment Server";	

	/**
     * Activity description when payment authoization order is received at EGIS Payment Server
     */
	public static final String PAR_SIG_GENERATED_PAYMENT_SERVER 	=  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
		"Signature of PAR is generated at EGIS Payment Server successfully";			

	/**
	 * Activity description for payment method selection at EGIS Payment Server
	 */
	public static final String PAYMENT_METHOD_SELECTION_SERVER= "Payment method selection is completed at EGIS payment server";
}

