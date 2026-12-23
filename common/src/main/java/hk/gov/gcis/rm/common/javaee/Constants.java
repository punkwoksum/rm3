/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.javaee;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Constants applicable to both application server and web server.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3><br/>
 * <p>
 * $Log$
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class Constants {
  //public constant(s) -- BEGIN
  /**
   * Global context name.
   */
  public static final String GLOBAL_CONTEXT_NAME = "java:global";

  /**
   * Application context name.
   */
  public static final String APPLICATION_CONTEXT_NAME = "java:app";

  /**
   * Module context name.
   */
  public static final String MODULE_CONTEXT_NAME = "java:module";

  /**
   * Component context name.
   */
  public static final String COMPONENT_CONTEXT_NAME = "java:comp";

  /**
   * Context name separator.
   */
  public static final String CONTEXT_NAME_SEPARATOR = "/";

  /**
   * Environment subcontext name.
   */
  public static final String ENVIRONMENT_SUBCONTEXT_NAME = "env";

  /**
   * Component environment context name.
   */
  public static final String COMPONENT_ENVIRONMENT_CONTEXT_NAME = COMPONENT_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + ENVIRONMENT_SUBCONTEXT_NAME;

  /**
   * JDBC subcontext name.
   */
  public static final String JDBC_SUBCONTEXT_NAME = "jdbc";

  /**
   * Component environment JDBC context name.
   */
  public static final String COMPONENT_ENVIRONMENT_JDBC_CONTEXT_NAME = COMPONENT_ENVIRONMENT_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + JDBC_SUBCONTEXT_NAME;

  /**
   * Persistence subcontext name.
   */
  public static final String PERSISTENCE_SUBCONTEXT_NAME = "persistence";

  /**
   * Component environment persistence context name.
   */
  public static final String COMPONENT_ENVIRONMENT_PERSISTENCE_CONTEXT_NAME = COMPONENT_ENVIRONMENT_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + PERSISTENCE_SUBCONTEXT_NAME;

  /**
   * Default EJB module name suffix.
   */
  public static final String DEFAULT_EJB_MODULE_NAME_SUFFIX = "_ejb";

  /**
   * Common module name.
   */
  public static final String GCIS_RM_COMMON_MODULE_NAME = "gcis_rm_common";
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
