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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria;

import java.util.List;

/**
 * Interface of rpt01 data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2022/07/08 04:45:57  Alvis
 * <br/>add methods for BCSP LDW 
 * <br/>
 * <br/>Revision 1.6  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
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
public interface IPaymentReconRpt01DAO extends IDAO {

	/**
	 * Get reconciled payment records which are before departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndBeforeDeptBusDayTxn(Criteria criteria) throws Exception ;
	public List<Object[]> getCurrentDayCreditedAndBeforeDeptBusDayTxn(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment records which is within departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndWithinDeptBusDayTxn(Criteria criteria) throws Exception ;
	public List<Object[]> getCurrentDayCreditedAndWithinDeptBusDayTxn(Criteria criteria) throws Exception ;

	/**
	 * Get reconciled payment records which is after departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndAfterDeptBusDayTxn(Criteria criteria) throws Exception ;
	public List<Object[]> getCurrentDayCreditedAndAfterDeptBusDayTxn(Criteria criteria) throws Exception ;

}
