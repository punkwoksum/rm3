package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import hk.gov.gcis.rm.common.logging.Logger;

import static hk.gov.gcis.rm.keyservice.appserver.AppPropertyNames.PROPERTY_NAME_PASSWORD_OPERATIONS_EJB_REMOTE_JNDI_NAME;

import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations;

import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

import java.util.Arrays;
import java.util.Properties;

import javax.naming.InitialContext;
import jakarta.transaction.UserTransaction;

/**
 * The Class Password required FI file handler.
 */
public abstract class PwdRequireFiFileHandler extends FiFileHandler {

    /**
     * The Constant KMU_PASSPHRASE_USAGE.
     */
    public static final String KMU_PASSPHRASE_USAGE = "paymentRecon";

    /**
     * The Constant logger.
     */
    private static final Logger logger = Logger.getLogger(PwdRequireFiFileHandler.class);

    /**
     * Instantiates a new password require FI file handler.
     *
     * @param runtimeProperties the runtime properties
     * @param utx               the user transaction
     * @param paymentMethodCode the payment method code
     * @param fiCode            the FI code
     * @throws Exception the exception
     */
    public PwdRequireFiFileHandler(Properties runtimeProperties, UserTransaction utx, String paymentMethodCode, String fiCode) throws Exception {
        super(runtimeProperties, utx, paymentMethodCode, fiCode);
        logger.logDebug("success to call PwdRequireFiFileHandler()");
    }

    /**
     * Gets the private key password.
     *
     * @param passphraseId the pass phase identity
     * @return the private key password
     */
    public String getPrivateKeyPassword(String passphraseId) {
        String returnValue = null;

        logger.logDebug("==>PwdRequrieFiFileHandler.getPrivateKeyPassword(" + passphraseId + ")");
        logger.logDebug("call KMU to get password entry: " + passphraseId.trim() + ", usage: " + KMU_PASSPHRASE_USAGE);

        InitialContext context = null;
        try {
            context = new InitialContext(getRuntimeProperties());
            String pwdOpsJNDIName = getRuntimeProperties().getProperty(PROPERTY_NAME_PASSWORD_OPERATIONS_EJB_REMOTE_JNDI_NAME,
                                                                       GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME +
                                                                       CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME +
                                                                       DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR +
                                                                       "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations");

            IPasswordOperations m_pwdOp = (IPasswordOperations) context.lookup(pwdOpsJNDIName);
            char[] pwdFromKMU = m_pwdOp.retrieve(passphraseId.trim(), KMU_PASSPHRASE_USAGE);
            char[] tempPwd = new char[pwdFromKMU.length];
            
            try {
                logger.logDebug("found password in kmu");
                System.arraycopy(pwdFromKMU, 0, tempPwd, 0, pwdFromKMU.length);
                returnValue = new String(tempPwd);

            } finally {
                Arrays.fill(tempPwd, ' ');
            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.logError("can't get password from KMU");

        } finally {
            try {
                if (context != null) {
                    context.close();
                }

            } catch (Exception ignore) {}
        }

        logger.logDebug("<==PwdRequrieFiFileHandler.getPrivateKeyPassword");
        return returnValue;
    }
}
