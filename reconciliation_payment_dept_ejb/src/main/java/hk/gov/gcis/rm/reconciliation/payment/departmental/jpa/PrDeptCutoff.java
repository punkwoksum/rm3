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

//import Java standard package(s) -- BEGIN
import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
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
 * JPA entity class for commission rate.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrDeptCutoffPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrDeptCutoff")
@Table(name="PR_DEPT_CUTOFF")
public class PrDeptCutoff extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrDeptCutoff() {
  }

  public PrDeptCutoff(String appId, String appBranchCode, int batchId, String deptCutOffFromDay, String deptCutOffFromTime, String deptCutOffToDay, String deptCutOffToTime, Integer deptCutOffDiff) {
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_batchId = batchId;
    m_deptCutOffFromDay = deptCutOffFromDay;
    m_deptCutOffFromTime = deptCutOffFromTime;
    m_deptCutOffToDay = deptCutOffToDay;
    m_deptCutOffToTime = deptCutOffToTime;
    m_deptCutOffDiff = deptCutOffDiff;
  }

  @Id
  @Column(name="APP_ID", length=8, nullable=false)
  public String getAppId() {
    return m_appId;
  }

  public void setAppId(String appId) {
    m_appId = appId;
  }

  @Id
  @Column(name="APP_BRANCH_CODE", length=2, nullable=false)
  public String getAppBranchCode() {
    return m_appBranchCode;
  }

  public void setAppBranchCode(String appBranchCode) {
    m_appBranchCode = appBranchCode;
  }

  @Id
  @Column(name="BATCH_ID", scale=4, nullable=false)
  public int getBatchId() {
    return m_batchId;
  }

  public void setBatchId(int batchId) {
    m_batchId = batchId;
  }

  @Column(name="DEPT_CUT_OFF_FROM_DAY", length=3, nullable=false)
  public String getDeptCutOffFromDay() {
    return m_deptCutOffFromDay;
  }

  public void setDeptCutOffFromDay(String deptCutOffFromDay) {
    m_deptCutOffFromDay = deptCutOffFromDay;
  }

  @Column(name="DEPT_CUT_OFF_FROM_TIME", length=6, nullable=false)
  public String getDeptCutOffFromTime() {
    return m_deptCutOffFromTime;
  }

  public void setDeptCutOffFromTime(String deptCutOffFromTime) {
    m_deptCutOffFromTime = deptCutOffFromTime;
  }

  @Column(name="DEPT_CUT_OFF_TO_DAY", length=3, nullable=false)
  public String getDeptCutOffToDay() {
    return m_deptCutOffToDay;
  }

  public void setDeptCutOffToDay(String deptCutOffToDay) {
    m_deptCutOffToDay = deptCutOffToDay;
  }

  @Column(name="DEPT_CUT_OFF_TO_TIME", length=6, nullable=false)
  public String getDeptCutOffToTime() {
    return m_deptCutOffToTime;
  }

  public void setDeptCutOffToTime(String deptCutOffToTime) {
    m_deptCutOffToTime = deptCutOffToTime;
  }

  @Column(name="DEPT_CUT_OFF_DIFF", scale=11)
  public Integer getDeptCutOffDiff() {
    return m_deptCutOffDiff;
  }

  public void setDeptCutOffDiff(Integer deptCutOffDiff) {
    m_deptCutOffDiff = deptCutOffDiff;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_appId = "";
  private String m_appBranchCode = "00";
  private int m_batchId = 0;
  private String m_deptCutOffFromDay = "";
  private String m_deptCutOffFromTime = "";
  private String m_deptCutOffToDay = "";
  private String m_deptCutOffToTime = "";
  private Integer m_deptCutOffDiff;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
