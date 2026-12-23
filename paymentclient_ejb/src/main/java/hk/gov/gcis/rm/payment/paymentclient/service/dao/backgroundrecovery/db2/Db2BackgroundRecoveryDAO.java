/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author OGCIO
 * Reviewer:
 * Tester:
 *
 * Creation Date:
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.db2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;

import jakarta.enterprise.inject.Alternative;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.BackgroundRecoveryDAOBase;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.IBackgroundRecoveryDAO;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;

/**
 * Db2 implementation of background recovery data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
@Alternative
public class Db2BackgroundRecoveryDAO extends BackgroundRecoveryDAOBase implements IBackgroundRecoveryDAO {

  /**
   * Select outstanding payment transaction query
   */
  private final static String SELECT_OUTSTANDING_PAYMENT_TXN_SQL = "SELECT A.PAYMENT_ID, A.APP_ID, A.APP_BRANCH_CODE, A.TRAN_ID, A.ATTEMPT_NO FROM PA_POS_PAY_TRAN A, PA_POS_MERCHANT B, PA_POS_PAY_MTD C WHERE "
    + "A.SELECTED_PAYMENT_MTD_CODE = B.PAYMENT_MTD_CODE AND A.SELECTED_FI_CODE = B.FI_CODE AND "
    + "A.SELECTED_PAYMENT_MTD_CODE = C.PAYMENT_MTD_CODE AND A.SELECTED_FI_CODE = C.FI_CODE AND "
    + "A.APP_ID = B.APP_ID AND A.APP_BRANCH_CODE = B.APP_BRANCH_CODE AND " + "A.PAYMENT_STATUS IN ('" + IPaymentStatus.IN_PROGRESS
    + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '" + IPaymentStatus.TEMP_UNAVAILABLE
    + "') AND " + "A.REC_RETRY_COUNT < B.MAX_REC_COUNT AND " + //recovery retry count
    "TIMESTAMPDIFF(2, CHAR(CURRENT TIMESTAMP - A.CREATE_DT))/(24 * 60 * 60) < B.MAX_REC_DAY AND " + //recovery threshold (in days)
    "TIMESTAMPDIFF(2, CHAR(CURRENT TIMESTAMP - A.LAST_UPDATE_DT)) >= C.REC_TIMEOUT_1  " + //timeout (in seconds)
    " UNION ALL " + //Outstanding transactions which does not have payment mtd code, fi code
    "SELECT PAYMENT_ID, APP_ID, APP_BRANCH_CODE, TRAN_ID, ATTEMPT_NO FROM PA_POS_PAY_TRAN WHERE "
    + "SELECTED_PAYMENT_MTD_CODE IS NULL AND SELECTED_FI_CODE IS NULL AND " + "PAYMENT_STATUS IN ('" + IPaymentStatus.IN_PROGRESS
    + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '" + IPaymentStatus.TEMP_UNAVAILABLE
    + "') AND " + "rec_retry_count < ? AND " + //default recovery retry count
    "TIMESTAMPDIFF(2, CHAR(CURRENT TIMESTAMP - CREATE_DT))/ (24 * 60 * 60) < ? AND " + //default recovery threshold (in days)
    "TIMESTAMPDIFF(2, CHAR(CURRENT TIMESTAMP - LAST_UPDATE_DT)) >= ? " + //default timeout (in seconds)
	    "ORDER BY PAYMENT_ID";
	//    "ORDER BY A.PAYMENT_ID FETCH FIRST ? ROWS ONLY";
  
  @Inject @RMResource
  private EntityManager m_entityManager;

  /**
   * Constructor of Db2 background recovery data access object
   */
  public Db2BackgroundRecoveryDAO() {
    super();
  }

  /**
   * Get list of outstanding payment ID.
   * <p>
   * <ol>
   * <li>Retrieve list of outstanding payment ID from Portal System database.</li>
   * </ol>
   *
   * @param defaultMaxRecoveryCount Default maximum recovery count
   * @param defaultMaxRecoveryDay Default maximum recovery day
   * @param defaultRecoveryTimeout Default recovery timeout
   *
   * @return List of payment transactions is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public List<OutstandingPaymentTxnInfo> getOutstandingPaymentIDList(int defaultMaxRecoveryCount, int defaultMaxRecoveryDay, int defaultRecoveryTimeout, int defaultBatchSize)
		    throws Exception {

		    List<OutstandingPaymentTxnInfo> result = new ArrayList<OutstandingPaymentTxnInfo>();

		    try {
		    Query query = m_entityManager.createNativeQuery(SELECT_OUTSTANDING_PAYMENT_TXN_SQL)
		    		.setParameter(1, defaultMaxRecoveryCount)
		    		.setParameter(2, defaultMaxRecoveryDay)
		    		.setParameter(3, defaultRecoveryTimeout)
					.setMaxResults(defaultBatchSize);
		    List list = query.getResultList();
		    if(list!=null) {
		    Iterator it = list.listIterator();
		    

		      while (it.hasNext()) {
		    	Object[] obj = (Object[]) it.next();
		        OutstandingPaymentTxnInfo outstandingPaymentTxnInfo = new OutstandingPaymentTxnInfo();
		        outstandingPaymentTxnInfo.setPaymentID((String)obj[0]);
		        outstandingPaymentTxnInfo.setApplicationID((String)obj[1]);
		        outstandingPaymentTxnInfo.setBranchCode((String)obj[2]);
		        outstandingPaymentTxnInfo.setTransactionID((String)obj[3]);
		        outstandingPaymentTxnInfo.setAttemptNo(((BigDecimal)obj[4]).intValue());

		        result.add(outstandingPaymentTxnInfo);
		      }
		    }
		    } catch (RuntimeException e) {
		      logError("Runtime exception raised in getOutstandingPaymentIDList", e);
		      throw e;
		      //e.printStackTrace();
		    } catch (Exception e) {
		      logError("General exception raised in getOutstandingPaymentIDList", e);
		      throw e;
		      //e.printStackTrace();
		    } 
		    return result;
		  }

	/**
	 * Get next recovery count by payment ID.
	 * <p>
	 * <ol>
	 * <li>Retrieve next recovery count from Portal System database.</li>
	 * </ol>
	 *
	 * @param paymentID Payment ID
	 * @return Next recovery count is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getNextRecoveryNoByPaymentID(String paymentID) throws Exception {

		int result = 0;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_NEXT_RECOVERY_NO_BY_PAYMENT_ID_SQL).setParameter(1,
					paymentID);
			result = ((BigDecimal) query.getSingleResult()).intValue();

		} catch (RuntimeException e) {
			logError("Runtime exception raised in getNextRecoveryNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in getNextRecoveryNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Get next recovery count by transaction ID and attempt no.
	 * <p>
	 * <ol>
	 * <li>Retrieve next recovery count from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID    Transaction ID
	 * @param attemptNo Attempt no
	 * @return Next recovery count is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getNextRecoveryNoByTranIDAttemptNo(String tranID, int attemptNo) throws Exception {

		int result = 0;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_NEXT_RECOVERY_NO_BY_TRAN_ID_ATTEMPT_NO_SQL)
					.setParameter(1, tranID).setParameter(2, attemptNo);
			result = ((BigDecimal) query.getSingleResult()).intValue();

		} catch (RuntimeException e) {
			logError("Runtime exception raised in getNextRecoveryNoByTranID", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in getNextRecoveryNoByTranID", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Get current recovery count by payment ID.
	 * <p>
	 * <ol>
	 * <li>Retrieve current recovery count from Portal System database.</li>
	 * </ol>
	 *
	 * @param paymentID Payment ID
	 * @return Current recovery count is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getRecoveryNoByPaymentID(String paymentID) throws Exception {

		int result = 0;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_RECOVERY_NO_BY_PAYMENT_ID_SQL).setParameter(1,
					paymentID);
			result = ((BigDecimal) query.getSingleResult()).intValue();

		} catch (RuntimeException e) {
			logError("Runtime exception raised in getRecoveryNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in getRecoveryNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Get current attempt count by payment ID.
	 * <p>
	 * <ol>
	 * <li>Retrieve current attempt count from Portal System database.</li>
	 * </ol>
	 *
	 * @param paymentID Payment ID
	 * @return Current attempt count is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public int getAttemptNoByPaymentID(String paymentID) throws Exception {

		int result = 1;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_ATTEMPT_NO_BY_PAYMENT_ID_SQL).setParameter(1,
					paymentID);
			result = ((BigDecimal) query.getSingleResult()).intValue();

		} catch (RuntimeException e) {
			logError("Runtime exception raised in getAttemptNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in getAttemptNoByPaymentID", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Check if the payment transaction exists.
	 * <p>
	 * <ol>
	 * <li>Retrieve the flag showing existence of the payment transaction from
	 * Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID    Transaction ID
	 * @param attemptNo Attempt count
	 * @return A boolean showing existence of the payment transaction is returned
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean isPaymentTranExists(String tranID, int attemptNo) throws Exception {

		boolean result = true;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_IS_PAY_TRAN_EXISTS_SQL).setParameter(1, tranID)
					.setParameter(2, attemptNo);
			try {
				query.getSingleResult();
			} catch (NoResultException nr) {
				result = false;
			}

		} catch (RuntimeException e) {
			logError("Runtime exception raised in isPaymentTranExists", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in isPaymentTranExists", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Check if the payment transaction summary exists.
	 * <p>
	 * <ol>
	 * <li>Retrieve the flag showing existence of the payment transaction summary
	 * from Portal System database.</li>
	 * </ol>
	 *
	 * @param tranID    Transaction ID
	 * @param attemptNo Attempt count
	 * @return A boolean showing existence of the payment transaction summary is
	 *         returned
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean isPaymentTranSummaryExists(String tranID, int attemptNo) throws Exception {

		boolean result = true;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_IS_PAY_TRAN_SUMMARY_EXISTS_SQL)
					.setParameter(1, tranID).setParameter(2, attemptNo);
			try {
				query.getSingleResult();
			} catch (NoResultException nr) {
				result = false;
			}

		} catch (RuntimeException e) {
			logError("Runtime exception raised in isPaymentSummaryTranExists", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in isPaymentSummaryTranExists", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	/**
	 * Check if the PSDR exists.
	 * <p>
	 * <ol>
	 * <li>Retrieve the flag showing existence of the PSDR from Portal System
	 * database.</li>
	 * </ol>
	 *
	 * @param tranID    Transaction ID
	 * @param attemptNo Attempt count
	 * @return A boolean showing existence of the PSDR is returned
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean isPSDRExists(String tranID, int attemptNo) throws Exception {

		boolean result = true;

		try {

			Query query = m_entityManager.createNativeQuery(SELECT_IS_PSDR_EXISTS_SQL).setParameter(1, tranID)
					.setParameter(2, attemptNo);
			try {
				query.getSingleResult();
			} catch (NoResultException nr) {
				result = false;
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in isPSDRExists", e);
			throw e;
			// e.printStackTrace();
		} catch (Exception e) {
			logError("General exception raised in isPSDRExists", e);
			throw e;
			// e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<TempTran> getTempTranList(int recoveryTimeout, int recoveryBatchSize) throws Exception {
		logDebug("==>getTempTranList(" + recoveryTimeout + "," + recoveryBatchSize + ")");
		List<TempTran> returnValue = new ArrayList<TempTran>();

		try {
			Calendar timeoutDate = new GregorianCalendar();
			timeoutDate.add(Calendar.SECOND, recoveryTimeout * -1);
			Query query = m_entityManager.createNativeQuery(SELECT_TEMP_TRAN_SQL).setParameter(1,
					new java.sql.Timestamp(timeoutDate.getTimeInMillis()));

			List list = query.getResultList();
			if (list != null) {
				Iterator it = list.listIterator();

				while (it.hasNext()) {
					Object[] obj = (Object[]) it.next();

					String appId = (String) obj[0];
					String appBranchCode = (String) obj[1];
					String tranId = (String) obj[2];
					String timeToken = (String) obj[3];
					String walletToken = (String) obj[4];
					String appRefId = (String) obj[5];
					String currencyCode = (String) obj[6];
					int paymentAmount = ((BigDecimal) obj[7]).intValue();
					String locale = (String) obj[8];
					String selectedChannelType = (String) obj[9];
					String selectedSubType = (String) obj[10];
					Date lastUpdateDt = (Date) obj[11];

					TempTran tempTran = new TempTran();
					tempTran.setAppId(appId);
					tempTran.setBranchCode(appBranchCode);
					tempTran.setTranId(tranId);
					tempTran.setTimeToken(timeToken);
					tempTran.setApplicationRefID(appRefId);
					tempTran.setCurrencyCode(currencyCode);
					tempTran.setLocale(locale);
					tempTran.setPaymentAmount(paymentAmount);
					tempTran.setSelectedChannelType(selectedChannelType);
					tempTran.setSelectedSubType(selectedSubType);
					tempTran.setWalletToken(walletToken);
//				tempTran.setLastUpdateDt(lastUpdateDt);
					logDebug("timeToken:" + timeToken);

					if (returnValue.size() < recoveryBatchSize) {
						returnValue.add(tempTran);
					}
				}
			}
		} catch (RuntimeException e) {
			logError("Runtime exception raised in isPSDRExists", e);
			throw e;
		} catch (Exception e) {
			logError("General exception raised in isPSDRExists", e);
			throw e;
		}
		logDebug("<==getTempTranList()");
		return returnValue;
	}
}

