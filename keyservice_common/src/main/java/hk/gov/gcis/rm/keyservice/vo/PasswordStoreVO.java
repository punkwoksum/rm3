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
 * Value object for sharing password store data.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2006/10/20 11:03:26  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/09/15 07:35:17  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.8  2006/07/11 13:04:18  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/11 07:39:11  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/06 12:14:39  edmond
 * <br/>Amend inline comment
 * <br/>
 * <br/>Revision 1.5  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.4  2006/06/13 11:29:16  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/16 08:29:33  gary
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
public class PasswordStoreVO implements Serializable {

	/**
	* long serialVersionUID
	*/
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>
	
  //Fields
  private String passwordStoreId;
  private String id;
  private String usageType;
  private String password;
  private Date lastUpdateDt;

  //Constructors

  /**
   * default constructor. */
  public PasswordStoreVO() {//$IGN_Always_explicitly_initialize_all_fields_in_a_constructor$<working as intended> //$IGN_Use_chained_constructors$<working as intended>
  }

  /**
   * Constructor.
   * @param passwordStoreId Password store id.
   * @param id User ID.
   * @param usageType Usage type.
   * @param password Password.
   * @param lastUpdateDt Last update date.
   */
  public PasswordStoreVO(String passwordStoreId, String id, String usageType, String password, Date lastUpdateDt) { //$IGN_Use_chained_constructors$<working as intended>
    this.passwordStoreId = passwordStoreId;
    this.id = id;
    this.usageType = usageType;
    this.password = password;
    this.lastUpdateDt = lastUpdateDt;
  }

  /**
   * Get the password store id.
   * @return passwordStoreId
   */
  public String getPasswordStoreId() {
    return this.passwordStoreId;
  }

  /**
   * Set the password store id.
   * @param passwordStoreId password store id
   */
  public void setPasswordStoreId(String passwordStoreId) {
    this.passwordStoreId = passwordStoreId;
  }

  /**
   * Get the id.
   * @return ID.
   */
  public String getId() {
    return this.id;
  }

  /**
   * Set the id.
   * @param id ID
   */
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Get the usage type.
   * @return Usage type.
   */
  public String getUsageType() {
    return this.usageType;
  }

  /**
   * Set the usage type.
   * @param usageType usage type
   */
  public void setUsageType(String usageType) {
    this.usageType = usageType;
  }

  /**
   * Get the password.
   * @return Password.
   */
  public String getPassword() {
    return this.password;
  }

  /**
   * Set the password.
   * @param password password.
   */
  public void setPassword(String password) {
    this.password = password;
  }

  /**
   * Get the last update date.
   * @return Last update date.
   */
  public Date getLastUpdateDt() {
    return this.lastUpdateDt;
  }

  /**
   * Set the last update date.
   * @param lastUpdateDt last update date
   */
  public void setLastUpdateDt(Date lastUpdateDt) {
    this.lastUpdateDt = lastUpdateDt;
  }

}
