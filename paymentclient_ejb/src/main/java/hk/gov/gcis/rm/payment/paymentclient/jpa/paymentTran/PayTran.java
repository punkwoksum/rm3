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

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import static jakarta.persistence.TemporalType.DATE;
import static jakarta.persistence.TemporalType.TIMESTAMP;
//import Java standard package(s) -- END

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
 * Revision 1.4  2017/06/13 09:23:10  marcus
 * background recovery for mobile payment
 *
 *
 * Revision 1.2.2.1  2017/04/28 09:28:47  marcus
 * add selectedChannelType and selectedSubType
 *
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
@IdClass(PayTranPK.class)
@Entity(name="hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran")
@Table(name="PA_POS_PAY_TRAN")
public class PayTran extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PayTran() {
  }

  public PayTran(String tranId, int attemptNo, String appId, String appBranchCode, String appRefId, String currencyCode, Integer paymentAmt, String locale, String returnUrl, String ipAddr, Date psdoGenDt, String paymentStatus) {
    m_tranId = tranId;
    m_attemptNo = attemptNo;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_appRefId = appRefId;
    m_currencyCode = currencyCode;
    m_paymentAmt = paymentAmt;
    m_locale = locale;
    m_returnUrl = returnUrl;
    m_ipAddr = ipAddr;
    m_psdoGenDt = psdoGenDt;
    m_paymentStatus = paymentStatus;
  }

  public PayTran(String tranId, int attemptNo, String paymentId, String appId, String appBranchCode, String appRefId, String currencyCode, int paymentAmt, String locale, String returnUrl, String ipAddr, String prefPaymentMtdList, Date psdoGenDt, String paymentStatus, String availPaymentMtdList, 
		  String selectedFiCode, String selectedPaymentMtdCode, String selectedChannelType, String selectedSubType,
		  String merchantId, String brandName, String responseCode, String fiLinkKey, String fiTraceKey, Date psdrGenDt, Integer recRetryCount, String reconFiFileId, String reconStatus, Date settlementDate, String exportStatus, String exportBatchId, Date createDt, String prefPaymentServerSiteIDList, 
		  Integer canRetry, String rejectReason,
		  Set<Psdr> psdrs, Set<Psdo> psdos) {
    m_tranId = tranId;
    m_attemptNo = attemptNo;
    m_paymentId = paymentId;
    m_appId = appId;
    m_appBranchCode = appBranchCode;
    m_appRefId = appRefId;
    m_currencyCode = currencyCode;
    m_paymentAmt = paymentAmt;
    m_locale = locale;
    m_returnUrl = returnUrl;
    m_ipAddr = ipAddr;
    m_prefPaymentMtdList = prefPaymentMtdList;
    m_psdoGenDt = psdoGenDt;
    m_paymentStatus = paymentStatus;
    m_availPaymentMtdList = availPaymentMtdList;
    m_selectedFiCode = selectedFiCode;
    m_selectedPaymentMtdCode = selectedPaymentMtdCode;
    m_selectedChannelType = selectedChannelType;
    m_selectedSubType = selectedSubType;
    m_merchantId = merchantId;
    m_brandName = brandName;
    m_responseCode = responseCode;
    m_fiLinkKey = fiLinkKey;
    m_fiTraceKey = fiTraceKey;
    m_psdrGenDt = psdrGenDt;
    m_recRetryCount = recRetryCount;
    m_reconFiFileId = reconFiFileId;
    m_reconStatus = reconStatus;
    m_settlementDate = settlementDate;
    m_exportStatus = exportStatus;
    m_exportBatchId = exportBatchId;
    m_createDt = createDt;
    m_prefPaymentServerSiteIDList = prefPaymentServerSiteIDList;
    m_canRetry = canRetry;
    m_rejectReason = rejectReason;
    m_psdrs = psdrs;
    m_psdos = psdos;
  }

  @Id
  @Column(name="TRAN_ID", length=40, nullable=false)
  public String getTransactionID() {
    return m_tranId;
  }

  public void setTransactionID(String tranId) {
    m_tranId = tranId;
  }

  @Id
  @Column(name="ATTEMPT_NO", scale=3, nullable=false)
  public int getAttemptNo() {
    return m_attemptNo;
  }

  public void setAttemptNo(int attemptNo) {
    m_attemptNo = attemptNo;
  }

  @Column(name="PAYMENT_ID", length=16)
  public String getPaymentID() {
    return m_paymentId;
  }

  public void setPaymentID(String paymentId) {
    m_paymentId = paymentId;
  }

  @Column(name="APP_ID", length=8, nullable=false)
  public String getApplicationID() {
    return m_appId;
  }

  public void setApplicationID(String appId) {
    m_appId = appId;
  }

  @Column(name="APP_BRANCH_CODE", length=2, nullable=false)
  public String getBranchCode() {
    return m_appBranchCode;
  }

  public void setBranchCode(String appBranchCode) {
    m_appBranchCode = appBranchCode;
  }

  @Column(name="APP_REF_ID", length=40, nullable=false)
  public String getApplicationRefID() {
    return m_appRefId;
  }

  public void setApplicationRefID(String appRefId) {
    m_appRefId = appRefId;
  }

  @Column(name="CURRENCY_CODE", length=3, nullable=false)
  public String getCurrencyCode() {
    return m_currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    m_currencyCode = currencyCode;
  }

  @Column(name="PAYMENT_AMT", scale=12, nullable=false)
  public int getPaymentAmount() {
    return m_paymentAmt;
  }

  public void setPaymentAmount(int paymentAmt) {
    m_paymentAmt = paymentAmt;
  }

  @Column(name="LOCALE", length=5, nullable=false)
  public String getLocale() {
    return m_locale;
  }

  public void setLocale(String locale) {
    m_locale = locale;
  }

  @Column(name="RETURN_URL", length=512, nullable=false)
  public String getReturnURL() {
    return m_returnUrl;
  }

  public void setReturnURL(String returnUrl) {
    m_returnUrl = returnUrl;
  }

  @Column(name="IP_ADDR", length=15, nullable=false)
  public String getIpAddr() {
    return m_ipAddr;
  }

  public void setIpAddr(String ipAddr) {
    m_ipAddr = ipAddr;
  }

  @Column(name="PREF_PAYMENT_MTD_LIST", length=64)
  public String getPrefPaymentMethodList() {
    return m_prefPaymentMtdList;
  }

  public void setPrefPaymentMethodList(String prefPaymentMtdList) {
    m_prefPaymentMtdList = prefPaymentMtdList;
  }

  @Temporal(TIMESTAMP)
  @Column(name="PSDO_GEN_DT", nullable=false)
  public Date getPsdoGenDateTime() {
    return m_psdoGenDt;
  }

  public void setPsdoGenDateTime(Date psdoGenDt) {
    m_psdoGenDt = psdoGenDt;
  }

  @Column(name="PAYMENT_STATUS", length=4, nullable=false)
  public String getPaymentStatus() {
    return m_paymentStatus;
  }

  public void setPaymentStatus(String paymentStatus) {
    m_paymentStatus = paymentStatus;
  }

  @Column(name="AVAIL_PAYMENT_MTD_LIST", length=64)
  public String getAvailPaymentMethodList() {
    return m_availPaymentMtdList;
  }

  public void setAvailPaymentMethodList(String availPaymentMtdList) {
    m_availPaymentMtdList = availPaymentMtdList;
  }

  @Column(name="SELECTED_FI_CODE", length=4)
  public String getSelectedFiCode() {
    return m_selectedFiCode;
  }

  public void setSelectedFiCode(String selectedFiCode) {
    m_selectedFiCode = selectedFiCode;
  }

  @Column(name="SELECTED_PAYMENT_MTD_CODE", length=2)
  public String getSelectedPaymentMethodCode() {
    return m_selectedPaymentMtdCode;
  }

  public void setSelectedPaymentMethodCode(String selectedPaymentMtdCode) {
    m_selectedPaymentMtdCode = selectedPaymentMtdCode;
  }
  
  

  @Column(name="SELECTED_CHANNEL_TYPE", length=20)
  public String getSelectedChannelType() {
    return m_selectedChannelType;
  }

  public void setSelectedChannelType(String selectedChannelType) {
	  m_selectedChannelType = selectedChannelType;
  }

  @Column(name="SELECTED_SUB_TYPE", length=20)
  public String getSelectedSubType() {
    return m_selectedSubType;
  }

  public void setSelectedSubType(String selectedSubType) {
	  m_selectedSubType = selectedSubType;
  }

  @Column(name="MERCHANT_ID", length=15)
  public String getMerchantID() {
    return m_merchantId;
  }

  public void setMerchantID(String merchantId) {
    m_merchantId = merchantId;
  }

  @Column(name="BRAND_NAME", length=10)
  public String getBrandName() {
    return m_brandName;
  }

  public void setBrandName(String brandName) {
    m_brandName = brandName;
  }

  @Column(name="RESPONSE_CODE", length=4)
  public String getResponseCode() {
    return m_responseCode;
  }

  public void setResponseCode(String responseCode) {
    m_responseCode = responseCode;
  }

  @Column(name="FI_LINK_KEY", length=50)
  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  @Column(name="FI_TRACE_KEY", length=50)
  public String getFiTraceKey() {
    return m_fiTraceKey;
  }

  public void setFiTraceKey(String fiTraceKey) {
    m_fiTraceKey = fiTraceKey;
  }

  @Temporal(TIMESTAMP)
  @Column(name="PSDR_GEN_DT")
  public Date getPsdrGenDateTime() {
    return m_psdrGenDt;
  }

  public void setPsdrGenDateTime(Date psdrGenDt) {
    m_psdrGenDt = psdrGenDt;
  }

  @Column(name="REC_RETRY_COUNT", scale=3)
  public Integer getRecoveryRetryCount() {
    return m_recRetryCount;
  }

  public void setRecoveryRetryCount(Integer recRetryCount) {
    m_recRetryCount = recRetryCount;
  }

  @Column(name="RECON_FI_FILE_ID", length=40)
  public String getReconFiFileID() {
    return m_reconFiFileId;
  }

  public void setReconFiFileID(String reconFiFileId) {
    m_reconFiFileId = reconFiFileId;
  }

  @Column(name="RECON_STATUS", length=2)
  public String getReconStatus() {
    return m_reconStatus;
  }

  public void setReconStatus(String reconStatus) {
    m_reconStatus = reconStatus;
  }

  @Temporal(DATE)
  @Column(name="SETTLEMENT_DATE")
  public Date getSettlementDate() {
    return m_settlementDate;
  }

  public void setSettlementDate(Date settlementDate) {
    m_settlementDate = settlementDate;
  }

  @Column(name="EXPORT_STATUS", length=4)
  public String getExportStatus() {
    return m_exportStatus;
  }

  public void setExportStatus(String exportStatus) {
    m_exportStatus = exportStatus;
  }

  @Column(name="EXPORT_BATCH_ID", length=40)
  public String getExportBatchID() {
    return m_exportBatchId;
  }

  public void setExportBatchID(String exportBatchId) {
    m_exportBatchId = exportBatchId;
  }

  @Column(name="PREF_PS_SITE_ID_LIST", length=64)
  public String getPrefPaymentServerSiteIDList() {
    return m_prefPaymentServerSiteIDList;
  }

  public void setPrefPaymentServerSiteIDList(String prefPaymentServerSiteIDList) {
    m_prefPaymentServerSiteIDList = prefPaymentServerSiteIDList;
  }

  @Temporal(TIMESTAMP)
  @Column(name="CREATE_DT", nullable=false)
  public Date getCreateDateTime() {
    return m_createDt;
  }

  public void setCreateDateTime(Date createDt) {
    m_createDt = createDt;
  }

  @OneToMany(mappedBy="payTran")
  public Set<Psdr> getPsdrs() {
    return m_psdrs;
  }

  public void setPsdrs(Set<Psdr> psdrs) {
    m_psdrs = psdrs;
  }

  @OneToMany(mappedBy="payTran")
  public Set<Psdo> getPsdos() {
    return m_psdos;
  }

  public void setPsdos(Set<Psdo> psdos) {
    m_psdos = psdos;
  }
  
  @Column(name = "WALLET_TOKEN", nullable = false)
  public String getWalletToken() {
	return m_walletToken;
  }

  public void setWalletToken(String walletToken) {
	this.m_walletToken = walletToken;
  }
  
  @Column(name = "TIME_TOKEN" )
  public String getTimeToken() {
	return m_timeToken;
  }

  public void setTimeToken(String timeToken) {
	this.m_timeToken = timeToken;
  }
  
  
  @Column(name="CAN_RETRY", scale=1)
  public Integer getCanRetry() {
    return m_canRetry;
  }

  public void setCanRetry(Integer canRetry) {
	  m_canRetry = canRetry;
  }
  
  @Column(name = "REJECT_REASON" )
  public String getRejectReason() {
	return m_rejectReason;
  }

  public void setRejectReason(String rejectReason) {
	this.m_rejectReason = rejectReason;
  }
  
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_tranId;
  private int m_attemptNo;
  private String m_paymentId;
  private String m_appId;
  private String m_appBranchCode;
  private String m_appRefId;
  private String m_currencyCode;
  private int m_paymentAmt = 0;
  private String m_locale;
  private String m_returnUrl;
  private String m_ipAddr;
  private String m_prefPaymentMtdList;
  private Date m_psdoGenDt;
  private String m_paymentStatus;
  private String m_availPaymentMtdList;
  private String m_selectedFiCode;
  private String m_selectedPaymentMtdCode;
  private String m_selectedChannelType;
  private String m_selectedSubType;
  private String m_merchantId;
  private String m_brandName;
  private String m_responseCode;
  private String m_fiLinkKey;
  private String m_fiTraceKey;
  private Date m_psdrGenDt;
  private Integer m_recRetryCount;
  private String m_reconFiFileId;
  private String m_reconStatus = "PN";
  private Date m_settlementDate;
  private String m_exportStatus = "PEND";
  private String m_exportBatchId;
  private String m_prefPaymentServerSiteIDList;
  private Date m_createDt;
  private Set<Psdr> m_psdrs = new HashSet<Psdr>();
  private Set<Psdo> m_psdos = new HashSet<Psdo>();
  private String m_walletToken;
  private String m_timeToken;
  private Integer m_canRetry=Integer.valueOf(0);
  private String m_rejectReason;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((m_appBranchCode == null) ? 0 : m_appBranchCode.hashCode());
		result = prime * result + ((m_appId == null) ? 0 : m_appId.hashCode());
		result = prime * result + ((m_appRefId == null) ? 0 : m_appRefId.hashCode());
		result = prime * result + m_attemptNo;
		result = prime * result + ((m_availPaymentMtdList == null) ? 0 : m_availPaymentMtdList.hashCode());
		result = prime * result + ((m_brandName == null) ? 0 : m_brandName.hashCode());
		result = prime * result + ((m_canRetry == null) ? 0 : m_canRetry.hashCode());
		result = prime * result + ((m_createDt == null) ? 0 : m_createDt.hashCode());
		result = prime * result + ((m_currencyCode == null) ? 0 : m_currencyCode.hashCode());
		result = prime * result + ((m_exportBatchId == null) ? 0 : m_exportBatchId.hashCode());
		result = prime * result + ((m_exportStatus == null) ? 0 : m_exportStatus.hashCode());
		result = prime * result + ((m_fiLinkKey == null) ? 0 : m_fiLinkKey.hashCode());
		result = prime * result + ((m_fiTraceKey == null) ? 0 : m_fiTraceKey.hashCode());
		result = prime * result + ((m_ipAddr == null) ? 0 : m_ipAddr.hashCode());
		result = prime * result + ((m_locale == null) ? 0 : m_locale.hashCode());
		result = prime * result + ((m_merchantId == null) ? 0 : m_merchantId.hashCode());
		result = prime * result + m_paymentAmt;
		result = prime * result + ((m_paymentId == null) ? 0 : m_paymentId.hashCode());
		result = prime * result + ((m_paymentStatus == null) ? 0 : m_paymentStatus.hashCode());
		result = prime * result + ((m_prefPaymentMtdList == null) ? 0 : m_prefPaymentMtdList.hashCode());
		result = prime * result
				+ ((m_prefPaymentServerSiteIDList == null) ? 0 : m_prefPaymentServerSiteIDList.hashCode());
		result = prime * result + ((m_psdoGenDt == null) ? 0 : m_psdoGenDt.hashCode());
		result = prime * result + ((m_psdrGenDt == null) ? 0 : m_psdrGenDt.hashCode());
		result = prime * result + ((m_recRetryCount == null) ? 0 : m_recRetryCount.hashCode());
		result = prime * result + ((m_reconFiFileId == null) ? 0 : m_reconFiFileId.hashCode());
		result = prime * result + ((m_reconStatus == null) ? 0 : m_reconStatus.hashCode());
		result = prime * result + ((m_rejectReason == null) ? 0 : m_rejectReason.hashCode());
		result = prime * result + ((m_responseCode == null) ? 0 : m_responseCode.hashCode());
		result = prime * result + ((m_returnUrl == null) ? 0 : m_returnUrl.hashCode());
		result = prime * result + ((m_selectedChannelType == null) ? 0 : m_selectedChannelType.hashCode());
		result = prime * result + ((m_selectedFiCode == null) ? 0 : m_selectedFiCode.hashCode());
		result = prime * result + ((m_selectedPaymentMtdCode == null) ? 0 : m_selectedPaymentMtdCode.hashCode());
		result = prime * result + ((m_selectedSubType == null) ? 0 : m_selectedSubType.hashCode());
		result = prime * result + ((m_settlementDate == null) ? 0 : m_settlementDate.hashCode());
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
		PayTran other = (PayTran) obj;
		if (m_appBranchCode == null) {
			if (other.m_appBranchCode != null)
				return false;
		} else if (!m_appBranchCode.equals(other.m_appBranchCode))
			return false;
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
		if (m_attemptNo != other.m_attemptNo)
			return false;
		if (m_availPaymentMtdList == null) {
			if (other.m_availPaymentMtdList != null)
				return false;
		} else if (!m_availPaymentMtdList.equals(other.m_availPaymentMtdList))
			return false;
		if (m_brandName == null) {
			if (other.m_brandName != null)
				return false;
		} else if (!m_brandName.equals(other.m_brandName))
			return false;
		if (m_canRetry == null) {
			if (other.m_canRetry != null)
				return false;
		} else if (!m_canRetry.equals(other.m_canRetry))
			return false;
		if (m_createDt == null) {
			if (other.m_createDt != null)
				return false;
		} else if (!m_createDt.equals(other.m_createDt))
			return false;
		if (m_currencyCode == null) {
			if (other.m_currencyCode != null)
				return false;
		} else if (!m_currencyCode.equals(other.m_currencyCode))
			return false;
		if (m_exportBatchId == null) {
			if (other.m_exportBatchId != null)
				return false;
		} else if (!m_exportBatchId.equals(other.m_exportBatchId))
			return false;
		if (m_exportStatus == null) {
			if (other.m_exportStatus != null)
				return false;
		} else if (!m_exportStatus.equals(other.m_exportStatus))
			return false;
		if (m_fiLinkKey == null) {
			if (other.m_fiLinkKey != null)
				return false;
		} else if (!m_fiLinkKey.equals(other.m_fiLinkKey))
			return false;
		if (m_fiTraceKey == null) {
			if (other.m_fiTraceKey != null)
				return false;
		} else if (!m_fiTraceKey.equals(other.m_fiTraceKey))
			return false;
		if (m_ipAddr == null) {
			if (other.m_ipAddr != null)
				return false;
		} else if (!m_ipAddr.equals(other.m_ipAddr))
			return false;
		if (m_locale == null) {
			if (other.m_locale != null)
				return false;
		} else if (!m_locale.equals(other.m_locale))
			return false;
		if (m_merchantId == null) {
			if (other.m_merchantId != null)
				return false;
		} else if (!m_merchantId.equals(other.m_merchantId))
			return false;
		if (m_paymentAmt != other.m_paymentAmt)
			return false;
		if (m_paymentId == null) {
			if (other.m_paymentId != null)
				return false;
		} else if (!m_paymentId.equals(other.m_paymentId))
			return false;
		if (m_paymentStatus == null) {
			if (other.m_paymentStatus != null)
				return false;
		} else if (!m_paymentStatus.equals(other.m_paymentStatus))
			return false;
		if (m_prefPaymentMtdList == null) {
			if (other.m_prefPaymentMtdList != null)
				return false;
		} else if (!m_prefPaymentMtdList.equals(other.m_prefPaymentMtdList))
			return false;
		if (m_prefPaymentServerSiteIDList == null) {
			if (other.m_prefPaymentServerSiteIDList != null)
				return false;
		} else if (!m_prefPaymentServerSiteIDList.equals(other.m_prefPaymentServerSiteIDList))
			return false;
		if (m_psdoGenDt == null) {
			if (other.m_psdoGenDt != null)
				return false;
		} else if (!m_psdoGenDt.equals(other.m_psdoGenDt))
			return false;
		if (m_psdrGenDt == null) {
			if (other.m_psdrGenDt != null)
				return false;
		} else if (!m_psdrGenDt.equals(other.m_psdrGenDt))
			return false;
		if (m_recRetryCount == null) {
			if (other.m_recRetryCount != null)
				return false;
		} else if (!m_recRetryCount.equals(other.m_recRetryCount))
			return false;
		if (m_reconFiFileId == null) {
			if (other.m_reconFiFileId != null)
				return false;
		} else if (!m_reconFiFileId.equals(other.m_reconFiFileId))
			return false;
		if (m_reconStatus == null) {
			if (other.m_reconStatus != null)
				return false;
		} else if (!m_reconStatus.equals(other.m_reconStatus))
			return false;
		if (m_rejectReason == null) {
			if (other.m_rejectReason != null)
				return false;
		} else if (!m_rejectReason.equals(other.m_rejectReason))
			return false;
		if (m_responseCode == null) {
			if (other.m_responseCode != null)
				return false;
		} else if (!m_responseCode.equals(other.m_responseCode))
			return false;
		if (m_returnUrl == null) {
			if (other.m_returnUrl != null)
				return false;
		} else if (!m_returnUrl.equals(other.m_returnUrl))
			return false;
		if (m_selectedChannelType == null) {
			if (other.m_selectedChannelType != null)
				return false;
		} else if (!m_selectedChannelType.equals(other.m_selectedChannelType))
			return false;
		if (m_selectedFiCode == null) {
			if (other.m_selectedFiCode != null)
				return false;
		} else if (!m_selectedFiCode.equals(other.m_selectedFiCode))
			return false;
		if (m_selectedPaymentMtdCode == null) {
			if (other.m_selectedPaymentMtdCode != null)
				return false;
		} else if (!m_selectedPaymentMtdCode.equals(other.m_selectedPaymentMtdCode))
			return false;
		if (m_selectedSubType == null) {
			if (other.m_selectedSubType != null)
				return false;
		} else if (!m_selectedSubType.equals(other.m_selectedSubType))
			return false;
		if (m_settlementDate == null) {
			if (other.m_settlementDate != null)
				return false;
		} else if (!m_settlementDate.equals(other.m_settlementDate))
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
