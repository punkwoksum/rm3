package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.CommonPropertyNames;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.xml.XsltTransformer;
import hk.gov.gcis.rm.payment.exception.RestfulBatchJobIllegalArgumentException;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.BatchReportGenerationRequest;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.BatchReportResult;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.GenericReportCriteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import jakarta.enterprise.context.ApplicationScoped;
import org.w3c.dom.Document;

@ApplicationScoped
public class RestfulReportGenerateDelegate extends PaymentRestBase {

    public static final String RPT_ID_01 = "rpt01";
    public static final String RPT_ID_02 = "rpt02";
    public static final String RPT_ID_03 = "rpt03";
    public static final String RPT_ID_04 = "rpt04";
    public static final String RPT_ID_05 = "rpt05";
    public static final String RPT_ID_06 = "rpt06";
    public static final String RPT_ID_07 = "rpt07";
    public static final String RPT_ID_08 = "rpt08";

    private static final SimpleDateFormat UNI_ID_SDF = new SimpleDateFormat("yyyyMMddHHmmss");
    private static final SimpleDateFormat SRC_SDF = new SimpleDateFormat("dd/MM/yyyy");
    private static final SimpleDateFormat DEST_SDF = new SimpleDateFormat("yyyyMMdd");

    public BatchReportResult doGenerate(String reportId, BatchReportGenerationRequest rptGenReq) throws Exception {
        final String APP_PROPERTIES_FILENAME = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";
        Properties properties = PropertiesUtils.loadPropertiesFile(new CommonPropertyNames().PROPERTIES_FILEPATH + APP_PROPERTIES_FILENAME);

        GenericReportCriteria criteria = GenericReportCriteria.builder()
                                                              .merchantId(rptGenReq.getMerchantId())
                                                              .fiCode(rptGenReq.getFiCode())
                                                              .fiName(rptGenReq.getFiName())
                                                              .paymentMethodCode(rptGenReq.getPaymentMethodCode())
                                                              .paymentMethodName(rptGenReq.getPaymentMethodName())
                                                              .date1(rptGenReq.getDate1())
                                                              .date2(rptGenReq.getDate2())
                                                              .date3(rptGenReq.getDate3())
                                                              .date4(rptGenReq.getDate4())
                                                              .build();

        logInfo("Start generating report [" + reportId + "]");

        Document rptDoc = generateReportDocument(reportId, criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = getRptPrefix(reportId).toLowerCase();
        
        final String rptName = prepareReportFileName(reportId, rptPrefix, criteria);

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");
        if (!new File(htmlTemplatePath).exists()) {
            throw new Exception("XSLT stylesheet location [" + htmlTemplatePath + "] does not exists");
        }

        //save a copy of XML and HTML rpt
        try (ByteArrayOutputStream xmlOut = new ByteArrayOutputStream(8192);
             ByteArrayOutputStream htmlOut = new ByteArrayOutputStream(8192)) {
            XmlUtils.printXMLToStream(rptDoc, xmlOut);
            xmlOut.writeTo(new FileOutputStream(xmlDataPath));
            XsltTransformer.transform(htmlOut, rptDoc, htmlTemplatePath);
            htmlOut.writeTo(new FileOutputStream(htmlRptPath));
        }

        logInfo("Generate report [" + reportId + "] successfully ");
        logInfo("Please find the html report in [" + htmlRptPath + "]");
        logInfo("Please find the xml report in [" + xmlDataPath + "]");

        return BatchReportResult.builder()
                                .htmlRptPath(htmlRptPath)
                                .xmlRptPath(xmlDataPath)
                                .build();
    }
    
    private Document generateReportDocument(String reportId, GenericReportCriteria criteria) throws Exception {
        ReportGeneratorDelegate delegate = new ReportGeneratorDelegate();
        return switch (reportId) {
            case RPT_ID_01 -> delegate.generatePaymentReconRpt01Report(prepareReport01Criteria(criteria));
            case RPT_ID_02 -> delegate.generatePaymentReconRpt02Report(prepareReport02Criteria(criteria));
            case RPT_ID_03 -> delegate.generatePaymentReconRpt03Report(prepareReport03Criteria(criteria));
            case RPT_ID_04 -> delegate.generatePaymentReconRpt04Report(prepareReport04Criteria(criteria));
            case RPT_ID_05 -> delegate.generatePaymentReconRpt05Report(prepareReport05Criteria(criteria));
            case RPT_ID_06 -> delegate.generatePaymentReconRpt06Report(prepareReport06Criteria(criteria));
            case RPT_ID_07 -> delegate.generatePaymentReconRpt07Report(prepareReport07Criteria(criteria));
            case RPT_ID_08 -> delegate.generatePaymentReconRpt08Report(prepareReport08Criteria(criteria));
            default -> throw new RestfulBatchJobIllegalArgumentException("Invalid reportId");
        };
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria prepareReport01Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }
        
        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());
        
