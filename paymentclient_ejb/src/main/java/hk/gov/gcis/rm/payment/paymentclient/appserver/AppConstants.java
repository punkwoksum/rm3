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
 * Online Payment Interfaces constants used in application layer.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2017/05/08 09:18:03  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.14.2.1  2017/04/28 09:27:59  marcus
 * <br/>add selectedChannelType and selectedSubType
 * <br/>
 * <br/>Revision 1.14  2014/01/29 08:47:10  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.13  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.12.2.2  2007/06/22 06:07:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.12.2.1  2007/05/21 07:20:13  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.12  2006/10/13 06:44:32  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.11  2006/06/29 09:01:41  stanley
 * <br/>remove IS_PERF_TEST_LOGGING_ON
 * <br/>
 * <br/>Revision 1.10  2006/06/28 04:00:57  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.9  2006/06/27 12:34:25  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.8  2006/06/14 09:22:17  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.7  2006/06/08 04:16:32  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.5  2006/05/17 13:01:32  alexis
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

public final class AppConstants {
	
	//	DAO Name
	/**
	 * Online payment dao name
	 */
	public static final String ONLINE_PAYMENT_DAO_NAME          		= "ONLINE_PAYMENT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Online status enquiry dao name
	 */
	public static final String ONLINE_STATUS_ENQUIRY_DAO_NAME          	= "ONLINE_STATUS_ENQUIRY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Background recovery dao name
	 */
	public static final String BACKGROUND_RECOVERY_DAO_NAME     		= "BACKGROUND_RECOVERY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment config enquiry dao name
	 */
	public static final String PAYMENT_METHOD_AVAIL_ENQ_DAO_NAME        = "PAYMENT_METHOD_AVAIL_ENQ"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	//	Entity Bean Field Names
	/**
	 * Payment ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_ID                 	= "paymentID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Application ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_APPLICATION_ID             	= "applicationID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Branch code entity bean field name 
	 */
	public static final String ENTITY_BEAN_BRANCH_CODE                	= "branchCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Transaction ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_TRANSACTION_ID             	= "transactionID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Application reference ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_APPLICATION_REF_ID          	= "applicationRefID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Currency code entity bean field name 
	 */
	public static final String ENTITY_BEAN_CURRENCY_CODE              	= "currencyCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment amount entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_AMOUNT             	= "paymentAmount"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Locale entity bean field name 
	 */
	public static final String ENTITY_BEAN_LOCALE                    	= "locale"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Return url entity bean field name 
	 */
	public static final String ENTITY_BEAN_RETURN_URL                 	= "returnURL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * IP address entity bean field name 
	 */
	public static final String ENTITY_BEAN_IP_ADDR                    	= "ipAddr"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Preferred payment method list entity bean field name 
	 */
	public static final String ENTITY_BEAN_PREF_PAYMENT_METHOD_LIST    	= "prefPaymentMethodList"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * PSDO generation date entity bean field name 
	 */
	public static final String ENTITY_BEAN_PSDO_GEN_DATE_TIME           = "psdoGenDateTime"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment status entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_STATUS             	= "paymentStatus"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Attempt no entity bean field name 
	 */
	public static final String ENTITY_BEAN_ATTEMPT_NO                 	= "attemptNo"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Available payment method list entity bean field name 
	 */
	public static final String ENTITY_BEAN_AVAIL_PAYMENT_METHOD_LIST    = "availPaymentMethodList"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Recovery retry count entity bean field name 
	 */
	public static final String ENTITY_BEAN_RECOVERY_RETRY_COUNT        	= "recoveryRetryCount"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Export status entity bean field name 
	 */
	public static final String ENTITY_BEAN_EXPORT_STATUS        	    = "exportStatus"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Export batch ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_EXPORT_BATCH_ID              = "exportBatchID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Recon fi file ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_RECON_FI_FILE_ID        	    = "reconFiFileID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Recon status entity bean field name 
	 */
	public static final String ENTITY_BEAN_RECON_STATUS        	        = "reconStatus"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Settlement date entity bean field name 
	 */
	public static final String ENTITY_BEAN_SETTLEMENT_DATE        	    = "settlementDate"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Create date entity bean field name 
	 */
	public static final String ENTITY_BEAN_CREATE_DATE_TIME            	= "createDateTime"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment token entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_TOKEN              	= "paymentToken"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Signature entity bean field name 
	 */
	public static final String ENTITY_BEAN_SIGNATURE                 	= "signature"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Signature generation date entity bean field name 
	 */
	public static final String ENTITY_BEAN_SIGN_GEN_DATE_TIME           = "signGenDateTime"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Selected payment method code entity bean field name 
	 */
	public static final String ENTITY_BEAN_SELECTED_PAYMENT_METHOD_CODE = "selectedPaymentMethodCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Selected fi code entity bean field name 
	 */
	public static final String ENTITY_BEAN_SELECTED_FI_CODE            	= "selectedFiCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Selected channel type entity bean field name
	 */
	public static final String ENTITY_BEAN_SELECTED_CHANNEL_TYPE        = "selectedChannelType"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Selected sub type entity bean field name
	 */
	public static final String ENTITY_BEAN_SELECTED_SUB_TYPE            = "selectedSubType"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Fi link key entity bean field name 
	 */
	public static final String ENTITY_BEAN_FI_LINK_KEY                 	= "fiLinkKey"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Merchant ID entity bean field name 
	 */
	public static final String ENTITY_BEAN_MERCHANT_ID                	= "merchantID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Merchant name entity bean field name 
	 */
	public static final String ENTITY_BEAN_MERCHANT_NAME              	= "merchantName"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Transaction code entity bean field name 
	 */
	public static final String ENTITY_BEAN_TRAN_CODE                  	= "tranCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Operation code entity bean field name 
	 */
	public static final String ENTITY_BEAN_OPER_CODE                  	= "operCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * User data entity bean field name 
	 */
	public static final String ENTITY_BEAN_USER_DATA                  	= "userData"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Encrypted FIDO entity bean field name 
	 */
	public static final String ENTITY_BEAN_ENCRYPTED_FIDO             	= "encryptedFIDO"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Receipt token entity bean field name 
	 */
	public static final String ENTITY_BEAN_RECEIPT_TOKEN              	= "receiptToken"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Brand name entity bean field name 
	 */
	public static final String ENTITY_BEAN_BRAND_NAME                 	= "brandName"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Response code entity bean field name 
	 */
	public static final String ENTITY_BEAN_RESPONSE_CODE              	= "responseCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Fi trace key entity bean field name 
	 */
	public static final String ENTITY_BEAN_FI_TRACE_KEY                	= "fiTraceKey"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/** CanRetry entity bean field name
	 */
	public static final String ENTITY_BEAN_CAN_RETRY                	= "canRetry"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * RejectReason entity bean field name
	 */
	public static final String ENTITY_BEAN_REJECT_REASON                	= "rejectReason"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * PSDR generation date entity bean field name 
	 */
	public static final String ENTITY_BEAN_PSDR_GEN_DATE_TIME           = "psdrGenDateTime"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment summary html entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_SUMMARY_HTML        	= "paymentSummaryHTML"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment summary xml entity bean field name 
	 */
	public static final String ENTITY_BEAN_PAYMENT_SUMMARY_XML         	= "paymentSummaryXML"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Payment method active indicator entity bean field name 
	 */
	public static final String ENTITY_BEAN_ACTIVE_IND         	        = "activeInd"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Preferred payment server site ID list entity bean field name 
	 */
	public static final String ENTITY_BEAN_PREF_PAYMENT_SERVER_SITE_ID_LIST  = "prefPaymentServerSiteIDList"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	  /**
	   * Payment client module name.
	   */
	  public static final String GCIS_RM_PAYMENT_CLIENT_MODULE_NAME = "gcis_rm_paymentclient"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	  private AppConstants() {}
	
}
