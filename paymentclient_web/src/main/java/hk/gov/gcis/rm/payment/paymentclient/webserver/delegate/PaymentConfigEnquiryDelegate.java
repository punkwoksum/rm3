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

import java.util.Properties;
import java.util.List;

import javax.naming.InitialContext;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants.GCIS_RM_PAYMENT_CLIENT_MODULE_NAME;
import static hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames.PROPERTY_NAME_PAYMENT_CONFIG_ENQUIRY_EJB_REMOTE_JNDI_NAME;

import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentconfigenquiry.IPaymentConfigEnquirySession;

/**
 * Payment configuration enquiry delegate.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.10  2014/03/20 07:36:35  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.9  2014/03/13 09:35:12  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2014/03/13 08:11:51  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.7  2014/01/29 09:08:12  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/10/23 09:43:53  stanley
 * <br/>add enquirePaymentMethodAvailStatus()
 * <br/>
 * <br/>Revision 1.4  2006/07/11 08:24:03  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/07/06 03:19:34  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:17:04  alexis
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
public class PaymentConfigEnquiryDelegate {

  /**
   * Payment configuration enquiry session bean remote interface
   */
  private IPaymentConfigEnquirySession paymentConfigEnquiry = null;

  /**
   * Constructor of payment configuration enquiry delegate
   *
   * @throws Exception Occurs when payment configuration enquiry remote interface cannot be retrieved
   */
  public PaymentConfigEnquiryDelegate()
    throws Exception {
    init(null);
  }

  /**
   * Constructor of payment configuration enquiry delegate
   *
   * @param props Runtime properties
   * @throws Exception Occurs when payment configuration enquiry remote interface cannot be retrieved
   */
  public PaymentConfigEnquiryDelegate(Properties props)
    throws Exception {
    init(props);
  }

  /**
   * Perform initialization
   *
   * @param props Runtime properties
   * @throws Exception Occurs when payment configuration enquiry remote interface cannot be retrieved
   */
  private void init(Properties props)
    throws Exception {
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String paymentConfigEnquiryJNDIName = properties.getProperty(PROPERTY_NAME_PAYMENT_CONFIG_ENQUIRY_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_CLIENT_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PaymentConfigEnquirySessionEJB!hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentconfigenquiry.IPaymentConfigEnquirySession");
      paymentConfigEnquiry = (IPaymentConfigEnquirySession) context.lookup(paymentConfigEnquiryJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  /**
   * Schedule payment configuration enquiry job
   *
   * @throws Exception Occurs when the payment configuration enquiry job cannot be scheduled successfully
   */
  public void schedulePaymentConfigEnquiryJob()
    throws Exception {
    paymentConfigEnquiry.schedulePaymentConfigEnquiryJob();
  }

  /**
   * Unschedule payment configuration enquiry job
   *
   * @throws Exception Occurs when the payment configuration enquiry job cannot be unscheduled successfully
   */
  public void unschedulePaymentConfigEnquiryJob()
    throws Exception {
    paymentConfigEnquiry.unschedulePaymentConfigEnquiryJob();
  }

  /**
   * Enquire payment method availability status (those registered in Portal System)
   * from EGIS Payment Server. The status would then be updated to Portal System database.
   *
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server is returned.
   * @throws Exception Occurs when fails to enquire availability status from EGIS Payment Server or there is database related error in Portal System
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus()
    throws Exception {
    return paymentConfigEnquiry.enquirePaymentMethodAvailStatus();
  }

}
