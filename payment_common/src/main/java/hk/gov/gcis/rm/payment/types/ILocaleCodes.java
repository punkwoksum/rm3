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
 * Locale code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:45:28  alexis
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
public interface ILocaleCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  /**
   * Locale code (English language)
   */
  public static final String EN = "en"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (English language, US country code)
   */
  public static final String EN_US = "en_US"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (English language, Hong Kong country code)
   */
  public static final String EN_HK = "en_HK"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language)
   */
  public static final String ZH = "zh"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language, Hong Kong country code)
   */
  public static final String ZH_HK = "zh_HK"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language, Taiwan country code)
   */
  public static final String ZH_TW = "zh_TW"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language, Macao country code)
   */
  public static final String ZH_MO = "zh_MO"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language, China country code)
   */
  public static final String ZH_CN = "zh_CN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Locale code (Chinese language, Singapore country code)
   */
  public static final String ZH_SG = "zh_SG"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
}
