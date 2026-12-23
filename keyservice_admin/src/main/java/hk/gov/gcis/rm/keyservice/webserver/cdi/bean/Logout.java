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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean;

//import Java standard package(s) -- BEGIN
import java.util.Map;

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
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin;
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdmin;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
//import module package(s) -- END

/**
 * Logout bean.<br/>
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
@Named("gcis_rm_keyservice_admin_logout")
public class Logout extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String logout() {
    Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();

    Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
    IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
      logDebug("Logout");

    if (keyAdmin != null) {
      try {
        keyAdmin.remove();
      } catch (Exception ignore) {}
    }

    Object passwordAdminObject = sessionMap.get(Constants.PASSWORD_ADMIN_EJB);
    IPasswordAdmin passwordAdmin = (IPasswordAdmin) passwordAdminObject;

    if (passwordAdmin != null) {
      try {
        passwordAdmin.remove();
      } catch (Exception ignore) {}
    }

    FacesContext.getCurrentInstance().getExternalContext().invalidateSession();

    return "/admin/login/loginKeyServiceAdmin?faces-redirect=true";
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
