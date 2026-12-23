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
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/

package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.messagedriven.backgroundrecovery;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery.ILocalBackgroundRecoverySession;

import jakarta.annotation.Resource;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.ejb.MessageDrivenContext;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;

/**
 * Message consumer to perform payment background recovery.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.16  2014/02/27 08:59:47  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.14  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.13  2007/01/19 10:40:29  alexis
 * <br/>Change JMS transaction attribute from "Required" to "NotSupported"
 * <br/>
 * <br/>Revision 1.12  2007/01/18 09:47:10  alexis
 * <br/>Use java:/comp/env to lookup local EJB
 * <br/>
 * <br/>Revision 1.11  2006/12/27 07:26:26  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.10  2006/10/26 06:54:26  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.9  2006/07/11 08:21:58  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.8  2006/06/30 03:07:48  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.7  2006/06/28 04:05:02  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/06/08 04:17:05  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:43:31  alexis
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
@MessageDriven(name="BackgroundRecoveryMessageDrivenEJB", activationConfig={
  @ActivationConfigProperty(propertyName="destinationType", propertyValue="jakarta.jms.Queue")
})
public class BackgroundRecoveryMessageDrivenEJB extends EJBBase implements MessageListener {

  /**
   * Method called by the EJB container to enquire payment status from EGIS Payment Server.
   * <p>
   * <ol>
   * <li>Retrieve outstanding payment transaction(s) from Portal System.</li>
   * <li>Submit background recovery request to EGIS Payment Server.</li>
   * <li>The result (PSDR) is updated to Portal System finally.</li>
   * </ol>
   * <p>
   * @param message JMS message
   */
  public void onMessage(Message message) {
    try {
      m_backgroundRecoverySession.enquirePaymentStatusFromPaymentServer();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in onMessage", e);
      m_messageDrivenContext.setRollbackOnly();
    } catch (Exception e) {
      logError("General exception raised in onMessage", e);
      m_messageDrivenContext.setRollbackOnly();
    }
  }

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  @Override
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "BackgroundRecoverySessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.backgroundrecovery.ILocalBackgroundRecoverySession")
  private ILocalBackgroundRecoverySession m_backgroundRecoverySession;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/payment/paymentclient/paymentclient_app.properties";

  @Resource
  private MessageDrivenContext m_messageDrivenContext;
}
