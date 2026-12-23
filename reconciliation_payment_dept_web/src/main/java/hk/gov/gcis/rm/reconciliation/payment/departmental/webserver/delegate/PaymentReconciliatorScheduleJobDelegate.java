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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppConstants.GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames.PROPERTY_NAME_PAYMENT_RECONCILIATOR_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IPaymentReconciliatorScheduleJobSession;

import java.util.Properties;

import javax.naming.InitialContext;

/**
 * Payment reconciliator schedule job delegate.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2014/03/13 11:03:38  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.6  2014/02/07 09:44:55  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.5  2011/08/29 03:24:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.3  2006/07/06 03:27:48  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:13  alexis
 * <br/>Revise Payment Recon Source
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
public class PaymentReconciliatorScheduleJobDelegate {

	private IPaymentReconciliatorScheduleJobSession paymentReconciliatorScheduleJob = null;

	/**
	 * Constructor of payment reconciliator schedule job.
	 *
	 */
	public PaymentReconciliatorScheduleJobDelegate() throws Exception
	{
		init( null );
	}

	/**
	 * Constructor of payment reconciliator schedule job.
	 *
	 * @param props Runtime properties
	 */
	public PaymentReconciliatorScheduleJobDelegate( Properties props ) throws Exception
	{
		init( props );
	}

	/**
	 * Schedule payment reconciliation job.
	 * @param paymentMethodCode Payment method code
	 * @param fiCode  Fi code
	 * @throws Exception Occurs when the payment reconciliation job cannot be scheduled successfully
	 */
	public void schedulePaymentReconciliatorScheduleJob(String paymentMethodCode, String fiCode) throws Exception
	{
		paymentReconciliatorScheduleJob.schedulePaymentReconciliatorScheduleJob(paymentMethodCode, fiCode);
	}

	/**
	 * Unschedule payment reconciliation job.
	 * @param paymentMethodCode Payment method code
	 * @param fiCode  Fi code
	 * @throws Exception Occurs when the payment reconciliation job cannot be unscheduled successfully
	 */
	public void unschedulePaymentReconciliatorScheduleJob(String paymentMethodCode, String fiCode) throws Exception
	{
		paymentReconciliatorScheduleJob.unschedulePaymentReconciliatorScheduleJob(paymentMethodCode, fiCode);
	}

	private void init( Properties props ) throws Exception
	{
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String paymentReconciliatorScheduleJobJNDIName = properties.getProperty(PROPERTY_NAME_PAYMENT_RECONCILIATOR_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PaymentReconciliatorScheduleJobSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IPaymentReconciliatorScheduleJobSession");
      paymentReconciliatorScheduleJob = (IPaymentReconciliatorScheduleJobSession) context.lookup(paymentReconciliatorScheduleJobJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
	}
}
