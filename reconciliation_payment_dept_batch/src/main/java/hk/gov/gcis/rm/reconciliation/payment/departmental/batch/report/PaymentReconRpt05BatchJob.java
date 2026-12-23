package hk.gov.gcis.rm.reconciliation.payment.departmental.batch.report;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.xml.XsltTransformer;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.ReportGeneratorDelegate;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

public class PaymentReconRpt05BatchJob {

	private static Log logger   = LogFactory.getLog( PaymentReconRpt05BatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 10;
    
    private static final String DF_YYYYMMDD = "yyyyMMdd";
    private static final String DF_DDMMYYYY = "dd/MM/yyyy";

	private ReportGeneratorDelegate reportGeneratorDelegate;
	private Properties 				properties;

	private String    propertiesFile ;
	private String    merchantID ;
	private String    paymentMtdCode ;
	private String    paymentMethodName ;
	private String    fiCode ;
	private String    fiName ;
	private String    txDateFrom ;
	private String    txDateTo ;
	private String    updateDateFrom ;
	private String    updateDateTo ;

	public static void main(String[] args) throws Exception {

		PaymentReconRpt05BatchJob app = new PaymentReconRpt05BatchJob();

		logger.info ("PaymentReconRpt05BatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to generate report [reconRpt05]. ", ex);
			System.exit(1);
		}
		logger.info ("PaymentReconRpt05BatchJob -- END");
		System.exit(0);

	}

	private void init ( String[] args ) throws Exception {
		if (args.length < ARG_PROPERTIES_INDEX) {
			logger.error ("Usage : java "+ this.getClass().getName() +
				" [propertiesFile] [merchantID] [paymentMtdCode] [paymentMethodName] [fiCode] [fiName] [txDateFrom (dd/MM/yyyy)] [txDateTo (dd/MM/yyyy)] [updateDateFrom (dd/MM/yyyy)] [updateDateTo (dd/MM/yyyy)] "
			);

			System.exit(-1);
		}

		propertiesFile 		= args[0];
		merchantID 		    = args[1];
		paymentMtdCode 	= args[2];
		paymentMethodName 	= args[3];
		fiCode 				= args[4];
		fiName 				= args[5];
		txDateFrom 			= args[6];
		txDateTo            = args[7];
		updateDateFrom      = args[8];
		updateDateTo        = args[9];

    properties          = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);

		logger.info( "Report parameter for [reconRpt05] : [propertiesFile: " + propertiesFile + "], " +
				" [merchantID: " + merchantID + "], " +
				" [paymentMtdCode: " + paymentMtdCode + "], " +
				" [paymentMethodName: " + paymentMethodName + "], " +
				" [fiCode: " + fiCode + "], " +
				" [fiName: " + fiName + "], " +
				" [txDateFrom: " + txDateFrom + "], " +
				" [txDateTo: " + txDateTo + "], " +
				" [updateDateFrom: " + updateDateFrom + "], " +
				" [updateDateTo: " + updateDateTo + "] "
		);
	}


	private void runBatchJob () throws Exception {

		logger.info ("Start generating report [reconRpt05]");

		Criteria criteria = new Criteria();
		criteria.setMerchantID(merchantID);
		criteria.setPaymentMethodCode(paymentMtdCode);
		criteria.setPaymentMethodName(paymentMethodName);
		criteria.setFiCode(fiCode);
		criteria.setFiName(fiName);
        criteria.setTxDateFrom(txDateFrom);
        criteria.setTxDateTo(txDateTo);
        criteria.setUpdateDateFrom(updateDateFrom);
        criteria.setUpdateDateTo(updateDateTo);

		reportGeneratorDelegate = new ReportGeneratorDelegate(properties);

		Document document   = reportGeneratorDelegate.generatePaymentReconRpt05Report (criteria);

		String rootPath     = (String)properties.get(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
		String htmlRpt      = (String)properties.get(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
		String xmlData      = (String)properties.get(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
		String htmlTemplate = (String)properties.get(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
		String rptPrefix    = IReportConstants.RPTRECON05_ID.toLowerCase();
		String uniqueID     = new SimpleDateFormat("yyyyMMddHHmmss").format ( new Date() );

    String txDateRange  = "";
    if (!"".equals(txDateFrom) && !"".equals(txDateTo))
    	txDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateFrom)) + "-"
			+ new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateTo)) + "-";

    String updateDateRange = "";
    if (!"".equals(updateDateFrom) && !"".equals(updateDateTo))
    	updateDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(updateDateFrom)) + "-"
			+ new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(updateDateTo)) + "-";

		String rptName      = new String(rptPrefix + "-"
			+ fiCode + "-" + paymentMtdCode + "-" + merchantID + "-"
			+ txDateRange	+ updateDateRange
			+ uniqueID).toUpperCase();

		String htmlRptPath  =
			FileUtils.getFileFullPath(rootPath,
					htmlRpt, rptName + ".html", true);

		String xmlDataPath  =
			FileUtils.getFileFullPath(rootPath,
					xmlData, rptName + ".xml", true);

		String htmlTemplatePath =
			FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

		if (!new File(htmlTemplatePath).exists()) {
			throw new Exception ("XSLT stylesheet location [" + htmlTemplatePath + "] does not exists");
		}

		//save a copy of xml and html rpt
		ByteArrayOutputStream xmlOut = new ByteArrayOutputStream(8192);
		XmlUtils.printXMLToStream(document, xmlOut);
		xmlOut.writeTo( new FileOutputStream(xmlDataPath) );
		xmlOut.flush();
		xmlOut.close();

		ByteArrayOutputStream htmlOut = new ByteArrayOutputStream(8192);
		XsltTransformer.transform( htmlOut, document, htmlTemplatePath );
		htmlOut.writeTo( new FileOutputStream(htmlRptPath) );
		htmlOut.flush();
		htmlOut.close();

		logger.info ("Generate report [reconRpt05] successfully ");
		logger.info ("Please find the html report in [" + htmlRptPath + "]");
		logger.info ("Please find the xml report in [" + xmlDataPath + "]");

	}

}
