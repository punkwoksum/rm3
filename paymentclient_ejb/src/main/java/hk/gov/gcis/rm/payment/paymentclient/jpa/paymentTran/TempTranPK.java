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
package hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran;

//import Java standard package(s) -- BEGIN
import java.io.Serial;
import java.io.Serializable;

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA primary key for payment transaction entities.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 *
 *
 * </p>
 * <br/>
 * 
 * @version $Revision$<br/>
 *          <br/>
 */
public class TempTranPK implements Serializable {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	public TempTranPK() {
	}

	public TempTranPK(String tranId, String appId, String branchCode, String timeToken) {
		m_tranId = tranId;
		m_appId = appId;
		m_branchCode = branchCode;
		m_timeToken = timeToken;
	}

	public String getTranId() {
		return m_tranId;
	}

	public void setTranId(String tranId) {
		m_tranId = tranId;
	}

	public String getAppId() {
		return m_appId;
	}

	public void setAppId(String appId) {
		m_appId = appId;
	}

	public String getBranchCode() {
		return m_branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.m_branchCode = branchCode;
	}

	public String getTimeToken() {
		return m_timeToken;
	}

	public void setTimeToken(String timeToken) {
		this.m_timeToken = timeToken;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((m_appId == null) ? 0 : m_appId.hashCode());
		result = prime * result + ((m_branchCode == null) ? 0 : m_branchCode.hashCode());
		result = prime * result + ((m_timeToken == null) ? 0 : m_timeToken.hashCode());
		result = prime * result + ((m_tranId == null) ? 0 : m_tranId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TempTranPK other = (TempTranPK) obj;
		if (m_appId == null) {
			if (other.m_appId != null)
				return false;
		} else if (!m_appId.equals(other.m_appId))
			return false;
		if (m_branchCode == null) {
			if (other.m_branchCode != null)
				return false;
		} else if (!m_branchCode.equals(other.m_branchCode))
			return false;
		if (m_timeToken == null) {
			if (other.m_timeToken != null)
				return false;
		} else if (!m_timeToken.equals(other.m_timeToken))
			return false;
		if (m_tranId == null) {
			if (other.m_tranId != null)
				return false;
		} else if (!m_tranId.equals(other.m_tranId))
			return false;
		return true;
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
	private String m_branchCode;
	private String m_tranId;
	private String m_timeToken;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
	//private constant(s) -- END

}
