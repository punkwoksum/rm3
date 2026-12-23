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
 * JPA entity class for refund log.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrRefundLogPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrRefundLog")
@Table(name="PR_REFUND_LOG")
public class PrRefundLog extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrRefundLog() {
  }

  public PrRefundLog(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, String fiFileId, int paymentAmt, char refundStatus) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_fiFileId = fiFileId;
    m_paymentAmt = paymentAmt;
    m_refundStatus = refundStatus;
  }

  public PrRefundLog(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, String fiTraceKey, Date fiTranDt, Date settlementDate, String fiFileId, int paymentAmt, char refundStatus, String refundBy, Date refundAckDate) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_fiTraceKey = fiTraceKey;
    m_fiTranDt = fiTranDt;
    m_settlementDate = settlementDate;
    m_fiFileId = fiFileId;
    m_paymentAmt = paymentAmt;
    m_refundStatus = refundStatus;
    m_refundBy = refundBy;
    m_refundAckDate = refundAckDate;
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

  @Temporal(DATE)
  @Column(name="SETTLEMENT_DATE")
  public Date getSettlementDate() {
    return m_settlementDate;
  }

  public void setSettlementDate(Date settlementDate) {
    m_settlementDate = settlementDate;
  }

  @Column(name="FI_FILE_ID", length=40, nullable=false)
  public String getFiFileId() {
    return m_fiFileId;
  }

  public void setFiFileId(String fiFileId) {
    m_fiFileId = fiFileId;
  }

  @Column(name="PAYMENT_AMT", scale=12, nullable=false)
  public int getPaymentAmt() {
    return m_paymentAmt;
  }

  public void setPaymentAmt(int paymentAmt) {
    m_paymentAmt = paymentAmt;
  }

  @Column(name="REFUND_STATUS", length=1, nullable=false)
  public char getRefundStatus() {
    return m_refundStatus;
  }

  public void setRefundStatus(char refundStatus) {
    m_refundStatus = refundStatus;
  }

  @Column(name="REFUND_BY", length=60)
  public String getRefundBy() {
    return m_refundBy;
  }

  public void setRefundBy(String refundBy) {
    m_refundBy = refundBy;
  }

  @Temporal(TIMESTAMP)
  @Column(name="REFUND_ACK_DATE")
  public Date getRefundAckDate() {
    return m_refundAckDate;
  }

  public void setRefundAckDate(Date refundAckDate) {
    m_refundAckDate = refundAckDate;
  }

  @Lob
  @Column(name="REMARKS")
  public byte[] getRemarks() {
    return m_remarks;
  }

  public void setRemarks(byte[] remarks) {
    m_remarks = remarks;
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
  private String m_fiTraceKey;
  private Date m_fiTranDt;
  private Date m_settlementDate;
  private String m_fiFileId = "";
  private int m_paymentAmt = 0;
  private char m_refundStatus = 'Y';
  private String m_refundBy;
  private Date m_refundAckDate;
  private byte[] m_remarks;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
