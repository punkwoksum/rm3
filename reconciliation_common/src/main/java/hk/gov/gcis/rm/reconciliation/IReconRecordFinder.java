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
import java.util.Map;

import hk.gov.gcis.rm.reconciliation.datastructure.ReconRecord;

/**
 * Interface for implementations to retrieve a Map of records by their keys.<br/>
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
 * <br/>Revision 1.3  2006/06/15 07:38:46  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.2  2006/05/18 03:49:53  gary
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

public interface IReconRecordFinder<K, V extends ReconRecord<?,?>> {

	/**
	 * Implementations overriding this method should look up a set of records given by
	 * their primary key in the parameter, then return a Map of ( key, record ) tuple.
	 *
	 * @param keys Collection of primary keys
	 * @return Map of (primary key, record) tuple.
	 */
	public Map<K,V> getRecordsByKeys (Collection<K> keys) ;

}
