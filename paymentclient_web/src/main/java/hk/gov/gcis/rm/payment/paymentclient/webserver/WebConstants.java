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
package hk.gov.gcis.rm.payment.paymentclient.webserver;

/**
 * Payment client constants used in web layer.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.16  2017/06/13 09:26:57  marcus
 * <br/>add PSDR_STATUS_LIST
 * <br/>
 * <br/>Revision 1.15  2017/05/08 09:18:57  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.14.2.4  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.14.2.3  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.14.2.2  2017/03/22 08:53:14  marcus
 * <br/>change paymentOption to payOptionValue
 * <br/>
 * <br/>Revision 1.14.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.14  2014/08/01 10:58:54  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.11.2.1  2007/06/22 06:08:53  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.11  2006/11/03 06:57:42  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.10  2006/10/13 06:45:05  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/08/08 09:34:55  stanley
 * <br/>remove useless constants
 * <br/>
 * <br/>Revision 1.8  2006/06/30 04:19:15  stanley
 * <br/>add preferred payment method list for testing
 * <br/>
 * <br/>Revision 1.7  2006/06/08 07:47:47  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:57:57  alexis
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
public final class WebConstants {

  //Application Form Fields

  /**
   * Transaction ID form field name.
   */
  public static final String FORM_TRAN_ID               = "transactionID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Application reference ID form field name.
   */
  public static final String FORM_APP_REF_ID              = "applicationRefID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Application ID form field name.
   */
  public static final String FORM_APP_ID                = "applicationID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Application branch code form field name.
   */
  public static final String FORM_BRANCH_CODE             = "branchCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment amount form field name.
   */
  public static final String FORM_PAYMENT_AMOUNT            = "paymentAmount"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Payment ID form field name.
   */
  public static final String FORM_PAYMENT_ID            = "paymentID"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Locale form field name.
   */
  public static final String FORM_LOCALE                = "locale"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Currency code form field name.
   */
  public static final String FORM_CURRENCY_CODE             = "currencyCode"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Portal System return URL form field name.
   */
  public static final String FORM_PORTAL_SYSTEM_RETURN_URL          = "portalSystemReturnURL";   //$IGN_Always_define_constants_in_an_interface$<Working as intended>


  /**
   * Payment option
   */
  public static final String FORM_PAY_OPTION_VALUE = "payOptionValue"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Payment mobile token field name
	 */
	public static final String FORM_PAYMENT_WALLET_TOKEN 				= "paymentWalletToken"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

 /**
   * Preferred payment methods form field name.
   */
  public static final String FORM_PREF_PAYMENT_METHODS             = "prefPaymentMethods";   //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method form field name.
   */
  public static final String FORM_PAYMENT_METHOD            = "PAYMENT_METHOD"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  //Request Attributes

  /**
   * PSDR status request attribute.
   */
  public static final String PSDR_STATUS                = "PSDR_STATUS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  /**
   * PSDR status list request attribute.
   */
  public static final String PSDR_STATUS_LIST                = "PSDR_STATUS_LIST"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * Void status request attribute.
   */
  public static final String VOID_STATUS                = "VOID_STATUS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Cancel status request attribute.
   */
  public static final String CANCEL_STATUS                = "CANCEL_STATUS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method availability status request attribute.
   */
  public static final String PAYMENT_METHOD_AVAIL_STATUS          = "PAYMENT_METHOD_AVAIL_STATUS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment method selection attribute
   */
  public static final String PAYMENT_METHOD_SELECTION          = "PAYMENT_METHOD_SELECTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * FPS QR code request attribute.
   */
  public static final String FPS_QR_CODE                = "FPS_QR_CODE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * FPS mechant timeout request attribute.
   */
  public static final String FPS_MERCHANT_TIMEOUT                = "FPS_MERCHANT_TIMEOUT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * LDW QR code request attribute.
   */
  public static final String LDW_QR_CODE                = "LDW_QR_CODE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * LDW QR code request attribute.
   */
  public static final String LDW_QR_CODE_URL                = "LDW_QR_CODE_URL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * LDW QR code request attribute.
   */
  public static final String LDW_PAYMENT_URL                = "LDW_PAYMENT_URL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * LDW QR code request attribute.
   */
  public static final String LDW_PAYLOAD                = "LDW_PAYLOAD"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
  
  /**
   * LDW merchant timeout request attribute.
   */
  public static final String LDW_MERCHANT_TIMEOUT                = "LDW_MERCHANT_TIMEOUT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
  * Payment token request attribute.
  */
  public static final String PAYMENT_TOKEN = "PAYMENT_TOKEN"; // $IGN_Always_define_constants_in_an_interface$<Working
																					// as intended>
  /**
   * Payment exception request attribute.
   */
  public static final String PAYMENT_EXCEPTION            = "PAYMENT_EXCEPTION"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  private WebConstants() {

  }
}
