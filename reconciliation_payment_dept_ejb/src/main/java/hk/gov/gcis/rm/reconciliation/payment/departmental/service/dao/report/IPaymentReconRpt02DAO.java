/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria;

/**
 * Interface of rpt02 data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.3  2006/06/30 04:29:22  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:19:35  alexis
 * <br/>Revise Payment Recon Source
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
public interface IPaymentReconRpt02DAO extends IDAO {

	/**
	 * Get reconciled payment record count and total payment amount which are before departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment record count and total payment amount which are after departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception ;

	/**
	 * Get erroneous payment record count and total payment amount which are credited in current day.
	 *
	 * @param criteria Criteria to retrieve the erroneous payment record count and total payment amount
	 * @return List of erroneous payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getErroneousTxnCountTotalAmount(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day and credited in previous current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getPrevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day but not yet credited.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getNotCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception ;
}
