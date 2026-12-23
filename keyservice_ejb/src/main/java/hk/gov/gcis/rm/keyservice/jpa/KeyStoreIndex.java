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

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import static jakarta.persistence.FetchType.LAZY;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import static jakarta.persistence.TemporalType.TIMESTAMP;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;

//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA entity class for key store index.<br/>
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
@Entity(name="hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex")
@Table(name="KEY_STORE_INDEX")
public class KeyStoreIndex extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  public static final Character STATUS_ACTIVE = 'A';
  public static final Character STATUS_DELETED = 'D';
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public KeyStoreIndex() {
  }

  public KeyStoreIndex(String keyStoreIndexId, KeyStoreInfo keyStoreInfo, String realAlias, String friendlyAlias, Date validFrom, Date validTo, Character status, String signature, String issuerName, String serialNo) {
    m_keyStoreIndexId = keyStoreIndexId;
    m_keyStoreInfo = keyStoreInfo;
    m_realAlias = realAlias;
    m_friendlyAlias = friendlyAlias;
    m_validFrom = validFrom;
    m_validTo = validTo;
    m_status = status;
    m_signature = signature;
    m_issuerName = issuerName;
    m_serialNo = serialNo;
  }

  @Id
  @Column(name="KEY_STORE_INDEX_ID", length=40)
  public String getKeyStoreIndexId() {
    return m_keyStoreIndexId;
  }

  public void setKeyStoreIndexId(String keyStoreIndexId) {
    m_keyStoreIndexId = keyStoreIndexId;
  }

  @ManyToOne(optional=false, fetch=LAZY)
  @JoinColumn(name="KEY_STORE_INFO_ID")
  public KeyStoreInfo getKeyStoreInfo() {
    return m_keyStoreInfo;
  }

  public void setKeyStoreInfo(KeyStoreInfo keyStoreInfo) {
    m_keyStoreInfo = keyStoreInfo;
  }

  @Column(name="REAL_ALIAS", nullable=false, length=300)
  public String getRealAlias() {
    return m_realAlias;
  }

  public void setRealAlias(String realAlias) {
    m_realAlias = realAlias;
  }

  @Column(name="FRIENDLY_ALIAS", nullable=false, length=50)
  public String getFriendlyAlias() {
    return m_friendlyAlias;
  }

  public void setFriendlyAlias(String friendlyAlias) {
    m_friendlyAlias = friendlyAlias;
  }

  @Temporal(TIMESTAMP)
  @Column(name="VALID_FROM", nullable=false)
  public Date getValidFrom() {
    return m_validFrom;
  }

  public void setValidFrom(Date validFrom) {
    m_validFrom = validFrom;
  }

  @Temporal(TIMESTAMP)
  @Column(name="VALID_TO", nullable=false)
  public Date getValidTo() {
    return m_validTo;
  }

  public void setValidTo(Date validTo) {
    m_validTo = validTo;
  }

  @Column(name="STATUS", nullable=false)
  public Character getStatus() {
    return m_status;
  }

  public void setStatus(Character status) {
    m_status = status;
  }

  @Column(name="SIGNATURE", length=800)
  public String getSignature() {
    return m_signature;
  }

  public void setSignature(String signature) {
    m_signature = signature;
  }

  @Column(name="ISSUER_NAME", nullable=false, length=2000)
  public String getIssuerName() {
    return m_issuerName;
  }

  public void setIssuerName(String issuerName) {
    m_issuerName = issuerName;
  }

  @Column(name="SERIAL_NO", nullable=false, length=50)
  public String getSerialNo() {
    return m_serialNo;
  }

  public void setSerialNo(String serialNo) {
    m_serialNo = serialNo;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_keyStoreIndexId;
  private KeyStoreInfo m_keyStoreInfo;
  private String m_realAlias;
  private String m_friendlyAlias;
  private Date m_validFrom;
  private Date m_validTo;
  private Character m_status;
  private String m_signature;
  private String m_issuerName;
  private String m_serialNo;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
