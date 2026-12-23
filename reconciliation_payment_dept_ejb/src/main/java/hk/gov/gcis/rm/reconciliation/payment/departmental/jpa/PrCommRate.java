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
import java.math.BigDecimal;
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrCommRatePK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrCommRate")
@Table(name="PR_COMM_RATE")
public class PrCommRate extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrCommRate() {
  }

  public PrCommRate(String fiCode, String paymentMtdCode, String cardType, Date effStartDt, String paymentMtdName, String commChargeScheme, BigDecimal commRate1, BigDecimal commRate2, Date effEndDt, Date createDt) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_cardType = cardType;
    m_effStartDt = effStartDt;
    m_paymentMtdName = paymentMtdName;
    m_commChargeScheme = commChargeScheme;
    m_commRate1 = commRate1;
    m_commRate2 = commRate2;
    m_effEndDt = effEndDt;
    m_createDt = createDt;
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
  @Column(name="CARD_TYPE", length=15, nullable=false)
  public String getCardType() {
    return m_cardType;
  }

  public void setCardType(String cardType) {
    m_cardType = cardType;
  }

  @Id
  @Temporal(DATE)
  @Column(name="EFF_START_DT", nullable=false)
  public Date getEffStartDt() {
    return m_effStartDt;
  }

  public void setEffStartDt(Date effStartDt) {
    m_effStartDt = effStartDt;
  }

  @Column(name="PAYMENT_MTD_NAME", length=15, nullable=false)
  public String getPaymentMtdName() {
    return m_paymentMtdName;
  }

  public void setPaymentMtdName(String paymentMtdName) {
    m_paymentMtdName = paymentMtdName;
  }

  @Column(name="COMM_CHARGE_SCHEME", length=1, nullable=false)
  public String getCommChargeScheme() {
    return m_commChargeScheme;
  }

  public void setCommChargeScheme(String commChargeScheme) {
    m_commChargeScheme = commChargeScheme;
  }

  @Column(name="COMM_RATE1", scale=9, precision=6)
  public BigDecimal getCommRate1() {
    return m_commRate1;
  }

  public void setCommRate1(BigDecimal commRate1) {
    m_commRate1 = commRate1;
  }

  @Column(name="COMM_RATE2", scale=9, precision=6)
  public BigDecimal getCommRate2() {
    return m_commRate2;
  }

  public void setCommRate2(BigDecimal commRate2) {
    m_commRate2 = commRate2;
  }

  @Temporal(DATE)
  @Column(name="EFF_END_DT", nullable=false)
  public Date getEffEndDt() {
    return m_effEndDt;
  }

  public void setEffEndDt(Date effEndDt) {
    m_effEndDt = effEndDt;
  }

  @Temporal(TIMESTAMP)
  @Column(name="CREATE_DT", nullable=false)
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
  private String m_fiCode = "";
  private String m_paymentMtdCode = "";
  private String m_cardType = "";
  private Date m_effStartDt;
  private String m_paymentMtdName = "";
  private String m_commChargeScheme = "";
  private BigDecimal m_commRate1;
  private BigDecimal m_commRate2;
  private Date m_effEndDt = new Date();
  private Date m_createDt = new Date();
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
