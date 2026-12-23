package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Criteria.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Criteria implements Serializable {
    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -7062223925524672189L;

    /**
     * The Merchant id.
     */
    @XmlElement(name = "MerchantID")
    private String merchantID;

    /**
     * The Tx date from.
     */
    @XmlElement(name = "TxDateFrom")
    private String txDateFrom;
    /**
     * The Tx date to.
     */
    @XmlElement(name = "TxDateTo")
    private String txDateTo;

    /**
     * The Refund ack date from.
     */
    @XmlElement(name = "RefundAckDateFrom")
    private String refundAckDateFrom;
    /**
     * The Refund ack date to.
     */
    @XmlElement(name = "RefundAckDateTo")
    private String refundAckDateTo;

    /**
     * The Payment method code.
     */
    @XmlElement(name = "PaymentMethodCode")
    private String paymentMethodCode;
    /**
     * The Payment method name.
     */
    @XmlElement(name = "PaymentMethodName")
    private String paymentMethodName;

    /**
     * The Fi code.
     */
    @XmlElement(name = "FICode")
    private String fiCode;
    /**
     * The Fi name.
     */
    @XmlElement(name = "FIName")
    private String fiName;

    public String getFiCode() {
        return fiCode;
    }

    public void setFiCode(String fiCode) {
        this.fiCode = fiCode;
    }

    public String getFiName() {
        return fiName;
    }

    public void setFiName(String fiName) {
        this.fiName = fiName;
    }

    public String getMerchantID() {
        return merchantID;
    }

    public void setMerchantID(String merchantID) {
        this.merchantID = merchantID;
    }

    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    public void setPaymentMethodCode(String paymentMethodCode) {
        this.paymentMethodCode = paymentMethodCode;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
    }

    public String getRefundAckDateFrom() {
        return refundAckDateFrom;
    }

    public void setRefundAckDateFrom(String refundAckDateFrom) {
        this.refundAckDateFrom = refundAckDateFrom;
    }

    public String getRefundAckDateTo() {
        return refundAckDateTo;
    }

    public void setRefundAckDateTo(String refundAckDateTo) {
        this.refundAckDateTo = refundAckDateTo;
    }

    public String getTxDateFrom() {
        return txDateFrom;
    }

    public void setTxDateFrom(String txDateFrom) {
        this.txDateFrom = txDateFrom;
    }

    public String getTxDateTo() {
        return txDateTo;
    }

    public void setTxDateTo(String txDateTo) {
        this.txDateTo = txDateTo;
    }
}
