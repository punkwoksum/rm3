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

import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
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
//import module package(s) -- END

/**
 * Change passwords bean.<br/>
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
@Named("gcis_rm_keyservice_admin_passwords_changePassword")
public class ChangePassword extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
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

  public String change() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());

    try {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Object passwordAdminObject = sessionMap.get(Constants.PASSWORD_ADMIN_EJB);
      IPasswordAdmin passwordAdmin = (IPasswordAdmin) passwordAdminObject;
        logDebug("ChangePassword");

      String pwd = getPassword();

      if (pwd == null || "".equals(pwd.trim())) {
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_ERROR)));
        return null;
      } else if (!pwd.equals(getPasswordAgain())) {
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_TWICE_ERROR)));
        return null;
      } else {
        Pattern p = Pattern.compile("[^\\p{ASCII}]");
        Matcher m = p.matcher(pwd);
        if (m.find()) {
          facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.PASSWORD_INPUT_PASSWORD_INVALID_CHAR)));
          return null;
        }
      }

      synchronized (passwordAdmin) {
        passwordAdmin.changePassword(m_listPassword.getId(), m_listPassword.getUsage(), getPassword().toCharArray());
      }

      return "/admin/passwords/chgPasswordAck";
    } catch (ApplicationException e) {
      logError("Exception in change: ", e);
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return null;
    } catch (Exception e) {
      logError("Exception in change: ", e);
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return null;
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
  private String m_password;
  private String m_passwordAgain;

  @Inject
  private ListPassword m_listPassword;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
