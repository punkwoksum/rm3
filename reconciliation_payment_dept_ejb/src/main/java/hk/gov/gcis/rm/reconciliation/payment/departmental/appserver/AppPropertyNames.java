/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver;

/**
 * Payment reconciliation property keys used in application layer.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.17  2022/06/23 08:01:29  Alvis Ching
 * <br/>add BCSP constants
 * <br/>
 * <br/>Revision 1.16  2014/08/04 08:01:29  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.15  2014/03/13 11:03:24  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.14  2013/04/23 07:03:18  ericau
 * <br/>BOCI will send recon files from Mon to Sun, but credit transactions to the bank account on Mon to Fri only.
 * <br/>
 * <br/>Revision 1.13  2011/08/29 03:18:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.11.2.1  2007/09/13 08:34:35  stanley
 * <br/>add FI_FILE_IMPORT_FLAG and FI_FILE_DOWNLOAD_FLAG
 * <br/>add PSDR_IMPORT_FLAG and PSDR_DOWNLOAD_FLAG
 * <br/>
 * <br/>Revision 1.11  2006/10/13 06:52:40  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.10  2006/10/09 10:37:20  stanley
 * <br/>add FI_FILE_PARSER_CLASS_NAME_PROPERTY  and
 * <br/>FI_ADDITIONAL_FILE_FORMAT_LIST_PROPERTY
 * <br/>
 * <br/>Revision 1.9  2006/10/06 09:07:36  alexis
 * <br/>Add table PR_APP_PROPERTIES
 * <br/>
 * <br/>Revision 1.8  2006/10/05 02:38:48  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.7  2006/09/15 06:12:47  alexis
 * <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
 * <br/>
 * <br/>Revision 1.6  2006/08/01 08:17:45  alexis
 * <br/>support SSL client authentication
 * <br/>
 * <br/>Revision 1.5  2006/07/11 12:12:42  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/08 12:21:12  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:34  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class AppPropertyNames {

//	Department specific properties - BEGIN
	/**
	 * Use holiday table indicator property for calculating departmental business day.
	 */
    public final static String USE_HOLIDAY_TABLE_INDICATOR_DEPT_BUSINESS_DAY_PROPERTY  = "USE_HOLIDAY_TABLE_INDICATOR_DEPT_BUSINESS_DAY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

//	Department specific properties - END

//	Application specific properties - BEGIN
	/**
	 * Active reconciliation indicator property.
	 */
	public final static String RECON_ACTIVE_IND_PROPERTY          				= "RECON_ACTIVE_IND"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * WSS authentication type property.
	 */
	public final static String WS_AUTH_TYPE_PROPERTY                        	= "WS_AUTH_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * WSS user property.
	 */
	public final static String WS_WSS_USER_PROPERTY                         	= "WS_WSS_USER"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Friendly key alias property.
	 */
	public final static String FRIENDLY_KEY_ALIAS_PROPERTY                  	= "FRIENDLY_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Trust key alias property.
	 */
	public final static String TRUST_KEY_ALIAS_PROPERTY                     	= "TRUST_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes sender application ID property.
	 */
	public final static String PSDR_SCOPES_SENDER_APP_ID_PROPERTY               = "PSDR_SCOPES_SENDER_APP_ID";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes sender application type property.
	 */
	public final static String PSDR_SCOPES_SENDER_APP_TYPE_PROPERTY             = "PSDR_SCOPES_SENDER_APP_TYPE";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes recipient application ID property.
	 */
	public final static String PSDR_SCOPES_RECIPIENT_APP_ID_PROPERTY            = "PSDR_SCOPES_RECIPIENT_APP_ID";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes recipient application type property.
	 */
	public final static String PSDR_SCOPES_RECIPIENT_APP_TYPE_PROPERTY          = "PSDR_SCOPES_RECIPIENT_APP_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR file root path property.
	 */
	public final static String PSDR_FILE_ROOT_PATH_PROPERTY                 	= "PSDR_FILE_ROOT_PATH"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR working directory property.
	 */
	public final static String PSDR_WORKING_DIR_PROPERTY                    	= "PSDR_WORKING_DIR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR import directory property.
	 */
	public final static String PSDR_IMPORTED_DIR_PROPERTY                   	= "PSDR_IMPORTED_DIR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR error directory property.
	 */
	public final static String PSDR_ERROR_DIR_PROPERTY                      	= "PSDR_ERROR_DIR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the download task of PSDR record property.
	 */
	public final static String PSDR_DOWNLOAD_FLAG_PROPERTY                    = "PSDR_DOWNLOAD_FLAG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the import task of PSDR record property.
	 */
	public final static String PSDR_IMPORT_FLAG_PROPERTY                      = "PSDR_IMPORT_FLAG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>


