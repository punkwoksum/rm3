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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt05DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.apache.commons.lang3.StringUtils;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of rpt05 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2014/02/25 04:53:06  lawman
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/12 08:43:48  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/02/07 08:45:57  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerPaymentReconRpt05DAO extends DAOBase implements IPaymentReconRpt05DAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
	/**
	 * Get manually reconciled transaction based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the manually reconciled transaction
   *
	 * @return List of manually reconciled transaction satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrReconExcpLog> getManualReconciliedTxn(Criteria criteria) throws Exception {
//
//		List<PrReconExcpLog> result = null;
//
//		try	{
//			String manualReconTxnQuery = SELECT_MANUAL_RECONCILED_TXN_JPQL;
//
//			if (!"".equals(criteria.getTxDateFrom().trim()) && !"".equals(criteria.getTxDateTo().trim())) manualReconTxnQuery += " reconExcpLog.fiTranDt >= :txDateFrom AND reconExcpLog.fiTranDt < :txDateTo AND";
//
//			if (!"".equals(criteria.getUpdateDateFrom().trim()) && !"".equals(criteria.getUpdateDateTo().trim())) manualReconTxnQuery += " reconExcpLog.manualReconDt >= :updateDateFrom AND reconExcpLog.manualReconDt < :updateDateTo AND";
//
//			manualReconTxnQuery += " reconExcpLog.manualReconStatus = :manualReconStatus AND";
//			manualReconTxnQuery += " reconExcpLog.merchantId = :merchantId ORDER BY reconExcpLog.fiLinkKey";
//
//			TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(manualReconTxnQuery, PrReconExcpLog.class);
//			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
//			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
//			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFICode());
//
//			Calendar txDateFrom     = Calendar.getInstance();
//			Calendar txDateTo       = Calendar.getInstance();
//			Calendar updateDateFrom = Calendar.getInstance();
//			Calendar updateDateTo   = Calendar.getInstance();
//
//			if (!"".equals(criteria.getTxDateFrom().trim()) && !"".equals(criteria.getTxDateTo().trim())) {
//				txDateFrom.setTime(shortDateParser.parse(criteria.getTxDateFrom()));
//
//				txDateTo.setTime(shortDateParser.parse(criteria.getTxDateTo()));
//				txDateTo.add(Calendar.DATE, 1);
//
//				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_FROM, txDateFrom.getTime(), TIMESTAMP);
//				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_TO, txDateTo.getTime(), TIMESTAMP);
//			}
//
//			if (!"".equals(criteria.getUpdateDateFrom().trim()) && !"".equals(criteria.getUpdateDateTo().trim())) {
//				updateDateFrom.setTime(shortDateParser.parse(criteria.getUpdateDateFrom()));
//
//				updateDateTo.setTime(shortDateParser.parse(criteria.getUpdateDateTo()));
//				updateDateTo.add(Calendar.DATE, 1);
//
//				query.setParameter(SELECT_JPQL_PARAMETER_UPDATE_DATE_FROM, updateDateFrom.getTime(), TIMESTAMP);
//				query.setParameter(SELECT_JPQL_PARAMETER_UPDATE_DATE_TO, updateDateTo.getTime(), TIMESTAMP);
//			}
//
//			query.setParameter(SELECT_JPQL_PARAMETER_MANUAL_RECON_STATUS, "Y".charAt(0));
//
//			result = query.getResultList();
//		}	catch (RuntimeException e1)	{
//			logError("Runtime exception raised in getManualReconciliedTxn", e1);
//			throw e1;
//		}
//
//		return result;
//	}
	public List<Object[]> getManualReconciliedTxn(Criteria criteria) throws Exception {

		List<Object[]> result = new ArrayList<Object[]>();

		try	{
			String manualReconTxnQuery = SELECT_MANUAL_RECONCILED_TXN_JPQL;

            if (StringUtils.isNotBlank(criteria.getTxDateFrom()) && StringUtils.isNotBlank(criteria.getTxDateTo())) {
                manualReconTxnQuery += " reconExcpLog.fiTranDt >= :txDateFrom AND reconExcpLog.fiTranDt < :txDateTo AND";
            }

            if (StringUtils.isNotBlank(criteria.getUpdateDateFrom()) && StringUtils.isNotBlank(criteria.getUpdateDateTo())) {
                manualReconTxnQuery += " reconExcpLog.manualReconDt >= :updateDateFrom AND reconExcpLog.manualReconDt < :updateDateTo AND";
            }

			manualReconTxnQuery += " reconExcpLog.manualReconStatus = :manualReconStatus AND";
			manualReconTxnQuery += " reconExcpLog.merchantId = :merchantId ORDER BY reconExcpLog.fiLinkKey";

			TypedQuery<Object[]> query = m_entityManager.createQuery(manualReconTxnQuery, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			Calendar txDateFrom     = Calendar.getInstance();
			Calendar txDateTo       = Calendar.getInstance();
			Calendar updateDateFrom = Calendar.getInstance();
			Calendar updateDateTo   = Calendar.getInstance();

            if (StringUtils.isNotBlank(criteria.getTxDateFrom()) && StringUtils.isNotBlank(criteria.getTxDateTo())) {
                txDateFrom.setTime(shortDateParser.parse(criteria.getTxDateFrom()));
                txDateTo.setTime(shortDateParser.parse(criteria.getTxDateTo()));
				txDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_FROM, txDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_TO, txDateTo.getTime(), TIMESTAMP);
			}

            if (StringUtils.isNotBlank(criteria.getUpdateDateFrom()) && StringUtils.isNotBlank(criteria.getUpdateDateTo())) {
                updateDateFrom.setTime(shortDateParser.parse(criteria.getUpdateDateFrom()));
                updateDateTo.setTime(shortDateParser.parse(criteria.getUpdateDateTo()));
				updateDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_UPDATE_DATE_FROM, updateDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_UPDATE_DATE_TO, updateDateTo.getTime(), TIMESTAMP);
			}

			query.setParameter(SELECT_JPQL_PARAMETER_MANUAL_RECON_STATUS, 'Y');

//			result = query.getResultList();
			
			List<Object[]> tmpResult = query.getResultList();
			if (tmpResult != null && !tmpResult.isEmpty()) result.addAll(tmpResult);
			
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in getManualReconciliedTxn", e1);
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
//  private final static String SELECT_MANUAL_RECONCILED_TXN_JPQL = "SELECT reconExcpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.fiCode = :fiCode AND reconExcpLog.paymentMtdCode = :paymentMtdCode AND";
 
  private final static String SELECT_MANUAL_RECONCILED_TXN_JPQL = 
		  """
          SELECT reconExcpLog,bcsp.ldwOperatorTransId FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog \
           LEFT OUTER JOIN hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp bcsp \
           ON reconExcpLog.merchantId = bcsp.merchantId AND reconExcpLog.fiCode = bcsp.fiCode \
           AND reconExcpLog.paymentMtdCode = bcsp.paymentMtdCode AND reconExcpLog.fiLinkKey = bcsp.fiLinkKey \
           WHERE reconExcpLog.fiCode = :fiCode AND reconExcpLog.paymentMtdCode = :paymentMtdCode AND\
          """;

  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_FI_CODE           = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID               = "merchantId";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_FROM              = "txDateFrom";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_TO                = "txDateTo";
  private final static String SELECT_JPQL_PARAMETER_UPDATE_DATE_FROM          = "updateDateFrom";
  private final static String SELECT_JPQL_PARAMETER_UPDATE_DATE_TO            = "updateDateTo";
  private final static String SELECT_JPQL_PARAMETER_MANUAL_RECON_STATUS       = "manualReconStatus";

  private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
  //private constant(s) -- END
}
