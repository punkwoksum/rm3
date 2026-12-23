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
 * Recon status constants.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/19 07:38:12  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/06/28 06:10:08  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/08 05:44:26  alexis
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
public interface IReconStatus { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
    
    //Recon status for psdr record (when performing payment recon) 
	
	/**
     * Payment record is pending for reconciliation.
     */
	public static final String PENDING 		       = "PN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Payment record is reconciled.
     */
	public static final String RECONCILED 		   = "RC"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Payment record cannot be reconciled.
     */
	public static final String UNRECONCILED 	   = "UN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Payment record is matched.
     */
	public static final String MISMATCH 		   = "MM"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Payment record is manually reconciled.
     */
	public static final String MANUAL_RECONCILED   = "MR"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
}
