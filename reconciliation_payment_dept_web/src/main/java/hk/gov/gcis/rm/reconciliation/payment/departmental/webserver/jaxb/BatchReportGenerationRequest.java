package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class BatchReportGenerationRequest implements Serializable {

    private static final String ERR_MSG_INVALID_FI_CODE_FORMAT = "FI code must be 4 chars long and in capital letters";
    private static final String ERR_MSG_INVALID_PAYMTD_CODE_FORMAT = "Payment method code must be 2 digits long";
    private static final String ERR_MSG_INVALID_DATE_FORMAT = "Date must be in the format dd/MM/yyyy";
    
    @Serial
    private static final long serialVersionUID = 2085995508037630466L;
    
    @NotNull
    private String merchantId;

    @NotNull
    @Pattern(regexp = "^[A-Z]{4}$", message = ERR_MSG_INVALID_FI_CODE_FORMAT)
    private String fiCode;
    private String fiName;

    @Pattern(regexp = "(^\\s$)|^\\d{2}$", message = ERR_MSG_INVALID_PAYMTD_CODE_FORMAT)
    private String paymentMethodCode;
    private String paymentMethodName;
    
    @Pattern(regexp = "^\\d{2}/\\d{2}/\\d{4}$", message = ERR_MSG_INVALID_DATE_FORMAT)
    private String date1;
    @Pattern(regexp = "^\\d{2}/\\d{2}/\\d{4}$", message = ERR_MSG_INVALID_DATE_FORMAT)
    private String date2;
    @Pattern(regexp = "^\\d{2}/\\d{2}/\\d{4}$", message = ERR_MSG_INVALID_DATE_FORMAT)
    private String date3;
    @Pattern(regexp = "^\\d{2}/\\d{2}/\\d{4}$", message = ERR_MSG_INVALID_DATE_FORMAT)
    private String date4;

    public BatchReportGenerationRequest() {}

    public BatchReportGenerationRequest(String merchantId, String fiCode, String fiName, 
                                        String paymentMethodCode, String paymentMethodName,
                                        String date1, String date2, String date3, String date4) {
        this.merchantId = merchantId;
        this.fiCode = fiCode;
        this.fiName = fiName;
        this.paymentMethodCode = paymentMethodCode;
        this.paymentMethodName = paymentMethodName;
        this.date1 = date1;
        this.date2 = date2;
        this.date3 = date3;
        this.date4 = date4;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public BatchReportGenerationRequest setMerchantId(String merchantId) {
        this.merchantId = merchantId;
        return this;
    }

    public String getFiCode() {
        return fiCode;
    }

    public BatchReportGenerationRequest setFiCode(String fiCode) {
        this.fiCode = fiCode;
        return this;
    }

    public String getFiName() {
        return fiName;
    }

    public BatchReportGenerationRequest setFiName(String fiName) {
        this.fiName = fiName;
        return this;
    }

    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    public BatchReportGenerationRequest setPaymentMethodCode(String paymentMethodCode) {
        this.paymentMethodCode = paymentMethodCode;
        return this;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public BatchReportGenerationRequest setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
        return this;
    }

    public String getDate1() {
        return date1;
    }

    public BatchReportGenerationRequest setDate1(String date1) {
        this.date1 = date1;
        return this;
    }

    public String getDate2() {
        return date2;
    }

    public BatchReportGenerationRequest setDate2(String date2) {
        this.date2 = date2;
        return this;
    }

    public String getDate3() {
        return date3;
    }

    public BatchReportGenerationRequest setDate3(String date3) {
        this.date3 = date3;
        return this;
    }

    public String getDate4() {
        return date4;
    }

    public BatchReportGenerationRequest setDate4(String date4) {
        this.date4 = date4;
        return this;
    }
}
