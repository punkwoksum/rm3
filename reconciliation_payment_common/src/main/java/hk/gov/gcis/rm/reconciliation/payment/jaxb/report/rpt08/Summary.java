package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08;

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
    private static final long serialVersionUID = -4307463025619557063L;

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

    /**
     * The Total refund commission charge.
     */
    @XmlAttribute
    private String totalRefundCommissionCharge;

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

    public String getTotalRefundCommissionCharge() {
        return totalRefundCommissionCharge;
    }

    public void setTotalRefundCommissionCharge(String totalRefundCommissionCharge) {
        this.totalRefundCommissionCharge = totalRefundCommissionCharge;
    }
}
