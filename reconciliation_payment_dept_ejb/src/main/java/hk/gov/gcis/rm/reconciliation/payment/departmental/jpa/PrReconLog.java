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
package hk.gov.gcis.rm.reconciliation.payment.departmental.jpa;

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
 * JPA entity class for reconciliation log.<br/>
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
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconLog")
@Table(name="PR_RECON_LOG")
public class PrReconLog extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrReconLog() {
  }

  public PrReconLog(String fiFileId) {
    m_fiFileId = fiFileId;
  }

  public PrReconLog(String fiFileId, Date startDt, Date endDt, Integer reconciledCount, Integer unreconciledCount, Integer exceptionCount, String status) {
    m_fiFileId = fiFileId;
    m_startDt = startDt;
    m_endDt = endDt;
    m_reconciledCount = reconciledCount;
    m_unreconciledCount = unreconciledCount;
    m_exceptionCount = exceptionCount;
    m_status = status;
  }

  @Id
  @Column(name="FI_FILE_ID", length=40, nullable=false)
  public String getFiFileId() {
    return m_fiFileId;
  }

  public void setFiFileId(String fiFileId) {
    m_fiFileId = fiFileId;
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

  @Column(name="RECONCILED_COUNT", scale=11)
  public Integer getReconciledCount() {
    return m_reconciledCount;
  }

  public void setReconciledCount(Integer reconciledCount) {
    m_reconciledCount = reconciledCount;
  }

  @Column(name="UNRECONCILED_COUNT", scale=11)
  public Integer getUnreconciledCount() {
    return m_unreconciledCount;
  }

  public void setUnreconciledCount(Integer unreconciledCount) {
    m_unreconciledCount = unreconciledCount;
  }

  @Column(name="EXCEPTION_COUNT", scale=11)
  public Integer getExceptionCount() {
    return m_exceptionCount;
  }

  public void setExceptionCount(Integer exceptionCount) {
    m_exceptionCount = exceptionCount;
  }

  @Column(name="STATUS", length=4)
  public String getStatus() {
    return m_status;
  }

  public void setStatus(String status) {
    m_status = status;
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
  private String m_fiFileId = "";
  private Date m_startDt;
  private Date m_endDt;
  private Integer m_reconciledCount = 0;
  private Integer m_unreconciledCount = 0;
  private Integer m_exceptionCount = 0;
  private String m_status;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
