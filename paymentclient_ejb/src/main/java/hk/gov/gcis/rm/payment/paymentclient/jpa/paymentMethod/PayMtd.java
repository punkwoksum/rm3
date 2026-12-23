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
package hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod;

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
 * JPA entity class for payment method.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/10/09 09:37:56  kai
 * Align JPA beans property names to that of old RM entity beans
 *
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@IdClass(PayMtdPK.class)
@Entity(name="hk_gov_gcis_rm_payment_paymentclient_jpa_paymentMethod_PaymentMethod")
@Table(name="PA_POS_PAY_MTD")
public class PayMtd extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PayMtd() {
  }

  public PayMtd(String fiCode, String paymentMtdCode, String paymentMtdName, int recTimeout1, int recTimeout2, char activeInd) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_paymentMtdName = paymentMtdName;
    m_recTimeout1 = recTimeout1;
    m_recTimeout2 = recTimeout2;
    m_activeInd = activeInd;
  }

  public PayMtd(String fiCode, String paymentMtdCode, String paymentMtdName, int recTimeout1, int recTimeout2, Integer recThreshold, char activeInd) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_paymentMtdName = paymentMtdName;
    m_recTimeout1 = recTimeout1;
    m_recTimeout2 = recTimeout2;
    m_recThreshold = recThreshold;
    m_activeInd = activeInd;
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
  public String getPaymentMethodCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMethodCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  @Column(name="PAYMENT_MTD_NAME", length=15, nullable=false)
  public String getPaymentMethodName() {
    return m_paymentMtdName;
  }

  public void setPaymentMethodName(String paymentMtdName) {
    m_paymentMtdName = paymentMtdName;
  }

  @Column(name="REC_TIMEOUT_1", scale=6, nullable=false)
  public int getRecoveryTimeout1() {
    return m_recTimeout1;
  }

  public void setRecoveryTimeout1(int recTimeout1) {
    m_recTimeout1 = recTimeout1;
  }

  @Column(name="REC_TIMEOUT_2", scale=6, nullable=false)
  public int getRecoveryTimeout2() {
    return m_recTimeout2;
  }

  public void setRecoveryTimeout2(int recTimeout2) {
    m_recTimeout2 = recTimeout2;
  }

  @Column(name="REC_THRESHOLD", scale=3)
  public Integer getRecoveryThreshold() {
    return m_recThreshold;
  }

  public void setRecoveryThreshold(Integer recThreshold) {
    m_recThreshold = recThreshold;
  }

  @Column(name="ACTIVE_IND", nullable=false)
  public char getActiveInd() {
    return m_activeInd;
  }

  public void setActiveInd(char activeInd) {
    m_activeInd = activeInd;
  }

  public void setActiveInd(String activeInd) {
    if (activeInd == null || activeInd.length() == 0)
      m_activeInd = ' ';
    else
      m_activeInd = activeInd.charAt(0);
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_fiCode;
  private String m_paymentMtdCode;
  private String m_paymentMtdName;
  private int m_recTimeout1;
  private int m_recTimeout2;
  private Integer m_recThreshold;
  private char m_activeInd;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