//	Application specific properties - END

//	Merchant specific properties - BEGIN
	/**
     * FI scopes sender application ID
     */
	public static final String FI_SCOPES_SENDER_APP_ID     						= "FI_SCOPES_SENDER_APP_ID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * FI scopes sender application type
     */
	public static final String FI_SCOPES_SENDER_APP_TYPE   						= "FI_SCOPES_SENDER_APP_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * FI scopes recipient application ID
     */
	public static final String FI_SCOPES_RECIPIENT_APP_ID  						= "FI_SCOPES_RECIPIENT_APP_ID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * FI scopes recipient application type
     */
	public static final String FI_SCOPES_RECIPIENT_APP_TYPE 					= "FI_SCOPES_RECIPIENT_APP_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * public key cert path for FI file
   */
  public static final String FI_PUBLIC_KEY_CERT_PATH = "FI_PUBLIC_KEY_CERT_PATH";

  /**
   * private key path for FI file
   */
  public static final String FI_PRIVATE_KEY_PATH = "FI_PRIVATE_KEY_PATH";

  /**
   * private key passphrase id for FI file
   */
  public static final String FI_PRIVATE_KEY_PASSPHRASE_ID = "FI_PRIVATE_KEY_PASSPHRASE_ID";

  /**
   * private key password for FI file
   */
  public static final String FI_PRIVATE_KEY_PASSWORD = "FI_PRIVATE_KEY_PASSWORD";
//	Merchant specific properties - END

//	FI specific properties - BEGIN

  /**
   * FI file handler
   */
  public static final String FI_FILE_HANDLER_PROPERTY = "FI_FILE_HANDLER_{0}_{1}";

	/**
	 * File root path format property.
	 */
	public final static String FI_FILE_ROOT_PATH_PROPERTY           			= "FI_FILE_ROOT_PATH_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Working directory format property.
	 */
	public final static String FI_WORKING_DIR_PROPERTY                  		= "FI_WORKING_DIR_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Import directory format property.
	 */
	public final static String FI_IMPORTED_DIR_PROPERTY                   		= "FI_IMPORTED_DIR_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Error directory format property.
	 */
	public final static String FI_ERROR_DIR_PROPERTY                    		= "FI_ERROR_DIR_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
   * Error directory format property.
   */
  public final static String FI_TEMP_DIR_PROPERTY                       = "FI_TEMP_DIR_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  /**
	 * Fi file parser class name property.
	 */
	public final static String FI_FILE_PARSER_CLASS_NAME_PROPERTY     		  = "FI_FILE_PARSER_CLASS_NAME_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Encrypted fi file format property.
	 */
	public final static String FI_ENCRYPTED_FI_FILE_FORMAT_PROPERTY     		= "FI_ENCRYPTED_FI_FILE_FORMAT_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Decrypted fi file format property.
	 */
	public final static String FI_DECRYPTED_FI_FILE_FORMAT_PROPERTY     		= "FI_DECRYPTED_FI_FILE_FORMAT_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Additional list of fi summary file format property.
	 */
	public final static String FI_ADDITIONAL_FILE_FORMAT_LIST_PROPERTY      = "FI_ADDITIONAL_FILE_FORMAT_LIST_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Use holiday table indicator format property for calculating fi business day.
	 */
  public final static String USE_HOLIDAY_TABLE_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY  = "USE_HOLIDAY_TABLE_INDICATOR_FI_CREDIT_DAY_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * treat Saturday as holiday indicator property for calculating fi business day.
	 */
  public final static String SAT_IS_HOLIDAY_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY  = "SAT_IS_HOLIDAY_INDICATOR_FI_CREDIT_DAY_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the download task of fi file record property.
	 */
	public final static String FI_FILE_DOWNLOAD_FLAG_PROPERTY                    = "FI_FILE_DOWNLOAD_FLAG_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the import task of fi file record property.
	 */
	public final static String FI_FILE_IMPORT_FLAG_PROPERTY                      = "FI_FILE_IMPORT_FLAG_{0}_{1}"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

//	FI specific properties - END

//	FI shared properties - BEGIN

	/**
	 * Reconciliation batch size property.
	 */
	public final static String RECON_BATCH_SIZE_PROPERTY                    	= "RECON_BATCH_SIZE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Exception threshold day property.
	 */
	public final static String EXCEPTION_THRESHOLD_DAY_PROPERTY             	= "EXCEPTION_THRESHOLD_DAY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Fi file threshold day property.
	 */
	public final static String FI_FILE_THRESHOLD_DAY_PROPERTY               	= "FI_FILE_THRESHOLD_DAY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
