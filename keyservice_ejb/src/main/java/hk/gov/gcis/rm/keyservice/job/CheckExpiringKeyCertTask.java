/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai
 * Tester: Guang Li
 *
 * Creation Date: 2006/08/28
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.job;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import hk.gov.gcis.rm.keyservice.appserver.AppPropertyNames;
import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManager;
import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

import java.util.Properties;
import java.util.TimerTask;

import javax.naming.InitialContext;

/**
 * This timer task calls the KeyServiceManagerEJB and
 * checks if any keys or certificates are due to expire
 * but not do not have a replacment.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2014/03/20 07:26:26  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.7  2014/03/13 09:19:08  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.6  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.5  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.4  2006/12/21 03:36:38  gary
 * <br/>Change to remote calling.
 * <br/>
 * <br/>Revision 1.3  2006/11/13 07:10:50  gary
 * <br/>Javadoc
 * <br/>
 * <br/>Revision 1.2  2006/10/31 10:25:21  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.1  2006/08/30 06:43:11  gary
 * <br/>Add expiring key/certificate alert job.
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class CheckExpiringKeyCertTask extends TimerTask {

  private Properties runtimeProperties;
  private Logger logger = Logger.getLogger(CheckExpiringKeyCertTask.class);

  /**
   * Constructor.
   * @param runtimeProperties Runtime properties.
   */
  public CheckExpiringKeyCertTask(Properties runtimeProperties) {
    super();
    this.runtimeProperties = new Properties();
    if (runtimeProperties != null) this.runtimeProperties.putAll(runtimeProperties);
  }

  /**
   * Calls EJB to perform the expiring key certificate alert job.
   * @see java.util.TimerTask#run()
   */
  public void run() {
    InitialContext context = null;
    IKeyServiceManager ksm = null;
    try {
      context = new InitialContext(runtimeProperties);
      String ksmJNDIName = runtimeProperties.getProperty(AppPropertyNames.PROPERTY_NAME_KEY_SERVICE_MANAGER_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyServiceManager!hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyServiceManager");
      ksm = (IKeyServiceManager) context.lookup(ksmJNDIName);
      context.close(); context = null;
    } catch (Exception e) {
      logger.logError("Error getting an instance of KeyServiceManager in CheckExpiringKeyCertTask.  Skip execution.", e);
      return;
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }

    try {
      ksm.checkExpiringKeyCert();
    } catch (Exception e) {
      logger.logError("Error executing checkExpiringKeyCert.", e);
      return;
    }
  }
}
