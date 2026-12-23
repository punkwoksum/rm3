package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb;

import java.io.Serial;
import java.io.Serializable;

public class GenericReportCriteria implements Serializable {

    @Serial
    private static final long serialVersionUID = -6735846347071080751L;
    
    private final String merchantId;
    
    private final String fiCode;
    private final String fiName;
    
    private final String paymentMethodCode;
    private final String paymentMethodName;
    
    private final String date1;
    private final String date2;
    private final String date3;
    private final String date4;

    GenericReportCriteria(ReportCriteriaBuilder reportCriteriaBuilder) {
        this.merchantId = reportCriteriaBuilder.merchantId;
        this.fiCode = reportCriteriaBuilder.fiCode;
        this.fiName = reportCriteriaBuilder.fiName;
        this.paymentMethodCode = reportCriteriaBuilder.paymentMethodCode;
        this.paymentMethodName = reportCriteriaBuilder.paymentMethodName;
        this.date1 = reportCriteriaBuilder.date1;
        this.date2 = reportCriteriaBuilder.date2;
        this.date3 = reportCriteriaBuilder.date3;
        this.date4 = reportCriteriaBuilder.date4;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public String getFiCode() {
        return fiCode;
    }

    public String getFiName() {
        return fiName;
    }

    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public String getDate1() {
        return date1;
    }

    public String getDate2() {
        return date2;
    }

    public String getDate3() {
        return date3;
    }

    public String getDate4() {
        return date4;
    }

    public static ReportCriteriaBuilder builder() {
        return new ReportCriteriaBuilder();
    }

    public static class ReportCriteriaBuilder {
        
        private String merchantId;
        
        private String fiCode;
        private String fiName;
        
        private String paymentMethodCode;
        private String paymentMethodName;
        
        private String date1;
        private String date2;
        private String date3;
        private String date4;

        public ReportCriteriaBuilder merchantId(String merchantId) {
            this.merchantId = merchantId;
            return this;
        }

        public ReportCriteriaBuilder fiCode(String fiCode) {
            this.fiCode = fiCode;
            return this;
        }

        public ReportCriteriaBuilder fiName(String fiName) {
            this.fiName = fiName;
            return this;
        }

        public ReportCriteriaBuilder paymentMethodCode(String paymentMethodCode) {
            this.paymentMethodCode = paymentMethodCode;
            return this;
        }

        public ReportCriteriaBuilder paymentMethodName(String paymentMethodName) {
            this.paymentMethodName = paymentMethodName;
            return this;
        }

        public ReportCriteriaBuilder date1(String date1) {
            this.date1 = date1;
            return this;
        }

        public ReportCriteriaBuilder date2(String date2) {
            this.date2 = date2;
            return this;
        }

        public ReportCriteriaBuilder date3(String date3) {
            this.date3 = date3;
            return this;
        }

        public ReportCriteriaBuilder date4(String date4) {
            this.date4 = date4;
            return this;
        }

        public GenericReportCriteria build() {
            return new GenericReportCriteria(this);
        }
    }
}
