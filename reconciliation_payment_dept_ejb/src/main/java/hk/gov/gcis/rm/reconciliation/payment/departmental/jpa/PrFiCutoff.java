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
 * JPA entity class for financial institution cutoff day.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFiCutoffPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFiCutoff")
@Table(name="PR_FI_CUTOFF")
public class PrFiCutoff extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrFiCutoff() {
  }

  public PrFiCutoff(String fiCode, String paymentMtdCode, int batchId, String fiCutOffFromDay, String fiCutOffFromTime, String fiCutOffToDay, String fiCutOffToTime, int fiCutOffDiff) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_batchId = batchId;
    m_fiCutOffFromDay = fiCutOffFromDay;
    m_fiCutOffFromTime = fiCutOffFromTime;
    m_fiCutOffToDay = fiCutOffToDay;
    m_fiCutOffToTime = fiCutOffToTime;
    m_fiCutOffDiff = fiCutOffDiff;
  }

  @Id
  @Column(name="FI_CODE", length=4, nullable=false)
  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  @Id
  @Column(name="PAYMENT_MTD_CODE", length=2, nullable=false)
  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  @Id
  @Column(name="BATCH_ID", scale=4, nullable=false)
  public int getBatchId() {
    return m_batchId;
  }

  public void setBatchId(int batchId) {
    m_batchId = batchId;
  }

  @Column(name="FI_CUT_OFF_FROM_DAY", length=3, nullable=false)
  public String getFiCutOffFromDay() {
    return m_fiCutOffFromDay;
  }

  public void setFiCutOffFromDay(String fiCutOffFromDay) {
    m_fiCutOffFromDay = fiCutOffFromDay;
  }

  @Column(name="FI_CUT_OFF_FROM_TIME", length=6, nullable=false)
  public String getFiCutOffFromTime() {
    return m_fiCutOffFromTime;
  }

  public void setFiCutOffFromTime(String fiCutOffFromTime) {
    m_fiCutOffFromTime = fiCutOffFromTime;
  }

  @Column(name="FI_CUT_OFF_TO_DAY", length=3, nullable=false)
  public String getFiCutOffToDay() {
    return m_fiCutOffToDay;
  }

  public void setFiCutOffToDay(String fiCutOffToDay) {
    m_fiCutOffToDay = fiCutOffToDay;
  }

  @Column(name="FI_CUT_OFF_TO_TIME", length=6, nullable=false)
  public String getFiCutOffToTime() {
    return m_fiCutOffToTime;
  }

  public void setFiCutOffToTime(String fiCutOffToTime) {
    m_fiCutOffToTime = fiCutOffToTime;
  }

  @Column(name="FI_CUT_OFF_DIFF", scale=11, nullable=false)
  public int getFiCutOffDiff() {
    return m_fiCutOffDiff;
  }

  public void setFiCutOffDiff(int fiCutOffDiff) {
    m_fiCutOffDiff = fiCutOffDiff;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_fiCode = "";
  private String m_paymentMtdCode = "";
  private int m_batchId = 0;
  private String m_fiCutOffFromDay = "";
  private String m_fiCutOffFromTime = "";
  private String m_fiCutOffToDay = "";
  private String m_fiCutOffToTime = "";
  private int m_fiCutOffDiff = 0;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
