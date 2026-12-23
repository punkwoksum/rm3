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
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.jpa;

//import Java standard package(s) -- BEGIN

import java.text.DateFormat;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.datastructure.FiInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodInfo;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrDeptCutoff;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFiCutoff;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrMerchantProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPublicHoliday;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconCommonDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
//import module package(s) -- END

/**
 * Implementation of payment recon common data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.6  2017/10/25 03:04:39  marcus
 * support bcmp
 *
 * Revision 1.5  2017/08/14 07:42:37  shing
 * fix javadoc
 *
 * Revision 1.4  2017/06/26 08:44:24  marcus
 * for BCMP
 *
 * Revision 1.3  2014/08/04 08:01:29  kai
 * Code merge with latest reference modules for java ee 1.4.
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
public class EntityManagerPaymentReconCommonDAO extends DAOBase implements IPaymentReconCommonDAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	/**
	 * Get the payment credit date.
	 *
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment method code
	 * @param settlementDate Fi file settlement date
	*
	 * @return Payment credit date is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getPaymentCreditDate(String fiCode, String paymentMtdCode, Date settlementDate) throws Exception {
		if (settlementDate == null) {
			return null;
		}

		try {
			//Retrieve fi credit day range
			TypedQuery<Integer> query = m_entityManager
					.createQuery(SELECT_PAYMENT_CREDIT_DAY_RANGE_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL, Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			List<Integer> result = query.setMaxResults(1).getResultList();

			int fiCreditDayRange = 0;

			if (result != null && !result.isEmpty()) {
				fiCreditDayRange = result.get(0).intValue();
			}

			//set settlement date
			Calendar paymentCreditDayCal = Calendar.getInstance();
			paymentCreditDayCal.setTime(settlementDate);

			//add fi credit day range (T+n)
			paymentCreditDayCal.add(Calendar.DATE, fiCreditDayRange);

			//add holiday
			addPublicHolidayDaysByFiCodePaymentMtdCode(fiCode, paymentMtdCode, paymentCreditDayCal);

			return paymentCreditDayCal.getTime();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPaymentCreditDate", e1);
			throw e1;
		}
	}

	/**
	 * Get the departmental business date.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application Branch Code
	 * @param txDatetime Transaction datetime
	*
	 * @return Departmental business date is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getDeptBusDate(String applicationID, String branchCode, Date txDatetime) throws Exception {
		if (txDatetime == null) {
			return null;
		}

		try {
			Calendar deptBusDateCal = Calendar.getInstance();
			Calendar fromCal = Calendar.getInstance();
			Calendar toCal = Calendar.getInstance();

			List<PrDeptCutoff> deptCutoffs = getDeptCutOff(applicationID, branchCode);

			if (deptCutoffs != null) {
				for (int i = 0; i < 2; i++) { // The transaction date may
													// falls with the current week
												// or next week cutoff, so we
												// try 2 weeks here.
					for (int j = 0; j < deptCutoffs.size(); j++) {
						PrDeptCutoff deptCutoff = deptCutoffs.get(j);

						String fromTime = deptCutoff.getDeptCutOffFromTime();
						String toTime = deptCutoff.getDeptCutOffToTime();

						int fromDayInWeek = ((Integer) dayInWeekMap.get(deptCutoff.getDeptCutOffFromDay())).intValue();
						int toDayInWeek = ((Integer) dayInWeekMap.get(deptCutoff.getDeptCutOffToDay())).intValue();

						fromCal.setTime(txDatetime);
						fromCal.add(Calendar.DATE, i * 7);
						fromCal.set(Calendar.DAY_OF_WEEK, fromDayInWeek);
						fromCal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(fromTime.substring(0, 2)));
						fromCal.set(Calendar.MINUTE, Integer.parseInt(fromTime.substring(2, 4)));
						fromCal.set(Calendar.SECOND, Integer.parseInt(fromTime.substring(4, 6)));
						fromCal.set(Calendar.MILLISECOND, 0);

						if (toDayInWeek < fromDayInWeek) {
							fromCal.add(Calendar.DATE, -7);
						}

						toCal.setTime(txDatetime);
						toCal.add(Calendar.DATE, i * 7);
						toCal.set(Calendar.DAY_OF_WEEK, toDayInWeek);
						toCal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(toTime.substring(0, 2)));
						toCal.set(Calendar.MINUTE, Integer.parseInt(toTime.substring(2, 4)));
						toCal.set(Calendar.SECOND, Integer.parseInt(toTime.substring(4, 6)));
						toCal.set(Calendar.MILLISECOND, 0);

						if (txDatetime.getTime() >= fromCal.getTime().getTime()
								&& txDatetime.getTime() < toCal.getTime().getTime()) {
							deptBusDateCal.setTime(toCal.getTime());

							if ("000000".equals(toTime)) {
								deptBusDateCal.add(Calendar.DATE, -1);
							}

							logDebug("Batch id: " + deptCutoff.getBatchId());
							logDebug("Tx Date: " + txDatetime);
							logDebug("Departmental Cutoff From Date: " + fromCal.getTime());
							logDebug("Departmental Cutoff To Date: " + toCal.getTime());

							logDebug("Departmental business date (without holiday): " + deptBusDateCal.getTime());
							addPublicHolidayDays(applicationID, branchCode, deptBusDateCal);
							logDebug("Departmental business date (with holiday): " + deptBusDateCal.getTime());

							break;
						}
					}
				}
			}

			// remove time part
			deptBusDateCal.set(Calendar.HOUR_OF_DAY, 0);
			deptBusDateCal.set(Calendar.MINUTE, 0);
			deptBusDateCal.set(Calendar.SECOND, 0);
			deptBusDateCal.set(Calendar.MILLISECOND, 0);

			return deptBusDateCal.getTime();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getDeptBusDate", e1);
			throw e1;
		}
	}

	/**
	 * Get previous departmental business cutoff by payment credit date.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application Branch Code
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment method code
	 * @param creditDate Payment credit date
	*
	 * @return Departmental business cutoff is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date[] getPrevDeptBusDateCutoffByCreditDate(String applicationID, String branchCode, String fiCode,
			String paymentMtdCode, Date creditDate) throws Exception {
		try {
			logDebug("getPrevDeptBusDateCutoffByCreditDate: " + creditDate);

			//Retrieve fi credit day range
			TypedQuery<Integer> query = m_entityManager
					.createQuery(SELECT_PAYMENT_CREDIT_DAY_RANGE_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL, Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);

			List<Integer> result = query.setMaxResults(1).getResultList();

			int fiCreditDayRange = 0;

			if (result != null && !result.isEmpty()) {
				fiCreditDayRange = result.get(0).intValue();
			}
			//substract fi credit day range (T+n)
			Calendar fiBusDateCal = Calendar.getInstance();
			fiBusDateCal.setTime(creditDate);
			fiBusDateCal.add(Calendar.DATE, -1 * fiCreditDayRange);

			logDebug("Fi business date (without holiday): " + fiBusDateCal.getTime());

			//subtract holiday
			subtractPublicHolidayDaysByFiCodePaymentMtdCode(fiCode, paymentMtdCode, fiBusDateCal);

			logDebug("Fi business date (with holiday): " + fiBusDateCal.getTime());

			//assume fi business date and dept business day at the same day
			Calendar deptBusDateCal = Calendar.getInstance();
			deptBusDateCal.setTime(fiBusDateCal.getTime());

			logDebug("Departmental business date to (without holiday): " + deptBusDateCal.getTime());

			subtractPublicHolidayDays(applicationID, branchCode, deptBusDateCal);

			logDebug("Departmental business date to (with holiday): " + deptBusDateCal.getTime());

			String deptBusDateDayPartStr = DAY_IN_WEEK_PART_FORMATTER.format(deptBusDateCal.getTime());

			String deptBusCutoffFromDatePartStr = "";
			String deptBusCutoffFromTimePartStr = "";
			String deptBusCutoffToDatePartStr = "";
			String deptBusCutoffToTimePartStr = "";

			List<PrDeptCutoff> deptCutoffs = getDeptCutOff(applicationID, branchCode);

			if (deptCutoffs != null) {
				for (int i = 0; i < deptCutoffs.size(); i++) {
					PrDeptCutoff deptCutoff = deptCutoffs.get(i);

					//If week day in tx date = week day in cutoff end day
					if (deptCutoff.getDeptCutOffToDay().equalsIgnoreCase(deptBusDateDayPartStr)) {
						deptBusCutoffToDatePartStr = DATE_PART_FORMATTER.format(deptBusDateCal.getTime());

						deptBusDateCal.add(Calendar.DATE, -1 * deptCutoff.getDeptCutOffDiff().intValue());

						logDebug("Departmental business date from (without holiday): " + deptBusDateCal.getTime());

						subtractPublicHolidayDays(applicationID, branchCode, deptBusDateCal);

						logDebug("Departmental business date from (with holiday): " + deptBusDateCal.getTime());

						deptBusCutoffFromDatePartStr = DATE_PART_FORMATTER.format(deptBusDateCal.getTime());
						deptBusCutoffFromTimePartStr = deptCutoff.getDeptCutOffFromTime();
						deptBusCutoffToTimePartStr = deptCutoff.getDeptCutOffToTime();

						break;
					}
				}
			}

			String deptBusCutoffFromDatetimeStr = deptBusCutoffFromDatePartStr + deptBusCutoffFromTimePartStr;
			String deptBusCutoffToDatetimeStr = deptBusCutoffToDatePartStr + deptBusCutoffToTimePartStr;
			Date deptBusCutoffFromDatetime = DATETIME_PART_FORMATTER.parse(deptBusCutoffFromDatetimeStr);
			Date deptBusCutoffToDatetime = DATETIME_PART_FORMATTER.parse(deptBusCutoffToDatetimeStr);

			logDebug("Prev Departmental Cutoff From Date: " + deptBusCutoffFromDatetime);
			logDebug("Prev Departmental Cutoff To Date: " + deptBusCutoffToDatetime);

			return new Date[] { deptBusCutoffFromDatetime, deptBusCutoffToDatetime };
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPrevDeptBusDateCutoffByCreditDate", e1);
			throw e1;
		}
	}

	/**
	 * Get all financial institutions by Fi Code and payment method code.
	 *
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment method code
	*
	 * @return List of financial institution detail is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<FiInfo> getFiByFiCodePaymentMtdCode(String fiCode, String paymentMtdCode) throws Exception {
		List<FiInfo> result = new ArrayList<FiInfo>();
		try {
			String queryStr = SELECT_FI_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL;

			String whereClause = null;
			//payment method code
			if (paymentMtdCode != null && paymentMtdCode.trim().length() > 0) {
				whereClause = " fi.paymentMtdCode = :" + SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE;
			}
			//fi code
			if (fiCode != null && fiCode.trim().length() > 0) {
				if (whereClause == null) {
					whereClause = " fi.fiCode = :" + SELECT_JPQL_PARAMETER_FI_CODE;
				} else {
					whereClause = whereClause + " and  fi.fiCode = :" + SELECT_JPQL_PARAMETER_FI_CODE;
				}
			}

			//where clause
			if (whereClause != null) {
				queryStr = queryStr + " where " + whereClause;
			}

			//order clause
			queryStr = queryStr + " ORDER BY fi.fiName";

			TypedQuery<Object[]> query = m_entityManager.createQuery(queryStr, Object[].class);
			//payment method code
			if (paymentMtdCode != null && paymentMtdCode.trim().length() > 0) {
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			}
			//fi code
			if (fiCode != null && fiCode.trim().length() > 0) {
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			}

			List<Object[]> tmpResult = query.getResultList();

			if (tmpResult != null) {
				for (Object[] fis : tmpResult) {
					FiInfo fiInfo = new FiInfo();
					fiInfo.setFiCode((String) fis[0]);
					fiInfo.setFiName((String) fis[1]);

					result.add(fiInfo);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getAllFi", e1);
			throw e1;
		}

		return result;
	}

//	/**
//	 * Get all financial institutions by Fi Code and payment method code.
//	 *
//	 * @param fiCodeList List of Fi code
//	 * @param paymentMtdCode Payment method code
//	*
//	 * @return List of financial institution detail is returned.
//	*
//	 * @throws Exception Occurs when there is database related error.
//	 */
//	public List<FiInfo> getFiByFiCodePaymentMtdCode(String[] fiCodeList, String paymentMtdCode) throws Exception {
//		List<FiInfo> result = new ArrayList<FiInfo>();
//		try {
//
//			String whereClause = null;
//			//payment method code
//			if (paymentMtdCode != null && paymentMtdCode.trim().length() > 0) {
//				whereClause = " fi.paymentMtdCode = :" + SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE;
//			}
//
// 			//fi code list
//			if(fiCodeList!=null && fiCodeList.length>0){
//				if(whereClause!=null && whereClause.trim().length()>0){
//					whereClause = whereClause + " and ";
//				}
//				
//				whereClause = " fi.fiCode in :" + SELECT_JPQL_PARAMETER_FI_CODE_LIST;
//				
//			}
// 
//
//			//where clause
//			if (whereClause != null) {
//				whereClause = " where " + whereClause;
//			}
//
//			//order clause
//			String orderClause =  " ORDER BY fi.fiName";
//
//			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_FI_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL+ whereClause + orderClause, Object[].class);
//			
//			//payment method code
//			if (paymentMtdCode != null && paymentMtdCode.trim().length() > 0) {
//				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
//			}
//			//fi code list
//			if(fiCodeList!=null && fiCodeList.length>0){
//				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE_LIST, fiCodeList);
//			}
//
//			List<Object[]> tmpResult = query.getResultList();
//
//			if (tmpResult != null) {
//				for (Object[] fis : tmpResult) {
//					FiInfo fiInfo = new FiInfo();
//					fiInfo.setFiCode((String) fis[0]);
//					fiInfo.setFiName((String) fis[1]);
//
//					result.add(fiInfo);
//				}
//			}
//		} catch (RuntimeException e1) {
//			logError("Runtime exception raised in getAllFi", e1);
//			throw e1;
//		}
//
//		return result;
//	}

	/**
	 * Get all financial institutions by Fi Code List and payment method code.
	 * 
	 * @param fiCodeList Fi code List
	 * @param paymentMtdCodeList Payment method code
	 * @return List of financial institution detail is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	@Override
	public List<FiInfo> getFiByFiCodePaymentMtdCode(String[] fiCodeList, String... paymentMtdCodeList) throws Exception {
		List<FiInfo> result = new ArrayList<FiInfo>();
		try {
			String whereClause = null;

 			//FI code list
			if(fiCodeList!=null && fiCodeList.length>0){
				whereClause =  " fi.fiCode in :" + SELECT_JPQL_PARAMETER_FI_CODE_LIST;
			}

			//payment method code list
			if (paymentMtdCodeList != null && paymentMtdCodeList.length > 0) {
				if(whereClause!=null && whereClause.trim().length()>0){
					whereClause = whereClause + " and ";
				}
				whereClause = whereClause + " fi.paymentMtdCode in :" + SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE_LIST;
			}
 
			//order clause
			String orderClause =  " ORDER BY fi.fiName";

			//where clause
			if (whereClause != null) {
				whereClause =  " where " + whereClause;
			}else{
				whereClause = "";
			}

			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_FI_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL+ whereClause + orderClause, Object[].class);
			
			//FI code list
			if(fiCodeList!=null && fiCodeList.length>0){
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE_LIST, fiCodeList);
			}

			//payment method code list
			if (paymentMtdCodeList != null && paymentMtdCodeList.length  > 0) {
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE_LIST, paymentMtdCodeList);
			}

			List<Object[]> tmpResult = query.getResultList();

			if (tmpResult != null) {
				for (Object[] fis : tmpResult) {
					FiInfo fiInfo = new FiInfo();
					fiInfo.setFiCode((String) fis[0]);
					fiInfo.setFiName((String) fis[1]);
					result.add(fiInfo);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getAllFi", e1);
			throw e1;
		}
		return result;
	}
	
	/**
	 * Get all financial institutions.
	 *
	 * @return List of financial institution detail is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<FiInfo> getAllFi() throws Exception {
		List<FiInfo> result = new ArrayList<FiInfo>();
		try {
			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_ALL_FI_JPQL, Object[].class);

			List<Object[]> tmpResult = query.getResultList();

			if (tmpResult != null) {
				for (Object[] fis : tmpResult) {
					FiInfo fiInfo = new FiInfo();
					fiInfo.setFiCode((String) fis[0]);
					fiInfo.setFiName((String) fis[1]);

					result.add(fiInfo);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getAllFi", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Get payment method details by financial institution code.
	 *
	 * @param fiCode Financial institution code
	*
	 * @return List of payment method detail is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PaymentMethodInfo> getPaymentMethodByFi(String fiCode) throws Exception {
		List<PaymentMethodInfo> result = new ArrayList<PaymentMethodInfo>();
		try {
			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_PAYMENT_METHOD_BY_FI_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			List<Object[]> tmpResult = query.getResultList();

			if (tmpResult != null) {
				for (Object[] paymentMethod : tmpResult) {
					PaymentMethodInfo paymentMethodInfo = new PaymentMethodInfo();
					paymentMethodInfo.setPaymentMethodCode((String) paymentMethod[0]);
					paymentMethodInfo.setPaymentMethodName((String) paymentMethod[1]);
					result.add(paymentMethodInfo);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPaymentMethodByFi", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Retrieve application properties by application ID and branch code.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 * @param propKey Property key
	*
	 * @return Properties value is returned
	*
	 * @throws Exception  Occurs when there is database related error.
	 */
	public String getApplicationProperties(String applicationID, String branchCode, String propKey) throws Exception {
		List<String> result = null;
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_APPLICATION_PROPERTIES_VALUE_BY_APP_ID_JPQL,
					String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
			query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, propKey);

			result = query.getResultList();
		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getApplicationProperties", ex1);
			throw ex1;
		}

		if (result != null && !result.isEmpty()) {
			return result.get(0);
		}

		return null;
	}

	/**
	 * Retrieve merchant properties by merchant ID.
	 *
	 * @param merchantID Merchant ID
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Financial institution code
	 * @param propKey Property key
	*
	 * @return Properties value is returned
	*
	 * @throws Exception  Occurs when there is database related error.
	 */
	public String getMerchantProperties(String merchantID, String paymentMtdCode, String fiCode, String propKey)
			throws Exception {
		List<String> result = null;
		try {
			TypedQuery<String> query = m_entityManager.createQuery(SELECT_MERCHANT_PROPERTIES_VALUE_BY_MERCHANT_ID_JPQL,
					String.class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, propKey);

			result = query.getResultList();

		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getMerchantProperties", ex1);
			throw ex1;
		}

		if (result != null && !result.isEmpty()) {
			return result.get(0);
		}

		return null;
	}

	/**
	 * Retrieve merchant properties by merchant ID.
	 *
	 * @param merchantID Merchant ID
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Financial institution code
	 *
	 * @return Properties value is returned
	 *
	 * @throws Exception  Occurs when there is database related error.
	 */
	public MerchantProperties getMerchantProperties(String merchantID, String paymentMtdCode, String fiCode)
			throws Exception {
		MerchantProperties returnValue = new MerchantProperties();
		List<Object[]> result = null;
		try {
			TypedQuery<Object[]> query = m_entityManager
					.createQuery(SELECT_MERCHANT_PROPERTIES_VALUES_BY_MERCHANT_ID_JPQL, Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			result = query.getResultList();
			if (result != null && !result.isEmpty()) {
				for (int i = 0; i < result.size(); i++) {
					Object[] values = result.get(i);

					String key = (String) values[0];

					if (key != null) {
						key = key.trim();
						String value = (String) values[1];

						if (key.equalsIgnoreCase(AppPropertyNames.WS_AUTH_TYPE_PROPERTY)) {
							returnValue.setWssAuthType(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.WS_WSS_USER_PROPERTY)) {
							returnValue.setWssUser(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FRIENDLY_KEY_ALIAS_PROPERTY)) {
							returnValue.setFriendlyKeyAlias(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.TRUST_KEY_ALIAS_PROPERTY)) {
							returnValue.setTrustKeyAlias(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_SCOPES_SENDER_APP_ID)) {
							returnValue.setSenderAppID(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_SCOPES_SENDER_APP_TYPE)) {
							returnValue.setSenderAppType(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_SCOPES_RECIPIENT_APP_ID)) {
							returnValue.setRecipientAppID(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_SCOPES_RECIPIENT_APP_TYPE)) {
							returnValue.setRecipientAppType(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_PUBLIC_KEY_CERT_PATH)) {
							returnValue.setPublicKeyCertPath(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_PRIVATE_KEY_PATH)) {
							returnValue.setPrivateKeyPath(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_PRIVATE_KEY_PASSPHRASE_ID)) {
							returnValue.setPrivateKeyPassphraseId(value);
						} else if (key.equalsIgnoreCase(AppPropertyNames.FI_PRIVATE_KEY_PASSWORD)) {
							returnValue.setPrivateKeyPasswordInDB(value);
						}
					}
				}
			}
		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getMerchantProperties", ex1);
			throw ex1;
		}

		return returnValue;
	}

	/**
	 * Retrieve application list which reconciliation active indicator is active .
	 *
	 * @return Application list which reconciliation active indicator is active is returned
	*
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<Object[]> getReconActiveApplicationList() throws Exception {
		List<Object[]> result = null;
		try {
			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_RECON_ACTIVE_APPLICATION_LIST_JPQL,
					Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, AppPropertyNames.RECON_ACTIVE_IND_PROPERTY);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_VALUE, "Y");

			result = query.getResultList();
		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getReconActiveApplicationList", ex1);
			throw ex1;
		}

		return result;
	}

	/**
	 * Retrieve merchant list which reconciliation active indicator is active .
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	*
	 * @return Merchant list which reconciliation active indicator is active is returned
	*
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<PrMerchantProperties> getReconActiveMerchantList(String paymentMethodCode, String fiCode)
			throws Exception {
		List<PrMerchantProperties> result = null;
		try {
			TypedQuery<PrMerchantProperties> query = m_entityManager.createQuery(SELECT_RECON_ACTIVE_MERCHANT_LIST_JPQL,
					PrMerchantProperties.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, AppPropertyNames.RECON_ACTIVE_IND_PROPERTY);
			query.setParameter(SELECT_JPQL_PARAMETER_PROP_VALUE, "Y");

			result = query.getResultList();
		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getReconActiveMerchantList", ex1);
			throw ex1;
		}

		return result;
	}

	/**
	 * Retrieve application list by merchant ID .
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	 * @param merchantID Merchant ID
	*
	 * @return Merchant list which reconciliation active indicator is active is returned
	*
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<Object[]> getApplicationListByMerchantID(String paymentMethodCode, String fiCode, String merchantID)
			throws Exception {
		List<Object[]> result = null;
		try {
			TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_APPLICATION_LIST_BY_MERCHANT_ID_JPQL,
					Object[].class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);

			result = query.getResultList();
		} catch (RuntimeException ex1) {
			logError("Runtime exception raised in getReconActiveMerchantList", ex1);
			throw ex1;
		}

		return result;
	}
	//public method(s) -- END

	//protected constant(s) -- BEGIN
	//protected constant(s) -- END

	//protected data member(s) -- BEGIN
	@Inject
	@RMResource
	protected EntityManager m_entityManager;
	//protected data member(s) -- END

	//protected method(s) -- BEGIN
	//protected method(s) -- END

	//private method(s) -- BEGIN
	private List<String> getPublicHoliday() throws Exception {
		List<String> result = null;
		try {
			if (publicHolidayCache == null || publicHolidayCache.isEmpty()) {
				TypedQuery<PrPublicHoliday> query = m_entityManager.createQuery(SELECT_PUBLIC_HOLIDAY_JPQL,
						PrPublicHoliday.class);

				List<PrPublicHoliday> holidays = query.getResultList();

				if (holidays != null) {
					for (PrPublicHoliday holiday : holidays) {
						publicHolidayCache.add(SHORT_DATE_FORMATTER.format(holiday.getHolidayDay()));
					}
				}
			}

			result = publicHolidayCache;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPublicHoliday", e1);
			throw e1;
		}
		return result;
	}

	private List<PrDeptCutoff> getDeptCutOff(String applicationID, String branchCode) throws Exception {
		List<PrDeptCutoff> result = null;
		try {
			if (deptCutoffCache.get(applicationID + branchCode) == null) {
				TypedQuery<PrDeptCutoff> query = m_entityManager
						.createQuery(SELECT_DEPT_CUTOFF_BY_APP_ID_BRANCH_CODE_JPQL, PrDeptCutoff.class);
				query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
				query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
				result = query.getResultList();
				deptCutoffCache.put(applicationID + branchCode, result);
			} else {
				result = deptCutoffCache.get(applicationID + branchCode);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getDeptCutOff", e1);
			throw e1;
		}
		return result;
	}

	private List<PrFiCutoff> getFiCutOff(String fiCode, String paymentMtdCode) throws Exception {
		List<PrFiCutoff> result = null;
		try {
			if (fiCutoffCache.get(fiCode) == null) {
				TypedQuery<PrFiCutoff> query = m_entityManager
						.createQuery(SELECT_FI_CUTOFF_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL, PrFiCutoff.class);
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
				result = query.getResultList();
				fiCutoffCache.put(fiCode, result);
			} else
				result = (List<PrFiCutoff>) fiCutoffCache.get(fiCode);
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getFiCutOff", e1);
			throw e1;
		}
		return result;
	}

	private List<String> getDeptBusinessWeekDay(String applicationID, String branchCode) throws Exception {
		List<String> result = new ArrayList<String>();
		try {
			List<PrDeptCutoff> deptCutoffs = getDeptCutOff(applicationID, branchCode);

			if (deptCutoffs != null) {
				for (int i = 0; i < deptCutoffs.size(); i++) {
					PrDeptCutoff deptCutoff = deptCutoffs.get(i);
					result.add(deptCutoff.getDeptCutOffToDay());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getDeptBusinessWeekDay", e1);
			throw e1;
		}
		return result;
	}

	private List<String> getFiBusinessWeekDay(String fiCode, String paymentMtdCode) throws Exception {
		List<String> result = new ArrayList<String>();
		try {
			List<PrFiCutoff> fiCutoffs = getFiCutOff(fiCode, paymentMtdCode);

			if (fiCutoffs != null) {
				for (int i = 0; i < fiCutoffs.size(); i++) {
					PrFiCutoff fiCutoff = fiCutoffs.get(i);
					result.add(fiCutoff.getFiCutOffToDay());
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getFiBusinessWeekDay", e1);
			throw e1;
		}
		return result;
	}

	private boolean checkDeptBusinessDay(String applicationID, String branchCode, Calendar cal) throws Exception {
		boolean isDeptBusinessDay = false;

		//check if it is a departmental business week day.
		String tmpDayInWeekStr = DAY_IN_WEEK_PART_FORMATTER.format(cal.getTime()).toUpperCase();
		if (getDeptBusinessWeekDay(applicationID, branchCode).contains(tmpDayInWeekStr)) {
			isDeptBusinessDay = true;
		}

		return isDeptBusinessDay;
	}

	private boolean checkFiBusinessDay(String fiCode, String paymentMtdCode, Calendar cal) throws Exception {
		boolean isFiBusinessDay = false;

		//check if it is a fi business week day.
		String tmpDayInWeekStr = DAY_IN_WEEK_PART_FORMATTER.format(cal.getTime()).toUpperCase();
		if (getFiBusinessWeekDay(fiCode, paymentMtdCode).contains(tmpDayInWeekStr)) {
			isFiBusinessDay = true;
		}

		return isFiBusinessDay;
	}

	private void addPublicHolidayDaysByFiCodePaymentMtdCode(String fiCode, String paymentMtdCode, Calendar cal)
			throws Exception {
		String useHolidayTableIndForFiBusinessDayKey = replaceFiPropertyKey(
				AppPropertyNames.USE_HOLIDAY_TABLE_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY, paymentMtdCode, fiCode);

		boolean useHolidayTableIndForFiBusinessDay = "true"
				.equalsIgnoreCase(getRuntimeProperties().getProperty(useHolidayTableIndForFiBusinessDayKey, "true"));

		logDebug("useHolidayTableIndForFiBusinessDay [" + fiCode + "] [" + paymentMtdCode + "]: "
				+ useHolidayTableIndForFiBusinessDay);

		String satIsHolidayIndForFiBusinessDayKey = replaceFiPropertyKey(
				AppPropertyNames.SAT_IS_HOLIDAY_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY, paymentMtdCode, fiCode);

		boolean satIsHolidayIndForFiBusinessDay = "true"
				.equalsIgnoreCase(getRuntimeProperties().getProperty(satIsHolidayIndForFiBusinessDayKey, "false"));

		logDebug("satIsHolidayIndForFiBusinessDay [" + fiCode + "] [" + paymentMtdCode + "]: "
				+ satIsHolidayIndForFiBusinessDay);

		Calendar tmpCal = Calendar.getInstance();
		tmpCal.setTime(cal.getTime());

		if (useHolidayTableIndForFiBusinessDay) {
			//Add holiday days
			List<String> holidays = getPublicHoliday();
			logDebug("Holidays are : " + holidays);

			while (true) {
				String tmpDayStr = SHORT_DATE_FORMATTER.format(tmpCal.getTime());
				if (holidays.contains(tmpDayStr) || !checkFiBusinessDay(fiCode, paymentMtdCode, tmpCal)
						|| SUNDAY_IN_WEEK_FORMAT
								.equalsIgnoreCase(DAY_IN_WEEK_PART_FORMATTER.format(tmpCal.getTime()).toUpperCase())
						|| (satIsHolidayIndForFiBusinessDay && SATURDAY_IN_WEEK_FORMAT
								.equalsIgnoreCase(DAY_IN_WEEK_PART_FORMATTER.format(tmpCal.getTime()).toUpperCase())))
					tmpCal.add(Calendar.DATE, 1);
				else
					break;
			}
		} else {
			while (true) {
				if (!checkFiBusinessDay(fiCode, paymentMtdCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, 1);
				} else {
					break;
				}
			}
		}

		cal.setTime(tmpCal.getTime());
	}

	private void addPublicHolidayDays(String applicationID, String branchCode, Calendar cal) throws Exception {
		boolean useHolidayTableIndForDeptBusinessDay = "true".equalsIgnoreCase(getRuntimeProperties()
				.getProperty(AppPropertyNames.USE_HOLIDAY_TABLE_INDICATOR_DEPT_BUSINESS_DAY_PROPERTY, "true"));

		logDebug("useHolidayTableIndForDeptBusinessDay : " + useHolidayTableIndForDeptBusinessDay);

		Calendar tmpCal = Calendar.getInstance();
		tmpCal.setTime(cal.getTime());

		if (useHolidayTableIndForDeptBusinessDay) {
			//Add holiday days
			List<String> holidays = getPublicHoliday();
			logDebug("Holidays are : " + holidays);

			while (true) {
				String tmpDayStr = SHORT_DATE_FORMATTER.format(tmpCal.getTime());
				if (holidays.contains(tmpDayStr) || !checkDeptBusinessDay(applicationID, branchCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, 1);
				} else {
					break;
				}
			}
		} else {
			while (true) {
				if (!checkDeptBusinessDay(applicationID, branchCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, 1);
				} else {
					break;
				}
			}
		}

		cal.setTime(tmpCal.getTime());
	}

	private void subtractPublicHolidayDaysByFiCodePaymentMtdCode(String fiCode, String paymentMtdCode, Calendar cal)
			throws Exception {
		String useHolidayTableIndForFiBusinessDayKey = replaceFiPropertyKey(
				AppPropertyNames.USE_HOLIDAY_TABLE_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY, paymentMtdCode, fiCode);

		boolean useHolidayTableIndForFiBusinessDay = "true"
				.equalsIgnoreCase(getRuntimeProperties().getProperty(useHolidayTableIndForFiBusinessDayKey, "true"));

		logDebug("useHolidayTableIndForFiBusinessDay [" + fiCode + "] [" + paymentMtdCode + "]: "
				+ useHolidayTableIndForFiBusinessDay);

		String satIsHolidayIndForFiBusinessDayKey = replaceFiPropertyKey(
				AppPropertyNames.SAT_IS_HOLIDAY_INDICATOR_FI_CREDIT_DAY_FORMAT_PROPERTY, paymentMtdCode, fiCode);

		boolean satIsHolidayIndForFiBusinessDay = "true"
				.equalsIgnoreCase(getRuntimeProperties().getProperty(satIsHolidayIndForFiBusinessDayKey, "false"));

		logDebug("satIsHolidayIndForFiBusinessDay [" + fiCode + "] [" + paymentMtdCode + "]: "
				+ satIsHolidayIndForFiBusinessDay);

		Calendar tmpCal = Calendar.getInstance();
		tmpCal.setTime(cal.getTime());

		if (useHolidayTableIndForFiBusinessDay) {
			//Subtract holiday days
			List<String> holidays = getPublicHoliday();
			logDebug("Holidays are : " + holidays);

			while (true) {
				String tmpDayStr = SHORT_DATE_FORMATTER.format(tmpCal.getTime());
				if (holidays.contains(tmpDayStr) || !checkFiBusinessDay(fiCode, paymentMtdCode, tmpCal)
						|| SUNDAY_IN_WEEK_FORMAT
								.equalsIgnoreCase(DAY_IN_WEEK_PART_FORMATTER.format(tmpCal.getTime()).toUpperCase())
						|| (satIsHolidayIndForFiBusinessDay && SATURDAY_IN_WEEK_FORMAT
								.equalsIgnoreCase(DAY_IN_WEEK_PART_FORMATTER.format(tmpCal.getTime()).toUpperCase()))) {
					tmpCal.add(Calendar.DATE, -1);
				} else {
					break;
				}
			}
		} else {
			while (true) {
				if (!checkFiBusinessDay(fiCode, paymentMtdCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, -1);
				} else {
					break;
				}
			}
		}

		cal.setTime(tmpCal.getTime());
	}

	private void subtractPublicHolidayDays(String applicationID, String branchCode, Calendar cal) throws Exception {
		boolean useHolidayTableIndForDeptBusinessDay = "true".equalsIgnoreCase(getRuntimeProperties()
				.getProperty(AppPropertyNames.USE_HOLIDAY_TABLE_INDICATOR_DEPT_BUSINESS_DAY_PROPERTY, "true"));

		logDebug("useHolidayTableIndForDeptBusinessDay : " + useHolidayTableIndForDeptBusinessDay);

		Calendar tmpCal = Calendar.getInstance();
		tmpCal.setTime(cal.getTime());

		if (useHolidayTableIndForDeptBusinessDay) {
			//Subtract holiday days
			List<String> holidays = getPublicHoliday();
			logDebug("Holidays are : " + holidays);

			while (true) {
				String tmpDayStr = SHORT_DATE_FORMATTER.format(tmpCal.getTime());
				if (holidays.contains(tmpDayStr) || !checkDeptBusinessDay(applicationID, branchCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, -1);
				} else {
					break;
				}
			}
		} else {
			while (true) {
				if (!checkDeptBusinessDay(applicationID, branchCode, tmpCal)) {
					tmpCal.add(Calendar.DATE, -1);
				} else {
					break;
				}
			}
		}

		cal.setTime(tmpCal.getTime());
	}

	private String replaceFiPropertyKey(String propertyKey, String paymentMtdCode, String fiCode) throws Exception {
		return (new MessageFormat(propertyKey))
				.format(new String[] { fiCode, paymentMtdCode }, new StringBuffer(), null).toString();
	}
	//private method(s) -- END

	//private data member(s) -- BEGIN
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	private final static String SELECT_PUBLIC_HOLIDAY_JPQL = "SELECT ph FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPublicHoliday ph ORDER BY ph.holidayDay ASC";

	private final static String SELECT_DEPT_CUTOFF_BY_APP_ID_BRANCH_CODE_JPQL = "SELECT deptCutoff FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrDeptCutoff deptCutoff WHERE deptCutoff.appId = :appId AND deptCutoff.appBranchCode = :appBranchCode ORDER BY deptCutoff.batchId ASC";

	private final static String SELECT_FI_CUTOFF_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL = "SELECT fiCutoff FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFiCutoff fiCutoff WHERE fiCutoff.fiCode = :fiCode AND fiCutoff.paymentMtdCode = :paymentMtdCode ORDER BY fiCutoff.batchId ASC";

	private final static String SELECT_PAYMENT_CREDIT_DAY_RANGE_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL = "SELECT fi.fiCreditDayRange FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFi fi WHERE fi.fiCode = :fiCode AND fi.paymentMtdCode = :paymentMtdCode";

	private final static String SELECT_FI_BY_FI_CODE_PAYMENT_MTD_CODE_JPQL = "SELECT DISTINCT fi.fiCode, fi.fiName FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFi fi";

	private final static String SELECT_ALL_FI_JPQL = "SELECT DISTINCT fi.fiCode, fi.fiName FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFi fi ORDER BY fi.fiName";

	private final static String SELECT_PAYMENT_METHOD_BY_FI_JPQL = "SELECT DISTINCT payMtd.paymentMtdCode, payMtd.paymentMtdName FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPayMtd payMtd WHERE payMtd.fiCode = :fiCode ORDER BY payMtd.paymentMtdName";

	private final static String SELECT_APPLICATION_PROPERTIES_VALUE_BY_APP_ID_JPQL = "SELECT appProperties.propValue FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrAppProperties appProperties WHERE appProperties.appId = :appId AND appProperties.appBranchCode = :appBranchCode AND appProperties.propKey = :propKey";

	private final static String SELECT_MERCHANT_PROPERTIES_VALUE_BY_MERCHANT_ID_JPQL = "SELECT merchantProperties.propValue FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchantProperties merchantProperties WHERE merchantProperties.paymentMtdCode = :paymentMtdCode AND merchantProperties.fiCode = :fiCode AND merchantProperties.merchantId = :merchantId AND merchantProperties.propKey = :propKey";

	private final static String SELECT_MERCHANT_PROPERTIES_VALUES_BY_MERCHANT_ID_JPQL = "SELECT merchantProperties.propKey, merchantProperties.propValue FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchantProperties merchantProperties WHERE merchantProperties.paymentMtdCode = :paymentMtdCode AND merchantProperties.fiCode = :fiCode AND merchantProperties.merchantId = :merchantId";

	private final static String SELECT_RECON_ACTIVE_APPLICATION_LIST_JPQL = "SELECT appProperties.appId, appProperties.appBranchCode FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrAppProperties appProperties WHERE appProperties.propKey = :propKey AND appProperties.propValue = :propValue";

	private final static String SELECT_RECON_ACTIVE_MERCHANT_LIST_JPQL = "SELECT merchantProperties FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchantProperties merchantProperties WHERE merchantProperties.fiCode = :fiCode AND merchantProperties.paymentMtdCode = :paymentMtdCode AND merchantProperties.propKey = :propKey AND merchantProperties.propValue = :propValue";

	private final static String SELECT_APPLICATION_LIST_BY_MERCHANT_ID_JPQL = "SELECT merchant.appId, merchant.appBranchCode FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchant merchant WHERE merchant.fiCode = :fiCode AND merchant.paymentMtdCode = :paymentMtdCode AND merchant.merchantId = :merchantId";

	private final static String SELECT_JPQL_PARAMETER_FI_CODE = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_APP_ID = "appId";
	private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE = "appBranchCode";
	private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID = "merchantId";
	private final static String SELECT_JPQL_PARAMETER_PROP_KEY = "propKey";
	private final static String SELECT_JPQL_PARAMETER_PROP_VALUE = "propValue";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE_LIST = "fiCodeList";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE_LIST = "paymentMtdCodeList";

	private final static String SUNDAY_IN_WEEK_FORMAT = "SUN";
	private final static String SATURDAY_IN_WEEK_FORMAT = "SAT";

	private final static String SHORT_DATE_FORMAT = "yyyyMMdd";

	private final DateFormat SHORT_DATE_FORMATTER = new SimpleDateFormat(SHORT_DATE_FORMAT);

	private final DateFormat DATETIME_PART_FORMATTER = new SimpleDateFormat("yyyyMMddHHmmss", Locale.ENGLISH);

	private final DateFormat DATE_PART_FORMATTER = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

	private final DateFormat DAY_IN_WEEK_PART_FORMATTER = new SimpleDateFormat("EEE", Locale.ENGLISH);

	//Stores public holiday list
	private static List<String> publicHolidayCache = Collections.synchronizedList(new ArrayList<String>());

	//Stores departmental cutoff time list of each application
	private static Map<String, List<PrDeptCutoff>> deptCutoffCache = Collections
			.synchronizedMap(new HashMap<String, List<PrDeptCutoff>>());

	//Stores fi cutoff time list of each financial institution
	private static Map<String, List<PrFiCutoff>> fiCutoffCache = Collections
			.synchronizedMap(new HashMap<String, List<PrFiCutoff>>());

	private static Map<String, Integer> dayInWeekMap = Collections.synchronizedMap(new HashMap<String, Integer>());
	//private constant(s) -- END

	static {
		dayInWeekMap.put("SUN", Integer.valueOf(1));
		dayInWeekMap.put("MON", Integer.valueOf(2));
		dayInWeekMap.put("TUE", Integer.valueOf(3));
		dayInWeekMap.put("WED", Integer.valueOf(4));
		dayInWeekMap.put("THU", Integer.valueOf(5));
		dayInWeekMap.put("FRI", Integer.valueOf(6));
		dayInWeekMap.put("SAT", Integer.valueOf(7));
	}

	

 
	
}
