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
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.common;

/**
 * Reconciliation status.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/09/15 10:04:19  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.4  2006/07/12 03:08:56  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/15 07:38:46  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.2  2006/05/18 04:21:09  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class TableConstants {
	
	private TableConstants() {
		
	}

	/**
	 * Transaction export status initiated.
	 */
	public static final String TXN_EXPORT_STATUS_INITIATED 	= "IN";
	
	/**
	 * Transaction export status exported.
	 */
	public static final String TXN_EXPORT_STATUS_EXPORTED   = "EX";
	
	/**
	 * Transaction export status sent.
	 */
	public static final String TXN_EXPORT_STATUS_SENT 		= "ST";
	
	/**
	 * Transaction export status aborted.
	 */
	public static final String TXN_EXPORT_STATUS_ABORTED    = "AB";

	/**
	 * Reconciliation log status retrieving.
	 */
	public static final Character RECON_LOG_STATUS_RETRIEVING    = Character.valueOf('R');
	
	/**
	 * Reconciliation log status downloaded.
	 */
	public static final Character RECON_LOG_STATUS_DOWNLOADED    = Character.valueOf('D');
	
	/**
	 * Reconciliation log status acknowledged.
	 */
	public static final Character RECON_LOG_STATUS_ACKNOWLEDGED  = Character.valueOf('A');
	
	/**
	 * Reconciliation log status completed.
	 */
	public static final Character RECON_LOG_STATUS_COMPLETED     = Character.valueOf('C');
}
