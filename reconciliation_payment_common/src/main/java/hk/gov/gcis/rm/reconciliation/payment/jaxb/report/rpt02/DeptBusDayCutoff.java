package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;

/**
 * The type Dept bus day cutoff.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class DeptBusDayCutoff implements Serializable {
    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = 1794871305819615752L;

    /**
     * The Total num of txn.
     */
    @XmlAttribute
    private String totalNumOfTxn;

    /**
     * The Total payment amount.
     */
    @XmlAttribute
    private String totalPaymentAmount;

    public String getTotalNumOfTxn() {
        return totalNumOfTxn;
    }

    public void setTotalNumOfTxn(String totalNumOfTxn) {
        this.totalNumOfTxn = totalNumOfTxn;
    }

    public String getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(String totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }
}
