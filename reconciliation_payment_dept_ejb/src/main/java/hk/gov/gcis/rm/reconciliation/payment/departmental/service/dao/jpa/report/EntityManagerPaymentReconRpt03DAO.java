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
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt03DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
 

/**
 * Implementation of rpt03 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.13  2022/05/23 17:08:16  Alvis ching
 * add bcsp ldw commission calculation logic
 * 
 * Revision 1.12  2022/01/24 17:08:16  Alvis ching
 * add boc fps commission calculation logic
 *
 * Revision 1.11  2017/10/26 07:08:16  marcus
 * Replace IReportConstants.CREDIT_CARD_COMM_RATE_TYPE with ISubType.CREDIT_CARD.getFriendlyName()
 *
 * Revision 1.10  2017/10/26 04:47:36  marcus
 * merge IBCMPCardType and IBOCICardType to SupportedCardType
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
 * Revision 1.3  2014/04/08 10:31:22  lawman
 * *** empty log message ***
 *
 * Revision 1.2  2014/04/03 09:59:12  lawman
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
public class EntityManagerPaymentReconRpt03DAO extends DAOBase implements IPaymentReconRpt03DAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
	/**
	 * Get commission charge scheme based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the commission charge scheme
   *
	 * @return List of commission charge scheme satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPayMtd> getCommissionChargeScheme(Criteria criteria) throws Exception {

		List<PrPayMtd> result = null;

		try	{
			TypedQuery<PrPayMtd> query = m_entityManager.createQuery(SELECT_COMMISSION_CHARGE_SCHEME_JPQL, PrPayMtd.class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getCommissionChargeScheme", e1);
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
	public List<String> getPrPaymentMtdNameByCardType(String fiCode, String paymentMtdCode, ISupportedCardType cardType) throws Exception {

		List<String> result = null;

		try	{
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_PR_PAYMENT_MTD_NANE_BY_CARD_TYPE_JPQL, String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, cardType.getFriendlyName() );
			result = query.getResultList();
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in getPrPaymentMtdNameByCardType", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Calculate the commission charge based on the criteria.
	 *
	 * @param criteria Criteria to calculate the commission charge
	 * @param paymentMtdCode Payment method code
	 * @param commChargeScheme Commission charge scheme
	 * @param cardType Card type
   *
	 * @return List of record count, total payment amount and total commission charge satisfying the criteria is returned.
   *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> calculateCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme, ISupportedCardType cardType) throws Exception {
		String fiCode = criteria.getFiCode();
		if (IFiCodes.PPSB.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_01.equalsIgnoreCase(paymentMtdCode)){
			//PPS
			return calculatePPSCommissionCharge(criteria, paymentMtdCode, commChargeScheme);
		}else if (IFiCodes.BOCI.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode)){
			//BOCI Credit Card
			return calculateBOCICreditCardCommissionCharge(criteria, paymentMtdCode, commChargeScheme, cardType);
		} else if (IFiCodes.BCMP.equals(fiCode) && 
				(IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode) || IPaymentMethodCodes.METHOD_CODE_03.equalsIgnoreCase(paymentMtdCode)) ) {
			//BCMP Credit Card
			return calculateBCMPCreditCardCommissionCharge(criteria, paymentMtdCode, commChargeScheme, cardType);
		}else if (IFiCodes.BCFP.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_04.equalsIgnoreCase(paymentMtdCode))
		{	//BCFP FPS	
			return calculateBCFPTotalCommissionCharge(criteria, paymentMtdCode, commChargeScheme);
		}	

		throw new IllegalArgumentException ("Invalid payment method code specified !!");
	}
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected data member(s) -- BEGIN
  //protected data member(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
	private List<Object[]> calculatePPSCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme) throws Exception {
		List<Object[]> result = null;
		try
		{
			if (commChargeScheme != FLAT_RATE) throw new IllegalArgumentException ("Invalid PPS commission charge scheme specified !!");

			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_COMMISSION_CHARGE_PPS_FLAT_RATE_JPQL,Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			Calendar fiBusDayFromCal = Calendar.getInstance();
			fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_FI_TRAN_DT_FROM, fiBusDayFromCal.getTime(), TIMESTAMP);

			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_TRAN_DT_TO, fiBusDayToCal.getTime(), TIMESTAMP);

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in calculatePPSCommissionCharge", e1);
			throw e1;
		}

		return result;
	}

	private List<Object[]> calculateBOCICreditCardCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme, ISupportedCardType cardType) throws Exception {
		List<Object[]> result = null;
		try	{
			if (commChargeScheme != PERC_RATE) throw new IllegalArgumentException ("Invalid Credit Card commission charge scheme specified !!");
			logInfo("In calculateBOCICreditCardCommissionCharge: cardType= " + cardType.getFriendlyName());
			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_COMMISSION_CHARGE_BOCI_CREDIT_CARD_PERC_RATE_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, cardType.getFriendlyName());
			List<String> binPrefix = null;
			if (ISupportedCardType.VISA==cardType){
				binPrefix = Arrays.asList(ISupportedCardType.VISA.getCardPrefix());
			}else if (ISupportedCardType.MASTERCARD==cardType){
				binPrefix = Arrays.asList(ISupportedCardType.MASTERCARD.getCardPrefix());
			}
			query.setParameter(SELECT_JPQL_PARAMETER_BIN_PREFIX, binPrefix);
 
			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM, fiBusDayFromCal.getTime(), TIMESTAMP);

			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_TO, fiBusDayToCal.getTime(), TIMESTAMP);

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBOCICreditCardCommissionCharge", e1);
			throw e1;
		}

		return result;
	}
	
	private List<Object[]> calculateBCMPCreditCardCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ISupportedCardType cardType) throws Exception {
		List<Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE)
				throw new IllegalArgumentException("Invalid Credit Card commission charge scheme specified !!");
			logInfo("In calculateBCMPCreditCardCommissionCharge: cardType= " + cardType.getFriendlyName());
			TypedQuery<Object[]> query = m_entityManager
					.createQuery(CALCULATE_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, ISubType.CREDIT_CARD.getFriendlyName() );
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_CAT, Arrays.asList(cardType.getCardPrefix()) );			
		
			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM, fiBusDayFromCal.getTime(), TIMESTAMP);

			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_TO, fiBusDayToCal.getTime(), TIMESTAMP);

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBCMPCreditCardCommissionCharge", e1);
			throw e1;
		}

		return result;
	}

	@Override
	public List<Object[]> calculateTotalCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme)
			throws Exception {
		String fiCode = criteria.getFiCode();
  
		//BCMP Credit Card	
        if (IFiCodes.BCMP.equals(fiCode) && 
					(IPaymentMethodCodes.METHOD_CODE_02.equalsIgnoreCase(paymentMtdCode) || IPaymentMethodCodes.METHOD_CODE_03.equalsIgnoreCase(paymentMtdCode)) ) {
			return calculateBCMPTotalCommissionCharge(criteria, paymentMtdCode, commChargeScheme);	
		}
		
		throw new IllegalArgumentException ("Invalid payment method code specified !!");
	}

 
	private List<Object[]> calculateBCMPTotalCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme) throws Exception {		
		List<Object[]> result = null;		
		try
		{
			if (commChargeScheme != PERC_RATE) {
				throw new IllegalArgumentException ("Invalid Credit Card commission charge scheme specified !!");
			}
			logInfo("In calculateBCMPTotalCommissionCharge: paymentMtdCode= " + paymentMtdCode);
			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_TOTAL_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL, Object[].class);
			
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, ISubType.CREDIT_CARD.getFriendlyName());

			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM, fiBusDayFromCal.getTime() , TIMESTAMP);
			
			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_TO,  fiBusDayToCal.getTime(), TIMESTAMP);
			

			result = query.getResultList();
		}
		catch (RuntimeException e1)
		{
			logError("Hibernate exception raised in calculateBCMPTotalCommissionCharge", e1);
			throw e1;
		} 
		return result;
	}		
 
	
	private List<Object[]> calculateBCFPTotalCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme) throws Exception {		
		List<Object[]> result = null;		
		try
		{
			if (commChargeScheme != PERC_RATE) {
				throw new IllegalArgumentException ("Invalid BCFP commission charge scheme specified !!");
			}
			logInfo("In calculateBCFPTotalCommissionCharge: paymentMtdCode= " + paymentMtdCode);
			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_COMMISSION_CHARGE_BOC_FPS_PERC_RATE_JPQL, Object[].class);
			
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_FI_TRAN_DT_FROM, fiBusDayFromCal.getTime(), TIMESTAMP);

			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_TRAN_DT_TO, fiBusDayToCal.getTime(), TIMESTAMP);

			result = query.getResultList();
		}
		catch (RuntimeException e1)
		{
			logError("Hibernate exception raised in calculateBCFPTotalCommissionCharge", e1);
			throw e1;
		} 
		return result;
	}		
 
	
	@Override
	public List<Object[]> ccalculateBCSPLdwCommissionChargeByType(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ILdwSubType supportedDigitalWallet)
			throws Exception {
		String fiCode = criteria.getFiCode();
  
		//BCMP Credit Card	
        if (IFiCodes.BCSP.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_05.equalsIgnoreCase(paymentMtdCode)) {
			return calculateBCSPLDWCommissionChargeByType(criteria, paymentMtdCode, commChargeScheme,supportedDigitalWallet);	
		}
		
		throw new IllegalArgumentException ("Invalid payment method code specified !!");
	}
	
	
	private List<Object[]> calculateBCSPLDWCommissionChargeByType(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ILdwSubType supportedDigitalWallet) throws Exception {
		List<Object[]> result = null;
		try {
			if (commChargeScheme != PERC_RATE)
				throw new IllegalArgumentException("Invalid Credit Card commission charge scheme specified !!");
			logInfo("In calculateBCSPLDWCommissionChargeByType: cardType= " + supportedDigitalWallet.getValue());
			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_COMMISSION_CHARGE_BCSP_LDW_PERC_RATE_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, supportedDigitalWallet.getValue() );
//			
//			List<String> ldwOperCodes = null;
//			ldwOperCodes = Arrays.asList(ILdwSubType.ALIPAY.getValue());
//			ldwOperCodes = Arrays.asList(ILdwSubType.WECHATPAY.getValue());
//			ldwOperCodes = Arrays.asList(ILdwSubType.UNIONPAY.getValue());
			query.setParameter(SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE, supportedDigitalWallet.getValue());
			
			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM, fiBusDayFromCal.getTime(), TIMESTAMP);

			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_TO, fiBusDayToCal.getTime(), TIMESTAMP);

			result = query.getResultList();

			if (result != null) {
				for (int i = 0; i < result.size(); i++) {
					Object[] tmp = result.get(i);
					tmp[2] = Math.round(((Long) tmp[2]) * ((Number) tmp[3]).doubleValue());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in calculateBCSPLDWCommissionChargeByType", e1);
			throw e1;
		}

		return result;
	}
	
	
	@Override
	public List<Object[]> calculateBCSPLdwTotalCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme)throws Exception {
		String fiCode = criteria.getFiCode();
  
		//BCSP
        if (IFiCodes.BCSP.equals(fiCode) && IPaymentMethodCodes.METHOD_CODE_05.equalsIgnoreCase(paymentMtdCode)) {
			return calculateBCSPTotalCommissionCharge(criteria, paymentMtdCode, commChargeScheme);	
		}
		
		throw new IllegalArgumentException ("Invalid payment method code specified !!");
	}
	
	private List<Object[]> calculateBCSPTotalCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme) throws Exception {		
		List<Object[]> result = null;		
		try
		{
			if (commChargeScheme != PERC_RATE) {
				throw new IllegalArgumentException ("Invalid Credit Card commission charge scheme specified !!");
			}
			logInfo("In calculateBCSPTotalCommissionCharge: paymentMtdCode= " + paymentMtdCode);
			TypedQuery<Object[]> query = m_entityManager.createQuery(CALCULATE_TOTAL_COMMISSION_CHARGE_BCSP_LDW_RATE_JPQL, Object[].class);
			
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			
			List<String> ldwOperCodes = null;
			ldwOperCodes = Arrays.asList(ILdwSubType.ALIPAY.getValue(),
										 ILdwSubType.WECHATPAY.getValue(),
										 ILdwSubType.UNIONPAY.getValue());
			query.setParameter(SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE, ldwOperCodes);
			
			List<String> ldwPayType = null;
			ldwPayType = Arrays.asList(ILdwSubType.ALIPAY.getValue(),
			                           ILdwSubType.WECHATPAY.getValue(),
			                           ILdwSubType.UNIONPAY.getValue());
			query.setParameter(SELECT_JPQL_PARAMETER_CARD_TYPE, ldwPayType);

			
			Calendar fiBusDayFromCal = Calendar.getInstance();
            fiBusDayFromCal.setTime(shortDateParser.parse(criteria.getFiBusDayFrom()));
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM, fiBusDayFromCal.getTime() , TIMESTAMP);
			
			Calendar fiBusDayToCal = Calendar.getInstance();
            fiBusDayToCal.setTime(shortDateParser.parse(criteria.getFiBusDayTo()));
			fiBusDayToCal.add(Calendar.DATE, 1);
			query.setParameter(SELECT_JPQL_PARAMETER_SETTLE_DATE_TO, fiBusDayToCal.getTime(), TIMESTAMP);
			

			result = query.getResultList();
		}
		catch (RuntimeException e1)
		{
			logError("Hibernate exception raised in calculateBCSPTotalCommissionCharge", e1);
			throw e1;
		} 
		return result;
	}		
	
	
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;

  private final DateFormat shortDateParser = new SimpleDateFormat(SHORT_DATE_FORMAT);
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private final static char FLAT_RATE = 'F';
  private final static char PERC_RATE = 'P';

  private final static String SELECT_COMMISSION_CHARGE_SCHEME_JPQL = "SELECT DISTINCT payMtd FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchant merchant, hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd WHERE payMtd.fiCode = merchant.fiCode AND payMtd.paymentMtdCode = merchant.paymentMtdCode AND merchant.merchantId = :merchantId AND payMtd.fiCode = :fiCode";

  /**
   *  Commission charge calculation query for PPS
   */
  private final static String CALCULATE_COMMISSION_CHARGE_PPS_FLAT_RATE_JPQL =
    """
    SELECT COUNT(unreconFiRec.fiLinkKey), CAST(SUM(unreconFiRec.paymentAmt) AS long), 100 * COUNT(unreconFiRec.fiLinkKey), payMtd.commRate1 FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd WHERE \
    unreconFiRec.fiCode = payMtd.fiCode AND \
    unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode AND \
    unreconFiRec.commissionFlag = 'Y' AND \
    unreconFiRec.merchantId = :merchantId AND \
    unreconFiRec.fiCode = :fiCode AND \
    unreconFiRec.paymentMtdCode = :paymentMtdCode AND \
    unreconFiRec.fiTranDt >= :fiTranDtFrom AND \
    unreconFiRec.fiTranDt < :fiTranDtTo GROUP BY payMtd.commRate1\
    """;

  /**
   *  Commission charge calculation query for Credit Card (BOC)
   */

  private final static String CALCULATE_COMMISSION_CHARGE_BOCI_CREDIT_CARD_PERC_RATE_JPQL =
    //Grouped by VISA and MasterCard only
    """
    SELECT COUNT(unreconFiRec.fiLinkKey), CAST(SUM(unreconFiRec.paymentAmt) AS long), CAST(SUM(unreconFiRec.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBoci fidrBoci, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
    hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
    unreconFiRec.fiLinkKey = fidrBoci.fiLinkKey AND \
    unreconFiRec.fiCode = fidrBoci.fiCode AND \
    unreconFiRec.paymentMtdCode = fidrBoci.paymentMtdCode AND \
    unreconFiRec.merchantId = fidrBoci.merchantId AND \
    unreconFiRec.fiCode = payMtd.fiCode AND \
    unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode AND \
    unreconFiRec.commissionFlag = 'Y' AND \
    unreconFiRec.merchantId = :merchantId AND \
    unreconFiRec.fiCode = :fiCode AND \
    unreconFiRec.paymentMtdCode = :paymentMtdCode AND \
    unreconFiRec.settlementDate >= :settleDateFrom AND \
    unreconFiRec.settlementDate < :settleDateTo AND \
    SUBSTRING(fidrBoci.bin, 1, 1) in (:binPrefix) AND \
    commRate.paymentMtdCode = unreconFiRec.paymentMtdCode AND \
    commRate.fiCode = unreconFiRec.fiCode AND \
    upper(commRate.cardType) = upper(:cardType) AND \
    commRate.effStartDt <= unreconFiRec.settlementDate AND \
    commRate.effEndDt >= unreconFiRec.settlementDate \
    GROUP BY SUBSTRING(fidrBoci.bin, 1, 1) \
    """;

  private final static String CALCULATE_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL =
		    //Grouped by VISA and MasterCard only
		    """
            SELECT COUNT(unreconFiRec.fiLinkKey), CAST(SUM(unreconFiRec.paymentAmt) AS long), CAST(SUM(unreconFiRec.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
            hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
            hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcmp fidrBcmp, \
            hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
            hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
            unreconFiRec.fiLinkKey = fidrBcmp.fiLinkKey AND \
            unreconFiRec.fiCode = fidrBcmp.fiCode AND \
            unreconFiRec.paymentMtdCode = fidrBcmp.paymentMtdCode AND \
            unreconFiRec.merchantId = fidrBcmp.merchantId AND \
            unreconFiRec.fiCode = payMtd.fiCode AND \
            unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode AND \
            unreconFiRec.commissionFlag = 'Y' AND \
            unreconFiRec.merchantId = :merchantId AND \
            unreconFiRec.fiCode = :fiCode AND \
            unreconFiRec.paymentMtdCode = :paymentMtdCode AND \
            unreconFiRec.settlementDate >= :settleDateFrom AND \
            unreconFiRec.settlementDate < :settleDateTo AND \
            fidrBcmp.cardCat in (:cardCat) and \
            commRate.paymentMtdCode = unreconFiRec.paymentMtdCode AND \
            commRate.fiCode = unreconFiRec.fiCode AND \
            upper(commRate.cardType) = upper(:cardType) AND \
            commRate.effStartDt <= unreconFiRec.settlementDate AND \
            commRate.effEndDt >= unreconFiRec.settlementDate \
             group by fidrBcmp.cardCat \
            """;	
  
  
	/**
	 *	Total Commission charge calculation query for Credit Card (BCMP)
	 */

	private final static String CALCULATE_TOTAL_COMMISSION_CHARGE_BCMP_CREDIT_CARD_PERC_RATE_JPQL = 
		"""
         select count(unreconFiRec.fiLinkKey), cast(sum(unreconFiRec.paymentAmt) as long), sum(unreconFiRec.paymentAmt * commRate.commRate1) from \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcmp fidrBcmp, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate where \
         unreconFiRec.fiLinkKey = fidrBcmp.fiLinkKey and \
         unreconFiRec.fiCode = fidrBcmp.fiCode and \
         unreconFiRec.paymentMtdCode = fidrBcmp.paymentMtdCode and \
         unreconFiRec.merchantId = fidrBcmp.merchantId and \
         unreconFiRec.fiCode = payMtd.fiCode and \
         unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode and \
         unreconFiRec.commissionFlag = 'Y' and \
         unreconFiRec.merchantId = :merchantId and \
         unreconFiRec.fiCode = :fiCode and \
         unreconFiRec.paymentMtdCode = :paymentMtdCode and \
         unreconFiRec.settlementDate >= :settleDateFrom and \
         unreconFiRec.settlementDate < :settleDateTo and \
         commRate.paymentMtdCode = unreconFiRec.paymentMtdCode and \
         commRate.fiCode = unreconFiRec.fiCode and \
         upper(commRate.cardType) = upper(:cardType) and \
         commRate.effStartDt <= unreconFiRec.settlementDate and \
         commRate.effEndDt >= unreconFiRec.settlementDate \
        """;		
	
	
	 /**
	   *  Commission charge calculation query for FPS (BOC)
	   */

	  private final static String CALCULATE_COMMISSION_CHARGE_BOC_FPS_PERC_RATE_JPQL =
	    """
        SELECT COUNT(unreconFiRec.fiLinkKey), CAST(SUM(unreconFiRec.paymentAmt) AS long), sum(unreconFiRec.paymentAmt * commRate.commRate1) FROM \
        hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
        hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcfp fidrBcfp, \
        hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
        hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
        unreconFiRec.fiLinkKey = fidrBcfp.fiLinkKey AND \
        unreconFiRec.fiCode = fidrBcfp.fiCode AND \
        unreconFiRec.paymentMtdCode = fidrBcfp.paymentMtdCode AND \
        unreconFiRec.merchantId = fidrBcfp.merchantId AND \
        unreconFiRec.fiCode = payMtd.fiCode AND \
        unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode AND \
        unreconFiRec.commissionFlag = 'Y' AND \
        unreconFiRec.merchantId = :merchantId AND \
        unreconFiRec.fiCode = :fiCode AND \
        unreconFiRec.paymentMtdCode = :paymentMtdCode AND \
        unreconFiRec.fiTranDt >= :fiTranDtFrom AND \
        unreconFiRec.fiTranDt < :fiTranDtTo AND \
        commRate.paymentMtdCode = unreconFiRec.paymentMtdCode AND \
        commRate.fiCode = unreconFiRec.fiCode AND \
        commRate.effStartDt <= unreconFiRec.fiTranDt AND \
        commRate.effEndDt >= unreconFiRec.fiTranDt \
        GROUP BY unreconFiRec.fiCode, unreconFiRec.paymentMtdCode \
        """;
	  
	  
	  /**
		* Commission charge calculation query for LDW (BCSP) by type
		*/
	  private final static String CALCULATE_COMMISSION_CHARGE_BCSP_LDW_PERC_RATE_JPQL =
	   
	    """
       SELECT COUNT(unreconFiRec.fiLinkKey), CAST(SUM(unreconFiRec.paymentAmt) AS long), CAST(SUM(unreconFiRec.paymentAmt) AS long), AVG(commRate.commRate1) FROM \
       hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
       hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp fidrBcsp, \
       hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
       hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate WHERE \
       unreconFiRec.fiLinkKey = fidrBcsp.fiLinkKey AND \
       unreconFiRec.fiCode = fidrBcsp.fiCode AND \
       unreconFiRec.paymentMtdCode = fidrBcsp.paymentMtdCode AND \
       unreconFiRec.merchantId = fidrBcsp.merchantId AND \
       unreconFiRec.fiCode = payMtd.fiCode AND \
       unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode AND \
       unreconFiRec.commissionFlag = 'Y' AND \
       unreconFiRec.merchantId = :merchantId AND \
       unreconFiRec.fiCode = :fiCode AND \
       unreconFiRec.paymentMtdCode = :paymentMtdCode AND \
       unreconFiRec.settlementDate >= :settleDateFrom AND \
       unreconFiRec.settlementDate < :settleDateTo AND \
        upper(fidrBcsp.ldwOperatorCode) = upper(:ldwOperCode) and \
        fidrBcsp.ldwTransationType = 'C' and \
       commRate.paymentMtdCode = unreconFiRec.paymentMtdCode AND \
       commRate.fiCode = unreconFiRec.fiCode AND \
       upper(commRate.cardType) = upper(:cardType) AND \
       commRate.effStartDt <= unreconFiRec.settlementDate AND \
       commRate.effEndDt >= unreconFiRec.settlementDate \
        group by fidrBcsp.ldwOperatorCode \
       """;	
	  
	  
	  /**
		*	Total Commission charge calculation query for LDW (BCSP)
		*/

		private final static String CALCULATE_TOTAL_COMMISSION_CHARGE_BCSP_LDW_RATE_JPQL = 
		"""
         select count(unreconFiRec.fiLinkKey), cast(sum(unreconFiRec.paymentAmt) as long), sum(unreconFiRec.paymentAmt * commRate.commRate1) from \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp fidrBcsp, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd, \
         hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate commRate where \
         unreconFiRec.fiLinkKey = fidrBcsp.fiLinkKey and \
         unreconFiRec.fiCode = fidrBcsp.fiCode and \
         unreconFiRec.paymentMtdCode = fidrBcsp.paymentMtdCode and \
         unreconFiRec.merchantId = fidrBcsp.merchantId and \
         unreconFiRec.fiCode = payMtd.fiCode and \
         unreconFiRec.paymentMtdCode = payMtd.paymentMtdCode and \
         unreconFiRec.commissionFlag = 'Y' and \
         unreconFiRec.merchantId = :merchantId and \
         unreconFiRec.fiCode = :fiCode and \
         unreconFiRec.paymentMtdCode = :paymentMtdCode and \
         unreconFiRec.settlementDate >= :settleDateFrom and \
         unreconFiRec.settlementDate < :settleDateTo and \
         upper(fidrBcsp.ldwOperatorCode) in (:ldwOperCode) and \
         fidrBcsp.ldwTransationType = 'C' and \
         commRate.paymentMtdCode = unreconFiRec.paymentMtdCode and \
         commRate.fiCode = unreconFiRec.fiCode and \
         upper(commRate.cardType) in (:cardType) and \
         commRate.effStartDt <= unreconFiRec.settlementDate and \
         commRate.effEndDt >= unreconFiRec.settlementDate \
        """;		
		
				 
				 
  private final static String SELECT_PR_PAYMENT_MTD_NANE_BY_CARD_TYPE_JPQL = "SELECT DISTINCT prCommRate.paymentMtdName FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate prCommRate WHERE prCommRate.fiCode = :fiCode AND prCommRate.paymentMtdCode = :paymentMtdCode AND upper(prCommRate.cardType) = upper(:cardType)";

  private final static String SELECT_JPQL_PARAMETER_FI_CODE                  = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE         = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID              = "merchantId";
  private final static String SELECT_JPQL_PARAMETER_SETTLE_DATE_FROM         = "settleDateFrom";
  private final static String SELECT_JPQL_PARAMETER_SETTLE_DATE_TO           = "settleDateTo";
  private final static String SELECT_JPQL_PARAMETER_FI_TRAN_DT_FROM          = "fiTranDtFrom";
  private final static String SELECT_JPQL_PARAMETER_FI_TRAN_DT_TO            = "fiTranDtTo";
  private final static String SELECT_JPQL_PARAMETER_CARD_TYPE                = "cardType";
  private final static String SELECT_JPQL_PARAMETER_BIN_PREFIX               = "binPrefix";
  private final static String SELECT_JPQL_PARAMETER_CARD_CAT                 = "cardCat";	
  private final static String SELECT_JPQL_PARAMETER_LDW_OPERATOR_CODE        = "ldwOperCode";
  
  
  private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
  //private constant(s) -- END
}
