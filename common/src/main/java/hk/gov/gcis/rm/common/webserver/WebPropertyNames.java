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
package hk.gov.gcis.rm.common.webserver;

import hk.gov.gcis.rm.common.utils.CommonPropertyNames;

/**
 * Commonly used web-tier property names of common framework, used by Reference Modules.
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2017/08/30 08:30:14  shing
 * <br/>protection against Host header attack
 * <br/>
 * <br/>Revision 1.11  2014/07/31 07:10:42  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.11  2014/03/06 01:54:10  anson
 * <br/>add properties for CSRF Filter
 * <br/>
 * <br/>Revision 1.10  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.9  2006/11/06 11:03:37  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/10/24 09:53:36  gary
 * <br/>Add JNDI_PREFIX
 * <br/>
 * <br/>Revision 1.7  2006/07/11 12:40:47  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/20 02:52:30  edmond
 * <br/>remove useless constants
 * <br/>
 * <br/>Revision 1.3  2006/06/05 12:01:36  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:13:25  gary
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
public class WebPropertyNames extends CommonPropertyNames { //$IGN_Provide_private_default_constructor_in_utility_classes$<working as intended>

	/**
	 * Scheduler session bean JNDI name property.
	 */
	public static final String SCHEDULER_SESSION_BEAN_JNDI_NAME_PROPERTY = "SCHEDULER_SESSION_BEAN_JNDI_NAME";

	/**
	 * Sequence generator session bean JNDI name property.
	 */
	public static final String SEQUENCE_GENERATOR_SESSION_BEAN_JNDI_NAME_PROPERTY = "SEQUENCE_GENERATOR_SESSION_BEAN_JNDI_NAME";

	/**
	 * File upload size error name.
	 */
	public static final String FILE_UPLOAD_SIZE_ERROR_NAME = "FILE_UPLOAD_SIZE_ERROR";

	/**
	 * File upload scan error name.
	 */
	public static final String FILE_UPLOAD_SCAN_ERROR_NAME = "FILE_UPLOAD_SCAN_ERROR";

	/**
	 * File upload other error name.
	 */
	public static final String FILE_UPLOAD_OTHER_ERROR_NAME = "FILE_UPLOAD_OTHER_ERROR";

	/**
	 * File upload list name.
	 */
	public static final String FILE_UPLOAD_LIST_NAME = "FILE_UPLOAD_DATA_LIST";

	/**
	 * File upload overhead size property.
	 */
	public static final String FILE_UPLOAD_OVERHEAD_SIZE_PROPERTY = "FILE_UPLOAD_OVERHEAD_SIZE";

	/**
	 * File upload scan enabled property (virus check).
	 */
	public static final String FILE_UPLOAD_SCAN_ENABLED_PROPERTY = "FILE_UPLOAD_SCAN_ENABLED";

	/**
	 * Scan file servlet url property.
	 */
	public static final String SCAN_FILE_SERVLET_URL_PROPERTY = "SCAN_FILE_SERVLET_URL";

	/**
	 * Property key name in common_web.properties.
	 * This key is used as a prefix to the JNDI tree to allow different prefix
	 * for reference module EJBs.  If two applications (EARs) are deployed under same server
	 * instance, with each EAR deploying the same reference module EJB in duplication,
	 * then there will be a naming conflict.
	 *
	 * This key is used to separate the JNDI sub-tree, allowing different EAR to refer to
	 * their own EJBs under their own sub-tree specified by this key.
	 *
	 * This key is duplicated in hk.gov.gcis.rm.common.appserver.AppPropertyNames#JNDI_PREFIX_NAME_PROPERTY
	 */
	public static final String JNDI_PREFIX_NAME_PROPERTY = "JNDI_PREFIX_NAME";

	public static final String CSRF_SALT_CACHE_PROPERTY = "csrfPreventionSaltCache";

	public static final String CSRF_SALT_PROPERTY = "csrfPreventionSalt";

	public static final String ALLOWED_HOSTS_PROPERTY = "ALLOWED_HOSTS";

	public static final String DEFAULT_HOST_PROPERTY = "DEFAULT_HOST";

	public static final String EXCLUDE_URL_PATTERN_PROPERTY = "EXCLUDE_URL_PATTERN";

	public static final String EXCLUDE_PARAM_PATTERN_PROPERTY = "EXCLUDE_PARAM_PATTERN";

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
