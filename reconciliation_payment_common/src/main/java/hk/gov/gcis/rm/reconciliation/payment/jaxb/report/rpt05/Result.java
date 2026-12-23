package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Result.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Result implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -1861158765141383492L;

    /**
     * The Summary.
     */
    @XmlElement(name = "Summary")
    private Summary summary;

    public Summary getSummary() {
        return summary;
    }

    public void setSummary(Summary summary) {
        this.summary = summary;
    }
}
