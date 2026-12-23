/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean.passwords;

//import Java standard package(s) -- BEGIN
import java.text.MessageFormat;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.exception.ApplicationException;
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdmin;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Add passwords bean.<br/>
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
@Named("gcis_rm_keyservice_admin_passwords_addPassword")
public class AddPassword extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getId() {
    return m_id;
  }

  public void setId(String id) {
    m_id = id;
  }

  public String getIsAmend() {
    return m_isAmend;
  }

  public void setIsAmend(String isAmend) {
    m_isAmend = isAmend;
  }

  public String getPassword() {
    return m_password;
  }

  public void setPassword(String password) {
    m_password = password;
  }

  public String getPasswordAgain() {
    return m_passwordAgain;
  }

  public void setPasswordAgain(String passwordAgain) {
    m_passwordAgain = passwordAgain;
  }

  public String getUsage() {
    return m_usage;
  }

  public void setUsage(String usage) {
    m_usage = usage;
  }

  public String confirm() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;

    String id = getId();
    String usage = getUsage();
    String password = getPassword();
    String passwordAgain = getPasswordAgain();

    boolean hasError = false;
    Pattern p = Pattern.compile("[^\\p{ASCII}]");

    if (id == null || "".equals(id)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_ID_ERROR)));
      hasError = true;
    } else {
      Matcher m = p.matcher(id);
      if (m.find()) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_INVALID_CHAR), id.substring(m.start(), m.end()))));
        hasError = true;
      }
    }

    if (usage == null || "".equals(usage)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_USAGE_ERROR)));
      hasError = true;
    } else {
      Matcher m = p.matcher(usage);
      if (m.find()) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(WebConstants.PASSWORD_INPUT_USAGE_INVALID_CHAR), usage.substring(m.start(), m.end()))));
        hasError = true;
      }
    }

    if (password == null || "".equals(password)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_TWICE_ERROR)));
      hasError = true;
    } else {
      if (passwordAgain == null || "".equals(passwordAgain) || !passwordAgain.equals(password)) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_TWICE_ERROR)));
        hasError = true;
      }

      Matcher m = p.matcher(password);
      if (m.find()) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_INVALID_CHAR)));
        hasError = true;
      }
    }

    if (hasError)
      return null;
    else
      return "/admin/passwords/addPasswordConfirm";
  }

  public String add() {
    if ("Y".equals(getIsAmend())) {
      setIsAmend(null);
      return "/admin/passwords/addPassword";
    }

    FacesContext facesContext = FacesContext.getCurrentInstance();

    try {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Object passwordAdminObject = sessionMap.get(Constants.PASSWORD_ADMIN_EJB);
      IPasswordAdmin passwordAdmin = (IPasswordAdmin) passwordAdminObject;
        logDebug("AddPassword");

      synchronized (passwordAdmin) {
        passwordAdmin.addPassword(getId(), getUsage(), getPassword().toCharArray());
      }

      return "/admin/passwords/addPasswordAck";
    } catch (ApplicationException e) {
      logError("Exception in add: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return "/admin/passwords/addPassword";
    } catch (Exception e) {
      logError("Exception in add: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/passwords/addPassword";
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
  private String m_id;
  private String m_isAmend;
  private String m_password;
  private String m_passwordAgain;
  private String m_usage;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
