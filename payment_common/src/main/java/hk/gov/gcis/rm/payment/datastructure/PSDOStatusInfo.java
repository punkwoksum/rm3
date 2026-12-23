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

/**
 * Data structure to hold payment request info and returned value.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8.2.1  2017/04/18 06:40:58  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7.2.2  2007/06/22 06:06:33  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7.2.1  2007/05/18 10:17:18  alexis
 * <br/>Payment Source for CS
 * <br/>
 * <br/>Revision 1.7  2007/02/22 11:04:51  stanley
 * <br/>fix javadoc
 * <br/>
 * <br/>Revision 1.6  2007/02/22 10:15:31  stanley
 * <br/>add psdo signature and psdo gen datetime for paymentclientkit
 * <br/>
 * <br/>Revision 1.5  2006/11/07 11:18:11  alexis
 * <br/>add javadoc comment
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
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */

public class PSDOStatusInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>
	
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  /**
   * Field psdo
   */
  private PSDO psdo;
  
  /**
   * Field rawUnsignedPSDO
   */
  private String rawUnsignedPSDO;

  /**
   * Field psdoSignature
   */
  private String psdoSignature;
	
  /**
   * Field psdoSignGenDateTime
   */
  private Date psdoSignGenDateTime;
    
  /**
   * Field paymentID
   */
  private String paymentID;

  /**
   * Field paymentToken
   */
  private String paymentToken;

  /**
   * Field availPaymentMethodList
   */
  private List<String> availPaymentMethodList; //$IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<Working as intended> //$IGN_Use_interface_references_to_collection$<Working as intended>

  /**
   * Field paymentServerRedirectURL
   */
  private String paymentServerRedirectURL;
    
  /**
   * Field prefPaymentServerSiteIDList
   */
  private List<String> prefPaymentServerSiteIDList; //$IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<Working as intended> //$IGN_Use_interface_references_to_collection$<Working as intended>
    
  /**
   * Constructors
   */
  public PSDOStatusInfo(PSDO psdo, String rawUnsignedPSDO, String psdoSignature, Date psdoSignGenDateTime, String paymentID, String paymentToken, List<String> availPaymentMethodList, String paymentServerRedirectURL, List<String> prefPaymentServerSiteIDList) //$IGN_Use_interface_references_to_collection$<Working as intended>
  {
    this.psdo = psdo;
    this.rawUnsignedPSDO = rawUnsignedPSDO;
    this.psdoSignature = psdoSignature;
    this.psdoSignGenDateTime = psdoSignGenDateTime;
    this.paymentID = paymentID;
    this.paymentToken = paymentToken;
    this.availPaymentMethodList = availPaymentMethodList;
    this.paymentServerRedirectURL = paymentServerRedirectURL;
    this.prefPaymentServerSiteIDList = prefPaymentServerSiteIDList;
  }
    
  /**
   * Returns the value of field 'PSDO'.
   * 
   * @return PSDO
   * @return the value of field 'PSDO'.
   */
  public PSDO getPSDO() {
    return this.psdo;
  }
        	
  /**
   * Sets the value of field 'PSDO'.
   * 
   * @param psdo the value of field 'PSDO'.
   */
  public void setPSDO(PSDO psdo) {
    this.psdo = psdo;
  }
  
  /**
   * Returns the value of field 'rawUnsignedPSDO'.
   * 
   * @return String
   * @return the value of field 'rawUnsignedPSDO'.
   */
  public String getRawUnsignedPSDO() {
    return this.rawUnsignedPSDO;
  }

  /**
   * Sets the value of field 'rawUnsignedPSDO'.
   * 
   * @param rawUnsignedPSDO the value of field 'rawUnsignedPSDO'.
   */
  public void setRawUnsignedPSDO(String rawUnsignedPSDO) {
    this.rawUnsignedPSDO = rawUnsignedPSDO;
  }
        
  /**
   * Returns the value of field 'psdoSignature'.
   * 
   * @return String
   * @return the value of field 'psdoSignature'.
   */
  public String getPSDOSignature() {
    return this.psdoSignature;
  }

  /**
   * Sets the value of field 'psdoSignature'.
   * 
   * @param psdoSignature the value of field 'psdoSignature'.
   */
  public void setPSDOSignature(String psdoSignature) {
    this.psdoSignature = psdoSignature;
  }
    
  /**
   * Returns the value of field 'psdoSignGenDateTime'.
   * 
   * @return Date
   * @return the value of field 'psdoSignGenDateTime'.
   */
  public Date getPSDOSignGenDateTime() {
    return this.psdoSignGenDateTime;
  }

  /**
   * Sets the value of field 'psdoSignGenDateTime'.
   * 
   * @param psdoSignGenDateTime the value of field 'psdoSignGenDateTime'.
   */
  public void setPSDOSignGenDateTime(Date psdoSignGenDateTime) {
    this.psdoSignGenDateTime = psdoSignGenDateTime;
  }

  /**
   * Returns the value of field 'paymentID'.
   * 
   * @return String
   * @return the value of field 'paymentID'.
   */
  public String getPaymentID() {
    return this.paymentID;
  }

  /**
   * Sets the value of field 'paymentID'.
   * 
   * @param paymentID the value of field 'paymentID'.
   */
  public void setPaymentID(String paymentID) {
    this.paymentID = paymentID;
  }
    
  /**
   * Returns the value of field 'paymentToken'.
   * 
   * @return String
   * @return the value of field 'paymentToken'.
   */
  public String getPaymentToken() {
    return this.paymentToken;
  }

  /**
   * Sets the value of field 'paymentToken'.
   * 
   * @param paymentToken the value of field 'paymentToken'.
   */
  public void setPaymentToken(String paymentToken) {
    this.paymentToken = paymentToken;
  }

  /**
   * Returns the value of field 'availPaymentMethodList'.
   * 
   * @return String
   * @return the value of field 'availPaymentMethodList'.
   */
  public List<String> getAvailPaymentMethodList() //$IGN_Use_interface_references_to_collection$<Working as intended>
  {
    return new ArrayList<String>(this.availPaymentMethodList);
  }

  /**
   * Sets the value of field 'availPaymentMethodList'.
   * 
   * @param availPaymentMethodList the value of field 'availPaymentMethodList'.
   */
  public void setAvailPaymentMethodList(List<String> availPaymentMethodList) //$IGN_Use_interface_references_to_collection$<Working as intended>
  {
    this.availPaymentMethodList = availPaymentMethodList;
  }
    
  /**
   * Returns the value of field 'paymentServerRedirectURL'.
   * 
   * @return String
   * @return the value of field 'paymentServerRedirectURL'.
   */
  public String getPaymentServerRedirectURL() {
    return this.paymentServerRedirectURL;
  }

  /**
   * Sets the value of field 'paymentServerRedirectURL'.
   * 
   * @param paymentServerRedirectURL the value of field 'paymentServerRedirectURL'.
   */
  public void setPaymentServerRedirectURL(String paymentServerRedirectURL) {
    this.paymentServerRedirectURL = paymentServerRedirectURL;
  }        
    
  /**
   * Returns the value of field 'prefPaymentServerSiteIDList'.
   * 
   * @return String
   * @return the value of field 'prefPaymentServerSiteIDList'.
   */
  public List<String> getPrefPaymentServerSiteIDList() {
    return this.prefPaymentServerSiteIDList; //$IGN_Do_not_expose_collection_type_fields$<Working as intended>
  }

  /**
   * Sets the value of field 'prefPaymentServerSiteIDList'.
   * 
   * @param prefPaymentServerSiteIDList the value of field 'prefPaymentServerSiteIDList'.
   */
  public void setPrefPaymentServerSiteIDList(List<String> prefPaymentServerSiteIDList) {
    this.prefPaymentServerSiteIDList = prefPaymentServerSiteIDList;
  }        

}
