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
 * Recon process status constants.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/19 07:38:13  alexis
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
public interface IReconProcessStatus {  //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
    //Overall recon process (when performing payment recon) 
	
	/**
     * FI file is downloaded from EGIS. 
     */
	public static final String DOWNLOADED 		   = "DOWN"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * FI file is imported. 
     */
	public static final String IMPORTED 		   = "IMPT"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * File acknowledgement is sent to EGIS.
     */
	public static final String ACKED 		       = "ACKD"; //applicable for file reciever only //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * FI file is sent to Departmental System through EGIS Messaging System.
     */
	public static final String SENT 		       = "SENT"; //applicable for file sender only //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * The reconciliation process is started.
     */
	public static final String RECON_START 		   = "REST"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
     * The reconciliation process is completed.
     */
	public static final String COMPLETED 		   = "COMP"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
}
