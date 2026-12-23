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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

public class PaymentReconRpt08BatchJob {

	private static Log logger   = LogFactory.getLog( PaymentReconRpt08BatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 6;

	private ReportGeneratorDelegate reportGeneratorDelegate;
	private Properties 				properties;

	private String    propertiesFile ;
	private String    merchantID ;
	private String    fiCode ;
	private String    fiName ;
	private String    refundAckDateFrom ;
	private String    refundAckDateTo ;


	public static void main(String[] args) throws Exception {

		PaymentReconRpt08BatchJob app = new PaymentReconRpt08BatchJob();

		logger.info ("PaymentReconRpt08BatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to generate report [reconRpt08] ", ex);
			System.exit(1);
		}
		logger.info ("PaymentReconRpt08BatchJob -- END");
		System.exit(0);

	}

	private void init ( String[] args ) throws Exception {
		if (args.length < ARG_PROPERTIES_INDEX) {
			logger.error ("Usage : java "+ this.getClass().getName() +
				" [propertiesFile] [merchantID] [fiCode] [fiName] [refundAckDateFrom (dd/MM/yyyy)] [refundAckDateTo (dd/MM/yyyy)] "
			);

			System.exit(-1);
		}

		propertiesFile 		= args[0];
		merchantID 		    = args[1];
		fiCode 				= args[2];
		fiName 				= args[3];
		refundAckDateFrom 	= args[4];
		refundAckDateTo 	= args[5];

    properties          = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);

		logger.info( "Report parameter for [reconRpt08] : [propertiesFile: " + propertiesFile + "], " +
				" [merchantID: " + merchantID + "], " +
				" [fiCode: " + fiCode + "], " +
				" [fiName: " + fiName + "], " +
				" [refundAckDateFrom: " + refundAckDateFrom + "], " +
				" [refundAckDateTo: " + refundAckDateTo + "] "
		);
	}


	private void runBatchJob () throws Exception {

		logger.info ("Start generating report [reconRpt08]");

		Criteria criteria = new Criteria();
		criteria.setMerchantID(merchantID);
		criteria.setFiCode(fiCode);
		criteria.setFiName(fiName);
        criteria.setRefundAckDateFrom(refundAckDateFrom);
        criteria.setRefundAckDateTo(refundAckDateTo);

		reportGeneratorDelegate = new ReportGeneratorDelegate(properties);

		Document document   = reportGeneratorDelegate.generatePaymentReconRpt08Report (criteria);

		String rootPath     = (String)properties.get(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
		String htmlRpt      = (String)properties.get(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
		String xmlData      = (String)properties.get(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
		String htmlTemplate = (String)properties.get(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
		String rptPrefix    = IReportConstants.RPTRECON08_ID.toLowerCase();
		String uniqueID     = new SimpleDateFormat("yyyyMMddHHmmss").format ( new Date() );
		String rptName      = new String(rptPrefix + "-"
			+ fiCode + "-" + merchantID + "-"
			+ new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(refundAckDateFrom)) + "-"
			+ new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(refundAckDateTo)) + "-"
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

		logger.info ("Generate report [reconRpt08] successfully ");
		logger.info ("Please find the html report in [" + htmlRptPath + "]");
		logger.info ("Please find the xml report in [" + xmlDataPath + "]");

	}

}
