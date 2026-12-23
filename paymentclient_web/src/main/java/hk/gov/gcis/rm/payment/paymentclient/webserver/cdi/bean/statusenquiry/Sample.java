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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.statusenquiry;

//import Java standard package(s) -- BEGIN
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END

/**
 * Payment status enquiry sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_statusenquiry_sample")
public class Sample extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public Sample() {
    super();

    m_applicationId = "TEST";
    m_branchCode = "00";
  }

  public String getApplicationRefId() {
    return m_applicationRefId;
  }

  public void setApplicationRefId(String applicationRefId) {
    m_applicationRefId = applicationRefId;
  }

  public String getApplicationId() {
    return m_applicationId;
  }

  public void setApplicationId(String applicationId) {
    m_applicationId = applicationId;
  }

  public String getBranchCode() {
    return m_branchCode;
  }

  public void setBranchCode(String branchCode) {
    m_branchCode = branchCode;
  }

  public String submitStatusEnquiryRequest() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      //Get Application Ref. ID
      if (m_applicationRefId.length() > 40) {
        facesContext.addMessage(null, new FacesMessage("Invalid applicationRefID"));
        return "/statusenquiry/sample/enqerror";
      }

      //Get Application ID
      if (m_applicationId.length() > 8) {
        facesContext.addMessage(null, new FacesMessage("Invalid applicationID"));
        return "/statusenquiry/sample/enqerror";
      }

      //Get Branch Code ('00' if no branch code)
      if (m_branchCode.length() > 2) {
        facesContext.addMessage(null, new FacesMessage("Invalid branchCode"));
        return "/statusenquiry/sample/enqerror";
      }

      //Start calling payment API
      IPaymentClient client = new PaymentClient();

      //Get payment status in PSDR format from local database
      PSDR psdr = client.enquirePaymentStatus(m_applicationId, m_branchCode, m_applicationRefId);

      if (psdr != null) {
        facesContext.getExternalContext().getRequestMap().put(WebConstants.PSDR_STATUS, psdr);
        return "/statusenquiry/sample/enqsuccess";
      }

      return "/statusenquiry/sample/enqerror";
    } catch (PaymentException e) {
      logError("Payment Exception when calling IPaymentClient#enquirePaymentStatus e.getErrorCode() : " + e.getErrorCode() + " e.getCause() : " + e.getCause() + " e.getMessage() : " + e.getMessage() + " e.getCanRetry() : " + e.getCanRetry());
      return "/statusenquiry/sample/enqerror";
    } catch (Exception e) {
      logError("Exception in submitStatusEnquiryRequest: ", e);
      facesContext.addMessage(null, new FacesMessage("System error"));
      return "/statusenquiry/sample/enqerror";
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
  private String m_applicationRefId;
  private String m_applicationId;
  private String m_branchCode;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
