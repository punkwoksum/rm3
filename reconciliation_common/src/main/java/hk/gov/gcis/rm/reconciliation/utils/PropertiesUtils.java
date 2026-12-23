/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Service (Common)
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.utils;

import hk.gov.gcis.rm.common.appserver.AppPropertyNames;
import hk.gov.gcis.rm.common.logging.Logger;

import java.io.IOException;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NameClassPair;
import javax.naming.NamingEnumeration;

/**
 * Utility to load and merge the configuration properties.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2014/03/20 09:57:03  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.3  2011/08/26 05:34:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1.2.1  2011/06/23 03:31:16  marcus
 * <br/>security audit comment (1.3.3), Mechanism in Logging Detailed and Error Messages (System.err/ System.out/ PrintStackTrace)
 * <br/>
 * <br/>Revision 1.1  2006/07/18 10:14:25  stanley
 * <br/>migrate from reconciliation/payment/common, objective is to share with transaction reconciliation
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
public class PropertiesUtils {

	private static Logger LOGGER = Logger.getLogger(PropertiesUtils.class);
	/**
	 * Configuration properties
	 */
	private Properties runtimeProperties = null;

	/**
	 * Retrieve configuration properties.
	 * <p>
	 * <ol>
     * <li>Look up the properties name using JNDI one by one.</li>
     * <li>Load the corresponding configuration details.</li>
     * <li>Merge the configuration one by one.</li>
     * </ol>
     *
     * @return Configuration properties are loaded and returned
	 * @throws IOException Occurs when configuration file cannot be loaded
	 * @throws Exception Occurs when other unexpected exceptions such as failure in lookup the file using JNDI
	 */
	public Properties getRuntimeProperties() throws IOException, Exception {

		if (runtimeProperties == null) {
			InitialContext initialContext = null;

			try {
				initialContext = new InitialContext();

				Context environment = (Context) initialContext.lookup(AppPropertyNames.ENVIRONMENT_CONTEXT_NAME);

				Properties commonProperties = new Properties();
				String commonPropFilename = (String) environment.lookup(AppPropertyNames.COMMON_PROPERTIES_FILENAME);
				if (commonPropFilename != null) {
					String commonPropFilepath = new AppPropertyNames().PROPERTIES_FILEPATH;
					String commonPropFilepathAndName = (commonPropFilepath == null)
												  	 ? commonPropFilename
													   : commonPropFilepath + commonPropFilename;
					commonProperties = hk.gov.gcis.rm.common.utils.PropertiesUtils.loadPropertiesFile(commonPropFilepathAndName);
				}

				Properties appProperties = new Properties();
				String appPropFilename = (String) environment.lookup(AppPropertyNames.APP_PROPERTIES_FILENAME);
				if (appPropFilename != null) {
					String commonPropFilepath = new AppPropertyNames().PROPERTIES_FILEPATH;
					String appPropFilepathAndName = (commonPropFilepath == null)
														? appPropFilename
														: commonPropFilepath + appPropFilename;
					appProperties = hk.gov.gcis.rm.common.utils.PropertiesUtils.loadPropertiesFile(appPropFilepathAndName);
				}

				// combine commonProperties and appProperties
				runtimeProperties = hk.gov.gcis.rm.common.utils.PropertiesUtils.combineProperties(commonProperties, appProperties);

				// Now lookup other property file entries under appProperties/
				try {
					String appPropertiesJndiDIR = AppPropertyNames.APP_PROPERTIES_JNDI_DIR;
					NamingEnumeration<?> ne = environment.list(appPropertiesJndiDIR);
					while(ne.hasMoreElements()) {
						NameClassPair nameClassPair = (NameClassPair)ne.nextElement();
						String keyName = nameClassPair.getName();
						try {
							readAndMergeProperties(environment,
											   runtimeProperties,
											   AppPropertyNames.APP_PROPERTIES_JNDI_DIR+AppPropertyNames.CONTEXT_NAME_SEPARATOR+keyName);
						} catch (Exception e) {
							LOGGER.logError(e.toString(),e);
							throw e;
						}
					}
				} catch (javax.naming.NamingException e) {
					// Skip javax.naming.NamingException
					// e.printStackTrace(System.err);
				}
			} catch (Exception ex) {
				LOGGER.logError(ex.toString(),ex);
				throw ex;
			} finally {
				if (initialContext != null) initialContext.close();
			}
		}

    Properties properties = new Properties();
    properties.putAll(runtimeProperties);
    return properties;
	}

	/**
	 * Merge the properties configuration details.
	 * <p>
	 * <ol>
     * <li>Look up the properties name using JNDI one by one.</li>
     * <li>Merge the configuration details.</li>
     * </ol>
     *
     * @param env JNDI environment context
     * @param commonProperties Main properties file
     * @param propertyFilenameJndiEntry JNDI entry of properties file which will be merged with the main file
	 * @throws Exception Occurs when other unexpected exceptions such as failure in lookup the file using JNDI
	 */
	private void readAndMergeProperties(Context env, Properties commonProperties, String propertyFilenameJndiEntry) throws Exception {
			String appPropFilename = (String) env.lookup(propertyFilenameJndiEntry);
			if (appPropFilename != null) {
				String commonPropFilepath = new AppPropertyNames().PROPERTIES_FILEPATH;
				if (commonPropFilepath==null) commonPropFilepath = "";
				Properties appProperties = hk.gov.gcis.rm.common.utils.PropertiesUtils.loadPropertiesFile(commonPropFilepath+appPropFilename);
				runtimeProperties = hk.gov.gcis.rm.common.utils.PropertiesUtils.combineProperties(commonProperties, appProperties);
			}
	}


}
