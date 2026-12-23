/********************************************
 * Copyright (c) 2007 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author 
 *
 * Creation Date: 2007/11/09 12:00:00
 * Last Update Date: 
 *
 ********************************************/
package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Data structure to hold payment transaction detail information.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class EnquiryPaymentTransactionInfo implements Serializable {

	@Serial
	private static final long   serialVersionUID = 1L; 
	
	private String tranID;
	private String appID;
	private String appBranchCode;
	private String appRefID;
	private double paymentAmt;
	private String paymentStatus;
    private String selectedFiCode;
    private String selectedPaymentMethodCode;
    private String selectedChannelType;
    private String selectedSubType;
	private String merchantID;
	private Date	 psdrGenDateTime;
	private String fiLinkKey;
	private String fiTraceKey;
	private String fiDisplayName;
	private String appName;
	private String brandName;
	private String currencyCode;
	private String locale;
	private String responseCode;
	private Date	 settlementDate;
	private String paymentID;
	private int		 attemptNo;
	private	Date	 createDateTime;
	private String verStatus;
	
	
	/**
	 * Retrieve the transaction ID.
	 * @return Transaction ID is returned.
	 */
	public String getTranID() {
		return tranID;
	}
	
	/**
	 * Set the transaction ID.
	 * @param tranID Transaction ID to set.
	 */
	public void setTranID(String tranID) {
		this.tranID = tranID;
	}
		
	/**
	 * Retrieve the application ID.
	 * @return Application ID is returned.
	 */
	public String getAppID() {
		return appID;
	}
	
	/**
	 * Set the application ID.
	 * @param appID Application ID to set.
	 */
	public void setAppID(String appID) {
		this.appID = appID;
	}	

	/**
	 * Retrieve the application branch code.
	 * @return Application Branch Code is returned.
	 */
	public String getAppBranchCode() {
		return appBranchCode;
	}
	
	/**
	 * Set the application branch code.
	 * @param appBranchCode Application Branch Code to set.
	 */
	public void setAppBranchCode(String appBranchCode) {
		this.appBranchCode = appBranchCode;
	}		
	
	/**
	 * Retrieve the application reference ID.
	 * @return Application Reference ID is returned.
	 */
	public String getAppRefID() {
		return appRefID;
	}
	
	/**
	 * Set the application reference ID.
	 * @param appRefID Application Reference ID to set.
	 */
	public void setAppRefID(String appRefID) {
		this.appRefID = appRefID;
	}			
	
	/**
	 * Retrieve the payment amount.
	 * @return Payment Amount is returned.
	 */
	public double getPaymentAmt() {
		return paymentAmt;
	}
	
	/**
	 * Set the payment amount.
	 * @param paymentAmt Payment Amount to set.
	 */
	public void setPaymentAmt(double paymentAmt) {
		this.paymentAmt = paymentAmt;
	}				
	
	/**
	 * Retrieve the payment status.
	 * @return Payment Status is returned.
	 */
	public String getPaymentStatus() {
		return paymentStatus;
	}
	
	/**
	 * Set the payment status.
	 * @param paymentStatus Payment Status to set.
	 */
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}					

	/**
	 * Retrieve the selected financial institution code.
	 * @return Selected financial institution code is returned.
	 */
	public String getSelectedFiCode() {
		return selectedFiCode;
	}

	/**
	 * Set the selected financial institution code.
	 * @param selectedFiCode Selected financial institution code to set.
	 */
	public void setSelectedFiCode(String selectedFiCode) {
		this.selectedFiCode = selectedFiCode;
	}

	/**
	 * Retrieve the selected payment method code.
	 * @return Selected payment method code is returned.
	 */
	public String getSelectedPaymentMethodCode() {
		return selectedPaymentMethodCode;
	}

	/**
	 * Set the selected payment method code.
	 * @param selectedPaymentMethodCode Selected payment method code to set.
	 */
	public void setSelectedPaymentMethodCode(String selectedPaymentMethodCode) {
		this.selectedPaymentMethodCode = selectedPaymentMethodCode;
	}
		
	/**
	 * Retrieve the merchant ID.
	 * @return Merchant ID is returned.
	 */
	public String getMerchantID() {
		return merchantID;
	}
	
	/**
	 * Set the merchant ID.
	 * @param merchantID Merchant ID to set.
	 */
	public void setMerchantID(String merchantID) {
		this.merchantID = merchantID;
	}						
	
	/**
	 * Retrieve the PSDR generation date time.
	 * @return PSDR generation date time is returned.
	 */
	public Date getPsdrGenDateTime() {
		return psdrGenDateTime;
	}
	
	/**
	 * Set the PSDR generation date time.
	 * @param psdrGenDateTime PSDR generation date time to set.
	 */
	public void setPsdrGenDateTime(Date psdrGenDateTime) {
		this.psdrGenDateTime = psdrGenDateTime;
	}							
	
	/**
	 * Retrieve the financial institution link key.
	 * @return Financial institution link key is returned.
	 */
	public String getFiLinkKey() {
		return fiLinkKey;
	}
	
	/**
	 * Set the financial institution link key.
	 * @param fiLinkKey Financial institution link key to set.
	 */
	public void setFiLinkKey(String fiLinkKey) {
		this.fiLinkKey = fiLinkKey;
	}							
	
	/**
	 * Retrieve the financial institution trace key.
	 * @return Financial institution trace key is returned.
	 */
	public String getFiTraceKey() {
		return fiTraceKey;
	}
	
	/**
	 * Set the financial institution trace key.
	 * @param fiTraceKey Financial institution trace key to set.
	 */
	public void setFiTraceKey(String fiTraceKey) {
		this.fiTraceKey = fiTraceKey;
	}
	
	/**
	 * Retrieve the merchant name.
	 * @return Merchant name is returned.
	 */
	public String getFiDisplayName() {
		return fiDisplayName;
	}
	
	/**
	 * Set the merchant name.
	 * @param fiDisplayName Merchant name to set.
	 */
	public void setFiDisplayName(String fiDisplayName) {
		this.fiDisplayName = fiDisplayName;
	}
	
	/**
	 * Retrieve the application name.
	 * @return Application name is returned.
	 */
	public String getAppName() {
		return appName;
	}
	
	/**
	 * Set the application name.
	 * @param appName Application name to set.
	 */
	public void setAppName(String appName) {
		this.appName = appName;
	}
	
	/**
	 * Retrieve the brand name.
	 * @return Brand name is returned.
	 */
	public String getBrandName() {
		return brandName;
	}
	
	/**
	 * Set the brand name.
	 * @param brandName Brand name to set.
	 */
	public void setBrandName(String brandName) {
		this.brandName = brandName;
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
	 * Retrieve the locale.
	 * @return locale Locale is returned.
	 */
	public String getLocale() {
		return locale;
	}
	
	/**
	 * Set the locale.
	 * @param locale Locale to set.
	 */
	public void setLocale(String locale) {
		this.locale = locale;
	}
	
	/**
	 * Retrieve the response code.
	 * @return Response code is returned.
	 */
	public String getResponseCode() {
		return responseCode;
	}
	
	/**
	 * Set the response code.
	 * @param responseCode Response code to set.
	 */
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	/**
	 * Retrieve the settlement date.
	 * @return Settlement date is returned.
	 */
	public Date getSettlementDate() {
		return settlementDate;
	}
	
	/**
	 * Set the settlement date.
	 * @param settlementDate Settlement date to set.
	 */
	public void setSettlementDate(Date settlementDate) {
		this.settlementDate = settlementDate;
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
	 * Retrieve the attempt no.
	 * @return Attempt no. is returned.
	 */
	public int getAttemptNo() {
		return attemptNo;
	}
	
	/**
	 * Set the attempt no.
	 * @param attemptNo Attempt no. to set.
	 */
	public void setAttemptNo(int attemptNo) {
		this.attemptNo = attemptNo;
	}
	
	/**
	 * Retrieve the Record creation date time.
	 * @return Record creation date time is returned.
	 */
	public Date getCreateDateTime() {
		return createDateTime;
	}
	
	/**
	 * Set the Record creation date time.
	 * @param createDateTime Record creation date time to set.
	 */
	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}

	/**
	 * Retrieve the 3D authentication status.
	 * @return verStatus is returned.
	 */
	public String getVerStatus() {
		return verStatus;
	}
	
	/**
	 * Set the 3D authentication status.
	 * @param verStatus 3D authentication status to set.
	 */
	public void setVerStatus(String verStatus) {
		this.verStatus = verStatus;
	}

	public String getSelectedChannelType() {
		return selectedChannelType;
	}

	public void setSelectedChannelType(String selectedChannelType) {
		this.selectedChannelType = selectedChannelType;
	}

	public String getSelectedSubType() {
		return selectedSubType;
	}

	public void setSelectedSubType(String selectedSubType) {
		this.selectedSubType = selectedSubType;
	}
		
}
