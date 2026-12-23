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
package hk.gov.gcis.rm.reconciliation.payment.portal.appserver;

/**
 * Payment reconciliation constants used in application layer.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/29 06:06:17  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:53:22  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/11 12:28:10  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/09 08:09:20  alexis
 * <br/>Revise payment recon source
 * <br/>
 * <br/>Revision 1.2  2006/06/09 08:02:12  alexis
 * <br/>Revise payment recon source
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

	//DAO Name
	/**
	 * PSDR exporter data access object name.
	 */
	public static final String PSDR_EXPORTER_DAO_NAME  = "PSDR_EXPORTER"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * Payment reconciliation module name.
   */
  public static final String GCIS_RM_PAYMENT_RECONCILIATION_PORTAL_MODULE_NAME = "gcis_rm_paymentrecon-portal";

	private AppConstants() {

	}

}
