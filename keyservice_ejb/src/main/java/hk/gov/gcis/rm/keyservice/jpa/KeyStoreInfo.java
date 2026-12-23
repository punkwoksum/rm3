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
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
 * JPA entity class for key store info.<br/>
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
@Entity(name="hk_gov_gcis_rm_keyservice_jpa_KeyStoreInfo")
@Table(name="KEY_STORE_INFO")
public class KeyStoreInfo extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public KeyStoreInfo() {
  }

  public KeyStoreInfo(String keyStoreInfoId, String storeType, String storeLocation, String provider, Set<KeyStoreIndex> keyStoreIndexes) {
    m_keyStoreInfoId = keyStoreInfoId;
    m_storeType = storeType;
    m_storeLocation = storeLocation;
    m_provider = provider;
    m_keyStoreIndexes = keyStoreIndexes;
  }

  @Id
  @Column(name="KEY_STORE_INFO_ID", length=40)
  public String getKeyStoreInfoId() {
    return m_keyStoreInfoId;
  }

  public void setKeyStoreInfoId(String keyStoreInfoId) {
    m_keyStoreInfoId = keyStoreInfoId;
  }

  @Column(name="STORE_TYPE", nullable=false, length=20)
  public String getStoreType() {
    return m_storeType;
  }

  public void setStoreType(String storeType) {
    m_storeType = storeType;
  }

  @Column(name="STORE_LOCATION", nullable=false, length=200)
  public String getStoreLocation() {
    return m_storeLocation;
  }

  public void setStoreLocation(String storeLocation) {
    m_storeLocation = storeLocation;
  }

  @Column(name="PROVIDER", length=20)
  public String getProvider() {
    return m_provider;
  }

  public void setProvider(String provider) {
    m_provider = provider;
  }

  @OneToMany(mappedBy="keyStoreInfo")
  public Set<KeyStoreIndex> getKeyStoreIndexes() {
    return m_keyStoreIndexes;
  }

  public void setKeyStoreIndexes(Set<KeyStoreIndex> keyStoreIndexes) {
    m_keyStoreIndexes = keyStoreIndexes;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_keyStoreInfoId;
  private String m_storeType;
  private String m_storeLocation;
  private String m_provider;
  private Set<KeyStoreIndex> m_keyStoreIndexes = new HashSet<KeyStoreIndex>();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
