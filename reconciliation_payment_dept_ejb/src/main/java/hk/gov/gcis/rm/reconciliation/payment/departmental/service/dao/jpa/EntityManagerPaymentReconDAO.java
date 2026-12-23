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

import java.util.Date;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrRefundLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrUnreconFiRec;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconErrorStatus;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconProcessStatus;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconStatus;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of payment recon data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.5  2017/06/16 06:47:03  shing
 * fixed javadoc
 *
 * Revision 1.4  2014/02/27 08:23:32  lawman
 * *** empty log message ***
 *
 * Revision 1.3  2014/02/24 08:29:52  lawman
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
public class EntityManagerPaymentReconDAO extends EntityManagerPaymentReconCommonDAO implements IPaymentReconDAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	public EntityManagerPaymentReconDAO() {
		super();
	}

	/**
	 * Create or update the recon log.
	 *
	 * @param reconLog Recon log details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateReconLog(PrReconLog reconLog) throws Exception {
		logInfo("createOrUpdateReconLog [" + reconLog.getFiFileId() + "] status [" + reconLog.getStatus()
				+ "] totalReconciledCount [" + reconLog.getReconciledCount().intValue() + "] totalUnreconciledCount ["
				+ reconLog.getUnreconciledCount().intValue() + "] totalExceptionCount ["
				+ reconLog.getExceptionCount().intValue() + "]");

		try {
			TypedQuery<PrReconLog> query = m_entityManager.createQuery(SELECT_RECON_LOG_BY_FI_FILE_ID_JPQL,
					PrReconLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, reconLog.getFiFileId());

			List<PrReconLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrReconLog reconLogLocal = result.get(0);
				reconLogLocal.setEndDt(null);
				reconLogLocal.setStatus(reconLog.getStatus());

				m_entityManager.flush();
				m_entityManager.detach(reconLogLocal);
			} else {
				m_entityManager.persist(reconLog);
				m_entityManager.flush();
				m_entityManager.detach(reconLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateReconLog", e1);
			throw e1;
		}
	}

	/**
	 * Update the recon process status.
	 *
	 * @param fiFileID Fi file ID
	 * @param processStatus Recon process log status
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateReconLogStatus(String fiFileID, String processStatus) throws Exception {
		logInfo("updateReconLogStatus [" + fiFileID + "] processStatus [" + processStatus + "]");

		try {
			TypedQuery<PrReconLog> query = m_entityManager.createQuery(SELECT_RECON_LOG_BY_FI_FILE_ID_JPQL,
					PrReconLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileID);

			List<PrReconLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrReconLog reconLog = result.get(0);

				//If process is completed, should check if the unreconciled count is zero
				if (IReconProcessStatus.COMPLETED.equals(processStatus)) {
					if (reconLog.getUnreconciledCount().intValue() == 0) {
						reconLog.setStatus(processStatus);
						reconLog.setEndDt(new Date());
					}
					//If the reconciled, unreconciled and exception count is zero, that means there is no records on this detail file
					//Then, mark the recon status to COMPLETED rather than ACKED
				} else if (IReconProcessStatus.ACKED.equals(processStatus)) {
					if (reconLog.getReconciledCount().intValue() == 0 && reconLog.getUnreconciledCount().intValue() == 0
							&& reconLog.getExceptionCount().intValue() == 0) {
						logInfo("updateReconLogStatus: no record found on this file set [" + fiFileID
								+ "] mark status to [" + IReconProcessStatus.COMPLETED + "]");
						reconLog.setStatus(IReconProcessStatus.COMPLETED);
						reconLog.setEndDt(new Date());
					} else
						reconLog.setStatus(processStatus);
				} else
					reconLog.setStatus(processStatus);

				m_entityManager.flush();
				m_entityManager.detach(reconLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in updateReconLogStatus", e1);
			throw e1;
		}
	}

	/**
	 * Update the payment recon summary count for each fi file (the record count is retrieved in database).
	 *
	 * @param fiFileID Fi file ID
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePaymentReconLogCount(String fiFileID) throws Exception {
		logInfo("updatePaymentReconLogCount [" + fiFileID + "]");

		try {
			int totalReconciledCount = 0;
			int totalUnreconciledCount = 0;
			int totalExceptionCount = 0;

			//unreconciled fi count
			TypedQuery<Number> query = m_entityManager.createQuery(SELECT_UNRECON_FI_COUNT_BY_FI_FILE_ID_JPQL,
					Number.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileID);

			List<Number> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				Number totalUnreconciledCountObj = result.get(0);
				totalUnreconciledCount = totalUnreconciledCountObj.intValue();
			}

			logInfo("updatePaymentReconLogCount [" + fiFileID + "] totalUnreconciledCount [" + totalUnreconciledCount
					+ "]");

			//exception fi count
			query = m_entityManager.createQuery(SELECT_EXCEPTION_FI_COUNT_BY_FI_FILE_ID_JPQL, Number.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileID);

			result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				Number totalExceptionCountObj = result.get(0);
				totalExceptionCount = totalExceptionCountObj.intValue();
			}

			logInfo("updatePaymentReconLogCount [" + fiFileID + "] totalExceptionCount [" + totalExceptionCount + "]");

			//reconciled fi count
			query = m_entityManager.createQuery(SELECT_RECON_FI_COUNT_BY_FI_FILE_ID_JPQL, Number.class);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileID);

			result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				Number totalReconciledAndExceptionCountObj = result.get(0);
				totalReconciledCount = totalReconciledAndExceptionCountObj.intValue() - totalExceptionCount;
			}

			logInfo("updatePaymentReconLogCount [" + fiFileID + "] totalReconciledCount [" + totalReconciledCount
					+ "]");

			//Update recon log count
			TypedQuery<PrReconLog> query2 = m_entityManager.createQuery(SELECT_RECON_LOG_BY_FI_FILE_ID_JPQL,
					PrReconLog.class);
			query2.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileID);

			List<PrReconLog> result2 = query2.setMaxResults(1).getResultList();

			if (result2 != null && result2.size() > 0) {
				PrReconLog reconLog = result2.get(0);
				reconLog.setReconciledCount(Integer.valueOf(totalReconciledCount));
				reconLog.setUnreconciledCount(Integer.valueOf(totalUnreconciledCount));
				reconLog.setExceptionCount(Integer.valueOf(totalExceptionCount));

				m_entityManager.flush();
				m_entityManager.detach(reconLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in updatePaymentReconLogCount", e1);
			throw e1;
		}
	}

	/**
	 * Create or update unreconciled fi record.
	 *
	 * @param unreconFiRecs Unreconciled fi record details.
	 *
	 * @return A boolean indicating whether the fi record is newly created is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean createOrUpdateUnreconFiRecord(PrUnreconFiRec unreconFiRecs) throws Exception {
		logDebug("createOrUpdateUnreconFiRecord paymentMtdCode [" + unreconFiRecs.getPaymentMtdCode() + "] fiCode ["
				+ unreconFiRecs.getFiCode() + "] merchantId [" + unreconFiRecs.getMerchantId() + "] fiLinkKey ["
				+ unreconFiRecs.getFiLinkKey() + "]");

		try {
			TypedQuery<PrUnreconFiRec> query = m_entityManager.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL,
					PrUnreconFiRec.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, unreconFiRecs.getPaymentMtdCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, unreconFiRecs.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, unreconFiRecs.getMerchantId());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, unreconFiRecs.getFiLinkKey());

			List<PrUnreconFiRec> result = query.setMaxResults(1).getResultList();

			boolean isNew = true;

			//If unrecon fi record already exists
			if (result != null && result.size() > 0) {
				//Update unrecon fi record
				PrUnreconFiRec unreconFiRecLocal = result.get(0);
				unreconFiRecLocal.setPaymentMtdCode(unreconFiRecs.getPaymentMtdCode());
				unreconFiRecLocal.setFiCode(unreconFiRecs.getFiCode());
				unreconFiRecLocal.setMerchantId(unreconFiRecs.getMerchantId());
				unreconFiRecLocal.setFiLinkKey(unreconFiRecs.getFiLinkKey());
				unreconFiRecLocal.setFiFileId(unreconFiRecs.getFiFileId());
				unreconFiRecLocal.setPaymentAmt(unreconFiRecs.getPaymentAmt());
				unreconFiRecLocal.setPaymentStatus(unreconFiRecs.getPaymentStatus());
				unreconFiRecLocal.setSettlementDate(unreconFiRecs.getSettlementDate());
				unreconFiRecLocal.setFiTranDt(unreconFiRecs.getFiTranDt());
				unreconFiRecLocal.setFiTraceKey(unreconFiRecs.getFiTraceKey());
				unreconFiRecLocal.setDeleteFlag(unreconFiRecs.getDeleteFlag());
				unreconFiRecLocal.setCommissionFlag(unreconFiRecs.getCommissionFlag());

				//Delete excp fi record
				TypedQuery<PrReconExcpLog> query2 = m_entityManager
						.createQuery(SELECT_RECON_EXCP_LOG_BY_FI_LINK_KEY_JPQL, PrReconExcpLog.class);
				query2.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, unreconFiRecs.getPaymentMtdCode());
				query2.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, unreconFiRecs.getFiCode());
				query2.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, unreconFiRecs.getMerchantId());
				query2.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, unreconFiRecs.getFiLinkKey());

				List<PrReconExcpLog> result2 = query2.setMaxResults(1).getResultList();

				if (result2 != null && result2.size() > 0) {
					PrReconExcpLog reconExcpLogLocal = result2.get(0);
					m_entityManager.remove(reconExcpLogLocal);
				}

				//Update psdr status to pending
				TypedQuery<PrPsdr> query3 = m_entityManager.createQuery(SELECT_PSDR_BY_FI_LINK_KEY_JPQL, PrPsdr.class);
				query3.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, unreconFiRecs.getPaymentMtdCode());
				query3.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, unreconFiRecs.getFiCode());
				query3.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, unreconFiRecs.getMerchantId());
				query3.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, unreconFiRecs.getFiLinkKey());

				List<PrPsdr> result3 = query3.setMaxResults(1).getResultList();

				PrPsdr psdrLocal = null;
				if (result3 != null && result3.size() > 0) {
					psdrLocal = result3.get(0);
					psdrLocal.setReconStatus(IReconStatus.PENDING);
					psdrLocal.setReconFiFileId(null);
					psdrLocal.setFiTranDt(null);
					psdrLocal.setSettlementDate(null);
					psdrLocal.setDeptBusDate(null);
					psdrLocal.setPaymentCreditDate(null);
				}

				m_entityManager.flush();
				m_entityManager.detach(unreconFiRecLocal);
				if (psdrLocal != null) {
					m_entityManager.detach(psdrLocal);
				}

				isNew = false;
			} else {
				m_entityManager.persist(unreconFiRecs);
				m_entityManager.flush();
				m_entityManager.detach(unreconFiRecs);
			}

			return isNew;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateUnreconFiRecord", e1);
			throw e1;
		}
	}

	/**
	 * Batch delete fi records (logical delete) in unreconciled table.
	 *
	 * @param reconciledRecords Reconciled records
	 * @param mismatchRecords Mismatched records
	 * @param notInPSDRRecords fi records without PSDR
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void deleteUnreconFiRecordByBatch(List<PaymentReconRecord> reconciledRecords,
			List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInPSDRRecords) throws Exception {
		logInfo("deleteUnreconFiRecordByBatch reconciledRecords [" + reconciledRecords.size() + "] mismatchRecords ["
				+ mismatchRecords.size() + "] notInPSDRRecords [" + notInPSDRRecords.size() + "]");

		String paymentMtdCode = null;
		String fiCode = null;

		try {
			// recon success transaction, commission flag will be 'Y'
			for (int i = 0; i < reconciledRecords.size(); i++) {
				PaymentReconRecord reconciledRecord = reconciledRecords.get(i);

				if (i == 0) {
					paymentMtdCode = (String) reconciledRecord
							.getFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE);
					fiCode = (String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_CODE);
				}

				TypedQuery<PrUnreconFiRec> query = m_entityManager
						.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL, PrUnreconFiRec.class);
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
				query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID,
						(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
				query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY,
						(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));

				List<PrUnreconFiRec> result = query.getResultList();

				if (result != null && result.size() > 0) {
					PrUnreconFiRec unreconFiRec = result.get(0);
					unreconFiRec.setDeleteFlag(Character.valueOf('Y'));
					unreconFiRec.setCommissionFlag(Character.valueOf('Y'));
					m_entityManager.flush();
					m_entityManager.detach(unreconFiRec);
				}
			}

			// for errorous transaction, commission flag will be 'N'
			for (int i = 0; i < mismatchRecords.size(); i++) {
				PaymentReconRecord[] mismatchRecordPair = mismatchRecords.get(i);
				PaymentReconRecord mismatchRecordsFromFI = mismatchRecordPair[0];

				if (i == 0) {
					paymentMtdCode = (String) mismatchRecordsFromFI
							.getFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE);
					fiCode = (String) mismatchRecordsFromFI.getFieldValue(PaymentReconRecord.KEY_FI_CODE);
				}

				TypedQuery<PrUnreconFiRec> query = m_entityManager
						.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL, PrUnreconFiRec.class);
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
				query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID,
						(String) mismatchRecordsFromFI.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
				query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY,
						(String) mismatchRecordsFromFI.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));

				List<PrUnreconFiRec> result = query.getResultList();

				if (result != null && result.size() > 0) {
					PrUnreconFiRec unreconFiRec = result.get(0);
					unreconFiRec.setDeleteFlag(Character.valueOf('Y'));
					unreconFiRec.setCommissionFlag(Character.valueOf('N'));
					m_entityManager.flush();
					m_entityManager.detach(unreconFiRec);
				}
			}

			for (int i = 0; i < notInPSDRRecords.size(); i++) {
				PaymentReconRecord notInPSDRRecord = notInPSDRRecords.get(i);

				if (i == 0) {
					paymentMtdCode = (String) notInPSDRRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE);
					fiCode = (String) notInPSDRRecord.getFieldValue(PaymentReconRecord.KEY_FI_CODE);
				}

				TypedQuery<PrUnreconFiRec> query = m_entityManager
						.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL, PrUnreconFiRec.class);
				query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
				query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
				query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID,
						(String) notInPSDRRecord.getFieldValue(PaymentReconRecord.KEY_MERCHANT_ID));
				query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY,
						(String) notInPSDRRecord.getFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY));

				List<PrUnreconFiRec> result = query.getResultList();

				if (result != null && result.size() > 0) {
					PrUnreconFiRec unreconFiRec = result.get(0);
					unreconFiRec.setDeleteFlag(Character.valueOf('Y'));
					unreconFiRec.setCommissionFlag(Character.valueOf('N'));
					m_entityManager.flush();
					m_entityManager.detach(unreconFiRec);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in deleteUnreconFiRecordByBatch", e1);
			throw e1;
		}
	}

	/**
	 * Get fi records in unreconciled table for payment reconciliation.
	 *
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Fi code
	 *
	 * @return List of fi records in unreconciled table is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrUnreconFiRec> getUnreconFiRecordsByPaymentMtdFiCode(String paymentMtdCode, String fiCode)
			throws Exception {

		logInfo("getUnreconFiRecordsByPaymentMtdFiCode paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode
				+ "]");

		List<PrUnreconFiRec> result = null;

		try {
			TypedQuery<PrUnreconFiRec> query = m_entityManager
					.createQuery(SELECT_UNRECON_FI_RECORD_BY_PAYMENT_MTD_FI_CODE_JPQL, PrUnreconFiRec.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			result = query.getResultList();

			logInfo("getUnreconFiRecordsByPaymentMtdFiCode paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode
					+ "] result count [" + result.size() + "]");
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getUnreconFiRecordsByPaymentMtdFiCode", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Get last reconciled record's transaction datetime.
	 *
	 * @return Last reconciled record's transaction datetime is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getLastReconRecTxDt(String paymentMtdCode, String fiCode) throws Exception {

		logInfo("getLastReconRecTxDt paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode + "]");

		List<Date> result = null;

		try {
			TypedQuery<Date> query = m_entityManager.createQuery(SELECT_LAST_RECON_REC_TX_DT_JPQL, Date.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getLastReconRecTxDt", e1);
			throw e1;
		}

		Date lastReconRecTxDt;
		if (result == null || result.size() == 0) {
			lastReconRecTxDt = null;
		} else {
			lastReconRecTxDt = result.get(0);
		}

		logInfo("getLastReconRecTxDt paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode + "] lastReconRecTxDt ["
				+ lastReconRecTxDt + "]");
		return lastReconRecTxDt;
	}

	/**
	 * Create or update the recon exception log.
	 *
	 * @param reconExcpLog Recon exception log details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateReconExcpLog(PrReconExcpLog reconExcpLog) throws Exception {

		logInfo("createOrUpdateReconExcpLog paymentMtdCode [" + reconExcpLog.getPaymentMtdCode() + "] fiCode ["
				+ reconExcpLog.getFiCode() + "] merchantId [" + reconExcpLog.getMerchantId() + "] fiLinkKey ["
				+ reconExcpLog.getFiLinkKey() + "] errorType [" + reconExcpLog.getErrorType() + "]");

		try {
			TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(SELECT_RECON_EXCP_LOG_BY_FI_LINK_KEY_JPQL,
					PrReconExcpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, reconExcpLog.getPaymentMtdCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, reconExcpLog.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, reconExcpLog.getMerchantId());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, reconExcpLog.getFiLinkKey());

			List<PrReconExcpLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrReconExcpLog reconExcpLogLocal = result.get(0);
				reconExcpLogLocal.setAppRefId(reconExcpLog.getAppRefId());
				reconExcpLogLocal.setDrPaymentAmt(reconExcpLog.getDrPaymentAmt());
				reconExcpLogLocal.setDrPaymentStatus(reconExcpLog.getDrPaymentStatus());
				reconExcpLogLocal.setErrorType(reconExcpLog.getErrorType());
				reconExcpLogLocal.setFiFileId(reconExcpLog.getFiFileId());
				reconExcpLogLocal.setFiPaymentAmt(reconExcpLog.getFiPaymentAmt());
				reconExcpLogLocal.setFiPaymentStatus(reconExcpLog.getFiPaymentStatus());
				reconExcpLogLocal.setPaymentId(reconExcpLog.getPaymentId());
				reconExcpLogLocal.setSettlementDate(reconExcpLog.getSettlementDate());
				reconExcpLogLocal.setPaymentCreditDate(reconExcpLog.getPaymentCreditDate());
				reconExcpLogLocal.setFiTraceKey(reconExcpLog.getFiTraceKey());
				reconExcpLogLocal.setFiTranDt(reconExcpLog.getFiTranDt());
				reconExcpLogLocal.setCurrencyCode(reconExcpLog.getCurrencyCode());
				reconExcpLogLocal.setManualReconStatus(reconExcpLog.getManualReconStatus());
				reconExcpLogLocal.setManualReconBy(reconExcpLog.getManualReconBy());
				reconExcpLogLocal.setManualReconDt(reconExcpLog.getManualReconDt());
				reconExcpLogLocal.setErrorParty(reconExcpLog.getErrorParty());
				reconExcpLogLocal.setRefundByBD(reconExcpLog.getRefundByBD());
				reconExcpLogLocal.setCommissionFlag(reconExcpLog.getCommissionFlag());
				reconExcpLogLocal.setRemarks(reconExcpLog.getRemarks());

				m_entityManager.flush();
				m_entityManager.detach(reconExcpLogLocal);
			} else {
				m_entityManager.persist(reconExcpLog);
				m_entityManager.flush();
				m_entityManager.detach(reconExcpLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateReconExcpLog", e1);
			throw e1;
		}
	}

	/**
	 * Get recon exception logs by criteria.
	 *
	 * @param criteria Criteria used to retrieve the exception log
	 *
	 * @return List of recon exception logs is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getReconExcpLogsByCriteria(PaymentManualReconCriteria criteria) throws Exception {
		List<PrReconExcpLog> result = null;

		try {
			String jpql = SELECT_RECON_EXCP_LOGS_BY_CRITERIA_JPQL;
			if (criteria.getErrorType() != null && !"".equals(criteria.getErrorType())) {
				jpql += " AND reconExcpLog.errorType = :errorType";
			}
			if ("Y".equalsIgnoreCase(criteria.getManualReconStatus())
					|| "N".equalsIgnoreCase(criteria.getManualReconStatus())) {
				jpql += " AND reconExcpLog.manualReconStatus = :manualReconStatus";
			}
			if (criteria.getTxDateFrom() != null && criteria.getTxDateTo() != null) {
				jpql += " AND (reconExcpLog.fiTranDt >= :tranDtFrom AND reconExcpLog.fiTranDt < :tranDtTo)";
			}
			if (criteria.getMerchantID() != null && !"".equals(criteria.getMerchantID())) {
				jpql += " AND reconExcpLog.merchantId = :merchantId";
			}
			jpql += " ORDER BY reconExcpLog.merchantId, reconExcpLog.fiTranDt";

			TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(jpql, PrReconExcpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			if (criteria.getErrorType() != null && !"".equals(criteria.getErrorType())) {
				query.setParameter(SELECT_JPQL_PARAMETER_ERROR_TYPE, criteria.getErrorType());
			}

			if ("Y".equalsIgnoreCase(criteria.getManualReconStatus())
					|| "N".equalsIgnoreCase(criteria.getManualReconStatus())) {
				query.setParameter(SELECT_JPQL_PARAMETER_MANUAL_RECON_STATUS,
						"Y".equalsIgnoreCase(criteria.getManualReconStatus()) ? Character.valueOf('Y')
								: Character.valueOf('N'));
			}

			if (criteria.getMerchantID() != null && !"".equals(criteria.getMerchantID())) {
				query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			}

			if (criteria.getTxDateFrom() != null && criteria.getTxDateTo() != null) {
				query.setParameter(SELECT_JPQL_PARAMETER_TRAN_DT_FROM, criteria.getTxDateFrom(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_TRAN_DT_TO, criteria.getTxDateTo(), TIMESTAMP);
			}

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getReconExcpLogsByCrtieria", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Get recon exception logs by record key fields.
	 *
	 * @param key Payment recon record key fields
	 *
	 * @return List of recon exception logs is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrReconExcpLog> getReconExcpLogByRecordKey(PaymentReconRecordKey key) throws Exception {

		List<PrReconExcpLog> result = null;

		try {
			TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(SELECT_RECON_EXCP_LOG_BY_RECORD_KEY_JPQL,
					PrReconExcpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getReconExcpLogByRecordKey", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Mark the recon exception record as manually reconciled.
	 *
	 * @param key Payment recon record key fields.
	 * @param errorParty Party responsible for the exception.
	 * @param refundByBD Refund by BD indicator.
	 * @param remarks Remarks filled in for this manual reconciled record.
	 * @param manualReconBy Person to perform manual reconciliation.
	 * @param commissionFlag Included in commission calculation indicator.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void markManualReconciledStatus(PaymentReconRecordKey key, String errorParty, String refundByBD,
			String remarks, String manualReconBy, String commissionFlag) throws Exception {
		try {
			TypedQuery<PrReconExcpLog> query = m_entityManager.createQuery(SELECT_RECON_EXCP_LOG_BY_FI_LINK_KEY_JPQL,
					PrReconExcpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			List<PrReconExcpLog> result = query.setMaxResults(1).getResultList();

			//Update manual recon status, recon date and remark
			if (result != null && result.size() > 0) {
				PrReconExcpLog reconExcpLog = result.get(0);
				reconExcpLog.setErrorParty(errorParty);
				reconExcpLog.setRefundByBD("Y".equalsIgnoreCase(refundByBD) ? Character.valueOf('Y') : Character.valueOf('N'));
				reconExcpLog.setCommissionFlag(
						"Y".equalsIgnoreCase(commissionFlag) ? Character.valueOf('Y') : Character.valueOf('N'));
				reconExcpLog.setRemarks(remarks.getBytes("utf-8"));
				reconExcpLog.setManualReconStatus(Character.valueOf('Y'));
				reconExcpLog.setManualReconDt(new Date());
				reconExcpLog.setManualReconBy(manualReconBy);

				m_entityManager.flush();
				m_entityManager.detach(reconExcpLog);
			}

			TypedQuery<PrPsdr> query2 = m_entityManager.createQuery(SELECT_PSDR_BY_FI_LINK_KEY_JPQL, PrPsdr.class);
			query2.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query2.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query2.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query2.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			List<PrPsdr> result2 = query2.setMaxResults(1).getResultList();

			//set psdr recon status as manual reconciled (if exists)
			if (result2 != null && result2.size() > 0) {
				PrPsdr psdr = result2.get(0);
				psdr.setReconStatus(IReconStatus.MANUAL_RECONCILED);

				m_entityManager.flush();
				m_entityManager.detach(psdr);
			}

			//update commission flag
			TypedQuery<PrUnreconFiRec> query3 = m_entityManager
					.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL, PrUnreconFiRec.class);
			query3.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query3.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query3.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query3.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			List<PrUnreconFiRec> result3 = query3.getResultList();

			if (result3 != null) {
				for (PrUnreconFiRec unreconFiRec : result3) {
					unreconFiRec.setCommissionFlag(
							"Y".equalsIgnoreCase(commissionFlag) ? Character.valueOf('Y') : Character.valueOf('N'));
					m_entityManager.flush();
					m_entityManager.detach(unreconFiRec);
				}
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in markManualReconciledStatus", e1);
			throw e1;
		}
	}

	/**
	 * Retrieve refund records by criteria.
	 *
	 * @param criteria Criteria for retrieving refund record.
	 *
	 * @return List of exception record satisfying the criteria is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrRefundLog> getRefundLogsByCriteria(PaymentRefundCriteria criteria) throws Exception {
		List<PrRefundLog> result = null;
		try {
			String jpql = SELECT_REFUND_LOGS_BY_CRITERIA_JPQL;
			if ("Y".equalsIgnoreCase(criteria.getRefundStatus()) || "N".equalsIgnoreCase(criteria.getRefundStatus())) {
				jpql += " AND refundLog.refundStatus = :refundStatus";
			}
			if (criteria.getMerchantID() != null && !"".equals(criteria.getMerchantID())) {
				jpql += " AND refundLog.merchantId = :merchantId";
			}
			if (criteria.getTxDateFrom() != null && criteria.getTxDateTo() != null) {
				jpql += " AND (refundLog.fiTranDt >= :tranDtFrom AND refundLog.fiTranDt < :tranDtTo)";
			}
			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				jpql += " AND (refundLog.refundAckDate >= :refundAckDateFrom AND refundLog.refundAckDate < :refundAckDateTo)";
			}
			jpql += " ORDER BY refundLog.merchantId, refundLog.fiTranDt";

			TypedQuery<PrRefundLog> query = m_entityManager.createQuery(jpql, PrRefundLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, criteria.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, criteria.getFiCode());

			if ("Y".equalsIgnoreCase(criteria.getRefundStatus()) || "N".equalsIgnoreCase(criteria.getRefundStatus())) {
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_STATUS,
						"Y".equalsIgnoreCase(criteria.getRefundStatus()) ? Character.valueOf('Y') : Character.valueOf('N'));
			}
			if (criteria.getMerchantID() != null && !"".equals(criteria.getMerchantID())) {
				query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, criteria.getMerchantID());
			}

			if (criteria.getTxDateFrom() != null && criteria.getTxDateTo() != null) {
				query.setParameter(SELECT_JPQL_PARAMETER_TRAN_DT_FROM, criteria.getTxDateFrom(), TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_TRAN_DT_TO, criteria.getTxDateTo(), TIMESTAMP);
			}

			if (criteria.getRefundAckDateFrom() != null && criteria.getRefundAckDateTo() != null) {
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM, criteria.getRefundAckDateFrom(),
						TIMESTAMP);
				query.setParameter(SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO, criteria.getRefundAckDateTo(), TIMESTAMP);
			}
			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getRefundLogsByCriteria", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Retrieve a refund record by key fields (payment method code, fi code, fi link key and merchant ID).
	 *
	 * @param key Payment refund record key fields.
	 *
	 * @return The refund record is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrRefundLog> getRefundLogByRecordKey(PaymentReconRecordKey key) throws Exception {
		List<PrRefundLog> result = null;
		try {
			TypedQuery<PrRefundLog> query = m_entityManager.createQuery(SELECT_REFUND_LOG_BY_RECORD_KEY_JPQL,
					PrRefundLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getReconExcpLogByRecordKey", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Create or update the refund record.
	 *
	 * @param refundLog Payment refund record details
	 *
	 * @return A boolean indicating whether the refund record is newly created is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean createOrUpdateRefundLog(PrRefundLog refundLog) throws Exception {
		try {
			TypedQuery<PrRefundLog> query = m_entityManager.createQuery(SELECT_REFUND_LOG_BY_FI_LINK_KEY_JPQL,
					PrRefundLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, refundLog.getPaymentMtdCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, refundLog.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, refundLog.getMerchantId());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, refundLog.getFiLinkKey());

			List<PrRefundLog> result = query.setMaxResults(1).getResultList();

			boolean isNew = true;

			//If refund record already exists
			if (result != null && result.size() > 0) {
				PrRefundLog refundLogLocal = result.get(0);
				refundLogLocal.setPaymentMtdCode(refundLog.getPaymentMtdCode());
				refundLogLocal.setFiCode(refundLog.getFiCode());
				refundLogLocal.setMerchantId(refundLog.getMerchantId());
				refundLogLocal.setFiLinkKey(refundLog.getFiLinkKey());
				// only update the following fields
				refundLogLocal.setPaymentAmt(refundLog.getPaymentAmt());
				refundLogLocal.setRefundStatus(refundLog.getRefundStatus());
				refundLogLocal.setRefundBy(refundLog.getRefundBy());
				refundLogLocal.setRefundAckDate(refundLog.getRefundAckDate());
				refundLogLocal.setRemarks(refundLog.getRemarks());

				m_entityManager.flush();
				m_entityManager.detach(refundLogLocal);

				isNew = false;
			} else {
				m_entityManager.persist(refundLog);
				m_entityManager.flush();
				m_entityManager.detach(refundLog);
			}

			return isNew;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateRefundLog", e1);
			throw e1;
		}
	}

	/**
	 * Get unrecon fi rec by record key fields.
	 *
	 * @param key Payment recon record key fields
	 *
	 * @return List of unrecon fi rec is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrUnreconFiRec> getUnreconFiRecordByRecordKey(PaymentReconRecordKey key) throws Exception {
		List<PrUnreconFiRec> result = null;
		try {
			TypedQuery<PrUnreconFiRec> query = m_entityManager.createQuery(SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL,
					PrUnreconFiRec.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, key.getPaymentMethodCode());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, key.getFiCode());
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, key.getMerchantID());
			query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, key.getFiLinkKey());

			result = query.getResultList();
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getUnreconFiRecordByRecordKey", e1);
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
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	private final static String SELECT_RECON_LOG_BY_FI_FILE_ID_JPQL = "SELECT reconLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconLog reconLog WHERE reconLog.fiFileId = :fiFileId";

	private final static String SELECT_UNRECON_FI_RECORD_BY_PAYMENT_MTD_FI_CODE_JPQL = "SELECT unreconFiRec FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec WHERE unreconFiRec.paymentMtdCode = :paymentMtdCode AND unreconFiRec.fiCode = :fiCode AND unreconFiRec.deleteFlag = 'N' ORDER BY unreconFiRec.fiFileId";

	private final static String SELECT_UNRECON_FI_RECORD_BY_FI_LINK_KEY_JPQL = "SELECT unreconFiRec FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec WHERE unreconFiRec.paymentMtdCode = :paymentMtdCode AND unreconFiRec.fiCode = :fiCode AND unreconFiRec.merchantId = :merchantId AND unreconFiRec.fiLinkKey = :fiLinkKey";

	private final static String SELECT_LAST_RECON_REC_TX_DT_JPQL = "SELECT MAX(unreconFiRec.fiTranDt) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec WHERE unreconFiRec.deleteFlag = 'Y' AND unreconFiRec.paymentMtdCode = :paymentMtdCode AND unreconFiRec.fiCode = :fiCode";

	private final static String SELECT_RECON_EXCP_LOGS_BY_CRITERIA_JPQL = "SELECT reconExcpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.fiCode = :fiCode";

	private final static String SELECT_RECON_EXCP_LOG_BY_RECORD_KEY_JPQL = "SELECT reconExcpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.fiCode = :fiCode AND reconExcpLog.merchantId = :merchantId AND reconExcpLog.fiLinkKey = :fiLinkKey";

	private final static String SELECT_RECON_EXCP_LOG_BY_FI_LINK_KEY_JPQL = "SELECT reconExcpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.fiCode = :fiCode AND reconExcpLog.merchantId = :merchantId AND reconExcpLog.fiLinkKey = :fiLinkKey";

	private final static String SELECT_REFUND_LOGS_BY_CRITERIA_JPQL = "SELECT refundLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog WHERE refundLog.paymentMtdCode = :paymentMtdCode AND refundLog.fiCode = :fiCode";

	private final static String SELECT_REFUND_LOG_BY_RECORD_KEY_JPQL = "SELECT refundLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog WHERE refundLog.paymentMtdCode = :paymentMtdCode AND refundLog.fiCode = :fiCode AND refundLog.merchantId = :merchantId AND refundLog.fiLinkKey = :fiLinkKey";

	private final static String SELECT_REFUND_LOG_BY_FI_LINK_KEY_JPQL = "SELECT refundLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog refundLog WHERE refundLog.paymentMtdCode = :paymentMtdCode AND refundLog.fiCode = :fiCode AND refundLog.merchantId = :merchantId AND refundLog.fiLinkKey = :fiLinkKey";

	private final static String SELECT_PSDR_BY_FI_LINK_KEY_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.merchantId = :merchantId AND psdr.fiLinkKey = :fiLinkKey";

	private final static String SELECT_UNRECON_FI_COUNT_BY_FI_FILE_ID_JPQL = "SELECT COUNT(unreconFiRec.fiLinkKey) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec WHERE unreconFiRec.fiFileId = :fiFileId AND unreconFiRec.deleteFlag = 'N'";

	private final static String SELECT_RECON_FI_COUNT_BY_FI_FILE_ID_JPQL = "SELECT COUNT(unreconFiRec.fiLinkKey) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrUnreconFiRec unreconFiRec WHERE unreconFiRec.fiFileId = :fiFileId AND unreconFiRec.deleteFlag = 'Y'";

	private final static String SELECT_EXCEPTION_FI_COUNT_BY_FI_FILE_ID_JPQL = "SELECT COUNT(reconExcpLog.fiLinkKey) FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.fiFileId = :fiFileId AND reconExcpLog.errorType IN ('"
			+ IReconErrorStatus.ERROR_TYPE_MISMATCH + "', '" + IReconErrorStatus.ERROR_TYPE_NOT_IN_PSDR
			+ "') AND reconExcpLog.manualReconStatus <> 'Y'"; //mismatch and not in PSDR

	private final static String SELECT_JPQL_PARAMETER_FI_FILE_ID = "fiFileId";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID = "merchantId";
	private final static String SELECT_JPQL_PARAMETER_FI_LINK_KEY = "fiLinkKey";
	private final static String SELECT_JPQL_PARAMETER_ERROR_TYPE = "errorType";
	private final static String SELECT_JPQL_PARAMETER_MANUAL_RECON_STATUS = "manualReconStatus";
	private final static String SELECT_JPQL_PARAMETER_TRAN_DT_FROM = "tranDtFrom";
	private final static String SELECT_JPQL_PARAMETER_TRAN_DT_TO = "tranDtTo";
	private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_FROM = "refundAckDateFrom";
	private final static String SELECT_JPQL_PARAMETER_REFUND_ACK_DATE_TO = "refundAckDateTo";
	private final static String SELECT_JPQL_PARAMETER_REFUND_STATUS = "refundStatus";
	//private constant(s) -- END
}
