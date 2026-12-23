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
import jakarta.persistence.Lob;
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
 * JPA entity class for reconciliation exception log.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLogPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrReconExcpLog")
@Table(name="PR_RECON_EXCP_LOG")
public class PrReconExcpLog extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrReconExcpLog() {
  }

  public PrReconExcpLog(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, String errorType, char manualReconStatus) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_errorType = errorType;
    m_manualReconStatus = manualReconStatus;
  }

  public PrReconExcpLog(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, String errorType, String appRefId, String currencyCode, Date fiTranDt, Date settlementDate, Date paymentCreditDate, String fiFileId, Integer fiPaymentAmt, String fiPaymentStatus, String paymentId, Integer drPaymentAmt, String drPaymentStatus, char manualReconStatus, String manualReconBy, Date manualReconDt, String errorParty, Character refundByBD, Character commissionFlag, byte[] remarks, String fiTraceKey) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_errorType = errorType;
    m_appRefId = appRefId;
    m_currencyCode = currencyCode;
    m_fiTranDt = fiTranDt;
    m_settlementDate = settlementDate;
    m_paymentCreditDate = paymentCreditDate;
    m_fiFileId = fiFileId;
    m_fiPaymentAmt = fiPaymentAmt;
    m_fiPaymentStatus = fiPaymentStatus;
    m_paymentId = paymentId;
    m_drPaymentAmt = drPaymentAmt;
    m_drPaymentStatus = drPaymentStatus;
    m_manualReconStatus = manualReconStatus;
    m_manualReconBy = manualReconBy;
    m_manualReconDt = manualReconDt;
    m_errorParty = errorParty;
    m_refundByBD = refundByBD;
    m_commissionFlag = commissionFlag;
    m_remarks = remarks;
    m_fiTraceKey = fiTraceKey;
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
  @Column(name="FI_CODE", length=4, nullable=false)
  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  @Id
  @Column(name="MERCHANT_ID", length=15, nullable=false)
  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  @Id
  @Column(name="FI_LINK_KEY", length=50, nullable=false)
  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  @Column(name="ERROR_TYPE", length=10, nullable=false)
  public String getErrorType() {
    return m_errorType;
  }

  public void setErrorType(String errorType) {
    m_errorType = errorType;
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

  @Temporal(TIMESTAMP)
  @Column(name="FI_TRAN_DT")
  public Date getFiTranDt() {
    return m_fiTranDt;
  }

  public void setFiTranDt(Date fiTranDt) {
    m_fiTranDt = fiTranDt;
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
  @Column(name="PAYMENT_CREDIT_DATE")
  public Date getPaymentCreditDate() {
    return m_paymentCreditDate;
  }

  public void setPaymentCreditDate(Date paymentCreditDate) {
    m_paymentCreditDate = paymentCreditDate;
  }

  @Column(name="FI_FILE_ID", length=40)
  public String getFiFileId() {
    return m_fiFileId;
  }

  public void setFiFileId(String fiFileId) {
    m_fiFileId = fiFileId;
  }

  @Column(name="FI_PAYMENT_AMT", scale=12)
  public Integer getFiPaymentAmt() {
    return m_fiPaymentAmt;
  }

  public void setFiPaymentAmt(Integer fiPaymentAmt) {
    m_fiPaymentAmt = fiPaymentAmt;
  }

  @Column(name="FI_PAYMENT_STATUS", length=4)
  public String getFiPaymentStatus() {
    return m_fiPaymentStatus;
  }

  public void setFiPaymentStatus(String fiPaymentStatus) {
    m_fiPaymentStatus = fiPaymentStatus;
  }

  @Column(name="PAYMENT_ID", length=16)
  public String getPaymentId() {
    return m_paymentId;
  }

  public void setPaymentId(String paymentId) {
    m_paymentId = paymentId;
  }

  @Column(name="DR_PAYMENT_AMT", scale=12)
  public Integer getDrPaymentAmt() {
    return m_drPaymentAmt;
  }

  public void setDrPaymentAmt(Integer drPaymentAmt) {
    m_drPaymentAmt = drPaymentAmt;
  }

  @Column(name="DR_PAYMENT_STATUS", length=4)
  public String getDrPaymentStatus() {
    return m_drPaymentStatus;
  }

  public void setDrPaymentStatus(String drPaymentStatus) {
    m_drPaymentStatus = drPaymentStatus;
  }

  @Column(name="MANUAL_RECON_STATUS", length=1, nullable=false)
  public char getManualReconStatus() {
    return m_manualReconStatus;
  }

  public void setManualReconStatus(char manualReconStatus) {
    m_manualReconStatus = manualReconStatus;
  }

  @Column(name="MANUAL_RECON_BY", length=60)
  public String getManualReconBy() {
    return m_manualReconBy;
  }

  public void setManualReconBy(String manualReconBy) {
    m_manualReconBy = manualReconBy;
  }

  @Temporal(TIMESTAMP)
  @Column(name="MANUAL_RECON_DT")
  public Date getManualReconDt() {
    return m_manualReconDt;
  }

  public void setManualReconDt(Date manualReconDt) {
    m_manualReconDt = manualReconDt;
  }

  @Column(name="ERROR_PARTY", length=2)
  public String getErrorParty() {
    return m_errorParty;
  }

  public void setErrorParty(String errorParty) {
    m_errorParty = errorParty;
  }

  @Column(name="REFUND_BY_BD", length=1)
  public Character getRefundByBD() {
    return m_refundByBD;
  }

  public void setRefundByBD(Character refundByBD) {
    m_refundByBD = refundByBD;
  }

  @Column(name="COMMISSION_FLAG", length=1)
  public Character getCommissionFlag() {
    return m_commissionFlag;
  }

  public void setCommissionFlag(Character commissionFlag) {
    m_commissionFlag = commissionFlag;
  }

  @Lob
  @Column(name="REMARKS")
  public byte[] getRemarks() {
    return m_remarks;
  }

  public void setRemarks(byte[] remarks) {
    m_remarks = remarks;
  }

  @Column(name="FI_TRACE_KEY", length=50)
  public String getFiTraceKey() {
    return m_fiTraceKey;
  }

  public void setFiTraceKey(String fiTraceKey) {
    m_fiTraceKey = fiTraceKey;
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
  private String m_paymentMtdCode = "";
  private String m_fiCode = "";
  private String m_merchantId = "";
  private String m_fiLinkKey = "";
  private String m_errorType = "";
  private String m_appRefId;
  private String m_currencyCode;
  private Date m_fiTranDt;
  private Date m_settlementDate;
  private Date m_paymentCreditDate;
  private String m_fiFileId;
  private Integer m_fiPaymentAmt;
  private String m_fiPaymentStatus;
  private String m_paymentId;
  private Integer m_drPaymentAmt;
  private String m_drPaymentStatus;
  private char m_manualReconStatus = 'N';
  private String m_manualReconBy;
  private Date m_manualReconDt;
  private String m_errorParty;
  private Character m_refundByBD = 'N';
  private Character m_commissionFlag = 'N';
  private byte[] m_remarks;
  private String m_fiTraceKey;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
