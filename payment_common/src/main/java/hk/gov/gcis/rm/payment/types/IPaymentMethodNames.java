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
 * Payment method name constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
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
public interface IPaymentMethodNames { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
	/**
     * PPSB payment method name
     */
	public static final String METHOD_CODE_01 			 = "PPSB"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Visa/mastercard/JCB payment method name
     */
	public static final String METHOD_CODE_02   = "VISA/MASTERCARD/JCB"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * UnionPay payment method name
     */
	public static final String METHOD_CODE_03   = "UNIONPAY"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
	 * Faster Payment System payment method name
	 */
	public static final String METHOD_CODE_04   = "FPS"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
}
