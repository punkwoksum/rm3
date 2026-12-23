package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb;

import java.io.Serial;
import java.io.Serializable;

public class BatchReportResult implements Serializable {
    
    @Serial
    private static final long serialVersionUID = 8015156509729307270L;
    
    private String htmlRptPath;
    private String xmlDataPath;

    public BatchReportResult(BatchReportResultBuilder builder) {
        this.htmlRptPath = builder.htmlRptPath;
        this.xmlDataPath = builder.xmlDataPath;
    }

    public String getHtmlRptPath() {
        return htmlRptPath;
    }

    public BatchReportResult setHtmlRptPath(String htmlRptPath) {
        this.htmlRptPath = htmlRptPath;
        return this;
    }

    public String getXmlDataPath() {
        return xmlDataPath;
    }

    public BatchReportResult setXmlDataPath(String xmlDataPath) {
        this.xmlDataPath = xmlDataPath;
        return this;
    }
    
    public static BatchReportResultBuilder builder() {
        return new BatchReportResultBuilder();
    }
    
    public static class BatchReportResultBuilder {
        
        private String htmlRptPath;
        private String xmlDataPath;

        public BatchReportResultBuilder htmlRptPath(String htmlRptPath) {
            this.htmlRptPath = htmlRptPath;
            return this;
        }

        public BatchReportResultBuilder xmlRptPath(String xmlRptPath) {
            this.xmlDataPath = xmlRptPath;
            return this;
        }

        public BatchReportResult build() {
            return new BatchReportResult(this);
        }
    }
}
