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
 * JPA primary key calss for merchant entities.<br/>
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
public class PrMerchantPK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrMerchantPK() {
  }

  public PrMerchantPK(String fiCode, String paymentMtdCode, String appId, String appBranchCode) {
    m_fiCode = fiCode;
    m_paymentMtdCode = paymentMtdCode;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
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

  public String getAppId() {
    return m_appId;
  }

  public void setAppId(String appId) {
    m_appId = appId;
  }

  public String getAppBranchCode() {
    return m_appBranchCode;
  }

  public void setAppBranchCode(String appBranchCode) {
    m_appBranchCode = appBranchCode;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (object == null) return false;

    if (!(object instanceof PrMerchantPK)) return false;

    PrMerchantPK prMerchantPK = (PrMerchantPK) object;

    if ((prMerchantPK.getFiCode() == null)?m_fiCode != null:(!prMerchantPK.getFiCode().equals(m_fiCode))) return false;

    if ((prMerchantPK.getPaymentMtdCode() == null)?m_paymentMtdCode != null:(!prMerchantPK.getPaymentMtdCode().equals(m_paymentMtdCode))) return false;

    if ((prMerchantPK.getAppId() == null)?m_appId != null:(!prMerchantPK.getAppId().equals(m_appId))) return false;

    if ((prMerchantPK.getAppBranchCode() == null)?m_appBranchCode != null:(!prMerchantPK.getAppBranchCode().equals(m_appBranchCode))) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_fiCode != null) buffer.append(m_fiCode);
    if (m_paymentMtdCode != null) buffer.append(m_paymentMtdCode);
    if (m_appId != null) buffer.append(m_appId);
    if (m_appBranchCode != null) buffer.append(m_appBranchCode);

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
  private String m_appId;
  private String m_appBranchCode;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
