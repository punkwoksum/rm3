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
import java.util.Map;

import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ComponentSystemEvent;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdmin;
//import module package(s) -- END

/**
 * List passwords bean.<br/>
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
@Named("gcis_rm_keyservice_admin_passwords_listPassword")
public class ListPassword extends EnvPropertiesBase {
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

  public String getUsage() {
    return m_usage;
  }

  public void setUsage(String usage) {
    m_usage = usage;
  }

  public void retrieve(ComponentSystemEvent event) throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

    Object passwordAdminObject = sessionMap.get(Constants.PASSWORD_ADMIN_EJB);
    IPasswordAdmin passwordAdmin = (IPasswordAdmin) passwordAdminObject;
      logDebug("ListPassword");

    synchronized(passwordAdmin) {
      sessionMap.put(WebConstants.PASSWORD_COLLECTION_ATTRIBUTE_NAME, passwordAdmin.retrieveAllPasswords());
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
  private String m_usage;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
