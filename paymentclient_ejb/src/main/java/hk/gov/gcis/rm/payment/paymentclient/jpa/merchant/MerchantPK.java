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

//import Java standard package(s) -- BEGIN
import java.io.Serial;
import java.io.Serializable;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtdPK;

//import module package(s) -- END

/**
 * JPA primary key calss for merchant entities.<br/>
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
public class MerchantPK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public MerchantPK() {
  }

  public MerchantPK(PayMtdPK payMtdPK, String appId, String appBranchCode) {
    m_payMtdPK = payMtdPK;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
  }

  public PayMtdPK getPayMtd() {
    return m_payMtdPK;
  }

  public void setPayMtd(PayMtdPK payMtdPK) {
    m_payMtdPK = payMtdPK;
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

    if (!(object instanceof MerchantPK)) return false;

    MerchantPK merchantPK = (MerchantPK) object;

    if ((merchantPK.getPayMtd() == null)?m_payMtdPK != null:(!merchantPK.getPayMtd().equals(m_payMtdPK))) return false;

    if ((merchantPK.getAppId() == null)?m_appId != null:(!merchantPK.getAppId().equals(m_appId))) return false;

    if ((merchantPK.getAppBranchCode() == null)?m_appBranchCode != null:(!merchantPK.getAppBranchCode().equals(m_appBranchCode))) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_payMtdPK != null) buffer.append(m_payMtdPK.hashCode());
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
  private PayMtdPK m_payMtdPK;
  private String m_appId;
  private String m_appBranchCode;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
