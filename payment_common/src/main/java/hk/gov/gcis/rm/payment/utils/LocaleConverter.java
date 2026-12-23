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
 * Creation Date:
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.utils;

import java.util.Locale;
import hk.gov.gcis.rm.payment.types.ICountryCodes;
import hk.gov.gcis.rm.payment.types.ILocaleCodes;

/**
 * Utility to convert any locale string to <code>java.util.Locale</code> object. <br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/10/20 10:12:27  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:45:44  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/05 02:26:16  alexis
 * <br/>Add merchant ID
 * <br/>
 * <br/>Revision 1.5  2006/06/30 03:30:51  stanley
 * <br/>set default locale to Locale.ENGLISH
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
public final class LocaleConverter {

  private LocaleConverter() {}

  /**
   * Convert locale string  to 3 locale constants (<code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>) in <code>java.util.Locale</code>.
   * <p>
   * <ol>
   * <li>Classify the input locale as ENGLISH/TRADITIONAL CHINESE/SIMPLIFIED CHINESE.</li>
   * <li>Convert it to valid java locale constants.</li>
   * </ol>
   *  
   * @param locale Locale string to be converted
   * @return Converted java locale constants
   */
  public static Locale convertLocale(String locale) { //$IGN_Avoid_overloading_methods_on_argument_types$<Working as intended>
		
    if (ILocaleCodes.ZH_HK.equalsIgnoreCase(locale) || ILocaleCodes.ZH_TW.equalsIgnoreCase(locale)
      || ILocaleCodes.ZH_MO.equalsIgnoreCase(locale)) {
      return Locale.TRADITIONAL_CHINESE;
    } 
		
    if (ILocaleCodes.ZH_CN.equalsIgnoreCase(locale) || ILocaleCodes.ZH_SG.equalsIgnoreCase(locale)) {
      return Locale.SIMPLIFIED_CHINESE;
    } 
		
    return Locale.ENGLISH;
  }
	
  /**
   * Classify locale object to 3 locale constants (<code>Locale.ENGLISH</code>, <code>Locale.TRADITIONAL_CHINESE</code>, <code>Locale.SIMPLIFIED_CHINESE</code>) in <code>java.util.Locale</code>.
   * <p>
   * <ol>
   * <li>Classify the input locale as ENGLISH/TRADITIONAL CHINESE/SIMPLIFIED CHINESE</li>
   * <li>Convert it to valid java locale constants</li>
   * </ol>
   *  
   * @param locale Locale string to be converted
   * @return Converted java locale constants
   */
  public static Locale convertLocale(Locale locale) {
    if (locale == null) {
      return Locale.ENGLISH; //default
    } 
		
    if (locale.getLanguage().equalsIgnoreCase(ILocaleCodes.ZH)) {
      if (locale.getCountry().equalsIgnoreCase(ICountryCodes.CN) || locale.getCountry().equalsIgnoreCase(ICountryCodes.SG)) {
        return Locale.SIMPLIFIED_CHINESE;
      } 
      if (locale.getCountry().equalsIgnoreCase(ICountryCodes.TW) || locale.getCountry().equalsIgnoreCase(ICountryCodes.HK)
        || locale.getCountry().equalsIgnoreCase(ICountryCodes.MO)) {
        return Locale.TRADITIONAL_CHINESE;
      }
    }
    return Locale.ENGLISH; //default
  }	
	
}
