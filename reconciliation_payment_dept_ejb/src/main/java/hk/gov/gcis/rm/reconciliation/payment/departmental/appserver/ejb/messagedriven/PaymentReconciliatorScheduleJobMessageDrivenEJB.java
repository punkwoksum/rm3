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
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.messagedriven;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.ILocalFIReconFileImporterSession;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.ILocalPaymentReconciliatorSession;

import jakarta.annotation.Resource;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;

/**
 *
 * Message consumer to perform payment reconciliation.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.16  2014/02/27 09:12:00  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2014/02/07 08:45:56  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.14  2011/08/29 03:18:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.12.2.1  2007/09/28 07:10:02  stanley
 * <br/>fix weblogic tag max-beans-in-free-pool = "0" is invalid for MDB
 * <br/>
 * <br/>Revision 1.12  2007/02/15 10:26:07  stanley
 * <br/>set clusterable to false
 * <br/>
 * <br/>Revision 1.11  2007/02/15 04:05:33  stanley
 * <br/>remove weblogic.cluster xdoclet tag
 * <br/>
 * <br/>Revision 1.10  2007/01/18 09:51:07  alexis
 * <br/>Use java:/comp/env to lookup local EJB
 * <br/>
 * <br/>Revision 1.9  2006/12/27 07:29:42  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.8  2006/10/26 07:00:07  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.7  2006/07/17 07:46:01  alexis
 * <br/>Use local interface
 * <br/>
 * <br/>Revision 1.6  2006/07/11 12:17:43  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/07/03 02:32:32  alexis
 * <br/>Bug Fix
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:14:14  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:19:34  alexis
 * <br/>Revise Payment Recon Source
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
@MessageDriven(name="PaymentReconciliatorScheduleJobMessageDrivenEJB", activationConfig={
  @ActivationConfigProperty(propertyName="destinationType", propertyValue="jakarta.jms.Queue")
})
public class PaymentReconciliatorScheduleJobMessageDrivenEJB extends EJBBase implements MessageListener {

	private static final String JMS_MESSAGE_PROPS_SELECTED_PAYMENT_METHOD_CODE  = "paymentMethodCode";
	private static final String JMS_MESSAGE_PROPS_SELECTED_FI_CODE            	= "fiCode";

	/**
	 * Method called by the EJB container to perform payment reconciliation.
	 * <p>
	 * <ol>
     * <li>Download fi recon file from EGIS messaging system and import to Departmental System.</li>
     * <li>Perform payment reconciliation.</li>
     * </ol>
	 * <p>
     * @param message JMS message containing payment method and fi code
	 */
	public void onMessage(Message message)
	{
		try
		{
			MapMessage map = (MapMessage) message;

			String paymentMethodCode = map.getStringProperty( JMS_MESSAGE_PROPS_SELECTED_PAYMENT_METHOD_CODE );
			String fiCode            = map.getStringProperty( JMS_MESSAGE_PROPS_SELECTED_FI_CODE  );

      m_fiReconFileImporter.importFIReconFile ( paymentMethodCode, fiCode );

      m_paymentReconciliator.performPaymentReconciliation ( paymentMethodCode, fiCode );
		}
		catch (RuntimeException e)
		{
			logError("Runtime exception raised in onMessage", e);
			//getMessageDrivenContext().setRollbackOnly();
			throw e;
		}
		catch (Exception e)
		{
			logError("General exception raised in onMessage", e);
			//getMessageDrivenContext().setRollbackOnly();
      throw new RuntimeException(e);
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

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "FIReconFileImporterSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.ILocalFIReconFileImporterSession")
  private ILocalFIReconFileImporterSession m_fiReconFileImporter;

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PaymentReconciliatorSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.ILocalPaymentReconciliatorSession")
  private ILocalPaymentReconciliatorSession m_paymentReconciliator;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";
}
