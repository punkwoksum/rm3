package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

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
    private static final long serialVersionUID = 5801395017877434187L;

    /**
     * Gets total num of txn.
     *
     * @return the total num of txn
     */
    @XmlAttribute
    public int getTotalNumOfTxn() {
        return detailList.size();
    }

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

    public List<Detail> getDetailList() {
        return detailList;
    }

    public void setDetailList(List<Detail> detailList) {
        this.detailList = detailList;
    }

    public String getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(String totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }
}
