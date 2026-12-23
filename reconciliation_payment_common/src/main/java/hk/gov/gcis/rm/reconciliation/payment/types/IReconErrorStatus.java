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
 * Recon error status constants.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2006/10/19 07:38:12  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/06/28 06:10:08  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.1  2006/06/08 05:44:42  alexis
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
public interface IReconErrorStatus { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
	/**
     * Both FI and PSDR records are mismatched. 
     */
	public static final String ERROR_TYPE_MISMATCH     = "MM"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * FI record is not found. 
     */
	public static final String ERROR_TYPE_NOT_IN_FI    = "NF"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * PSDR record is not found. 
     */
	public static final String ERROR_TYPE_NOT_IN_PSDR  = "NP"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	

}
