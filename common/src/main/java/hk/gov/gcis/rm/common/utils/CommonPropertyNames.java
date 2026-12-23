/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang 
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.utils;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Name of properties applicable to both application server and web server.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/11/06 11:01:46  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/07/11 12:29:34  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.3  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:01:57  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class CommonPropertyNames {
	
  /**
   * Environment context name.
   */
  public static final String ENVIRONMENT_CONTEXT_NAME = "java:comp/env";
	
  /**
   * Context name separator.
   */
  public static final String CONTEXT_NAME_SEPARATOR = "/";

  /**
   * JDBC context name.
   */
  public static final String JDBC_CONTEXT_NAME = ENVIRONMENT_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "jdbc" + CONTEXT_NAME_SEPARATOR;
  //public static final String JDBC_CONTEXT_NAME = "";
	
  /**
   * EJB context name.
   */
  public static final String EJB_CONTEXT_NAME = ENVIRONMENT_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "ejb" + CONTEXT_NAME_SEPARATOR;

  /**
   * Properties file path.
   */
  public final String PROPERTIES_FILEPATH = System.getProperty("hk.gov.gcis.rm.common.PROPERTIES_FILEPATH"); //$IGN_Always_declare_instance_fields_private$<working as intended> //$IGN_Variable_names_in_uppercase_should_be_made_final$<working as intended>
	
  /**
   * Common properties file name.
   */
  public static final String COMMON_PROPERTIES_FILENAME = "COMMON_PROPERTIES_FILENAME";
	
  /**
   * Application properties file name.
   */
  public static final String APP_PROPERTIES_FILENAME = "APP_PROPERTIES_FILENAME";
	
  /**
   * Application property JNDI list.
   */
  public static final String APP_PROPERTY_JNDI_LIST = "APP_PROPERTY_JNDI_LIST";
	
  /**
   * Application properties JNDI directory.
   */
  public static final String APP_PROPERTIES_JNDI_DIR = "appProperties"; 

  /**
   * Record already modified exception message.
   */
  public static final String RECORD_ALREADY_MODIFIED_EXCEPTION_MESSAGE = "Record had been updated by others";

  /**
   * Audit user id field name.
   */
  public static final String AUDIT_USER_ID_FIELD_NAME = "userId";
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
