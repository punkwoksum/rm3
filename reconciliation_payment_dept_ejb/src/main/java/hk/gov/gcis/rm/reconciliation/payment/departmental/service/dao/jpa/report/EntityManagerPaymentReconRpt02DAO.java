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
import java.util.Date;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.jpa.EntityManagerPaymentReconCommonDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt02DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconStatus;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of rpt02 data access object.<br/>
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
public class EntityManagerPaymentReconRpt02DAO extends EntityManagerPaymentReconCommonDAO implements IPaymentReconRpt02DAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	/**
	 * Get reconciled payment record count and total payment amount which are before departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 *
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			//Retrieve departmental business cutoff which is by application, but not merchant ID
			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFiCode(), criteria.getMerchantID());

			if (applicationList != null) {
				for (int i = 0; i < applicationList.size(); i++) {

					Object[] applicationDetails = applicationList.get(i);
					String   applicationID      = (String)   applicationDetails[0];
					String   branchCode         = (String)   applicationDetails[1];

					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFiCode(), 
                                                                                              criteria.getPaymentMethodCode(), 
                                                                                              shortDateParser.parse(criteria.getPaymentCreditDate()));

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_CURRENT_DAY_CREDITED_AND_BEFORE_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) {
						Object[] tmpResultDetails = tmpResult.get(0);
						totalCount += ((tmpResultDetails[0] == null) ? 0 : ((Number) tmpResultDetails[0]).intValue());
						totalAmount += ((tmpResultDetails[1] == null) ? 0 : ((Number) tmpResultDetails[1]).longValue());
					}
				}
			}
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in getCurrentDayCreditedAndBeforeDeptBusDayTxn", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
	}

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 *
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			//Retrieve departmental business cutoff which is by application, but not merchant ID
			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFiCode(), criteria.getMerchantID());

			if (applicationList != null) {
				for (int i = 0; i < applicationList.size(); i++) {

					Object[] applicationDetails =  applicationList.get(i);
					String   applicationID      = (String)   applicationDetails[0];
					String   branchCode         = (String)   applicationDetails[1];

					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFiCode(), 
                                                                                              criteria.getPaymentMethodCode(), 
                                                                                              shortDateParser.parse(criteria.getPaymentCreditDate()));

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_CURRENT_DAY_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) {
						Object[] tmpResultDetails = tmpResult.get(0);
						totalCount  += ((tmpResultDetails[0] == null)?0:((Number) tmpResultDetails[0]).intValue());
						totalAmount += ((tmpResultDetails[1] == null)?0:((Number) tmpResultDetails[1]).longValue());
					}
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getCurrentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
	}

	/**
	 * Get reconciled payment record count and total payment amount which are after departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 *
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getCurrentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			//Retrieve departmental business cutoff which is by application, but not merchant ID
			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFiCode(), criteria.getMerchantID());

			if (applicationList != null) {
				for (int i = 0; i < applicationList.size(); i++) {

					Object[] applicationDetails = applicationList.get(i);
					String   applicationID      = (String)   applicationDetails[0];
					String   branchCode         = (String)   applicationDetails[1];

					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFiCode(), criteria.getPaymentMethodCode(),	
                                                                                              shortDateParser.parse(criteria.getPaymentCreditDate()));

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_CURRENT_DAY_CREDITED_AND_AFTER_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) {
						Object[] tmpResultDetails = tmpResult.get(0);
						totalCount  += ((tmpResultDetails[0] == null)?0:((Number) tmpResultDetails[0]).intValue());
						totalAmount += ((tmpResultDetails[1] == null)?0:((Number) tmpResultDetails[1]).longValue());
					}
				}
			}
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in getCurrentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
	}

	/**
	 * Get erroneous payment record count and total payment amount which are credited in current day.
	 *
	 * @param criteria Criteria to retrieve the erroneous payment record count and total payment amount
	 *
	 * @return List of erroneous payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getErroneousTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_ERRONEOUS_TXN_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
            query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());

			List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

			if (tmpResult != null && !tmpResult.isEmpty()) {
				Object[] tmpResultDetails = tmpResult.get(0);
				totalCount  += ((tmpResultDetails[0] == null)?0:((Number) tmpResultDetails[0]).intValue());
				totalAmount += ((tmpResultDetails[1] == null)?0:((Number) tmpResultDetails[1]).longValue());
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getErroneousTxnCountTotalAmount", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
	}

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day and credited in previous current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 *
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getPrevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			//Retrieve departmental business cutoff which is by application, but not merchant ID
			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFiCode(), criteria.getMerchantID());

			if (applicationList != null) {
				for (int i = 0; i < applicationList.size(); i++) {

					Object[] applicationDetails = applicationList.get(i);
					String   applicationID      = (String)   applicationDetails[0];
					String   branchCode         = (String)   applicationDetails[1];

					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFiCode(), 
                                                                                              criteria.getPaymentMethodCode(),
                                                                                              shortDateParser.parse(criteria.getPaymentCreditDate()));

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_PREV_DAY_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) {
						Object[] tmpResultDetails = tmpResult.get(0);
						totalCount  += ((tmpResultDetails[0] == null)?0:((Number) tmpResultDetails[0]).intValue());
						totalAmount += ((tmpResultDetails[1] == null)?0:((Number) tmpResultDetails[1]).longValue());
					}
				}
			}
		}	catch (RuntimeException e1)	{
			logError("Runtime exception raised in getPrevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
	}

	/**
	 * Get reconciled payment record count and total payment amount which are within departmental business day but not yet credited.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment record count and total payment amount
	 *
	 * @return List of reconciled payment record count and total payment amount satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Number[] getNotCreditedAndWithinDeptBusDayTxnCountTotalAmount(Criteria criteria) throws Exception {

		int totalCount = 0;
		long totalAmount = 0;

		try	{
			//Retrieve departmental business cutoff which is by application, but not merchant ID
			List <Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFiCode(), criteria.getMerchantID());

			if (applicationList != null) {
				for (int i = 0; i < applicationList.size(); i++) {

					Object[] applicationDetails = applicationList.get(i);
					String   applicationID      = (String)   applicationDetails[0];
					String   branchCode         = (String)   applicationDetails[1];

					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFiCode(), 
                                                                                              criteria.getPaymentMethodCode(), 
                                                                                              shortDateParser.parse(criteria.getPaymentCreditDate()));

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_NOT_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.setMaxResults(1).getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) {
						Object[] tmpResultDetails = tmpResult.get(0);
						totalCount  += ((tmpResultDetails[0] == null)?0:((Number) tmpResultDetails[0]).intValue());
						totalAmount += ((tmpResultDetails[1] == null)?0:((Number) tmpResultDetails[1]).longValue());
					}
				}
			}
		}	catch (RuntimeException e1) {
			logError("Runtime exception raised in getNotCreditedAndWithinDeptBusDayTxnCountTotalAmount", e1);
			throw e1;
		}

		return new Number[]{totalCount, totalAmount};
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

	private final DateFormat shortDateParser = new SimpleDateFormat(SHORT_DATE_FORMAT);
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	private final static String SELECT_CURRENT_DAY_CREDITED_AND_BEFORE_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL = "SELECT COUNT(psdr.fiLinkKey), CAST(SUM(psdr.paymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt < :deptBusDayCutoffFrom AND psdr.reconStatus = :reconStatus";

	private final static String SELECT_CURRENT_DAY_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL = "SELECT COUNT(psdr.fiLinkKey), CAST(SUM(psdr.paymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffFrom AND psdr.drTranDt < :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus";

	private final static String SELECT_CURRENT_DAY_CREDITED_AND_AFTER_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL = "SELECT COUNT(psdr.fiLinkKey), CAST(SUM(psdr.paymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus";

	private final static String SELECT_ERRONEOUS_TXN_JPQL = "SELECT COUNT(reconExcpLog.fiLinkKey), CAST(SUM(reconExcpLog.fiPaymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.fiCode = :fiCode AND reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.merchantId = :merchantId AND reconExcpLog.paymentCreditDate = :paymentCreditDate";

	private final static String SELECT_PREV_DAY_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL = "SELECT COUNT(psdr.fiLinkKey), CAST(SUM(psdr.paymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate < :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffFrom AND psdr.drTranDt < :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus";

	private final static String SELECT_NOT_CREDITED_AND_WITHIN_DEPT_BUS_DAY_TXN_COUNT_PAYMENT_AMOUNT_JPQL = "SELECT COUNT(psdr.fiLinkKey), CAST(SUM(psdr.paymentAmt) AS long) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate > :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffFrom AND psdr.drTranDt < :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus";

	private final static String SELECT_JPQL_PARAMETER_APP_ID                    = "appId";
	private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE           = "appBranchCode";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE                   = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE       = "paymentCreditDate";
	private final static String SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM  = "deptBusDayCutoffFrom";
	private final static String SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO    = "deptBusDayCutoffTo";
	private final static String SELECT_JPQL_PARAMETER_RECON_STATUS              = "reconStatus";
	private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID               = "merchantId";

	private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
	//private constant(s) -- END
}
