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
package hk.gov.gcis.rm.reconciliation.xml;

/**
 * Common tag constants used in XML for transportation of reconciliation records.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.6  2006/07/12 03:08:56  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/06/27 12:13:03  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/15 07:38:46  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.3  2006/05/18 06:57:20  gary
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
public class TagConstants {

	/**
	 * attribute batch-id.
	 */
	public static final String ATTR_BATCH_ID = "batch-id";
	
	/**
	 * attribute app-id.
	 */
	public static final String ATTR_APP_ID   = "app-id";
	
	/**
	 * attribute site-id.
	 */
	public static final String ATTR_SITE_ID  = "site-id";
	
	/**
	 * attribute batch-size.
	 */
	public static final String ATTR_BATCH_SIZE = "batch-size";

	/**
	 * attribute transaction-id.
	 */
	public static final String ATTR_TXN_ID = "transaction-id";
	
	/**
	 * attribute application-reference-id.
	 */
	public static final String ATTR_APP_REF_ID = "application-reference-id";

	/**
	 * tag TransactionSummary. 
	 */
	public static final String TAG_TXN_SUMMARY = "TransactionSummary";
	
	/**
	 * tag base64hash.
	 */
	public static final String TAG_BASE64_HASH = "base64hash";
	
	/**
	 * tag txn-end-datetime.
	 */
	public static final String TAG_TXN_END_DT  = "txn-end-datetime";

}
