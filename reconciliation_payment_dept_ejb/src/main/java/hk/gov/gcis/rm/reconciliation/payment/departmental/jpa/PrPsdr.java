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
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import static jakarta.persistence.TemporalType.DATE;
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
 * JPA entity class for payment server digital receipt.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1.2.1  2017/05/05 09:31:51  marcus
 * add channel type and sub type
 *
 * Revision 1.1  2014/02/07 08:45:56  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdrPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPsdr")
@Table(name="PR_PSDR")
public class PrPsdr extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrPsdr() {
  }

  public PrPsdr(String tranId, int attemptNo, String importBatchId, String reconStatus) {
    m_tranId = tranId;
    m_attemptNo = attemptNo;
    m_importBatchId = importBatchId;
    m_reconStatus = reconStatus;
  }

  public PrPsdr(String tranId, int attemptNo, String paymentId, String appId, String appBranchCode, String appRefId, String currencyCode, String merchantId, String paymentMtdCode, String fiCode, String fiLinkKey, String fiTraceKey, Date fiTranDt, Date drTranDt, Integer paymentAmt, String paymentStatus, String importBatchId, String reconFiFileId, String reconStatus, Date settlementDate, Date deptBusDate, Date paymentCreditDate, Date createDt) {
    m_tranId = tranId;
    m_attemptNo = attemptNo;
    m_paymentId = paymentId;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_appRefId = appRefId;
    m_currencyCode = currencyCode;
    m_merchantId = merchantId;
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_fiLinkKey = fiLinkKey;
    m_fiTraceKey = fiTraceKey;
    m_fiTranDt = fiTranDt;
    m_drTranDt = drTranDt;
    m_paymentAmt = paymentAmt;
    m_paymentStatus = paymentStatus;
    m_importBatchId = importBatchId;
    m_reconFiFileId = reconFiFileId;
    m_reconStatus = reconStatus;
    m_settlementDate = settlementDate;
    m_deptBusDate = deptBusDate;
    m_paymentCreditDate = paymentCreditDate;
    m_createDt = createDt;
  }

  @Id
  @Column(name="TRAN_ID", length=40, nullable=false)
  public String getTranId() {
    return m_tranId;
  }

  public void setTranId(String tranId) {
    m_tranId = tranId;
  }

  @Id
  @Column(name="ATTEMPT_NO", scale=3, nullable=false)
  public int getAttemptNo() {
    return m_attemptNo;
  }

  public void setAttemptNo(int attemptNo) {
    m_attemptNo = attemptNo;
  }

  @Column(name="PAYMENT_ID", length=16)
  public String getPaymentId() {
    return m_paymentId;
  }

  public void setPaymentId(String paymentId) {
    m_paymentId = paymentId;
  }

  @Column(name="APP_ID", length=8)
  public String getAppId() {
    return m_appId;
  }

  public void setAppId(String appId) {
    m_appId = appId;
  }

  @Column(name="APP_BRANCH_CODE", length=2)
  public String getAppBranchCode() {
    return m_appBranchCode;
  }

  public void setAppBranchCode(String appBranchCode) {
    m_appBranchCode = appBranchCode;
  }

  @Column(name="APP_REF_ID", length=40)
  public String getAppRefId() {
    return m_appRefId;
  }

  public void setAppRefId(String appRefId) {
    m_appRefId = appRefId;
  }

  @Column(name="CURRENCY_CODE", length=3)
  public String getCurrencyCode() {
    return m_currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    m_currencyCode = currencyCode;
  }

  @Column(name="MERCHANT_ID", length=15)
  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  @Column(name="PAYMENT_MTD_CODE", length=2)
  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  @Column(name="CHANNEL_TYPE", length=20)
  public String getChannelType() {
    return m_channelType;
  }

  public void setChannelType(String channelType) {
	  m_channelType = channelType;
  }
  
  @Column(name="SUB_TYPE", length=20)
  public String getSubType() {
    return m_subType;
  }

  public void setSubType(String subType) {
	  m_subType = subType;
  }
  
  @Column(name="FI_CODE", length=4)
  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  @Column(name="FI_LINK_KEY", length=50)
  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  @Column(name="FI_TRACE_KEY", length=50)
  public String getFiTraceKey() {
    return m_fiTraceKey;
  }

  public void setFiTraceKey(String fiTraceKey) {
    m_fiTraceKey = fiTraceKey;
  }

  @Temporal(TIMESTAMP)
  @Column(name="FI_TRAN_DT")
  public Date getFiTranDt() {
    return m_fiTranDt;
  }

  public void setFiTranDt(Date fiTranDt) {
    m_fiTranDt = fiTranDt;
  }

  @Temporal(TIMESTAMP)
  @Column(name="DR_TRAN_DT")
  public Date getDrTranDt() {
    return m_drTranDt;
  }

  public void setDrTranDt(Date drTranDt) {
    m_drTranDt = drTranDt;
  }

  @Column(name="PAYMENT_AMT", scale=12)
  public Integer getPaymentAmt() {
    return m_paymentAmt;
  }

  public void setPaymentAmt(Integer paymentAmt) {
    m_paymentAmt = paymentAmt;
  }

  @Column(name="PAYMENT_STATUS", length=4)
  public String getPaymentStatus() {
    return m_paymentStatus;
  }

  public void setPaymentStatus(String paymentStatus) {
    m_paymentStatus = paymentStatus;
  }

  @Column(name="IMPORT_BATCH_ID", length=40, nullable=false)
  public String getImportBatchId() {
    return m_importBatchId;
  }

  public void setImportBatchId(String importBatchId) {
    m_importBatchId = importBatchId;
  }

  @Column(name="RECON_FI_FILE_ID", length=40)
  public String getReconFiFileId() {
    return m_reconFiFileId;
  }

  public void setReconFiFileId(String reconFiFileId) {
    m_reconFiFileId = reconFiFileId;
  }

  @Column(name="RECON_STATUS", length=2, nullable=false)
  public String getReconStatus() {
    return m_reconStatus;
  }

  public void setReconStatus(String reconStatus) {
    m_reconStatus = reconStatus;
  }

  @Temporal(DATE)
  @Column(name="SETTLEMENT_DATE")
  public Date getSettlementDate() {
    return m_settlementDate;
  }

  public void setSettlementDate(Date settlementDate) {
    m_settlementDate = settlementDate;
  }

  @Temporal(DATE)
  @Column(name="DEPT_BUS_DATE")
  public Date getDeptBusDate() {
    return m_deptBusDate;
  }

  public void setDeptBusDate(Date deptBusDate) {
    m_deptBusDate = deptBusDate;
  }

  @Temporal(DATE)
  @Column(name="PAYMENT_CREDIT_DATE")
  public Date getPaymentCreditDate() {
    return m_paymentCreditDate;
  }

  public void setPaymentCreditDate(Date paymentCreditDate) {
    m_paymentCreditDate = paymentCreditDate;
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
  private String m_tranId = "";
  private int m_attemptNo = 1;
  private String m_paymentId;
  private String m_appId;
  private String m_appBranchCode;
  private String m_appRefId;
  private String m_currencyCode;
  private String m_merchantId;
  private String m_paymentMtdCode;
  private String m_channelType;
  private String m_subType;
  private String m_fiCode;
  private String m_fiLinkKey;
  private String m_fiTraceKey;
  private Date m_fiTranDt;
  private Date m_drTranDt;
  private Integer m_paymentAmt;
  private String m_paymentStatus;
  private String m_importBatchId = "";
  private String m_reconFiFileId;
  private String m_reconStatus = "PN";
  private Date m_settlementDate;
  private Date m_deptBusDate;
  private Date m_paymentCreditDate;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
