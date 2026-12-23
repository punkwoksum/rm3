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
 * Creation Date: 2007/11/07 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.types;

/**
 * Payment Server Error code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1.2.2  2007/11/16 07:44:40  stanley
 * <br/>Payment Enquire Service
 * <br/>
 * <br/>Revision 1.1.2.1  2007/11/07 07:32:22  stanley
 * <br/>payment server internal use
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public interface IPaymentServerErrorCodes extends IErrorCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

  public static final String ENQUIRE_SERVICE_NOT_AVAILABLE = PAYMENT_ERROR_PREFIX + "9994"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
  public static final String MERCHANT_ID_NOT_MAPPED = PAYMENT_ERROR_PREFIX + "9995"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	
  public static final String ENQUIRE_PAYMENT_STATUS_SERVICE_NOT_AVAILABLE = PAYMENT_ERROR_PREFIX + "9996"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

  public static final String RETRIEVE_PAYMENT_RESULT_SERVICE_NOT_AVAILABLE = PAYMENT_ERROR_PREFIX + "9997"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>

  public static final String ENQUIRE_PAYMENT_METHOD_AVAILABILITY_SERVICE_AVAILABLE = PAYMENT_ERROR_PREFIX + "9998"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>	
	
}
