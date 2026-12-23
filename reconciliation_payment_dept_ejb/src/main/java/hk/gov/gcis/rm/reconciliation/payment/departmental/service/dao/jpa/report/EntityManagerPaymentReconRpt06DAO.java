/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.jpa.report;

//import Java standard package(s) -- BEGIN

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt06DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.apache.commons.lang3.StringUtils;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of rpt06 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/02/07 08:45:57  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerPaymentReconRpt06DAO extends DAOBase implements IPaymentReconRpt06DAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
	/**
	 * Get overdue PSDR transactions based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the overdue PSDR transaction over a threshold
   *
	 * @return List of overdue PSDR transaction over a threshold satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getOverduePSDRTxn (Criteria criteria) throws Exception {

    List<PrReconExcpLog> result = null;

		try	{
      TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(SELECT_OVERDUE_PSDR_TXN_JPQL, PrReconExcpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
      query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
      query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			Calendar txDateFrom     = Calendar.getInstance();
			Calendar txDateTo       = Calendar.getInstance();

			if (StringUtils.isNotBlank(criteria.getTxDateFrom()) && StringUtils.isNotBlank(criteria.getTxDateTo())) {
                txDateFrom.setTime(shortDateParser.parse(criteria.getTxDateFrom()));
                txDateTo.setTime(shortDateParser.parse(criteria.getTxDateTo()));
				txDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_FROM, txDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_TO, txDateTo.getTime(), TIMESTAMP);
			}
			result = query.getResultList();
		}	catch (RuntimeException e1)	{
      logError("Runtime exception raised in getOverduePSDRTxn", e1);
			throw e1;
		}

		return result;
	}
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected data member(s) -- BEGIN
  //protected data member(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;

  private final DateFormat shortDateParser = new SimpleDateFormat(SHORT_DATE_FORMAT);
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private final static String SELECT_OVERDUE_PSDR_TXN_JPQL = "SELECT reconExcpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.fiCode = :fiCode AND reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.fiTranDt >= :txDateFrom AND reconExcpLog.fiTranDt < :txDateTo AND reconExcpLog.paymentCreditDate IS NULL AND reconExcpLog.merchantId = :merchantId ORDER BY reconExcpLog.fiLinkKey";

  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_FI_CODE          = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID      = "merchantId";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_FROM     = "txDateFrom";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_TO       = "txDateTo";

  private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
  //private constant(s) -- END
}
