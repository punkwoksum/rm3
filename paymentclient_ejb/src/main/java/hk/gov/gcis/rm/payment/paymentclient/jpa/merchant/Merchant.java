/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.jpa.merchant;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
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
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;

//import module package(s) -- END

/**
 * JPA entity class for merchant.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@IdClass(MerchantPK.class)
@Entity(name="hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant")
@Table(name="PA_POS_MERCHANT")
public class Merchant extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public Merchant() {
  }

  public Merchant(PayMtd payMtd, String appId, String appBranchCode, String currencyCode, Date paymentMtdStartDt, Date paymentMtdEndDt) {
    m_payMtd = payMtd;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_currencyCode = currencyCode;
    m_paymentMtdStartDt = paymentMtdStartDt;
    m_paymentMtdEndDt = paymentMtdEndDt;
  }

  public Merchant(PayMtd payMtd, String appId, String appBranchCode, String currencyCode, int maxPaymentAmt, int minPaymentAmt, int maxRecDay, int maxRecCount, Date paymentMtdStartDt, Date paymentMtdEndDt) {
    m_payMtd = payMtd;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_currencyCode = currencyCode;
    m_maxPaymentAmt = maxPaymentAmt;
    m_minPaymentAmt = minPaymentAmt;
    m_maxRecDay = maxRecDay;
    m_maxRecCount = maxRecCount;
    m_paymentMtdStartDt = paymentMtdStartDt;
    m_paymentMtdEndDt = paymentMtdEndDt;
  }

  @Id
  @ManyToOne
  @JoinColumns({@JoinColumn(name="FI_CODE", referencedColumnName="FI_CODE"), @JoinColumn(name="PAYMENT_MTD_CODE", referencedColumnName="PAYMENT_MTD_CODE")})
  public PayMtd getPayMtd() {
    return m_payMtd;
  }

  public void setPayMtd(PayMtd payMtd) {
    m_payMtd = payMtd;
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

  @Column(name="CURRENCY_CODE", length=3, nullable=false)
  public String getCurrencyCode() {
    return m_currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    m_currencyCode = currencyCode;
  }

  @Column(name="MAX_PAYMENT_AMT", scale=12, nullable=false)
  public int getMaxPaymentAmt() {
    return m_maxPaymentAmt;
  }

  public void setMaxPaymentAmt(int maxPaymentAmt) {
    m_maxPaymentAmt = maxPaymentAmt;
  }

  @Column(name="MIN_PAYMENT_AMT", scale=12, nullable=false)
  public int getMinPaymentAmt() {
    return m_minPaymentAmt;
  }

  public void setMinPaymentAmt(int minPaymentAmt) {
    m_minPaymentAmt = minPaymentAmt;
  }

  @Column(name="MAX_REC_DAY", scale=6, nullable=false)
  public int getMaxRecDay() {
    return m_maxRecDay;
  }

  public void setMaxRecDay(int maxRecDay) {
    m_maxRecDay = maxRecDay;
  }

  @Column(name="MAX_REC_COUNT", scale=6, nullable=false)
  public int getMaxRecCount() {
    return m_maxRecCount;
  }

  public void setMaxRecCount(int maxRecCount) {
    m_maxRecCount = maxRecCount;
  }

  @Temporal(TIMESTAMP)
  @Column(name="PAYMENT_MTD_START_DT", nullable=false)
  public Date getPaymentMtdStartDt() {
    return m_paymentMtdStartDt;
  }

  public void setPaymentMtdStartDt(Date paymentMtdStartDt) {
    m_paymentMtdStartDt = paymentMtdStartDt;
  }

  @Temporal(TIMESTAMP)
  @Column(name="PAYMENT_MTD_END_DT", nullable=false)
  public Date getPaymentMtdEndDt() {
    return m_paymentMtdEndDt;
  }

  public void setPaymentMtdEndDt(Date paymentMtdEndDt) {
    m_paymentMtdEndDt = paymentMtdEndDt;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private PayMtd m_payMtd;
  private String m_appId;
  private String m_appBranchCode;
  private String m_currencyCode;
  private int m_maxPaymentAmt;
  private int m_minPaymentAmt;
  private int m_maxRecDay;
  private int m_maxRecCount;
  private Date m_paymentMtdStartDt;
  private Date m_paymentMtdEndDt;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
