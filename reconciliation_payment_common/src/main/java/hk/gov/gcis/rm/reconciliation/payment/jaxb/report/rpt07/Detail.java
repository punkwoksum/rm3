package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07;

import java.io.Serial;
import java.io.Serializable;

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
    private static final long serialVersionUID = 4348086567988933735L;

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
     * The Refund ack date.
     */
    @XmlElement(name = "RefundAckDate")
    private String refundAckDate;

    /**
     * The Payment amount.
     */
    @XmlElement(name = "PaymentAmount")
    private String paymentAmount;

    /**
     * The Fi bus day.
     */
    @XmlElement(name = "FIBusDay")
    private String fiBusDay;

    /**
     * The Refund by.
     */
    @XmlElement(name = "RefundBy")
    private String refundBy;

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

    public String getFiBusDay() {
        return fiBusDay;
    }

    public void setFiBusDay(String fiBusDay) {
        this.fiBusDay = fiBusDay;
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

    public String getRefundAckDate() {
        return refundAckDate;
    }

    public void setRefundAckDate(String refundAckDate) {
        this.refundAckDate = refundAckDate;
    }

    public String getRefundBy() {
        return refundBy;
    }

    public void setRefundBy(String refundBy) {
        this.refundBy = refundBy;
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
}
