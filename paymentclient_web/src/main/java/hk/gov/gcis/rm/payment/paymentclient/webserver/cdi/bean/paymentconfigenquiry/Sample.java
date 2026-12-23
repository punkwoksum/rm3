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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.paymentconfigenquiry;

//import Java standard package(s) -- BEGIN
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodAvailStatusInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END

/**
 * Payment configuration enquiry sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1.2.1  2017/03/21 02:56:57  marcus
 * Support mobile payment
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
@Named("gcis_rm_paymentclient_paymentconfigenquiry_sample")
public class Sample extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String submitPaymentConfigEnquiryRequest() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      //Start calling payment API
      IPaymentClient client = new PaymentClient();

      //Enquire payment availability status
      List<PaymentMethodAvailStatusInfo> paymentAvailabilityStatus = client.enquirePaymentMethodAvailStatus();

      if (paymentAvailabilityStatus != null) {
        facesContext.getExternalContext().getRequestMap().put(WebConstants.PAYMENT_METHOD_AVAIL_STATUS, paymentAvailabilityStatus);
        return "/paymentconfigenquiry/sample/enqsuccess";
      }

      return "/paymentconfigenquiry/sample/enqerror";
    } catch (PaymentException e) {
      logError("Payment Exception when calling IPaymentClient#enquirePaymentMethodAvailStatus e.getErrorCode() : " + e.getErrorCode() + " e.getCause() : " + e.getCause() + " e.getMessage() : " + e.getMessage() + " e.getCanRetry() : " + e.getCanRetry());
      return "/paymentconfigenquiry/sample/enqerror";
    } catch (Exception e) {
      logError("Exception in submitPaymentConfigEnquiryRequest: ", e);
      return "/paymentconfigenquiry/sample/enqerror";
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
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
