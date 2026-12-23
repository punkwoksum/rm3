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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.onlinepayment;

//import Java standard package(s) -- BEGIN
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
import java.text.SimpleDateFormat;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.ConfigurableNavigationHandler;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ComponentSystemEvent;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IPaymentQueryString;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END

/**
 * Online payment sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.4.2.3  2017/04/28 09:29:11  marcus
 * *** empty log message ***
 *
 * Revision 1.4.2.2  2017/03/22 08:53:36  marcus
 * change paymentOption to payOptionValue
 *
 * Revision 1.4.2.1  2017/03/21 02:56:57  marcus
 * Support mobile payment
 *
 * Revision 1.4  2014/03/07 11:14:04  kai
 * *** empty log message ***
 *
 * Revision 1.3  2014/03/03 10:08:42  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/27 12:07:54  kai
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
@Named("gcis_rm_paymentclient_onlinepayment_sample")
public class Sample extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public Sample() {
    super();

    String currentDt = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    m_transactionId = "TXNID" + currentDt;
    m_applicationRefId = "APPREFID" + currentDt;
    m_applicationId = "TEST";
    m_branchCode = "00";
    m_currencyCode =  ICurrencyCodes.HKD;
    m_paymentAmount = "999.99";
    m_locale = "en";

    HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    String requestURL = request.getRequestURL().toString();
    String contextPath = request.getContextPath();
    m_portalSystemReturnURL = requestURL.substring(0, requestURL.indexOf(contextPath) + contextPath.length()) + "/onlinepayment/sample/receivePaymentResult.jsf";
    m_payOptionValue = request.getParameter("payOption");
    
    Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
    if(sessionMap!=null){
    	m_applicationId=(String)sessionMap.get(WebConstants.FORM_APP_ID);
    	m_branchCode=(String)sessionMap.get(WebConstants.FORM_BRANCH_CODE);
    	m_currencyCode=(String)sessionMap.get(WebConstants.FORM_CURRENCY_CODE);
    	m_paymentAmount=(String)sessionMap.get(WebConstants.FORM_PAYMENT_AMOUNT);
    	m_locale=(String)sessionMap.get(WebConstants.FORM_LOCALE);
    }
  }

  public String getTransactionId() {
    return m_transactionId;
  }

  public void setTransactionId(String transactionId) {
    m_transactionId = transactionId;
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

  public String getCurrencyCode() {
    return m_currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    m_currencyCode = currencyCode;
  }

  public String getPaymentAmount() {
    return m_paymentAmount;
  }

  public void setPaymentAmount(String paymentAmount) {
    m_paymentAmount = paymentAmount;
  }

  public String getLocale() {
    return m_locale;
  }

  public void setLocale(String locale) {
    m_locale = locale;
  }

  public String getPortalSystemReturnURL() {
    return m_portalSystemReturnURL;
  }

  public void setPortalSystemReturnURL(String portalSystemReturnURL) {
    m_portalSystemReturnURL = portalSystemReturnURL;
  }

  public String getPrefPaymentMethods() {
    return m_prefPaymentMethods;
  }

  public void setPrefPaymentMethods(String prefPaymentMethods) {
    m_prefPaymentMethods = prefPaymentMethods;
  }
  
  public String getPayOptionValue() {
		return m_payOptionValue;
	}

	public void setPayOptionValue(String payOptionValue) {
		this.m_payOptionValue = payOptionValue;
	}
  
  public String submitPaymentRequest() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      //Get Tx ID (Generated from TP modules)
      if (m_transactionId.length() > 40) {
        facesContext.addMessage(null, new FacesMessage("Invalid transactionID"));
        return null;
      }
      //Get Application Ref. ID (Generated by application)
      if (m_applicationRefId.length() > 40) {
        facesContext.addMessage(null, new FacesMessage("Invalid applicationRefID"));
        return null;
      }
      //Get Application ID
      if (m_applicationId.length() > 8) {
        facesContext.addMessage(null, new FacesMessage("Invalid applicationID"));
        return null;
      }
      //Get Branch Code ('00' if no branch code)
      if (m_branchCode.length() > 2) {
        facesContext.addMessage(null, new FacesMessage("Invalid branchCode"));
        return null;
      }
      //Get Currency Code (e.g. HKD)
      if (m_currencyCode.length() > 3) {
        facesContext.addMessage(null, new FacesMessage("Invalid currencyCode"));
        return null;
      }

      double paymentAmountDouble = 0.0;
      try {
        paymentAmountDouble = Double.parseDouble(m_paymentAmount);
      } catch (Exception e) {
        //Set an invalid value
        paymentAmountDouble = -9999;
      }

      //Get Return URL
      if (m_portalSystemReturnURL.length() > 512) {
        facesContext.addMessage(null, new FacesMessage("Invalid returnURL"));
        return null;
      }
      //Get Preferred payment methods (if override the value from local database)
      if (m_prefPaymentMethods == null) m_prefPaymentMethods = "";
      //Convert the locale variant to standard java locale code (i.e. Locale.ENGLISH | Locale.TRADITIONAL_CHINESE | Locale.SIMPLIFIED_CHINESE)
      Locale localeCode = LocaleConverter.convertLocale(m_locale);

      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      //Optional : Save the attribute values in http session (used in payment error/fail case)
      ///////////////////////////////////////////////////////////////////////////////////////////
      sessionMap.put(WebConstants.FORM_TRAN_ID, m_transactionId);
      sessionMap.put(WebConstants.FORM_APP_ID, m_applicationId);
      sessionMap.put(WebConstants.FORM_BRANCH_CODE, m_branchCode);
      sessionMap.put(WebConstants.FORM_APP_REF_ID, m_applicationRefId);
      sessionMap.put(WebConstants.FORM_PAYMENT_AMOUNT, m_paymentAmount);
      sessionMap.put(WebConstants.FORM_LOCALE, m_locale);
      sessionMap.put(WebConstants.FORM_CURRENCY_CODE, m_currencyCode);
      sessionMap.put(WebConstants.FORM_PORTAL_SYSTEM_RETURN_URL, m_portalSystemReturnURL);
      sessionMap.put(WebConstants.FORM_PREF_PAYMENT_METHODS, m_prefPaymentMethods);
      sessionMap.put(WebConstants.FORM_PAY_OPTION_VALUE, m_payOptionValue);
      ///////////////////////////////////////////////////////////////////////////////////////////

      //Start calling payment API
      IPaymentClient client = new PaymentClient();

      List<String> preferredPaymentMethodsList = new ArrayList<String>();
      if (m_prefPaymentMethods == null || "".equals(m_prefPaymentMethods))
        //Get available payment methods from local database
        preferredPaymentMethodsList = client.getAvailablePaymentMethodList(m_applicationId, m_branchCode, m_currencyCode, paymentAmountDouble);
      else {
        //for testing only
        StringTokenizer tokenizer = new StringTokenizer(m_prefPaymentMethods, ",");
        while (tokenizer.hasMoreTokens())
          preferredPaymentMethodsList.add(tokenizer.nextToken().trim());
      }

      //The available methods can be further selected/filtered (based on to the application logic)
      //and passed to the below API finally
      String paymentServerRedirectURL =null;
      if(m_payOptionValue==null|| m_payOptionValue.trim().length()==0){
    	  paymentServerRedirectURL = client.submitPaymentRequest(m_transactionId, m_applicationId, m_branchCode, m_applicationRefId, m_currencyCode, paymentAmountDouble, localeCode, m_portalSystemReturnURL, preferredPaymentMethodsList);
      }else{
    	  paymentServerRedirectURL = client.submitPaymentRequest(m_transactionId, m_applicationId, m_branchCode, m_applicationRefId, m_currencyCode, paymentAmountDouble, localeCode, m_portalSystemReturnURL, m_payOptionValue);
      }
      //End calling payment API

      facesContext.getExternalContext().redirect(paymentServerRedirectURL);
      facesContext.responseComplete();

      return null;
    } catch (Exception e) {
      logError("Exception in submitPaymentRequest: ", e);
      facesContext.addMessage(null, new FacesMessage("System error"));
      return null;
    }
  }

  public void receivePaymentResult(ComponentSystemEvent event) {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      //Retreive receipt token and transaction ID redirected from EGIS Payment Server (via query string)
      String transactionId = facesContext.getExternalContext().getRequestParameterMap().get(IPaymentQueryString.TRANSACTION_ID);
      String receiptToken = facesContext.getExternalContext().getRequestParameterMap().get(IPaymentQueryString.RECEIPT_TOKEN);

      if (receiptToken != null && transactionId != null) {
        try {
          //Start calling payment API
          IPaymentClient client = new PaymentClient();

          PSDR psdr = client.receivePaymentResult(transactionId, receiptToken);
          //End calling payment API

          facesContext.getExternalContext().getRequestMap().put(WebConstants.PSDR_STATUS, psdr);

          if (IPaymentStatus.APPROVED.equals(psdr.getPaymentStatus())) {
            ((ConfigurableNavigationHandler) facesContext.getApplication().getNavigationHandler()).performNavigation("/onlinepayment/sample/ack");
            return;
          } else {
            ((ConfigurableNavigationHandler) facesContext.getApplication().getNavigationHandler()).performNavigation("/onlinepayment/sample/fail");
            return;
          }
        } catch (PaymentException e) {
          logError("Payment Exception when calling IPaymentClient#recievePaymentResult e.getErrorCode() : " + e.getErrorCode() + " e.getCause() : " + e.getCause() + " e.getMessage() : " + e.getMessage() + " e.getCanRetry() : " + e.getCanRetry());

          if (IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(e.getErrorCode())) {
            ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("paymentclient.msg.no.available.payment.method")));
          } else {
            ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage("paymentclient.msg.payment.exception"));
          }

          facesContext.getExternalContext().getRequestMap().put(WebConstants.PAYMENT_EXCEPTION, e);

          ((ConfigurableNavigationHandler) facesContext.getApplication().getNavigationHandler()).performNavigation("/onlinepayment/sample/error");
          return;
        }
      } else {
        ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage("paymentclient.msg.payment.exception"));
        ((ConfigurableNavigationHandler) facesContext.getApplication().getNavigationHandler()).performNavigation("/onlinepayment/sample/error");
        return;
      }
    } catch (Exception e) {
      logError("Exception in receivePaymentResult: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage("paymentclient.msg.payment.exception"));
      ((ConfigurableNavigationHandler) facesContext.getApplication().getNavigationHandler()).performNavigation("/onlinepayment/sample/error");
      return;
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
  private String m_transactionId;
  private String m_applicationRefId;
  private String m_applicationId;
  private String m_branchCode;
  private String m_currencyCode;
  private String m_paymentAmount;
  private String m_locale;
  private String m_portalSystemReturnURL;
  private String m_prefPaymentMethods;
  private String m_payOptionValue;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
