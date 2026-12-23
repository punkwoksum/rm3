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

/**
 * Utility to perform formatting of Transaction Reference Number.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2007/01/22 09:20:15  stanley
 * <br/>fix TRN format
 * <br/>
 * <br/>Revision 1.1  2007/01/04 11:02:49  stanley
 * <br/>no message
 * <br/>
 * <br/>Revision 1.9  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public final class TRNFormatter {

  /**
   * BCD Guide Transaction Reference Number (TRN) Length.
   */
  public static final int TRANSACTION_REFERENCE_NUMBER_LEN = 16; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
  private TRNFormatter() {}

  /**
   * Retrieve the display format of Transaction Reference Number (TRN). 
   * The expected length of the TRN is TRANSACTION_REFERENCE_NUMBER_LEN.
   *
   * @param tranRefNum Transaction Reference Number (AAAYYMMDDS999999)
   * @return The formatted Transaction Reference Number (AAAY YMMD DS99 9999) is returned
   */
  public static String getDisplayFormat(String tranRefNum) {
    if (tranRefNum != null && tranRefNum.length() == TRANSACTION_REFERENCE_NUMBER_LEN) {
      return tranRefNum.substring(0, 4) + " " //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
        + tranRefNum.substring(4, 8) + " " //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
        + tranRefNum.substring(8, 12) + " " //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
        + tranRefNum.substring(12, 16);
    } else {
      return tranRefNum;
    }
  }
			
}

