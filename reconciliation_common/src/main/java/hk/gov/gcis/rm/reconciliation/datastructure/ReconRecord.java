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
package hk.gov.gcis.rm.reconciliation.datastructure;

import java.util.Date;

/**
 * Providers of ReconAgent to implement their own ReconRecord 
 * using this interface.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2011/08/26 05:34:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.8  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.7  2006/07/12 03:08:56  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/06 10:55:58  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.5  2006/06/13 12:19:34  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/05/18 06:54:24  gary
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
public interface ReconRecord<K,V>  {

	/**
	 * Key value (primary key).
	 * @return key value
	 */
	public K getKeyValue();
	
	/**
	 * Get field value.
	 * @param fieldName Field name of the value to get.
	 * @return value of field.
	 */
	public V getFieldValue( String fieldName );
	
	/**
	 * Get record hash value in base64.
	 * @return record hash value in base64.
	 */
	public String getRecordBase64HashValue();

	/**
	 * Get reference date time.
	 * @return reference date time.
	 */
	public Date   getReferenceDatetime();
	
}
