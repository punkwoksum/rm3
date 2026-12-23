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

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.types.IFiCodes;
import hk.gov.gcis.rm.payment.types.ILdwSubType;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.types.ISupportedCardType;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPayMtd;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt08DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
 
/**
 * Implementation of rpt08 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.13  2022/05/25 02:47:36  alvis ching
 * add refund logic for BCSP LDW
 * 
 * Revision 1.13  2022/01/26 02:47:36  alvis ching
 * add refund logic for BOC FPS
 * 
 * Revision 1.12  2017/10/26 04:47:36  marcus
 * merge IBCMPCardType and IBOCICardType to SupportedCardType
 *
 * Revision 1.11  2017/10/26 03:44:48  marcus
 * fix null pointer exception
 *
 * Revision 1.10  2017/10/25 04:23:23  marcus
 * fixed list parameter
 *
 * Revision 1.9  2017/10/25 03:04:39  marcus
 * support bcmp
 *
 * Revision 1.8  2017/08/02 02:58:09  marcus
 * change master card no prefix to cover "2" and "5"
 *
 * Revision 1.7  2017/06/26 08:44:06  marcus
 * specify the list generic type
 *
 * Revision 1.6  2016/04/14 07:52:23  lawman
 * commRate.commRate1
 * =>
 * AVG(commRate.commRate1)
 *
 * Revision 1.5  2015/06/30 10:10:40  lawman
 * for jdk1.6 compliance
 *
 * Revision 1.4  2014/10/29 10:21:59  kai
 * Fix ClassCastException
 *
 * Revision 1.3  2014/04/03 09:59:12  lawman
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/26 10:22:41  kai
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
public class EntityManagerPaymentReconRpt08DAO extends DAOBase implements IPaymentReconRpt08DAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
	/**
	 * Get refund commission charge scheme based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the refund commission charge scheme
   *
	 * @return List of refund commission charge scheme satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPayMtd> getRefundCommissionChargeScheme(Criteria criteria) throws Exception {

		List<PrPayMtd> result = null;

		try {
			TypedQuery<PrPayMtd> query = m_entityManager.createQuery(SELECT_COMMISSION_CHARGE_SCHEME_JPQL,
					PrPayMtd.class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getRefundCommissionChargeScheme", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Get PR payment method name by card type.
	 *
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment Method Code
	 * @param cardType Card Type
   *
	 * @return List of PR Payment Method name is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<String> getPrPaymentMtdNameByCardType(String fiCode, String paymentMtdCode, ISupportedCardType cardType)
			throws Exception {

		List<String> result = null;

		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_PR_PAYMENT_MTD_NANE_BY_CARD_TYPE_JPQL,
					String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, cardType.getFriendlyName());
			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPrPaymentMtdNameByCardType", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Calculate the refund commission charge based on the criteria.
	 *
	 * @param criteria Criteria to calculate the refund commission charge
	 * @param paymentMtdCode Payment method code
	 * @param commChargeScheme Commission charge scheme
	 * @param cardType Card type
   *
	 * @return List of record count, total payment amount and total refund commission charge satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> calculateRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ISupportedCardType cardType) throws Exception {
		String fiCode = criteria.getFiCode();
		if (IFiCodes.BOCI.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode)) {
			return calculateBOCICreditCardRefundCommissionCharge(criteria, paymentMtdCode, commChargeScheme, cardType);
		} else if (IFiCodes.BCMP.equals(fiCode) && 
				(IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode) || IPaymentMethodCodes.METHOD_CODE_03.equalsIgnoreCase(paymentMtdCode))) {
			return calculateBCMPCreditCardRefundCommissionCharge(criteria, paymentMtdCode, commChargeScheme, cardType);
		}else if (IFiCodes.BCFP.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_04.equalsIgnoreCase(paymentMtdCode))
		{
			return calculateBCFPSRefundCommissionCharge(criteria, paymentMtdCode,commChargeScheme, cardType);
		}

		throw new IllegalArgumentException("Invalid payment method code specified !!");
	}

	public List<Object[]> calculateBCSPLDWRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ILdwSubType digitalWalletType) throws Exception 
	{
		String fiCode = criteria.getFiCode();
		if (IFiCodes.BCSP.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_05.equalsIgnoreCase(paymentMtdCode))
		{
			return calculateBCSPRefundCommissionCharge(criteria, paymentMtdCode,commChargeScheme, digitalWalletType);
		}
		throw new IllegalArgumentException("calculateBCSPLDWRefundCommissionCharge Invalid payment method code specified !!");
	}

	
	
	/**
	 * Get refund transaction based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the refund transaction
	 * @param paymentMtdCode Payment method code
   *
	 * @return List of refund transaction satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> getRefundTxn(Criteria criteria, String paymentMtdCode, ISupportedCardType cardType) throws Exception {
		List<Object[]> result = null;
		try {
			String queryStr = null;
 			
			if (IFiCodes.BOCI.equals(criteria.getFiCode())
					&& IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode)) {
				queryStr = SELECT_REFUND_BOCI_TXN_JPQL;
                if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                    queryStr += " refundLog.refundAckDate >= :refundAckDateFrom and refundLog.refundAckDate < :refundAckDateTo AND";
                }
				queryStr += " refundLog.merchantId = :merchantId ORDER BY fidrBoci.cardCat, refundLog.fiLinkKey";

            } else if (IFiCodes.BCMP.equals(criteria.getFiCode()) && (IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode) ||
                                                                      IPaymentMethodCodes.METHOD_CODE_03.equalsIgnoreCase(paymentMtdCode))) {
				queryStr = SELECT_REFUND_BCMP_TXN_JPQL;
                if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                    queryStr += " refundLog.refundAckDate >= :refundAckDateFrom and refundLog.refundAckDate < :refundAckDateTo AND";
                }
				queryStr += " refundLog.merchantId = :merchantId ORDER BY fidrBcmp.cardCat, refundLog.fiLinkKey";

			} else if (IFiCodes.BCFP.equals(criteria.getFiCode())&& IPaymentMethodCodes.METHOD_CODE_04.equalsIgnoreCase(paymentMtdCode)) {
				queryStr = SELECT_REFUND_BCFP_TXN_JPQL;
                if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                    queryStr += " refundLog.refundAckDate >= :refundAckDateFrom and refundLog.refundAckDate < :refundAckDateTo AND";
                }
				queryStr += " refundLog.merchantId = :merchantId ORDER BY refundLog.fiLinkKey, refundLog.fiTranDt ";
			}

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			if (IFiCodes.BOCI.equals(criteria.getFiCode())) {
				query.setParameter(SELECT_JPQL_PARAMETER_BIN_PREFIX, Arrays.asList(cardType.getCardPrefix()));
			} else if (IFiCodes.BCMP.equals(criteria.getFiCode())) {
				query.setParameter(SELECT_JPQL_PARAMETER_CARD_CAT, Arrays.asList(cardType.getCardPrefix()));
			}			
			
			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}
			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getRefundTxn", e1);
			throw e1;
		}

		return result;
	}
	
	public List<Object[]> getBCSPRefundTxn(Criteria criteria, String paymentMtdCode, ILdwSubType digitalWalletType) throws Exception {
		List<Object[]> result = null;
		try {
			String queryStr  = SELECT_REFUND_BCSP_TXN_JPQL;
			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				queryStr += " refundLog.refundAckDate >= :refundAckDateFrom and refundLog.refundAckDate < :refundAckDateTo AND";
			}
			queryStr += " refundLog.merchantId = :merchantId ORDER BY refundLog.fiLinkKey, refundLog.fiTranDt ";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE, digitalWalletType.getValue());
			
			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();
            
			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}
			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getBCSPRefundTxn", e1);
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

	private List<Object[]> calculateBOCICreditCardRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ISupportedCardType cardType) throws Exception {
		List <Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE){
				throw new IllegalArgumentException("Invalid Credit Card refund commission charge scheme specified !!");
			}

			String queryStr = CALCULATE_COMMISSION_CHARGE_BOCI_CREDIT_CARD_PERC_RATE_JPQL;

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				queryStr += " AND refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo";
			}

			queryStr += " GROUP BY SUBSTRING(fidrBoci.bin, 1, 1)";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr,Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, cardType.getFriendlyName());
			query.setParameter(SELECT_JPQL_PARAMETER_BIN_PREFIX, Arrays.asList(cardType.getCardPrefix()));

			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBOCICreditCardRefundCommissionCharge", e1);
			throw e1;
		}

		return result;
	}
	
	private List<Object[]> calculateBCMPCreditCardRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ISupportedCardType cardType) throws Exception {
		List<Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE){
				throw new IllegalArgumentException("Invalid Credit Card refund commission charge scheme specified !!");
			}

			String queryStr = CALCULATE_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL;

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				queryStr += " AND refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo";
			}


			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr,Object[].class);
			
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			String commRateCardType = ISubType.CREDIT_CARD.getFriendlyName();
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, commRateCardType);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_CAT, Arrays.asList(cardType.getCardPrefix()));					
			
			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
				refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);

					for(int j=0; j< tmp.length; j++){
					
						if(tmp[j]==null){
							if(j==1 || j==2){
								tmp[j]= 0L;
							}else if(j==3){
								tmp[j]= 0.0;
							}
						}
 
					}
										
					if(tmp.length>3){
						tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
					}
					
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBCMPCreditCardRefundCommissionCharge", e1);
			throw e1;
		}

		return result;
	}
	
	private List<Object[]> calculateBCFPSRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ISupportedCardType cardType) throws Exception {
		List <Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE){
				throw new IllegalArgumentException("Invalid BOC FPS refund commission charge scheme specified !!");
			}

			String queryStr = CALCULATE_COMMISSION_CHARGE_BCFP_PERC_RATE_JPQL;

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				queryStr += " AND refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo";
			}

			queryStr += " GROUP BY refundLog.fiCode,refundLog.merchantId";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr,Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
//			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, cardType.getFriendlyName());
			//query.setParameter(SELECT_JPQL_PARAMETER_BIN_PREFIX, Arrays.asList(cardType.getCardPrefix()));

			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBOCFPSRefundCommissionCharge", e1);
			throw e1;
		}

		return result;
	}
	
	private List<Object[]> calculateBCSPRefundCommissionCharge(Criteria criteria, String paymentMtdCode,char commChargeScheme,
			ILdwSubType digitalWalletType) throws Exception
	{
		List <Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE){
				throw new IllegalArgumentException("Invalid BCSP LDW refund commission charge scheme specified !!");
			}

			String queryStr = CALCULATE_COMMISSION_CHARGE_BCSP_PERC_RATE_JPQL;

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				queryStr += " AND refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo ";
			}

			queryStr += " GROUP BY refundLog.fiCode,refundLog.merchantId ";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr,Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, digitalWalletType.getValue());
			query.setParameter(SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE, digitalWalletType.getValue());
			

			Calendar refundAckDateFrom = Calendar.getInstance();
			Calendar refundAckDateTo = Calendar.getInstance();

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
                refundAckDateFrom.setTime(shortDateParser.parse(criteria.getRefundAckDateFrom()));
                refundAckDateTo.setTime(shortDateParser.parse(criteria.getRefundAckDateTo()));
				refundAckDateTo.add(Calendar.DATE, 1);

				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, refundAckDateFrom.getTime(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, refundAckDateTo.getTime(), TIMESTAMP);
			}

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBCSPRefundCommissionCharge", e1);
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
  private final static char PERC_RATE = 'P';

	private final static String SELECT_REFUND_BOCI_TXN_JPQL = "SELECT refundLog, fidrBoci.cardCat, fidrBoci.bin "//
			+ "FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, "//
			+ "     hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBoci fidrBoci "//
			+ "WHERE refundLog.fiLinkKey = fidrBoci.fiLinkKey "//
			+ " AND refundLog.fiCode = fidrBoci.fiCode"//
			+ " AND refundLog.paymentMtdCode = fidrBoci.paymentMtdCode"//
			+ " AND refundLog.merchantId = fidrBoci.merchantId"//
			+ " AND refundLog.fiCode = :fiCode"//
			+ " AND refundLog.paymentMtdCode = :paymentMtdCode"//
			+ " AND refundLog.refundStatus = 'Y'"//
			+ " AND SUBSTRING(fidrBoci.bin, 1, 1) in (:binPrefix)"//
			+ " AND";

	private final static String SELECT_REFUND_BCMP_TXN_JPQL = """
            SELECT refundLog, fidrBcmp.cardCat, fidrBcmp.bin \
            FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
                 hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcmp fidrBcmp \
            WHERE refundLog.fiLinkKey = fidrBcmp.fiLinkKey \
             AND refundLog.fiCode = fidrBcmp.fiCode \
             AND refundLog.paymentMtdCode = fidrBcmp.paymentMtdCode\
             AND refundLog.merchantId = fidrBcmp.merchantId \
             AND refundLog.fiCode = :fiCode \
             AND refundLog.paymentMtdCode = :paymentMtdCode \
             AND refundLog.refundStatus = 'Y' \
             AND fidrBcmp.cardCat in (:cardCat) \
             AND\
            """;

  private final static String SELECT_COMMISSION_CHARGE_SCHEME_JPQL = "SELECT DISTINCT payMtd "//
  		+ "FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchant merchant, "//
  		+ "     hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd "//
  		+ "WHERE payMtd.fiCode = merchant.fiCode "//
  		+ " AND payMtd.paymentMtdCode = merchant.paymentMtdCode"//
  		+ " AND merchant.merchantId = :merchantId"//
  		+ " AND payMtd.fiCode = :fiCode";

	private final static String SELECT_REFUND_BCFP_TXN_JPQL = "SELECT refundLog,'','' "//
			+ "FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, "//
			+ "     hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcfp fidrBcfp "//
			+ "WHERE refundLog.fiLinkKey = fidrBcfp.fiLinkKey "//
			+ " AND refundLog.fiCode = fidrBcfp.fiCode "//
			+ " AND refundLog.paymentMtdCode = fidrBcfp.paymentMtdCode"//
			+ " AND refundLog.merchantId = fidrBcfp.merchantId "//
			+ " AND refundLog.fiCode = :fiCode "//
			+ " AND refundLog.paymentMtdCode = :paymentMtdCode "//
			+ " AND refundLog.refundStatus = 'Y' "//
			+ " AND";
	
	private final static String SELECT_REFUND_BCSP_TXN_JPQL = """
            SELECT refundLog,'','' \
            FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
               hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp fidrBcsp \
            WHERE refundLog.fiLinkKey = fidrBcsp.fiLinkKey \
             AND refundLog.fiCode = fidrBcsp.fiCode \
             AND refundLog.paymentMtdCode = fidrBcsp.paymentMtdCode\
             AND refundLog.merchantId = fidrBcsp.merchantId \
             AND refundLog.fiCode = :fiCode \
             AND refundLog.paymentMtdCode = :paymentMtdCode \
             AND refundLog.refundStatus = 'Y' \
             AND upper(fidrBcsp.ldwOperatorCode) = upper(:ldwOperCode) \
             AND fidrBcsp.ldwTransationType = 'C' \
             AND\
            """;
  /**
   *  Commission charge calculation query for Credit Card (BOCI)
   */
  private final static String CALCULATE_COMMISSION_CHARGE_BOCI_CREDIT_CARD_PERC_RATE_JPQL =
    """
    SELECT COUNT(refundLog.fiLinkKey), CAST(SUM(refundLog.paymentAmt) AS long), CAST(SUM(refundLog.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBoci fidrBoci, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
    refundLog.fiLinkKey = fidrBoci.fiLinkKey AND \
    refundLog.fiCode = fidrBoci.fiCode AND \
    refundLog.paymentMtdCode = fidrBoci.paymentMtdCode AND \
    refundLog.merchantId = fidrBoci.merchantId AND \
    refundLog.fiCode = payMtd.fiCode AND \
    refundLog.paymentMtdCode = payMtd.paymentMtdCode AND \
    refundLog.refundStatus = 'Y' AND \
    refundLog.merchantId = :merchantId AND \
    refundLog.fiCode = :fiCode AND \
    refundLog.paymentMtdCode = :paymentMtdCode AND \
    SUBSTRING(fidrBoci.bin, 1, 1) in (:binPrefix) AND \
    commRate.paymentMtdCode = refundLog.paymentMtdCode AND \
    commRate.fiCode = refundLog.fiCode AND \
    upper(commRate.cardType) = upper(:cardType) AND \
    commRate.effStartDt <= refundLog.settlementDate AND \
    commRate.effEndDt >= refundLog.settlementDate\
    """;
  /**
   *  Commission charge calculation query for Credit Card (BCMP)
   */
  private final static String CALCULATE_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL =
    """
    SELECT COUNT(refundLog.fiLinkKey), CAST(SUM(refundLog.paymentAmt) AS long), CAST(SUM(refundLog.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcmp fidrBcmp, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
    refundLog.fiLinkKey = fidrBcmp.fiLinkKey AND \
    refundLog.fiCode = fidrBcmp.fiCode AND \
    refundLog.paymentMtdCode = fidrBcmp.paymentMtdCode AND \
    refundLog.merchantId = fidrBcmp.merchantId AND \
    refundLog.fiCode = payMtd.fiCode AND \
    refundLog.paymentMtdCode = payMtd.paymentMtdCode AND \
    refundLog.refundStatus = 'Y' AND \
    refundLog.merchantId = :merchantId AND \
    refundLog.fiCode = :fiCode AND \
    refundLog.paymentMtdCode = :paymentMtdCode AND \
    fidrBcmp.cardCat in (:cardCat) AND \
    commRate.paymentMtdCode = refundLog.paymentMtdCode AND \
    commRate.fiCode = refundLog.fiCode AND \
    upper(commRate.cardType) = upper(:cardType) AND \
    commRate.effStartDt <= refundLog.settlementDate AND \
    commRate.effEndDt >= refundLog.settlementDate\
    """;
  
  
  /**
   *  Commission charge calculation query for BOCHK FPS (BCFP)
   */
  private final static String CALCULATE_COMMISSION_CHARGE_BCFP_PERC_RATE_JPQL =
    """
    SELECT COUNT(refundLog.fiLinkKey), CAST(SUM(refundLog.paymentAmt) AS long), CAST(SUM(refundLog.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcfp fidrBcfp, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
    refundLog.fiLinkKey = fidrBcfp.fiLinkKey AND \
    refundLog.fiCode = fidrBcfp.fiCode AND \
    refundLog.paymentMtdCode = fidrBcfp.paymentMtdCode AND \
    refundLog.merchantId = fidrBcfp.merchantId AND \
    refundLog.fiCode = payMtd.fiCode AND \
    refundLog.paymentMtdCode = payMtd.paymentMtdCode AND \
    refundLog.refundStatus = 'Y' AND \
    refundLog.merchantId = :merchantId AND \
    refundLog.fiCode = :fiCode AND \
    refundLog.paymentMtdCode = :paymentMtdCode AND \
    commRate.paymentMtdCode = refundLog.paymentMtdCode AND \
    commRate.fiCode = refundLog.fiCode AND \
    commRate.effStartDt <= refundLog.settlementDate AND \
    commRate.effEndDt >= refundLog.settlementDate\
    """;
  
  /**
   *  Commission charge calculation query for BCSP LDW
   */
  private final static String CALCULATE_COMMISSION_CHARGE_BCSP_PERC_RATE_JPQL =
    """
    SELECT COUNT(refundLog.fiLinkKey), CAST(SUM(refundLog.paymentAmt) AS long), CAST(SUM(refundLog.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp fidrBcsp, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
    refundLog.fiLinkKey = fidrBcsp.fiLinkKey AND \
    refundLog.fiCode = fidrBcsp.fiCode AND \
    refundLog.paymentMtdCode = fidrBcsp.paymentMtdCode AND \
    refundLog.merchantId = fidrBcsp.merchantId AND \
    refundLog.fiCode = payMtd.fiCode AND \
    refundLog.paymentMtdCode = payMtd.paymentMtdCode AND \
    refundLog.refundStatus = 'Y' AND \
    refundLog.merchantId = :merchantId AND \
    refundLog.fiCode = :fiCode AND \
    refundLog.paymentMtdCode = :paymentMtdCode AND \
     upper(fidrBcsp.ldwOperatorCode) = upper(:ldwOperCode) and \
     fidrBcsp.ldwTransationType = 'C' and \
    commRate.paymentMtdCode = refundLog.paymentMtdCode AND \
    commRate.fiCode = refundLog.fiCode AND \
    upper(commRate.cardType) = upper(:cardType) AND \
    commRate.effStartDt <= refundLog.settlementDate AND \
    commRate.effEndDt >= refundLog.settlementDate\
    """;
  
  private final static String SELECT_PR_PAYMENT_MTD_NANE_BY_CARD_TYPE_JPQL = "SELECT DISTINCT prCommRate.paymentMtdName FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate prCommRate WHERE prCommRate.fiCode = :fiCode AND prCommRate.paymentMtdCode = :paymentMtdCode AND upper(prCommRate.cardType) = upper( :cardType)";

  private final static String SELECT_JPQL_PARAMETER_FI_CODE                   = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID               = "merchantId";
  private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM      = "refundAckDateFrom";
  private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO        = "refundAckDateTo";
  private final static String SELECT_JPQL_PARAMETER_CARD_TYPE                 = "cardType";
  private final static String SELECT_JPQL_PARAMETER_BIN_PREFIX                = "binPrefix";
  private final static String SELECT_JPQL_PARAMETER_CARD_CAT                   = "cardCat";
  private final static String SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE        = "ldwOperCode";
  
  private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
  //private constant(s) -- END
}
