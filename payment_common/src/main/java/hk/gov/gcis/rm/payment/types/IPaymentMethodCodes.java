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
 * Payment method code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2022/05/19 03:08:23  alvis 
 * <br/>Revision 1.7  2022/01/26 03:08:23  alvis 
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:52  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:34  alexis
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
public interface IPaymentMethodCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>


	/**
     * PPSB payment method code
     */
	public static final String METHOD_CODE_01 	= "01"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Visa/mastercard/JCB payment method code
     */
	public static final String METHOD_CODE_02   = "02"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Credit Card - China UnionPay payment method code
     */
	public static final String METHOD_CODE_03   = "03"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>		

	/**
	 * Bank of China - Faster Payment System payment method code
	 */
	public static final String METHOD_CODE_04   = "04"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
	 * LDW - general payment method code
	 */
	public static final String METHOD_CODE_05   = "05";
	
//	/**
//	 * LDW - WECHATPAY payment method code
//	 */
//	public static final String METHOD_CODE_06   = "06";
//	
//	/**
//	 * LDW - UNIONPAY payment method code
//	 */
//	public static final String METHOD_CODE_07   = "07";
}
