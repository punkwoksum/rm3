/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver;

/**
 * Payment reconciliation constants used in application layer.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2011/08/29 03:18:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.7.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:52:40  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/08/30 03:05:21  alexis
 * <br/>Add report rptrecon-r06
 * <br/>
 * <br/>Revision 1.5  2006/07/11 12:04:50  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/09 08:10:16  alexis
 * <br/>Revise payment recon source
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:34  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class AppConstants {

	/**
	 * PSDO data access object name.
	 */
	public static final String PSDR_DAO_NAME                     = "PSDR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Fi file detail data access object name.
	 */
	public static final String FI_FILE_DETAIL_DAO_NAME           = "FI_FILE_DETAIL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Payment reconciliation data access object name.
	 */
	public static final String PAYMENT_RECON_DAO_NAME            = "PAYMENT_RECON"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Common payment reconciliation data access object name.
	 */
	public static final String PAYMENT_RECON_COMMON_DAO_NAME     = "PAYMENT_RECON_COMMON"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 01 data access object name.
	 */
	public static final String RPT01_DAO_NAME                    = "RPT01"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 02 data access object name.
	 */
	public static final String RPT02_DAO_NAME     		         = "RPT02"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 03 data access object name.
	 */
	public static final String RPT03_DAO_NAME                    = "RPT03"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 04 data access object name.
	 */
	public static final String RPT04_DAO_NAME                    = "RPT04"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 05 data access object name.
	 */
	public static final String RPT05_DAO_NAME                    = "RPT05"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 06 data access object name.
	 */
	public static final String RPT06_DAO_NAME                    = "RPT06"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 07 data access object name.
	 */
	public static final String RPT07_DAO_NAME                    = "RPT07"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Report 08 data access object name.
	 */
	public static final String RPT08_DAO_NAME                    = "RPT08"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment reconciliation module name.
   */
  public static final String GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME = "gcis_rm_paymentrecon-dept";

	private AppConstants() {

	}
}
