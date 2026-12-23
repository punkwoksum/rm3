/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.schedulejob;

//import Java standard package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.BackgroundRecoveryDelegate;
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.PaymentConfigEnquiryDelegate;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Job scheduling bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/03/07 11:14:04  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/01/29 09:08:12  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_schedulejob_scheduler")
public class Scheduler extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getTask() {
    return m_task;
  }

  public void setTask(String task) {
    m_task = task;
  }

  public String backgroundRecovery() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      if ("scheduleJob".equalsIgnoreCase(m_task)) {
        new BackgroundRecoveryDelegate(getRuntimeProperties()).scheduleBackgroundRecoveryJob();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Background Recovery Job is scheduled successfully");
        return "/schedulejob/schedule";
      } else if ("unscheduleJob".equalsIgnoreCase(m_task)) {
        new BackgroundRecoveryDelegate(getRuntimeProperties()).unscheduleBackgroundRecoveryJob();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Background Recovery Job is un-scheduled successfully");
        return "/schedulejob/schedule";
      } else if ("runJob".equalsIgnoreCase(m_task)) {
        new BackgroundRecoveryDelegate(getRuntimeProperties()).enquirePaymentStatusFromPaymentServer();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Background Recovery Job is executed successfully");
        return "/schedulejob/schedule";
      } else
        throw new Exception("No job task is executed");
    } catch (Exception e) {
      logError("Fail to schedule/un-schedule/run Background Recovery Job", e);
      facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Fail to schedule/un-schedule/run Background Recovery Job: <br/>&nbsp;&nbsp;&nbsp;&nbsp;" + e);
      return "/schedulejob/schedule";
    }
  }

  public String paymentConfigEnquiry() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      if ("scheduleJob".equalsIgnoreCase(m_task)) {
        new PaymentConfigEnquiryDelegate(getRuntimeProperties()).schedulePaymentConfigEnquiryJob();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Payment Method Availability Enquiry Job is scheduled successfully");
        return "/schedulejob/schedule";
      } else if ("unscheduleJob".equalsIgnoreCase(m_task)) {
        new PaymentConfigEnquiryDelegate(getRuntimeProperties()).unschedulePaymentConfigEnquiryJob();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Payment Method Availability Enquiry Job is un-scheduled successfully");
        return "/schedulejob/schedule";
      } else if ("runJob".equalsIgnoreCase(m_task)) {
        new PaymentConfigEnquiryDelegate(getRuntimeProperties()).enquirePaymentMethodAvailStatus();
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Payment Method Availability Enquiry Job is executed successfully");
        return "/schedulejob/schedule";
      } else
        throw new Exception("No job task is executed");
    } catch (Exception e) {
      logError("Fail to schedule/un-schedule Payment Method Availability Enquiry Job", e);
      facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Fail to schedule/un-schedule Payment Method Availability Enquiry Job: <br/>&nbsp;&nbsp;&nbsp;&nbsp;" + e);
      return "/schedulejob/schedule";
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_task;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private final static String RETURN_MESSAGE = "resultMessage";
  //private constant(s) -- END
}
