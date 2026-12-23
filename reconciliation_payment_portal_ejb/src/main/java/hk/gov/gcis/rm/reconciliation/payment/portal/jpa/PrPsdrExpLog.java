/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.portal.jpa;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
 * JPA entity class for payment server digital receipt exception log.<br/>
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
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrPsdrExpLog")
@Table(name="PR_PSDR_EXP_LOG")
public class PrPsdrExpLog extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrPsdrExpLog() {
  }

  public PrPsdrExpLog(String batchId, String status, Date createDt) {
    m_batchId = batchId;
    m_status = status;
    m_createDt = createDt;
  }

  public PrPsdrExpLog(String batchId, Date startDt, Date endDt, String status, Integer recordCount, String fileName, String messageGroupId, Date createDt) {
    m_batchId = batchId;
    m_startDt = startDt;
    m_endDt = endDt;
    m_status = status;
    m_recordCount = recordCount;
    m_fileName = fileName;
    m_messageGroupId = messageGroupId;
    m_createDt = createDt;
  }

  @Id
  @Column(name="BATCH_ID", length=40, nullable=false)
  public String getBatchId() {
    return m_batchId;
  }

  public void setBatchId(String batchId) {
    m_batchId = batchId;
  }

  @Temporal(TIMESTAMP)
  @Column(name="START_DT")
  public Date getStartDt() {
    return m_startDt;
  }

  public void setStartDt(Date startDt) {
    m_startDt = startDt;
  }

  @Temporal(TIMESTAMP)
  @Column(name="END_DT")
  public Date getEndDt() {
    return m_endDt;
  }

  public void setEndDt(Date endDt) {
    m_endDt = endDt;
  }

  @Column(name="STATUS", length=4, nullable=false)
  public String getStatus() {
    return m_status;
  }

  public void setStatus(String status) {
    m_status = status;
  }

  @Column(name="RECORD_COUNT", scale=11)
  public Integer getRecordCount() {
    return m_recordCount;
  }

  public void setRecordCount(Integer recordCount) {
    m_recordCount = recordCount;
  }

  @Column(name="FILE_NAME", length=250)
  public String getFileName() {
    return m_fileName;
  }

  public void setFileName(String fileName) {
    m_fileName = fileName;
  }

  @Column(name="MESSAGE_GROUP_ID", length=40)
  public String getMessageGroupId() {
    return m_messageGroupId;
  }

  public void setMessageGroupId(String messageGroupId) {
    m_messageGroupId = messageGroupId;
  }

  @Temporal(TIMESTAMP)
  @Column(name="CREATE_DT")
  public Date getCreateDt() {
    return m_createDt;
  }

  public void setCreateDt(Date createDt) {
    m_createDt = createDt;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_batchId = "";
  private Date m_startDt;
  private Date m_endDt;
  private String m_status = "";
  private Integer m_recordCount;
  private String m_fileName;
  private String m_messageGroupId;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
