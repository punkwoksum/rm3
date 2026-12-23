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
 * Creation Date:
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.mysql;

import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.BackgroundRecoveryDAOBase;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.backgroundrecovery.IBackgroundRecoveryDAO;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * MySQL implementation of background recovery data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.14  2016/04/20 07:48:32  marcus
 * <br/>split background recovery to batch
 * <br/>
 * <br/>Revision 1.13  2014/04/08 12:47:35  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.12  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.11  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.10  2006/10/09 04:18:22  alexis
 * <br/>Extract common background recovery logic to base class. Add oracle DAO implementation.
 * <br/>
 * <br/>Revision 1.9  2006/06/28 04:07:08  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.8  2006/06/09 02:50:27  alexis
 * <br/>Update DAO SQLl
 * <br/>
 * <br/>Revision 1.7  2006/06/08 04:17:06  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.5  2006/05/17 13:24:09  alexis
 * <br/>modify inline comment
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:42:13  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class MySQLBackgroundRecoveryDAO extends BackgroundRecoveryDAOBase implements IBackgroundRecoveryDAO {

  /**
   * Select outstanding payment transaction query
   */
  private final static String SELECT_OUTSTANDING_PAYMENT_TXN_SQL = "SELECT A.PAYMENT_ID, A.APP_ID, A.APP_BRANCH_CODE, A.TRAN_ID, A.ATTEMPT_NO FROM PA_POS_PAY_TRAN A, PA_POS_MERCHANT B, PA_POS_PAY_MTD C WHERE "
    + "A.SELECTED_PAYMENT_MTD_CODE = B.PAYMENT_MTD_CODE AND A.SELECTED_FI_CODE = B.FI_CODE AND "
    + "A.SELECTED_PAYMENT_MTD_CODE = C.PAYMENT_MTD_CODE AND A.SELECTED_FI_CODE = C.FI_CODE AND "
    + "A.APP_ID = B.APP_ID AND A.APP_BRANCH_CODE = B.APP_BRANCH_CODE AND " + "A.PAYMENT_STATUS IN ('" + IPaymentStatus.IN_PROGRESS
    + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '" + IPaymentStatus.TEMP_UNAVAILABLE
    + "') AND " + "A.REC_RETRY_COUNT < B.MAX_REC_COUNT AND " + //recovery retry count
    "(UNIX_TIMESTAMP(NOW()) - UNIX_TIMESTAMP(A.CREATE_DT))/(24 * 60 * 60) < B.MAX_REC_DAY AND " + //recovery threshold (in days)
    "(UNIX_TIMESTAMP(NOW()) - UNIX_TIMESTAMP(A.LAST_UPDATE_DT)) >= C.REC_TIMEOUT_1  " + //timeout (in seconds)
    " UNION ALL " + //Outstanding transactions which does not have payment mtd code, fi code
    "SELECT PAYMENT_ID, APP_ID, APP_BRANCH_CODE, TRAN_ID, ATTEMPT_NO FROM PA_POS_PAY_TRAN WHERE "
    + "SELECTED_PAYMENT_MTD_CODE IS NULL AND SELECTED_FI_CODE IS NULL AND " + "PAYMENT_STATUS IN ('" + IPaymentStatus.IN_PROGRESS
    + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '" + IPaymentStatus.TEMP_UNAVAILABLE
    + "') AND " + "rec_retry_count < ? AND " + //default recovery retry count
    "(UNIX_TIMESTAMP(NOW()) - UNIX_TIMESTAMP(CREATE_DT))/ (24 * 60 * 60) < ? AND " + //default recovery threshold (in days)
    "(UNIX_TIMESTAMP(NOW()) - UNIX_TIMESTAMP(LAST_UPDATE_DT)) >=  ?  limit ?"; //default timeout (in seconds)

  /**
   * Constructor of mySQL background recovery data access object
   */
  public MySQLBackgroundRecoveryDAO() {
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
  public List<OutstandingPaymentTxnInfo> getOutstandingPaymentIDList(int defaultMaxRecoveryCount, int defaultMaxRecoveryDay, int defaultRecoveryTimeout , int defaultBatchSize)
    throws Exception {
    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    List<OutstandingPaymentTxnInfo> result = new ArrayList<OutstandingPaymentTxnInfo>();

    try {
      connection = dataSource.getConnection();
      statement = connection.prepareStatement(SELECT_OUTSTANDING_PAYMENT_TXN_SQL);
      statement.setInt(1, defaultMaxRecoveryCount);
      statement.setInt(2, defaultMaxRecoveryDay);
      statement.setInt(3, defaultRecoveryTimeout);
      statement.setInt(4, defaultBatchSize);

      resultSet = statement.executeQuery();

      while (resultSet.next()) {
        OutstandingPaymentTxnInfo outstandingPaymentTxnInfo = new OutstandingPaymentTxnInfo();
        outstandingPaymentTxnInfo.setPaymentID(resultSet.getString(1));
        outstandingPaymentTxnInfo.setApplicationID(resultSet.getString(2));
        outstandingPaymentTxnInfo.setBranchCode(resultSet.getString(3));
        outstandingPaymentTxnInfo.setTransactionID(resultSet.getString(4));
        outstandingPaymentTxnInfo.setAttemptNo(resultSet.getInt(5));

        result.add(outstandingPaymentTxnInfo);
      }

    } catch (RuntimeException e) {
      logError("Runtime exception raised in getOutstandingPaymentIDList", e);
      throw e;
      //e.printStackTrace();
    } catch (Exception e) {
      logError("General exception raised in getOutstandingPaymentIDList", e);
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

        logError("SQLException raised in getOutstandingPaymentIDList", e);
        throw e;
        //e.printStackTrace();
      }
    }
    return result;
  }

}

