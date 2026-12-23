/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import jakarta.inject.Inject;
import javax.sql.DataSource;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;

/**
 * Base class of background recovery data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2016/04/20 07:48:32  marcus
 * <br/>split background recovery to batch
 * <br/>
 * <br/>Revision 1.3  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.2  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.1  2006/10/09 04:18:22  alexis
 * <br/>Extract common background recovery logic to base class. Add oracle DAO implementation.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public abstract class BackgroundRecoveryDAOBase extends DAOBase implements IBackgroundRecoveryDAO {

  /**
   * Select next recovery count sql query
   */
  protected static final String SELECT_NEXT_RECOVERY_NO_BY_PAYMENT_ID_SQL = "SELECT MAX(REC_RETRY_COUNT) + 1 FROM PA_POS_PAY_TRAN WHERE PAYMENT_ID = ? ";

  /**
   * Select next recovery count sql query
   */
  protected static final String SELECT_NEXT_RECOVERY_NO_BY_TRAN_ID_ATTEMPT_NO_SQL = "SELECT MAX(REC_RETRY_COUNT) + 1 FROM PA_POS_PAY_TRAN WHERE TRAN_ID = ? and ATTEMPT_NO = ? ";

  /**
   * Select current recovery count sql query
   */
  protected static final String SELECT_RECOVERY_NO_BY_PAYMENT_ID_SQL = "SELECT REC_RETRY_COUNT FROM PA_POS_PAY_TRAN WHERE PAYMENT_ID = ? ";

  /**
   * Select current attempt count sql query
   */
  protected static final String SELECT_ATTEMPT_NO_BY_PAYMENT_ID_SQL = "SELECT ATTEMPT_NO FROM PA_POS_PAY_TRAN WHERE PAYMENT_ID = ?";

  /**
   * Check existence of payment transaction sql query
   */
  protected static final String SELECT_IS_PAY_TRAN_EXISTS_SQL = "SELECT 1 FROM PA_POS_PAY_TRAN WHERE TRAN_ID = ? AND ATTEMPT_NO = ? ";

  /**
   * Check existence of payment transaction summary sql query
   */
  protected static final String SELECT_IS_PAY_TRAN_SUMMARY_EXISTS_SQL = "SELECT 1 FROM PA_POS_PAY_TRAN_SUMMARY WHERE TRAN_ID = ? AND ATTEMPT_NO = ? ";

  /**
   * Check existence of PSDR sql query
   */
  protected static final String SELECT_IS_PSDR_EXISTS_SQL = "SELECT 1 FROM PA_POS_PSDR WHERE TRAN_ID = ? AND ATTEMPT_NO = ? ";
  

  protected static final String SELECT_TEMP_TRAN_SQL = """
            select APP_ID, APP_BRANCH_CODE, TRAN_ID, TIME_TOKEN, WALLET_TOKEN, APP_REF_ID, CURRENCY_CODE,\
             PAYMENT_AMT, LOCALE, SELECTED_CHANNEL_TYPE, SELECTED_SUB_TYPE, LAST_UPDATE_DT from PA_POS_TEMP_TRAN where last_update_dt < ? order by last_update_dt\
            """;

  /**
   * Constructor of background recovery data access object
   */
  protected BackgroundRecoveryDAOBase() {//only subclass can access the instance
  }

  /**
   * Default implementation to get list of outstanding payment ID.
   * <p>
   * <ol>
   * <li>Retrieve list of outstanding payment ID from Portal System database.</li>
   * </ol>
   *
   * @param defaultMaxRecoveryCount Default maximum recovery count
   * @param defaultMaxRecoveryDay Default maximum recovery day
   * @param defaultRecoveryTimeout Default recovery timeout
   * @param defaultBatchSize Default batch size
   *
   * @return List of payment transactions is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public List<OutstandingPaymentTxnInfo> getOutstandingPaymentIDList(int defaultMaxRecoveryCount, int defaultMaxRecoveryDay, int defaultRecoveryTimeout, int defaultBatchSize)
    throws Exception {

    return null;

  }

  /**
   * Get next recovery count by payment ID.
   *<p>
   * <ol>
   * <li>Retrieve next recovery count from Portal System database.</li>
   * </ol>
   *
   * @param paymentID Payment ID
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getNextRecoveryNoByPaymentID(String paymentID)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    int result = 0;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_NEXT_RECOVERY_NO_BY_PAYMENT_ID_SQL);
      statement.setString(1, paymentID);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = resultSet.getInt(1);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getNextRecoveryNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in getNextRecoveryNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in getNextRecoveryNoByPaymentID", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Get next recovery count by transaction ID and attempt no.
   *<p>
   * <ol>
   * <li>Retrieve next recovery count from Portal System database.</li>
   * </ol>
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt no
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getNextRecoveryNoByTranIDAttemptNo(String tranID, int attemptNo)
    throws Exception {
    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    int result = 0;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_NEXT_RECOVERY_NO_BY_TRAN_ID_ATTEMPT_NO_SQL);
      statement.setString(1, tranID);
      statement.setInt(2, attemptNo);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = resultSet.getInt(1);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getNextRecoveryNoByTranID", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in getNextRecoveryNoByTranID", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in getNextRecoveryNoByTranID", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Get current recovery count by payment ID.
   *<p>
   * <ol>
   * <li>Retrieve current recovery count from Portal System database.</li>
   * </ol>
   *
   * @param paymentID Payment ID
   * @return Current recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getRecoveryNoByPaymentID(String paymentID)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    int result = 0;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_RECOVERY_NO_BY_PAYMENT_ID_SQL);
      statement.setString(1, paymentID);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = resultSet.getInt(1);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getRecoveryNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in getRecoveryNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in getRecoveryNoByPaymentID", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Get current attempt count by payment ID.
   *<p>
   * <ol>
   * <li>Retrieve current attempt count from Portal System database.</li>
   * </ol>
   *
   * @param paymentID Payment ID
   * @return Current attempt count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getAttemptNoByPaymentID(String paymentID)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    int result = 1;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_ATTEMPT_NO_BY_PAYMENT_ID_SQL);
      statement.setString(1, paymentID);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = resultSet.getInt(1);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getAttemptNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in getAttemptNoByPaymentID", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in getAttemptNoByPaymentID", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Check if the payment transaction exists.
   * <p>
   * <ol>
   * <li>Retrieve the flag showing existence of the payment transaction from Portal System database.</li>
   * </ol>
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPaymentTranExists(String tranID, int attemptNo)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    boolean result = false;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_IS_PAY_TRAN_EXISTS_SQL);
      statement.setString(1, tranID);
      statement.setInt(2, attemptNo);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = true;
      }

    } catch (RuntimeException e) {
      logError("Runtime exception raised in isPaymentTranExists", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in isPaymentTranExists", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in isPaymentTranExists", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Check if the payment transaction summary exists.
   * <p>
   * <ol>
   * <li>Retrieve the flag showing existence of the payment transaction summary from Portal System database.</li>
   * </ol>
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction summary is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPaymentTranSummaryExists(String tranID, int attemptNo)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    boolean result = false;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_IS_PAY_TRAN_SUMMARY_EXISTS_SQL);
      statement.setString(1, tranID);
      statement.setInt(2, attemptNo);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = true;
      }

    } catch (RuntimeException e) {
      logError("Runtime exception raised in isPaymentSummaryTranExists", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in isPaymentSummaryTranExists", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in isPaymentSummaryTranExists", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

  /**
   * Check if the PSDR exists.
   * <p>
   * <ol>
   * <li>Retrieve the flag showing existence of the PSDR from Portal System database.</li>
   * </ol>
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the PSDR is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPSDRExists(String tranID, int attemptNo)
    throws Exception {

    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    boolean result = false;

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_IS_PSDR_EXISTS_SQL);
      statement.setString(1, tranID);
      statement.setInt(2, attemptNo);
      resultSet = statement.executeQuery();

      if (resultSet.next()) {
        result = true;
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in isPSDRExists", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in isPSDRExists", e);
      throw e;
      //e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) {
          resultSet.close();
        }
        if (statement != null) {
          statement.close();
        }
        if (connection != null) {
          connection.close();
        }
      } catch (SQLException e) {

        logError("SQLException raised in isPSDRExists", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

	@Override
	public List<TempTran> getTempTranList(int recoveryTimeout, int recoveryBatchSize) throws Exception {
		logDebug("==>getTempTranList("+ recoveryTimeout+","+recoveryBatchSize+")");
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		List<TempTran> returnValue = new ArrayList<>();

		try	{
			connection = dataSource.getConnection();
			statement = connection.prepareStatement(SELECT_TEMP_TRAN_SQL);
			Calendar timeoutDate = new GregorianCalendar();
			timeoutDate.add(Calendar.SECOND, recoveryTimeout *-1);
			statement.setTimestamp(1, new java.sql.Timestamp(timeoutDate.getTimeInMillis()));

			resultSet = statement.executeQuery();
			while (resultSet.next()) {
			
				
				String appId = resultSet.getString(1);
				String appBranchCode = resultSet.getString(2);
				String tranId = resultSet.getString(3);
				String timeToken = resultSet.getString(4);
				String walletToken = resultSet.getString(5);
				String appRefId = resultSet.getString(6);
				String currencyCode = resultSet.getString(7);
				int paymentAmount = resultSet.getInt(8);
				String locale = resultSet.getString(9);
				String selectedChannelType = resultSet.getString(10);
				String selectedSubType = resultSet.getString(11);
				//Date lastUpdateDt = resultSet.getTimestamp(12);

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
				logDebug("timeToken:"+ timeToken);
				
				if(returnValue.size()<recoveryBatchSize){
					returnValue.add(tempTran);
				}
			}
		}catch (RuntimeException e){
			logError("Runtime exception raised in isPSDRExists", e);
			throw e;
		}catch (Exception e){
			logError("General exception raised in isPSDRExists", e);
			throw e;
		}finally{
			try {
				if (resultSet != null) resultSet.close();
				if (statement != null) statement.close();
				if (connection != null) connection.close();
			} catch (SQLException e) {
			
				logError("SQLException raised in isPSDRExists", e);
				throw e;
			}
		}
		logDebug("<==getTempTranList()");
		return returnValue;
	}

  @Inject
  @RMResource
  protected DataSource dataSource;
}

