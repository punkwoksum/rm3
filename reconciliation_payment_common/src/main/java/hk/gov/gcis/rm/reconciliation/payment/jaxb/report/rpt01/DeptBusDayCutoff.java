package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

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
     * The total number of transactions
     */
    @XmlAttribute
    private String totalNumOfTxn;

    /**
     * The Total payment amount.
     */
    @XmlAttribute
    private String totalPaymentAmount;

    /**
     * The Detail list.
     */
    @XmlElement(name = "Detail")
    private List<Detail> detailList = new ArrayList<>();

    public void setTotalNumOfTxn(String totalNumOfTxn) {
        this.totalNumOfTxn = totalNumOfTxn;
    }
    
    public String getTotalNumOfTxn() {
        return totalNumOfTxn;
    }

    public List<Detail> getDetailList() {
        return detailList;
    }

    public String getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(String totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }
}
