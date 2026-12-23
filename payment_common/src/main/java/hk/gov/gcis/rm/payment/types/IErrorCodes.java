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
 * Error code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2018/03/28 07:41:33  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.12  2017/06/13 09:19:35  marcus
 * <br/>add new error code
 * <br/>
 * <br/>
 * <br/>Revision 1.10.2.4  2017/04/13 08:47:16  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.10.2.3  2017/04/03 01:10:44  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.10.2.2  2017/03/30 03:47:44  marcus
 * <br/>from eric
 * <br/>
 * <br/>Revision 1.10.2.1  2017/03/27 02:18:51  marcus
 * <br/>from eric
 * <br/>
 * <br/>Revision 1.10  2016/03/04 03:27:06  marcus
 * <br/>new error for checking namespace uri
 * <br/>
 * <br/>Revision 1.9  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8.2.1  2007/06/22 06:06:57  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.8  2007/02/26 09:12:47  stanley
 * <br/>add PAYMENT_ERROR_DISPLAY_PREFIX "PAY-E-" according to OSP guideline v1.1
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/07/28 09:53:23  stanley
 * <br/>add 2 new error codes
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
public interface IErrorCodes  { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

	/**
     * Payment error prefix for display
     */
	public static final String PAYMENT_ERROR_DISPLAY_PREFIX	= "PAY-E-"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Payment error prefix
     */
	public static final String PAYMENT_ERROR_PREFIX					= "ERR-PAY-"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Error code when PSDO is in invalid format
     */
	public static final String INVALID_PSDO_XML_FORMAT            	= PAYMENT_ERROR_PREFIX + "9000";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when transaction ID is invalid
     */
	public static final String INVALID_TRANSACTION_ID             	= PAYMENT_ERROR_PREFIX + "9001";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when application reference ID is invalid
     */
	public static final String INVALID_APP_REF_ID 					= PAYMENT_ERROR_PREFIX + "9002";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when application ID is invalid
     */
	public static final String INVALID_APP_ID	 					= PAYMENT_ERROR_PREFIX + "9003";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when application branch code is invalid
     */
	public static final String INVALID_APP_BRANCH_CODE 				= PAYMENT_ERROR_PREFIX + "9004";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when currency code is invalid
     */
	public static final String INVALID_CURRENCY_CODE 				= PAYMENT_ERROR_PREFIX + "9005";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment amount is invalid
     */
	public static final String INVALID_PAYMENT_AMOUNT 				= PAYMENT_ERROR_PREFIX + "9006";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when locale is invalid
     */
	public static final String INVALID_LOCALE 						= PAYMENT_ERROR_PREFIX + "9007";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when return URL is invalid
     */
	public static final String INVALID_RETURN_URL 					= PAYMENT_ERROR_PREFIX + "9008";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when sender ip address is invalid
     */
	public static final String INVALID_SENDER_IP_ADDRESS 			= PAYMENT_ERROR_PREFIX + "9009";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when ip address is not registered is invalid
     */
	public static final String IP_ADDRESS_NOT_REGISTERED 			= PAYMENT_ERROR_PREFIX + "9010";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when no available payment method
     */
	public static final String NO_AVAILABLE_PAYMENT_METHOD 			= PAYMENT_ERROR_PREFIX + "9011";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to generate payment token
     */
	public static final String PAYMENT_TOKEN_GEN_FAILED 			= PAYMENT_ERROR_PREFIX + "9012";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to generate PSDO signature 
     */
	public static final String PSDO_SIGNATURE_GEN_FAILED 			= PAYMENT_ERROR_PREFIX + "9013"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to generate receipt token  
     */
	public static final String RECEIPT_TOKEN_GEN_FAILED 			= PAYMENT_ERROR_PREFIX + "9014"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to generate PSDR signature
     */
	public static final String PSDR_SIGNATURE_GEN_FAILED 			= PAYMENT_ERROR_PREFIX + "9015"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when there is double payment
     */
	public static final String DOUBLE_PAYMENT_NOT_ALLOWED 			= PAYMENT_ERROR_PREFIX + "9016";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to verify payment token
     */
	public static final String PAYMENT_TOKEN_VERIFY_FAILED 			= PAYMENT_ERROR_PREFIX + "9017"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to verify receipt token
     */
	public static final String RECEIPT_TOKEN_VERIFY_FAILED 			= PAYMENT_ERROR_PREFIX + "9018"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to encode FIDO
     */
	public static final String FIDO_ENCODE_FAILED 					= PAYMENT_ERROR_PREFIX + "9019"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to decode FIDR
     */
	public static final String FIDR_DECODE_FAILED 					= PAYMENT_ERROR_PREFIX + "9020"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment is timeout
     */
	public static final String PAYMENT_TIMEOUT 						= PAYMENT_ERROR_PREFIX + "9021"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment is cancelled
     */
	public static final String PAYMENT_CANCELLED					= PAYMENT_ERROR_PREFIX + "9022"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment is rejected
     */
	public static final String PAYMENT_REJECTED						= PAYMENT_ERROR_PREFIX + "9023"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment is not found
     */
	public static final String PAYMENT_NOT_FOUND					= PAYMENT_ERROR_PREFIX + "9024"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when there is duplicated DR 
     */
	public static final String DUPLICATE_DR_NOT_ALLOWED				= PAYMENT_ERROR_PREFIX + "9025"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when no WSS authentication type specified
     */
	public static final String NO_WSS_AUTH_TYPE_SPECIFIED			= PAYMENT_ERROR_PREFIX + "9026"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when wrong WSS authentication type specified
     */
	public static final String WRONG_WSS_AUTH_TYPE_SPECIFIED		= PAYMENT_ERROR_PREFIX + "9027"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to create WSS header
     */
	public static final String WSS_HEADER_CREATE_FAILED			    = PAYMENT_ERROR_PREFIX + "9028"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when no SOAP action specified
     */
	public static final String NO_SOAP_ACTION_SPECIFIED				= PAYMENT_ERROR_PREFIX + "9029"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when no SOAP endpoint specified
     */
	public static final String NO_SOAP_ENDPOINT_SPECIFIED			= PAYMENT_ERROR_PREFIX + "9030"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when web service timeout is reached
     */
	public static final String PAYMENT_WS_TIMEOUT					= PAYMENT_ERROR_PREFIX + "9031"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to load configuration file at Portal System
     */
	public static final String LOAD_CFG_FAILED_PORTAL_SYSTEM		= PAYMENT_ERROR_PREFIX + "9032"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to load configuration file at EGIS Payment Server
     */
	public static final String LOAD_CFG_FAILED_PAYMENT_SERVER		= PAYMENT_ERROR_PREFIX + "9033"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to verify PSDO signature
     */
	public static final String PSDO_SIGNATURE_VERIFY_FAILED			= PAYMENT_ERROR_PREFIX + "9034"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to verify PSDR signature
     */
	public static final String PSDR_SIGNATURE_VERIFY_FAILED			= PAYMENT_ERROR_PREFIX + "9035"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when invalid payment state reached
     */	
	public static final String INVALID_PAYMENT_STATE = PAYMENT_ERROR_PREFIX + "9036"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when payment is in progress
     */	
	public static final String PAYMENT_IN_PROGRESS = PAYMENT_ERROR_PREFIX + "9037"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when required namespace uri is not correct
     */	
	public static final String REQURIED_NAMESPACE_URI_IS_NOT_CORRECT = PAYMENT_ERROR_PREFIX + "9038"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
     * Error code when there is system exception
     */
	public static final String SYSTEM_EXCEPTION 				    = PAYMENT_ERROR_PREFIX + "9999"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

		
/// 2017-03-16 new web service to handle submit payment authorization
	/**
     * Error code when PaymentAuthOrder is in invalid format
     */
	public static final String INVALID_PAO_XML_FORMAT            	= PAYMENT_ERROR_PREFIX + "9101";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when Wallet Payment Token is invalid
     */
	public static final String INVALID_WALLET_PAYMENT_TOKEN         = PAYMENT_ERROR_PREFIX + "9102";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
     * Error code when Payment Server Side Value is invalid
     */
	public static final String INVALID_PAYMENT_SERVER_SIDE_VALUE         = PAYMENT_ERROR_PREFIX + "9103";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>		

