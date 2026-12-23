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

import java.util.List;

import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;
import jakarta.ejb.Local;

import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Local business interface to perform payment config enquiry business logic.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.2  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/11/02 10:05:17  alexis
 * <br/>Make enquirePaymentMethodAvailStatusFromPaymentServer as private method
 * <br/>
 * <br/>Revision 1.4  2006/10/23 09:43:13  stanley
 * <br/>add enquirePaymentMethodAvailStatus()
 * <br/>
 * <br/>Revision 1.3  2006/10/06 09:13:49  alexis
 * <br/>move soap action and soap end point properties to ejb tier
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:17:05  alexis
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
@Local
public interface ILocalPaymentConfigEnquirySession {

  /**
   * Retrieve payment methods registered in Portal System.
   *
   * @return List of payment method details
   * @throws PaymentException Occurs when there is database related error in Portal System
   */
  public List<PayMtd> getPaymentMethods()
    throws PaymentException;

  /**
   * Schedule payment config enquiry job.
   *
   * @throws PaymentException Occurs job cannot be scheduled.
   */
  public void schedulePaymentConfigEnquiryJob()
    throws PaymentException;

  /**
   * Unschedule payment config enquiry job.
   *
   * @throws PaymentException Occurs job cannot be unscheduled.
   */
  public void unschedulePaymentConfigEnquiryJob()
    throws PaymentException;

  /**
   * Enquire payment method availability status (those registered in Portal System)
   * from EGIS Payment Server. The status would then be updated to Portal System database.
   *
   * @return List of payment method code, fi code, active status and status update time in EGIS Payment Server is returned.
   * @throws PaymentException Occurs when fails to enquire availability status from EGIS Payment Server or there is database related error in Portal System
   */
  public List<PaymentMethodAvailStatusInfo> enquirePaymentMethodAvailStatus()
    throws PaymentException;
}
