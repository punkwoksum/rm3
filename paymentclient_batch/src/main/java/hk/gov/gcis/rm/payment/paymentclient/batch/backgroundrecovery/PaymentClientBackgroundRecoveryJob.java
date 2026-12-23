package hk.gov.gcis.rm.payment.paymentclient.batch.backgroundrecovery;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.BackgroundRecoveryDelegate;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PaymentClientBackgroundRecoveryJob {

    private static Log logger = LogFactory.getLog(PaymentClientBackgroundRecoveryJob.class);

    private static final int ARG_PROPERTIES_INDEX = 1;

    private BackgroundRecoveryDelegate backgroundRecoveryDelegate;
    private Properties properties;
    private String propertiesFile;

    public static void main(String[] args) throws Exception {
        PaymentClientBackgroundRecoveryJob app = new PaymentClientBackgroundRecoveryJob();
        logger.info("PaymentClientBackgroundRecoveryJob -- BEGIN");

        try {
            app.init(args);
            app.runBatchJob();
        } catch (Exception ex) {
            logger.error("Exception caught at PaymentClientBackgroundRecoveryJob.main()", ex);
            System.exit(1);
        }
        logger.info("PaymentClientBackgroundRecoveryJob -- END");
        System.exit(0);
    }

    private void init(String[] args) throws Exception {
        if (args.length < ARG_PROPERTIES_INDEX) {
            logger.error("Usage : java " + this.getClass().getName() + " [propertiesFile] ");
            System.exit(-1);
        }

        propertiesFile = args[0];

        logger.info("Input parameters: [propertiesFile: " + propertiesFile + "] ");

        properties = EncryptedPropertiesUtils.loadPropertiesFile(propertiesFile);
    }

    private void runBatchJob() throws Exception {
        backgroundRecoveryDelegate = new BackgroundRecoveryDelegate(properties);

        backgroundRecoveryDelegate.enquirePaymentStatusFromPaymentServer();
    }
}
