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

import hk.gov.gcis.rm.common.exception.MissingPropertyException;
import org.apache.commons.io.FilenameUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

/**
 * Utility class for handling properties.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2006/11/06 10:29:45  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.12  2006/09/13 08:13:14  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.11  2006/09/13 08:11:06  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.10  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/11 06:56:22  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.8  2006/07/06 02:57:14  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.7  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.6  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.5  2006/06/13 08:37:08  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 08:19:18  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:36:47  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:43:31  gary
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
public class PropertiesUtils {

  private PropertiesUtils() {}
	
  /**
   * Load properties from a properties file.
   *
   *	@param propertiesFile filename of the properties file.
   *	@return A new java.util.Properties instance loaded from given properties file.
   *  @throws IOException exception in operation.
   */
  public static Properties loadPropertiesFile(String propertiesFile)
    throws IOException {
    Properties runtimeProperties = new Properties();
    FileInputStream propertiesFileStream = null;

    try {
      final String normalizedPropFile = FilenameUtils.normalize(propertiesFile);
      propertiesFileStream = new FileInputStream(normalizedPropFile);
      runtimeProperties.load(propertiesFileStream);
    } finally {
      if (propertiesFileStream != null) {
        propertiesFileStream.close();
      }
    }

    return runtimeProperties;
  }

  /**
   * Load properties from a properties URL input stream.
   *
   * @param propertiesURLStr URL of properties input stream.
   * @return new java.util.Properties instance loaded from given URL.
   * @throws IOException exception in operation.
   */
  public static Properties loadPropertiesURL(String propertiesURLStr)
    throws IOException {
    URL propertiesURL = new URL(propertiesURLStr);
    InputStream propertiesFileStream = propertiesURL.openStream();
    Properties runTimeProperties = new Properties();
    runTimeProperties.load(propertiesFileStream);
    propertiesFileStream.close();
    return runTimeProperties;
  }

  /**
   * Combine two properties into one properties object.
   *
   *	@param baseProperties the base properties.
   *	@param overridingProperties the overriding properties .
   *	@return combined properties of base properties and overriding properties,
   *  if both properties contain the same property, the property value in overriding
   *  properties will override the one in base properties. 
   *  
   */
  public static Properties combineProperties(Properties baseProperties, Properties overridingProperties) {
    if (overridingProperties == null) {
      return baseProperties;
    }

    Enumeration propKeyEnum;
    String propertyKey;
    String propertyValue;
    Properties runtimeProperties = new Properties();

    if (baseProperties != null) {
      propKeyEnum = baseProperties.propertyNames();
      while (propKeyEnum.hasMoreElements()) {
        propertyKey = (String) propKeyEnum.nextElement();
        propertyValue = baseProperties.getProperty(propertyKey);

        runtimeProperties.setProperty(propertyKey, propertyValue);
      }
    }

    if (overridingProperties != null) {
      propKeyEnum = overridingProperties.propertyNames();
      while (propKeyEnum.hasMoreElements()) {
        propertyKey = (String) propKeyEnum.nextElement();
        propertyValue = overridingProperties.getProperty(propertyKey);

        runtimeProperties.setProperty(propertyKey, propertyValue);
      }
    }

    return runtimeProperties;
  }

  /**
   * Get value of a mandatory property. If the property is not found, MissingPropertyException will be thrown.
   *
   *	@param runtimeProperties the runtime properties.
   *	@param propertyName name of the property to be found.
   *	@return value of the property.
   *  @throws MissingPropertyException error for missing value of the mandatory property.
   */
  public static String getMandatoryProperty(Properties runtimeProperties, String propertyName)
    throws MissingPropertyException {
    String propertyValue = runtimeProperties.getProperty(propertyName);
    if (propertyValue == null) {
      throw new MissingPropertyException("Missing property [" + propertyName + ']', propertyName); //$IGN_Use_constants_for_char_literals$<readable>
    }
    return propertyValue;
  }

  /**
   * This reads all keys from parameter inMap, of all property keys which 
   * started with &quot;name.&quot;<br/>
   * Then return a vector of all the values with key names satisfying the above condition.
   *  
   * @param inMap The map of key value pair to read from.
   * @param name The prefix of key to be matched. Example, if given "hk.gov", 
   *             it will match all keys that started with &quot;hk.gov.&quot;.
   * @return List of all values with the given prefix with a full stop. 
   */
  public static List getProperties(Map inMap, String name) { //$IGN_Use_interface_references_to_collection$<working as intended>
    List result = new ArrayList(); //$IGN_Use_interface_references_to_collection$<working as intended> //$IGN_Define_initial_capacities$<working as intended>
    Map propMap = new TreeMap(inMap);
    Iterator it = propMap.keySet().iterator();

    Object obj = null;
    while (it.hasNext()) {
      obj = it.next();
      if (obj != null && obj.toString().startsWith(name + '.')) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended> //$IGN_Use_constants_for_char_literals$<readable>
        result.add(propMap.get(obj));
      }
    }

    return result;
  }

}
