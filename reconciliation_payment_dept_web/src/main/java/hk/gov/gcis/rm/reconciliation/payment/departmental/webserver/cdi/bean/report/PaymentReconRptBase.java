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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean.report;

//import Java standard package(s) -- BEGIN

import java.util.List;
import java.util.ResourceBundle;

import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.ReportGeneratorDelegate;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
//import module package(s) -- END

/**
 * Payment reconciliation report bean base.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2014/03/11 09:14:58  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/25 04:54:23  lawman
 * *** empty log message ***
 *
 * Revision 1.1  2014/02/07 09:44:55  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public abstract class PaymentReconRptBase extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public ReportGeneratorDelegate getDelegate() {
    return m_reportGeneratorDelegate;
  }

  public void setDelegate(ReportGeneratorDelegate reportGeneratorDelegate) {
    m_reportGeneratorDelegate = reportGeneratorDelegate;
  }

  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  public String getPaymentMtdName() {
    return m_paymentMtdName;
  }

  public void setPaymentMtdName(String paymentMtdName) {
    m_paymentMtdName = paymentMtdName;
  }

  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  public String getFiName() {
    return m_fiName;
  }

  public void setFiName(String fiName) {
    m_fiName = fiName;
  }

  public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfoList() {
    return m_allPaymentMethodFiInfoList;
  }

  public boolean isGenerateReport() {
    return m_generateReport;
  }

  public void setGenerateReport(boolean generateReport) {
    m_generateReport = generateReport;
  }

  public void setAllPaymentMethodFiInfoList(List<PaymentMethodFiInfo> allPaymentMethodFiInfoList) {
    m_allPaymentMethodFiInfoList = allPaymentMethodFiInfoList;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  protected boolean validate() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;
    boolean hasError = false;
    try {
      if (m_generateReport) {
        if (m_merchantId == null || "".equals(m_merchantId.trim())) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyMerchantID")));
          hasError = true;
        } else if (!m_reportGeneratorDelegate.checkMerchantID(m_merchantId, m_paymentMtdCode, m_fiCode)) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidMerchantID")));
          hasError = true;
        }
      }
    } catch (Exception e) {
      logError(e.toString(), e);
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.systemError")));
      hasError = true;
    }
    return hasError;
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  @PostConstruct
  private void pc() {
    try {
      m_reportGeneratorDelegate = new ReportGeneratorDelegate(getRuntimeProperties());
      m_allPaymentMethodFiInfoList = m_reportGeneratorDelegate.getAllPaymentMethodFiInfo();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("Exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private ReportGeneratorDelegate m_reportGeneratorDelegate;

  private String m_merchantId;
  private String m_paymentMtdCode;
  private String m_paymentMtdName;
  private String m_fiCode;
  private String m_fiName;

  private List<PaymentMethodFiInfo> m_allPaymentMethodFiInfoList;

  private boolean m_generateReport = false;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
