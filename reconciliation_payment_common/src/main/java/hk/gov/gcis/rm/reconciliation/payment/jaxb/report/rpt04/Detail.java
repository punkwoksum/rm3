package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04;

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
    private static final long serialVersionUID = 1941891160388922560L;

    /**
     * The Fi link key.
     */
    @XmlElement(name = "FILinkKey")
    private String fiLinkKey;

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
     * The App ref no.
     */
    @XmlElement(name = "AppRefNo")
    private String appRefNo;

    /**
     * The Fi trace key.
     */
    @XmlElement(name = "FITraceKey")
    private String fiTraceKey;

    @XmlElement(name = "LdwOperatorTranId")
    private String ldwOperatorTranId;

    public String getAppRefNo() {
        return appRefNo;
    }

    public void setAppRefNo(String appRefNo) {
        this.appRefNo = appRefNo;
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
    
    public String getLdwOperatorTranId() {
        return ldwOperatorTranId;
    }

    public void setLdwOperatorTranId(String ldwOperatorTranId) {
        this.ldwOperatorTranId = ldwOperatorTranId;
    }
}
