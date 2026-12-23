/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.jpa;

//import Java standard package(s) -- BEGIN
import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;

//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA entity class for password store.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Entity(name="hk_gov_gcis_rm_keyservice_jpa_PasswordStore")
@Table(name="PASSWORD_STORE")
public class PasswordStore extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PasswordStore() {
  }

  public PasswordStore(String passwordStoreId, String userId, String usageType, String password, String signature) {
    m_passwordStoreId = passwordStoreId;
    m_userId = userId;
    m_usageType = usageType;
    m_password = password;
    m_signature = signature;
  }

  @Id
  @Column(name="PASSWORD_STORE_ID", length=40)
  public String getPasswordStoreId() {
    return m_passwordStoreId;
  }

  public void setPasswordStoreId(String passwordStoreId) {
    m_passwordStoreId = passwordStoreId;
  }

  @Column(name="USER_ID", nullable=false, length=50)
  public String getUserId() {
    return m_userId;
  }

  public void setUserId(String userId) {
    m_userId = userId;
  }

  @Column(name="USAGE_TYPE", nullable=false, length=100)
  public String getUsageType() {
    return m_usageType;
  }

  public void setUsageType(String usageType) {
    m_usageType = usageType;
  }

  @Column(name="PASSWORD", nullable=false, length=2000)
  public String getPassword() {
    return m_password;
  }

  public void setPassword(String password) {
    m_password = password;
  }

  @Column(name="SIGNATURE", length=800)
  public String getSignature() {
    return m_signature;
  }

  public void setSignature(String signature) {
    m_signature = signature;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_passwordStoreId;
  private String m_userId;
  private String m_usageType;
  private String m_password;
  private String m_signature;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
