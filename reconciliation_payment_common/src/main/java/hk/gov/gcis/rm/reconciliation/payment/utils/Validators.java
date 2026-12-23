package hk.gov.gcis.rm.reconciliation.payment.utils;

import java.util.Set;

import hk.gov.gcis.rm.reconciliation.payment.exception.ValidationException;

import static hk.gov.gcis.rm.common.utils.StringUtils.isEmpty;

public class Validators {

    private static final Set<String> VALID_PAYMENT_FI_CODES = Set.of("01-PPSB", "02-BCMP", "03-BCMP", "04-BCFP", "05-BCSP");

    /**
     * Return null if valid; otherwise return error message.
     * @param paymentMethodCode
     * @param fiCode
     */
    public static void validatePaymentFiCode(String paymentMethodCode, String fiCode) throws ValidationException {
        if (isEmpty(paymentMethodCode) && isEmpty(fiCode)) {
            throw new ValidationException("Payment Method Code and FI Code are empty. Please fill in.");
            
        } else if (isEmpty(paymentMethodCode)) {
            throw new ValidationException("Payment Method Code is empty. Please fill in.");
            
        } else if (isEmpty(fiCode)) {
            throw new ValidationException("FI Code is empty. Please fill in.");
        }

        String combined = paymentMethodCode + "-" + fiCode;
        if (!VALID_PAYMENT_FI_CODES.contains(combined)) {
            throw new ValidationException("Payment Method Code or FI Code invalid: " + combined + ". Please fill in again.");
        }
    }

}
