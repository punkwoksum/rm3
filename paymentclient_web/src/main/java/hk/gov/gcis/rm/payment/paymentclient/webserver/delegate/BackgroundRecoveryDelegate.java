/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.webserver.delegate;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants.GCIS_RM_PAYMENT_CLIENT_MODULE_NAME;
import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames.PROPERTY_NAME_BACKGROUND_RECOVERY_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery.IBackgroundRecoverySession;

import java.util.Properties;

import javax.naming.InitialContext;

/**
 * Background recovery delegate.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.16  2014/03/13 09:35:12  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2014/03/13 08:11:51  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.14  2014/01/29 09:08:12  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.13  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.12  2006/08/31 02:37:24  stanley
 * <br/>restore v1.10
 * <br/>
 * <br/>Revision 1.11  2006/08/31 02:12:47  stanley
 * <br/>open enquirePaymentStatusFromPaymentServer API
 * <br/>
 * <br/>Revision 1.10  2006/08/25 02:57:24  alexis
 * <br/>add "runJob" task
 * <br/>
 * <br/>Revision 1.9  2006/08/25 02:56:50  alexis
 * <br/>add "runJob" task
 * <br/>
 * <br/>Revision 1.8  2006/07/11 08:24:03  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.7  2006/07/06 03:19:34  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:57:57  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BackgroundRecoveryDelegate {

  /**
   * Background recovery session bean remote interface
   */
  private IBackgroundRecoverySession backgroundRecovery = null;

  /**
   * Constructor of background recovery delegate
   *
   * @throws Exception Occurs when background recovery remote interface cannot be retrieved
   */
  public BackgroundRecoveryDelegate()
    throws Exception {
    init(null);
  }

  /**
   * Constructor of background recovery delegate
   *
   * @param props Runtime properties
   * @throws Exception Occurs when background recovery remote interface cannot be retrieved
   */
  public BackgroundRecoveryDelegate(Properties props)
    throws Exception {
    init(props);
  }

  /**
   * Perform initialization
   *
   * @param props Runtime properties
   * @throws Exception Occurs when background recovery remote interface cannot be retrieved
   */
  private void init(Properties props)
    throws Exception {
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String backgroundRecoveryJNDIName = properties.getProperty(PROPERTY_NAME_BACKGROUND_RECOVERY_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "BackgroundRecoverySessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery.IBackgroundRecoverySession");
      backgroundRecovery = (IBackgroundRecoverySession) context.lookup(backgroundRecoveryJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  /**
   * Schedule background recovery job
   *
   * @throws Exception Occurs when the background job cannot be scheduled successfully
   */
  public void scheduleBackgroundRecoveryJob()
    throws Exception {
    backgroundRecovery.scheduleBackgroundRecoveryJob();
  }

  /**
   * Unschedule background recovery job
   *
   * @throws Exception Occurs when the background job cannot be unscheduled successfully
   */
  public void unscheduleBackgroundRecoveryJob()
    throws Exception {
    backgroundRecovery.unscheduleBackgroundRecoveryJob();
  }

  /**
   * Enquire payment status from EGIS Payment Server to perform background recovery.
   *
   * @throws Exception Occurs when payment status cannot be enquired through EGIS Payment Server
   */
  public void enquirePaymentStatusFromPaymentServer()
    throws Exception {
    backgroundRecovery.enquirePaymentStatusFromPaymentServer();
  }

}
