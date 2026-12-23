package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05;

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
    private static final long serialVersionUID = 7560563112620635883L;

    /**
     * Gets num of err txn updated.
     *
     * @return the num of err txn updated
     */
    @XmlAttribute
    public int getNumOfErrTxnUpdated() {
        return detailList.size();
    }

    /**
     * The Err payment amount updated.
     */
    @XmlAttribute
    private String errPaymentAmountUpdated;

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

    public String getErrPaymentAmountUpdated() {
        return errPaymentAmountUpdated;
    }

    public void setErrPaymentAmountUpdated(String errPaymentAmountUpdated) {
        this.errPaymentAmountUpdated = errPaymentAmountUpdated;
    }
}
