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
 * JPA entity class for application properties.<br/>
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
@IdClass(hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrAppPropertiesPK.class)
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrAppProperties")
@Table(name="PR_APP_PROPERTIES")
public class PrAppProperties extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrAppProperties() {
  }

  public PrAppProperties(String appId, String appBranchCode, String propKey) {
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_propKey = propKey;
  }

  public PrAppProperties(String appId, String appBranchCode, String propKey, String propValue) {
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_propKey = propKey;
    m_propValue = propValue;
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
  private String m_appId;
  private String m_appBranchCode;
  private String m_propKey = "";
  private String m_propValue = "";
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
