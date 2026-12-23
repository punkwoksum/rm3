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
package hk.gov.gcis.rm.payment.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Currency;
import java.util.regex.Pattern;

//import hk.gov.gcis.rm.payment.castor.common.PSDO;
//import hk.gov.gcis.rm.payment.castor.common.PaymentAuthOrder;
//import hk.gov.gcis.rm.payment.castor.common.FPSOrder;
//import hk.gov.gcis.rm.payment.castor.common.LDWOrder;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.common.PaymentAuthOrder;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.ILocaleCodes;

/**
 * Utility to validate payment request format.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2017/11/03 09:00:30  marcus
 * <br/>change checkPaymentAmountMethodName to checkPaymentAmoutInRealDoubleFormat and checkPaymentAmountInDbFormat
 * <br/>
 * <br/>Revision 1.12  2017/11/03 04:29:25  marcus
 * <br/>fix bug, wrong method when checking psdo
 * <br/>
 * <br/>
 * <br/>Revision 1.10  2017/05/08 09:17:02  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.9.2.2  2017/04/13 08:47:16  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.9.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.9  2014/08/27 10:23:45  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/06/29 10:32:21  stanley
 * <br/>fix: check max. payment amt
 * <br/>
 * <br/>Revision 1.6  2006/06/09 09:13:22  alexis
 * <br/>Bug fix on payment amount
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:09:04  alexis
 * <br/>Revise Payment Source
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
public class PaymentValidator {

  /**
   * Max allowable payment amount 9999999.99
   */	
  private static final int MAX_PAYMENT_AMOUNT = 999999999;

  private static final int MAX_NOTIFICATION_ID = 99;

  /**
   * Check PSDO data format.
   * <p>
   * <ol>
   * <li>Validate data format of PSDO</li>
   * </ol>
   *  
   * @param obj PSDO object
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
//  public static void checkPSDODataFormat(PSDO obj) 
//    throws PaymentException {
//		
//    //Check PSDO is empty
//    if (obj == null) { 
//      throw new PaymentException(IErrorCodes.INVALID_PSDO_XML_FORMAT, IErrorDesc.INVALID_PSDO_XML_FORMAT);
//    }
//		
//    //Check Transaction ID
//    checkTransactionID(obj.getTransactionID());
//		
//    //Check Application Ref. ID  
//    checkApplicationRefID(obj.getApplicationRefID());
//		
//    //Check Application ID
//    checkApplicationID(obj.getApplicationID());
//		
//    //Check Application Branch Code
//    if (obj.getBranchCode() == null) {
//      obj.setBranchCode("00");
//    } //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
//		
//    checkBranchCode(obj.getBranchCode());
//		
//    //Check Currency Code
//    checkCurrencyCode(obj.getCurrencyCode());
//		
//    //Check Payment Amount
//    checkPaymentAmountInDbFormat(obj.getPaymentAmount());
//		
//    //Check Locale
//    checkLocale(obj.getLocale());
//		
//    obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); //convert into standard locale
//		
//    //Check Return URL
//    checkReturnURL(obj.getReturnURL());
//		
//    //Check Sender IP Address
//    checkSenderIPAddress(obj.getIPAddr());
//		
//  }
  
  /**
   * Check PSDO data format.
   * <p>
   * <ol>
   * <li>Validate data format of PSDO</li>
   * </ol>
   *  
   * @param obj PSDO object
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkPSDODataFormat(hk.gov.gcis.rm.payment.jaxb.common.PSDO obj) 
    throws PaymentException {
		
    //Check PSDO is empty
    if (obj == null) { 
      throw new PaymentException(IErrorCodes.INVALID_PSDO_XML_FORMAT, IErrorDesc.INVALID_PSDO_XML_FORMAT);
    }
		
    //Check Transaction ID
    checkTransactionID(obj.getTransactionID());
		
    //Check Application Ref. ID  
    checkApplicationRefID(obj.getApplicationRefID());
		
    //Check Application ID
    checkApplicationID(obj.getApplicationID());
		
    //Check Application Branch Code
    if (obj.getBranchCode() == null) {
      obj.setBranchCode("00");
    } //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
    checkBranchCode(obj.getBranchCode());
		
    //Check Currency Code
    checkCurrencyCode(obj.getCurrencyCode());
		
    //Check Payment Amount
    checkPaymentAmountInDbFormat(obj.getPaymentAmount()!=null?obj.getPaymentAmount().longValue():0L);
		
    //Check Locale
    checkLocale(obj.getLocale());
		
    obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); //convert into standard locale
		
    //Check Return URL
    checkReturnURL(obj.getReturnURL());
		
    //Check Sender IP Address
    checkSenderIPAddress(obj.getIPAddr());
		
  }
  
	/**
	 * Check FPSOrder data format.
	 * <p>
	 * <ol>
	 * <li>Validate data format of FPSOrder</li>
	 * </ol>
	 * 
	 * @param obj FPSOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
//	public static void checkFPSOrderDataFormat(FPSOrder obj) throws PaymentException {
//
//		// Check whether FPSOrder is empty
//		if (obj == null) {
//			throw new PaymentException(IErrorCodes.INVALID_FPSDO_XML_FORMAT, IErrorDesc.INVALID_FPSDO_XML_FORMAT);
//		}
//
//		// Check Transaction ID
//		checkTransactionID(obj.getTransactionID());
//
//		// Check Application Ref. ID
//		checkApplicationRefID(obj.getApplicationRefID());
//
//		// Check Application ID
//		checkApplicationID(obj.getApplicationID());
//
//		// Check Application Branch Code
//		if (obj.getBranchCode() == null) {
//			obj.setBranchCode("00");
//		} // $IGN_Avoid_string_literals_except_in_constant_declarations$<Working as
//			// intended>
//
//		checkBranchCode(obj.getBranchCode());
//
//		// Check Currency Code
//		checkCurrencyCode(obj.getCurrencyCode());
//
//		// Check Payment Amount
//		checkPaymentAmountInDbFormat(obj.getPaymentAmount());
//
//		// Check Locale
//		checkLocale(obj.getLocale());
//
//		obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); // convert into standard locale
//		
//		//	Check PayOptionValue
//		checkPayOptionValue(obj.getPayOptionValue());
//
//		// Check Notification ID
//		checkNotificationID(obj.getNotificationID());
//
//		// Check Sender IP Address
//		checkSenderIPAddress(obj.getIPAddr());
//	}
	
	/**
	 * Check LDWOrder data format.
	 * <p>
	 * <ol>
	 * <li>Validate data format of LDWOrder</li>
	 * </ol>
	 * 
	 * @param obj LDWOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
//	 */
//	public static void checkLDWOrderDataFormat(LDWOrder obj) throws PaymentException {
//
//		// Check whether LDWOrder is empty
//		if (obj == null) {
//			throw new PaymentException(IErrorCodes.INVALID_LDWDO_XML_FORMAT, IErrorDesc.INVALID_LDWDO_XML_FORMAT);
//		}
//
//		// Check Transaction ID
//		checkTransactionID(obj.getTransactionID());
//
//		// Check Application Ref. ID
//		checkApplicationRefID(obj.getApplicationRefID());
//
//		// Check Application ID
//		checkApplicationID(obj.getApplicationID());
//
//		// Check Application Branch Code
//		if (obj.getBranchCode() == null) {
//			obj.setBranchCode("00");
//		} // $IGN_Avoid_string_literals_except_in_constant_declarations$<Working as
//			// intended>
//
//		checkBranchCode(obj.getBranchCode());
//
//		// Check Currency Code
//		checkCurrencyCode(obj.getCurrencyCode());
//
//		// Check Payment Amount
//		checkPaymentAmountInDbFormat(obj.getPaymentAmount());
//
//		// Check Locale
//		checkLocale(obj.getLocale());
//
//		obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); // convert into standard locale
//		
//		//	Check PayOptionValue
//		checkPayOptionValue(obj.getPayOptionValue());
//
//		// Check Notification ID
//		checkNotificationID(obj.getNotificationID());
//
//		// Check Sender IP Address
//		checkSenderIPAddress(obj.getIPAddr());
//	}

	/**
	 * Check FPSOrder data format.
	 * <p>
	 * <ol>
	 * <li>Validate data format of FPSOrder</li>
	 * </ol>
	 * 
	 * @param obj FPSOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkFPSOrderDataFormat(hk.gov.gcis.rm.payment.jaxb.common.FPSOrder obj) throws PaymentException {

		// Check whether FPSOrder is empty
		if (obj == null) {
			throw new PaymentException(IErrorCodes.INVALID_FPSDO_XML_FORMAT, IErrorDesc.INVALID_FPSDO_XML_FORMAT);
		}

		// Check Transaction ID
		checkTransactionID(obj.getTransactionID());

		// Check Application Ref. ID
		checkApplicationRefID(obj.getApplicationRefID());

		// Check Application ID
		checkApplicationID(obj.getApplicationID());

		// Check Application Branch Code
		if (obj.getBranchCode() == null) {
			obj.setBranchCode("00");
		} // $IGN_Avoid_string_literals_except_in_constant_declarations$<Working as
			// intended>

		checkBranchCode(obj.getBranchCode());

		// Check Currency Code
		checkCurrencyCode(obj.getCurrencyCode());

		// Check Payment Amount
		checkPaymentAmountInDbFormat(obj.getPaymentAmount()!=null?obj.getPaymentAmount().longValue():0L);

		// Check Locale
		checkLocale(obj.getLocale());

		obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); // convert into standard locale
		
		//	Check PayOptionValue
		checkPayOptionValue(obj.getPayOptionValue());

		// Check Notification ID
		checkNotificationID(obj.getNotificationID()!=null?obj.getNotificationID().longValue():0L);

		// Check Sender IP Address
		checkSenderIPAddress(obj.getIPAddr());
	}
	
	/**
	 * Check LDWOrder data format.
	 * <p>
	 * <ol>
	 * <li>Validate data format of LDWOrder</li>
	 * </ol>
	 * 
	 * @param obj LDWOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkLDWOrderDataFormat(hk.gov.gcis.rm.payment.jaxb.common.LDWOrder obj) throws PaymentException {

		// Check whether LDWOrder is empty
		if (obj == null) {
			throw new PaymentException(IErrorCodes.INVALID_LDWDO_XML_FORMAT, IErrorDesc.INVALID_LDWDO_XML_FORMAT);
		}

		// Check Transaction ID
		checkTransactionID(obj.getTransactionID());

		// Check Application Ref. ID
		checkApplicationRefID(obj.getApplicationRefID());

		// Check Application ID
		checkApplicationID(obj.getApplicationID());

		// Check Application Branch Code
		if (obj.getBranchCode() == null) {
			obj.setBranchCode("00");
		} // $IGN_Avoid_string_literals_except_in_constant_declarations$<Working as
			// intended>

		checkBranchCode(obj.getBranchCode());

		// Check Currency Code
		checkCurrencyCode(obj.getCurrencyCode());

		// Check Payment Amount
		checkPaymentAmountInDbFormat(obj.getPaymentAmount()!=null?obj.getPaymentAmount().longValue():0L);

		// Check Locale
		checkLocale(obj.getLocale());

		obj.setLocale(LocaleConverter.convertLocale(obj.getLocale()).toString()); // convert into standard locale
		
		//	Check PayOptionValue
		checkPayOptionValue(obj.getPayOptionValue());

		// Check Notification ID
		checkNotificationID(obj.getNotificationID()!=null?obj.getNotificationID().longValue():0L);

		// Check Sender IP Address
		checkSenderIPAddress(obj.getIPAddr());
	}
  
	/**
	 * Check PaymentAuthOrder data format.
	 * <p>
	 * <ol>
     * <li>Validate data format of PaymentAuthOrder</li>
     * </ol>
     *  
	 * @param obj PaymentAuthOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkPaymentAuthOrderDataFormat(PaymentAuthOrder obj) throws PaymentException {
		
		//	Check PaymentAuthOrder is empty
		if (obj == null) 
			throw new PaymentException( IErrorCodes.INVALID_PAO_XML_FORMAT, IErrorDesc.INVALID_PAO_XML_FORMAT );
		
		//  Check Transaction ID
		checkTransactionID(obj.getTransactionID());
		
		//	Check Application Ref. ID  
		checkApplicationRefID(obj.getApplicationRefID());
		
		//	Check Application ID
		checkApplicationID(obj.getApplicationID());
		
		//	Check Application Branch Code
		if ( obj.getBranchCode() == null )
			obj.setBranchCode("00"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
		checkBranchCode(obj.getBranchCode());
		
		//	Check Currency Code
		checkCurrencyCode(obj.getCurrencyCode());
		
		//	Check Payment Amount
		//checkPaymentAmountInDbFormat(obj.getPaymentAmount());
		checkPaymentAmountInDbFormat(obj.getPaymentAmount().longValue());
		
		//	Check Locale
		checkLocale(obj.getLocale());
		
		obj.setLocale( 
			LocaleConverter.convertLocale( obj.getLocale() ).toString()
		);  //convert into standard locale
		
		//	Check PayOptionValue
		checkPayOptionValue(obj.getPayOptionValue());
		
//		//  Check the payOptionValue is valid for payment authorization operation, ie. it should be from mobile channel - ApplePay or AndroidPay
//		checkAllowedChannelType(obj.getPayOptionValue());
		
		//  Check Sender IP Address
		checkSenderIPAddress(obj.getIPAddr());
		
		//  Check Wallet Payment Token
		checkWalletPaymentToken(obj.getWalletPaymentToken());		
		
	}	
	
	/**
	 * Check PaymentAuthOrder data format.
	 * <p>
	 * <ol>
     * <li>Validate data format of PaymentAuthOrder</li>
     * </ol>
     *  
	 * @param obj PaymentAuthOrder object
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkPaymentAuthOrderDataFormat(hk.gov.gcis.rm.payment.jaxb.submitpaymentauthrequest.PaymentAuthOrder obj ) 
	throws PaymentException {
		
		//	Check PaymentAuthOrder is empty
		if (obj == null) 
			throw new PaymentException( IErrorCodes.INVALID_PAO_XML_FORMAT, IErrorDesc.INVALID_PAO_XML_FORMAT );
		
		//  Check Transaction ID
		checkTransactionID(obj.getTransactionID());
		
		//	Check Application Ref. ID  
		checkApplicationRefID(obj.getApplicationRefID());
		
		//	Check Application ID
		checkApplicationID(obj.getApplicationID());
		
		//	Check Application Branch Code
		if ( obj.getBranchCode() == null )
			obj.setBranchCode("00"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
		checkBranchCode(obj.getBranchCode());
		
		//	Check Currency Code
		checkCurrencyCode(obj.getCurrencyCode());
		
		//	Check Payment Amount
		checkPaymentAmountInDbFormat(obj.getPaymentAmount()!=null?obj.getPaymentAmount().longValue():0L);
		
		//	Check Locale
		checkLocale(obj.getLocale());
		
		obj.setLocale( 
			LocaleConverter.convertLocale( obj.getLocale() ).toString()
		);  //convert into standard locale
		
		//	Check PayOptionValue
		checkPayOptionValue(obj.getPayOptionValue());
		
//		//  Check the payOptionValue is valid for payment authorization operation, ie. it should be from mobile channel - ApplePay or AndroidPay
//		checkAllowedChannelType(obj.getPayOptionValue());
		
		//  Check Sender IP Address
		checkSenderIPAddress(obj.getIPAddr());
		
		//  Check Wallet Payment Token
		checkWalletPaymentToken(obj.getWalletPaymentToken());		
		
	}	
	
	/**
	 * Validate PayOptionValue.
	 *  
	 * @param payOptionValue Payment Server Side Value
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkPayOptionValue(String payOptionValue) throws PaymentException {
		//Check PayOptionValue
		if ( payOptionValue == null || 
				payOptionValue.length()  == 0) {
			throw new PaymentException( IErrorCodes.INVALID_PAYMENT_SERVER_SIDE_VALUE, IErrorDesc.INVALID_PAYMENT_SERVER_SIDE_VALUE );
		}
		try {
			String[] temp = payOptionValue.split(",");
			if (temp.length != 3) {
				throw new PaymentException( IErrorCodes.INVALID_PAYMENT_SERVER_SIDE_VALUE, IErrorDesc.INVALID_PAYMENT_SERVER_SIDE_VALUE );
			}
		} catch (Exception ex) {
			throw new PaymentException( IErrorCodes.INVALID_PAYMENT_SERVER_SIDE_VALUE, IErrorDesc.INVALID_PAYMENT_SERVER_SIDE_VALUE );
		}
	}

 
	/**
	 * Validate Wallet Payment Token.
	 *  
	 * @param walletPaymentToken Wallet Payment Token
	 * @throws PaymentException Occurs when validation rules cannot be passed
	 */
	public static void checkWalletPaymentToken(String walletPaymentToken) throws PaymentException {
		//Check Wallet Payment Token
		if ( walletPaymentToken == null || 
				walletPaymentToken.length()  == 0 ) {
			throw new PaymentException( IErrorCodes.INVALID_WALLET_PAYMENT_TOKEN, IErrorDesc.INVALID_WALLET_PAYMENT_TOKEN );
		}
	}	
