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
 * Creation Date: 2017/05/25 00:00:00
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Data structure to hold payment receipt info with signature time and signature.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * @version $Revision$<br>
 * <br>
 * <br>
 */

public class PaymentAuthStatusInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>
	
	@Serial
	private static final long   serialVersionUID = 1L;  //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>

	/**
     * Field psdo
     */
	private PSDO psdo;
	
	/**
     * Field psdr
     */
	private PSDR psdr;

	/**
     * Field payment ID
     */
    private String paymentID;

	/**
     * Field payment status
     */
    private String paymentStatus;
	
	/**
     * Field psdrSignature
     */
    private String psdrSignature;

    /**
     * Field psdrSignGenDateTime
     */
    private Date psdrSignGenDateTime;

	/**
	 * Constructors
	 */
    public PaymentAuthStatusInfo(PSDO psdo, String paymentID, String paymentStatus, PSDR psdr, String psdrSignature, Date psdrSignGenDateTime) 
    {
		this.psdo = psdo;
		this.paymentID = paymentID;
		this.paymentStatus = paymentStatus;
        this.psdr = psdr;
        this.psdrSignGenDateTime = psdrSignGenDateTime;
        this.psdrSignature = psdrSignature;
    }

    /**
     * Returns the value of field 'PSDO'.
     * 
     * @return PSDO
     * @return the value of field 'PSDO'.
     */
    public PSDO getPSDO()
    {
        return this.psdo;
    }
        	
	/**
	 * Sets the value of field 'PSDO'.
	 * 
	 * @param psdo the value of field 'PSDO'.
	 */
    public void setPSDO(PSDO psdo)
    {
        this.psdo = psdo;
    }
    
    /**
     * Returns the value of field 'PSDR'.
     * 
     * @return PSDR
     * @return the value of field 'PSDR'.
     */
    public PSDR getPSDR()
    {
        return this.psdr;
    }
        	
    /**
     * Sets the value of field 'PSDR'.
     * 
     * @param psdr the value of field 'PSDR'.
     */
    public void setPSDR(PSDR psdr)
    {
        this.psdr = psdr;
    }

    /**
     * Returns the value of field 'psdrSignGenDateTime'.
     * 
     * @return Date
     * @return the value of field 'psdrSignGenDateTime'.
     */
    public Date getPSDRSignGenDateTime()
    {
        return this.psdrSignGenDateTime;
    }

    /**
     * Sets the value of field 'psdrSignGenDateTime'.
     * 
     * @param psdrSignGenDateTime the value of field 'psdrSignGenDateTime'.
     */
    public void setPSDRSignGenDateTime(Date psdrSignGenDateTime)
    {
        this.psdrSignGenDateTime = psdrSignGenDateTime;
    }

    /**
     * Returns the value of field 'psdrSignature'.
     * 
     * @return String
     * @return the value of field 'psdrSignature'.
     */
    public String getPSDRSignature()
    {
        return this.psdrSignature;
    }

    /**
     * Sets the value of field 'psdrSignature'.
     * 
     * @param psdrSignature the value of field 'psdrSignature'.
     */
    public void setPSDRSignature(String psdrSignature)
    {
        this.psdrSignature = psdrSignature;
    }

    /**
     * Returns the value of field 'paymentID'.
     * 
     * @return String
     * @return the value of field 'paymentID'.
     */
    public String getPaymentID()
    {
        return this.paymentID;
    }

    /**
     * Sets the value of field 'paymentID'.
     * 
     * @param paymentID the value of field 'paymentID'.
     */
    public void setPaymentID(String paymentID)
    {
        this.paymentID = paymentID;
    }

    /**
     * Returns the value of field 'paymentStatus'.
     * 
     * @return String
     * @return the value of field 'paymentStatus'.
     */
    public String getPaymentStatus()
    {
        return this.paymentStatus;
    }

    /**
     * Sets the value of field 'paymentStatus'.
     * 
     * @param paymentStatus the value of field 'paymentStatus'.
     */
    public void setPaymentStatus(String paymentStatus)
    {
        this.paymentStatus = paymentStatus;
    }
    
}