 	/**
     * Error code when Payment Method Option is not available
     */
	public static final String PAYMENT_METHOD_OPTION_VALUE         = PAYMENT_ERROR_PREFIX + "9105";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
     * Error code when Payment Authorization Response has problem
     */
	public static final String INVALID_PAO_RESPONSE         = PAYMENT_ERROR_PREFIX + "9106";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
     * Error code when Process Payment Authorization Response fails
     */
	public static final String PROCESS_PAO_FAILED = PAYMENT_ERROR_PREFIX + "9107"; // $IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Error code when Process Payment Authorization Response fails
     */
	public static final String PAR_SIGNATURE_GEN_FAILED   = PAYMENT_ERROR_PREFIX + "9108";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	

	/**
     * Error code when fails to verify PA response signature
     */
	public static final String PAR_SIGNATURE_VERIFY_FAILED			= PAYMENT_ERROR_PREFIX + "9109"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
     * Error code when fail to process the BCMP webhook notification
     */
	public static final String BCMP_WEBHOOK_NOTIFICATION_FAILED		= PAYMENT_ERROR_PREFIX + "9110"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	

	/**
     * Error code when fail to process the mobile payment token verification error
     */
	public static final String MOBILE_PAYMENT_TOKEN_VERIFICATION_FAILED		= PAYMENT_ERROR_PREFIX + "9111"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	
	
