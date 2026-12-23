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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/**
 * Reconciliation Agent.  Implementations should subclass and override the abstract methods
 * for it to work. A default startMatching() algorithm is written for the looping
 * and matching logic.  It can be override if required but should not be necessary.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2011/08/26 05:32:26  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.13  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.12  2006/07/12 03:09:09  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.11  2006/07/06 11:42:12  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.10  2006/06/30 04:11:13  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.9  2006/06/29 13:12:37  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.8  2006/05/18 04:17:35  gary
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
public abstract class ReconAgentBase<K , V extends ReconRecord<K,Object> > {

	/** Reconciliation Record Iterator. */
	protected IReconRecordIterator<V>  recordIterator 		= null;

	/** Reconciliation Record Finder. */
	protected IReconRecordFinder<K,V>   recordFinder   		= null;

	/** Reconciliation Record Matcher. */
	protected IReconRecordMatcher<V>  reconRecordMatcher  	= null;

	/** Reconciliation Result Handler. */
	protected IReconResultHandler<V>  reconResultHandler  	= null;

	/** Cut-off threshold date-time. */
	protected Date  cutOffThresholdDatetime = null;

	/** Commit size. */
	protected int commitSize = 0;

	/**
	 * Initialize the reconciliation agent.
	 * @param recordIterator Record iterator.
	 * @param recordFinder Record finder.
	 * @param recordMatcher Record matcher.
	 * @param resultHandler Result handler.
	 * @param cutOffThresholdDatetime  A cutoff time to determine when a transaction not found in either server is regarded as unreconciled.
	 * @param commitSize    Database commit size. This is not batch size.
	 */
	protected void init( IReconRecordIterator<V> recordIterator,
			IReconRecordFinder<K,V>   recordFinder,
			IReconRecordMatcher<V>  recordMatcher,
			IReconResultHandler<V>  resultHandler,
			Date                 cutOffThresholdDatetime,
			int                  commitSize ) {

		this.recordIterator 	   	 = 		recordIterator;
		this.recordFinder       	 = 		recordFinder;
		this.reconRecordMatcher 	 = 		recordMatcher;
		this.reconResultHandler  	 = 		resultHandler;
		this.cutOffThresholdDatetime = cutOffThresholdDatetime;
		this.commitSize              = commitSize;
	}


	/**
	 * Implemented by provider.  Anything that needs to be executed before matching.
	 * @throws Exception exception in operation.
	 */
	protected abstract void preMatching() throws Exception;

	/**
	 * Implemented by provider.  To deal with records that existed in departmental
	 * system but not found in portal system.
	 * @throws Exception exception in operation.
	 */
	protected abstract void startOverdueUnreconciledRecordingHandling() throws Exception; //handle records not found in summary

	/**
	 * Main start function for access.
	 * @throws Exception exception in operation.
	 */
	public void start() throws Exception {
		preMatching();
		startMatching();
		startOverdueUnreconciledRecordingHandling();
	}


	/**
	 * Main matching algorithm.  Access is protected, so it can be overridden.
	 * @throws Exception exception in operation.
	 */
	protected void startMatching() throws Exception {

		//get commit size
		Collection<V> records = recordIterator.getNextRecords(commitSize);
		while (records!=null && records.size()>0) {
			//one commit-batch
			ArrayList<K> pks = new ArrayList<K>(records.size());
			for (Iterator<V> itor = records.iterator(); itor.hasNext(); ) {
				V record = itor.next();
				pks.add(record.getKeyValue());
			}
			Map<K,V> keyRecordPairs = recordFinder.getRecordsByKeys(pks);

			reconResultHandler.open();
			reconResultHandler.init(new Object[] { recordIterator.getBatchReference()} );
			for (Iterator<V> itor = records.iterator(); itor.hasNext(); ) {
				V recordFromIterator = itor.next();
				V recordFromFinder   = keyRecordPairs.get(recordFromIterator.getKeyValue());

				if (recordFromFinder==null) {
					//not found in finder (details), and before the cutOffThresholdDatetime
					if (recordFromIterator.getReferenceDatetime().before(cutOffThresholdDatetime)) {//check date threshold
						reconResultHandler.addNotInDetailsRecord(recordFromIterator);
					}
				} else {
					if (reconRecordMatcher.match( recordFromIterator, recordFromFinder )) {
						//reconciled
						reconResultHandler.addReconciledRecord(recordFromIterator);
					} else {
						//mismatch
						reconResultHandler.addMismatchRecord(recordFromIterator, recordFromFinder);
					}
				}
			}

			reconResultHandler.writeBatch();

			//start next batch
			records = recordIterator.getNextRecords(commitSize);
		}

	}



}
