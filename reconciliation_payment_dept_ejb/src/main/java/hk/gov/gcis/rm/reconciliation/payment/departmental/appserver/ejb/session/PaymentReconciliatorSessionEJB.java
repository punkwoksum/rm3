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
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.utils.PaymentReconAgent;
import hk.gov.gcis.rm.reconciliation.utils.JTAHelper;

import java.util.Properties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.transaction.UserTransaction;

/**
 *
 *  Payment reconciliator session bean.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.15  2014/02/24 08:29:52  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.14  2014/02/21 09:45:55  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.13  2014/02/07 08:45:56  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.12  2013/09/06 06:45:58  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.11  2011/08/29 03:19:00  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.9.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.9  2007/02/15 10:26:07  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.8  2007/02/15 04:04:38  stanley
 *  <br/>remove weblogic.cluster xdoclet tag
 *  <br/>
 *  <br/>Revision 1.7  2006/12/27 07:29:41  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.6  2006/10/26 07:00:07  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.5  2006/07/19 11:38:40  alexis
 *  <br/>Revise package, use reconciliation util package
 *  <br/>
 *  <br/>Revision 1.4  2006/07/11 12:18:14  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.3  2006/06/08 10:19:30  alexis
 *  <br/>Revise Payment Recon Source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 */
@Stateless(name="PaymentReconciliatorSessionEJB")
@TransactionManagement( TransactionManagementType.BEAN )
@PermitAll
@RunAs("keyservice_readonly")
public class PaymentReconciliatorSessionEJB extends EJBBase implements ILocalPaymentReconciliatorSession, IPaymentReconciliatorSession
{
	private Properties       runtimeProperties;

	@Resource
	private UserTransaction  utx;

	@Resource(name=APP_PROPERTIES_FILENAME)
	private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

	@Inject
	private PaymentReconAgent m_reconAgent;

	/**
	 * Load the necessary properties used in payment reconciliation.
	 *
	 * @throws Exception Occurs when properties cannot be loaded.
	 */
	@PostConstruct
	private void pc() {
		try
		{
			runtimeProperties = getRuntimeProperties();
		}
		catch (RuntimeException e)
		{
			logError("Runtime exception raised in pc", e);
			throw e;
		}
		catch (Exception e)
		{
			logError("General exception raised in pc", e);
			throw new RuntimeException(e);
		}
	}

	/**
	 * Perform payment reconciliation.
	 * <p>
	 * <ol>
	 * <li>Initialize the reconciliation agent.</li>
	 * <li>Start the reconciliation agent and perform payment reconciliation.</li>
	 * </ol>
	 * <p>
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode FI code
	 * @throws Exception Occurs when fails to perform payment reconciliation.
	 */
	public void performPaymentReconciliation (String paymentMethodCode, String fiCode) throws Exception {

		try
		{
			logInfo("Start payment reconciliation for payment method :" +
					paymentMethodCode + "-" + fiCode );

			m_reconAgent.setPaymentMtdCode( paymentMethodCode );
			m_reconAgent.setFiCode( fiCode );
			m_reconAgent.setTransactionCtx(utx);

			m_reconAgent.setProperties(runtimeProperties);
			m_reconAgent.init();
			m_reconAgent.start();

			logInfo("Reconcile payment successfully for payment method :" +
					paymentMethodCode + "-" + fiCode );

		} catch (Exception ex) {
			try {
				JTAHelper.rollbackTransaction(utx);
			} catch (Exception ex2){
				logError("Fail to rollback jta tx ", ex2);
			}
			logError("Fail to reconcilie payment for payment method :" +
					paymentMethodCode + "-" + fiCode , ex);
			throw ex;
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
}


