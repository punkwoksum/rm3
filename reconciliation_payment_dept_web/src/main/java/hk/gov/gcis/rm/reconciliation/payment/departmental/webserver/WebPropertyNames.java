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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver;

/**
 * Payment reconciliation property keys used in web layer.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2006/10/13 06:52:59  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/07/11 12:23:30  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:14  alexis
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
public class WebPropertyNames {

	/**
	 * Report root path property.
	 */
	public final static String REPORT_ROOT_PATH_PROPERTY      = "REPORT_ROOT_PATH"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Report html report path property.
	 */
	public final static String REPORT_HTML_RPT_PROPERTY       = "REPORT_HTML_RPT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Report xml data path property.
	 */
	public final static String REPORT_XML_DATA_PROPERTY       = "REPORT_XML_DATA"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Report html template path property.
	 */
	public final static String REPORT_HTML_TEMPLATE_PROPERTY  = "REPORT_HTML_TEMPLATE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	private WebPropertyNames() {
		
	}
}
