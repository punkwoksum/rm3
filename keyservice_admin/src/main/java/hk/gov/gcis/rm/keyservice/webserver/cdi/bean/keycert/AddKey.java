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
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ComponentSystemEvent;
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
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Add keys bean.<br/>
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
@Named("gcis_rm_keyservice_admin_keycert_addKey")
public class AddKey extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getFriendlyAlias() {
    return m_friendlyAlias;
  }

  public void setFriendlyAlias(String friendlyAlias) {
      if (friendlyAlias != null) {
          String strippedVal = friendlyAlias.strip();
          if (!friendlyAlias.equals(strippedVal)) {
              logDebug("Input friendly alias contains leading or trailing whitespace <%s>, which will now be stripped".formatted(friendlyAlias));
          }
          friendlyAlias = strippedVal;
      }
    m_friendlyAlias = friendlyAlias;
  }

  public String getIsAmend() {
    return m_isAmend;
  }

  public void setIsAmend(String isAmend) {
    m_isAmend = isAmend;
  }

  public String getKeyPassword() {
    return m_keyPassword;
  }

  public void setKeyPassword(String keyPassword) {
    m_keyPassword = keyPassword;
  }

  public String getKeyStorePassword() {
    return m_keyStorePassword;
  }

  public void setKeyStorePassword(String keyStorePassword) {
    m_keyStorePassword = keyStorePassword;
  }

  public String getProvider() {
    return m_provider;
  }

  public void setProvider(String provider) {
      if (provider != null) {
          String strippedVal = provider.strip();
          if (!provider.equals(strippedVal)) {
              logDebug("Input provider contains leading or trailing whitespace <%s>, which will now be stripped".formatted(provider));
          }
          provider = strippedVal;
      }
    m_provider = provider;
  }

  public String getRealAlias() {
    return m_realAlias;
  }

  public void setRealAlias(String realAlias) {
    m_realAlias = realAlias;
  }

  public String getRealAliasInListBox() {
    return m_realAliasInListBox;
  }

  public void setRealAliasInListBox(String realAliasInListBox) {
    m_realAliasInListBox = realAliasInListBox;
  }

  public String getStoreLoc() {
    return m_storeLoc;
  }

  public void setStoreLoc(String storeLoc) {
      if (storeLoc != null) {
          String strippedVal = storeLoc.strip();
          if (!storeLoc.equals(strippedVal)) {
              logDebug("Input store location contains leading or trailing whitespace <%s>, which will now be stripped".formatted(storeLoc));
          }
          storeLoc = strippedVal;
      }
    m_storeLoc = storeLoc;
  }

  public String getStoreType() {
    return m_storeType;
  }

  public void setStoreType(String storeType) {
    m_storeType = storeType;
  }

  public String getValidFrom() {
    if (m_validFromDate != null && m_validFromDate.getDay() != null) m_validFrom = m_validFromDate.getDay() + "/" + m_validFromDate.getMonth() + "/" + m_validFromDate.getYear() + " " + m_validFromDate.getHour() + ":" + m_validFromDate.getMinute() + ":" + m_validFromDate.getSecond();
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
    if (m_validToDate != null && m_validToDate.getDay() != null) m_validTo = m_validToDate.getDay() + "/" + m_validToDate.getMonth() + "/" + m_validToDate.getYear() + " " + m_validToDate.getHour() + ":" + m_validToDate.getMinute() + ":" + m_validToDate.getSecond();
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

  public void start(ComponentSystemEvent event) throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      ArrayList types = new ArrayList();

      Properties runtimeProperties = getRuntimeProperties();
      String supportedKeyStoreTypes = runtimeProperties.getProperty(Constants.SUPPORTED_KEY_STORE_TYPES);
      StringTokenizer st = new StringTokenizer(supportedKeyStoreTypes, ",");

      while (st.hasMoreTokens()) types.add(st.nextToken().trim());

      sessionMap.put(WebConstants.KEY_TYPE_COLLECTION_ATTRIBUTE_NAME, types);
    } catch (Exception e) {
      logError("Exception in start: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
    }
  }

  public String confirm() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;

    String friendlyAlias = getFriendlyAlias();
    String storeLoc = getStoreLoc();
    String keyStorePassword = getKeyStorePassword();

    boolean hasError = false;

    if (friendlyAlias == null || "".equals(friendlyAlias)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_ALIAS_ERROR)));
      hasError = true;
    }

    if (keyStorePassword == null || "".equals(keyStorePassword)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_KEY_STORE_PASSWORD_ERROR)));
      hasError = true;
    }

    logDebug("  friendly alias:" + friendlyAlias + " storeLoc:" + storeLoc);

    String fromDD = m_validFromDate.getDay();
    String fromMM = m_validFromDate.getMonth();
    String fromYYYY = m_validFromDate.getYear();
    String fromHH = m_validFromDate.getHour();
    String fromMI = m_validFromDate.getMinute();
    String fromSS = m_validFromDate.getSecond();

    String toDD = m_validToDate.getDay();
    String toMM = m_validToDate.getMonth();
    String toYYYY = m_validToDate.getYear();
    String toHH = m_validToDate.getHour();
    String toMI = m_validToDate.getMinute();
    String toSS = m_validToDate.getSecond();

    if (!DatetimeUtils.isDay(fromDD) || !DatetimeUtils.isMonth(fromMM) || !DatetimeUtils.isYear(fromYYYY)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_DATE_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isHour(fromHH) || !DatetimeUtils.isMinute(fromMI) || !DatetimeUtils.isSecond(fromSS)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_TIME_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isDay(toDD) || !DatetimeUtils.isMonth(toMM) || !DatetimeUtils.isYear(toYYYY)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_TO_DATE_ERROR)));
      hasError = true;
    }

    if (!DatetimeUtils.isHour(toHH) || !DatetimeUtils.isMinute(toMI) || !DatetimeUtils.isSecond(toSS)) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_TO_TIME_ERROR)));
      hasError = true;
    }

    if (!hasError) {
      //now check dates must be later than today
      SimpleDateFormat sdf = new SimpleDateFormat(DatetimeUtils.RM_DATE_FORMAT_WITH_SECOND);
      Date validFrom = null;
      try {
        validFrom = sdf.parse(getValidFrom());
      } catch (ParseException e) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_DATE_ERROR)));
        hasError = true;
      }
      Date validTo = null;
      try {
        validTo = sdf.parse(getValidTo());
      } catch (ParseException e) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_TO_DATE_ERROR)));
        hasError = true;
      }
      if (!hasError && validFrom != null && validTo != null) {
        if (validFrom.after(validTo) || validFrom.equals(validTo)) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_TO_ERROR)));
          hasError = true;
        }
        if (validFrom.before(new Date())) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_VALID_FROM_IN_FUTURE)));
          hasError = true;
        }
      }
    }

    if (!hasError) {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

      Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
      IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;

      try {
        synchronized (keyAdmin) {
          sessionMap.put(WebConstants.ALIAS_COLLECTION_ATTRIBUTE_NAME, keyAdmin.getAliasesFromKeyStore(storeLoc, getStoreType(), getProvider(), keyStorePassword.toCharArray()));
        }
      } catch (KeyServiceException e) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
        hasError = true;
      }
    }

    if (hasError)
      return null;
    else
      return "/admin/keycert/addKeyConfirm";
  }

  public String add() {
    if ("Y".equals(getIsAmend())) {
      setIsAmend(null);
      return "/admin/keycert/addKey";
    }

    if (getRealAlias() == null || "".equals(getRealAlias().trim())) {
      logInfo(" using real alias:" + getRealAliasInListBox());
      setRealAlias(getRealAliasInListBox());
    }
    logInfo(" using real alias:" + getRealAlias());

    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;
    boolean hasError = false;
    try {
      String keyPassword = getKeyPassword();
      if (keyPassword == null || "".equals(keyPassword)) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_KEY_PASSWORD_ERROR)));
        hasError = true;
      }

      if (!hasError) {
        SimpleDateFormat sdf = new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
        Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

        Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
        IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
          logDebug("AddKey");

        synchronized (keyAdmin) {
          keyAdmin.addKey(getFriendlyAlias(), getRealAlias(), sdf.parse(getValidFrom()), sdf.parse(getValidTo()), getStoreLoc(), getStoreType(), getProvider(), getKeyStorePassword().toCharArray(), getKeyPassword().toCharArray());
        }
      }

      if (hasError)
        return "/admin/keycert/addKeyConfirm";
      else
        return "/admin/keycert/addKeyAck";
    } catch (KeyServiceException e) {
      logError("Exception in add: ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return "/admin/keycert/addKeyConfirm";
    } catch (Exception e) {
      logError("Exception in add: ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/keycert/addKeyConfirm";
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
  private String m_friendlyAlias;
  private String m_isAmend;
  private String m_keyPassword;
  private String m_keyStorePassword;
  private String m_provider;
  private String m_realAlias;
  private String m_realAliasInListBox;
  private String m_storeLoc;
  private String m_storeType;
  private String m_validFrom;
  private ValidityDate m_validFromDate = new ValidityDate();
  private String m_validTo;
  private ValidityDate m_validToDate = new ValidityDate();
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
