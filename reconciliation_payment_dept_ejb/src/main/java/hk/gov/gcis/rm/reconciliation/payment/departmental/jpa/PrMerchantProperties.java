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
 * JPA entity class for merchant properties.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrMerchantPropertiesPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchantProperties")
@Table(name="PR_MERCHANT_PROPERTIES")
public class PrMerchantProperties extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrMerchantProperties() {
  }

  public PrMerchantProperties(String fiCode, String paymentMtdCode, String merchantId, String propKey) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_merchantId = merchantId;
    m_propKey = propKey;
  }

  public PrMerchantProperties(String fiCode, String paymentMtdCode, String merchantId, String propKey, String propValue) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_merchantId = merchantId;
    m_propKey = propKey;
    m_propValue = propValue;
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
  @Column(name="MERCHANT_ID", length=15, nullable=false)
  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  @Id
  @Column(name="PROP_KEY", length=100, nullable=false)
  public String getPropKey() {
    return m_propKey;
  }

  public void setPropKey(String propKey) {
    m_propKey = propKey;
  }

  @Column(name="PROP_VALUE", length=100, nullable=false)
  public String getPropValue() {
    return m_propValue;
  }

  public void setPropValue(String propValue) {
    m_propValue = propValue;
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
  private String m_merchantId = "";
  private String m_propKey = "";
  private String m_propValue = "";
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
