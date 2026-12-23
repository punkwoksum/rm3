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

import java.io.IOException;
import java.util.TimerTask;

/**
 * Refresh Cache Task for updating the ConfigurationLoader.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2006/11/06 10:54:21  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/13 08:21:26  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:54:27  gary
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
public class RefreshCacheTask extends TimerTask {

  public RefreshCacheTask() {
    super();
  }
	
  /**
   * Will trigger the ConfigurationLoader to reload its keys.
   * @see ConfigurationLoader#refreshAllKeys() for refresh of keys.
   */
  public void run() { //$IGN_Declare_Runnable_run_as_synchronized$<working as intended>
    ConfigurationLoader clSingleton = ConfigurationLoader.getInstance();
    try {
      clSingleton.refreshAllKeys();
    } catch (IOException ioe) {//$IGN_Always_use_caught_exception$<working as intended>
      //wait for next round
    }	
  }

}