//	/**
//	 * BOC Visa payment method name property.
//	 */
//	public final static String BOC_VISA_PAYMENT_METHOD_NAME_PROPERTY               	= "BOC_VISA_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
//
//	/**
//	 * BOC Mastercard payment method name property.
//	 */
//	public final static String BOC_MASTERCARD_PAYMENT_METHOD_NAME_PROPERTY          = "BOC_MASTERCARD_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BCMP Visa payment method name property.
	 */
	public final static String BCMP_VISA_PAYMENT_METHOD_NAME_PROPERTY               	= "BCMP_VISA_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BCMP Mastercard payment method name property.
	 */
	public final static String BCMP_MASTERCARD_PAYMENT_METHOD_NAME_PROPERTY               	= "BCMP_MASTERCARD_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BCMP JCB payment method name property.
	 */
	public final static String BCMP_JCB_PAYMENT_METHOD_NAME_PROPERTY               	= "BCMP_JCB_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BCMP UnionPay payment method name property.
	 */
	public final static String BCMP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY               	= "BCMP_UNIONPAY_PAYMENT_METHOD_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
 
//  FI shared properties - END

	
// 	JMS shared properties - BEGIN
    
    /**
	 * PSDR importer schedule job JMS queue name property.
	 */
	public final static String PSDR_IMPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME_PROPERTY    = "PSDR_IMPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR importer schedule job JMS connection factory property.
	 */
	public final static String PSDR_IMPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY_PROPERTY = "PSDR_IMPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR importer schedule job interval property.
	 */
	public final static String PSDR_IMPORTER_SCHEDULE_JOB_INTERVAL_PROPERTY               = "PSDR_IMPORTER_SCHEDULE_JOB_INTERVAL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Payment reconciliation importer schedule job JMS queue name property.
	 */
	public final static String PAYMENT_RECON_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME_PROPERTY    = "PAYMENT_RECON_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Payment reconciliation importer schedule job JMS connection factory property.
	 */
	public final static String PAYMENT_RECON_SCHEDULE_JOB_JMS_CONNECTION_FACTORY_PROPERTY = "PAYMENT_RECON_SCHEDULE_JOB_JMS_CONNECTION_FACTORY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Payment reconciliation importer schedule job interval property.
	 */
	public final static String PAYMENT_RECON_SCHEDULE_JOB_INTERVAL_PROPERTY               = "PAYMENT_RECON_SCHEDULE_JOB_INTERVAL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

//	 JMS shared properties - END

  /**
   * FI reconciliation file importer EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_FI_RECON_FILE_IMPORTER_EJB_REMOTE_JNDI_NAME = "FI_RECON_FILE_IMPORTER_EJB_REMOTE_JNDI_NAME";

  /**
   * Manual reconciliator EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_MANUAL_RECONCILIATOR_EJB_REMOTE_JNDI_NAME = "MANUAL_RECONCILIATOR_EJB_REMOTE_JNDI_NAME";

  /**
   * Payment reconciliator schedule job EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PAYMENT_RECONCILIATOR_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME = "PAYMENT_RECONCILIATOR_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME";

  /**
   * Payment reconciliator EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PAYMENT_RECONCILIATOR_EJB_REMOTE_JNDI_NAME = "PAYMENT_RECONCILIATOR_EJB_REMOTE_JNDI_NAME";

  /**
   * PSDR importer schedule job EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PSDR_IMPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME = "PSDR_IMPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME";

  /**
   * PSDR importer EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PSDR_IMPORTER_EJB_REMOTE_JNDI_NAME = "PSDR_IMPORTER_EJB_REMOTE_JNDI_NAME";

  /**
   * Report generator EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_REPORT_GENERATOR_EJB_REMOTE_JNDI_NAME = "REPORT_GENERATOR_EJB_REMOTE_JNDI_NAME";
  
  
  /**
	 * BCSP ALIPAY method name property.
	 */
	public final static String BCSP_ALIPAY_PAYMENT_METHOD_NAME_PROPERTY               	= "BCSP_ALIPAY_PAYMENT_METHOD_NAME";
	
	/**
	 * BCSP WeChatPay method name property.
	 */
	public final static String BCSP_WECHATPAY_PAYMENT_METHOD_NAME_PROPERTY               	= "BCSP_WECHATPAY_PAYMENT_METHOD_NAME";
	
	/**
	 * BCSP Visa payment method name property.
	 */
	public final static String BCSP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY               	= "BCSP_UNIONPAY_PAYMENT_METHOD_NAME";
	
  /**
   * Payment webservice type
   */
  public final static String PAYMENT_WS_TYPE = "PAYMENT_WS_TYPE";

    private AppPropertyNames() {

    }



}
