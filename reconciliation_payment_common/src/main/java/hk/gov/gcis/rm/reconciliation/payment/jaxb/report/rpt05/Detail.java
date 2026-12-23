package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Detail.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Detail implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -3362254745806301422L;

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
     * The Tx date.
     */
    @XmlElement(name = "TxDate")
    private String txDate;

    /**
     * The Update date.
     */
    @XmlElement(name = "UpdateDate")
    private String updateDate;

    /**
     * The Payment amount.
     */
    @XmlElement(name = "PaymentAmount")
    private String paymentAmount;

    /**
     * The Fi bus day.
     */
    @XmlElement(name = "FIBusDay")
    private LocalDate fiBusDay;

    /**
     * The App ref no.
     */
    @XmlElement(name = "AppRefNo")
    private String appRefNo;

    /**
     * The Refund by bd.
     */
    @XmlElement(name = "RefundByBD")
    private String refundByBD;
    /**
     * The Commission flag.
     */
    @XmlElement(name = "CommissionFlag")
    private String commissionFlag;
    /**
     * The Bd error.
     */
    @XmlElement(name = "BDError")
    private String bdError;
    
    /**
     * The Ps error.
     */
    @XmlElement(name = "PSError")
    private String psError;
    
    /**
     * The Fi error.
     */
    @XmlElement(name = "FIError")
    private String fiError;

    /**
     * The Remark.
     */
    @XmlElement(name = "Remark")
    private String remark;

    /**
     * The Ldw operator tran id.
     */
    @XmlElement(name = "LdwOperatorTranId")
    private String ldwOperatorTranId;

    public String getAppRefNo() {
        return appRefNo;
    }

    public void setAppRefNo(String appRefNo) {
        this.appRefNo = appRefNo;
    }

    public String isBdError() {
        return bdError;
    }

    public void setBdError(String bdError) {
        this.bdError = bdError;
    }

    public String isCommissionFlag() {
        return commissionFlag;
    }

    public void setCommissionFlag(String commissionFlag) {
        this.commissionFlag = commissionFlag;
    }

    public LocalDate getFiBusDay() {
        return fiBusDay;
    }

    public void setFiBusDay(LocalDate fiBusDay) {
        this.fiBusDay = fiBusDay;
    }

    public String isFiError() {
        return fiError;
    }

    public void setFiError(String fiError) {
        this.fiError = fiError;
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

    public String getLdwOperatorTranId() {
        return ldwOperatorTranId;
    }

    public void setLdwOperatorTranId(String ldwOperatorTranId) {
        this.ldwOperatorTranId = ldwOperatorTranId;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String isPsError() {
        return psError;
    }

    public void setPsError(String psError) {
        this.psError = psError;
    }

    public String isRefundByBD() {
        return refundByBD;
    }

    public void setRefundByBD(String refundByBD) {
        this.refundByBD = refundByBD;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getTxDate() {
        return txDate;
    }

    public void setTxDate(String txDate) {
        this.txDate = txDate;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }
}
