/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.messagedriven;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session.ILocalPSDRExporterSession;

import jakarta.annotation.Resource;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.ejb.MessageDrivenContext;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;

/**
 * Message consumer to perform PSDR export.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.16  2014/02/27 09:05:26  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2014/01/29 11:01:26  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.14  2011/08/29 06:06:17  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.12.2.1  2007/09/28 07:09:42  stanley
 * <br/>fix weblogic tag max-beans-in-free-pool = "0" is invalid for MDB
 * <br/>
 * <br/>Revision 1.12  2007/02/15 10:26:46  stanley
 * <br/>set clusterable to false
 * <br/>
 * <br/>Revision 1.11  2007/02/14 10:19:50  stanley
 * <br/>remove weblogic cluster tag
 * <br/>
 * <br/>Revision 1.10  2007/01/18 09:48:43  alexis
 * <br/>Use java:/comp/env to lookup local EJB
 * <br/>
 * <br/>Revision 1.9  2006/12/27 07:30:09  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.8  2006/10/26 07:01:13  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.7  2006/07/11 12:32:14  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/07/03 04:29:07  alexis
 * <br/>Separate export and send psdr file to two proceses.
 * <br/>
 * <br/>Revision 1.5  2006/06/30 04:33:44  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:16:30  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/15 10:43:21  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.2  2006/06/09 08:02:51  alexis
 * <br/>Revise payment recon source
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
@MessageDriven(name="PSDRExporterScheduleJobMessageDrivenEJB", activationConfig={
  @ActivationConfigProperty(propertyName="destinationType", propertyValue="jakarta.jms.Queue")
})
public class PSDRExporterScheduleJobMessageDrivenEJB extends EJBBase implements MessageListener {

	/**
	 * Method called by the EJB container to perform psdr export.
	 * <p>
	 * <ol>
     * <li>Export and send psdr summary file to EGIS messaging system.</li>
     * </ol>
	 * <p>
     * @param message JMS message properties
	 */
	public void onMessage(Message message)
	{
		try
		{
      m_psdrExporterSession.exportPSDR();
      m_psdrExporterSession.sendPSDR();
		}
		catch (RuntimeException e)
		{
			logError("Runtime exception raised in onMessage", e);
      m_messageDrivenContext.setRollbackOnly();
      throw e;
		}
		catch (Exception e)
		{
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

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PSDRExporterSessionEJB!hk.gov.gcis.rm.reconciliation.payment.portal.appserver.ejb.session.ILocalPSDRExporterSession")
  private ILocalPSDRExporterSession m_psdrExporterSession;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/portal/paymentrecon_portal_app.properties";

  @Resource
  private MessageDrivenContext m_messageDrivenContext;
}
