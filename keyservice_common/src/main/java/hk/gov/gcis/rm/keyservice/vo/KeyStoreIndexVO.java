/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.vo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Value object for sharing key store index data.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/10/20 11:03:26  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/09/15 07:30:24  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.7  2006/07/11 13:04:17  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.5  2006/06/13 11:25:00  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/05/16 08:28:28  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class KeyStoreIndexVO implements Serializable {

	/**
	* long serialVersionUID
	*/
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>
	
  private String keyStoreIndexID;
  private String realAlias;
  private String friendlyAlias;
  private Date validFrom;
  private Date validTo;
  private String status;
  private String issuerName;
  private long serialNo;
  private String signature;
  private Date lastUpdateDt;
  private KeyStoreInfoVO ksInfo;
  private boolean key;

  /**
   * Check if entry is a key or cert.
   * @return Returns the key.
   */
  public boolean isKey() {
    return key;
  }

  /**
   * Set if entry is a key.
   * @param key The key to set.
   */
  public void setKey(boolean key) {
    this.key = key;
  }

  /**
   * Get the friendlyAlias.
   * @return Returns the friendlyAlias.
   */
  public String getFriendlyAlias() {
    return friendlyAlias;
  }

  /**
   * Set the friendly alias.
   * @param friendlyAlias The friendlyAlias to set.
   */
  public void setFriendlyAlias(String friendlyAlias) {
    this.friendlyAlias = friendlyAlias;
  }

  /**
   * Get the Issuer name.
   * @return Returns the issuerName.
   */
  public String getIssuerName() {
    return issuerName;
  }

  /**
   * Set the issuer name.
   * @param issuerName The issuerName to set.
   */
  public void setIssuerName(String issuerName) {
    this.issuerName = issuerName;
  }

  /**
   * Get the keyStoreIndexID.
   * @return Returns the keyStoreIndexID.
   */
  public String getKeyStoreIndexID() {
    return keyStoreIndexID;
  }

  /**
   * Set the keyStoreIndexID.
   * @param keyStoreIndexID The keyStoreIndexID to set.
   */
  public void setKeyStoreIndexID(String keyStoreIndexID) {
    this.keyStoreIndexID = keyStoreIndexID;
  }

  /**
   * Get the lastUpdateDt.
   * @return Returns the lastUpdateDt.
   */
  public Date getLastUpdateDt() {
    return lastUpdateDt;
  }

  /**
   * Set the last update datetime.
   * @param lastUpdateDt The lastUpdateDt to set.
   */
  public void setLastUpdateDt(Date lastUpdateDt) {
    this.lastUpdateDt = lastUpdateDt;
  }

  /**
   * Get the real alias.
   * @return Returns the realAlias.
   */
  public String getRealAlias() {
    return realAlias;
  }

  /**
   * Set the real alias.
   * @param realAlias The realAlias to set.
   */
  public void setRealAlias(String realAlias) {
    this.realAlias = realAlias;
  }

  /**
   * Get the serial no.
   * @return Returns the serialNo.
   */
  public long getSerialNo() {
    return serialNo;
  }

  /**
   * Set the serial no.
   * @param serialNo The serialNo to set.
   */
  public void setSerialNo(long serialNo) {
    this.serialNo = serialNo;
  }

  /**
   * Get the signature.
   * @return Returns the signature.
   */
  public String getSignature() {
    return signature;
  }

  /**
   * Set the signature.
   * @param signature The signature to set.
   */
  public void setSignature(String signature) {
    this.signature = signature;
  }

  /**
   * Get the status.
   * @return Returns the status.
   */
  public String getStatus() {
    return status;
  }

  /**
   * Set the status.
   * @param status The status to set.
   */
  public void setStatus(String status) {
    this.status = status;
  }

  /**
   * Get the valid from.
   * @return Returns the validFrom.
   */
  public Date getValidFrom() {
    return validFrom;
  }

  /**
   * Set the valid from.
   * @param validFrom The validFrom to set.
   */
  public void setValidFrom(Date validFrom) {
    this.validFrom = validFrom;
  }

  /**
   * Get the valid to.
   * @return Returns the validTo.
   */
  public Date getValidTo() {
    return validTo;
  }

  /**
   * Set the valid to.
   * @param validTo The validTo to set.
   */
  public void setValidTo(Date validTo) {
    this.validTo = validTo;
  }

  /**
   * Get the keystore info vo.
   * @return Returns the ksInfo.
   */
  public KeyStoreInfoVO getKsInfo() {
    return ksInfo;
  }

  /**
   * Get they key store info.
   * @param ksInfo The ksInfo to set.
   */
  public void setKsInfo(KeyStoreInfoVO ksInfo) {
    this.ksInfo = ksInfo;
  }

  /**
   * Extract the CN=xxxxxx string from the issuer name.
   * @return issuer cn name.
   */
  public String getIssuerCN() {
    int cnStart = issuerName.indexOf("CN=");
    if (cnStart < 0) {
      return null;
    }

    int cnEnd = issuerName.indexOf(",", cnStart);
    if (cnEnd < 0) {
      return issuerName.substring(cnStart + 3);
    }
		
    return issuerName.substring(cnStart + 3, cnEnd);
  }

}
