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
import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames.PROPERTY_NAME_ONLINE_PAYMENT_EJB_REMOTE_JNDI_NAME;

import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinepayment.IOnlinePaymentSession;

import java.util.Properties;

import javax.naming.InitialContext;

import org.w3c.dom.Document;

/**
 * Online payment delegate.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2014/03/13 09:35:12  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.9  2014/01/29 09:08:12  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7  2006/07/18 03:17:18  alexis
 * <br/>Remove redundant  package
 * <br/>
 * <br/>Revision 1.6  2006/07/06 03:19:34  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:17:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:57:57  alexis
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
public class OnlinePaymentDelegate {

  /**
   * Online payment session bean remote interface
   */
  private IOnlinePaymentSession onlinePayment = null;

  /**
   * Constructor of online payment delegate
   *
   * @throws Exception Occurs when online payment remote interface cannot be retrieved
   */
  public OnlinePaymentDelegate()
    throws Exception {
    init(null);
  }

  /**
   * Constructor of online payment delegate
   *
   * @param props Runtime properties
   * @throws Exception Occurs when online payment remote interface cannot be retrieved
   */
  public OnlinePaymentDelegate(Properties props)
    throws Exception {
    init(props);
  }

  /**
   * Perform initialization
   *
   * @param props Runtime properties
   * @throws Exception Occurs when online payment remote interface cannot be retrieved
   */
  private void init(Properties props)
    throws Exception {
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String onlinePaymentJNDIName = properties.getProperty(PROPERTY_NAME_ONLINE_PAYMENT_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "OnlinePaymentSessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinepayment.IOnlinePaymentSession");
      onlinePayment = (IOnlinePaymentSession) context.lookup(onlinePaymentJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }
  
  /**
	 * Process Payment Notification Request received from EGIS Payment Server.
	 *
	 * @param requestMessage      Request message
	 * @return PaymentNotificationResponse in a form of
	 *         org.w3c.dom.Document
	 * @throws PaymentException Occurs when payment notification request cannot be processed normally.
	 */
	public Document processPaymentNotificationRequest(Object requestMessage) throws PaymentException {
		return onlinePayment.processPaymentNotificationRequest(requestMessage);
	}

}
