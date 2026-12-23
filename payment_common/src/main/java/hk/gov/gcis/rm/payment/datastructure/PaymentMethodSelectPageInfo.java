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
 * Data structure to hold payment method select page information.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7.2.2  2008/03/07 03:07:49  stanley
 * <br/>add PaymentMethodDowntimeInfo
 * <br/>
 * <br/>Revision 1.7.2.1  2007/08/14 06:21:31  stanley
 * <br/>add FI display name
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/05 02:26:16  alexis
 * <br/>Add merchant ID
 * <br/>
 * <br/>Revision 1.4  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:55  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:37  alexis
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
public class PaymentMethodSelectPageInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String paymentID;
  private String applicationID;
  private String branchCode;
  private String transactionID;
  private String appReferenceID;
  private String currencyCode;
  private int paymentAmount;
  private String locale;
  private String applicationName;
  private String applicationRemark;
  private String fiDisplayName;
  private PaymentMethodInfo[] availPaymentMtdList;
  private PaymentMethodDowntimeInfo[] unavailPaymentMtdList;

  /**
   * Retrieve the application ID.
   * @return Application ID is returned.
   */
  public String getApplicationID() {
    return applicationID;
  }
	
  /**
   * Set the application ID.
   * @param applicationID Application ID to set.
   */
  public void setApplicationID(String applicationID) {
    this.applicationID = applicationID;
  }
	
  /**
   * Retrieve the application name.
   * @return Application name is returned.
   */
  public String getApplicationName() {
    return applicationName;
  }
	
  /**
   * Set the application name.
   * @param applicationName Application name to set.
   */
  public void setApplicationName(String applicationName) {
    this.applicationName = applicationName;
  }
	
  /**
   * Retrieve the application remark.
   * @return Application remark is returned.
   */
  public String getApplicationRemark() {
    return applicationRemark;
  }
	
  /**
   * Set the application remark.
   * @param applicationRemark Application remark to set.
   */
  public void setApplicationRemark(String applicationRemark) {
    this.applicationRemark = applicationRemark;
  }

  /**
   * Retrieve the fi display name.
   * @return Fi display name is returned.
   */
  public String getFiDisplayName() {
    return fiDisplayName;
  }
	
  /**
   * Set the fi display name.
   * @param fiDisplayName Fi display name to set.
   */
  public void setFiDisplayName(String fiDisplayName) {
    this.fiDisplayName = fiDisplayName;
  }
				
  /**
   * Retrieve the application reference ID.
   * @return Application reference ID is returned.
   */
  public String getAppReferenceID() {
    return appReferenceID;
  }
	
  /**
   * Set the application reference ID.
   * @param appReferenceID Application reference ID to set.
   */
  public void setAppReferenceID(String appReferenceID) {
    this.appReferenceID = appReferenceID;
  }
	
  /**
   * Retrieve the available payment method list.
   * @return List of available payment method is returned.
   */
  public PaymentMethodInfo[] getAvailPaymentMtdList() {
    if (availPaymentMtdList == null) {
      return null;
    } 
			
    PaymentMethodInfo[] copyOfAvailPaymentMtdList = new PaymentMethodInfo[ availPaymentMtdList.length ];
    System.arraycopy(availPaymentMtdList, 0, copyOfAvailPaymentMtdList, 0, availPaymentMtdList.length); 
    return copyOfAvailPaymentMtdList;
		
  }
	
  /**
   * Set the available payment method list.
   * @param availPaymentMtdList List of available payment method to set.
   */
  public void setAvailPaymentMtdList(PaymentMethodInfo[] availPaymentMtdList) {
		
    if (availPaymentMtdList == null) {
      this.availPaymentMtdList = null;
    } else {
      PaymentMethodInfo[] copyOfAvailPaymentMtdList = new PaymentMethodInfo[ availPaymentMtdList.length ];
			
      System.arraycopy(availPaymentMtdList, 0, copyOfAvailPaymentMtdList, 0, availPaymentMtdList.length); 
      this.availPaymentMtdList = copyOfAvailPaymentMtdList;
    }
  }
	
  /**
   * Retrieve the unavailable payment method list.
   * @return List of unavailable payment method is returned.
   */
  public PaymentMethodDowntimeInfo[] getUnavailPaymentMtdList() {
    if (unavailPaymentMtdList == null) {
      return null;
    } 
			
    PaymentMethodDowntimeInfo[] copyOfUnavailPaymentMtdList = new PaymentMethodDowntimeInfo[ unavailPaymentMtdList.length ];
    System.arraycopy(unavailPaymentMtdList, 0, copyOfUnavailPaymentMtdList, 0, unavailPaymentMtdList.length); 
    return copyOfUnavailPaymentMtdList;
		
  }
	
  /**
	 * Set the unavailable payment method list.
	 * @param unavailPaymentMtdList List of unavailable payment method to set.
	 */
  public void setUnavailPaymentMtdList(PaymentMethodDowntimeInfo[] unavailPaymentMtdList) {
		
    if (unavailPaymentMtdList == null) {
      this.unavailPaymentMtdList = null;
    } else {
      PaymentMethodDowntimeInfo[] copyOfUnavailPaymentMtdList = new PaymentMethodDowntimeInfo[ unavailPaymentMtdList.length ];
			
      System.arraycopy(unavailPaymentMtdList, 0, copyOfUnavailPaymentMtdList, 0, unavailPaymentMtdList.length); 
      this.unavailPaymentMtdList = copyOfUnavailPaymentMtdList;
    }
  }	

  /**
   * Retrieve the application branch code.
   * @return Application branch code is returned.
   */
  public String getBranchCode() {
    return branchCode;
  }

  /**
   * Set the application branch code.
   * @param branchCode Application branch code to set.
   */
  public void setBranchCode(String branchCode) {
    this.branchCode = branchCode;
  }
	
  /**
   * Retrieve the currency code.
   * @return Currency code is returned.
   */
  public String getCurrencyCode() {
    return currencyCode;
  }
	
  /**
   * Set the currency code.
   * @param currencyCode Currency code to set.
   */
  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }
	
  /**
   * Retrieve the locale code.
   * @return Locale code is returned.
   */
  public String getLocale() {
    return locale;
  }
	
  /**
   * Set the locale code.
   * @param locale Locale code to set.
   */
  public void setLocale(String locale) {
    this.locale = locale;
  }
	
  /**
   * Retrieve the payment amount.
   * @return Payment amount is returned.
   */
  public int getPaymentAmount() {
    return paymentAmount;
  }
	
  /**
   * Set the payment amount.
   * @param paymentAmount Payment amount to set.
   */
  public void setPaymentAmount(int paymentAmount) {
    this.paymentAmount = paymentAmount;
  }
	
  /**
   * Retrieve the payment ID.
   * @return Payment ID is returned.
   */
  public String getPaymentID() {
    return paymentID;
  }
	
  /**
   * Set the payment ID.
   * @param paymentID Payment ID to set.
   */
  public void setPaymentID(String paymentID) {
    this.paymentID = paymentID;
  }
	
  /**
   * Retrieve the transaction ID.
   * @return Transaction ID is returned.
   */
  public String getTransactionID() {
    return transactionID;
  }
	
  /**
   * Set the transaction ID.
   * @param transactionID Transaction ID to set.
   */
  public void setTransactionID(String transactionID) {
    this.transactionID = transactionID;
  }
	
}
