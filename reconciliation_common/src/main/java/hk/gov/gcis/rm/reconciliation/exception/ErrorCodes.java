/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li, Gary Tse
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/08/23
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.exception;

/**
 * Reconciliation error codes.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2  2006/09/15 10:06:37  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.1  2006/08/25 02:58:37  gary
 * <br/>Improve error handling.
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class ErrorCodes {

	private ErrorCodes() {
		
	}

	/** General error. */
	public static final String ERROR_GENERAL = "ERROR_GENERAL";
	
	/** Missing report id. */
	public static final String ERROR_MISSING_REPORT_ID = "ERROR_MISSING_REPORT_ID";
	
	/** Insufficient parameters.	 */
	public static final String ERROR_INSUFFICIENT_PARAMETERS = "ERROR_INSUFFICIENT_PARAMETERS";
	
	
}
