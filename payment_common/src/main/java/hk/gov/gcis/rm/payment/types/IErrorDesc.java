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
 * Error description constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2018/03/28 07:41:34  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.14  2017/06/13 09:19:50  marcus
 * <br/>add new error code
 * <br/>
 * <br/>
 * <br/>Revision 1.12.2.3  2017/04/13 08:47:16  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.12.2.2  2017/04/03 01:10:44  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.12.2.1  2017/03/27 02:18:51  marcus
 * <br/>from eric
 * <br/>
 * <br/>Revision 1.12  2016/03/04 03:27:06  marcus
 * <br/>new error for checking namespace uri
 * <br/>
 * <br/>Revision 1.11  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/08/09 06:51:14  alexis
 * <br/>Revise comment
 * <br/>
 * <br/>Revision 1.7  2006/07/28 09:53:23  stanley
 * <br/>add 2 new error codes
 * <br/>
 * <br/>Revision 1.6  2006/06/30 04:14:50  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:52  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:34  alexis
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
public interface IErrorDesc { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

	/**
     * Error description when PSDO is in invalid format
     */
	public static final String INVALID_PSDO_XML_FORMAT            	= "Invalid Payment Order";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when transaction ID is invalid
     */
	public static final String INVALID_TRANSACTION_ID             	= "Invalid Transaction ID";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when application reference ID is invalid
     */
	public static final String INVALID_APP_REF_ID 					= "Invalid Application Reference ID";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when application ID is invalid
     */
	public static final String INVALID_APP_ID	 					= "Invalid Application ID";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when application branch code is invalid
     */
	public static final String INVALID_APP_BRANCH_CODE 				= "Invalid Application Branch Code";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when currency code is invalid
     */
	public static final String INVALID_CURRENCY_CODE 				= "Invalid Currency Code";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when payment amount is invalid
     */
	public static final String INVALID_PAYMENT_AMOUNT 				= "Invalid Payment Amount";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when locale is invalid
     */
	public static final String INVALID_LOCALE 						= "Invalid Locale Code";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when return URL is invalid
     */
	public static final String INVALID_RETURN_URL 					= "Invalid Return URL";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when sender ip address is invalid
     */
	public static final String INVALID_SENDER_IP_ADDRESS 			= "Invalid Sender IP Address";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when ip address is not registered is invalid
     */
	public static final String IP_ADDRESS_NOT_REGISTERED 			= "IP Address not authorize to use EGIS Online Payment service";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when no available payment method
     */
	public static final String NO_AVAILABLE_PAYMENT_METHOD 			= "No Available Payment Method";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to generate payment token
     */
	public static final String PAYMENT_TOKEN_GEN_FAILED 			= "Payment Token Generate Failed at EGIS Payment Server";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to generate PSDO signature 
     */
	public static final String PSDO_SIGNATURE_GEN_FAILED 			= "PSDO Signatutre Generate Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to generate receipt token  
     */
	public static final String RECEIPT_TOKEN_GEN_FAILED 			= "Receipt Token Generate Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to generate PSDR signature
     */
	public static final String PSDR_SIGNATURE_GEN_FAILED 			= "PSDR Signatutre Generate Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when there is double payment
     */
	public static final String DOUBLE_PAYMENT_NOT_ALLOWED 			= "Double Payment Not Allowed";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to verify payment token
     */
	public static final String PAYMENT_TOKEN_VERIFY_FAILED 			= "Payment Token Verify Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to verify receipt token
     */
	public static final String RECEIPT_TOKEN_VERIFY_FAILED 			= "Receipt Token Verify Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to encode FIDO
     */
	public static final String FIDO_ENCODE_FAILED 					= "FIDO Encoding Error at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to decode FIDR
     */
	public static final String FIDR_DECODE_FAILED 					= "FIDR Decoding Error at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when payment is timeout
     */
	public static final String PAYMENT_TIMEOUT 						= "Payment Timeout"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when payment is cancelled
     */
	public static final String PAYMENT_CANCELLED					= "Payment Cancelled"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when payment is rejected
     */
	public static final String PAYMENT_REJECTED						= "Payment Rejected"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when payment is not found
     */
	public static final String PAYMENT_NOT_FOUND					= "Payment Not Found"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when there is duplicated DR 
     */
	public static final String DUPLICATE_DR_NOT_ALLOWED				= "Duplicate DR Not Allowed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when no WSS authentication type specified
     */
	public static final String NO_WSS_AUTH_TYPE_SPECIFIED			= "No WSS Authentication Type Specified"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when wrong WSS authentication type specified
     */
	public static final String WRONG_WSS_AUTH_TYPE_SPECIFIED		= "Wrong WSS Authentication Type Specified. Must be WSS_USERNAME_PASSWORD or WSS_X509_CERTIFICATE"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to create WSS header
     */
	public static final String WSS_HEADER_CREATE_FAILED			    = "Create WSS Header failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when no SOAP action specified
     */
	public static final String NO_SOAP_ACTION_SPECIFIED				= "NO SOAP Action Identifier Specified"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when no SOAP endpoint specified
     */
	public static final String NO_SOAP_ENDPOINT_SPECIFIED			= "NO SOAP Endpoint Identifier Specified"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when web service timeout is reached
     */
	public static final String PAYMENT_WS_TIMEOUT					= "Payment Web Service Timeout"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to load configuration file at Portal System
     */
	public static final String LOAD_CFG_FAILED_PORTAL_SYSTEM		= "Loading of configuration file failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to load configuration file at EGIS Payment Server
     */
	public static final String LOAD_CFG_FAILED_PAYMENT_SERVER		= "Loading of configuration file failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to verify PSDO signature
     */
	public static final String PSDO_SIGNATURE_VERIFY_FAILED			= "PSDO Signature Verify Failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to verify PSDR signature
     */
	public static final String PSDR_SIGNATURE_VERIFY_FAILED			= "PSDR Signature Verify Failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Error description when invalid payment state reached
     */	
	public static final String INVALID_PAYMENT_STATE = "Invalid payment state reached"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when required namespace uri is not correct
     */	
	public static final String REQURIED_NAMESPACE_URI_IS_NOT_CORRECT = "Required namespace uri is not correct";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Error description when payment is in progress
     */	
	public static final String PAYMENT_IN_PROGRESS = "Payment in progress"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
		
