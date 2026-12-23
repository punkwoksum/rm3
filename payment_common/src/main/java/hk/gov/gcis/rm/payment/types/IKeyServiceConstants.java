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
package hk.gov.gcis.rm.payment.types;

/**
 * Key services constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2017/05/08 09:16:47  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.4.2.1  2017/04/03 01:10:44  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.4  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.3  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/06/08 04:09:33  alexis
 * <br/>Revise Payment Source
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
public interface IKeyServiceConstants { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
  /**
   * Password usage type constants
   */
	public static final String PASSWORD_USAGE_TYPE = "scopes"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * XML Signature verification next actor constants
   */
	public static final String XML_SIGNATURE_VERIFICATION_NEXT_ACTOR = "http://schemas.xmlsoap.org/soap/actor/next"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * XML Signature namespace constants
   */
	public static final String XML_SIGNATURE_NAMESPACE = "ds"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * PSDO signature identifier constants
   */
	public static final String PSDO_SIGNATURE_ID = "PSDOSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * PSDR signature identifier constants
   */
	public static final String PSDR_SIGNATURE_ID = "PSDRSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	
	/**
   * PAR - payment authorization response signature identifier constants
   */
	public static final String PAR_SIGNATURE_ID 			         = "PARSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	
	
	/**
	 * Void response signature identifier constants
	 */
	public static final String VOID_SIGNATURE_ID 			         = "VOIDSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>	
	
	/**
	 * FPS Order response signature identifier constants
	 */
	public static final String FPSOR_SIGNATURE_ID 			         = "FPSORSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
	/**
	 * LDW Order response signature identifier constants
	 */
	public static final String LDWOR_SIGNATURE_ID 			         = "LDWORSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

	/**
	 * Cancel response signature identifier constants
	 */
	public static final String CANCEL_SIGNATURE_ID 			         = "CANCELSignatureID"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

}
