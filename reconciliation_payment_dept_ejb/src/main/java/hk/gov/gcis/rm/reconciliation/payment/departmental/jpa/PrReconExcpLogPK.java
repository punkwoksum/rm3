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

//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA primary key calss for reconciliation exception log entities.<br/>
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
public class PrReconExcpLogPK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrReconExcpLogPK() {
  }

  public PrReconExcpLogPK(String paymentMtdCode, String fiCode, String merchantId, String fiLinkKey) {
    m_paymentMtdCode = paymentMtdCode;
    m_fiCode = fiCode;
    m_merchantId = merchantId;
    m_fiLinkKey = fiLinkKey;
  }

  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (object == null) return false;

    if (!(object instanceof PrReconExcpLogPK)) return false;

    PrReconExcpLogPK prReconExcpLogPK = (PrReconExcpLogPK) object;

    if ((prReconExcpLogPK.getPaymentMtdCode() == null)?m_paymentMtdCode != null:(!prReconExcpLogPK.getPaymentMtdCode().equals(m_paymentMtdCode))) return false;

    if ((prReconExcpLogPK.getFiCode() == null)?m_fiCode != null:(!prReconExcpLogPK.getFiCode().equals(m_fiCode))) return false;

    if ((prReconExcpLogPK.getMerchantId() == null)?m_merchantId != null:(!prReconExcpLogPK.getMerchantId().equals(m_merchantId))) return false;

    if ((prReconExcpLogPK.getFiLinkKey() == null)?m_fiLinkKey != null:(!prReconExcpLogPK.getFiLinkKey().equals(m_fiLinkKey))) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_paymentMtdCode != null) buffer.append(m_paymentMtdCode);
    if (m_fiCode != null) buffer.append(m_fiCode);
    if (m_merchantId != null) buffer.append(m_merchantId);
    if (m_fiLinkKey != null) buffer.append(m_fiLinkKey);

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
  private String m_paymentMtdCode;
  private String m_fiCode;
  private String m_merchantId;
  private String m_fiLinkKey;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
