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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean.adm;

//import Java standard package(s) -- BEGIN
import java.io.Serializable;
import java.security.SecureRandom;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.Constants;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ComponentSystemEvent;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

import hk.gov.gcis.rm.common.exception.ApplicationException;
//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END
import hk.gov.gcis.rm.keyservice.PKIUtil;
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IKeyAdmin;
import hk.gov.gcis.rm.keyservice.authentication.TwoPhaseAuthenticationCallback;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

@RequestScoped
@Named("gcis_rm_keyservice_admin_adm_chgMasterKey")
public class ChgMasterKey extends EnvPropertiesBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END
	
	public ChgMasterKey() {
		SecureRandom random;
		try {
			random = SecureRandom.getInstance("SHA1PRNG");

			byte[] salt = new byte[16];
			random.nextBytes(salt);

			m_newPBEKeyFacSalt = new String(BASE64Coder.encode(salt), PKIUtil.DEFAULT_ENCODING);

		} catch (Exception e) {
			logError("Exception in constructor: ", e);
		}
	}
	
  public void start(ComponentSystemEvent event) throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();
      
      if (sessionMap.get(WebConstants.KEY_TYPE_COLLECTION_ATTRIBUTE_NAME) == null) {
        List types = new ArrayList();

        Properties runtimeProperties = getRuntimeProperties();
        String supportedKeyStoreTypes = runtimeProperties.getProperty(Constants.SUPPORTED_KEY_STORE_TYPES);
        StringTokenizer st = new StringTokenizer(supportedKeyStoreTypes, ",");

        while (st.hasMoreTokens()) types.add(st.nextToken().trim());

        sessionMap.put(WebConstants.KEY_TYPE_COLLECTION_ATTRIBUTE_NAME, types);
      }
    } catch (Exception e) {
      logError("Exception in start: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
    }
  }

  public String confirm() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    boolean hasError = validateInput();
    if (hasError) {
      return null;
    }
    
    try {
      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();
      Object keyAdminObject = sessionMap.get(Constants.KEY_ADMIN_EJB);
      IKeyAdmin keyAdmin = (IKeyAdmin) keyAdminObject;
        logDebug("ChgMasterKey");
        
      synchronized (keyAdmin) {
          keyAdmin.changeMasterKey(getRealAlias(), getStoreLoc(), getStoreType(),
                  getOldMasterKeystorePassword().toCharArray(), getOldMasterKeyPassword().toCharArray(),
                  getNewMasterKeystorePassword().toCharArray(), getNewMasterKeyPassword().toCharArray(),
                  getNewHashAlgo(), getNewCipherAlgo(), getNewPBEKeyFacAlgo(), getNewPBEKeyFacSalt(), 
                  getNewPBEKeyFacIterations(), getNewPBECipherAlgo(), TwoPhaseAuthenticationCallback.CLASS_NAME);
      }
    } catch (ApplicationException e) {
      logError("ApplicationException in confirm: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(e.getErrorCode()), e.getMessage())));
      return "/admin/adm/chgMasterKey";
    } catch (Exception e) {
      logError("Exception in confirm: ", e);
      ResourceBundle bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(MessageFormat.format(bundle.getString(ErrorCodes.ERROR_CUSTOM_MSG_1), e.getMessage())));
      return "/admin/adm/chgMasterKey";
    }
    
    return "/admin/adm/chgMasterKeyAck";
  }
  
  public String cancel() {
	return "/admin/passwords/listPassword";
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

  public String getStoreLoc() {
	return m_storeLoc;
  }

  public void setStoreLoc(String storeLoc) {
	m_storeLoc = storeLoc;
  }

  public String getOldMasterKeystorePassword() {
	return m_oldMasterKeystorePassword;
  }

  public void setOldMasterKeystorePassword(String oldMasterKeystorePassword) {
	m_oldMasterKeystorePassword = oldMasterKeystorePassword;
  }

  public String getOldMasterKeyPassword() {
	return m_oldMasterKeyPassword;
  }

  public void setOldMasterKeyPassword(String oldMasterKeyPassword) {
	m_oldMasterKeyPassword = oldMasterKeyPassword;
  }

  public String getNewMasterKeystorePassword() {
	return m_newMasterKeystorePassword;
  }

  public void setNewMasterKeystorePassword(String newMasterKeystorePassword) {
	m_newMasterKeystorePassword = newMasterKeystorePassword;
  }

  public String getNewMasterKeyPassword() {
	return m_newMasterKeyPassword;
  }

  public void setNewMasterKeyPassword(String newMasterKeyPassword) {
	m_newMasterKeyPassword = newMasterKeyPassword;
  }

  public String getNewHashAlgo() {
	return m_newHashAlgo;
  }

  public void setNewHashAlgo(String newHashAlgo) {
	m_newHashAlgo = newHashAlgo;
  }

  public String getNewCipherAlgo() {
	return m_newCipherAlgo;
  }

  public void setNewCipherAlgo(String newCipherAlgo) {
	m_newCipherAlgo = newCipherAlgo;
  }
  
  public String getNewPBEKeyFacAlgo() {
	return m_newPBEKeyFacAlgo;
  }

  public void setNewPBEKeyFacAlgo(String newPBEKeyFacAlgo) {
	m_newPBEKeyFacAlgo = newPBEKeyFacAlgo;
  }
 
  public String getNewPBEKeyFacSalt() {
  	return m_newPBEKeyFacSalt;
  }
  
  public void setNewPBEKeyFacSalt(String newPBEKeyFacSalt) {
  	m_newPBEKeyFacSalt = newPBEKeyFacSalt;
  }
  
  public String getNewPBEKeyFacIterations() {
  	return m_newPBEKeyFacIterations;
  }
  
  public void setNewPBEKeyFacIterations(String newPBEKeyFacIterations) {
  	m_newPBEKeyFacIterations = newPBEKeyFacIterations;
  }
  
  public String getNewPBECipherAlgo() {
  	return m_newPBECipherAlgo;
  }
  
  public void setNewPBECipherAlgo(String newPBECipherAlgo) {
  	m_newPBECipherAlgo = newPBECipherAlgo;
  }

  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private boolean validateInput() {
	boolean hasError = false;
	FacesContext facesContext = FacesContext.getCurrentInstance();
	ResourceBundle bundle = null;
	
    if ("".equals(getRealAlias())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_MASTER_KEY_ALIAS_ERROR)));
      hasError = true;
    }
    
    if ("".equals(getStoreLoc())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_MASTER_KEYSTORE_LOCATION_ERROR)));
      hasError = true;
    }

    if ("".equals(getOldMasterKeystorePassword())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_OLD_MASTER_KEYSTORE_PASSPHRASE_ERROR)));
      hasError = true;
    }
    
    if ("".equals(getOldMasterKeyPassword())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_OLD_MASTER_KEY_PASSPHRASE_ERROR )));
      hasError = true;
    }
    
    if ("".equals(getNewMasterKeystorePassword())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_MASTER_KEYSTORE_PASSPHRASE_ERROR)));
      hasError = true;
    }
      
    if ("".equals(getNewMasterKeyPassword())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_MASTER_KEY_PASSPHRASE_ERROR )));
      hasError = true;
    }
    
    if ("".equals(getNewHashAlgo())) {
      if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_HASH_ALOGRITHM_ERROR )));
      hasError = true;
    }
    
    if ("".equals(getNewCipherAlgo())) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_CIPHER_ALOGRITHM_ERROR )));
        hasError = true;
    }
    
    if ("".equals(getNewPBEKeyFacAlgo())) {
	    if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
	    facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_PBE_KEYFAC_ALGORITHM_ERROR )));
	    hasError = true;
	}
    
    if ("".equals(getNewPBEKeyFacSalt())) {
	    if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
	    facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_PBE_KEYFAC_SALT_ERROR )));
	    hasError = true;
	}
    
    if ("".equals(getNewPBEKeyFacIterations())) {
	    if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
	    facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_PBE_KEYFAC_ITERATIONS_ERROR )));
	    hasError = true;
	}
    
    if ("".equals(getNewPBECipherAlgo())) {
	    if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
	    facesContext.addMessage(null, new FacesMessage(bundle.getString(WebConstants.KEY_INPUT_NEW_PBE_CIPHER_ALGORITHM_ERROR )));
	    hasError = true;
	}
      
    return hasError;
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_realAlias;
  private String m_storeType;
  private String m_storeLoc;
  private String m_oldMasterKeystorePassword;
  private String m_oldMasterKeyPassword;
  private String m_newMasterKeystorePassword;
  private String m_newMasterKeyPassword;
  private String m_newHashAlgo = "SHA256"; /** default setting */
  private String m_newCipherAlgo = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding"; /** default setting */
  private String m_newPBEKeyFacAlgo = "PBKDF2WithHmacSHA256"; /** default setting */
  private String m_newPBEKeyFacSalt;
  private String m_newPBEKeyFacIterations = "10000"; /** default setting */
  private String m_newPBECipherAlgo = "AES/GCM/NoPadding"; /** default setting */
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
