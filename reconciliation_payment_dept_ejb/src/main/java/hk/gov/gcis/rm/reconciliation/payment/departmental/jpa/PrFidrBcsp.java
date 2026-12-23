/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: alvis ching
 *
 * Creation Date: 2022/05/19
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
 * JPA entity class for bank of China FPS.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFidrBcspPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp")
@Table(name="PR_FIDR_BCSP")
public class PrFidrBcsp extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrFidrBcsp() {
  }

  public PrFidrBcsp(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, Date createDt) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_createDt = createDt;
  }

  public PrFidrBcsp(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey, String proxyId, String govService, String ldwOperatorCode,Date createDt) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
    m_proxyId = proxyId;
    m_govService = govService;
    m_ldwOperatorCode = ldwOperatorCode;
    m_createDt = createDt;
    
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

  @Column(name="PROXY_ID", length=34)
  public String getProxyId() {
    return m_proxyId;
  }

  public void setProxyId(String proxyId) {
	  m_proxyId = proxyId;
  }

  @Column(name="GOV_SERVICE_NAME", length=100)
  public String getGovService() {
    return m_govService;
  }

  public void setGovService(String govService) {
	  m_govService = govService;
  }

//  
//  public String getEci() {
//    return m_eci;
//  }
//
//  public void setEci(String eci) {
//    m_eci = eci;
//  }

  @Column(name="LDW_OPERATOR_CODE", length=3)
  public String getLdwOperatorCode() {
	  return m_ldwOperatorCode;
  }

  public void setLdwOperatorCode(String ldwOperatorCode) {
	  m_ldwOperatorCode = ldwOperatorCode;
  }

  @Column(name="LDW_GATEWAY_MERCHANT_ID", length=50)
  public String getLdwGatewayMerchantId() {
	  return m_ldwGatewayMerchantId;
  }

  public void setLdwGatewayMerchantId(String ldwGatewayMerchantId) {
	  m_ldwGatewayMerchantId = ldwGatewayMerchantId;
  }
  
  @Column(name="LDW_OPERATOR_TRANS_ID", length=50)
  public String getLdwOperatorTransId() {
	  return m_ldwOperatorTranId;
  }

  public void setLdwOperatorTransId(String ldwOperatorTranId) {
	  m_ldwOperatorTranId = ldwOperatorTranId;
  }
  
  @Column(name="LDW_TRANS_TYPE", length=1)
  public String getLdwTransationType() {
	  return m_ldwTransationType;
  }

  public void setLdwTransationType(String ldwTransationType) {
	  m_ldwTransationType = ldwTransationType;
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
  private String m_proxyId;
  private String m_govService;
  private String m_ldwOperatorCode;
  private String m_ldwGatewayMerchantId;
  private String m_ldwOperatorTranId;
  private String m_ldwTransationType;
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
