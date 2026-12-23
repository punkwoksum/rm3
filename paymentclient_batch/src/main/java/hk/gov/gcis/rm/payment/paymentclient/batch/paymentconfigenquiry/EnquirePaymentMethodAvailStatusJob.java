package hk.gov.gcis.rm.payment.paymentclient.batch.paymentconfigenquiry;

import hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils;
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.PaymentConfigEnquiryDelegate;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;

import java.util.Properties;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class EnquirePaymentMethodAvailStatusJob {

    private static Log logger = LogFactory.getLog(EnquirePaymentMethodAvailStatusJob.class);

    private static final int ARG_PROPERTIES_INDEX = 1;

    private PaymentConfigEnquiryDelegate paymentConfigEnquiryDelegate;
    private Properties properties;
    private String propertiesFile;

    public static void main(String[] args) throws Exception {
        EnquirePaymentMethodAvailStatusJob app = new EnquirePaymentMethodAvailStatusJob();
        logger.info("EnquirePaymentMethodAvailStatusJob -- BEGIN");

        try {
            app.init(args);
            app.runBatchJob();
        } catch (Exception ex) {
            logger.error("Exception caught at EnquirePaymentMethodAvailStatusJob.main()", ex);
            System.exit(1);
        }
        logger.info("EnquirePaymentMethodAvailStatusJob -- END");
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
        paymentConfigEnquiryDelegate = new PaymentConfigEnquiryDelegate(properties);

        List paymentMethodAvailStatusInfoList = paymentConfigEnquiryDelegate.enquirePaymentMethodAvailStatus();

        if (paymentMethodAvailStatusInfoList != null) {
            for (int j = 0; j < paymentMethodAvailStatusInfoList.size(); j++) {
                if (j == 0) {
                    logger.info("=== Payment Method Available Status Info ===");
                }
                PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo = (PaymentMethodAvailStatusInfo) paymentMethodAvailStatusInfoList.get(j);
                logger.info("Result " + (j + 1) + " : " + paymentMethodAvailStatusInfo.getPaymentMethodCode() + "," +
                            paymentMethodAvailStatusInfo.getFiCode() + "," + paymentMethodAvailStatusInfo.getActiveInd() + "," +
                            paymentMethodAvailStatusInfo.getStatusUpdateDateTime());
            } //end for
        } //end if
    }
}
