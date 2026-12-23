/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.jpa.auditTrail;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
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
 * JPA entity class for audit trail.<br/>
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
@Entity(name="hk_gov_gcis_rm_payment_paymentclient_jpa_auditTrail_AuditTrail")
@Table(name="PA_POS_AUDIT_TRAIL")
public class AuditTrail extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public AuditTrail() {
  }

  public AuditTrail(String trailId) {
    m_trailId = trailId;
  }

  public AuditTrail(String trailId, Date modifyDt, String modifyTable, String recordKey, byte[] oldValue, byte[] newValue) {
    m_trailId = trailId;
    m_modifyDt = modifyDt;
    m_modifyTable = modifyTable;
    m_recordKey = recordKey;
    m_oldValue = oldValue;
    m_newValue = newValue;
  }

  @Id
  @Column(name="TRAIL_ID", length=40, nullable=false)
  public String getTrailId() {
    return m_trailId;
  }

  public void setTrailId(String trailId) {
    m_trailId = trailId;
  }

  @Temporal(TIMESTAMP)
  @Column(name="MODIFY_DT")
  public Date getModifyDt() {
    return m_modifyDt;
  }

  public void setModifyDt(Date modifyDt) {
    m_modifyDt = modifyDt;
  }

  @Column(name="MODIFY_TABLE", length=50)
  public String getModifyTable() {
    return m_modifyTable;
  }

  public void setModifyTable(String modifyTable) {
    m_modifyTable = modifyTable;
  }

  @Column(name="RECORD_KEY", length=100)
  public String getRecordKey() {
    return m_recordKey;
  }

  public void setRecordKey(String recordKey) {
    m_recordKey = recordKey;
  }

  @Lob
  @Column(name="OLD_VALUE")
  public byte[] getOldValue() {
    return m_oldValue;
  }

  public void setOldValue(byte[] oldValue) {
    m_oldValue = oldValue;
  }

  @Lob
  @Column(name="NEW_VALUE")
  public byte[] getNewValue() {
    return m_newValue;
  }

  public void setNewValue(byte[] newValue) {
    m_newValue = newValue;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_trailId;
  private Date m_modifyDt;
  private String m_modifyTable;
  private String m_recordKey;
  private byte[] m_oldValue;
  private byte[] m_newValue;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
