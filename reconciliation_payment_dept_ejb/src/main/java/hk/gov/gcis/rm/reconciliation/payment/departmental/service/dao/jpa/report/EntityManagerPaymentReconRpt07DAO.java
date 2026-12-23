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
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt07DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.apache.commons.lang3.StringUtils;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of rpt07 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/02/25 04:53:06  lawman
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
public class EntityManagerPaymentReconRpt07DAO extends DAOBase implements IPaymentReconRpt07DAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
	/**
	 * Get refund transaction based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the refund transaction
   *
	 * @return List of refund transaction satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrRefundLog> getRefundTxn(Criteria criteria) throws Exception {
//    List<PrRefundLog> result = null;
//		try	{
//      String queryStr = SELECT_REFUND_TXN_JPQL;
//			if (!"".equals(criteria.getTxDateFrom().trim()) && !"".equals(criteria.getTxDateTo().trim())) queryStr += " refundLog.fiTranDt >= :txDateFrom AND refundLog.fiTranDt < :txDateTo AND";
//			if (!"".equals(criteria.getRefundAckDateFrom().trim()) && !"".equals(criteria.getRefundAckDateTo().trim())) queryStr += " refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo AND";
//			queryStr += " refundLog.merchantId = :merchantId ORDER BY refundLog.fiLinkKey";
//
//      TypedQuery<PrRefundLog> query = m_entityManager.createQuery(queryStr, PrRefundLog.class);
//			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
//      query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
//      query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFICode());
//
//			Calendar txDateFrom     = Calendar.getInstance();
//			Calendar txDateTo       = Calendar.getInstance();
//			Calendar refundAckDateFrom = Calendar.getInstance();
//			Calendar refundAckDateTo   = Calendar.getInstance();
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
//			if (!"".equals(criteria.getRefundAckDateFrom().trim()) && !"".equals(criteria.getRefundAckDateTo().trim())) {
//				refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
//
//				refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
//				refundAckDateTo.add(Calendar.DATE, 1);
//
//        query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
//        query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
//			}
//			result = query.getResultList();
//    } catch (RuntimeException e1)	{
//			logError("Runtime exception raised in getRefundTxn", e1);
//			throw e1;
//		}
//
//		return result;
//	}
	public List<Object[]> getRefundTxn(Criteria criteria) throws Exception 
	{
		List<Object[]> result = new ArrayList<>();
		try	{
			String queryStr = SELECT_REFUND_TXN_JPQL;
            if (StringUtils.isNotBlank(criteria.getTxDateFrom()) && StringUtils.isNotBlank(criteria.getTxDateTo())) {
                queryStr += " refundLog.fiTranDt >= :txDateFrom AND refundLog.fiTranDt < :txDateTo AND";
            }
            if (StringUtils.isNotBlank(criteria.getRefundAckDateFrom()) && StringUtils.isNotBlank(criteria.getRefundAckDateTo())) {
                queryStr += " refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo AND";
            }
			queryStr += " refundLog.merchantId = :merchantId ORDER BY refundLog.fiLinkKey";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			Calendar txDateFrom     = Calendar.getInstance();
			Calendar txDateTo       = Calendar.getInstance();
			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo   = Calendar.getInstance();

			if (StringUtils.isNotBlank(criteria.getTxDateFrom()) && StringUtils.isNotBlank(criteria.getTxDateTo())) {
                txDateFrom.setTime(shortDateParser.parse(criteria.getTxDateFrom()));
                txDateTo.setTime(shortDateParser.parse(criteria.getTxDateTo()));
				txDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_FROM, txDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_TX_DATE_TO, txDateTo.getTime(), TIMESTAMP);
			}

            if (StringUtils.isNotBlank(criteria.getRefundAckDateFrom()) && StringUtils.isNotBlank(criteria.getRefundAckDateTo())) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}
			//				result = query.getResultList();

			List<Object[]> tmpResult = query.getResultList();
			if (tmpResult != null && !tmpResult.isEmpty()) result.addAll(tmpResult);

		} catch (RuntimeException e1)	{
			logError("Runtime exception raised in getRefundTxn", e1);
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
//  private final static String SELECT_REFUND_TXN_JPQL = "SELECT refundLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog WHERE refundLog.fiCode = :fiCode AND refundLog.paymentMtdCode = :paymentMtdCode AND refundLog.refundStatus = 'Y' AND";
  
  private final static String SELECT_REFUND_TXN_JPQL = 
		  """
          SELECT refundLog,bcsp.ldwOperatorTransId  FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog \
           LEFT OUTER JOIN hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp bcsp \
           ON refundLog.merchantId = bcsp.merchantId AND refundLog.fiCode = bcsp.fiCode \
           AND refundLog.paymentMtdCode = bcsp.paymentMtdCode AND refundLog.fiLinkKey = bcsp.fiLinkKey \
           WHERE refundLog.fiCode = :fiCode AND refundLog.paymentMtdCode = :paymentMtdCode AND refundLog.refundStatus = 'Y' AND\
          """;

  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_FI_CODE                   = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID               = "merchantId";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_FROM              = "txDateFrom";
  private final static String SELECT_JPQL_PARAMETER_TX_DATE_TO                = "txDateTo";
  private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM      = "refundAckDateFrom";
  private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO        = "refundAckDateTo";

  private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
  //private constant(s) -- END
}
