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
package hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment;

import java.util.List;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.datastructure.FPSOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PSDO;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Interface of online payment data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2017/06/13 09:25:15  marcus
 * <br/>add getMinAttempNoByTranId
 * <br/>
 * <br/>Revision 1.9.2.3  2017/06/08 08:42:30  marcus
 * <br/>background recovery for mobile payment
 * <br/>
 * <br/>Revision 1.9.2.2  2017/04/20 08:24:01  marcus
 * <br/>check application id and branch id with database record
 * <br/>
 * <br/>Revision 1.9.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.9  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.7  2006/06/20 04:08:45  alexis
 * <br/>Add new payment client method
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:05  alexis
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
public interface IOnlinePaymentDAO extends IDAO {

  /**
   * Check if the application ID exists.
   *
   * @param applicationID Application ID
   * @return A boolean showing existence of the application ID is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean checkApplicationID(String applicationID)
    throws Exception;

  /**
   * Check if the application branch code exists.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @return A boolean showing existence of the application branch code of this application is returned
   * @throws Exception Occurs when there is database related error.
   */
  public boolean checkBranchCode(String applicationID, String branchCode)
    throws Exception;
  
	/**
	 * Check if the settings exist in merchant table. 
	 *
	 * @param fiCode the FI code
	 * @param paymentMtdCode the payment method code
	 * @param applicationID the application identity
	 * @param branchCode the branch code
	 * @return true, if successful
	 * @throws Exception the exception
	 */
	public boolean checkSettingInMerchantTable(String fiCode, String paymentMtdCode,String applicationID, String branchCode )throws Exception ;
	
	/**
	 * Check if the settings exist in pay method table. 
	 *
	 * @param fiCode the FI code
	 * @param paymentMtdCode the payment method code
	 * @return true, if successful
	 * @throws Exception the exception
	 */
	public boolean checkSettingInPayMethod (String fiCode, String paymentMtdCode)throws Exception ;
  /**
   * Get payment transaction details by transaction ID.
   *
   * @param tranID Transaction ID
   * @return List of payment transaction details is returned
   * @throws Exception Occurs when there is database related error.
   */
  public List<String> getPayTranInfoByTranID(String tranID)
    throws Exception;

  /**
   * Get next attempt count by transaction ID.
   *
   * @param tranID Transaction ID
   * @return Next attempt count is returned
   * @throws Exception Occurs when there is database related error.
   */
  public int getNextAttemptNoByTranID(String tranID)
    throws Exception;

  /**
   * Get last attempt count by transaction ID.
   *
   * @param tranID Transaction ID
   * @return Last attempt count is returned
   * @throws Exception Occurs when there is database related error.
   */
  public int getLastAttemptNoByTranID(String tranID)
    throws Exception;
  
  /**
   * Get minimum attempt number
   * @param tranId transaction id
   * @return minimum attempt number if found, other return null
   * @throws Exception
   */
  public Integer getMinAttempNoByTranId(String tranId)  throws Exception;
  /**
   * Get list of available payment method.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param currencyCode Currency code
   * @return List of available payment method is returned
   * @throws Exception Occurs when there is database related error.
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode)
    throws Exception;

  /**
   * Get list of available payment method which is below the given payment amount.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param currencyCode Currency code
   * @param paymentAmount Payment Amount
   * @return List of available payment method is returned
   * @throws Exception Occurs when there is database related error.
   */
  public List<String> getAvailablePaymentMethodList(String applicationID, String branchCode, String currencyCode, int paymentAmount)
    throws Exception;

  /**
   * Get list of payment method status info.
   *
   * @param applicationID         Application ID
   * @param branchCode            Application branch Code
   * @return List of payment method status info is returned
   * @throws PaymentException Occurs when fails to retrieve payment methods and availability status from database.
   */
  public List<Object[]> getPaymentMethodStatusList(String applicationID, String branchCode)
    throws Exception;

//  /**
//   * Get list of preferred receive payment result application url.
//   *
//   * @param transactionID         			 Transaction ID
//   * @return List of preferred receive payment result application url is returned
//   * @throws PaymentException Occurs when fails to retrieve preferred receive payment result application url from database.
//   */
//  public List<String> getPrefReceivePaymentResultApplicationUrlList(String transactionID)
//    throws Exception;

  
  /**
   * Remove temperate transaction
   * @param appId application id
   * @param branchCode branch code
   * @param tranId transaction id
   * @param timeToken time token
   * @return number of record is removed
   * @throws Exception
   */
  public int removeTempTran(String appId, String branchCode, String tranId, String timeToken)  throws Exception;
  
  /**
   * Check record is in pay tran table
   * @param tranId transaction id
   * @param attemptNo attemptNo
   * @return true if record is found
   * @throws Exception
   */
  public boolean isRecordInPayTran(String tranId, int attemptNo)  throws Exception;
  

  /**
   * Retrieve FPSOrderResponse object containing the signature.
   *
   * @param paymentToken Payment Token
   * @return FPSOrderResponse with signature
   * @throws Exception
   */
  public FPSOrderResponse retrieveFPSOrderResponseSignature(String paymentToken) throws Exception;
  
}
