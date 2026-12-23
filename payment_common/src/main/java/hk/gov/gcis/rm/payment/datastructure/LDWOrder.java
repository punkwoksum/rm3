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
import java.util.Locale;

/**
 * Data structure to hold LDW order
 */
public class LDWOrder implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>

	/**
	 * Field _transactionID
	 */
	private String _transactionID;

	/**
	 * Field _applicationID
	 */
	private String _applicationID;

	/**
	 * Field _branchCode
	 */
	private String _branchCode;

	/**
	 * Field _applicationRefID
	 */
	private String _applicationRefID;

	/**
	 * Field _currencyCode
	 */
	private String _currencyCode;

	/**
	 * Field _paymentAmount
	 */
	private double _paymentAmount;

	/**
	 * Field _locale
	 */
	private Locale _locale;

	/**
	 * Field _IPAddr
	 */
	private String _IPAddr;

	/**
	 * Field _ldwOrderGenDateTime
	 */
	private Date _ldwOrderGenDateTime;

	/**
	 * Field _pay option
	 */
	private String _payOption;
	
	/**
	 * Field _userIP
	 */
	private String _userIP;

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
	 * Returns the value of field 'applicationRefID'.
	 * 
	 * @return String
	 * @return the value of field 'applicationRefID'.
	 */
	public String getApplicationRefID() {
		return this._applicationRefID;
	} //-- String getApplicationRefID() 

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
	 * Returns the value of field 'currencyCode'.
	 * 
	 * @return String
	 * @return the value of field 'currencyCode'.
	 */
	public String getCurrencyCode() {
		return this._currencyCode;
	} //-- String getCurrencyCode() 

	/**
	 * Returns the value of field 'IPAddr'.
	 * 
	 * @return String
	 * @return the value of field 'IPAddr'.
	 */
	public String getIPAddr() {
		return this._IPAddr;
	} //-- String getIPAddr() 

	/**
	 * Returns the value of field 'locale'.
	 * 
	 * @return String
	 * @return the value of field 'locale'.
	 */
	public Locale getLocale() {
		return this._locale;
	} //-- String getLocale() 

	/**
	 * Returns the value of field 'ldwOrderGenDateTime'.
	 * 
	 * @return Date
	 * @return the value of field 'ldwOrderGenDateTime'.
	 */
	public Date getLDWOrderGenDateTime() {
		return this._ldwOrderGenDateTime;
	} //-- java.util.Date getLDWOrderGenDateTime() 

	/**
	 * Returns the value of field 'paymentAmount'.
	 * 
	 * @return double
	 * @return the value of field 'paymentAmount'.
	 */
	public double getPaymentAmount() {
		return this._paymentAmount;
	} //-- double getPaymentAmount() 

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
	 * Sets the value of field 'applicationRefID'.
	 * 
	 * @param applicationRefID the value of field 'applicationRefID'
	 */
	public void setApplicationRefID(String applicationRefID) {
		this._applicationRefID = applicationRefID;
	} //-- void setApplicationRefID(String) 

	/**
	 * Sets the value of field 'branchCode'.
	 * 
	 * @param branchCode the value of field 'branchCode'.
	 */
	public void setBranchCode(String branchCode) {
		this._branchCode = branchCode;
	} //-- void setBranchCode(String) 

	/**
	 * Sets the value of field 'currencyCode'.
	 * 
	 * @param currencyCode the value of field 'currencyCode'.
	 */
	public void setCurrencyCode(String currencyCode) {
		this._currencyCode = currencyCode;
	} //-- void setCurrencyCode(String) 

	/**
	 * Sets the value of field 'IPAddr'.
	 * 
	 * @param IPAddr the value of field 'IPAddr'.
	 */
	public void setIPAddr(String IPAddr) {
		this._IPAddr = IPAddr;
	} //-- void setIPAddr(String) 

	/**
	 * Sets the value of field 'locale'.
	 * 
	 * @param locale the value of field 'locale'.
	 */
	public void setLocale(Locale locale) {
		this._locale = locale;
	} //-- void setLocale(String) 

	/**
	 * Sets the value of field '_ldwOrderGenDateTime'.
	 * 
	 * @param _ldwOrderGenDateTime the value of field '_ldwOrderGenDateTime'.
	 */
	public void setLDWOrderGenDateTime(Date _ldwOrderGenDateTime) {
		this._ldwOrderGenDateTime = _ldwOrderGenDateTime;
	} //-- void setLDWOrderGenDateTime(java.util.Date) 

	/**
	 * Sets the value of field 'paymentAmount'.
	 * 
	 * @param paymentAmount the value of field 'paymentAmount'.
	 */
	public void setPaymentAmount(double paymentAmount) {
		this._paymentAmount = paymentAmount; //$IGN_Avoid_using_float_or_double$<Working as intended>
	} //-- void setPaymentAmount(double) 

	/**
	 * Sets the value of field 'transactionID'.
	 * 
	 * @param transactionID the value of field 'transactionID'.
	 */
	public void setTransactionID(String transactionID) {
		this._transactionID = transactionID;
	} //-- void setTransactionID(String) 

	/**
	 * @return the payOption
	 */
	public String getPayOption() {
		return _payOption;
	}

	/**
	 * @param payOption
	 *            the payOption to set
	 */
	public void setPayOption(String payOption) {
		this._payOption = payOption;
	}

	/**
	 * @return the userIP
	 */
	public String getUserIP() {
		return _userIP;
	}

	/**
	 * @param userIP
	 *            the userIP to set
	 */
	public void setUserIP(String userIP) {
		this._userIP = userIP;
	}
}
