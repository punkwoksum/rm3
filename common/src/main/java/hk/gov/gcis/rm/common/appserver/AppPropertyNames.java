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
package hk.gov.gcis.rm.common.appserver;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.utils.CommonPropertyNames;

//import module package(s) -- END

/**
 * Commonly used web-tier property names of common framework, used by Reference Modules.
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/11/06 10:35:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/10/24 09:52:37  gary
 * <br/>Add JNDI_PREFIX
 * <br/>
 * <br/>Revision 1.7  2006/07/11 08:28:39  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:08  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/05 07:41:21  gary
 * <br/>Fix formatting
 * <br/>
 * <br/>Revision 1.4  2006/05/29 02:59:41  gary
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
public class AppPropertyNames extends CommonPropertyNames { //$IGN_Provide_private_default_constructor_in_utility_classes$<working as intended>
  //public constant(s) -- BEGIN
	
  /**
   * Property key name in common_app.properties. 
   */
  public static final String SCHEDULER_DAO_NAME_PROPERTY = "SCHEDULER_DAO_NAME";

  /**
   * Property key name in common_app.properties.
   */
  public static final String SEQUENCE_GENERATOR_DAO_NAME_PROPERTY = "SEQUENCE_GENERATOR_DAO_NAME";

  /**
   * Property key name in common_app.properties.
   */
  public static final String JUG_ETHERNET_ADDRESS_NAME_PROPERTY = "JUG_ETHERNET_ADDRESS_NAME";
	
  /**
   * Property key name in common_app.properties.
   * This key is used as a prefix to the JNDI tree to allow different prefix
   * for reference module EJBs.  If two applications (EARs) are deployed under same server 
   * instance, with each EAR deploying the same reference module EJB in duplication, 
   * then there will be a naming conflict.
   * 
   * This key is used to separate the JNDI sub-tree, allowing different EAR to refer to
   * their own EJBs under their own sub-tree specified by this key.  
   * 
   * This key is duplicated in hk.gov.gcis.rm.common.webserver.WebPropertyNames#JNDI_PREFIX_NAME_PROPERTY
   */
  public static final String JNDI_PREFIX_NAME_PROPERTY = "JNDI_PREFIX_NAME";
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
