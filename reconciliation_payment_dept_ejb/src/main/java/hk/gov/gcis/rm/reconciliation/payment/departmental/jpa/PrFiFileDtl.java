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
 * JPA entity class for financial institution file detail.<br/>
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
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFiFileDtl")
@Table(name="PR_FI_FILE_DTL")
public class PrFiFileDtl extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrFiFileDtl() {
  }

  public PrFiFileDtl(String fiFileId, String paymentMtdCode, String fiCode, String merchantId) {
    m_fiFileId = fiFileId;
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
  }

  public PrFiFileDtl(String fiFileId, String paymentMtdCode, String fiCode, String merchantId, Date settlementDate, byte[] origFiFile, byte[] fiFile, String origFileName, String fileName, String origMessageGroupId, String messageGroupId) {
    m_fiFileId = fiFileId;
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_settlementDate = settlementDate;
    m_origFiFile = origFiFile;
    m_fiFile = fiFile;
    m_origFileName = origFileName;
    m_fileName = fileName;
    m_origMessageGroupId = origMessageGroupId;
    m_messageGroupId = messageGroupId;
  }

  @Id
  @Column(name="FI_FILE_ID", length=40, nullable=false)
  public String getFiFileId() {
    return m_fiFileId;
  }

  public void setFiFileId(String fiFileId) {
    m_fiFileId = fiFileId;
  }

  @Column(name="PAYMENT_MTD_CODE", length=2, nullable=false)
  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  @Column(name="FI_CODE", length=4, nullable=false)
  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  @Column(name="MERCHANT_ID", length=15, nullable=false)
  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  @Temporal(DATE)
  @Column(name="SETTLEMENT_DATE", nullable=false)
  public Date getSettlementDate() {
    return m_settlementDate;
  }

  public void setSettlementDate(Date settlementDate) {
    m_settlementDate = settlementDate;
  }

  @Lob
  @Column(name="ORIG_FI_FILE")
  public byte[] getOrigFiFile() {
    return m_origFiFile;
  }

  public void setOrigFiFile(byte[] origFiFile) {
    m_origFiFile = origFiFile;
  }

  @Lob
  @Column(name="FI_FILE")
  public byte[] getFiFile() {
    return m_fiFile;
  }

  public void setFiFile(byte[] fiFile) {
    m_fiFile = fiFile;
  }

  @Column(name="ORIG_FILE_NAME", length=250)
  public String getOrigFileName() {
    return m_origFileName;
  }

  public void setOrigFileName(String origFileName) {
    m_origFileName = origFileName;
  }

  @Column(name="FILE_NAME", length=250)
  public String getFileName() {
    return m_fileName;
  }

  public void setFileName(String fileName) {
    m_fileName = fileName;
  }

  @Column(name="ORIG_MESSAGE_GROUP_ID", length=40)
  public String getOrigMessageGroupId() {
    return m_origMessageGroupId;
  }

  public void setOrigMessageGroupId(String origMessageGroupId) {
    m_origMessageGroupId = origMessageGroupId;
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
  private String m_fiFileId = "";
  private String m_paymentMtdCode = "";
  private String m_fiCode = "";
  private String m_merchantId = "";
  private Date m_settlementDate;
  private byte[] m_origFiFile;
  private byte[] m_fiFile;
  private String m_origFileName;
  private String m_fileName;
  private String m_origMessageGroupId;
  private String m_messageGroupId;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
