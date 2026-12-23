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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

public class PaymentReconRpt04BatchJob {

	private static Log logger   = LogFactory.getLog( PaymentReconRpt04BatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 7;

	private ReportGeneratorDelegate reportGeneratorDelegate;
	private Properties 				properties;

	private String    propertiesFile ;
	private String    merchantID ;
	private String    paymentMtdCode ;
	private String    paymentMethodName ;
	private String    fiCode ;
	private String    fiName ;
	private String    paymentCreditDate ;

	public static void main(String[] args) throws Exception {

		PaymentReconRpt04BatchJob app = new PaymentReconRpt04BatchJob();

		logger.info ("PaymentReconRpt04BatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to generate report [reconRpt04] ", ex);
			System.exit(1);
		}
		logger.info ("PaymentReconRpt04BatchJob -- END");
		System.exit(0);

	}

	private void init ( String[] args ) throws Exception {
		if (args.length < ARG_PROPERTIES_INDEX) {
			logger.error ("Usage : java "+ this.getClass().getName() +
				" [propertiesFile] [merchantID] [paymentMtdCode] [paymentMethodName] [fiCode] [fiName] [paymentCreditDate (dd/MM/yyyy)] "
			);

			System.exit(-1);
		}

		propertiesFile 		= args[0];
		merchantID 		    = args[1];
		paymentMtdCode 	= args[2];
		paymentMethodName 	= args[3];
		fiCode 				= args[4];
		fiName 				= args[5];
		paymentCreditDate 	= args[6];

    properties          = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);

		logger.info( "Report parameter for [reconRpt04] : [propertiesFile: " + propertiesFile + "], " +
				" [merchantID: " + merchantID + "], " +
				" [paymentMtdCode: " + paymentMtdCode + "], " +
				" [paymentMethodName: " + paymentMethodName + "], " +
				" [fiCode: " + fiCode + "], " +
				" [fiName: " + fiName + "], " +
				" [paymentCreditDate: " + paymentCreditDate + "] "
		);
	}


	private void runBatchJob () throws Exception {

		logger.info ("Start generating report [reconRpt04]");

		Criteria criteria = new Criteria();
		criteria.setMerchantID(merchantID);
		criteria.setPaymentMethodCode(paymentMtdCode);
		criteria.setPaymentMethodName(paymentMethodName);
		criteria.setFiCode(fiCode);
		criteria.setFiName(fiName);
        criteria.setPaymentCreditDate(paymentCreditDate);

		reportGeneratorDelegate = new ReportGeneratorDelegate(properties);

		Document document   = reportGeneratorDelegate.generatePaymentReconRpt04Report (criteria);

		String rootPath     = (String)properties.get(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
		String htmlRpt      = (String)properties.get(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
		String xmlData      = (String)properties.get(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
		String htmlTemplate = (String)properties.get(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
		String rptPrefix    = IReportConstants.RPTRECON04_ID.toLowerCase();
		String uniqueID     = new SimpleDateFormat("yyyyMMddHHmmss").format ( new Date() );
		String rptName      = new String(rptPrefix + "-"
			+ fiCode + "-" + paymentMtdCode + "-" + merchantID + "-"
			+ new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(paymentCreditDate)) + "-"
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

		logger.info ("Generate report [reconRpt04] successfully ");
		logger.info ("Please find the html report in [" + htmlRptPath + "]");
		logger.info ("Please find the xml report in [" + xmlDataPath + "]");

	}

}
