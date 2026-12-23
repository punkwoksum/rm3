/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean;

//import Java standard package(s) -- BEGIN
import hk.gov.gcis.rm.reconciliation.payment.exception.ValidationException;
import hk.gov.gcis.rm.reconciliation.payment.utils.Validators;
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
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.PaymentReconciliatorDelegate;
//import module package(s) -- END

/**
 * Perform payment reconciliation bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/02/07 09:44:55  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_payment_reconciliation_dept_paymentReconciliator")
public class PaymentReconciliator extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getPaymentMethodCode() {
    return m_paymentMethodCode;
  }

  public void setPaymentMethodCode(String paymentMethodCode) {
    m_paymentMethodCode = paymentMethodCode;
  }

  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  public String confirm() {
    String RETURN_MESSAGE = "resultMessage";
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
        Validators.validatePaymentFiCode(m_paymentMethodCode, m_fiCode);
        new PaymentReconciliatorDelegate(getRuntimeProperties()).performPaymentReconciliation(m_paymentMethodCode, m_fiCode);
        facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, "Import FI Recon File Action is executed successfully");

    } catch (ValidationException e) {
      facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE, e.getMessage());
    } catch (RuntimeException e) {
      logError("Runtime Exception raised ", e);
      facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE,
          "Fail perform payment reconciliation: <br>&nbsp;&nbsp;&nbsp;&nbsp;" + e);
    } catch (Exception e) {
      logError("General Exception raised ", e);
      facesContext.getExternalContext().getRequestMap().put(RETURN_MESSAGE,
          "Fail perform payment reconciliation: <br>&nbsp;&nbsp;&nbsp;&nbsp;" + e);

    }
    return "/performPaymentReconciliator";
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_paymentMethodCode;
  private String m_fiCode;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