        if (StringUtils.isEmpty(inputCriteria.getDate1())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentCreditDate (date1) is required");
        }
        
        criteria.setPaymentCreditDate(inputCriteria.getDate1());
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria prepareReport02Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }
        
        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());

        if (StringUtils.isEmpty(inputCriteria.getDate1())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentCreditDate (date1) is required");
        }

        criteria.setPaymentCreditDate(inputCriteria.getDate1());
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria prepareReport03Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getDate1()) || StringUtils.isEmpty(inputCriteria.getDate2())) {
            throw new RestfulBatchJobIllegalArgumentException("fiBusinessDayFrom (date1) & fiBusinessDayTo (date2) are required");
        }
        
        criteria.setFiBusDayFrom(inputCriteria.getDate1());
        criteria.setFiBusDayTo(inputCriteria.getDate2());
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria prepareReport04Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }
        
        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());
        
        if (StringUtils.isEmpty(inputCriteria.getDate1())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentCreditDate (date1) is required");
        }

        criteria.setPaymentCreditDate(inputCriteria.getDate1());
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria prepareReport05Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }

        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());

        if (!StringUtils.isEmpty(inputCriteria.getDate1()) && !StringUtils.isEmpty(inputCriteria.getDate2())) {
            criteria.setTxDateFrom(inputCriteria.getDate1());
            criteria.setTxDateTo(inputCriteria.getDate2());
        }
        
        if (!StringUtils.isEmpty(inputCriteria.getDate3()) && !StringUtils.isEmpty(inputCriteria.getDate4())) {
            criteria.setUpdateDateFrom(inputCriteria.getDate3());
            criteria.setUpdateDateTo(inputCriteria.getDate4());
        }
        return criteria;
    }
    
    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria prepareReport06Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }
        
        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());

        if (StringUtils.isEmpty(inputCriteria.getDate1()) || StringUtils.isEmpty(inputCriteria.getDate2())) {
            throw new RestfulBatchJobIllegalArgumentException("txDateFrom (date1) & txDateTo (date2) are required");
        }
        
        criteria.setTxDateFrom(inputCriteria.getDate1());
        criteria.setTxDateTo(inputCriteria.getDate2());
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria prepareReport07Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getPaymentMethodCode())) {
            throw new RestfulBatchJobIllegalArgumentException("PaymentMethodCode is required");
        }
        
        criteria.setPaymentMethodCode(inputCriteria.getPaymentMethodCode());
        criteria.setPaymentMethodName(inputCriteria.getPaymentMethodName());

        if (!StringUtils.isEmpty(inputCriteria.getDate1()) && !StringUtils.isEmpty(inputCriteria.getDate2())) {
            criteria.setTxDateFrom(inputCriteria.getDate1());
            criteria.setTxDateTo(inputCriteria.getDate2());
        }

        if (!StringUtils.isEmpty(inputCriteria.getDate3()) && !StringUtils.isEmpty(inputCriteria.getDate4())) {
            criteria.setRefundAckDateFrom(inputCriteria.getDate3());
            criteria.setRefundAckDateTo(inputCriteria.getDate4());
        }
        
        return criteria;
    }

    private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria prepareReport08Criteria(GenericReportCriteria inputCriteria)
            throws RestfulBatchJobIllegalArgumentException {
        hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria =
                new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria();
        criteria.setMerchantID(inputCriteria.getMerchantId());
        criteria.setFiCode(inputCriteria.getFiCode());
        criteria.setFiName(inputCriteria.getFiName());

        if (StringUtils.isEmpty(inputCriteria.getDate1()) || StringUtils.isEmpty(inputCriteria.getDate2())) {
            throw new RestfulBatchJobIllegalArgumentException("refundAckDateFrom (date1) & refundAckDateTo (date2) are required");
        }
        
        criteria.setRefundAckDateFrom(inputCriteria.getDate1());
        criteria.setRefundAckDateTo(inputCriteria.getDate2());
        return criteria;
    }

    /**
     * According to the EJB batch job, the final report file name contains the pattern below
     * <br/>
     * Report 3, 8 ==> no <paymentMtdCode> in file name
     * <br/>
     * Report 1, 2, 4 ==> paymentCreditDate (date1)
     * Report 3, 6, 8 ==> fiBusinessDayFrom, fiBusinessDayTo | txDateFrom, txDateTo | refundAckDateFrom, refundAckDateTo (date1, date2)
     * Report 5, 7    ==> txDateFrom & txDateTo, (updateDateFrom, updateDateTo | refundAckDateFrom, refundAckDateTo) (date1, date2, date3, date4)
     */
    private String prepareReportFileName(String reportId, String rptPrefix, GenericReportCriteria criteria) throws ParseException {
        StringBuilder strBuilder = new StringBuilder().append(rptPrefix).append("-")
                                                      .append(criteria.getFiCode()).append("-");
        
        if (!StringUtils.contains(reportId, new String[] { RPT_ID_03, RPT_ID_08 })) {
            strBuilder.append(criteria.getPaymentMethodCode()).append("-");
        }

        strBuilder.append(criteria.getMerchantId()).append("-");

        if (StringUtils.contains(reportId, new String[] { RPT_ID_01, RPT_ID_02, RPT_ID_04 })) {
            strBuilder.append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate1())));

        } else if (StringUtils.contains(reportId, new String[] { RPT_ID_03, RPT_ID_06, RPT_ID_08 })) {
            strBuilder.append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate1())));
            strBuilder.append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate2())));

        } else if (StringUtils.contains(reportId, new String[] { RPT_ID_05, RPT_ID_07 })) {
            if (!StringUtils.isEmpty(criteria.getDate1()) && !StringUtils.isEmpty(criteria.getDate2())) {
                strBuilder.append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate1()))).append("-")
                          .append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate2()))).append("-");
            }

            if (!StringUtils.isEmpty(criteria.getDate3()) && !StringUtils.isEmpty(criteria.getDate4())) {
                strBuilder.append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate3()))).append("-")
                          .append(DEST_SDF.format(SRC_SDF.parse(criteria.getDate4()))).append("-");
            }
        }
        
        strBuilder.append(UNI_ID_SDF.format(new Date()));

        return strBuilder.toString().toUpperCase();
    }
    
    private String getRptPrefix(String reportId) throws RestfulBatchJobIllegalArgumentException {
        return switch (reportId) {
            case RPT_ID_01 -> IReportConstants.RPTRECON01_ID;
            case RPT_ID_02 -> IReportConstants.RPTRECON02_ID;
            case RPT_ID_03 -> IReportConstants.RPTRECON03_ID;
            case RPT_ID_04 -> IReportConstants.RPTRECON04_ID;
            case RPT_ID_05 -> IReportConstants.RPTRECON05_ID;
            case RPT_ID_06 -> IReportConstants.RPTRECON06_ID;
            case RPT_ID_07 -> IReportConstants.RPTRECON07_ID;
            case RPT_ID_08 -> IReportConstants.RPTRECON08_ID;
            default -> throw new RestfulBatchJobIllegalArgumentException("Invalid reportId");
        };
    }
}
