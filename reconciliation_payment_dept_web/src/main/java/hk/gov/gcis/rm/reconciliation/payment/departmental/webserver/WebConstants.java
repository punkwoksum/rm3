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
public class WebConstants {

	/**
	 * Report format constant.
	 */
	public final static String RPT_FORMAT       			= "RPT_FORMAT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Report name constant.
	 */
	public final static String RPT_NAME         			= "RPT_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * HTML report link constant.
	 */
	public final static String HTML_RPT_LINK    			= "HTML_RPT_LINK"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * XML report link constant.
	 */
	public final static String XML_DATA_LINK    			= "XML_DATA_LINK"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * HTML format constant.
	 */
	public final static String HTML_FORMAT      			= "html"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * XML format constant.
	 */
	public final static String XML_FORMAT       			= "xml"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Show default date flag constant.
	 */
	public final static String SHOW_DEFAULT_DATE_FLAG       = "showDefaultDateFlag"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
	 * Validate flag constant.
	 */
	public final static String VALIDATE_FLAG                = "validateFlag"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	private WebConstants() {
		
	}
}
