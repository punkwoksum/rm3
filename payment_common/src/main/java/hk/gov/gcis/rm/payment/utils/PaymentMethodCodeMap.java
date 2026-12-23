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

import java.util.HashMap;
import java.util.Map;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.payment.types.IPaymentMethodNames;

/**
 * Map to store payment method code and name mapping.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.6.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:45:44  alexis
 * <br/>AppPerfect recommendations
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

public final class PaymentMethodCodeMap {
	
  /**
   * Payment method code map
   */
  public static final Map<String, String>  paymentMethodCodeMap = getPaymentMethodCodeMapping(); //$IGN_Always_define_constants_in_an_interface$<Working as intended> //$IGN_Avoid_static_collections$<Working as intended> //$IGN_Avoid_field_name_same_as_class_name$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<Working as intended>
	
  private PaymentMethodCodeMap() {}

  /**
   * Retrieve payment method code map. 
   * <p>
   *
   * @return Payment method code map is returned.
   */
  private static Map<String, String>  getPaymentMethodCodeMapping() {
		
 
	Map<String, String> paymentMethodCodeMapLocal = new HashMap<String, String>();
	paymentMethodCodeMapLocal.put(IPaymentMethodCodes.METHOD_CODE_01, IPaymentMethodNames.METHOD_CODE_01);
	paymentMethodCodeMapLocal.put(IPaymentMethodCodes.METHOD_CODE_02, IPaymentMethodNames.METHOD_CODE_02);
	paymentMethodCodeMapLocal.put(IPaymentMethodCodes.METHOD_CODE_03, IPaymentMethodNames.METHOD_CODE_03);
		
    return paymentMethodCodeMapLocal;
  }
	
}
