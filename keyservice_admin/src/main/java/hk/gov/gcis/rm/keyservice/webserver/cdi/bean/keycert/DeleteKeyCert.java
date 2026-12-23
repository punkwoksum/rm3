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
import java.io.Serializable;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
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
import hk.gov.gcis.rm.common.exception.ApplicationException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreIndexVO;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Delete keys and certificates bean.<br/>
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
@SessionScoped
@Named("gcis_rm_keyservice_admin_keycert_deleteKeyCert")
public class DeleteKeyCert extends EnvPropertiesBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getKeyStoreIndex() {
    return m_keyStoreIndex;
  }

  public void setKeyStoreIndex(String keyStoreIndex) {
    m_keyStoreIndex = keyStoreIndex;
  }

  public String getCertLoc() {
    return m_certLoc;
  }

  public void setCertLoc(String certLoc) {
    m_certLoc = certLoc;
  }

  public String getFriendlyAlias() {
    return m_friendlyAlias;
  }

  public void setFriendlyAlias(String friendlyAlias) {
    m_friendlyAlias = friendlyAlias;
  }

  public String getIsKey() {
    return m_isKey;
  }

  public void setIsKey(String isKey) {
    m_isKey = isKey;
  }

  public String getIssuer() {
    return m_issuer;
  }

  public void setIssuer(String issuer) {
    m_issuer = issuer;
  }

  public String getPassword() {
    return m_password;
  }

  public void setPassword(String password) {
    m_password = password;
  }

  public String getRealAlias() {
    return m_realAlias;
  }

  public void setRealAlias(String realAlias) {
    m_realAlias = realAlias;
  }

  public String getStoreType() {
    return m_storeType;
  }

  public void setStoreType(String storeType) {
    m_storeType = storeType;
  }

  public String getValidFrom() {
    return m_validFrom;
  }

  public void setValidFrom(String validFrom) {
    m_validFrom = validFrom;
  }

  public String getValidTo() {
    return m_validTo;
  }

  public void setValidTo(String validTo) {
    m_validTo = validTo;
  }

  public String start() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      SimpleDateFormat df = new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Map map = (Map) sessionMap.get(WebConstants.KEY_COLLECTION_ATTRIBUTE_NAME);

      KeyStoreIndexVO indexVo = (KeyStoreIndexVO) map.get(getKeyStoreIndex());

      setFriendlyAlias(indexVo.getFriendlyAlias());
      setRealAlias(indexVo.getRealAlias());
      setIssuer(indexVo.getIssuerCN());
      setValidFrom(df.format(indexVo.getValidFrom()));
      setValidTo(df.format(indexVo.getValidTo()));
      setCertLoc(indexVo.getKsInfo().getStoreLocation());
      setStoreType(indexVo.getKsInfo().getStoreType());

      return "/admin/keycert/delKeyCert";
    } catch (Exception e) {
      logError("Exception in start: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/keycert/delKeyCert";
    }
  }

  public String delete() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      SimpleDateFormat df = new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
      IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
        logDebug("DeleteKeyCert");
      
      if ("Y".equals(getIsKey())) {
        String password = getPassword();
        if (password == null || "".equals(password)) {
          ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_KEY_PASSWORD_ERROR)));
          return "/admin/keycert/delKeyCert";
        } else {
          synchronized (keyAdmin) {
            keyAdmin.deleteKey(getFriendlyAlias(), df.parse(getValidFrom()), getPassword().toCharArray());
          }
        }
      } else {
        synchronized (keyAdmin) {
          keyAdmin.deleteCert(getFriendlyAlias(), df.parse(getValidFrom()));
        }
      }

      m_keyStoreIndex = null;
      m_certLoc = null;
      m_friendlyAlias = null;
      m_isKey = null;
      m_issuer = null;
      m_password = null;
      m_realAlias = null;
      m_storeType = null;
      m_validFrom = null;
      m_validTo = null;

      return "/admin/keycert/delKeyCertAck";
    } catch (ApplicationException e) {
      logError("Exception in delete: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return "/admin/keycert/delKeyCert";
    } catch (Exception e) {
      logError("Exception in delete: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/keycert/delKeyCert";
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
  private String m_keyStoreIndex;
  private String m_certLoc;
  private String m_friendlyAlias;
  private String m_isKey;
  private String m_issuer;
  private String m_password;
  private String m_realAlias;
  private String m_storeType;
  private String m_validFrom;
  private String m_validTo;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
