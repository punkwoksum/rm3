/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.types;

/**
 * Reconciliation report constants.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2022/03/07 04:47:36  alvis 
 * <br/> change report name of BCFP
 * <br/>Revision 1.11  2017/10/26 04:47:36  marcus
 * <br/>merge IBCMPCardType and IBOCICardType to SupportedCardType
 * <br/>
 * <br/>Revision 1.10  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.8.2.1  2007/06/15 11:10:20  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.8  2007/04/24 08:44:11  stanley
 * <br/>remove payment server report id and name
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/05 02:37:02  alexis
 * <br/>Display reports by merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.4  2006/08/30 02:57:16  alexis
 * <br/>Add report rptrecon-r06
 * <br/>
 * <br/>Revision 1.3  2006/06/28 06:10:08  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 05:44:26  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public interface IReportConstants { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
	//Report ID
	
	/**
     * Report RPTRECON01 ID.
     */
	public static final String RPTRECON01_ID 		= "RPTRECON-R01"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON02 ID.
     */
	public static final String RPTRECON02_ID 		= "RPTRECON-R02"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON03 ID.
     */
	public static final String RPTRECON03_ID 		= "RPTRECON-R03"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON04 ID.
     */
	public static final String RPTRECON04_ID 		= "RPTRECON-R04"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON05 ID.
     */
	public static final String RPTRECON05_ID 		= "RPTRECON-R05"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON06 ID.
     */
	public static final String RPTRECON06_ID 		= "RPTRECON-R06"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Report RPTRECON07 ID.
     */
	public static final String RPTRECON07_ID 		= "RPTRECON-R07"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Report RPTRECON08 ID.
     */
	public static final String RPTRECON08_ID 		= "RPTRECON-R08"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

    
	//Report Name
	
	/**
     * Report RPTRECON01 Name.
     */
	public static final String RPTRECON01_NAME 		= "Payment Reconciliation - List of Reconciled Payment Transactions"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON02 Name.
     */
	public static final String RPTRECON02_NAME 		= "Payment Reconciliation - Summary of Payment by Credit Date"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON03 Name.
     */
	public static final String RPTRECON03_NAME 		= "Payment Reconciliation - Commission Charge Report"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON04 Name.
     */
	public static final String RPTRECON04_NAME 		= "Payment Reconciliation - List of Erroneous Payment Transactions"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON05 Name.
     */
	public static final String RPTRECON05_NAME 		= "Payment Reconciliation - List of Payment Transactions Manually Handled by User"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON06 Name.
     */
	public static final String RPTRECON06_NAME 		= "Payment Reconciliation - List of Outstanding Payment Transactions over a Threshold"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
     * Report RPTRECON07 Name.
     */
	public static final String RPTRECON07_NAME 		= "Payment Reconciliation - List of Payment Transactions with Commission Charge to be Refunded"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Report RPTRECON08 Name.
     */

	//public static final String RPTRECON08_NAME 		= "Payment Reconciliation - List of Credit Card Payment Transaction Refunded and the Corresponding Commission Charges to be Refunded by FI"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	public static final String RPTRECON08_NAME 		= "Payment Reconciliation - List of Payment Transaction Refunded and the Corresponding Commission Charges to be Refunded by FI"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
		
 
}
