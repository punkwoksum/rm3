package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
/**
 * The type Summary.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Summary implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = 8324138167315103007L;

    /**
     * The Grand total number of transactions.
     */
    @XmlAttribute
    private String grandTotalNumOfTxn;

    /**
     * The Grand total payment amount.
     */
    @XmlAttribute
    private String grandTotalPaymentAmount;

    /**
     * The Before dept bus day cutoff.
     */
    @XmlElement(name = "BeforeDeptBusDayCutoff")
    private DeptBusDayCutoff beforeDeptBusDayCutoff;

    /**
     * The Within dept bus day cutoff.
     */
    @XmlElement(name = "WithinDeptBusDayCutoff")
    private DeptBusDayCutoff withinDeptBusDayCutoff;

    /**
     * The After dept bus day cutoff.
     */
    @XmlElement(name = "AfterDeptBusDayCutoff")
    private DeptBusDayCutoff afterDeptBusDayCutoff;

    public DeptBusDayCutoff getAfterDeptBusDayCutoff() {
        return afterDeptBusDayCutoff;
    }

    public void setAfterDeptBusDayCutoff(DeptBusDayCutoff afterDeptBusDayCutoff) {
        this.afterDeptBusDayCutoff = afterDeptBusDayCutoff;
    }

    public DeptBusDayCutoff getBeforeDeptBusDayCutoff() {
        return beforeDeptBusDayCutoff;
    }

    public void setBeforeDeptBusDayCutoff(DeptBusDayCutoff beforeDeptBusDayCutoff) {
        this.beforeDeptBusDayCutoff = beforeDeptBusDayCutoff;
    }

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