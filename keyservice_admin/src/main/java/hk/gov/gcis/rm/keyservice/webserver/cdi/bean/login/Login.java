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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean.login;

//import Java standard package(s) -- BEGIN
import java.util.Map;
import java.util.ResourceBundle;

import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin;
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdmin;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManager;
import hk.gov.gcis.rm.keyservice.authentication.TwoPhaseAuthenticationCallback;
import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Login bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/28 12:35:13  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_keyservice_admin_login_login")
public class Login extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getKeystorePassPhrase() {
    return m_keystorePassPhrase;
  }

  public void setKeystorePassPhrase(String keystorePassPhrase) {
    m_keystorePassPhrase = keystorePassPhrase;
  }

  public String getKeyPassPhrase() {
    return m_keyPassPhrase;
  }

  public void setKeyPassPhrase(String keyPassPhrase) {
    m_keyPassPhrase = keyPassPhrase;
  }

  public String login() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      char[] p1 = getKeystorePassPhrase().toCharArray();
      char[] p2 = getKeyPassPhrase().toCharArray();

      ksm.init(p1, p2, TwoPhaseAuthenticationCallback.CLASS_NAME);

      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      passwordAdmin.init(p1, p2, TwoPhaseAuthenticationCallback.CLASS_NAME);
      sessionMap.put(Constants.PASSWORD_ADMIN_EJB, passwordAdmin);

      keyAdmin.init(p1, p2, TwoPhaseAuthenticationCallback.CLASS_NAME);
      sessionMap.put(Constants.KEY_ADMIN_EJB, keyAdmin);

      sessionMap.put(WebConstants.LOGIN_SUCCESS_ATTRIBUTE_NAME, WebConstants.LOGIN_SUCCESS_FLAG);
      return "/admin/keycert/keyServiceMain";
    } catch (Exception e) {
      logError("Exception in login: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_PASSPHRASE_ERROR)));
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
  @EJB(lookup=GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyAdmin!hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin")
  private IKeyAdmin keyAdmin;

  @EJB(lookup=GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyServiceManager!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManager")
  private IKeyServiceManager ksm;

  @EJB(lookup=GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PasswordAdmin!hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdmin")
  private IPasswordAdmin passwordAdmin;

  private String m_keystorePassPhrase;
  private String m_keyPassPhrase;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
