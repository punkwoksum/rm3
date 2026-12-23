/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/**
 * Utility to perform formatting of payment amount.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/10/13 06:45:44  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/05 02:26:16  alexis
 * <br/>Add merchant ID
 * <br/>
 * <br/>Revision 1.6  2006/08/29 11:00:05  alexis
 * <br/>Add thousand separator for payment amount
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:09:34  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:35  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public final class PaymentAmountFormatter {

    private PaymentAmountFormatter() {
    }

    /**
     * Payment amount format used.
     */
    private static final String AMOUNT_FORMAT = "#,##0.00";

    private static final BigDecimal multiplier = BigDecimal.valueOf(100);

    /**
     * Retrieve the display format of payment amount.
     * <p>
     *
     * @param amount Payment amount in type double
     * @return The formatted payment amount is returned
     */
    public static String getDisplayFormat(double amount) {
        return new DecimalFormat(AMOUNT_FORMAT).format(amount / 100);
    }

    /**
     * Retrieve the display format of payment amount.
     * <p>
     *
     * @param amount Multiplied payment amount in type integer (note that the amount is multiplied by 100)
     * @return The formatted payment amount is returned
     */
    public static String getDisplayFormat(long amount) {
        return new DecimalFormat(AMOUNT_FORMAT).format(amount / 100.0);
    }

    /**
     * Retrieve the display format of payment amount.
     * <p>
     *
     * @param amount Multiplied payment amount in type string (note that the amount is multiplied by 100)
     * @return The formatted payment amount is returned
     */
    public static String getDisplayFormat(String amount) {
        return new DecimalFormat(AMOUNT_FORMAT).format(Double.parseDouble(amount) / 100);
    }

    public static String displayCentsInDollars(long amount) {
        return new DecimalFormat(AMOUNT_FORMAT).format(toDollars(amount));
    }

    /**
     * Retrieve the original payment amount.
     * <p>
     *
     * @param amount Multiplied payment amount in integer (note that the amount is multiplied by 100)
     * @return Original payment amount is returned
     */
    public static BigDecimal toDollars(long amount) {
        return new BigDecimal(amount).divide(multiplier, 2, RoundingMode.HALF_UP);
    }

    /**
     * Retrieve the multiplied payment amount.
     * <p>
     *
     * @param amount Original payment amount in double
     * @return Multiplied (x100) payment amount is returned
     */
    public static int getMultipliedPaymentAmount(double amount) {
        BigDecimal bd1 = BigDecimal.valueOf(amount);
        bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
        BigDecimal bd2 = new BigDecimal(100);
        bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
        bd1 = bd1.multiply(bd2);

        return bd1.intValue();
    }

    /**
     * Retrieve the original payment amount.
     * <p>
     *
     * @param amount Multiplied payment amount in integer (note that the amount is multiplied by 100)
     * @return Original payment amount is returned
     */
    public static double getOriginalPaymentAmount(long amount) {
        BigDecimal bd1 = BigDecimal.valueOf(amount);
        bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
        BigDecimal bd2 = new BigDecimal(100);
        bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
        bd1 = bd1.divide(bd2, RoundingMode.HALF_UP);

        return bd1.doubleValue();
    }

}

