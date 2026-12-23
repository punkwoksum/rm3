package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Current date credited.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class CurrentDateCredited implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -6651276108359003250L;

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

    /**
     * The Erroneous payment.
     */
    @XmlElement(name = "ErroneousPayment")
    private ErroneousPayment erroneousPayment;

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

    public ErroneousPayment getErroneousPayment() {
        return erroneousPayment;
    }

    public void setErroneousPayment(ErroneousPayment erroneousPayment) {
        this.erroneousPayment = erroneousPayment;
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
