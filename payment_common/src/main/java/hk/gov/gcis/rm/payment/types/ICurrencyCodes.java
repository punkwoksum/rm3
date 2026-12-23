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
 * Currency code constants in ISO 4217.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:09:33  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:52  alexis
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
public interface ICurrencyCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  //ISO 4217 Type Currency Code 
	
  /**
   * Hong Kong currency code - Dollars
   */
  public static final String HKD = "HKD"; //Hong Kong, Dollars //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * China currency code - Yuan Renminbi
   */
  public static final String CNY = "CNY"; //China, Yuan Renminbi //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Taiwan currency code - New Dollars 
   */
  public static final String TWD = "TWD"; //Taiwan, New Dollars  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * United States of America currency code - Dollars
   */
  public static final String USD = "USD"; //America (United States of America), Dollars //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

}
