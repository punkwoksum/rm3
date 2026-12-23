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
package hk.gov.gcis.rm.reconciliation;

import hk.gov.gcis.rm.reconciliation.datastructure.ReconRecord;

/**
 * This is a reconciliation matcher designed to match two records hashes.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2011/08/26 05:32:25  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.6  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.5  2006/07/12 03:10:22  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/30 04:11:13  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.3  2006/06/29 13:12:37  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/18 03:47:16  gary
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
public class Base64HashReconRecordMatcher implements IReconRecordMatcher<ReconRecord<?,?>> {

	/**
	 * Compare the hashes for equality.
	 * 
	 * @param record1 ReconRecord Record 1 for comparison
	 * @param record2 ReconRecord Record 2 for comparison
	 * @return true if the hashes are equal, false otherwise.
	 */
	public boolean match(ReconRecord<?,?> record1, ReconRecord<?,?> record2) {
		String hash1 = record1.getRecordBase64HashValue();
		String hash2 = record2.getRecordBase64HashValue();
		return hash1.equals(hash2);
	}

}
