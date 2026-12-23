/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author 
 * Reviewer: 
 * Tester: 
 *
 * Creation Date: 20170523 11:00:00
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
 * <br>
 * <br>
 */
public class OutstandingPaymentAuthTxnInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long   serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	/**
     * Field _timeToken
     */
    private String _timeToken;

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
     * Returns the value of field 'applicationID'.
     * 
     * @return String
     * @return the value of field 'applicationID'.
     */
    public String getApplicationID()
    {
        return this._applicationID;
    } //-- String getApplicationID() 

    /**
     * Returns the value of field 'branchCode'.
     * 
     * @return String
     * @return the value of field 'branchCode'.
     */
    public String getBranchCode()
    {
        return this._branchCode;
    } //-- String getBranchCode() 

    /**
     * Returns the value of field '_timeToken'.
     * 
     * @return String
     * @return the value of field '_timeToken'.
     */
    public String getTimeToken()
    {
        return this._timeToken;
    } //-- String getWalletTokenHash() 

    /**
     * Returns the value of field 'transactionID'.
     * 
     * @return String
     * @return the value of field 'transactionID'.
     */
    public String getTransactionID()
    {
        return this._transactionID;
    } //-- String getTransactionID() 

    /**
     * Sets the value of field 'applicationID'.
     * 
     * @param applicationID the value of field 'applicationID'.
     */
    public void setApplicationID(String applicationID)
    {
        this._applicationID = applicationID;
    } //-- void setApplicationID(String) 

    /**
     * Sets the value of field 'branchCode'.
     * 
     * @param branchCode the value of field 'branchCode'.
     */
    public void setBranchCode(String branchCode)
    {
        this._branchCode = branchCode;
    } //-- void setBranchCode(String) 

    /**
     * Sets the value of field 'timeToken'.
     * 
     * @param timeToken the value of field 'timeToken'.
     */
    public void setTimeToken(String timeToken)
    {
        this._timeToken = timeToken;
    } //-- void setWalletTokenHash(String) 

    /**
     * Sets the value of field 'transactionID'.
     * 
     * @param transactionID the value of field 'transactionID'.
     */
    public void setTransactionID(String transactionID)
    {
        this._transactionID = transactionID;
    } //-- void setTransactionID(String) 

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((_applicationID == null) ? 0 : _applicationID.hashCode());
		result = prime * result + ((_branchCode == null) ? 0 : _branchCode.hashCode());
		result = prime * result + ((_timeToken == null) ? 0 : _timeToken.hashCode());
		result = prime * result + ((_transactionID == null) ? 0 : _transactionID.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OutstandingPaymentAuthTxnInfo other = (OutstandingPaymentAuthTxnInfo) obj;
		if (_applicationID == null) {
			if (other._applicationID != null)
				return false;
		} else if (!_applicationID.equals(other._applicationID))
			return false;
		if (_branchCode == null) {
			if (other._branchCode != null)
				return false;
		} else if (!_branchCode.equals(other._branchCode))
			return false;
		if (_timeToken == null) {
			if (other._timeToken != null)
				return false;
		} else if (!_timeToken.equals(other._timeToken))
			return false;
		if (_transactionID == null) {
			if (other._transactionID != null)
				return false;
		} else if (!_transactionID.equals(other._transactionID))
			return false;
		return true;
	}

}
