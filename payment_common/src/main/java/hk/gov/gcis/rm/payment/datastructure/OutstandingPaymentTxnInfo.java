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
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;

/**
 * Stores outstanding payment transaction details.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/08/08 09:31:41  stanley
 * <br/>For new payment client kit package
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class OutstandingPaymentTxnInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  /**
   * Field _paymentID
   */
  private String _paymentID;

  /**
   * Field _applicationID
   */
  private String _applicationID;

  /**
   * Field _branchCode
   */
  private String _branchCode;

  /**
   * Field _transactionID
   */
  private String _transactionID;

  /**
   * Field _attemptNo
   */
  private int _attemptNo;

  /**
   * Returns the value of field 'applicationID'.
   * 
   * @return String
   * @return the value of field 'applicationID'.
   */
  public String getApplicationID() {
    return this._applicationID;
  } //-- String getApplicationID() 

  /**
   * Returns the value of field 'attemptNo'.
   * 
   * @return int
   * @return the value of field 'attemptNo'.
   */
  public int getAttemptNo() {
    return this._attemptNo;
  } //-- int getAttemptNo() 

  /**
   * Returns the value of field 'branchCode'.
   * 
   * @return String
   * @return the value of field 'branchCode'.
   */
  public String getBranchCode() {
    return this._branchCode;
  } //-- String getBranchCode() 

  /**
   * Returns the value of field 'paymentID'.
   * 
   * @return String
   * @return the value of field 'paymentID'.
   */
  public String getPaymentID() {
    return this._paymentID;
  } //-- String getPaymentID() 

  /**
   * Returns the value of field 'transactionID'.
   * 
   * @return String
   * @return the value of field 'transactionID'.
   */
  public String getTransactionID() {
    return this._transactionID;
  } //-- String getTransactionID() 

  /**
   * Sets the value of field 'applicationID'.
   * 
   * @param applicationID the value of field 'applicationID'.
   */
  public void setApplicationID(String applicationID) {
    this._applicationID = applicationID;
  } //-- void setApplicationID(String) 

  /**
   * Sets the value of field 'attemptNo'.
   * 
   * @param attemptNo the value of field 'attemptNo'.
   */
  public void setAttemptNo(int attemptNo) {
    this._attemptNo = attemptNo;
  } //-- void setAttemptNo(int) 

  /**
   * Sets the value of field 'branchCode'.
   * 
   * @param branchCode the value of field 'branchCode'.
   */
  public void setBranchCode(String branchCode) {
    this._branchCode = branchCode;
  } //-- void setBranchCode(String) 

  /**
   * Sets the value of field 'paymentID'.
   * 
   * @param paymentID the value of field 'paymentID'.
   */
  public void setPaymentID(String paymentID) {
    this._paymentID = paymentID;
  } //-- void setPaymentID(String) 

  /**
   * Sets the value of field 'transactionID'.
   * 
   * @param transactionID the value of field 'transactionID'.
   */
  public void setTransactionID(String transactionID) {
    this._transactionID = transactionID;
  } //-- void setTransactionID(String) 

}
