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

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.TempTran;
import hk.gov.gcis.rm.payment.datastructure.OutstandingPaymentTxnInfo;

import java.util.List;

/**
 * Interface of background recovery data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2016/04/20 07:48:32  marcus
 * <br/>split background recovery to batch
 * <br/>
 * <br/>Revision 1.10  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.9  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2006/10/09 04:18:22  alexis
 * <br/>Extract common background recovery logic to base class. Add oracle DAO implementation.
 * <br/>
 * <br/>Revision 1.7  2006/06/28 04:07:08  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:04  alexis
 * <br/>Revise Payment Source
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
public interface IBackgroundRecoveryDAO extends IDAO {

  /**
   * Get list of outstanding payment ID.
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
    throws Exception;

  /**
   * Get next recovery count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getNextRecoveryNoByPaymentID(String paymentID)
    throws Exception;

  /**
   * Get next recovery count by transaction ID and attempt no.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt no
   * @return Next recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getNextRecoveryNoByTranIDAttemptNo(String tranID, int attemptNo)
    throws Exception;

  /**
   * Get current recovery count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Current recovery count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getRecoveryNoByPaymentID(String paymentID)
    throws Exception;

  /**
   * Get current attempt count by payment ID.
   *
   * @param paymentID Payment ID
   * @return Current attempt count is returned.
   * @throws Exception Occurs when there is database related error.
   */
  public int getAttemptNoByPaymentID(String paymentID)
    throws Exception;

  /**
   * Check if the payment transaction exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPaymentTranExists(String tranID, int attemptNo)
    throws Exception;

  /**
   * Check if the payment transaction summary exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the payment transaction summary is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPaymentTranSummaryExists(String tranID, int attemptNo)
    throws Exception;

  /**
   * Check if the PSDR exists.
   *
   * @param tranID Transaction ID
   * @param attemptNo Attempt count
   * @return A boolean showing existence of the PSDR is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean isPSDRExists(String tranID, int attemptNo)
    throws Exception;
  
	/**
	 * Get list of temporary transaction
	 * @param recoveryTimeout time out in second
	 */
	public List<TempTran> getTempTranList(int recoveryTimeout, int recoveryBatchSize) throws Exception;
}
