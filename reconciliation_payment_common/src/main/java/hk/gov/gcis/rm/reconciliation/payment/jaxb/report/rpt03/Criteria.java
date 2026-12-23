package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03;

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
    private static final long serialVersionUID = -2567002325328566303L;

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
     * The Fi bus day from.
     */
    @XmlElement(name = "FIBusDayFrom")
    private String fiBusDayFrom;

    /**
     * The Fi bus day to.
     */
    @XmlElement(name = "FIBusDayTo")
    private String fiBusDayTo;

    public String getFiBusDayFrom() {
        return fiBusDayFrom;
    }

    public void setFiBusDayFrom(String fiBusDayFrom) {
        this.fiBusDayFrom = fiBusDayFrom;
    }

    public String getFiBusDayTo() {
        return fiBusDayTo;
    }

    public void setFiBusDayTo(String fiBusDayTo) {
        this.fiBusDayTo = fiBusDayTo;
    }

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
}
