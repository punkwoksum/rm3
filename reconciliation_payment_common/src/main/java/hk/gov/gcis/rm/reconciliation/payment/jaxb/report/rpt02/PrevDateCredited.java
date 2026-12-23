package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Prev date credited.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class PrevDateCredited implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -3876312469362495718L;

    /**
     * The Grand total num of txn.
     */
    @XmlAttribute
    private String grandTotalNumOfTxn;

    /**
     * The Grand total payment amount.
     */
    @XmlAttribute
    private String grandTotalPaymentAmount;

    /**
     * The Within dept bus day cutoff.
     */
    @XmlElement(name = "WithinDeptBusDayCutoff")
    private DeptBusDayCutoff withinDeptBusDayCutoff;

    public String getGrandTotalNumOfTxn() {
        return grandTotalNumOfTxn;
    }

    public void setGrandTotalNumOfTxn(String grandTotalNumOfTxn) {
        this.grandTotalNumOfTxn = grandTotalNumOfTxn;
    }

    public String getGrandTotalPaymentAmount() {
        return grandTotalPaymentAmount;
    }

    public void setGrandTotalPaymentAmount(String grandTotalPaymentAmount) {
        this.grandTotalPaymentAmount = grandTotalPaymentAmount;
    }

    public DeptBusDayCutoff getWithinDeptBusDayCutoff() {
        return withinDeptBusDayCutoff;
    }

    public void setWithinDeptBusDayCutoff(DeptBusDayCutoff withinDeptBusDayCutoff) {
        this.withinDeptBusDayCutoff = withinDeptBusDayCutoff;
    }
}
