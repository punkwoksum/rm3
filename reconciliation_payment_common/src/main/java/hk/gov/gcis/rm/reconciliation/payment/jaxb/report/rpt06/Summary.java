package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06;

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
    private static final long serialVersionUID = -7147806763476431568L;

    /**
     * Gets num of err txn.
     *
     * @return the num of err txn
     */
    @XmlAttribute
    public int getNumOfErrTxn() {
        return detailList.size();
    }

    /**
     * The Err payment amount.
     */
    @XmlAttribute
    private String errPaymentAmount;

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

    public String getErrPaymentAmount() {
        return errPaymentAmount;
    }

    public void setErrPaymentAmount(String errPaymentAmount) {
        this.errPaymentAmount = errPaymentAmount;
    }
}
