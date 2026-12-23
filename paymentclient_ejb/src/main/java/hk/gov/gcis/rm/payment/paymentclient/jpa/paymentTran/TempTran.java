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

        import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

        //import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;

//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA entity class for payment transaction.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2017/06/13 09:23:42  marcus
 * background recovery for mobile payment
 *
 * Revision 1.2.2.1 2017/04/28 09:28:47 marcus add
 * selectedChannelType and selectedSubType
 *
 * Revision 1.2 2014/10/09 09:37:56 kai Align JPA beans property names to that
 * of old RM entity beans
 *
 * Revision 1.1 2014/01/29 08:47:11 kai Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * 
 * @version $Revision$<br/>
 *          <br/>
 */
@IdClass(TempTranPK.class)
@Entity(name = "hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_TempTran")
@Table(name = "PA_POS_TEMP_TRAN")
public class TempTran extends EntityBase implements Serializable {
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	public TempTran() {
	}

	public TempTran(String appId, String branchCode, String tranId, String  timeToken, 
			String walletToken) {

		m_appId = appId;
		m_branchCode = branchCode;
		m_tranId = tranId;
		m_timeToken =  timeToken;
		m_walletToken = walletToken;
	}

	@Id
	@Column(name = "TIME_TOKEN", nullable = false)
	public String getTimeToken() {
		return m_timeToken;
	}

	public void setTimeToken(String timeToken) {
		this.m_timeToken = timeToken;
	}

	@Id
	@Column(name = "APP_ID", length = 8, nullable = false)
	public String getAppId() {
		return m_appId;
	}

	public void setAppId(String appId) {
		m_appId = appId;
	}

	@Id
	@Column(name = "APP_BRANCH_CODE", length = 2, nullable = false)
	public String getBranchCode() {
		return m_branchCode;
	}

	public void setBranchCode(String branchCode) {
		m_branchCode = branchCode;
	}

	@Id
	@Column(name = "TRAN_ID", length = 40, nullable = false)
	public String getTranId() {
		return m_tranId;
	}

	public void setTranId(String tranId) {
		m_tranId = tranId;
	}

	@Column(name = "WALLET_TOKEN", nullable = false)
	public String getWalletToken() {
		return m_walletToken;
	}

	public void setWalletToken(String walletToken) {
		this.m_walletToken = walletToken;
	}
	
	@Column(name = "APP_REF_ID")
	public String getApplicationRefID() {
		return m_appRefId;
	}

	public void setApplicationRefID(String applicationRefID) {
		m_appRefId = applicationRefID;
	}
	
	@Column(name = "CURRENCY_CODE")
	public String getCurrencyCode() {
		return m_currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		m_currencyCode = currencyCode;
	}
	
	@Column(name = "PAYMENT_AMT")
	public Integer getPaymentAmount() {
		return m_paymentAmt;
	}

	public void setPaymentAmount(Integer paymentAmount) {
		m_paymentAmt = paymentAmount;
	}
	
	@Column(name = "LOCALE")
	public String getLocale() {
		return m_locale;
	}
 
	public void setLocale(String locale) {
		m_locale = locale;
	}
	
	@Column(name="SELECTED_CHANNEL_TYPE")
	public String getSelectedChannelType() {
		return m_selectedChannelType;
	}

	public void setSelectedChannelType(String channelType) {
		m_selectedChannelType = channelType;
	}

	@Column(name="SELECTED_SUB_TYPE")
	public String getSelectedSubType() {
		return m_selectedSubType;
	}

	public void setSelectedSubType(String subType) {
		m_selectedSubType = subType;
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
	private String m_walletToken;
	private String m_appRefId;
	private String m_currencyCode;
	private Integer m_paymentAmt;
	private String m_locale;
	private String m_selectedChannelType;
	private String m_selectedSubType;

	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
	//private constant(s) -- END

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((m_appId == null) ? 0 : m_appId.hashCode());
		result = prime * result + ((m_appRefId == null) ? 0 : m_appRefId.hashCode());
		result = prime * result + ((m_branchCode == null) ? 0 : m_branchCode.hashCode());
		result = prime * result + ((m_currencyCode == null) ? 0 : m_currencyCode.hashCode());
		result = prime * result + ((m_locale == null) ? 0 : m_locale.hashCode());
		result = prime * result + ((m_paymentAmt == null) ? 0 : m_paymentAmt.hashCode());
		result = prime * result + ((m_selectedChannelType == null) ? 0 : m_selectedChannelType.hashCode());
		result = prime * result + ((m_selectedSubType == null) ? 0 : m_selectedSubType.hashCode());
		result = prime * result + ((m_timeToken == null) ? 0 : m_timeToken.hashCode());
		result = prime * result + ((m_tranId == null) ? 0 : m_tranId.hashCode());
		result = prime * result + ((m_walletToken == null) ? 0 : m_walletToken.hashCode());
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
		TempTran other = (TempTran) obj;
		if (m_appId == null) {
			if (other.m_appId != null)
				return false;
		} else if (!m_appId.equals(other.m_appId))
			return false;
		if (m_appRefId == null) {
			if (other.m_appRefId != null)
				return false;
		} else if (!m_appRefId.equals(other.m_appRefId))
			return false;
		if (m_branchCode == null) {
			if (other.m_branchCode != null)
				return false;
		} else if (!m_branchCode.equals(other.m_branchCode))
			return false;
		if (m_currencyCode == null) {
			if (other.m_currencyCode != null)
				return false;
		} else if (!m_currencyCode.equals(other.m_currencyCode))
			return false;
		if (m_locale == null) {
			if (other.m_locale != null)
				return false;
		} else if (!m_locale.equals(other.m_locale))
			return false;
		if (m_paymentAmt == null) {
			if (other.m_paymentAmt != null)
				return false;
		} else if (!m_paymentAmt.equals(other.m_paymentAmt))
			return false;
		if (m_selectedChannelType == null) {
			if (other.m_selectedChannelType != null)
				return false;
		} else if (!m_selectedChannelType.equals(other.m_selectedChannelType))
			return false;
		if (m_selectedSubType == null) {
			if (other.m_selectedSubType != null)
				return false;
		} else if (!m_selectedSubType.equals(other.m_selectedSubType))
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
		if (m_walletToken == null) {
			if (other.m_walletToken != null)
				return false;
		} else if (!m_walletToken.equals(other.m_walletToken))
			return false;
		return true;
	}
}
