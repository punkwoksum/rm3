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
 * JPA primary key calss for department cutoff day entities.<br/>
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
public class PrDeptCutoffPK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrDeptCutoffPK() {
  }

  public PrDeptCutoffPK(String appId, String appBranchCode, int batchId) {
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_batchId = batchId;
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

  public int getBatchId() {
    return m_batchId;
  }

  public void setBatchId(int batchId) {
    m_batchId = batchId;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (object == null) return false;

    if (!(object instanceof PrDeptCutoffPK)) return false;

    PrDeptCutoffPK prDeptCutoffPK = (PrDeptCutoffPK) object;

    if ((prDeptCutoffPK.getAppId() == null)?m_appId != null:(!prDeptCutoffPK.getAppId().equals(m_appId))) return false;

    if ((prDeptCutoffPK.getAppBranchCode() == null)?m_appBranchCode != null:(!prDeptCutoffPK.getAppBranchCode().equals(m_appBranchCode))) return false;

    if (prDeptCutoffPK.getBatchId() != m_batchId) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_appId != null) buffer.append(m_appId);
    if (m_appBranchCode != null) buffer.append(m_appBranchCode);
   buffer.append(m_batchId);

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
  private String m_appId;
  private String m_appBranchCode;
  private int m_batchId;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
