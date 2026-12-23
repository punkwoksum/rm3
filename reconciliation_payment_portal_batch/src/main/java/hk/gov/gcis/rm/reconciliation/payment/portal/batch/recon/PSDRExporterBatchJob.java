package hk.gov.gcis.rm.reconciliation.payment.portal.batch.recon;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.reconciliation.payment.portal.webserver.delegate.PSDRExporterDelegate;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class PSDRExporterBatchJob {

	private static Log logger   = LogFactory.getLog( PSDRExporterBatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 1;

	private PSDRExporterDelegate    psdrExporterDelegate;
	private Properties 				properties;

	private String    propertiesFile ;

	public static void main(String[] args) throws Exception {

		PSDRExporterBatchJob app = new PSDRExporterBatchJob();

		logger.info ("PSDRExporterBatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to export PSDR records ", ex);
			System.exit(1);
		}
		logger.info ("PSDRExporterBatchJob -- END");
		System.exit(0);

	}

	private void init ( String[] args ) throws Exception {
		if (args.length < ARG_PROPERTIES_INDEX) {
			logger.error ("Usage : java "+ this.getClass().getName() +
				" [propertiesFile] "
			);

			System.exit(-1);
		}

		propertiesFile 		= args[0];

    properties          = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);

		logger.info( "Input parameter : [propertiesFile: " + propertiesFile + "] " );
	}


	private void runBatchJob () throws Exception {

		psdrExporterDelegate = new PSDRExporterDelegate(properties);

		logger.info ("Start exporting PSDR records ");

		psdrExporterDelegate.exportPSDR();

		logger.info ("Export PSDR records successfully ");

		logger.info ("Start sending PSDR records ");

		psdrExporterDelegate.sendPSDR();

		logger.info ("Send PSDR records successfully ");

	}

}
