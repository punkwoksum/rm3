package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08;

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
    private static final long serialVersionUID = 386729163719366101L;

    /**
     * The Merchant id.
     */
    @XmlElement(name = "MerchantID")
    private String merchantID;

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

    /**
     * The Refund ack date from.
     */
    @XmlElement(name = "RefundAckDateFrom")
    private String refundAckDateFrom;
    /**
     * The Refund ack date to.
     */
    @XmlElement(name = "RefundAckDateTo")
    private String  refundAckDateTo;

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
}
