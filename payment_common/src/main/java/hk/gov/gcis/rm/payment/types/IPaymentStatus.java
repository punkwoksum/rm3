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
 * Payment status constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6.2.2  2007/05/21 10:56:23  alexis
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.6.2.1  2007/05/18 10:17:18  alexis
 * <br/>Payment Source for CS
 * <br/>
 * <br/>Revision 1.6  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:45:29  alexis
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
public interface IPaymentStatus { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  //Online Payment Interfaces Payment Status (applicable for all payment methods)
	
  /**
   * Approved payment status
   */
  public static final String APPROVED = "APPR"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Rejected payment status
   */
  public static final String REJECTED = "REJT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Cancelled payment status
   */
  public static final String CANCELLED = "CANC"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * In progress payment status
   */
  public static final String IN_PROGRESS = "INPR"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Not found payment status
   */
  public static final String NOT_FOUND = "NOTF"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Duplicated payment status
   */
  public static final String DUPLICATED_PAYMENT = "DUPA"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * EGIS Payment Server timeout payment status
   */
  public static final String PAYMENT_SERVER_TIMEOUT = "PSTO"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * EGIS Payment Server error payment status
   */
  public static final String PAYMENT_SERVER_ERROR = "PSER"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Financial Institution error payment status
   */
  public static final String FI_ERROR = "FIER"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Temporary unavailable payment status
   */
  public static final String TEMP_UNAVAILABLE = "TEUN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
}