	/**
     * Error code when voiding a payment request fails
     */
	public static final String VOID_PAYMENT_REQUEST_FAILED		= PAYMENT_ERROR_PREFIX + "9112"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	
	
	/**
     * Error code when a brand is invalid
     */
	public static final String VOID_INVALID_BRAND		= PAYMENT_ERROR_PREFIX + "9113"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to generate void response signature
     */
	public static final String VOID_SIGNATURE_GEN_FAILED			= PAYMENT_ERROR_PREFIX + "9114"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	/**
     * Error code when fails to verify void response signature
     */
	public static final String VOID_SIGNATURE_VERIFY_FAILED			= PAYMENT_ERROR_PREFIX + "9115"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
	 /** 
	  * Error code when session timeout
	  */
	public static final String SESSION_TIMEOUT             	= PAYMENT_ERROR_PREFIX + "9200";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	

	/**
	 * Error code when PSDR not found
	 */
	public static final String PSDR_NOT_FOUND             	= PAYMENT_ERROR_PREFIX + "9201";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	///

/// 2020-05-06 new web service to handle submit FPS
	/**
	 * Error code when FPS Order is in invalid format
	 */
	public static final String INVALID_FPSDO_XML_FORMAT            	= PAYMENT_ERROR_PREFIX + "9301";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/** 
	  * Error code when FPS order signature verification fails
	  */
	public static final String FPSOR_SIGNATURE_VERIFY_FAILED            	= PAYMENT_ERROR_PREFIX + "9302";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when Notification ID verification fails
	 */
	public static final String INVALID_NOTIFICATION_ID            	= PAYMENT_ERROR_PREFIX + "9303";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when cancel payment request is not allowed
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED		= PAYMENT_ERROR_PREFIX + "9304"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when fails to generate cancel response signature
	 */
	public static final String CANCEL_SIGNATURE_GEN_FAILED			= PAYMENT_ERROR_PREFIX + "9305"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when fails to verify cancel response signature
	 */
	public static final String CANCEL_SIGNATURE_VERIFY_FAILED			= PAYMENT_ERROR_PREFIX + "9306"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when fails to create FPS QR code
	 */
	public static final String FPS_QR_CODE_CREATION_FAILED			= PAYMENT_ERROR_PREFIX + "9307"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when cancel payment request is not allowed for approved transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_APPR_TXN		= PAYMENT_ERROR_PREFIX + "9308"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when cancel payment request is not allowed for cancelled transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_CANC_TXN		= PAYMENT_ERROR_PREFIX + "9309"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when cancel payment request is not allowed for rejected transaction
	 */
	public static final String CANCEL_PAYMENT_NOT_ALLOWED_FOR_REJT_TXN		= PAYMENT_ERROR_PREFIX + "9310"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when LDW Order is in invalid format
	 */
	public static final String INVALID_LDWDO_XML_FORMAT            	= PAYMENT_ERROR_PREFIX + "9401";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/** 
	  * Error code when LDW order signature verification fails
	  */
	public static final String LDWOR_SIGNATURE_VERIFY_FAILED            	= PAYMENT_ERROR_PREFIX + "9402";   //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

	/**
	 * Error code when fails to create LDW Payment Data
	 */
	public static final String LDW_PAYMENT_DATA_CREATION_FAILED			= PAYMENT_ERROR_PREFIX + "9403"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

}
