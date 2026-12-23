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

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.ICurrencySymbols;

/**
 * Utility to provide currency helper methods.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/13 06:45:44  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/06/08 04:09:33  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:35  alexis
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
public final class CurrencyUtils {

  private static Map currencyCodeSymbolMapping = Collections.synchronizedMap(new HashMap()); //$IGN_Avoid_static_collections$<Working as intended> //$IGN_Define_initial_capacities$<Working as intended> //$IGN_Private_field_is_never_written$<Working as intended>
	
  static {
    currencyCodeSymbolMapping.put(ICurrencyCodes.HKD, ICurrencySymbols.HKD);
    currencyCodeSymbolMapping.put(ICurrencyCodes.CNY, ICurrencySymbols.CNY);
    currencyCodeSymbolMapping.put(ICurrencyCodes.TWD, ICurrencySymbols.TWD);
    currencyCodeSymbolMapping.put(ICurrencyCodes.USD, ICurrencySymbols.USD);
  }
	
  private CurrencyUtils() {}

  /**
   * Get corresponding currency symbol by ISO 4217 currency code. 
   *
   * @param currencyCode Currency Code
   * @return Corresponding currency symbol is returned.
   */
  public static String getCurrencySymbol(String currencyCode) {
    return (String) currencyCodeSymbolMapping.get(currencyCode);
  }
	
}
