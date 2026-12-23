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

import java.util.Collection;

import hk.gov.gcis.rm.reconciliation.datastructure.ReconRecord;

/**
 * This is an interface designed for the Recon Agent to loop through
 * a set of records.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/26 05:32:26  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.4  2006/06/13 12:19:34  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/18 03:52:49  gary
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

public interface IReconRecordIterator<E extends ReconRecord<?,?>> {
	
	/**
	 * Retrieve the next set of records with a size limitation. 
	 * 
	 * @param noOfRecords Maximum number of records to be retrieved at this time. 
	 * @return Collection of records
	 */
	public Collection<E> getNextRecords (int noOfRecords) ;
	
	/**
	 * Get the batch reference.
	 * @return batch reference. eg. Batch ID
	 */
	public String getBatchReference();
}
