package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Refund detail.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class RefundDetail implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = 2011238535102123128L;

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
     * The Card cat.
     */
    @XmlElement(name = "CardCat")
    private String cardCat;

    /**
     * The Bin.
     */
    @XmlElement(name = "Bin")
    private String bin;

    public String getBin() {
        return bin;
    }

    public void setBin(String bin) {
        this.bin = bin;
    }

    public String getCardCat() {
        return cardCat;
    }

    public void setCardCat(String cardCat) {
        this.cardCat = cardCat;
    }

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

    public String getTxDate() {
        return txDate;
    }

    public void setTxDate(String txDate) {
        this.txDate = txDate;
    }
}
