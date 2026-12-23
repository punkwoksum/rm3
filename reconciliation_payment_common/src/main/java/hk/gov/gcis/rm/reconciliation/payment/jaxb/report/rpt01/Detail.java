package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
@XmlAccessorType(XmlAccessType.FIELD)
public class Detail implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -6633838607784103389L;

    /**
     * The App ref no.
     */
    @XmlElement(name = "AppRefNo")
    private String appRefNo;

    /**
     * The Payment id.
     */
    @XmlElement(name = "PaymentID")
    private String paymentId;

    /**
     * The Fi link key.
     */
    @XmlElement(name = "FILinkKey")
    private String fiLinkKey;

    /**
     * The Fi trace key.
     */
    @XmlElement(name = "FITraceKey")
    private String fiTraceKey;

    /**
     * The Txn date time.
     */
    @XmlElement(name = "TxnDateTime")
    private String txnDateTime;

    /**
     * The Dept bus day.
     */
    @XmlElement(name = "DeptBusDay")
    private String deptBusDay;

    /**
     * The Payment amount.
     */
    @XmlElement(name = "PaymentAmount")
    private String paymentAmount;
    
    /**
     * The Ldw operator tran id.
     */
    @XmlElement(name = "LdwOperatorTranId")
    private String ldwOperatorTranId;

    /**
     * The Ldw gateway merchant id.
     */
    @XmlElement(name = "LdwGatewayMrchtID")
    private String ldwGatewayMerchantId;

    /**
     * The Customer id.
     */
    @XmlElement(name = "CustomerID")
    private String customerId;

    public String getAppRefNo() {
        return appRefNo;
    }

    public void setAppRefNo(String appRefNo) {
        this.appRefNo = appRefNo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeptBusDay() {
        return deptBusDay;
    }

    public void setDeptBusDay(String deptBusDay) {
        this.deptBusDay = deptBusDay;
    }

    public String getFiLinkKey() {
        return fiLinkKey;
    }

    public void setFiLinkKey(String fiLinkKey) {
        this.fiLinkKey = fiLinkKey;
    }

    public String getFiTraceKey() {
        return fiTraceKey;
    }

    public void setFiTraceKey(String fiTraceKey) {
        this.fiTraceKey = fiTraceKey;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getTxnDateTime() {
        return txnDateTime;
    }

    public void setTxnDateTime(String txnDateTime) {
        this.txnDateTime = txnDateTime;
    }

    public String getLdwGatewayMerchantId() {
        return ldwGatewayMerchantId;
    }

    public void setLdwGatewayMerchantId(String ldwGatewayMerchantId) {
        this.ldwGatewayMerchantId = ldwGatewayMerchantId;
    }

    public String getLdwOperatorTranId() {
        return ldwOperatorTranId;
    }

    public void setLdwOperatorTranId(String ldwOperatorTranId) {
        this.ldwOperatorTranId = ldwOperatorTranId;
    }
}
