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
import java.util.Date;

/**
 * Data structure to hold payment receipt info.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2017/05/08 09:16:36  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.6.2.1  2017/04/28 09:27:08  marcus
 * <br/>add selectedChannelType and selectedSubType
 * <br/>
 * <br/>Revision 1.5  2007/02/22 10:15:54  stanley
 * <br/>fix: missing response code field
 * <br/>
 * <br/>Revision 1.4  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.1  2006/06/08 04:04:10  alexis
 * <br/>Revise Payment Source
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

public class PSDR implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long   serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	private String   transactionID;

    private String   applicationID;

    private String   branchCode;

    private String   applicationRefID;

    private int      attemptNo;

    private String   currencyCode;

    private double   paymentAmount;

    private String   locale;

    private String   paymentID;

    private String   paymentStatus;

    private String   selectedFiCode;

    private String   selectedPaymentMethodCode;
    
    private String   selectedChannelType;
    
    private String   selectedSubType;

    private String   merchantID;

    private String   brandName;

    private String   fiLinkKey;

    private String   fiTraceKey;

    private String   paymentSummaryHTML;

    private String   paymentSummaryXML;

    private Date     psdrGenDateTime;
    
    private String   responseCode;
    
    private String   rejectReason;
    
    private boolean  canRetry;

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
	 * Retrieve the application reference ID.
	 * @return Application reference ID is returned.
	 */
	public String getApplicationRefID() {
		return applicationRefID;
	}

	/**
	 * Set the application reference ID.
	 * @param applicationRefID Application reference ID to set.
	 */
	public void setApplicationRefID(String applicationRefID) {
		this.applicationRefID = applicationRefID;
	}

	/**
	 * Retrieve the attempt number.
	 * @return Attempt number is returned.
	 */
	public int getAttemptNo() {
		return attemptNo;
	}

	/**
	 * Set the attempt number.
	 * @param attemptNo Attempt number ID to set.
	 */
	public void setAttemptNo(int attemptNo) {
		this.attemptNo = attemptNo;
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
	 * Retrieve the retry indicator.
	 * @return Retry indicator is returned.
	 */
	public boolean getCanRetry() {
		return canRetry;
	}

	/**
	 * Set the retry indicator.
	 * @param canRetry Retry indicator to set.
	 */
	public void setCanRetry(boolean canRetry) {
		this.canRetry = canRetry;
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
	 * Retrieve the payment amount.
	 * @return Payment amount is returned.
	 */
	public double getPaymentAmount() {
		return paymentAmount;
	}

	/**
	 * Set the payment amount.
	 * @param paymentAmount Payment amount to set.
	 */
	public void setPaymentAmount(double paymentAmount) {
		this.paymentAmount = paymentAmount; //$IGN_Avoid_using_float_or_double$<Working as intended>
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
	 * Retrieve the payment status.
	 * @return Payment status is returned.
	 */
	public String getPaymentStatus() {
		return paymentStatus;
	}

	/**
	 * Set the payment status.
	 * @param paymentStatus Payment status to set.
	 */
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	/**
	 * Retrieve the payment summary html page.
	 * @return Payment summary html page is returned.
	 */
	public String getPaymentSummaryHTML() {
		return paymentSummaryHTML;
	}

	/**
	 * Set the payment summary html page.
	 * @param paymentSummaryHTML Payment summary html page to set.
	 */
	public void setPaymentSummaryHTML(String paymentSummaryHTML) {
		this.paymentSummaryHTML = paymentSummaryHTML;
	}

	/**
	 * Retrieve the payment summary xml page.
	 * @return Payment summary xml page is returned.
	 */
	public String getPaymentSummaryXML() {
		return paymentSummaryXML;
	}

	/**
	 * Set the payment summary xml page.
	 * @param paymentSummaryXML Payment summary xml page to set.
	 */
	public void setPaymentSummaryXML(String paymentSummaryXML) {
		this.paymentSummaryXML = paymentSummaryXML;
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
	 * Retrieve the reject reason.
	 * @return Reject reason is returned.
	 */
	public String getRejectReason() {
		return rejectReason;
	}

	/**
	 * Set the reject reason.
	 * @param rejectReason Reject reason to set.
	 */
	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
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

	/**
	 * @return the selectedChannelType
	 */
	public String getSelectedChannelType() {
		return selectedChannelType;
	}

	/**
	 * @param selectedChannelType the selectedChannelType to set
	 */
	public void setSelectedChannelType(String selectedChannelType) {
		this.selectedChannelType = selectedChannelType;
	}

	/**
	 * @return the selectedSubType
	 */
	public String getSelectedSubType() {
		return selectedSubType;
	}

	/**
	 * @param selectedSubType the selectedSubType to set
	 */
	public void setSelectedSubType(String selectedSubType) {
		this.selectedSubType = selectedSubType;
	}

	@Override
	public String toString() {
		return "PSDR [transactionID=" + transactionID + ", applicationID=" + applicationID + ", branchCode="
				+ branchCode + ", applicationRefID=" + applicationRefID + ", attemptNo=" + attemptNo + ", currencyCode="
				+ currencyCode + ", paymentAmount=" + paymentAmount + ", locale=" + locale + ", paymentID=" + paymentID
				+ ", paymentStatus=" + paymentStatus + ", selectedFiCode=" + selectedFiCode
				+ ", selectedPaymentMethodCode=" + selectedPaymentMethodCode + ", selectedChannelType="
				+ selectedChannelType + ", selectedSubType=" + selectedSubType + ", merchantID=" + merchantID
				+ ", brandName=" + brandName + ", fiLinkKey=" + fiLinkKey + ", fiTraceKey=" + fiTraceKey
				+ ", paymentSummaryHTML=" + paymentSummaryHTML + ", paymentSummaryXML=" + paymentSummaryXML
				+ ", psdrGenDateTime=" + psdrGenDateTime + ", responseCode=" + responseCode + ", rejectReason="
				+ rejectReason + ", canRetry=" + canRetry + "]";
	}


}
