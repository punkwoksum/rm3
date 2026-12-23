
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
import java.util.Date;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.jpa.EntityManagerPaymentReconCommonDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt01DAO;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconStatus;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of rpt01 data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2022/07/08 04:34:06  Alvis
 * add methods for BCSP LDW
 * 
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
public class EntityManagerPaymentReconRpt01DAO extends EntityManagerPaymentReconCommonDAO implements IPaymentReconRpt01DAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	/**
	 * Get reconciled payment records which are before departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 *
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndBeforeDeptBusDayTxn(Criteria criteria) throws Exception {
//
//		List<PrPsdr> finalResult = new ArrayList<PrPsdr>();
//
//		try	{
//			//Retrieve departmental business cutoff which is by application, but not merchant ID
//			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFICode(), criteria.getMerchantID());
//
//			if (applicationList != null) {
//				for (int i = 0; i < applicationList.size(); i++) {
//					Object[] applicationDetails = applicationList.get(i);
//					String   applicationID      = (String)   applicationDetails[0];
//					String   branchCode         = (String)   applicationDetails[1];
//
//					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID, branchCode, criteria.getFICode(), criteria.getPaymentMethodCode(), shortDateParser.parse(criteria.getPaymentCreditDate()));
//
//					TypedQuery<PrPsdr> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_BEFORE_DEPT_BUS_DAY_JPQL, PrPsdr.class);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
//					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFICode());
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);
//
//					List<PrPsdr> tmpResult = query.getResultList();
//
//					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
//				}
//			}
//		} catch (RuntimeException e1) {
//			logError("Runtime exception raised in getCurrentDayCreditedAndBeforeDeptBusDayTxn", e1);
//			throw e1;
//		}
//
//		return finalResult;
//	}

	public List<Object[]> getCurrentDayCreditedAndBeforeDeptBusDayTxn(Criteria criteria) throws Exception {

		List<Object[]> finalResult = new ArrayList<>();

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

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_BEFORE_DEPT_BUS_DAY_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
                    query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getCurrentDayCreditedAndBeforeDeptBusDayTxn", e1);
			throw e1;
		}

		return finalResult;
	}
	
	/**
	 * Get reconciled payment records which is within departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 *
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndWithinDeptBusDayTxn(Criteria criteria) throws Exception {
//
//		List<PrPsdr> finalResult = new ArrayList<PrPsdr>();
//
//		try	{
//			//Retrieve departmental business cutoff which is by application, but not merchant ID
//			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFICode(), criteria.getMerchantID());
//
//			if (applicationList != null) {
//				for (int i = 0; i < applicationList.size(); i++) {
//
//					Object[] applicationDetails = applicationList.get(i);
//					String   applicationID      = (String)   applicationDetails[0];
//					String   branchCode         = (String)   applicationDetails[1];
//
//					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID,	branchCode,	criteria.getFICode(),	criteria.getPaymentMethodCode(), shortDateParser.parse(criteria.getPaymentCreditDate()));
//
//					TypedQuery<PrPsdr> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_WITHIN_DEPT_BUS_DAY_JPQL, PrPsdr.class);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
//					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFICode());
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);
//
//					List<PrPsdr> tmpResult = query.getResultList();
//
//					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
//				}
//			}
//		}	catch (RuntimeException e1) {
//			logError("Runtime exception raised in getCurrentDayCreditedAndWithinDeptBusDayTxn", e1);
//			throw e1;
//		}
//
//		return finalResult;
//	}
	
	public List<Object[]> getCurrentDayCreditedAndWithinDeptBusDayTxn(Criteria criteria) throws Exception {

		List<Object[]> finalResult = new ArrayList<>();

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

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_WITHIN_DEPT_BUS_DAY_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
                    query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM, prevDeptBusDateCutoff[0], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
				}
			}
		}	catch (RuntimeException e1) {
			logError("Runtime exception raised in getCurrentDayCreditedAndWithinDeptBusDayTxn", e1);
			throw e1;
		}

		return finalResult;
	}

	/**
	 * Get reconciled payment records which is after departmental business day and credited in current day.
	 *
	 * @param criteria Criteria to retrieve the reconciled payment records
	 *
	 * @return List of reconciled payment records satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
//	public List<PrPsdr> getCurrentDayCreditedAndAfterDeptBusDayTxn(Criteria criteria) throws Exception {
//
//		List<PrPsdr> finalResult = new ArrayList<PrPsdr>();
//
//		try	{
//			//Retrieve departmental business cutoff which is by application, but not merchant ID
//			List<Object[]> applicationList = super.getApplicationListByMerchantID(criteria.getPaymentMethodCode(), criteria.getFICode(), criteria.getMerchantID());
//
//			if (applicationList != null) {
//				for (int i = 0; i < applicationList.size(); i++) {
//
//					Object[] applicationDetails = applicationList.get(i);
//					String   applicationID      = (String)   applicationDetails[0];
//					String   branchCode         = (String)   applicationDetails[1];
//
//					Date[] prevDeptBusDateCutoff = super.getPrevDeptBusDateCutoffByCreditDate(applicationID,	branchCode,	criteria.getFICode(),	criteria.getPaymentMethodCode(), shortDateParser.parse(criteria.getPaymentCreditDate()));
//
//					TypedQuery<PrPsdr> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_AFTER_DEPT_BUS_DAY_JPQL, PrPsdr.class);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
//					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
//					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFICode());
//					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
//					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);
//
//					List<PrPsdr> tmpResult = query.getResultList();
//
//					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
//				}
//			}
//		} catch (RuntimeException e1) {
//			logError("Runtime exception raised in getCurrentDayCreditedAndAfterDeptBusDayTxn", e1);
//			throw e1;
//		}
//
//		return finalResult;
//	}

	public List<Object[]> getCurrentDayCreditedAndAfterDeptBusDayTxn(Criteria criteria) throws Exception {

		List<Object[]> finalResult = new ArrayList<>();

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

					TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_RECONCILED_TXN_AFTER_DEPT_BUS_DAY_JPQL, Object[].class);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
					query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());
                    query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE, shortDateParser.parse(criteria.getPaymentCreditDate()), TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO, prevDeptBusDateCutoff[1], TIMESTAMP);
					query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.RECONCILED);

					List<Object[]> tmpResult = query.getResultList();

					if (tmpResult != null && !tmpResult.isEmpty()) finalResult.addAll(tmpResult);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getCurrentDayCreditedAndAfterDeptBusDayTxn", e1);
			throw e1;
		}

		return finalResult;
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
	
	private final static String SELECT_RECONCILED_TXN_BEFORE_DEPT_BUS_DAY_JPQL = 
			"""
            SELECT psdr,bcsp.ldwGatewayMerchantId,bcsp.ldwOperatorTransId FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr \
             LEFT OUTER JOIN hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp bcsp \
             ON psdr.merchantId = bcsp.merchantId AND psdr.fiCode = bcsp.fiCode \
             AND psdr.paymentMtdCode = bcsp.paymentMtdCode AND psdr.fiLinkKey = bcsp.fiLinkKey \
             WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt < :deptBusDayCutoffFrom AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId\
            """;

	private final static String SELECT_RECONCILED_TXN_WITHIN_DEPT_BUS_DAY_JPQL = 
			"""
            SELECT psdr,bcsp.ldwGatewayMerchantId,bcsp.ldwOperatorTransId FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr \
             LEFT OUTER JOIN hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp bcsp \
             ON psdr.merchantId = bcsp.merchantId AND psdr.fiCode = bcsp.fiCode \
             AND psdr.paymentMtdCode = bcsp.paymentMtdCode AND psdr.fiLinkKey = bcsp.fiLinkKey \
             WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffFrom AND psdr.drTranDt < :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId\
            """;

	private final static String SELECT_RECONCILED_TXN_AFTER_DEPT_BUS_DAY_JPQL = 
			"""
            SELECT psdr,bcsp.ldwGatewayMerchantId,bcsp.ldwOperatorTransId FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr \
             LEFT OUTER JOIN hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp bcsp \
             ON psdr.merchantId = bcsp.merchantId AND psdr.fiCode = bcsp.fiCode \
             AND psdr.paymentMtdCode = bcsp.paymentMtdCode AND psdr.fiLinkKey = bcsp.fiLinkKey \
             WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId\
            """;


//	private final static String SELECT_RECONCILED_TXN_BEFORE_DEPT_BUS_DAY_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt < :deptBusDayCutoffFrom AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId";
//
//	private final static String SELECT_RECONCILED_TXN_WITHIN_DEPT_BUS_DAY_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffFrom AND psdr.drTranDt < :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId";
//
//	private final static String SELECT_RECONCILED_TXN_AFTER_DEPT_BUS_DAY_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.appId = :appId AND psdr.appBranchCode = :appBranchCode AND psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentCreditDate = :paymentCreditDate AND psdr.drTranDt >= :deptBusDayCutoffTo AND psdr.reconStatus = :reconStatus ORDER BY psdr.paymentId";

	private final static String SELECT_JPQL_PARAMETER_APP_ID                    = "appId";
	private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE           = "appBranchCode";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE           = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_CREDIT_DATE       = "paymentCreditDate";
	private final static String SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_FROM  = "deptBusDayCutoffFrom";
	private final static String SELECT_JPQL_PARAMETER_DEPT_BUS_DAY_CUTOFF_TO    = "deptBusDayCutoffTo";
	private final static String SELECT_JPQL_PARAMETER_RECON_STATUS          = "reconStatus";

	private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
	//private constant(s) -- END
}
