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
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin;
import hk.gov.gcis.rm.common.exception.ApplicationException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreIndexVO;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreInfoVO;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Change validity of keys and certificates bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/28 12:35:12  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@SessionScoped
@Named("gcis_rm_keyservice_admin_keycert_changeValidity")
public class ChangeValidity extends EnvPropertiesBase implements Serializable {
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

  public String getFriendlyAlias() {
    return m_friendlyAlias;
  }

  public void setFriendlyAlias(String friendlyAlias) {
    m_friendlyAlias = friendlyAlias;
  }

  public String getIsAmend() {
    return m_isAmend;
  }

  public void setIsAmend(String isAmend) {
    m_isAmend = isAmend;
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

  public String getOrigValidFrom() {
    return m_origValidFrom;
  }

  public void setOrigValidFrom(String origValidFrom) {
    m_origValidFrom = origValidFrom;
  }

  public String getRealAlias() {
    return m_realAlias;
  }

  public void setRealAlias(String realAlias) {
    m_realAlias = realAlias;
  }

  public String getStoreLoc() {
    return m_storeLoc;
  }

  public void setStoreLoc(String storeLoc) {
    m_storeLoc = storeLoc;
  }

  public String getStoreType() {
    return m_storeType;
  }

  public void setStoreType(String storeType) {
    m_storeType = storeType;
  }

  public String getValidFrom() {
    if (m_validFromDate != null) m_validFrom = m_validFromDate.getDay() + "/" + m_validFromDate.getMonth() + "/" + m_validFromDate.getYear() + " " + m_validFromDate.getHour() + ":" + m_validFromDate.getMinute() + ":" + m_validFromDate.getSecond();
    return m_validFrom;
  }

  public void setValidFrom(String validFrom) {
    m_validFrom = validFrom;
    if (validFrom == null)
      m_validFromDate = null;
    else {
      m_validFromDate.setDay(validFrom.substring(0, 2));
      m_validFromDate.setMonth(validFrom.substring(3, 5));
      m_validFromDate.setYear(validFrom.substring(6, 10));
      m_validFromDate.setHour(validFrom.substring(11, 13));
      m_validFromDate.setMinute(validFrom.substring(14, 16));
      m_validFromDate.setSecond(validFrom.substring(17, 19));
    }
  }

  public ValidityDate getValidFromDate() {
    return m_validFromDate;
  }

  public void setValidFromDate(ValidityDate validFromDate) {
    m_validFromDate = validFromDate;
  }

  public String getValidTo() {
    if (m_validToDate != null) m_validTo = m_validToDate.getDay() + "/" + m_validToDate.getMonth() + "/" + m_validToDate.getYear() + " " + m_validToDate.getHour() + ":" + m_validToDate.getMinute() + ":" + m_validToDate.getSecond();
    return m_validTo;
  }

  public void setValidTo(String validTo) {
    m_validTo = validTo;
    if (validTo == null)
      m_validToDate = null;
    else {
      m_validToDate.setDay(validTo.substring(0, 2));
      m_validToDate.setMonth(validTo.substring(3, 5));
      m_validToDate.setYear(validTo.substring(6, 10));
      m_validToDate.setHour(validTo.substring(11, 13));
      m_validToDate.setMinute(validTo.substring(14, 16));
      m_validToDate.setSecond(validTo.substring(17, 19));
    }
  }

  public ValidityDate getValidToDate() {
    return m_validToDate;
  }

  public void setValidToDate(ValidityDate validToDate) {
    m_validToDate = validToDate;
  }

  public String start() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      SimpleDateFormat df = new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Map map = (Map) sessionMap.get(WebConstants.KEY_COLLECTION_ATTRIBUTE_NAME);

      KeyStoreIndexVO indexVo = (KeyStoreIndexVO) map.get(getKeyStoreIndex());
      KeyStoreInfoVO infoVo = (KeyStoreInfoVO) indexVo.getKsInfo();

      setRealAlias(indexVo.getRealAlias());
      setIssuer(indexVo.getIssuerCN());
      setFriendlyAlias(indexVo.getFriendlyAlias());
      setStoreType(infoVo.getStoreType());
      setStoreLoc(infoVo.getStoreLocation());

      String origValidFrom = df.format(indexVo.getValidFrom());
      String origValidTo = df.format(indexVo.getValidTo());

      setOrigValidFrom(origValidFrom);

      setValidFromDate(new ValidityDate(origValidFrom.substring(6, 10), origValidFrom.substring(3, 5), origValidFrom.substring(0, 2), origValidFrom.substring(11, 13), origValidFrom.substring(14, 16), origValidFrom.substring(17, 19)));

      setValidToDate(new ValidityDate(origValidTo.substring(6, 10), origValidTo.substring(3, 5), origValidTo.substring(0, 2), origValidTo.substring(11, 13), origValidTo.substring(14, 16), origValidTo.substring(17, 19)));

      setIsKey(Boolean.valueOf(indexVo.isKey()).toString());

      return "/admin/keycert/chgValidity";
    } catch (Exception e) {
      logError("Exception in start: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/keycert/chgValidity";
    }
  }

