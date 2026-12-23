package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * The type Detail.
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Detail implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = 773796604131310593L;

    /**
     * The Fi name.
     */
    @XmlElement(name = "FIName")
    private String fiName;

    /**
     * The Payment method name.
     */
    @XmlElement(name = "PaymentMethodName")
    private String paymentMethodName;

    /**
     * The Num of txn.
     */
    @XmlElement(name = "NumOfTxn")
    private String numOfTxn;

    /**
     * The Payment amount.
     */
    @XmlElement(name = "PaymentAmount")
    private String paymentAmount;

    /**
     * The Commission charge.
     */
    @XmlElement(name = "CommissionCharge")
    private String commissionCharge;

    public String getCommissionCharge() {
        return commissionCharge;
    }

    public void setCommissionCharge(String commissionCharge) {
        this.commissionCharge = commissionCharge;
    }

    public String getFiName() {
        return fiName;
    }

    public void setFiName(String fiName) {
        this.fiName = fiName;
    }

    public String getNumOfTxn() {
        return numOfTxn;
    }

    public void setNumOfTxn(String numOfTxn) {
        this.numOfTxn = numOfTxn;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
    }
}
