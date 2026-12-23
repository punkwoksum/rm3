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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;

import java.util.List;

/**
 * Interface of rpt06 data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.3  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1  2006/08/30 03:11:25  alexis
 * <br/>add report rptrecon-r06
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
public interface IPaymentReconRpt06DAO extends IDAO {

	/**
	 * Get overdue PSDR transactions based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the overdue PSDR transaction over a threshold
	 * @return List of overdue PSDR transaction over a threshold satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getOverduePSDRTxn (Criteria criteria) throws Exception ;

}
