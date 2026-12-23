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
import java.util.Date;

//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA primary key calss for commission rate entities.<br/>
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
public class PrCommRatePK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrCommRatePK() {
  }

  public PrCommRatePK(String fiCode, String paymentMtdCode, String cardType, Date effStartDt) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_cardType = cardType;
    m_effStartDt = effStartDt;
  }

  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  public String getCardType() {
    return m_cardType;
  }

  public void setCardType(String cardType) {
    m_cardType = cardType;
  }

  public Date getEffStartDt() {
    return m_effStartDt;
  }

  public void setEffStartDt(Date effStartDt) {
    m_effStartDt = effStartDt;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (object == null) return false;

    if (!(object instanceof PrCommRatePK)) return false;

    PrCommRatePK prCommRatePK = (PrCommRatePK) object;

    if ((prCommRatePK.getFiCode() == null)?m_fiCode != null:(!prCommRatePK.getFiCode().equals(m_fiCode))) return false;

    if ((prCommRatePK.getPaymentMtdCode() == null)?m_paymentMtdCode != null:(!prCommRatePK.getPaymentMtdCode().equals(m_paymentMtdCode))) return false;

    if ((prCommRatePK.getCardType() == null)?m_cardType != null:(!prCommRatePK.getCardType().equals(m_cardType))) return false;

    if ((prCommRatePK.getEffStartDt() == null)?m_effStartDt != null:(!prCommRatePK.getEffStartDt().equals(m_effStartDt))) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_fiCode != null) buffer.append(m_fiCode);
    if (m_paymentMtdCode != null) buffer.append(m_paymentMtdCode);
    if (m_cardType != null) buffer.append(m_cardType);
    if (m_effStartDt != null) buffer.append(m_effStartDt.hashCode());

    return buffer.toString().hashCode();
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
  private String m_cardType;
  private Date m_effStartDt;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
