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
package hk.gov.gcis.rm.common.utils.configuration;

import hk.gov.gcis.rm.common.utils.PropertiesUtils;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;
import java.util.Timer;

import hk.gov.gcis.rm.common.logging.Logger;

/**
 * A generic configuration loader cache.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2006/11/06 10:30:32  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.10  2006/07/06 09:14:14  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/06 03:34:25  alexis
 * <br/>Change refresh frequency
 * <br/>
 * <br/>Revision 1.8  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.7  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.6  2006/06/16 08:10:23  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.5  2006/06/13 07:32:54  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 07:17:19  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/29 12:51:03  gary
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

public class ConfigurationLoader {

  //Configuration loader instance
  private static ConfigurationLoader clSingleton = new ConfigurationLoader(); //$IGN_Private_field_is_never_written$<working as intended>

  //Configuration cache
  private static Properties propCache = null;

  //Configuration file path(s)
  private static Set confFilePathSet = Collections.synchronizedSet(new HashSet()); //$IGN_Avoid_static_collections$<working as intended> //$IGN_Define_initial_capacities$<working as intended> //$IGN_Private_field_is_never_written$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

  //Cache invalidation flag (enable/disable)
  private static boolean invalidateCacheFlag = true;

  //Refresh time (60 min tentatively)
  private static final long refreshCacheTime = 60 * 60 * 1000L; //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>
  
  private static final Logger logger = Logger.getLogger(ConfigurationLoader.class); //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>

  /**
   * private constructor
   */
  private ConfigurationLoader() {
    //kick off the 'refresh cache' timer
    Timer refreshCacheTimer = new Timer(true);
    RefreshCacheTask refreshCacheTask = new RefreshCacheTask();
    refreshCacheTimer.scheduleAtFixedRate(refreshCacheTask, new Date(), refreshCacheTime);
  }

  /**
   * Get a singleton instance.
   * @return ConfigurationLoader
   */
  public static ConfigurationLoader getInstance() {
    return clSingleton;
  }

  /**
   * Load properties from configuration file.
   * @param confFile Configuration file.
   * @return Properties
   * @throws IOException
   */
  public synchronized Properties loadProperties(String confFile)//$IGN_Avoid_synchronized_modifier_in_method$<working as intended>
    throws IOException {
    return loadPropertiesHelper(confFile);
  }
  
  /**
   * This method is not synchronized.
   */
  private Properties loadPropertiesHelper(String confFile)
    throws IOException {
    if (!confFilePathSet.contains(confFile)) {
      if (propCache == null) {
        propCache = PropertiesUtils.loadPropertiesFile(confFile); //$IGN_Avoid_assignment_to_non_final_static_in_instance_method$<working as intended>
      } else {
        propCache = PropertiesUtils.combineProperties(propCache, PropertiesUtils.loadPropertiesFile(confFile)); //$IGN_Avoid_assignment_to_non_final_static_in_instance_method$<working as intended>
      }
      confFilePathSet.add(confFile);
    }
    return propCache;
  }

  /**
   * Get they key set.
   * @return Properties key set.
   */
  public synchronized Collection getAllKeys() { //$IGN_Avoid_synchronized_modifier_in_method$<working as intended>
    return propCache.keySet();
  }

  /**
   * Get the property value.
   * @param key the property key name.
   * @return Property value under the given key.
   */
  public synchronized String getKey(String key) { //$IGN_Avoid_synchronized_modifier_in_method$<working as intended>
    return propCache.getProperty(key);
  }

  /**
   * Force the properties to be dirty.
   * @param invalidateCache tell <code>ConfigurationLoader</code> to invalidate
   * cache or not.
   */
  public synchronized void setCacheInvalidation(boolean invalidateCache) { //$IGN_Avoid_synchronized_modifier_in_method$<working as intended>
    invalidateCacheFlag = invalidateCache; //$IGN_Avoid_assignment_to_non_final_static_in_instance_method$<working as intended>
  }

  /**
   * Update (reload) all the properties.
   * @throws IOException
   */
  public synchronized void refreshAllKeys()//$IGN_Avoid_synchronized_modifier_in_method$<working as intended>
    throws IOException {
    if (invalidateCacheFlag) { //if invalidate cache flag is enabled
      //Reset all cache first
      propCache = null; //$IGN_Avoid_assignment_to_non_final_static_in_instance_method$<working as intended>

      //Reload the properties file
      Set currConfFilePathSet = new HashSet(); //$IGN_Define_initial_capacities$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>
      currConfFilePathSet.addAll(confFilePathSet);
      confFilePathSet.clear();

      if (currConfFilePathSet != null) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
        Iterator it = currConfFilePathSet.iterator();
        while (it.hasNext()) {
          logger.logInfo("**** Refreshing configuation loader cache sarted : ****");
          logger.logInfo("\t" + propCache);
          logger.logInfo("\t" + confFilePathSet);
          logger.logInfo("**** Refreshing configuation loader cache ended : ****");
          loadPropertiesHelper( (String) it.next());
        }
      }
    }

  }

}
