/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.utils;

import jakarta.transaction.Status;
import jakarta.transaction.UserTransaction;

/**
 * Utility to perform user transaction management.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2  2006/11/03 07:41:17  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.1  2006/07/18 10:14:25  stanley
 * <br/>migrate from reconciliation/payment/common, objective is to share with transaction reconciliation
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class JTAHelper {

	/**
	 * Start the user transaction when transaction has not been started.  
	 * 
	 * @param utx The user transaction context
	 * @throws Exception Occurs when transaction cannot be started.
     */
	public static void beginTransaction(UserTransaction utx) throws Exception {
    	if (utx.getStatus() == Status.STATUS_NO_TRANSACTION) {
    		utx.begin();
    	}	
	}
	
	/**
	 * Commit the user transaction when transaction status is active.  
	 * 
	 * @param utx The user transaction context
	 * @throws Exception Occurs when transaction cannot be committed.
     */
	public static void commitTransaction(UserTransaction utx) throws Exception {
    	if (utx.getStatus() == Status.STATUS_ACTIVE) {
    		utx.commit();
    	}	
	}
	
	/**
	 * Rollback the user transaction when transaction status is active.  
	 * 
	 * @param utx The user transaction context
	 * @throws Exception Occurs when transaction cannot be rollback.
     */
	public static void rollbackTransaction(UserTransaction utx) throws Exception {
    	if (utx.getStatus() == Status.STATUS_ACTIVE) {
    		utx.rollback();
    	}	
	}
    

}
