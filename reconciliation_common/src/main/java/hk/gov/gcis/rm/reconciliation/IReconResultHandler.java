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
 * Result handler is used for writing the reconciliation results
 * to a persistent storage.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2011/08/26 05:32:26  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.8  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.7  2006/07/12 03:09:21  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/06/30 04:11:13  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.5  2006/06/29 13:12:37  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/05/18 04:04:56  gary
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
public interface IReconResultHandler<E extends ReconRecord<?,?>> {

	/**
	 * Prepare the result handler.
	 * @throws Exception exception in operation.
	 */
	public void open() throws Exception;

	/**
	 * Initialize the handler with generic parameters.  Implementations
	 * can decide what parameters are required.
	 *
	 * @param params Array of parameters for sub-classes to override.
	 * @throws Exception exception in operation.
	 */
	public void init(Object[] params) throws Exception;

	/**
	 * Close the result handler, end this batch.
	 * @throws Exception exception in operation.
	 */
	public void close() throws Exception;

	/**
	 * Add a reconciled record.
	 * @param reconciledRecord Reconciled record.
	 * @throws Exception exception in operation.
	 */
	public void addReconciledRecord (E reconciledRecord) throws Exception;

	/**
	 * Add a mismatched record.
	 * @param recordFromDepartmental Record from departmental system.
	 * @param recordFromPortal Record from portal system.
	 * @throws Exception exception in operation.
	 */
	public void addMismatchRecord (E recordFromDepartmental, E recordFromPortal) throws Exception;

	/**
	 * Add a record not found in summary (portal system).
	 * @param recordFromDepartmental Record from departmental system.
	 * @throws Exception exception in operation.
	 */
	public void addNotInSummaryRecord(E recordFromDepartmental) throws Exception;

	/**
	 * Add a record not found in details (departmental system).
	 * @param recordFromPortal Record from portal system.
	 * @throws Exception exception in operation.
	 */
	public void addNotInDetailsRecord(E recordFromPortal) throws Exception;

	/**
	 * Get all reconciled records.
	 * @return Collection of reconciled records
	 * @throws Exception exception in operation.
	 */
	public Collection<E> getReconciledRecords() throws Exception;

	/**
	 * Get all reconciled records.
	 * @return Collection of reconciled records
	 * @throws Exception exception in operation.
	 */
	public Collection<E[]> getMismatchRecords() throws Exception;

	/**
	 * Get all records not found in summary (not in portal).
	 * @return Collection of reconciled records
	 * @throws Exception exception in operation.
	 */
	public Collection<E> getNotInSummaryRecords() throws Exception;

	/**
	 * Get all records not found in details (not in departmental).
	 * @return Collection of reconciled records
	 * @throws Exception exception in operation.
	 */
	public Collection<E> getNotInDetailsRecords() throws Exception;

	/**
	 * Persist the reconciliation result.
	 * @throws Exception exception in operation.
	 */
	public void writeBatch() throws Exception;
}
