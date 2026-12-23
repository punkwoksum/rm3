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
 * Value object for sharing key store info data.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/10/20 11:03:26  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/09/15 07:31:15  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/11 13:04:17  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.3  2006/06/13 11:27:02  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/16 08:28:59  gary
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
public class KeyStoreInfoVO implements Serializable {

	/**
	* long serialVersionUID
	*/
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>
	
  private String keyStoreInfoID;
  private String storeType;
  private String storeLocation;
  private String provider;
  private Date lastUpdateDt;

  /**
   * Get the keyStoreInfoID.
   * @return Returns the keyStoreInfoID.
   */
  public String getKeyStoreInfoID() {
    return keyStoreInfoID;
  }

  /**
   * Set the key store info id.
   * @param keyStoreInfoID The keyStoreInfoID to set.
   */
  public void setKeyStoreInfoID(String keyStoreInfoID) {
    this.keyStoreInfoID = keyStoreInfoID;
  }

  /**
   * Get the provider.
   * @return Returns the provider.
   */
  public String getProvider() {
    return provider;
  }

  /**
   * Set the provider.
   * @param provider The provider to set.
   */
  public void setProvider(String provider) {
    this.provider = provider;
  }

  /**
   * Get the store location.
   * @return Returns the storeLocation.
   */
  public String getStoreLocation() {
    return storeLocation;
  }

  /**
   * Set the store location.
   * @param storeLocation The storeLocation to set.
   */
  public void setStoreLocation(String storeLocation) {
    this.storeLocation = storeLocation;
  }

  /**
   * Get the store type.
   * @return Returns the storeType.
   */
  public String getStoreType() {
    return storeType;
  }

  /**
   * Set the store type.
   * @param storeType The storeType to set.
   */
  public void setStoreType(String storeType) {
    this.storeType = storeType;
  }

  /**
   * Get the last update date.
   * @return Returns the lastUpdateDt.
   */
  public Date getLastUpdateDt() {
    return lastUpdateDt;
  }

  /**
   * Set the last update date.
   * @param lastUpdateDt The lastUpdateDt to set.
   */
  public void setLastUpdateDt(Date lastUpdateDt) {
    this.lastUpdateDt = lastUpdateDt;
  }

}
