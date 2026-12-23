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
package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentconfigenquiry;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import hk.gov.gcis.rm.payment.paymentclient.appserver.AppConstants;
import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.PaymentSessionBeanBase;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtdPK;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.paymentconfigenquiry.IPaymentConfigEnquiryDAO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.Queue;
import jakarta.persistence.EntityManager;

import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IJMSScheduler;
import hk.gov.gcis.rm.common.javaee.service.scheduler.IScheduler;
import hk.gov.gcis.rm.payment.datastructure.AvailPaymentMethodInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;

/**
 * Local business interface to perform payment config enquiry business logic.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.15  2014/10/09 09:37:56  kai
 * <br/>Align JPA beans property names to that of old RM entity beans
 * <br/>
 * <br/>Revision 1.14  2014/02/27 08:59:47  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.13  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.12  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.11.2.1  2007/05/21 07:20:52  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>Revision 1.11  2006/12/27 07:26:26  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.10  2006/12/21 08:57:30  alexis
 * <br/>Supports multiple endpoints
 * <br/>
 * <br/>Revision 1.9  2006/11/02 10:05:17  alexis
 * <br/>Make enquirePaymentMethodAvailStatusFromPaymentServer as private method
 * <br/>
 * <br/>Revision 1.8  2006/10/26 06:54:26  alexis
 * <br/>change JNDI name
 * <br/>
 * <br/>Revision 1.7  2006/10/23 09:43:13  stanley
 * <br/>add enquirePaymentMethodAvailStatus()
 * <br/>
 * <br/>Revision 1.6  2006/10/19 03:33:19  alexis
 * <br/>do not init QueueScheduler property at EJB creation
 * <br/>
 * <br/>Revision 1.5  2006/10/18 07:47:38  alexis
 * <br/>Bug fix:
 * <br/>Use hk.gov.gcis.rm.common.utils.XmlUtils.createDomDocument() to create namespace aware document.
 * <br/>Remove org.apache.axis.utils.XMLUtils.newDocument() method because it is not namespace aware
 * <br/>
 * <br/>Revision 1.4  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.3  2006/06/29 08:09:28  stanley
 * <br/>add perf stat and change logInfo message in one line
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:17:06  alexis
 * <br/>Revise Payment Source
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
@Stateless(name="PaymentConfigEnquirySessionEJB")
@PermitAll
@RunAs("keyservice_readonly")
public class PaymentConfigEnquirySessionEJB extends PaymentSessionBeanBase implements ILocalPaymentConfigEnquirySession, IPaymentConfigEnquirySession {

  /**
   * Payment config enquiry job prefix name.
   */
  private static final String JOB_PREFIX = "JOB_RM_PAY_CONFIG_ENQUIRY";

  private String paymentConfigEnquiryQueueName;
  private String paymentConfigEnquiryJMSConnectionFactory;
  private long paymentConfigEnquiryInterval;

  /**
   * Retrieve payment methods registered in Portal System.
   *
   * @return List of payment method details
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<PayMtd> getPaymentMethods()
    throws PaymentException {

    try {

      return m_paymentConfigEnquiryDAO.getPaymentMethods();

    } catch (Exception ex) {

      m_sessionContext.setRollbackOnly();

      //For other exception, treat it as system exception
      PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
      logError("System Exception", pe);
      throw pe;
    }
  }

  /**
   * Schedule payment config enquiry job.
   * <p>
   * <ol>
   * <li>Create jms map message.</li>
   * <li>Set jms message properties.</li>
   * <li>Schedule payment config enquiry job by sending the message to JMS queue.</li>
   * </ol>
   * <p>
   *
   * @throws PaymentException Occurs when jms message cannot be created, job already scheduled or job scheduler is down.
   */
  public void schedulePaymentConfigEnquiryJob()
    throws PaymentException {

    String jobName = JOB_PREFIX;

    try {
      initQueueScheduler();

      MapMessage message = (MapMessage) m_queueScheduler.createMessage(MapMessage.class);

      //Set JMS Message properties
      setMessageProperties(message);

      m_queueScheduler.scheduleJob(jobName, message);

      logInfo("Payment method availability enquiry job [" + jobName + "] is scheduled successfully");

    } catch (Exception ex) {

      logError("Fail to schedule payment method availability enquiry [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

      if (ex instanceof PaymentException exception) {
        throw exception;
      } else {
        //For other exception, treat it as system exception
        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
        throw pe;
      }
    }

  }

  /**
   * Unschedule payment config enquiry job.
   * <p>
   * <ol>
   * <li>Unschedule payment config enquiry job by the job name.</li>
   * </ol>
   * <p>
   *
   * @throws PaymentException Occurs when the job scheduler is down
   */
  public void unschedulePaymentConfigEnquiryJob()
    throws PaymentException {

    String jobName = JOB_PREFIX;

    try {
      initQueueScheduler();

      m_queueScheduler.unscheduleJob(jobName);

      logInfo("Payment config enquiry job [" + jobName + "] is unscheduled successfully");

    } catch (Exception ex) {

      logError("Fail to unschedule payment config enquiry job [" + jobName + "] ", ex);

      m_sessionContext.setRollbackOnly();

      if (ex instanceof PaymentException exception) {
        throw exception;
      } else {
        //For other exception, treat it as system exception
        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
        throw pe;
      }
    }
  }

  /**
   * Enquire payment method availability status (those registered in Portal System)
   * from EGIS Payment Server. The status would then be updated to Portal System database.
   *
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server is returned.
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server or there is database related error in Portal System
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus()
    throws PaymentException {
    try {
      List<PayMtd> paymentMethods = getPaymentMethods();
      List<AvailPaymentMethodInfo> availPaymentMethodInfoList = new ArrayList<AvailPaymentMethodInfo>();
      List<PaymentMethodAvailStatusInfo> paymentMethodAvailStatusInfoList = new ArrayList<PaymentMethodAvailStatusInfo>();

      if (paymentMethods != null) {
    	  for(PayMtd paymentMethod: paymentMethods){
	          AvailPaymentMethodInfo availPaymentMethodInfo = new AvailPaymentMethodInfo();
	          availPaymentMethodInfo.setPaymentMethodCode(paymentMethod.getPaymentMethodCode());
	          availPaymentMethodInfo.setFICode(paymentMethod.getFiCode());
	          availPaymentMethodInfoList.add(availPaymentMethodInfo);
        }
      }

      paymentMethodAvailStatusInfoList = paymentClientKit.enquirePaymentMethodAvailStatus(availPaymentMethodInfoList);
      if (paymentMethodAvailStatusInfoList != null) {
        for (int j = 0; j < paymentMethodAvailStatusInfoList.size(); j++) {
          PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo = paymentMethodAvailStatusInfoList.get(
            j);
          updatePaymentMethod(paymentMethodAvailStatusInfo);
        }
      }
      return paymentMethodAvailStatusInfoList;

    } catch (Exception ex) {

      m_sessionContext.setRollbackOnly();

      //For other exception, treat it as system exception
      PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
      logError("System Exception", pe);
      throw pe;
    }
  }

  private void updatePaymentMethod(PaymentMethodAvailStatusInfo paymentMethodAvailStatusInfo)
    throws RuntimeException, Exception {

    PayMtd payMtd = m_entityManager.find(PayMtd.class, new PayMtdPK(paymentMethodAvailStatusInfo.getFiCode(), paymentMethodAvailStatusInfo.getPaymentMethodCode()));

    Map<String, Object> requestMap = new HashMap<String, Object>();

    requestMap.put(AppConstants.ENTITY_BEAN_ACTIVE_IND, "" + paymentMethodAvailStatusInfo.getActiveInd());

    List<String> keyValueList = new ArrayList<String>();
    keyValueList.add(paymentMethodAvailStatusInfo.getFiCode());
    keyValueList.add(paymentMethodAvailStatusInfo.getPaymentMethodCode());

    logAuditTrail(payMtd, new Date(), DB_PORTAL_SYSTEM_PAY_METHOD, //Table to be modified
      keyValueList, //Primary/composite key values
      requestMap);

    payMtd.update(requestMap);

    logInfo(
      "Payment method availability status enquiry : " + " Payment Method Code ["
      + paymentMethodAvailStatusInfo.getPaymentMethodCode() + "]" + " FI Code [" + paymentMethodAvailStatusInfo.getFiCode() + "]"
      + " Active Indicator [" + paymentMethodAvailStatusInfo.getActiveInd() + "]" + " Status Update Time at Payment Server ["
      + paymentMethodAvailStatusInfo.getStatusUpdateDateTime() + "]");
  }

  private void initQueueScheduler()
    throws Exception {
    paymentConfigEnquiryQueueName = getProperty(AppPropertyNames.PAYMENT_METHOD_AVAIL_ENQ_JMS_QUEUE_JNDI_NAME_PROPERTY);
    paymentConfigEnquiryJMSConnectionFactory = getProperty(AppPropertyNames.PAYMENT_METHOD_AVAIL_ENQ_JMS_CONNECTION_FACTORY_PROPERTY);
    paymentConfigEnquiryInterval = Long.parseLong(getProperty(AppPropertyNames.PAYMENT_METHOD_AVAIL_ENQ_INTERVAL_PROPERTY)) * 1000;

    m_queueScheduler.setConnectionFactoryJNDIName(paymentConfigEnquiryJMSConnectionFactory);
    m_queueScheduler.setDestinationJNDIName(paymentConfigEnquiryQueueName);
    m_queueScheduler.setDestinationType(Queue.class);

  }

  private void setMessageProperties(Message message)
    throws Exception {
    message.setIntProperty(IScheduler.JOB_REPEAT_COUNT_PROPERTY, IScheduler.JOB_REPEAT_COUNT_FOREVER);
    message.setLongProperty(IScheduler.JOB_REPEAT_INTERVAL_PROPERTY, paymentConfigEnquiryInterval);
  }

  @PostConstruct
  private void pc() {
    try {
      m_queueScheduler.setRuntimeProperties(getRuntimeProperties());
      m_paymentConfigEnquiryDAO.setRuntimeProperties(getRuntimeProperties());
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  @Inject
  private IJMSScheduler m_queueScheduler;

  @Inject
  private IPaymentConfigEnquiryDAO m_paymentConfigEnquiryDAO;

  @Resource
  private SessionContext m_sessionContext;

  @Inject @RMResource
  private EntityManager m_entityManager;
}

