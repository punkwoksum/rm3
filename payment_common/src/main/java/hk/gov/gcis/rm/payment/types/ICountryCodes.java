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
 * Country code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/07/11 03:41:08  liam
 * <br/>spell check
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
public interface ICountryCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  /**
   * Hong Kong country code
   */
  public static final String HK = "HK"; //Hong Kong //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Taiwan country code
   */
  public static final String TW = "TW"; //Taiwan //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Macau country code
   */
  public static final String MO = "MO"; //Macau //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * China country code
   */
  public static final String CN = "CN"; //China //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Singapore country code
   */
  public static final String SG = "SG"; //Singapore //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
}
