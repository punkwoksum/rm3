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
import java.io.IOException;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

import hk.gov.gcis.rm.common.utils.CommonPropertyNames;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import jakarta.annotation.Resource;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Base class for all classes reading runtime properties from files specified in component environment, mainly extended by EE components.<br/>
 * This class extends the LogBase class to provide logging facilities to child classes.
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/28 10:21:26  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public abstract class EnvPropertiesBase extends LogBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  /**
   * Get the filename containing the common runtime configurable properties.
   *
   * @return the filename containing the common runtime configurable properties.
   */
  protected String getCommonPropertiesFilename() {
    return m_commonPropertiesFilename;
  }

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }

  /**
   * Get the runtime configurable properties.
   *
   * @return the runtime configurable properties.
   */
  protected Properties getRuntimeProperties() throws IOException {
    String commonPropertiesFilename = getCommonPropertiesFilename();
    if (commonPropertiesFilename == null) commonPropertiesFilename = "";

    String appPropertiesFilename = getAppPropertiesFilename();
    if (appPropertiesFilename == null) appPropertiesFilename = "";

    String key = "[" + commonPropertiesFilename + "] [" + appPropertiesFilename + "]";

    Properties properties = m_propertiesMap.get(key);
    if (properties == null) {
      synchronized (LOAD_PROPERTIES_MUTEX) {
        properties = m_propertiesMap.get(key);
        if (properties == null) {
          if (commonPropertiesFilename.equals("")) {
            if (appPropertiesFilename.equals(""))
              properties = new Properties();
            else
              properties = PropertiesUtils.loadPropertiesFile(new CommonPropertyNames().PROPERTIES_FILEPATH + appPropertiesFilename);
          } else if (appPropertiesFilename.equals("")) {
            properties = PropertiesUtils.loadPropertiesFile(new CommonPropertyNames().PROPERTIES_FILEPATH + commonPropertiesFilename);
          } else {
            properties = PropertiesUtils.loadPropertiesFile(new CommonPropertyNames().PROPERTIES_FILEPATH + commonPropertiesFilename);
            properties = PropertiesUtils.combineProperties(properties, PropertiesUtils.loadPropertiesFile(new CommonPropertyNames().PROPERTIES_FILEPATH + appPropertiesFilename));
          }

          m_propertiesMap.put(key, properties);
        }
      }
    }

    Properties props = new Properties();
    props.putAll(properties);
    return props;
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Resource(name= CommonPropertyNames.COMMON_PROPERTIES_FILENAME)
  private String m_commonPropertiesFilename = null;

  @Resource(name= CommonPropertyNames.APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = null;

  private static volatile Map<String, Properties> m_propertiesMap = new ConcurrentHashMap<String, Properties>();
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private static final String LOAD_PROPERTIES_MUTEX = new String("LOAD_PROPERTIES_MUTEX");
  //private constant(s) -- END
}
