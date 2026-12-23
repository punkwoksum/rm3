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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean.keycert;

//import Java standard package(s) -- BEGIN
import java.util.Map;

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
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * List keys and certificates bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/03/03 09:59:50  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/01/28 12:35:12  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_keyservice_admin_keycert_listKeyCert")
public class ListKeyCert extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getFriendlyAlias() {
    return m_friendlyAlias;
  }

  public void setFriendlyAlias(String friendlyAlias) {
    m_friendlyAlias = friendlyAlias;
  }

  public String getValidity() {
    return m_validity;
  }

  public void setValidity(String validity) {
    m_validity = validity;
  }

  public void retrieve(ComponentSystemEvent event) throws Exception {
    search();
  }

  public String search() throws Exception {
    Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();

    Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
    IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
      logDebug("ListKeyCert");

    Map map = null;
    synchronized(keyAdmin) {
      if (getValidity() != null && !"".equals(getValidity())) {
        map = keyAdmin.getByCriteria(getFriendlyAlias(), getValidity());
      } else {
        map = keyAdmin.getAllEntries();
      }
    }
    sessionMap.put(WebConstants.KEY_COLLECTION_ATTRIBUTE_NAME, map);

    return "/admin/keycert/keyServiceMain";
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_friendlyAlias;
  private String m_validity;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