///
	
  /**
   * Validate transaction ID.
   *  
   * @param transactionID Transaction ID
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkTransactionID(String transactionID)
    throws PaymentException {
    //Check Transaction ID
    if (transactionID == null || transactionID.length() == 0 || transactionID.length() > 40) {
      throw new PaymentException(IErrorCodes.INVALID_TRANSACTION_ID, IErrorDesc.INVALID_TRANSACTION_ID);
    }
  }
	
  /**
   * Validate Application Ref ID.
   *  
   * @param applicationRefID Application Ref ID
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkApplicationRefID(String applicationRefID)
    throws PaymentException {
    //Check Application Ref. ID  
    if (applicationRefID == null || applicationRefID.length() == 0 || applicationRefID.length() > 40) {
      throw new PaymentException(IErrorCodes.INVALID_APP_REF_ID, IErrorDesc.INVALID_APP_REF_ID);
    }
  }
	
  /**
   * Validate Application ID.
   *  
   * @param applicationID Application ID
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkApplicationID(String applicationID)
    throws PaymentException {
    //Check Application ID
    if (applicationID == null || applicationID.length() == 0 || applicationID.length() > 8) {
      throw new PaymentException(IErrorCodes.INVALID_APP_ID, IErrorDesc.INVALID_APP_ID);
    }
  }
	
  /**
   * Validate Application Branch Code.
   *  
   * @param branchCode Application Branch Code
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkBranchCode(String branchCode)
    throws PaymentException {
    //Check Application Branch Code
    if (branchCode.length() != 2) {
      throw new PaymentException(IErrorCodes.INVALID_APP_BRANCH_CODE, IErrorDesc.INVALID_APP_BRANCH_CODE); 
    }
  }
	
  /**
   * Validate Currency Code.
   *  
   * @param currencyCode Currency Code
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkCurrencyCode(String currencyCode)
    throws PaymentException {
    //Check Currency Code
    try {
      Currency.getInstance(currencyCode);
    } catch (IllegalArgumentException ex) {
      throw new PaymentException(IErrorCodes.INVALID_CURRENCY_CODE, IErrorDesc.INVALID_CURRENCY_CODE);
    } catch (Exception ex) {
      throw new PaymentException(IErrorCodes.INVALID_CURRENCY_CODE, IErrorDesc.INVALID_CURRENCY_CODE);
    }
  }
	
  /**
   * Validate Payment Amount.
   *  
   * @param paymentAmount Original Payment Amount
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkPaymentAmountInRealDoubleFormat(double paymentAmount)
    throws PaymentException { //$IGN_Avoid_overloading_methods_on_argument_types$<Working as intended>
    if (paymentAmount <= 0) {
      throw new PaymentException(IErrorCodes.INVALID_PAYMENT_AMOUNT, IErrorDesc.INVALID_PAYMENT_AMOUNT);
    }
    if (PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount) > MAX_PAYMENT_AMOUNT) { 
      throw new PaymentException(IErrorCodes.INVALID_PAYMENT_AMOUNT, IErrorDesc.INVALID_PAYMENT_AMOUNT);
    }
    if ( ( PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount) )
      != (int) ( PaymentAmountFormatter.getMultipliedPaymentAmount(paymentAmount) )) {
      throw new PaymentException(IErrorCodes.INVALID_PAYMENT_AMOUNT, IErrorDesc.INVALID_PAYMENT_AMOUNT);
    }
		
  }
	
  /**
   * Validate Payment Amount.
   *  
   * @param paymentAmountInDbFormat Multiplied Payment Amount
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkPaymentAmountInDbFormat(long paymentAmountInDbFormat)
    throws PaymentException {
    if (paymentAmountInDbFormat <= 0) {
      throw new PaymentException(IErrorCodes.INVALID_PAYMENT_AMOUNT, IErrorDesc.INVALID_PAYMENT_AMOUNT);
    }		
    if (paymentAmountInDbFormat > MAX_PAYMENT_AMOUNT) { 
      throw new PaymentException(IErrorCodes.INVALID_PAYMENT_AMOUNT, IErrorDesc.INVALID_PAYMENT_AMOUNT);
    }
  }

	public static void checkNotificationID(long notificationID)
			throws PaymentException {
		if (notificationID <= 0) {
			throw new PaymentException(IErrorCodes.INVALID_NOTIFICATION_ID, IErrorDesc.INVALID_NOTIFICATION_ID);
		}
		if (notificationID > MAX_NOTIFICATION_ID) {
			throw new PaymentException(IErrorCodes.INVALID_NOTIFICATION_ID, IErrorDesc.INVALID_NOTIFICATION_ID);
		}
	}

  /**
   * Validate Locale.
   *  
   * @param locale Locale
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkLocale(String locale)
    throws PaymentException {
    //Check Locale
    String[] validLocales = {ILocaleCodes.EN, //$IGN_Avoid_using_array_initializers$<Working as intended>
      ILocaleCodes.EN_US, ILocaleCodes.EN_HK, ILocaleCodes.ZH_CN, ILocaleCodes.ZH_SG, ILocaleCodes.ZH_TW, ILocaleCodes.ZH_MO};
		
    if (locale == null || !Arrays.asList(validLocales).contains(locale)) {
      throw new PaymentException(IErrorCodes.INVALID_LOCALE, IErrorDesc.INVALID_LOCALE);
    } 
  }
	
  /**
   * Validate Return URL.
   *  
   * @param returnURL Return URL
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkReturnURL(String returnURL)
    throws PaymentException {
    //Check Return URL
    if (returnURL == null || returnURL.trim().length() == 0 || returnURL.trim().length() > 512) {
      throw new PaymentException(IErrorCodes.INVALID_RETURN_URL, IErrorDesc.INVALID_RETURN_URL);
    }
		
  }
	
  /**
   * Validate Sender IP Address.
   *  
   * @param senderIPAddress Sender IP Address
   * @throws PaymentException Occurs when validation rules cannot be passed
   */
  public static void checkSenderIPAddress(String senderIPAddress)
    throws PaymentException {
    //Check Sender IP Address
    if (senderIPAddress == null || !isIPv4Address(senderIPAddress)) {
      throw new PaymentException(IErrorCodes.INVALID_SENDER_IP_ADDRESS, IErrorDesc.INVALID_SENDER_IP_ADDRESS);
    }
  }
	
  /**
   * Check if it is a valid IPv4 address
   * <p>
   *  
   * @param ipAddress IPv4 address to be validated
   * @return A boolean is returned to indicate whether the address is IPv4
   */
  protected static boolean isIPv4Address(String ipAddress) {
    return Pattern.matches("[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}", ipAddress); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
  }
	
  /**
   * Retrieve ip address from the URL
   * <p>
   *  
   * @param url Full URL used to retrieve the ip address
   * @return IP address is extracted from the URL
   */
  protected static String getUrlIP(String url) {
    try {
      URL locator = new URL(url);
      return locator.getHost();
			
    } catch (MalformedURLException ex) {
      return null;
    }
  }
	
}
