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
 * Interface for Recon Agent to match two records for equality.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2011/08/26 05:32:26  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.4  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.3  2006/06/29 13:12:37  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/18 03:54:08  gary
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
public interface IReconRecordMatcher <E extends ReconRecord<?,?>>{
	
	/**
	 * Match two records for equality.
	 * 
	 * @param record1 Record 1
	 * @param record2 Record 2
	 * @return true if the records match, false otherwise.
	 */
	public boolean match ( E record1, E record2) ;
	
}
