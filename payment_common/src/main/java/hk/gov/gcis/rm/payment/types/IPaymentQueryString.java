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
 * Query string parameter used in web layer.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.9  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2007/03/13 07:49:06  stanley
 * <br/>add PAYMENT_ID for future use
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/08/08 09:32:15  stanley
 * <br/>remove useless constants
 * <br/>
 * <br/>Revision 1.4  2006/07/17 02:44:19  alexis
 * <br/>Return control to B/D's application when exception/timeout encountered.
 * <br/>FI configuration path and DO/DR encoding class are stored in table.
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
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
public interface IPaymentQueryString { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  //Query String Fields 
	
  public static final String PAYMENT_ID = "PAYMENT_ID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Transaction ID query string
   */
  public static final String TRANSACTION_ID = "TRANSACTION_ID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Payment token query string
   */
  public static final String PAYMENT_TOKEN = "PAYMENT_TOKEN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Receipt token query string
   */
  public static final String RECEIPT_TOKEN = "RECEIPT_TOKEN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * Payment Option
   */
  public static final String PAYMENT_OPTION = "PAYMENT_OPTION"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	
}
