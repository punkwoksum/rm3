package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb;

import java.io.Serial;
import java.io.Serializable;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class BatchFIImportRequest implements Serializable {

    private static final String ERR_MSG_INVALID_FI_CODE_FORMAT = "FI code must be 4 chars long and in capital letters";
    private static final String ERR_MSG_INVALID_PAYMTD_CODE_FORMAT = "Payment method code must be 2 digits long";

    @Serial
    private static final long serialVersionUID = -8736306679572444380L;

    @NotNull
    @Pattern(regexp = "^[A-Z]{4}$", message = ERR_MSG_INVALID_FI_CODE_FORMAT)
    private String fiCode;

    @NotNull
    @Pattern(regexp = "^\\d{2}$", message = ERR_MSG_INVALID_PAYMTD_CODE_FORMAT)
    private String paymentMethodCode;

    public BatchFIImportRequest() {}

    public BatchFIImportRequest(String fiCode, String paymentMethodCode) {
        this.fiCode = fiCode;
        this.paymentMethodCode = paymentMethodCode;
    }

    public String getFiCode() {
        return fiCode;
    }

    public void setFiCode(String fiCode) {
        this.fiCode = fiCode;
    }

    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    public void setPaymentMethodCode(String paymentMethodCode) {
        this.paymentMethodCode = paymentMethodCode;
    }
}
