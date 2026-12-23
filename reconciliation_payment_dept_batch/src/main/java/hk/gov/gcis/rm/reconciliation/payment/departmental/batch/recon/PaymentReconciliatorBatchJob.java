package hk.gov.gcis.rm.reconciliation.payment.departmental.batch.recon;

import java.util.Properties;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.PaymentReconciliatorBatchJobDelegate;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PaymentReconciliatorBatchJob {

	private static Log logger   = LogFactory.getLog( PaymentReconciliatorBatchJob.class );

	private static final int    ARG_PROPERTIES_INDEX = 3;


	private Properties 				     properties;

	private String    propertiesFile ;
	private String    paymentMethodCode ;
	private String    fiCode ;

	public static void main(String[] args) throws Exception {

		PaymentReconciliatorBatchJob app = new PaymentReconciliatorBatchJob();

		logger.info ("PaymentReconciliatorBatchJob -- BEGIN");

		try {
			app.init(args);
			app.runBatchJob();
		} catch (Exception ex) {
			logger.error ("Fail to perform payment reconciliation ", ex);
			System.exit(1);
		}
		logger.info ("PaymentReconciliatorBatchJob -- END");
		System.exit(0);

	}

	private void init ( String[] args ) throws Exception {
		if (args.length < ARG_PROPERTIES_INDEX) {
			logger.error ("Usage : java "+ this.getClass().getName() +
				" [propertiesFile] [paymentMethodCode] [fiCode] "
			);

			System.exit(-1);
		}

		propertiesFile 		= args[0];
		paymentMethodCode 	= args[1];
		fiCode 				= args[2];

    properties          = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);

		logger.info( "Input parameter [propertiesFile: " + propertiesFile + "], " +
				" [paymentMethodCode: " + paymentMethodCode + "], " +
				" [fiCode: " + fiCode + "] "
		);
	}


	private void runBatchJob () throws Exception {

		PaymentReconciliatorBatchJobDelegate	delegate = new PaymentReconciliatorBatchJobDelegate(properties);
		logger.info ("Start importing FI records");
		delegate.importFIReconFile(paymentMethodCode, fiCode);
		logger.info ("Import FI records successfully ");

		logger.info ("Start perform payment reconciliation");
		delegate.performPaymentReconciliation(paymentMethodCode, fiCode);
		logger.info ("Perform payment reconciliation successfully ");
	}

}
