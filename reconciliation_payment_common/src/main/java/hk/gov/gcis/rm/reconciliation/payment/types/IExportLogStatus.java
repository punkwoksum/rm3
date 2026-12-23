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
 * Export log status constants.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/10/19 07:38:12  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/06/30 03:54:40  alexis
 * <br/>Revise javadoc comment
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
public interface IExportLogStatus { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

	//Export Status for export Log  (when export psdr file at portal) 
	
	/**
     * Export process is initiated. 
     */
	public static final String INITIATED 		= "INIT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * PSDR records are exported to summary file.
     */
	public static final String EXPORTED 		= "EXPT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * PSDR summary file is sent to Departmental System through EGIS Messaging System.
     */
	public static final String SENT 		    = "SENT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * Export process is aborted. 
     */
	public static final String ABORTED 			= "ABRT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
}
