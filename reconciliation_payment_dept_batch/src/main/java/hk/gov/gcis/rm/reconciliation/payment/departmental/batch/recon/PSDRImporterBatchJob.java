package hk.gov.gcis.rm.reconciliation.payment.departmental.batch.recon;

import java.util.Properties;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.PSDRImporterDelegate;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class PSDRImporterBatchJob {

	private static Log logger   = LogFactory.getLog( PSDRImporterBatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 1;

	private PSDRImporterDelegate    psdrImporterDelegate;
	private Properties 				properties;

	private String    propertiesFile ;

	public static void main(String[] args) throws Exception {

		PSDRImporterBatchJob app = new PSDRImporterBatchJob();

		logger.info ("PSDRImporterBatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to import PSDR records ", ex);
			System.exit(1);
		}
		logger.info ("PSDRImporterBatchJob -- END");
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

		logger.info ("Start importing PSDR records");

		psdrImporterDelegate = new PSDRImporterDelegate(properties);
		psdrImporterDelegate.importPSDR();

		logger.info ("Import PSDR records successfully ");

	}

}
