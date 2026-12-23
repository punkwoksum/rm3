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
 * Data structure to hold payment receipt info with signature time and signature.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2006/11/07 11:18:11  alexis
 * <br/>add javadoc comment
 * <br/>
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
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */

public class PSDRStatusInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>
	
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  /**
   * Field psdr
   */
  private PSDR psdr;
  
  /**
   * Field rawUnsignedPSDR
   */
  private String rawUnsignedPSDR;
	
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
  public PSDRStatusInfo(PSDR psdr, String rawUnsignedPSDR, String psdrSignature, Date psdrSignGenDateTime) {
    this.psdr = psdr;
    this.rawUnsignedPSDR = rawUnsignedPSDR;
    this.psdrSignGenDateTime = psdrSignGenDateTime;
    this.psdrSignature = psdrSignature;
  }
    
  /**
   * Returns the value of field 'PSDR'.
   * 
   * @return PSDR
   * @return the value of field 'PSDR'.
   */
  public PSDR getPSDR() {
    return this.psdr;
  }
        	
  /**
   * Sets the value of field 'PSDR'.
   * 
   * @param psdr the value of field 'PSDR'.
   */
  public void setPSDR(PSDR psdr) {
    this.psdr = psdr;
  }
  
  /**
   * Returns the value of field 'rawUnsignedPSDR'.
   * 
   * @return String
   * @return the value of field 'rawUnsignedPSDR'.
   */
  public String getRawUnsignedPSDR() {
    return this.rawUnsignedPSDR;
  }

  /**
   * Sets the value of field 'rawUnsignedPSDR'.
   * 
   * @param rawUnsignedPSDR the value of field 'rawUnsignedPSDR'.
   */
  public void setRawUnsignedPSDR(String rawUnsignedPSDR) {
    this.rawUnsignedPSDR = rawUnsignedPSDR;
  }

  /**
   * Returns the value of field 'psdrSignGenDateTime'.
   * 
   * @return Date
   * @return the value of field 'psdrSignGenDateTime'.
   */
  public Date getPSDRSignGenDateTime() {
    return this.psdrSignGenDateTime;
  }

  /**
   * Sets the value of field 'psdrSignGenDateTime'.
   * 
   * @param psdrSignGenDateTime the value of field 'psdrSignGenDateTime'.
   */
  public void setPSDRSignGenDateTime(Date psdrSignGenDateTime) {
    this.psdrSignGenDateTime = psdrSignGenDateTime;
  }

  /**
   * Returns the value of field 'psdrSignature'.
   * 
   * @return String
   * @return the value of field 'psdrSignature'.
   */
  public String getPSDRSignature() {
    return this.psdrSignature;
  }

  /**
   * Sets the value of field 'psdrSignature'.
   * 
   * @param psdrSignature the value of field 'psdrSignature'.
   */
  public void setPSDRSignature(String psdrSignature) {
    this.psdrSignature = psdrSignature;
  }
    
}
