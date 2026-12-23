package hk.gov.gcis.rm.reconciliation.payment.jaxb;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

import hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter.LocalDateTimeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

/**
 * The type Psdr.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class PSDR implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -7713774865208113586L;

    /**
     * The Transaction id.
     */
    @XmlElement(name = "TransactionID")
    private String transactionID;

    /**
     * The Application id.
     */
    @XmlElement(name = "ApplicationID")
    private String applicationID;

    /**
     * The Branch code.
     */
    @XmlElement(name = "BranchCode")
    private String branchCode;

    /**
     * The Application ref id.
     */
    @XmlElement(name = "ApplicationRefID")
    private String applicationRefID;

    /**
     * The Attempt no.
     */
    @XmlElement(name = "AttemptNo")
    private Long attemptNo;

    /**
     * The Currency code.
     */
    @XmlElement(name = "CurrencyCode")
    private String currencyCode;

    /**
     * The Payment amount.
     */
    @XmlElement(name = "PaymentAmount")
    private Long paymentAmount;

    /**
     * The Payment id.
     */
    @XmlElement(name = "PaymentID")
    private String paymentID;

    /**
     * The Payment status.
     */
    @XmlElement(name = "PaymentStatus")
    private String paymentStatus;

    /**
     * The Fi code.
     */
    @XmlElement(name = "FICode")
    private String fiCode;

    /**
     * The Payment method code.
     */
    @XmlElement(name = "PaymentMethodCode")
    private String paymentMethodCode;

    /**
     * The Merchant id.
     */
    @XmlElement(name = "MerchantID")
    private String merchantID;

    /**
     * The Fi link key.
     */
    @XmlElement(name = "FILinkKey")
    private String fiLinkKey;

    /**
     * The Fi trace key.
     */
    @XmlElement(name = "FITraceKey")
    private String fiTraceKey;

    /**
     * The Channel type.
     */
    @XmlElement(name = "ChannelType")
    private String channelType;

    /**
     * The Sub type.
     */
    @XmlElement(name = "SubType")
    private String subType;

    /**
     * The Tran dt.
     */
    @XmlElement(name = "TranDt")
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.ISO8601.class)
    private Instant tranDt;

    public String getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(String applicationID) {
        this.applicationID = applicationID;
    }

    public String getApplicationRefID() {
        return applicationRefID;
    }

    public void setApplicationRefID(String applicationRefID) {
        this.applicationRefID = applicationRefID;
    }

    public Long getAttemptNo() {
        return attemptNo;
    }

    public void setAttemptNo(Long attemptNo) {
        this.attemptNo = attemptNo;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getFiCode() {
        return fiCode;
    }

    public void setFiCode(String fiCode) {
        this.fiCode = fiCode;
    }

    public String getFiLinkKey() {
        return fiLinkKey;
    }

    public void setFiLinkKey(String fiLinkKey) {
        this.fiLinkKey = fiLinkKey;
    }

    public String getFiTraceKey() {
        return fiTraceKey;
    }

    public void setFiTraceKey(String fiTraceKey) {
        this.fiTraceKey = fiTraceKey;
    }

    public String getMerchantID() {
        return merchantID;
    }

    public void setMerchantID(String merchantID) {
        this.merchantID = merchantID;
    }

    public Long getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(Long paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    public void setPaymentMethodCode(String paymentMethodCode) {
        this.paymentMethodCode = paymentMethodCode;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getSubType() {
        return subType;
    }

    public void setSubType(String subType) {
        this.subType = subType;
    }

    public Instant getTranDt() {
        return tranDt;
    }

    public void setTranDt(Instant tranDt) {
        this.tranDt = tranDt;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }
}
