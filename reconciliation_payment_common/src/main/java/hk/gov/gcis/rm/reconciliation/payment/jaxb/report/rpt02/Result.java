package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02;

import java.io.Serial;
import java.io.Serializable;

import hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter.EmptyStringAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

/**
 * The type Result.
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlJavaTypeAdapter(EmptyStringAdapter.class)
public class Result implements Serializable {
    
    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -2689039043471116368L;

    /**
     * The Current date credited.
     */
    @XmlElement(name = "CurrentDateCredited")
    private CurrentDateCredited currentDateCredited;
    /**
     * The Prev date credited.
     */
    @XmlElement(name = "PrevDateCredited")
    private PrevDateCredited prevDateCredited;
    /**
     * The Payment not credited.
     */
    @XmlElement(name = "PaymentNotCredited")
    private PaymentNotCredited paymentNotCredited;

    public CurrentDateCredited getCurrentDateCredited() {
        return currentDateCredited;
    }

    public void setCurrentDateCredited(CurrentDateCredited currentDateCredited) {
        this.currentDateCredited = currentDateCredited;
    }

    public PaymentNotCredited getPaymentNotCredited() {
        return paymentNotCredited;
    }

    public void setPaymentNotCredited(PaymentNotCredited paymentNotCredited) {
        this.paymentNotCredited = paymentNotCredited;
    }

    public PrevDateCredited getPrevDateCredited() {
        return prevDateCredited;
    }

    public void setPrevDateCredited(PrevDateCredited prevDateCredited) {
        this.prevDateCredited = prevDateCredited;
    }
}
