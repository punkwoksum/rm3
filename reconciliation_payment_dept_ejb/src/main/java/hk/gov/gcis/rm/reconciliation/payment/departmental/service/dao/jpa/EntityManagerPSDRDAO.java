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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdrImpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdrPK;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPSDRDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconStatus;
import jakarta.persistence.TypedQuery;

import static jakarta.persistence.TemporalType.TIMESTAMP;
//import module package(s) -- END

/**
 * Implementation of psdr data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * 
 * Revision 1.6  2022/07/22 06:47:03  alvis
 * fix batch selection over 1000 records
 *
 * Revision 1.5  2017/06/16 06:47:03  shing
 * fixed javadoc
 *
 * Revision 1.4  2017/05/08 08:36:49  marcus
 * For mobile payment, add channel type and sub type in the psdr
 *
 * Revision 1.3.2.1  2017/05/05 09:31:51  marcus
 * add channel type and sub type
 *
 * Revision 1.3  2015/04/20 12:54:17  lawman
 * use "in statement" to solve stackoverflow error if paymentIDs is big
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
public class EntityManagerPSDRDAO extends EntityManagerPaymentReconCommonDAO implements IPSDRDAO {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	public EntityManagerPSDRDAO() {
		super();
	}

	/**
	 * Create or update PSDR record.
	 *
	 * @param psdr PSDR details
	*
	 * @return A boolean indicating whether the psdr record is newly created.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean createOrUpdatePSDR(PrPsdr psdr) throws Exception {
		try {
			TypedQuery<PrPsdr> query = m_entityManager.createQuery(SELECT_PSDR_BY_TRAN_ID_ATTEMPT_NO_JPQL,
					PrPsdr.class);
			query.setParameter(SELECT_JPQL_PARAMETER_TRAN_ID, psdr.getTranId());
			query.setParameter(SELECT_JPQL_PARAMETER_ATTEMPT_NO, psdr.getAttemptNo());

			List<PrPsdr> result = query.setMaxResults(1).getResultList();

			boolean isNew = true;

			if (result != null && result.size() > 0) {
				PrPsdr psdrLocal = result.get(0);

				if (IReconStatus.PENDING.equals(psdr.getReconStatus())) {
					psdrLocal.setTranId(psdr.getTranId());
					psdrLocal.setAttemptNo(psdr.getAttemptNo());
					psdrLocal.setAppId(psdr.getAppId());
					psdrLocal.setAppBranchCode(psdr.getAppBranchCode());
					psdrLocal.setPaymentId(psdr.getPaymentId());
					psdrLocal.setAppRefId(psdr.getAppRefId());
					psdrLocal.setCurrencyCode(psdr.getCurrencyCode());
					psdrLocal.setMerchantId(psdr.getMerchantId());
					psdrLocal.setPaymentMtdCode(psdr.getPaymentMtdCode());
					psdrLocal.setChannelType(psdr.getChannelType());
					psdrLocal.setSubType(psdr.getSubType());
					psdrLocal.setFiCode(psdr.getFiCode());
					psdrLocal.setFiLinkKey(psdr.getFiLinkKey());
					psdrLocal.setFiTraceKey(psdr.getFiTraceKey());
					psdrLocal.setDrTranDt(psdr.getDrTranDt());
					psdrLocal.setPaymentAmt(psdr.getPaymentAmt());
					psdrLocal.setPaymentStatus(psdr.getPaymentStatus());
					psdrLocal.setImportBatchId(psdr.getImportBatchId());
					psdrLocal.setReconStatus(psdr.getReconStatus());
					// Reconciliation fields
					psdrLocal.setReconFiFileId(psdr.getReconFiFileId());
					psdrLocal.setFiTranDt(psdr.getFiTranDt());
					psdrLocal.setSettlementDate(psdr.getSettlementDate());
					psdrLocal.setDeptBusDate(psdr.getDeptBusDate());
					psdrLocal.setPaymentCreditDate(psdr.getPaymentCreditDate());

					m_entityManager.flush();
				}
				isNew = false;
				m_entityManager.detach(psdrLocal);
			} else {
				m_entityManager.persist(psdr);
				m_entityManager.flush();
				m_entityManager.detach(psdr);
			}

			return isNew;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateReconLog", e1);
			throw e1;
		}
	}

	/**
	 * Batch Update PSDR recon status.
	 *
	 * @param reconciledRecords Reconciled records
	 * @param mismatchRecords Mismatched records
	 * @param notInFIRecords not in FI records
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRStatusByBatch(List<PaymentReconRecord> reconciledRecords,
			List<PaymentReconRecord[]> mismatchRecords, List<PaymentReconRecord> notInFIRecords) throws Exception {
		logInfo("updatePSDRStatusByBatch reconciledRecords [" + reconciledRecords.size() + "] mismatchRecords ["
				+ mismatchRecords.size() + "] notInFIRecords [" + notInFIRecords.size() + "]");
		try {
			List<String> paymentIDList = new ArrayList<String>();
			Map<String, String> paymentIDFiFileIDMap = new HashMap<String, String>();
			Map<String, Date> paymentIDFiTranDtMap = new HashMap<String, Date>();
			Map<String, Date> paymentIDSettlementDateMap = new HashMap<String, Date>();
			String jpql = null;

			//Update reconciled status
			if (reconciledRecords != null && !reconciledRecords.isEmpty()) 
			{

//				for (int i = 0; i < reconciledRecords.size(); i++) 
//				{
//
//					PaymentReconRecord reconciledRecord = reconciledRecords.get(i);
//
//					paymentIDList.add((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));
//
//					paymentIDFiFileIDMap.put((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));
//
//					paymentIDFiTranDtMap.put((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));
//
//					paymentIDSettlementDateMap.put(
//							(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
//				}
//
//				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
//				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));
//
//				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
//				List<Object[]> result = query.getResultList();
//
//				if (result != null) {
//					for (Object[] psdrKey : result) {
//						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
//								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
//						psdr.setReconStatus(IReconStatus.RECONCILED);
//						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
//						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
//						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
//						psdr.setDeptBusDate(
//								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
//						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
//								psdr.getSettlementDate()));
//
//						m_entityManager.flush();
//						m_entityManager.detach(psdr);
//					}
//				}
				
				for (int i = 0; i < reconciledRecords.size(); i++) 
				{

					PaymentReconRecord reconciledRecord = reconciledRecords.get(i);

					paymentIDList.add((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));

					paymentIDFiFileIDMap.put((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));

					paymentIDFiTranDtMap.put((String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));

					paymentIDSettlementDateMap.put(
							(String) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) reconciledRecord.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
					
					if(i%500==0)
					{
						jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
						jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));

						TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
						List<Object[]> result = query.getResultList();

						if (result != null) 
						{
							for (Object[] psdrKey : result) 
							{
								PrPsdr psdr = m_entityManager.find(PrPsdr.class,
										new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
								psdr.setReconStatus(IReconStatus.RECONCILED);
								psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
								psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
								psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
								psdr.setDeptBusDate(
										getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
								psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
										psdr.getSettlementDate()));

								m_entityManager.flush();
								m_entityManager.detach(psdr);
							}
						}
						paymentIDList.clear();
						paymentIDFiFileIDMap.clear();
						paymentIDFiTranDtMap.clear();
						paymentIDSettlementDateMap.clear();
					}
				}

				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));

				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
				List<Object[]> result = query.getResultList();

				if (result != null) 
				{
					for (Object[] psdrKey : result) 
					{
						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
						psdr.setReconStatus(IReconStatus.RECONCILED);
						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
						psdr.setDeptBusDate(
								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
								psdr.getSettlementDate()));

						m_entityManager.flush();
						m_entityManager.detach(psdr);
					}
				}
			}
			
			
			//Update mismatch status
			if (mismatchRecords != null && !mismatchRecords.isEmpty()) 
			{

//				paymentIDList.clear();
//				paymentIDFiFileIDMap.clear();
//				paymentIDFiTranDtMap.clear();
//				paymentIDSettlementDateMap.clear();
//
//				for (int i = 0; i < mismatchRecords.size(); i++) {
//					PaymentReconRecord[] mismatchRecordPair = mismatchRecords.get(i);
//					PaymentReconRecord mismatchRecordsFromFi = mismatchRecordPair[0];
//					PaymentReconRecord mismatchRecordsFromPSDR = mismatchRecordPair[1];
//
//					paymentIDList
//							.add((String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));
//
//					paymentIDFiFileIDMap.put(
//							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(String) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));
//
//					paymentIDFiTranDtMap.put(
//							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));
//
//					paymentIDSettlementDateMap.put(
//							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
//				}
//
//				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
//				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));
//
//				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
//				List<Object[]> result = query.getResultList();
//
//				if (result != null) {
//					for (Object[] psdrKey : result) {
//						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
//								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
//						psdr.setReconStatus(IReconStatus.MISMATCH);
//						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
//						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
//						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
//						psdr.setDeptBusDate(
//								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
//						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
//								psdr.getSettlementDate()));
//
//						m_entityManager.flush();
//						m_entityManager.detach(psdr);
//					}
//				}
				
				paymentIDList.clear();
				paymentIDFiFileIDMap.clear();
				paymentIDFiTranDtMap.clear();
				paymentIDSettlementDateMap.clear();

				for (int i = 0; i < mismatchRecords.size(); i++) 
				{
					PaymentReconRecord[] mismatchRecordPair = mismatchRecords.get(i);
					PaymentReconRecord mismatchRecordsFromFi = mismatchRecordPair[0];
					PaymentReconRecord mismatchRecordsFromPSDR = mismatchRecordPair[1];

					paymentIDList.add((String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));

					paymentIDFiFileIDMap.put(
							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(String) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));

					paymentIDFiTranDtMap.put(
							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));

					paymentIDSettlementDateMap.put(
							(String) mismatchRecordsFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) mismatchRecordsFromFi.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
					
					if(i%500==0)
					{
						jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
						jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));

						TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
						List<Object[]> result = query.getResultList();

						if (result != null) 
						{
							for (Object[] psdrKey : result) 
							{
								PrPsdr psdr = m_entityManager.find(PrPsdr.class,
										new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
								psdr.setReconStatus(IReconStatus.MISMATCH);
								psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
								psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
								psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
								psdr.setDeptBusDate(
										getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
								psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
										psdr.getSettlementDate()));

								m_entityManager.flush();
								m_entityManager.detach(psdr);
							}
						}
						paymentIDList.clear();
						paymentIDFiFileIDMap.clear();
						paymentIDFiTranDtMap.clear();
						paymentIDSettlementDateMap.clear();
					}
				}

				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));

				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
				List<Object[]> result = query.getResultList();

				if (result != null) {
					for (Object[] psdrKey : result) {
						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
						psdr.setReconStatus(IReconStatus.MISMATCH);
						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
						psdr.setDeptBusDate(
								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
								psdr.getSettlementDate()));

						m_entityManager.flush();
						m_entityManager.detach(psdr);
					}
				}
				
			}
			
			
			//Update unreconciled status (overdue PSDR)
			if (notInFIRecords != null && !notInFIRecords.isEmpty()) 
			{

//				paymentIDList.clear();
//				paymentIDFiFileIDMap.clear();
//				paymentIDFiTranDtMap.clear();
//				paymentIDSettlementDateMap.clear();
//
//				for (int i = 0; i < notInFIRecords.size(); i++) {
//					PaymentReconRecord notInFIRecord = notInFIRecords.get(i);
//
//					paymentIDList.add((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));
//
//					paymentIDFiFileIDMap.put((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));
//
//					paymentIDFiTranDtMap.put((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));
//
//					paymentIDSettlementDateMap.put(
//							(String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
//							(Date) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
//				}
//
//				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
//				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));
//
//				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
//				List<Object[]> result = query.getResultList();
//
//				if (result != null) {
//					for (Object[] psdrKey : result) {
//						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
//								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
//						psdr.setReconStatus(IReconStatus.UNRECONCILED);
//						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
//						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
//						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
//						psdr.setDeptBusDate(
//								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
//						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
//								psdr.getSettlementDate()));
//
//						m_entityManager.flush();
//						m_entityManager.detach(psdr);
//					}
//				}
				
				paymentIDList.clear();
				paymentIDFiFileIDMap.clear();
				paymentIDFiTranDtMap.clear();
				paymentIDSettlementDateMap.clear();

				for (int i = 0; i < notInFIRecords.size(); i++) 
				{
					PaymentReconRecord notInFIRecord = notInFIRecords.get(i);
					paymentIDList.add((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID));

					paymentIDFiFileIDMap.put((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID));

					paymentIDFiTranDtMap.put((String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT));

					paymentIDSettlementDateMap.put(
							(String) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID),
							(Date) notInFIRecord.getFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE));
					
					
					if(i%500==0)
					{
						jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
						jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));
						TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
						List<Object[]> result = query.getResultList();
						
						if (result != null) 
						{
							for (Object[] psdrKey : result) 
							{
								PrPsdr psdr = m_entityManager.find(PrPsdr.class,
										new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
								psdr.setReconStatus(IReconStatus.UNRECONCILED);
								psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
								psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
								psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
								psdr.setDeptBusDate(
										getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
								psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
										psdr.getSettlementDate()));

								m_entityManager.flush();
								m_entityManager.detach(psdr);
							}
						}
						paymentIDList.clear();
						paymentIDFiFileIDMap.clear();
						paymentIDFiTranDtMap.clear();
						paymentIDSettlementDateMap.clear();
					}
					
				}
				
				jpql = SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL;
				jpql += " WHERE " + buildPaymentIDJPQL((String[]) paymentIDList.toArray(new String[0]));
				TypedQuery<Object[]> query = m_entityManager.createQuery(jpql, Object[].class);
				List<Object[]> result = query.getResultList();
				
				if (result != null) 
				{
					for (Object[] psdrKey : result) 
					{
						PrPsdr psdr = m_entityManager.find(PrPsdr.class,
								new PrPsdrPK((String) psdrKey[0], ((Integer) psdrKey[1]).intValue()));
						psdr.setReconStatus(IReconStatus.UNRECONCILED);
						psdr.setReconFiFileId((String) paymentIDFiFileIDMap.get(psdr.getPaymentId()));
						psdr.setFiTranDt((Date) paymentIDFiTranDtMap.get(psdr.getPaymentId()));
						psdr.setSettlementDate((Date) paymentIDSettlementDateMap.get(psdr.getPaymentId()));
						psdr.setDeptBusDate(
								getDeptBusDate(psdr.getAppId(), psdr.getAppBranchCode(), psdr.getDrTranDt()));
						psdr.setPaymentCreditDate(getPaymentCreditDate(psdr.getFiCode(), psdr.getPaymentMtdCode(),
								psdr.getSettlementDate()));

						m_entityManager.flush();
						m_entityManager.detach(psdr);
					}
				}
				
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in updatePSDRStatusByBatch", e1);
			throw e1;
		}
	}

	/**
	 * Get overdue unreconciled PSDR records.
	 *
	 * @param paymentMtdCode Payment method code
	 * @param fiCode Fi code
	 * @param cutOffThresholdDatetime Cutoff threshold datetime
	*
	 * @return List of overdue unreconciled PSDR records is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPsdr> getOverdueUnreconciledPSDRRecord(String paymentMtdCode, String fiCode,
			Date cutOffThresholdDatetime) throws Exception {

		logInfo("getOverdueUnreconciledPSDRRecord paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode
				+ "] cutOffThresholdDatetime [" + cutOffThresholdDatetime + "]");

		List<PrPsdr> result = null;

		try {
			if (cutOffThresholdDatetime == null) { //No last recon record datetime
				return new ArrayList<PrPsdr>();
			}

			TypedQuery<PrPsdr> query = m_entityManager
					.createQuery(SELECT_OVERDUE_UNRECONCILED_PSDR_RECORD_BY_PAYMENT_MTD_FI_CODE_JPQL, PrPsdr.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
			query.setParameter(SELECT_JPQL_PARAMETER_PAMYENT_STATUS, IPaymentStatus.APPROVED);
			query.setParameter(SELECT_JPQL_PARAMETER_RECON_STATUS, IReconStatus.PENDING);
			query.setParameter(SELECT_JPQL_PARAMETER_THRESHOLD_DT, cutOffThresholdDatetime, TIMESTAMP);

			result = query.getResultList();

			logInfo("getOverdueUnreconciledPSDRRecord paymentMtdCode [" + paymentMtdCode + "] fiCode [" + fiCode
					+ "] cutOffThresholdDatetime [" + cutOffThresholdDatetime + "] result count [" + result.size()
					+ "]");
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getOverdueUnreconciledPSDRRecord", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Get PSDR records by fi link keys.
	 *
	 * @param recordKeys List recon record key fields
	*
	 * @return List of PSDR records by fi link keys is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPsdr> getPSDRByFiLinkKeys(Collection<PaymentReconRecordKey> recordKeys) throws Exception {

		logInfo("getPSDRByFiLinkKeys recordKeys count [" + recordKeys.size() + "]");

		List<PrPsdr> result = null;
		String paymentMtdCode = null;
		String fiCode = null;
		List<String> merchantIDList = new ArrayList<String>();
		List<String> fiLinkKeyList = new ArrayList<String>();

		try {
			if (recordKeys.size() == 0) {
				return new ArrayList<PrPsdr>();
			}

			for (Iterator<PaymentReconRecordKey> iter = recordKeys.iterator(); iter.hasNext();) {
				PaymentReconRecordKey key = iter.next();
				paymentMtdCode = key.getPaymentMethodCode();
				fiCode = key.getFiCode();
				merchantIDList.add(key.getMerchantID());
				fiLinkKeyList.add(key.getFiLinkKey());
			}

			String jpql = SELECT_PSDR_BY_FI_LINK_KEY_LIST_JPQL;

			jpql += " AND " + buildMerchantIDFiLinkKeyJPQL(merchantIDList.toArray(new String[0]),
					fiLinkKeyList.toArray(new String[0])) + " ORDER BY psdr.importBatchId";

			TypedQuery<PrPsdr> query = m_entityManager.createQuery(jpql, PrPsdr.class);
			query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMtdCode);
			query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			result = query.getResultList();

			logInfo("getPSDRByFiLinkKeys recordKeys count [" + recordKeys.size() + "] result count [" + result.size()
					+ "]");
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPSDRByFiLinkKeys", e1);
			throw e1;
		}

		return result;
	}

	/**
	 * Create or update PSDR import log.
	 *
	 * @param importLog PSDR import log details
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdatePSDRImportLog(PrPsdrImpLog importLog) throws Exception {
		try {
			TypedQuery<PrPsdrImpLog> query = m_entityManager.createQuery(SELECT_PSDR_IMPORT_LOG_BY_BATCH_ID_JPQL,
					PrPsdrImpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, importLog.getBatchId());

			List<PrPsdrImpLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrPsdrImpLog psdrImpLogLocal = result.get(0);
				psdrImpLogLocal.setEndDt(null);
				psdrImpLogLocal.setFileName(importLog.getFileName());
				psdrImpLogLocal.setMessageGroupId(importLog.getMessageGroupId());
				psdrImpLogLocal.setStatus(importLog.getStatus());

				m_entityManager.flush();
				m_entityManager.detach(psdrImpLogLocal);
			} else {
				m_entityManager.persist(importLog);
				m_entityManager.flush();
				m_entityManager.detach(importLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdatePSDRImportLog", e1);
			throw e1;
		}
	}

	/**
	 * Update PSDR import log record count.
	 *
	 * @param importBatchID PSDR import batch ID
	 * @param importStatus PSDR import batch status
	 * @param recordCount PSDR import record count
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRImportLogStatusRecordCount(String importBatchID, String importStatus, int recordCount)
			throws Exception {
		try {
			TypedQuery<PrPsdrImpLog> query = m_entityManager.createQuery(SELECT_PSDR_IMPORT_LOG_BY_BATCH_ID_JPQL,
					PrPsdrImpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, importBatchID);

			List<PrPsdrImpLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrPsdrImpLog prPsdrImpLog = result.get(0);
				prPsdrImpLog.setStatus(importStatus);

				int origRecordCount = prPsdrImpLog.getRecordCount() == null ? 0
						: prPsdrImpLog.getRecordCount().intValue();

				prPsdrImpLog.setRecordCount(Integer.valueOf(origRecordCount + recordCount));

				prPsdrImpLog.setEndDt(new Date());

				m_entityManager.flush();
				m_entityManager.detach(prPsdrImpLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in updatePSDRImportLogStatus", e1);
			throw e1;
		}
	}

	/**
	 * Get PSDR import log status of a particular batch.
	 *
	 * @param importBatchID PSDR import batch ID
	*
	 * @return Import log status is returned.
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public String getPSDRImportLogStatusByBatchID(String importBatchID) throws Exception {
		try {
			TypedQuery<PrPsdrImpLog> query = m_entityManager.createQuery(SELECT_PSDR_IMPORT_LOG_BY_BATCH_ID_JPQL,
					PrPsdrImpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, importBatchID);

			List<PrPsdrImpLog> result = query.setMaxResults(1).getResultList();

			String importLogStatus = null;

			if (result != null && result.size() > 0) {
				PrPsdrImpLog prPsdrImpLog = result.get(0);
				importLogStatus = prPsdrImpLog.getStatus();
				m_entityManager.detach(prPsdrImpLog);
			}

			return importLogStatus;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in getPSDRImportLogStatusByBatchID", e1);
			throw e1;
		}
	}

	/**
	 * Update PSDR import log status.
	 *
	 * @param importBatchID PSDR import batch ID
	 * @param importStatus PSDR import batch status
	*
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updatePSDRImportLogStatus(String importBatchID, String importStatus) throws Exception {
		try {
			TypedQuery<PrPsdrImpLog> query = m_entityManager.createQuery(SELECT_PSDR_IMPORT_LOG_BY_BATCH_ID_JPQL,
					PrPsdrImpLog.class);
			query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, importBatchID);

			List<PrPsdrImpLog> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrPsdrImpLog prPsdrImpLog = result.get(0);
				prPsdrImpLog.setStatus(importStatus);

				m_entityManager.flush();
				m_entityManager.detach(prPsdrImpLog);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in updatePSDRImportLogStatus", e1);
			throw e1;
		}
	}
	//public method(s) -- END

	//protected constant(s) -- BEGIN
	//protected constant(s) -- END

	//protected data member(s) -- BEGIN
	//protected data member(s) -- END

	//protected method(s) -- BEGIN
	//protected method(s) -- END

	//private method(s) -- BEGIN
	private String buildMerchantIDFiLinkKeyJPQL(String[] merchantIDs, String[] fiLinkKeys) {
		if (merchantIDs == null || merchantIDs.length == 0 || fiLinkKeys == null || fiLinkKeys.length == 0)
			return " (psdr.merchantId = 'XXX' AND psdr.fiLinkKey = 'XXX') ";
		else {
			String tmp = "";
			for (int i = 0; i < merchantIDs.length; i++) {
				if (i == merchantIDs.length - 1)
					tmp += " (psdr.merchantId = '" + merchantIDs[i] + "' AND psdr.fiLinkKey = '" + fiLinkKeys[i]
							+ "') ";
				else
					tmp += " (psdr.merchantId = '" + merchantIDs[i] + "' AND psdr.fiLinkKey = '" + fiLinkKeys[i]
							+ "') OR ";
			}
			return tmp;
		}
	}

	private String buildPaymentIDJPQL(String[] paymentIDs) {
		if (paymentIDs == null || paymentIDs.length == 0)
			return " (psdr.paymentId = 'XXX') ";
		else {
			//use "in statement" to solve stackoverflow error if paymentIDs is big
			//String tmp = "";
			String tmp = "psdr.paymentId in (";
			for (int i = 0; i < paymentIDs.length; i++) {
				if (i == paymentIDs.length - 1)
					//tmp += " (psdr.paymentId = '" + paymetnIDs[i] + "') ";
					tmp += "'" + paymentIDs[i] + "'";
				else
					//tmp += " (psdr.paymentId = '" + paymetnIDs[i] + "') OR ";
					tmp += "'" + paymentIDs[i] + "',";
			}
			tmp += ") ";
			return tmp;
		}
	}
	//private method(s) -- END

	//private data member(s) -- BEGIN
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	private final static String SELECT_PSDR_IMPORT_LOG_BY_BATCH_ID_JPQL = "SELECT psdrImpLog FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdrImpLog psdrImpLog WHERE psdrImpLog.batchId = :batchId";

	private final static String SELECT_PSDR_BY_FI_LINK_KEY_LIST_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode";

	private final static String SELECT_PSDR_BY_TRAN_ID_ATTEMPT_NO_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.tranId = :tranId AND psdr.attemptNo = :attemptNo";

	private final static String SELECT_PSDR_KEY_BY_PAYMENT_ID_LIST_JPQL = "SELECT psdr.tranId, psdr.attemptNo FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr";

	private final static String SELECT_OVERDUE_UNRECONCILED_PSDR_RECORD_BY_PAYMENT_MTD_FI_CODE_JPQL = "SELECT psdr FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr psdr WHERE psdr.paymentMtdCode = :paymentMtdCode AND psdr.fiCode = :fiCode AND psdr.paymentStatus = :paymentStatus AND psdr.reconStatus = :reconStatus AND psdr.drTranDt <= :thresholdDt AND psdr.fiLinkKey NOT IN (SELECT reconExcpLog.fiLinkKey FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog reconExcpLog WHERE reconExcpLog.paymentMtdCode = :paymentMtdCode AND reconExcpLog.fiCode = :fiCode)";

	private final static String SELECT_JPQL_PARAMETER_BATCH_ID = "batchId";
	private final static String SELECT_JPQL_PARAMETER_TRAN_ID = "tranId";
	private final static String SELECT_JPQL_PARAMETER_ATTEMPT_NO = "attemptNo";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_PAMYENT_STATUS = "paymentStatus";
	private final static String SELECT_JPQL_PARAMETER_RECON_STATUS = "reconStatus";
	private final static String SELECT_JPQL_PARAMETER_THRESHOLD_DT = "thresholdDt";
	//private constant(s) -- BEGIN
}