  public String confirm() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;

    String fromDD = m_validFromDate.getDay();
    String fromMM = m_validFromDate.getMonth();
    String fromYYYY = m_validFromDate.getYear();
    String fromHH = m_validFromDate.getHour();
    String fromMI = m_validFromDate.getMinute();

    String toDD = m_validToDate.getDay();
    String toMM = m_validToDate.getMonth();
    String toYYYY = m_validToDate.getYear();
    String toHH = m_validToDate.getHour();
    String toMI = m_validToDate.getMinute();

    boolean hasError = false;

    if (!DatetimeUtils.isDay(fromDD) || !DatetimeUtils.isMonth(fromMM) || !DatetimeUtils.isYear(fromYYYY)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_DATE_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isHour(fromHH) || !DatetimeUtils.isMinute(fromMI)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_TIME_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isDay(toDD) || !DatetimeUtils.isMonth(toMM) || !DatetimeUtils.isYear(toYYYY)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_TO_DATE_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isHour(toHH) || !DatetimeUtils.isMinute(toMI)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_TO_TIME_ERROR)));
      hasError = true;
    }

    if (hasError) {
      return "/admin/keycert/chgValidity";
    } else {
      return "/admin/keycert/chgValidityConfirm";
    }
  }

  public String change() {
    if ("Y".equals(getIsAmend())) {
      setIsAmend(null);
      return "/admin/keycert/chgValidity";
    }

    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      SimpleDateFormat df = new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
      IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
        logDebug("ChangeValidity");

      synchronized (keyAdmin) {
        keyAdmin.changeValidPeriodAndPasswords(getFriendlyAlias(), df.parse(getOrigValidFrom()), df.parse(getValidFrom()), df.parse(getValidTo()), getKeystorePassPhrase(), getKeyPassPhrase());
      }

      m_keyStoreIndex = null;
      m_friendlyAlias = null;
      m_isAmend = null;
      m_isKey = null;
      m_issuer = null;
      m_keyPassPhrase = null;
      m_keystorePassPhrase = null;
      m_origValidFrom = null;
      m_realAlias = null;
      m_storeLoc = null;
      m_storeType = null;
      m_validFrom = null;
      m_validFromDate = null;
      m_validTo = null;
      m_validToDate = null;

      return "/admin/keycert/chgValidityAck";
    } catch (ApplicationException e) {
      logError("Exception in change: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return "/admin/keycert/chgValidity";
    } catch (Exception e) {
      logError("Exception in change: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/keycert/chgValidity";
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
  private String m_friendlyAlias;
  private String m_isAmend;
  private String m_isKey;
  private String m_issuer;
  private String m_keyPassPhrase;
  private String m_keystorePassPhrase;
  private String m_origValidFrom;
  private String m_realAlias;
  private String m_storeLoc;
  private String m_storeType;
  private String m_validFrom;
  private ValidityDate m_validFromDate;
  private String m_validTo;
  private ValidityDate m_validToDate;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
