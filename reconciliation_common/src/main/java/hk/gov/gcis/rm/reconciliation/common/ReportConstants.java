/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Transaction Reconciliation Module
 *
 * Author: Gary Tse
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.common;

/**
 * Constants for web pages.<br/>
 * <br/>
 * Operation mode: Online/ batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2  2006/09/18 04:25:42  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.1  2006/09/11 02:32:57  gary
 * <br/>Add batch report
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
public class ReportConstants {
	
	private ReportConstants() {
		
	}

	/**
	 * Reconciled transaction Report ID.
	 */
	public static final String RECONCILED_TXN_REPORT_ID = "RPTRECON-T01";

	/**
	 * Un-Reconciled transaction Report ID.
	 */
	public static final String UNRECONCILED_TXN_REPORT_ID = "RPTRECON-T02";

	/**
	 * Manually reconciled transaction Report ID.
	 */
	public static final String MANUAL_RECONCILED_TXN_REPORT_ID = "RPTRECON-T03";

}
