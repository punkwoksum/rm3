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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Data structure to hold payment request info.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>
 * <br/>Revision 1.5.2.2  2017/04/18 06:40:58  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.5.2.1  2017/04/13 08:47:16  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.5  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.4.2.2  2007/06/22 06:06:33  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4.2.1  2007/05/18 10:17:18  alexis
 * <br/>Payment Source for CS
 * <br/>
 * <br/>Revision 1.4  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/05 02:26:16  alexis
 * <br/>Add merchant ID
 * <br/>
 * <br/>Revision 1.1  2006/08/08 09:31:41  stanley
 * <br/>For new payment client kit package
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PSDO implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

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
	 * Field _returnURL
	 */
	private String _returnURL;

	/**
	 * Field _IPAddr
	 */
	private String _IPAddr;

	/**
	 * Field _timeToken
	 */
	private String _timeToken;

	/**
	 * Field _prefPaymentMethodList
	 */
	private List<String> _prefPaymentMethodList; // $IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<Working as intended>

	/**
	 * Field _PSDOGenDateTime
	 */
	private Date _PSDOGenDateTime;

	/**
	 * Field _pay option
	 */
	private String _payOption;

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
	 * Returns the value of field 'PSDOGenDateTime'.
	 * 
	 * @return Date
	 * @return the value of field 'PSDOGenDateTime'.
	 */
	public Date getPSDOGenDateTime() {
		return this._PSDOGenDateTime;
	} //-- java.util.Date getPSDOGenDateTime() 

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
	 * Returns the value of field 'prefPaymentMethodList'.
	 * 
	 * @return PrefPaymentMethodList
	 * @return the value of field 'prefPaymentMethodList'.
	 */
	public List<String> getPrefPaymentMethodList() //$IGN_Use_interface_references_to_collection$<Working as intended>
	{
		return new ArrayList<String>(this._prefPaymentMethodList);
	} //-- List getPrefPaymentMethodList() 

	/**
	 * Returns the value of field 'returnURL'.
	 * 
	 * @return String
	 * @return the value of field 'returnURL'.
	 */
	public String getReturnURL() {
		return this._returnURL;
	} //-- String getReturnURL() 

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
	 * Sets the value of field 'PSDOGenDateTime'.
	 * 
	 * @param PSDOGenDateTime the value of field 'PSDOGenDateTime'.
	 */
	public void setPSDOGenDateTime(Date PSDOGenDateTime) {
		this._PSDOGenDateTime = PSDOGenDateTime;
	} //-- void setPSDOGenDateTime(java.util.Date) 

	/**
	 * Sets the value of field 'paymentAmount'.
	 * 
	 * @param paymentAmount the value of field 'paymentAmount'.
	 */
	public void setPaymentAmount(double paymentAmount) {
		this._paymentAmount = paymentAmount; //$IGN_Avoid_using_float_or_double$<Working as intended>
	} //-- void setPaymentAmount(double) 

	/**
	 * Sets the value of field 'prefPaymentMethodList'.
	 * 
	 * @param prefPaymentMethodList the value of field 
	 * 'prefPaymentMethodList'.
	 */
	public void setPrefPaymentMethodList(List<String> prefPaymentMethodList) //$IGN_Use_interface_references_to_collection$<Working as intended>
	{
		this._prefPaymentMethodList = prefPaymentMethodList;
	} //-- void setPrefPaymentMethodList(List) 

	/**
	 * Sets the value of field 'returnURL'.
	 * 
	 * @param returnURL the value of field 'returnURL'.
	 */
	public void setReturnURL(String returnURL) {
		this._returnURL = returnURL;
	} //-- void setReturnURL(String) 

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

	public String getTimeToken() {
		return _timeToken;
	}

	public void setTimeToken(String timeToken) {
		this._timeToken = timeToken;
	}

}