	/**
     * Error description when there is system exception
     */
	public static final String SYSTEM_EXCEPTION 				    = "System Exception"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

/// 2017-03-16 new web service to handle submit payment authorization
	/**
     * Error description when PaymentAuthOrder is in invalid format
     */
	public static final String INVALID_PAO_XML_FORMAT            	= "Invalid Payment Authorization Order";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Error description when Wallet Payment Token is invalid
     */
	public static final String INVALID_WALLET_PAYMENT_TOKEN         = "Invalid Wallet Payment Token";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when Payment Server Side Value is invalid
     */
	public static final String INVALID_PAYMENT_SERVER_SIDE_VALUE    = "Invalid Payment Server Side Value";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

 
	/**
     * Error description when Mobile Payment Channel Type is invalid
     */
	public static final String INVALID_PAO_RESPONSE    = "Invalid Payment Authorization Response";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Error description when Mobile Payment Channel Type is invalid
     */
	public static final String PROCESS_PAO_FAILED    = "Process Payment Authorization Failed";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>			
	
	/**
     * Error description when fails to verify PA response signature
     */
	public static final String PAR_SIGNATURE_GEN_FAILED 			= "PAR Signatutre Generate Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	
	
	/**
     * Error description when fails to generate PAR signature
     */
	public static final String PAR_SIGNATURE_VERIFY_FAILED 			= "PA Response Signature Verify Failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	
	
	/**
     * Error description when fail to process the BCMP webhook notification
     */
	public static final String BCMP_WEBHOOK_NOTIFICATION_FAILED 	= "Process BCMP Webhook Notification Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	

	/**
     * Error description when fail to process the mobile payment token verification error
     */
	public static final String MOBILE_PAYMENT_TOKEN_VERIFICATION_FAILED 	= "Mobile Payment Token Verification Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	

	/**
     * Error description when voiding a payment request fails
     */
	public static final String VOID_PAYMENT_REQUEST_FAILED 	= "Voiding Payment Request Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	
	
	/**
     * Error description when a brand is invalid
     */
	public static final String VOID_INVALID_BRAND 	= "Missing merchant privilege 'Void'."; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error description when fails to generate void response signature
     */
	public static final String VOID_SIGNATURE_GEN_FAILED			= "Void Signature Generation Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error description when fails to verify void response signature
     */
	public static final String VOID_SIGNATURE_VERIFY_FAILED			= "Void Signature Verification Failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error description when session timeout
     */
	public static final String SESSION_TIMEOUT             	= "Session Timeout";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	

	/**
	 * Error description when PSDR not found
	 */
	public static final String PSDR_NOT_FOUND             	= "PSDR Not found";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

///

/// 2020-05-06 new web service to handle submit FPS
	/**
	 * Error description when FPS order is in invalid format
	 */
	public static final String INVALID_FPSDO_XML_FORMAT            	= "Invalid FPS Order";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/** 
	  * Error description when FPS order signature verification fails
	  */
	public static final String FPSOR_SIGNATURE_VERIFY_FAILED            	= "FPS Order Signature Verify Failed at Portal System";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when FPS order signature verification fails
	 */
	public static final String INVALID_NOTIFICATION_ID            	= "Invalid Notification ID";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when cancel payment request is not allowed
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED			= "Cancel Payment Request is not allowed";

	/**
	 * Error description when fails to generate cancel response signature
	 */
	public static final String CANCEL_SIGNATURE_GEN_FAILED			= "Cancel Signature Generation Failed at EGIS Payment Server"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when fails to verify cancel response signature
	 */
	public static final String CANCEL_SIGNATURE_VERIFY_FAILED			= "Cancel Signature Verification Failed at Portal System"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when fails to create FPS QR code
	 */
	public static final String FPS_QR_CODE_CREATION_FAILED			= "FPS QR Code Creation Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when cancel payment request is not allowed for approved transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_APPR_TXN		= "Cancel Payment Request for already approved transaction is not allowed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when cancel payment request is not allowed for cancelled transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_CANC_TXN		= "Cancel Payment Request for already cancelled transaction is not allowed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when cancel payment request is not allowed for rejected transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_REJT_TXN		= "Cancel Payment Request for already rejected transaction is not allowed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when LDW Order is in invalid format
	 */
	public static final String INVALID_LDWDO_XML_FORMAT            	= "Invalid LDW Order";    //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/** 
	  * Error description when LDW order signature verification fails
	  */
	public static final String LDWOR_SIGNATURE_VERIFY_FAILED            	= "LDW Order Signature Verify Failed at Portal System";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error description when fails to create LDW Payment Data
	 */
	public static final String LDW_PAYMENT_DATA_CREATION_FAILED			= "LDW Payment Data Creation Failed"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

}