/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.appserver.ejb.session;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import static jakarta.ejb.TransactionAttributeType.SUPPORTS;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStore.Entry;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreInfo;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreIndexDAO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.inject.Inject;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import javax.security.auth.x500.X500Principal;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPConstants;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPFault;
import jakarta.xml.soap.SOAPMessage;

import javax.xml.transform.dom.DOMSource;

import org.apache.wss4j.common.WSEncryptionPart;
import org.apache.wss4j.common.crypto.Crypto;
import org.apache.wss4j.common.crypto.CryptoFactory;
import org.apache.wss4j.common.ext.WSPasswordCallback;
import org.apache.wss4j.common.ext.WSSecurityException;
import org.apache.wss4j.common.util.KeyUtils;
import org.apache.wss4j.dom.WSConstants;
import org.apache.wss4j.dom.engine.WSSecurityEngine;
import org.apache.wss4j.dom.message.WSSecEncrypt;
import org.apache.wss4j.dom.message.WSSecHeader;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.Canonicalizer;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.utils.Constants;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.cms.CMSEnvelopedDataParser;
import org.bouncycastle.cms.CMSEnvelopedDataStreamGenerator;
import org.bouncycastle.cms.CMSTypedStream;
import org.bouncycastle.cms.KeyTransRecipientId;
import org.bouncycastle.cms.RecipientId;
import org.bouncycastle.cms.RecipientInformation;
import org.bouncycastle.cms.RecipientInformationStore;
import org.bouncycastle.cms.jcajce.JceCMSContentEncryptorBuilder;
import org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient;
import org.bouncycastle.cms.jcajce.JceKeyTransRecipientInfoGenerator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.pki.utils.X500PrincipalHelper;
import hk.gov.gcis.rm.common.utils.LimitedSizeCache;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.common.SerializableKeyEntry;
import hk.gov.gcis.rm.keyservice.exception.CertificateNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceNotInitializedException;
import hk.gov.gcis.rm.keyservice.exception.KeyStoreInfoRecordTemperedException;
import hk.gov.gcis.rm.keyservice.exception.PasswordNotFoundException;
import hk.gov.gcis.rm.keyservice.vo.EncryptionPartVO;
import hk.gov.gcis.ss.common.client.PropertyNames;
import hk.gov.gcis.ss.common.exception.ApplicationException;
import hk.gov.gcis.ss.common.types.IWssPropertyNames;
import hk.gov.gcis.ss.common.utils.CommonConstants;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import hk.gov.gcis.ss.common.utils.WssUtils;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.pki.crl.client.PkiClient;
import hk.gov.gcis.ss.pki.crl.webserver.elements.CRLCheckingResponse;

/**
 * This EJB deals with PKI operations involving keys and certificates.<br/>
 * <br/>
 * Operation mode: Online/ Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>
 * <br/>Revision 1.72  2012/08/06 11:10:35  lincoln
 * <br/>Bug Fixed for ks.load(fis, keystorePwd)
 * <br/>
 * <br/>$Log$
 * <br/>Revision 1.85  2014/09/12 05:37:54  kai
 * <br/>Roll back to use old property for WSSUtils.
 * <br/>
 * <br/>Revision 1.84  2014/09/05 08:29:56  kai
 * <br/>Fix a bug of legacy code caused by property name changed in EGIS common module.
 * <br/>
 * <br/>Revision 1.83  2014/09/02 06:44:52  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.82  2014/09/01 06:27:00  lawman
 * <br/>documentToSOAPMessage -> SoapUtils.toSOAPMessage
 * <br/>
 * <br/>Revision 1.81  2014/08/25 07:01:56  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.80  2014/08/25 04:54:56  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.79  2014/03/20 08:08:11  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.78  2014/02/21 04:43:14  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.77  2014/01/29 04:32:46  kai
 * <br/>Use latest bouncy castle library version 1.50.
 * <br/>
 * <br/>Revision 1.76  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.75  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.74  2013/09/19 04:50:01  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.73  2013/09/19 04:08:49  marcus
 * <br/>add key_cacheable parameter for cache the key
 * <br/>
 * <br/>Revision 1.72  2012/08/06 02:04:43  lincoln
 * <br/>Bug fix
 * <br/>
 * <br/>Revision 1.71  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2  2009/04/29 05:07:17  gary
 * <br/>For ERACOM provider.
 * <br/>
 * <br/>Revision 1.70  2008/02/04 09:31:53  gary
 * <br/>Fix keystore cache refresh mechanism.  Preventing too-frequent refresh.
 * <br/>
 * <br/>Revision 1.69  2007/11/07 06:52:46  stanley
 * <br/>revise logDebug message and fix keystore cache mechanism
 * <br/>
 * <br/>Revision 1.68  2007/11/05 06:22:19  gary
 * <br/>Add debug log.
 * <br/>
 * <br/>Revision 1.67  2007/10/02 03:40:14  gary
 * <br/>Add a debug message to help diagnose SSL Client auth with MessagingClient.
 * <br/>
 * <br/>Revision 1.66  2007/09/28 08:30:01  gary
 * <br/>Improve documentation.
 * <br/>
 * <br/>Revision 1.65  2007/02/01 10:49:36  stanley
 * <br/>remove @run-as-principal-name weblogic, replace by weblogic-run-as-role-assignment.xml
 * <br/>
 * <br/>Revision 1.64  2007/01/31 06:57:50  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.63  2007/01/16 08:35:50  gary
 * <br/>Add messaging client and pki client cache.
 * <br/>
 * <br/>Revision 1.62  2006/12/27 09:47:12  gary
 * <br/>Fix typing mistake certificate.
 * <br/>
 * <br/>Revision 1.61  2006/12/27 06:22:33  gary
 * <br/>Add call by reference with weblogic.
 * <br/>
 * <br/>Revision 1.60  2006/10/31 10:24:47  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.59  2006/10/27 11:02:05  gary
 * <br/>Add ejb reference.
 * <br/>
 * <br/>Revision 1.58  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.57  2006/10/20 11:01:57  gary
 * <br/>Updated comment
 * <br/>
 * <br/>Revision 1.56  2006/10/05 03:50:09  gary
 * <br/>Fix situation when both key and certificate are being added as two entries for the same private key.
 * <br/>
 * <br/>Revision 1.55  2006/10/04 03:46:59  gary
 * <br/>Bug fix.
 * <br/>
 * <br/>Revision 1.54  2006/10/04 03:44:02  gary
 * <br/>Fix situation when both key and certificate are being added as two entries for the same private key.
 * <br/>
 * <br/>Revision 1.53  2006/09/15 03:05:15  gary
 * <br/>Add trust alias.
 * <br/>
 * <br/>Revision 1.52  2006/09/13 10:38:17  gary
 * <br/>Add trust alias.
 * <br/>
 * <br/>Revision 1.51  2006/09/07 07:48:55  gary
 * <br/>Add for CRL checking (internal)
 * <br/>
 * <br/>Revision 1.50  2006/09/05 10:37:02  gary
 * <br/>Change for wss4j-1.5.0
 * <br/>
 * <br/>Revision 1.49  2006/08/29 01:42:21  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.48  2006/08/03 09:14:42  gary
 * <br/>Improve error handling.
 * <br/>
 * <br/>Revision 1.47  2006/08/02 07:24:41  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.46  2006/08/02 07:19:31  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.45  2006/07/26 04:11:38  gary
 * <br/>Add X500 principal order helper.
 * <br/>
 * <br/>Revision 1.44  2006/07/24 04:07:05  gary
 * <br/>Update issuer name to RFC 2253 format.
 * <br/>
 * <br/>Revision 1.43  2006/07/19 09:17:00  gary
 * <br/>Change serial number to string format.
 * <br/>
 * <br/>Revision 1.42  2006/07/18 10:56:57  gary
 * <br/>Update issuer name to RFC 2253 format.
 * <br/>
 * <br/>Revision 1.41  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.40  2006/07/06 12:14:39  edmond
 * <br/>Amend inline comment
 * <br/>
 * <br/>Revision 1.39  2006/07/06 10:34:18  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.38  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.37  2006/06/28 13:17:38  gary
 * <br/>Add error handling.
 * <br/>
 * <br/>Revision 1.36  2006/06/27 08:54:46  stanley
 * <br/>1) remove attribute on class level ejb.permission
 * <br/>
 * <br/>Revision 1.35  2006/06/23 12:12:03  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.34  2006/06/17 07:38:51  gary
 * <br/>Add SSL client authen.
 * <br/>
 * <br/>Revision 1.33  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.32  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.31  2006/06/15 04:41:53  gary
 * <br/>Removed unused methods.
 * <br/>
 * <br/>Revision 1.30  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.29  2006/06/09 04:13:37  gary
 * <br/>Add PkiClient support.
 * <br/>
 * <br/>Revision 1.28  2006/06/08 04:32:33  gary
 * <br/>Fix serial number too small.
 * <br/>
 * <br/>Revision 1.27  2006/06/07 04:10:54  gary
 * <br/>Add retrieveCertByIssuerNameAndSerial
 * <br/>
 * <br/>Revision 1.26  2006/05/22 11:37:31  gary
 * <br/>Add keystore caching mechanism.
 * <br/>
 * <br/>Revision 1.25  2006/05/17 02:13:28  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateless(name="KeyOperations")
@TransactionAttribute(SUPPORTS)
@DenyAll
@RunAs("keyservice_internal")
public class KeyOperationsEJB extends EJBBase implements IKeyOperations, IKeyOperationsLocal {
  /**
   * Cryptographic message syntax provider property.
   */
  public static final String PROPERTY_CRYPTOGRAPHIC_MESSAGE_SYNTAX_PROVIDER = "CRYPTOGRAPHIC_MESSAGE_SYNTAX_PROVIDER";

  /**
   * Maximum number of messaging clients should be cached.
   */
  public static final String PROPERTY_MESSAGING_CLIENT_CACHE_SIZE = "MESSAGING_CLIENT_CACHE_SIZE";

  /**
   * Maximum number of pki clients should be cached.
   */
  public static final String PROPERTY_PKI_CLIENT_CACHE_SIZE = "PKI_CLIENT_CACHE_SIZE";

  /**
   * 64k Buffer size.
   */
  public static final int BUFFER_SIZE_64K = 65536;

  /**
   * Initialized flag.
   */
  protected boolean initialized = false;

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperationsLocal")
  private IPasswordOperationsLocal pwdOpsLocal;

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "KeyServiceManager!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManagerLocal")
  private IKeyServiceManagerLocal ksm;

  @Inject
  private IKeyStoreIndexDAO keystoreIndexDAO;

  private Certificate masterCertificate = null;
//  private Hashtable keyStoreCache;
//  private Hashtable keyStoreCacheLastRefresh;
  private KeystoreHolder keystoreHolder;
  private LRUMessagingClientCache messagingClientCache = LRUMessagingClientCache.getInstance(20);
    private LimitedSizeCache<Properties, PkiClient> pkiClientCache = LRUPkiClientCache.getInstance(20);

  private class KeystoreHolder {
    private KeystoreCache keystoreCache;
    boolean isCacheable = false;
    private long refreshInterval;

    KeystoreHolder(boolean isCacheable, long refreshInterval){
      this.isCacheable = isCacheable;
      this.refreshInterval = refreshInterval;

      if(isCacheable){
        keystoreCache = new KeystoreCache();
        logInfo("key is cacheable, refresh time:"+refreshInterval +"ms");
      }else{
        logInfo("key is not cacheable");
      }
    }

    KeyStore getKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal, boolean manualRefresh) throws Exception{
      KeyStore returnValue=null;
      if(isCacheable){
        if(manualRefresh){
          returnValue= getPhysicalKeyStore(ksi, pwdOpsLocal);
          //update keystore cache
          keystoreCache.cacheKeystore(ksi.getKeyStoreInfo().getKeyStoreInfoId(),  returnValue);
        }else{
          //try get the cache
          KeystoreCacheEntry keystoreCacheEntry = keystoreCache.getKeystoreCacheEntry(ksi.getKeyStoreInfo().getKeyStoreInfoId());
          if(keystoreCacheEntry==null){
            //can't found in cache
            returnValue= getPhysicalKeyStore(ksi, pwdOpsLocal);
            //update keystore cache
            keystoreCache.cacheKeystore(ksi.getKeyStoreInfo().getKeyStoreInfoId(),  returnValue);
          }else{
            //found KeyStore in cache
            //validate last cache time
            Date lastCachedTime = keystoreCacheEntry.getLastCachedTime();
            if (lastCachedTime != null && ( System.currentTimeMillis() - lastCachedTime.getTime() ) < refreshInterval) {
              //no need to refresh
              returnValue = keystoreCacheEntry.getKeystore();
            }else{
               //need refresh
              returnValue= getPhysicalKeyStore(ksi, pwdOpsLocal);
               //update keystore cache
              keystoreCache.cacheKeystore(ksi.getKeyStoreInfo().getKeyStoreInfoId(),  returnValue);
             }
          }
        }
      }else{
        //KeyStore is not cacheable
        returnValue= getPhysicalKeyStore(ksi, pwdOpsLocal);
      }

      return returnValue;
    }

    private KeyStore getPhysicalKeyStore (KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal) throws Exception {
        KeyStore returnValue=null;
          String provider = ksi.getKeyStoreInfo().getProvider();

          if (provider != null && !"".equals(provider)) {
            returnValue = KeyStore.getInstance(ksi.getKeyStoreInfo().getStoreType(), provider);
          } else {
            returnValue = KeyStore.getInstance(ksi.getKeyStoreInfo().getStoreType());
          }

          //access the password to open the keystore
          char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
            KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

          //logDebug( "Loading keystore password:" + keystorePwd );

          String storeLocation = ksi.getKeyStoreInfo().getStoreLocation();
          if (storeLocation != null && !"".equals(storeLocation)) {
            File file = new File(storeLocation);
            if(file.exists()){
              FileInputStream fis = new FileInputStream(storeLocation);
              if (fis != null && fis.available() > 0) {
                try {
                  returnValue.load(fis, keystorePwd);
                  }finally{
                  fis.close();
                  }
              }
            } else {
              logInfo("Trying non file based.  Had problem loading keystore at:" + storeLocation);
              returnValue.load(null, keystorePwd);
            }
          } else {
            returnValue.load(null, keystorePwd);
          }

          return returnValue;
      }
  }

  private class KeystoreCache{
    Hashtable keyStoreCacheHashtable;

    KeystoreCache( ){
      keyStoreCacheHashtable = new Hashtable();

    }
    void cacheKeystore(String id, KeyStore key){
      keyStoreCacheHashtable.put(id, new KeystoreCacheEntry(key, new Date()));
      logInfo("key: "+id+ " cached at "+new Date());
    }

    KeystoreCacheEntry getKeystoreCacheEntry(String id){
      return (KeystoreCacheEntry)keyStoreCacheHashtable.get(id);
    }
  }

  private class KeystoreCacheEntry{
    KeyStore keystore;
    Date lastCachedTime;

    KeystoreCacheEntry(KeyStore keystore,Date lastCachedTime){
      this.keystore =keystore;
      this.lastCachedTime = lastCachedTime;
    }
    Date getLastCachedTime() {
    return lastCachedTime;
    }
    KeyStore getKeystore() {
    return keystore;
    }
  }

  /**
   * Default create method.
   */
  @PostConstruct
  private void pc() {
    //fetch the keystore from KeyServiceManager
    //if retrieve successful,
    try {
      Properties runtimeProperties = getRuntimeProperties();
      keystoreIndexDAO.setRuntimeProperties(runtimeProperties);

      try {
        String cacheSizeStr = runtimeProperties.getProperty(PROPERTY_MESSAGING_CLIENT_CACHE_SIZE);
        int cacheSize = Integer.parseInt(cacheSizeStr);
        messagingClientCache.setMaxCachedEntries(cacheSize);
      } catch (Exception e) {//ignored
      }

      try {
        String cacheSizeStr = runtimeProperties.getProperty(PROPERTY_PKI_CLIENT_CACHE_SIZE);
        int cacheSize = Integer.parseInt(cacheSizeStr);
        pkiClientCache.setMaxCachedEntries(cacheSize);
      } catch (Exception e) {//ignored
      }

      if (!ksm.isInitialized()) {
        throw new Exception("KeyServiceManager has not been initialized.");
      }

      masterCertificate = ksm.getMasterCertificate();

//      keyStoreCache = new Hashtable();
//      keyStoreCacheLastRefresh = new Hashtable();

      String isKeyCacheableString = runtimeProperties.getProperty(KeyServiceManagerEJB.KEY_CACHEABLE);
      boolean isKeyCacheable =false;
      if(isKeyCacheableString!=null){
        if(isKeyCacheableString.trim().equalsIgnoreCase("1")||isKeyCacheableString.trim().equalsIgnoreCase("true")){
          isKeyCacheable=true;
        }
     }
      String refreshIntervalString = runtimeProperties.getProperty(KeyServiceManagerEJB.REFRESH_INTERVAL_MILLIS);
      Long refreshInterval;
      try {
        refreshInterval = Long.valueOf(refreshIntervalString).longValue();
      } catch (Exception e) {
        refreshInterval = 0L;
      }

      keystoreHolder=new KeystoreHolder(isKeyCacheable, refreshInterval);
      initialized = true;

    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("Exception", e);
      throw new RuntimeException(e);
    }

  }

  /**
   * Retrieve a private key.
   *
   * @param friendlyAlias Friendly alias associated with the key
   * @param forDate Date for which the friendly alias would be valid
   * @return private key
   * @throws KeyStoreException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Key retrieveKey(String friendlyAlias, Date forDate)
    throws KeyStoreException {

    if (!initialized) {
      throw new KeyStoreException("KeyService has not been initialized.");
    }

    try {
      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, forDate);

      if (ksi == null) {
        throw new KeyNotFoundException(friendlyAlias, forDate);
      }

      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + forDate);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, forDate);
      }

      //this.logDebug( "Loading keystore:" + ksi.getKeyStoreInfo().getStoreLocation() );
      Key privateKey = getKeyFromKeyStore(ksi, pwdOpsLocal);

      return privateKey;
    } catch (IOException e) {
      logError("IOException", e);
      throw new KeyStoreException("IOException " + e.getMessage());
    } catch (Exception e) {
      logError("Exception", e);
      throw new KeyStoreException(e.getClass().getName() + e.getMessage());
    }
  }

  /**
   * Retrieve a private key by the certificate issuer name and certificate serial no.
   *
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no
   * @return Private key
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Key retrieveKeyByIssuerNameAndSerial(String issuerName, BigInteger serialNo)
    throws KeyServiceException {
    return retrieveKeyByIssuerNameAndSerial(issuerName, serialNo.toString());
  }

  /**
   * Retrieve a private key by the certificate issuer name and certificate serial no.
   *
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no in string format, radix 10.
   * @return Private key
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Key retrieveKeyByIssuerNameAndSerial(String issuerName, String serialNo)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    try {
      //This issuer name is to be converted to RFC2253 format if not alredy in this format.
      String sortedIssuerName = X500PrincipalHelper.getOrderedRelativeDistinguishedName(issuerName,
        X500PrincipalHelper.getDefaultOrder());

      //read the entry from database
      List<KeyStoreIndex> listOfKsi = keystoreIndexDAO.findAllByIssuerNameAndSerial(sortedIssuerName, serialNo);
      if (listOfKsi == null || listOfKsi.size() == 0) {
        throw new KeyNotFoundException(sortedIssuerName, serialNo);
      }

      Key privateKey = null;
      Iterator<KeyStoreIndex> itor = listOfKsi.iterator();
      while (itor.hasNext()) {
        KeyStoreIndex ksi = itor.next();

        if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
          //skip this, no need to throw.
          logWarn("This KeyStoreInfo record has been tempered. issuerName:" + sortedIssuerName + " serialNo:" + serialNo);
          continue;
          //throw new KeyStoreInfoRecordTemperedException(sortedIssuerName, serialNo);
        }
        try {
          privateKey = getKeyFromKeyStore(ksi, pwdOpsLocal);
          break; //privateKey found.
        } catch (PasswordNotFoundException e) {
          privateKey = null; //not needed, just for safety code practise
          continue; //not a key entry, skip.
        }
      }
      if (privateKey == null) {
        throw new KeyNotFoundException(sortedIssuerName, serialNo);
      }
      return privateKey;

    } catch (IOException e) {
      logError("IOException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "IOException " + e.getMessage(), e);
    } catch (Exception e) {
      logError("Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getClass().getName() + e.getMessage(), e);
    }
  }

  /**
   * Retrieve a certificate by issuer name and serial no.
   *
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no
   * @return Certificate
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Certificate retrieveCertByIssuerNameAndSerial(String issuerName, BigInteger serialNo)
    throws KeyServiceException {
    return retrieveCertByIssuerNameAndSerial(issuerName, serialNo.toString());
  }

  /**
   * Retrieve a certificate by issuer name and serial no.
   *
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no
   * @return Certificate
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Certificate retrieveCertByIssuerNameAndSerial(String issuerName, String serialNo)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    try {
      //This issuer name is to be converted to RFC2253 format if not alredy in this format.
      String sortedIssuerName = X500PrincipalHelper.getOrderedRelativeDistinguishedName(issuerName,
        X500PrincipalHelper.getDefaultOrder());

      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByIssuerNameAndSerial(sortedIssuerName, serialNo);

      if (ksi == null) {
        throw new CertificateNotFoundException(sortedIssuerName, serialNo);
      }

      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. issuerName:" + sortedIssuerName + " serialNo:" + serialNo);
        throw new KeyStoreInfoRecordTemperedException(sortedIssuerName, serialNo);
      }

      return getCertFromKeyStore(ksi, pwdOpsLocal);

    } catch (IOException e) {
      logError("IOException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "IOException " + e.getMessage(), e);
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError("Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getClass().getName() + e.getMessage(), e);
    }
  }

  /**
   * Retrieve a certificate.
   *
   * @param friendlyAlias Friendly alias associated with the certificate
   * @param forDate Date for which the certificate is valid
   * @return Certificate.
   * @throws KeyStoreException exception in operation.
   */
  @PermitAll
  public Certificate retrieveCert(String friendlyAlias, Date forDate)
    throws KeyStoreException {

    if (!initialized) {
      throw new KeyStoreException(KeyServiceNotInitializedException.ERROR_MESSAGE);
    }

    //read the entry from database
    try {
      Date accessDate = ( forDate == null ) ? new Date() : forDate;
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, accessDate);

      //verify the entry
      if (ksi == null) {
        return null;
      }

      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + forDate);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, forDate);
      }

      Certificate cert = getCertFromKeyStore(ksi, pwdOpsLocal);
      if (cert == null) {
        Certificate[] certChain = getCertsFromKeyStore(ksi, pwdOpsLocal);
        if (certChain != null && certChain.length > 0) {
          return certChain[0];
        }
        throw new CertificateNotFoundException(friendlyAlias, forDate);
      }

      return cert;

    } catch (KeyStoreException e) {
      logError("KeyStoreException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyStoreException(e.getClass().getName() + e.getMessage());
    }
  }

  /**
   * Retrieve certificate chain.
   *
   * @param friendlyAlias Friendly alias associated with the certificate
   * @param forDate Date for which the certificate is valid
   * @return Certificate chain.
   * @throws KeyStoreException exception in operation.
   */
  @PermitAll
  public Certificate[] retrieveCertChain(String friendlyAlias, Date forDate)
    throws KeyStoreException {

    if (!initialized) {
      throw new KeyStoreException(KeyServiceNotInitializedException.ERROR_MESSAGE);
    }

    //read the entry from database
    try {
      Date accessDate = ( forDate == null ) ? new Date() : forDate;
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, accessDate);

      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + forDate);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, forDate);
      }

      Certificate[] certChain = getCertsFromKeyStore(ksi, pwdOpsLocal);
      if (certChain == null) {
        Certificate cert = getCertFromKeyStore(ksi, pwdOpsLocal);
        if (cert != null) {
          return new Certificate[] {cert};
        }
        throw new CertificateNotFoundException(friendlyAlias, forDate);
      }
      return certChain;
    } catch (KeyStoreException e) {
      logError("KeyStoreException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyStoreException(e.getClass().getName() + e.getMessage());
    }
  }

  /**
   * Retrieve a keystore entry.
   *
   * @param friendlyAlias Friendly alias associated with the key
   * @param forDate Date for which the friendly alias would be valid
   * @return Keystore entry
   * @throws KeyStoreException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public SerializableKeyEntry retrieveEntry(String friendlyAlias, Date forDate)
    throws KeyStoreException {

    if (!initialized) {
      throw new KeyStoreException("KeyService has not been initialized.");
    }

    try {
      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, forDate);

      if (ksi == null) {
        throw new KeyNotFoundException(friendlyAlias, forDate);
      }

      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + forDate);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, forDate);
      }

      //this.logDebug( "Loading keystore:" + ksi.getKeyStoreInfo().getStoreLocation() );
      Entry entry = getEntryFromKeyStore(ksi, pwdOpsLocal);

      SerializableKeyEntry skEntry = new SerializableKeyEntry();
      if (entry instanceof KeyStore.PrivateKeyEntry privKeyEntry) {
        Certificate cert = privKeyEntry.getCertificate();
        skEntry.setCertificate( (X509Certificate) privKeyEntry.getCertificate());
        skEntry.setCertificateChain( (X509Certificate[]) privKeyEntry.getCertificateChain());
        skEntry.setPrivateKey(privKeyEntry.getPrivateKey());
      } else if (entry instanceof KeyStore.TrustedCertificateEntry trustedCertEntry) {
        skEntry.setCertificate( (X509Certificate) trustedCertEntry.getTrustedCertificate());
      } else if (entry instanceof KeyStore.SecretKeyEntry secretKeyEntry) {
        skEntry.setSecretKey(secretKeyEntry.getSecretKey());
      }

      return skEntry;
    } catch (IOException e) {
      logError("IOException", e);
      throw new KeyStoreException("IOException " + e.getMessage());
    } catch (Exception e) {
      logError("Exception", e);
      throw new KeyStoreException(e.getClass().getName() + e.getMessage());
    }
  }

  /**
   * Sign a SOAP message with WSS X509 certificate.
   *
   * @deprecated Replaced by getMessagingClientWithFriendlyAlias(String friendlyAlias)
   *
   * @param soapXMLDocument SOAP xml document
   * @param friendlyAlias Friendly alias associated with a key to sign with
   * @param timestamp Response should have timestamp or not
   * @param duration Duration of message
   * @param actor SOAP actor
   * @return Document signed soap xml document.
   * @throws KeyServiceException exception in operation.
   * @throws SOAPException exception from SOAP.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document signSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, Boolean timestamp, Integer duration, String actor)
    throws KeyServiceException, SOAPException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    Date today = new Date();
    boolean bool_timetamp = ( timestamp == null ) ? WssUtils.DEF_TIMESTAMP : timestamp.booleanValue();
    int int_duration = ( duration == null ) ? WssUtils.DEF_DURATION : duration.intValue();
    if (soapXMLDocument == null) {
      return null;
    }
    if (friendlyAlias == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias was given.");
    }

    try {
      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, today);

      if (ksi == null) {
        logError("signSOAPMessageWithWssX509: No key was found under the friendly alias:" + friendlyAlias);
        throw new KeyNotFoundException(friendlyAlias, today);
      }

      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, today);
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //access the password to open the actual key
      char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

      String certTypeProvider = null;

      //addWssSignature(SOAPMessage soapMsg, String keyStoreFile, String keyStoreProviderName,
      //String keyStorePass, String keyStoreType, String keyStoreAlias, String aliasPass, String certProviderName,
      //boolean timestamp, int duration, String actor) throws ApplicationException, SOAPException {
      //Message soapMsg = new Message(XMLUtils.DocumentToString(soapXMLDocument));
      SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDocument);
      SOAPMessage result = WssUtils.addWssCertHeader(soapMsg, ksi.getKeyStoreInfo().getStoreLocation(),
        ksi.getKeyStoreInfo().getProvider(), new String(keystorePwd), ksi.getKeyStoreInfo().getStoreType(), ksi.getRealAlias(),
        new String(keyPwd), certTypeProvider, bool_timetamp, int_duration, actor);
      //Message soapMessage = (Message) result;
      //return soapMessage.getSOAPEnvelope().getAsDocument();
      return XmlUtils.soapMessageToDocument(result);
    } catch (KeyServiceException e) {
      logError("KeyStoreException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getClass().getName(), e);
    }
  }

  /**
   * Add a WSS header with X509 certificate.
   *
   * @deprecated Replaced by getMessagingClientWithFriendlyAlias(String friendlyAlias)
   *
   * @param soapXMLDocument SOAP xml document
   * @param friendlyAlias Friendly alias associated with a key
   * @param propertiesMap Expects in the properties: IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY, actor
   *                                             IWssPropertyNames.WSU_EXPIRY_FLAG_PROPERTY, new Boolean(timestamp)
   *                                                 IWssPropertyNames.WSU_EXPIRY_PERIOD_PROPERTY, new Integer(duration)
   * @return XML Document.
   * @throws KeyServiceException exception in operation.
   * @throws SOAPException exception from SOAP.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document addWssX509CertHeader(Document soapXMLDocument, String friendlyAlias, Properties propertiesMap)
    throws KeyServiceException, SOAPException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    Date today = new Date();

    if (soapXMLDocument == null) {
      return null;
    }
    if (friendlyAlias == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias was given.");
    }

    try {
      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, today);

      if (ksi == null) {
        throw new KeyServiceException(ErrorCodes.ERROR_NO_KEY_FOUND_FOR_ALIAS,
          "No key was found under the friendly alias [" + friendlyAlias + "]");
      }
      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias [" + friendlyAlias + "] date [" + today + "]");
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, today);
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //access the password to open the actual key
      char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

      Properties additionalMap = new Properties(propertiesMap);
      additionalMap.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_WSS_X509_CERTIFICATE);
      additionalMap.put(PropertyNames.WSS_KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
      additionalMap.put(IWssPropertyNames.WSS_KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
      additionalMap.put(IWssPropertyNames.WSS_KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
      additionalMap.put(IWssPropertyNames.WSS_PRIVATE_KEY_ALIAS_PROPERTY, ksi.getRealAlias());
      additionalMap.put(IWssPropertyNames.WSS_PRIVATE_KEY_PASSWORD_PROPERTY, new String(keyPwd));

      String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();
      if (keyStoreProviderName != null && !"".equals(keyStoreProviderName)) {
        additionalMap.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY, keyStoreProviderName);
        //use same provider
        additionalMap.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY, keyStoreProviderName);
      } else {
        //default provider not given, setting BouncyCastle as default crypto provider
        //for scopes
        additionalMap.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY, "BC");
        //use same provider
        additionalMap.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY, "BC");
      }

      //Message soapMsg = new Message(XMLUtils.DocumentToString(soapXMLDocument));
      SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDocument);
      SOAPMessage result = WssUtils.addWssCertHeader(soapMsg, additionalMap);

      //Message soapMessage = (Message) result;
      //return soapMessage.getSOAPEnvelope().getAsDocument();
      return XmlUtils.soapMessageToDocument(result);
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getClass().getName(), e);
    }
  }

  /**
   * Verify SOAP message with WSS X509 header.
   * This is only suitable for security header with single content.
   *
   * @param soapXMLDocument SOAP xml document
   * @param actor SOAP actor.
   *
   * @throws KeyServiceException When exception occurs in Key Management Utility.
   * @throws SOAPException SOAP related exceptions.
   * @throws WSSecurityException WSS Security related exceptions.
   *
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public void verifySOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException, SOAPException, WSSecurityException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (soapXMLDocument == null) {
      logError("verifySOAPMessageWithWssX509: soapMsg is empty.");
      throw new SOAPException("soapMsg is empty.");
    }

    //FileWriter fwBefore;
    //try {
    //fwBefore = new FileWriter("/u01/app/rm/BeforeWSSVerify.xml");
    //XMLUtils.PrettyDocumentToWriter(soapXMLDocument, fwBefore);
    //fwBefore.close();
    //} catch (IOException e) {
    //}

    try {
      Object[] sigInfo = getSignatureInfo(soapXMLDocument);
      Crypto cryptoSig = (Crypto) sigInfo[0];

      if (cryptoSig == null) {
        logError("verifySOAPMessageWithWssX509: No signature found.");
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No signature found.");
      }

      //WSSecurityEngine secEngine = new WSSecurityEngine();
      //secEngine.processSecurityHeader(soapXMLDocument, actor, null, cryptoSig);

      Properties propertyMap = new Properties();
      propertyMap.put(IWssPropertyNames.WSS_KEY_STORE_FILE_NAME_PROPERTY, (String) sigInfo[1]);
      propertyMap.put(IWssPropertyNames.WSS_KEY_STORE_PASSWORD_PROPERTY, (String) sigInfo[2]);
      propertyMap.put(IWssPropertyNames.WSS_KEY_STORE_TYPE_PROPERTY, (String) sigInfo[3]);
      propertyMap.put(IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY, actor);
      //propertyMap.put(IWssPropertyNames.WSS_NEW_ACTOR_MODE_PROPERTY, "Y");

      //Message msg = new Message(org.apache.axis.utils.XMLUtils.DocumentToString(soapXMLDocument));
      SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDocument);
      Map outMap = WssUtils.verify(soapMsg, propertyMap);

      //Note: unfortunately, ws-security 1.0 does not support timestamp.

      //java.util.Iterator keyIt = outMap.keySet().iterator();
      //while (keyIt.hasNext()) {
      //Object key = keyIt.next();
      //List value = (List) outMap.get(key);
      //
      //for (int i = 0; i < value.size(); i++) {
      //org.apache.ws.security.WSSecurityEngineResult result =
      //(org.apache.ws.security.WSSecurityEngineResult) value.get(i);
      //if (signerFriendlyAlias!=null && result.getCertificate() != null) {
      //X509Certificate cert = result.getCertificate();
      //try {
      //Certificate found = this.retrieveCert(signerFriendlyAlias, new Date());
      //
      //if (!Arrays.equals(found.getEncoded(), cert.getEncoded())) {
      //throw new WSSecurityException("The signer of this certificate does not match with the certificate given by the .  Certificate issuer name:" + issuerName + " Serial no:" + cert.getSerialNumber());
      //}
      //} catch (CertificateNotFoundException e) {
      //throw new WSSecurityException("The signer of this certificate is not trusted.  Certificate issuer name:" + issuerName + " Serial no:" + cert.getSerialNumber());
      //}
      //}
      //}
      //}

    } catch (WSSecurityException e) {
      logError("WSSecurityException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getClass().getName(), e);
    }
  }

  /**
   * Encrypts a SOAP message with X509 certificate.
   *
   * @param soapXMLDoc SOAP xml document
   * @param friendlyAlias Friendly alias for encryption.
   * @param encryptionParts Array of EncryptionPartVO for which the parts will be encrypted.
   * @param actor SOAP actor.
   * @return XML Document.
   * @throws Exception exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document encryptSOAPMessageWithWssX509(Document soapXMLDoc, String friendlyAlias, EncryptionPartVO[] encryptionParts, String actor)
    throws Exception {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (friendlyAlias == null || "".equals(friendlyAlias)) {
      throw new KeyServiceException(ErrorCodes.CD_NO_FRIENDLY_ALIAS, "No friendly alias was given.");
    }
    if (soapXMLDoc == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No SOAP message was given.");
    }
    if (encryptionParts == null || encryptionParts.length == 0) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No encryption parts were given.");
    }
    Date today = new Date();
    //Find the real alias with friendly alias
    KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, today);

    if (ksi == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_NO_KEY_FOUND_FOR_ALIAS,
        "No key was found under the friendly alias [" + friendlyAlias + "]");
    }
    //verify the entry
    if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
      logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + today);
      throw new KeyStoreInfoRecordTemperedException(friendlyAlias, today);
    }

    String realAlias = ksi.getRealAlias();
    char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
                                                              KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

    Properties cryptoProperties = new Properties();
    //cryptoProperties.put("org.apache.ws.security.crypto.provider", "org.apache.ws.security.components.crypto.BouncyCastle");
    cryptoProperties.put("org.apache.wss4j.crypto.provider", "org.apache.wss4j.common.crypto.Merlin");
    cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.type", ksi.getKeyStoreInfo().getStoreType());
    cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.password", new String(keystorePwd));
    cryptoProperties.put("org.apache.wss4j.crypto.merlin.file", ksi.getKeyStoreInfo().getStoreLocation());

    SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDoc);

    WSSecHeader header = null;
    if (actor != null) {
      //Actor, must understand = false
      header = new WSSecHeader(actor, soapXMLDoc);
    } else {
      //Null actor = final destination, must understand = false;
      header = new WSSecHeader(soapXMLDoc);
    }

    WSSecEncrypt builder = new WSSecEncrypt(header);
    builder.setUserInfo(realAlias);
    builder.setKeyIdentifierType(WSConstants.ISSUER_SERIAL);
    builder.setSymmetricEncAlgorithm(WSConstants.AES_128);

    header.insertSecurityHeader();

    //Encryption parts
    Vector parts = new Vector();
    for (int i = 0; i < encryptionParts.length; i++) {
      WSEncryptionPart encP = new WSEncryptionPart(encryptionParts[i].getEncryptNodeName(), encryptionParts[i].getEncryptNodeNS(),
                                                   encryptionParts[i].getEncryptMethod());
      parts.add(encP);
    }
    builder.getParts().addAll(parts);

    Crypto crypto = CryptoFactory.getInstance(cryptoProperties);

    //logDebug("Before Encryption AES 128/RSA-15");
    KeyGenerator keyGen = KeyUtils.getKeyGenerator(WSConstants.AES_128);
    SecretKey symmetricKey = keyGen.generateKey();
    
    Document encryptedDoc = builder.build(crypto, symmetricKey);
    SOAPMessage encryptedSOAPMsg = this.toSOAPMessage(encryptedDoc);
    //logDebug("After Encryption AES 128/RSA-15");

    return encryptedDoc;
  }

  /**
   * Only X509IssuerSerial is supported.  ONLY use this method when
   * no other security headers exists (decrypt only).
   *
   * @param soapXMLDocument SOAP XML document
   * @param actor SOAP actor
   * @return decrypted document.
   * @throws KeyServiceException
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document decryptSOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (soapXMLDocument == null) {
      logError("decryptSOAPMessageWithWssX509: No SOAP message was given.");
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No SOAP message was given.");
    }

    Object[] decryptInfo = getDecryptInfo(soapXMLDocument);
    Crypto cryptoDec = (Crypto) decryptInfo[0];
    String keyPwd = (String) decryptInfo[1];

    if (cryptoDec == null || keyPwd == null) {
      logError("decryptSOAPMessageWithWssX509: No encryption content found.");
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No encryption content found.");
    }

    WSSecurityEngine secEngine = new WSSecurityEngine();
    try {
      secEngine.processSecurityHeader(soapXMLDocument, actor, new PrivKeyCallbackHandler(keyPwd), cryptoDec);
      //Message soapMsg = new Message(XMLUtils.DocumentToString(soapXMLDocument));
      SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDocument);
      updateSOAPMessage(soapXMLDocument, soapMsg);

      //String decryptedString = soapMsg.getSOAPPartAsString();
      //try {
      //FileWriter fos = new FileWriter(new CommonPropertyNames().PROPERTIES_FILEPATH+"/wssDecrypted.xml");
      //fos.write(decryptedString);
      //fos.close();
      //} catch (Exception ignored) {
      //}
      //return soapMsg.getSOAPEnvelope().getAsDocument();
      return XmlUtils.soapMessageToDocument(soapMsg);
    } catch (WSSecurityException e) {
      logError("WSSecurityException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * This method is able to decrypt & verify soap messages
   * containing WSS Security headers.
   *
   * @param soapXMLDocument SOAP XML Document.
   * @return Decrypted (if originally encrypted) and verified SOAP XML document.
   * @throws WSSecurityException if the header does not verify.
   * @throws KeyServiceException Key Management Utility related exceptions.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document processWssSecurityHeaders(Document soapXMLDocument)
    throws WSSecurityException, KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (soapXMLDocument == null) {
      logError("processWssSecurityHeaders: No SOAP message was given.");
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No SOAP message was given.");
    }

    Object[] decryptInfo = getDecryptInfo(soapXMLDocument);
    Crypto cryptoDec = (Crypto) decryptInfo[0];
    String keyPwd = (String) decryptInfo[1];

    Object[] sigInfo = getSignatureInfo(soapXMLDocument);
    Crypto cryptoSig = (Crypto) sigInfo[0];

    WSSecurityEngine secEngine = new WSSecurityEngine();
    try {
      secEngine.processSecurityHeader(soapXMLDocument, null, new PrivKeyCallbackHandler(new String(keyPwd)), cryptoSig, cryptoDec);
      //Message soapMsg = new Message(XMLUtils.DocumentToString(soapXMLDocument));
      SOAPMessage soapMsg = SoapUtils.toSOAPMessage(soapXMLDocument);
      updateSOAPMessage(soapXMLDocument, soapMsg);

      //
      //String decryptedString = soapMsg.getSOAPPartAsString();
      //try {
      //FileWriter fos = new FileWriter(new CommonPropertyNames().PROPERTIES_FILEPATH+"/wssHeaderProcessed.xml");
      //fos.write(decryptedString);
      //fos.close();
      //} catch (Exception ignored) {
      //}
      //return soapMsg.getSOAPEnvelope().getAsDocument();
      return XmlUtils.soapMessageToDocument(soapMsg);
    } catch (WSSecurityException e) {
      logError("WSSecurityException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * This method is INCOMPATIBLE with addWssX509CertHeader.
   * Either this or the addWssX509CertHeader can be used, not both.
   *
   * @param requestMsg SOAP XML document request
   * @param endpoint SOAP end point
   * @param timeout Time-out duration
   * @param prop Properties
   * @param friendlyAlias Friendly alias for SSL client authen.
   * @return Document SOAP XML document.
   * @throws SOAPException exception in SOAP.
   * @throws KeyServiceException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Document sendMessageWithSSLClientX509Cert(Document requestMsg, String endpoint, Integer timeout, Properties prop, String friendlyAlias)
    throws SOAPException, KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (requestMsg == null) {
      logError("sendMessageWithSSLClientX509Cert: requestMsg is null.");
      throw new SOAPException("requestMsg is null.");
    }
    if (endpoint == null) {
      throw new SOAPException("endpoint is null.");
    }
    if (friendlyAlias == null || "".equals(friendlyAlias)) {
      throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "friendlyAlias is null/empty.");
    }
    if (prop == null) {
      prop = new Properties();
    }
    Date today = new Date();
    try {
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, today);
      if (ksi == null) {
        throw new KeyNotFoundException(friendlyAlias, today);
      }
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + friendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(friendlyAlias, today);
      }

      KeyStoreInfo ksinfo = ksi.getKeyStoreInfo();
      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //SOAPMessage soapRequest = new Message(XMLUtils.DocumentToString(requestMsg));
      SOAPMessage soapRequest = SoapUtils.toSOAPMessage(requestMsg);

      Properties newProps = new Properties(prop);
      newProps.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE);
      newProps.put(PropertyNames.KEY_STORE_FILE_NAME_PROPERTY, ksinfo.getStoreLocation());
      newProps.put(PropertyNames.KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
      newProps.put(PropertyNames.KEY_STORE_TYPE_PROPERTY, ksinfo.getStoreType());

      //Message result = (Message) SoapUtils.sendMessage(soapRequest, endpoint, timeout, newProps);
      SOAPMessage result =  SoapUtils.sendMessage(soapRequest, endpoint, timeout, newProps);
      //return result.getSOAPEnvelope().getAsDocument();
      return XmlUtils.soapMessageToDocument(result);
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Returns a messaging client of EGIS with the key, keystore content readied.
   *
   * @param friendlyAlias Friendly alias to be used to create messaging client.
   * @return MessagingClient EGIS messaging client.
   * @throws KeyServiceException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithFriendlyAlias(String friendlyAlias)
    throws KeyServiceException {
    return getMessagingClientWithFriendlyAlias(friendlyAlias, null);
  }

  /**
   * Returns a messaging client of EGIS with the key, keystore content readied,
   * AUTH_WSS_X509_CERTIFICATE authentication method is used.
   *
   * @param friendlyAlias Friendly alias.
   * @param props Other properties for EGIS
   * @return MessagingClient EGIS messaging client.
   * @throws KeyServiceException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithFriendlyAlias(String friendlyAlias, Properties props)
    throws KeyServiceException {
    return getMessagingClientWithFriendlyAlias(friendlyAlias, null, props);
  }

  	/**
	 * Returns a messaging client of EGIS with the key, keystore content readied,
	 * AUTH_WSS_X509_CERTIFICATE authentication method is used.
	 *
	 * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
	 *                            information to the server.
	 * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
	 *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
	 * @param properties Other properties for EGIS
	 * @return MessagingClient EGIS messaging client.
	 * @throws KeyServiceException exception in operation.
	 */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    try {
      Date today = new Date();

      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);

      if (ksi == null) {
        throw new KeyNotFoundException(authenFriendlyAlias, today);
      }

      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. authenFriendlyAlias:" + authenFriendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //access the password to open the actual key
      char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

      Properties props = null;
      if (properties == null) {
        props = getRuntimeProperties();
      }
      else {
        props = new Properties();
    	  props.putAll(properties);
      }
      props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_WSS_X509_CERTIFICATE);
      props.put(PropertyNames.WSS_KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
      props.put(PropertyNames.WSS_KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
      props.put(PropertyNames.WSS_KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
      props.put(PropertyNames.WSS_PRIVATE_KEY_ALIAS_PROPERTY, ksi.getRealAlias());
      props.put(PropertyNames.WSS_PRIVATE_KEY_PASSWORD_PROPERTY, new String(keyPwd));

      String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();
      if (keyStoreProviderName != null && !"".equals(keyStoreProviderName)) {
        props.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY, keyStoreProviderName);
        //use same provider
        props.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY, keyStoreProviderName);
      }

      //TRUST STORE
      if (trustFriendlyAlias != null) {
        ///////////////////////////////////////
        //Access the truststore.
        KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
        if (ksiTrust == null) {
          throw new CertificateNotFoundException(trustFriendlyAlias, today);
        }
        //verify the entry
        if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
          logWarn("This KeyStoreInfo record has been tempered. trustFriendlyAlias:" + trustFriendlyAlias + " date:" + today);
          throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
        }
        char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
          KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

        props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
        props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));
        props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());
      }

      MessagingClient mclient = getMessagingClientFromCache(props);
      return mclient;
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  	/**
	 * This uses SSL Client authentication.
	 * Returns a messaging client of EGIS with the key, keystore content readied.
	 *
	 * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
	 *                            information to the server.
	 * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
	 *                           for server authentication.
	 * @param properties Other properties for EGIS
	 * @return MessagingClient of EGIS with the key, keystore content readied.
	 * @throws KeyServiceException
	 */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getSSLClientAuthMessagingClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    try {
      Date today = new Date();

      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);

      if (ksi == null) {
        throw new KeyNotFoundException(authenFriendlyAlias, today);
      }

      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + authenFriendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //access the password to open the actual key
      char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

      ///////////////////////////////////////
      //Access the truststore.
      KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
      if (ksiTrust == null) {
        throw new CertificateNotFoundException(trustFriendlyAlias, today);
      }
      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + trustFriendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
      }
      char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      Properties props = null;
      if (properties == null) {
        props = getRuntimeProperties();
      }
      else {
        props = new Properties();
    	  props.putAll(properties);
      }
      //SSL client authen.
      props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE);
      props.put(PropertyNames.KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
      props.put(PropertyNames.KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
      props.put(PropertyNames.KEY_ALIAS_PROPERTY, ksi.getRealAlias());

      //TRUST STORE
      props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
      props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());

      logDebug("MessagingClient properties:" + props.toString());

      props.put(PropertyNames.KEY_ALIAS_PASSWORD_PROPERTY, new String(keyPwd));
      props.put(PropertyNames.KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
      props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));

      //String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();
      //if (keyStoreProviderName!=null && !"".equals(keyStoreProviderName)) {
      //props.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY,
      //keyStoreProviderName);
      ////use same provider
      //props.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY,
      //keyStoreProviderName);
      //}

      MessagingClient mclient = getMessagingClientFromCache(props);

      return mclient;
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

    /**
     * Get properties of key & keystore content
     *
     * @param authenFriendlyAlias Friendly alias.
     *    * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
     *    *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
     *    * @param props Other properties for EGIS.
     * @return properties for SSL Client Auth
     * @throws IOException IOException
     * @throws KeyServiceException KeyServiceException
     */  
    public Properties getPropWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
            throws IOException, KeyServiceException {
        Date today = new Date();

        //read the entry from database
        KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);

        if (ksi == null) {
            throw new KeyNotFoundException(authenFriendlyAlias, today);
        }

        //verify the entry
        if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
            logWarn("This KeyStoreInfo record has been tempered. authenFriendlyAlias:" + authenFriendlyAlias + " date:" + today);
            throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
        }

        char[] keystorePwd =
                pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

        //access the password to open the actual key
        char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

        Properties props = null;
        if (properties == null) {
            props = getRuntimeProperties();
        } else {
            props = new Properties();
            props.putAll(properties);
        }
        props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_WSS_X509_CERTIFICATE);
        props.put(PropertyNames.WSS_KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
        props.put(PropertyNames.WSS_KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
        props.put(PropertyNames.WSS_KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
        props.put(PropertyNames.WSS_PRIVATE_KEY_ALIAS_PROPERTY, ksi.getRealAlias());
        props.put(PropertyNames.WSS_PRIVATE_KEY_PASSWORD_PROPERTY, new String(keyPwd));

        String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();
        if (keyStoreProviderName != null && !"".equals(keyStoreProviderName)) {
            props.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY, keyStoreProviderName);
            //use same provider
            props.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY, keyStoreProviderName);
        }

        //TRUST STORE
        if (trustFriendlyAlias != null) {
            ///////////////////////////////////////
            //Access the truststore.
            KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
            if (ksiTrust == null) {
                throw new CertificateNotFoundException(trustFriendlyAlias, today);
            }
            //verify the entry
            if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
                logWarn("This KeyStoreInfo record has been tempered. trustFriendlyAlias:" + trustFriendlyAlias + " date:" + today);
                throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
            }
            char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
                                                                        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

            props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
            props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));
            props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());
        }
        return props;
    }
  
  /**
   * Get properties for SSL Client Auth
   * @param authenFriendlyAlias friendly alias of key store
   * @param trustFriendlyAlias friendly alias of truststore
   * @param properties Other properties for EGIS
   * @return properties for SSL Client Auth
   * @throws KeyServiceException
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public Properties getSSLClientAuthPropWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    try {
      Date today = new Date();

      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);

      if (ksi == null) {
        throw new KeyNotFoundException(authenFriendlyAlias, today);
      }

      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + authenFriendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      //access the password to open the actual key
      char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

      ///////////////////////////////////////
      //Access the truststore.
      KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
      if (ksiTrust == null) {
        throw new CertificateNotFoundException(trustFriendlyAlias, today);
      }
      //verify the entry
      if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
        logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + trustFriendlyAlias + " date:" + today);
        throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
      }
      char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      Properties props = null;
      if (properties == null) {
        props = getRuntimeProperties();
      }
      else {
        props = new Properties();
    	  props.putAll(properties);
      }
      //SSL client authen.
      props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE);
      props.put(PropertyNames.KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
      props.put(PropertyNames.KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
      props.put(PropertyNames.KEY_ALIAS_PROPERTY, ksi.getRealAlias());

      //TRUST STORE
      props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
      props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());

      logDebug("MessagingClient properties:" + props.toString());

      props.put(PropertyNames.KEY_ALIAS_PASSWORD_PROPERTY, new String(keyPwd));
      props.put(PropertyNames.KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
      props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));

      return props;
    } catch (KeyServiceException e) {
      logError("KeyServiceException", e);
      throw e;
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }
  /**
   * Returns a Pki client of EGIS with the key, keystore content readied.
   * @deprecated replaced by getPkiClientWithFriendlyAlias(String, String, Properties)
   *
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param props Other properties for EGIS.
   * @return PkiClient of EGIS with the key, keystore content readied.
   * @throws KeyServiceException exception in operation.
   */
    @RolesAllowed({ "keyservice_readonly", "keyservice_admin", "keyservice_internal" })
    public PkiClient getPkiClientWithFriendlyAlias(String authenFriendlyAlias, Properties props) throws KeyServiceException {
        return getPkiClientWithFriendlyAlias(authenFriendlyAlias, null, props);
    }
  /**
   * Returns a Pki client of EGIS with the key, keystore content readied.
   * Authentication type AUTH_WSS_X509_CERTIFICATE is used.
   *
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
   *                           for server authentication.
   * @param properties Other properties for EGIS.
   * @return PkiClient of EGIS with the key, keystore content readied.
   * @throws KeyServiceException exception in operation.
   */
    @RolesAllowed({ "keyservice_readonly", "keyservice_admin", "keyservice_internal" })
    public PkiClient getPkiClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
            throws KeyServiceException {

        if (!initialized) {
            throw new KeyServiceNotInitializedException();
        }

        try {
            Date today = new Date();

            //read the entry from database
            KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);

            if (ksi == null) {
                throw new KeyNotFoundException(authenFriendlyAlias, today);
            }

            //verify the entry
            if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
                logWarn("This KeyStoreInfo record has been tempered. authenFriendlyAlias:" + authenFriendlyAlias + " date:" + today);
                throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
            }

            char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
                                                                      KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

            //access the password to open the actual key
            char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

            Properties props = null;
            if (properties == null) {
                props = getRuntimeProperties();
            } else {
                props = new Properties();
                props.putAll(properties);
            }
            props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_WSS_X509_CERTIFICATE);
            props.put(PropertyNames.WSS_KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
            props.put(PropertyNames.WSS_KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
            props.put(PropertyNames.WSS_KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
            props.put(PropertyNames.WSS_PRIVATE_KEY_ALIAS_PROPERTY, ksi.getRealAlias());
            props.put(PropertyNames.WSS_PRIVATE_KEY_PASSWORD_PROPERTY, new String(keyPwd));

            String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();
            if (keyStoreProviderName != null && !"".equals(keyStoreProviderName)) {
                props.put(IWssPropertyNames.WSS_KEY_STORE_PROVIDER_PROPERTY, keyStoreProviderName);
                //use same provider
                props.put(IWssPropertyNames.WSS_CERT_PROVIDER_PROPERTY, keyStoreProviderName);
            }

            //TRUST STORE
            if (trustFriendlyAlias != null) {
                ///////////////////////////////////////
                //Access the truststore.
                KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
                if (ksiTrust == null) {
                    throw new CertificateNotFoundException(trustFriendlyAlias, today);
                }
                //verify the entry
                if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
                    logWarn("This KeyStoreInfo record has been tempered. trustFriendlyAlias:" + trustFriendlyAlias + " date:" + today);
                    throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
                }
                char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
                                                                            KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

                props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
                props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));
                props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());
            }

            PkiClient pkiclient = getPkiClientFromCache(props);
            return pkiclient;
        } catch (KeyServiceException e) {
            logError("KeyServiceException", e);
            throw e;
        } catch (Exception e) {
            logError(e.getClass().getName(), e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
        }
    }

    /**
     * Returns a Pki client of EGIS with the key, keystore content ready,
     * using SSL Client authentication method to authen with EGIS.
     *
     * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
     *                            information to the server.
     * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
     *                           for server authentication.
     * @param properties Other properties for EGIS
     * @return PkiClient of EGIS with the key, keystore content ready.
     * @throws KeyServiceException
     */
    @RolesAllowed({ "keyservice_readonly", "keyservice_admin", "keyservice_internal" })
    public PkiClient getSSLClientAuthenPkiClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
            throws KeyServiceException {

        if (!initialized) {
            throw new KeyServiceNotInitializedException();
        }

        try {
            Date today = new Date();

            /////////////////////////////////////
            //Access private key
            //read the entry from database
            KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(authenFriendlyAlias, today);
            if (ksi == null) {
                throw new KeyNotFoundException(authenFriendlyAlias, today);
            }

            //verify the entry
            if (!verifyKeyStoreIndexEntry(ksi, masterCertificate)) {
                logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + authenFriendlyAlias + " date:" + today);
                throw new KeyStoreInfoRecordTemperedException(authenFriendlyAlias, today);
            }

            char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
                                                                      KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

            //access the password to open the actual key
            char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

            ///////////////////////////////////////
            //Access the truststore.
            KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
            if (ksiTrust == null) {
                throw new CertificateNotFoundException(trustFriendlyAlias, today);
            }
            //verify the entry
            if (!verifyKeyStoreIndexEntry(ksiTrust, masterCertificate)) {
                logWarn("This KeyStoreInfo record has been tempered. friendlyAlias:" + trustFriendlyAlias + " date:" + today);
                throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
            }
            char[] trustStorePwd = pwdOpsLocal.retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
                                                                        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

            Properties props = null;
            if (properties == null) {
                props = getRuntimeProperties();
            } else {
                props = new Properties();
                props.putAll(properties);
            }
            //SSL Client Authen
            props.put(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE);
            props.put(PropertyNames.KEY_STORE_FILE_NAME_PROPERTY, ksi.getKeyStoreInfo().getStoreLocation());
            props.put(PropertyNames.KEY_STORE_PASSWORD_PROPERTY, new String(keystorePwd));
            props.put(PropertyNames.KEY_STORE_TYPE_PROPERTY, ksi.getKeyStoreInfo().getStoreType());
            props.put(PropertyNames.KEY_ALIAS_PROPERTY, ksi.getRealAlias());
            props.put(PropertyNames.KEY_ALIAS_PASSWORD_PROPERTY, new String(keyPwd));

            //TRUST STORE
            props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
            props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));
            props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());

            //String keyStoreProviderName = ksi.getKeyStoreInfo().getProvider();

            PkiClient pkiclient = getPkiClientFromCache(props);
            return pkiclient;
        } catch (KeyServiceException e) {
            logError("KeyServiceException", e);
            throw e;
        } catch (Exception e) {
            logError(e.getClass().getName(), e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
        }
    }

  /**
   * This method encrypts a file's data with Cryptographic Messaging Syntax (CMS).
   * Since this is a stream implementation, the size limitation is arbitrary to the underlying OS.
   *
   * @param friendlyAlias Friendly alias of the recipient associated with the certificate
   * @param inFilename file path and name to encrypt
   * @param outFilename file path and name to encrypt
   * @throws KeyServiceException exception in operation.
   */
  @PermitAll
  public void encryptCMSDataStream(String friendlyAlias, String inFilename, String outFilename)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (friendlyAlias == null || "".equals(friendlyAlias)) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "friendlyAlias was not given.");
    }

    FileInputStream fIn = null;
    FileOutputStream fOut = null;
    BufferedOutputStream bfOut = null; //for performance
    BufferedInputStream bfIn = null; //for performance

    OutputStream out = null;
    try {
      String cmsProvider = getRuntimeProperties().getProperty(PROPERTY_CRYPTOGRAPHIC_MESSAGE_SYNTAX_PROVIDER);

      X509Certificate cert = (X509Certificate) retrieveCert(friendlyAlias, new Date());

      CMSEnvelopedDataStreamGenerator streamGen = new CMSEnvelopedDataStreamGenerator();

      streamGen.addRecipientInfoGenerator(new JceKeyTransRecipientInfoGenerator(cert).setProvider(cmsProvider));

      fIn = new FileInputStream(inFilename);
      bfIn = new BufferedInputStream(fIn);

      fOut = new FileOutputStream(outFilename);
      bfOut = new BufferedOutputStream(fOut);

      out = streamGen.open(bfOut, new JceCMSContentEncryptorBuilder(CMSAlgorithm.AES128_CBC).setProvider(cmsProvider).build());

      byte[] buffer = new byte[BUFFER_SIZE_64K]; //64k buffer
      int count = bfIn.read(buffer); //read data in
      while (count > 0) {
        out.write(buffer, 0, count); //write encrypted out
        count = bfIn.read(buffer);
      }
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception encountered in encryptStreamDataCMS", e);
    } finally {
      if (bfIn != null) {
        try {
          bfIn.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (fIn != null) {
        try {
          fIn.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (out != null) {
        try {
          out.flush();
          out.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (bfOut != null) {
        try {
          bfOut.flush();
          bfOut.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (fOut != null) {
        try {
          fOut.flush();
          fOut.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
    }
  }

  	/**
	 * This method decrypts a file's data with Cryptographic Messaging Syntax (CMS).
	 * Since this is a stream implementation, the size limitation is arbitrary to the underlying OS.
	 * Note: This implementation is file (stream) based.  The side-effect is having decrypted (plain)
	 *       data stored in a media which may be unsecured.
	 *
	 * @param inFilename Input encrypted file path and name
	 * @param outFilename Output decrypted file path and name
	 * 
	 * @throws KeyServiceException exception in operation.
	 */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public void decryptCMSDataStream(String inFilename, String outFilename)
    throws KeyServiceException {

    if (!initialized) {
      throw new KeyServiceNotInitializedException();
    }

    if (inFilename == null || "".equals(inFilename) || outFilename == null || "".equals(outFilename)) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Both inFilename, outFilename must be given.");
    }

    FileInputStream fIn = null;
    FileOutputStream fOut = null;
    BufferedOutputStream bfOut = null; //for performance
    BufferedInputStream bfIn = null; //for performance
    InputStream decryptedInput = null;

    OutputStream out = null;
    try {
      String cmsProvider = getRuntimeProperties().getProperty(PROPERTY_CRYPTOGRAPHIC_MESSAGE_SYNTAX_PROVIDER);

      fIn = new FileInputStream(inFilename);
      bfIn = new BufferedInputStream(fIn, BUFFER_SIZE_64K);
      CMSEnvelopedDataParser cmsEnvelopedDataParser = new CMSEnvelopedDataParser(bfIn);

      RecipientInformationStore recipients = cmsEnvelopedDataParser.getRecipientInfos();

      Collection c = recipients.getRecipients();
      Iterator it = c.iterator();

      String issuerName = null;
      BigInteger serialNo = null;
      RecipientInformation recipient = null;
      while (it.hasNext()) {
        recipient = (RecipientInformation) it.next();
        RecipientId rID = recipient.getRID();
        if (rID.getType() != RecipientId.keyTrans) continue;
        issuerName = new X500Principal(((KeyTransRecipientId) rID).getIssuer().getEncoded("DER")).getName(X500Principal.RFC2253); //RFC 2253 format.
        serialNo = ((KeyTransRecipientId) rID).getSerialNumber();
        break;
      }

      if (issuerName == null) {
        //no recipient information had been found.
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "No recipient information had been found.  The message is invalid.");
      }

      logInfo("Decrypting CMS data stream, found issuer:" + issuerName + " serialNo:" + serialNo);

      PrivateKey privateKey = (PrivateKey) retrieveKeyByIssuerNameAndSerial(issuerName, serialNo);

      CMSTypedStream recData = recipient.getContentStream(new JceKeyTransEnvelopedRecipient(privateKey).setProvider(cmsProvider));

      decryptedInput = recData.getContentStream();
      fOut = new FileOutputStream(outFilename);
      bfOut = new BufferedOutputStream(fOut);

      byte[] buffer = new byte[BUFFER_SIZE_64K];
      int byteCount = decryptedInput.read(buffer);

      while (byteCount > 0) {
        bfOut.write(buffer, 0, byteCount); //write encrypted out
        byteCount = decryptedInput.read(buffer); //read data in
      }
    } catch (Exception e) {
      logError(e.getClass().getName(), e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception encountered in encryptStreamDataCMS", e);
    } finally {
      if (bfIn != null) {
        try {
          bfIn.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (fIn != null) {
        try {
          fIn.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (bfOut != null) {
        try {
          bfOut.flush();
          bfOut.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (fOut != null) {
        try {
          fOut.flush();
          fOut.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (decryptedInput != null) {
        try {
          decryptedInput.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
      if (out != null) {
        try {
          out.close();
        } catch (IOException e) {
          logError("encryptStreamDataCMS", e);
        }
      }
    }
  }

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  @Override
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }

  /**
   * This method calls EGIS PKI CRL (Certificate Revocation List) checking service
   * to verify a certificate against the CRL.
   *
   * @param certificate Certificate to be checked against the CRL
   * @return hk.gov.gcis.rm.keyservice.common.Constants#CERTIFICATE_STATUS_VALID for valid. <br/>
   *         hk.gov.gcis.rm.keyservice.common.Constants#CERTIFICATE_STATUS_EXPIRED for expired. <br/>
   *         hk.gov.gcis.rm.keyservice.common.Constants#CERTIFICATE_STATUS_NOT_YET_VALID for not yet valid. <br/>
   *         hk.gov.gcis.rm.keyservice.common.Constants#CERTIFICATE_STATUS_REVOKED for revoked. <br/>
   * @throws KeyServiceException exception in operation.
   * @throws SignatureException problem arised from verifying the signed CRL response.
   */
  private String checkCRL(Certificate certificate)
    throws KeyServiceException, SignatureException {
    try {
      Properties runtimeProperties = getRuntimeProperties();
      PkiClient crlClient = null;

      String crlCheckingAuthType = runtimeProperties.getProperty(
        hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_KEY);

      if (runtimeProperties.containsKey(
        hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_WSS_USERNAME_PASSWORD)) {
        //User name - password authen method.
        String wssUserName = runtimeProperties.getProperty(
          hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_USERNAME_KEY);
        String usage = runtimeProperties.getProperty(
          hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_USERNAME_USAGE_KEY);
        if (usage == null) {
          throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
            "Please set up a passphrase for user ID:" + wssUserName + " usage type:" + usage
            + " in Key Management Utility and a property for key: "
            + hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_USERNAME_USAGE_KEY);
        }
        char[] wssUserPassword = null;
        try {
          wssUserPassword = pwdOpsLocal.retrieve(wssUserName, usage);
          if (wssUserPassword == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
              "Please set up a passphrase for user ID:" + wssUserName + " usage type:" + usage + " in Key Management Utility");
          }
        } catch (KeyStoreException e) {
          throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
            "Exception occurred retrieving the authentication password for CRL checking service." + e.getMessage());

        }
        finally {
          if(wssUserPassword!=null) {
            Arrays.fill(wssUserPassword, ' ');
          }
        }
        runtimeProperties.setProperty(hk.gov.gcis.ss.common.client.PropertyNames.AUTH_TYPE_PROPERTY,
                                      hk.gov.gcis.ss.common.client.PropertyNames.AUTH_WSS_USERNAME_PASSWORD);
        runtimeProperties.setProperty(IWssPropertyNames.WSS_USERNAME_PROPERTY, wssUserName);
        runtimeProperties.setProperty(IWssPropertyNames.WSS_PASSWORD_PROPERTY, new String(wssUserPassword));

        crlClient = getPkiClientFromCache(runtimeProperties);
      } else if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE.equals(
        crlCheckingAuthType)) {
        //WSS X509 certificate authen method.
        //get friendly alias
        if (!runtimeProperties.containsKey(
          hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS)) {
          throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
            "Please set up property " + hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS
            + " for CRL checking service authentication.");
        }
        String friendlyAlias = runtimeProperties.getProperty(
          hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS);

        crlClient = this.getPkiClientWithFriendlyAlias(friendlyAlias, runtimeProperties);

      } else if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE.equals(
        crlCheckingAuthType)
          || hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFICATE.equals(
            crlCheckingAuthType)) {
        //get friendly alias
        if (runtimeProperties.containsKey(
          hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS)) {
          String authenFriendlyAlias = runtimeProperties.getProperty(
            hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS);
          String trustFriendlyAlias = runtimeProperties.getProperty(
            hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_AUTHENTICATION_TRUST_FRIENDLY_ALIAS);

          crlClient = this.getSSLClientAuthenPkiClientWithFriendlyAlias(authenFriendlyAlias, trustFriendlyAlias, runtimeProperties);
        }
      } else { //unknown auth type
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "Unknown authentication type.  Please specify a CRL authentication method in Key Management Utility properties file.");
      }
      SOAPMessage message = crlClient.createCheckCRLRequest(certificate,
        runtimeProperties.getProperty(hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_WAIT_MODE),
        runtimeProperties.getProperty(hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECKING_SIGN_REPLY));

      //send the request to SCOPES
      message = crlClient.sendCheckCRLRequest(message);

      if (message.getSOAPPart().getEnvelope().getBody().hasFault()) {
        SOAPFault fault = message.getSOAPPart().getEnvelope().getBody().getFault();
        throw new SOAPException("SOAP fault encountered." + fault.getFaultString());
      }

      //verify response signature, if any
      try {
        if (!crlClient.verifyCheckCRLResponse(message)) {
          throw new SignatureException("Invalid Signature");
        }
      } catch (Exception e) {
        throw new ApplicationException("PkiClient verify crl response error." + e.getMessage());
      }

      //parse the response
      //return crlClient.parseCheckCRLResponse(message);
      CRLCheckingResponse response = crlClient.getCheckCRLResponse(message);
      return response.getCertStatus();
    } catch (IOException e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Unable to read properties files." + e.getMessage());
    } catch (SOAPException e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "SOAPException " + e.getMessage());
    } catch (ApplicationException e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ApplicationException " + e.getMessage());
    } catch (CertificateEncodingException e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "CertificateEncodingException " + e.getMessage());
    }
  }

  private SOAPMessage toSOAPMessage(Document doc)
    throws InvalidCanonicalizerException, CanonicalizationException, SOAPException, IOException {
    try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
      Canonicalizer c14n = Canonicalizer.getInstance(Canonicalizer.ALGO_ID_C14N_WITH_COMMENTS);
      c14n.canonicalizeSubtree(doc, byteArrayOutputStream);
      ByteArrayInputStream in = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        
      MessageFactory factory = MessageFactory.newInstance();
      //MessageFactory factory = new MessageFactoryImpl();
      return factory.createMessage(null, in);
    }
  }

  /**
   * Get the soap header regardless of version
   * @param soapXMLDocument
   * @return
   * @throws SOAPException
   * @throws KeyServiceException
   */
  private Element getSOAPHeader(Document soapXMLDocument)
    throws SOAPException, KeyServiceException {
    //Get the soap header (Try SOAP1.1)
    NodeList soapHeaders = soapXMLDocument.getElementsByTagNameNS(SOAPConstants.URI_NS_SOAP_1_1_ENVELOPE,
    		CommonConstants.ELEM_HEADER);

    if (soapHeaders != null && soapHeaders.getLength() != 1) {
      soapHeaders = soapXMLDocument.getElementsByTagNameNS(SOAPConstants.URI_NS_SOAP_1_2_ENVELOPE,
    		  CommonConstants.ELEM_HEADER);
      if (soapHeaders != null && soapHeaders.getLength() != 1) {
        throw new SOAPException("Soap header not found");
      }
    }
    if (soapHeaders != null) {
      return (Element) soapHeaders.item(0);
    } else {
      return null;
    }
  }

  private Element getSecurityHeader(Element soapHeader)
    throws SOAPException {
    //Get the security header (Try wsse oasis 2004/01)
    //can try other versions if necessary
    //String ns = WSConstants.WSSE_NS_OASIS_1_0; //http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd
    String ns = WSConstants.WSSE_NS; //http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd
    String qname = WSConstants.WSSE_LN;
    NodeList secuHeaders = soapHeader.getElementsByTagNameNS(ns, qname);
    if (secuHeaders == null || secuHeaders.getLength() == 0) {
      throw new SOAPException("No secuirty header found.");
    }
    return (Element) secuHeaders.item(0);
  }

  /**
   * Get the issuer name and serial number regardless of token type
   *
   * @param soapHeader
   * @param output
   * @throws SOAPException
   * @throws KeyServiceException
   */
  private void getIssuerNameAndSerial(Element secuHeader, ArrayList output)
    throws SOAPException, KeyServiceException {

    try {
      //Trying wsse:BinarySecurityToken
      getWithBinarySecurityToken(secuHeader, output);
    } catch (CertificateException e) {
      throw new SOAPException("Unable to handle certificate in BinarySecurityToken.");
    }
    if (output.size() == 2) {
      return;
    } //found

    //Trying wsse:BinarySecurityToken
    getWithIssuerNameAndSerial(secuHeader, output);
    if (output.size() == 2) {
      return;
    } //found

    //other methods
  }

  private void getWithBinarySecurityToken(Element soapHeader, ArrayList output)
    throws CertificateException {
    //Find binary security token
    //String ns = WSConstants.WSSE_NS_OASIS_1_0;
    String ns = WSConstants.WSSE_NS; //http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd
    String qname = WSConstants.BINARY_TOKEN_LN;
    NodeList binSecuToken = soapHeader.getElementsByTagNameNS(ns, qname);

    if (binSecuToken == null || binSecuToken.getLength() == 0) {
      //try other versions
      return;
    }
    Element binSecuTokenElement = (Element) binSecuToken.item(0);
    String base64encodedCert = binSecuTokenElement.getFirstChild().getNodeValue();

    //Read and parse the certificate to find out the algorithm.
    byte[] certBytes = PKIUtil.base64Decode(base64encodedCert);
    CertificateFactory cf;
    try {
      cf = CertificateFactory.getInstance("X.509");
      X509Certificate cert = (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(certBytes));
      String issuerDNName = X500PrincipalHelper.getOrderedRelativeDistinguishedName(cert.getIssuerX500Principal(),
        X500PrincipalHelper.getDefaultOrder());
      //String issuerDNName = cert.getIssuerDN().getName();
      output.add(issuerDNName.toString());
      output.add(cert.getSerialNumber());
    } catch (CertificateException ce) {
      logError(ce.getClass().getName() + ce.getMessage());
      throw ce;
    }
  }

  private void getWithIssuerNameAndSerial(Element soapHeader, ArrayList output)
    throws SOAPException {
    //Find the ds:Signature block
    NodeList nl = soapHeader.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE);
    if (nl == null || nl.getLength() == 0) {
      return; //throw new SOAPException("No signature block was found.");
    }

    Element sigBlock = (Element) nl.item(0);
    //Find the X509IssuerName
    nl = sigBlock.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_X509ISSUERNAME);
    if (nl == null || nl.getLength() == 0) {
      return; //throw new SOAPException("No X509IssuerName was found.");
    }
    String x509IssuerName = nl.item(0).getFirstChild().getNodeValue();

    //Find the X509IssuerSerial
    nl = sigBlock.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_X509ISSUERSERIAL);
    if (nl == null || nl.getLength() == 0) {
      throw new SOAPException("No X509IssuerSerial was found.");
    }
    String x509IssuerSerial = nl.item(0).getFirstChild().getNodeValue();

    if (x509IssuerName == null || "".equals(x509IssuerName.trim())) {
      throw new SOAPException("X509IssuerName is empty.");
    }
    if (x509IssuerSerial == null || "".equals(x509IssuerSerial.trim())) {
      throw new SOAPException("X509IssuerSerial is empty.");
    }
    BigInteger issuerSerial = null;
    try {
      issuerSerial = new BigInteger(x509IssuerSerial);
    } catch (NumberFormatException e) {
      throw new SOAPException("X509IssuerSerial is incorrect:" + x509IssuerSerial);
    }
    output.add(x509IssuerName);
    output.add(issuerSerial);
  }

  private Object[] getDecryptInfo(Document soapXMLDocument)
    throws KeyServiceException {
    //The aim is to retrieve the passwords of the keystore & key for decryption
    try {
      //Extract the issuer name and serial no
      String issuerName = null;
      BigInteger serialNo = null;

      KeyStoreIndex ksi = null;
      char[] keystorePwd = null;

      StringBuffer keyPwdStrBuffer = new StringBuffer();
      ksi = findKeyInfo(soapXMLDocument, keyPwdStrBuffer);

      //access the password to open the keystore
      keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
                                                         KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      Properties cryptoProperties = new Properties();
      cryptoProperties.put("org.apache.wss4j.crypto.provider", "org.apache.wss4j.common.crypto.Merlin");
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.type", ksi.getKeyStoreInfo().getStoreType());
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.password", new String(keystorePwd));
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.file", ksi.getKeyStoreInfo().getStoreLocation());
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.alias", ksi.getRealAlias());
      
      Crypto cryptoDec = CryptoFactory.getInstance(cryptoProperties);

      return new Object[] {cryptoDec, keyPwdStrBuffer.toString()};
    } catch (NumberFormatException e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "NumberFormatException X509SerialNumber", e);
    } catch (SOAPException e) {
      //No encryption content exists
      return new Object[] {null, null};
    } catch (Exception frDAO) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", frDAO);
    }
  }

  private KeyStoreIndex findKeyInfo(Document soapXMLDocument, StringBuffer keyPwdStrBuffer)
    throws SOAPException, KeyServiceException, Exception {
    BigInteger serialNo = null;
    String issuerName = null;

    NodeList nl = soapXMLDocument.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_X509ISSUERNAME);
    if (nl.getLength() > 1) {
      throw new SOAPException("More than 1 X509IssuerName exists.");
    }

    if (nl.getLength() == 0) { //No X509IssuerName exists, look for binary security token
      throw new SOAPException("No X509IssuerName exists.");
    }
    issuerName = nl.item(0).getFirstChild().getNodeValue().trim();

    nl = soapXMLDocument.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_X509SERIALNUMBER);
    if (nl.getLength() > 1) {
      throw new SOAPException("More than 1 X509SerialNumber exists.");
    } else if (nl.getLength() == 0) {
      throw new SOAPException("No X509SerialNumber exists.");
    }
    String serialStr = nl.item(0).getFirstChild().getNodeValue();
    if (serialStr == null || "".equals(serialStr.trim())) {
      throw new SOAPException("Unable to resolve X509SerialNumber:" + serialStr);
    }
    serialStr = serialStr.trim();
    //Regular expression is used to locate the first decimal found
    //due to white space and carriage returns
    Pattern p = Pattern.compile("\\d*");
    Matcher m = p.matcher(serialStr);
    if (m.find()) {
      logInfo("Found X509IssuerName:" + issuerName + " serial no:" + serialStr.substring(m.start()));
      serialNo = new BigInteger(serialStr.substring(m.start()));
    } else {
      logError("Unable to resolve X509SerialNumber:" + serialStr);
      throw new SOAPException("Unable to resolve X509SerialNumber:" + serialStr);
    }
    //workaround: re-set into the node as the library is unable to take white space and carriage returns
    nl.item(0).getFirstChild().setNodeValue(serialNo.toString());

    //This issuer name is to be converted to RFC2253 format if not alredy in this format.
    String sortedIssuerName = X500PrincipalHelper.getOrderedRelativeDistinguishedName(issuerName,
      X500PrincipalHelper.getDefaultOrder());

    //Retrieve the cert with issuer name and serial number
    List<KeyStoreIndex> allEntries = keystoreIndexDAO.findAllByIssuerNameAndSerial(sortedIssuerName, serialNo.toString());
    if (allEntries == null || allEntries.size() == 0) {
      logError("No key was found for SOAP decryption under the X509IssuerName:" + sortedIssuerName + " X509SerialNumber:" + serialNo);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
        "No key was found for SOAP decryption under the X509IssuerName:" + sortedIssuerName + " X509SerialNumber:" + serialNo);
    }

    KeyStoreIndex ksi = null;
    for (Iterator<KeyStoreIndex> itor = allEntries.iterator(); itor.hasNext();) {
      ksi = itor.next();
      //access the password to open the actual key
      try {
        char[] keyPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);
        //key entry found
        keyPwdStrBuffer.append(keyPwd);
        return ksi;
      } catch (PasswordNotFoundException e) {
        continue; //try next one, this is not a key.
      }
    }
    if (ksi == null) {
      logError("No key was found for SOAP decryption under the X509IssuerName:" + sortedIssuerName + " X509SerialNumber:" + serialNo);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
        "No key was found for SOAP decryption under the X509IssuerName:" + sortedIssuerName + " X509SerialNumber:" + serialNo);
    }
    return ksi; //never reaches here.
  }

  private Object[] getSignatureInfo(Document soapXMLDocument)
    throws KeyServiceException {

    try {
      Element soapHeader = getSOAPHeader(soapXMLDocument);
      Element secuHeader = getSecurityHeader(soapHeader);
      ArrayList issuerNameAndSerial = new ArrayList();
      getIssuerNameAndSerial(secuHeader, issuerNameAndSerial);

      if (issuerNameAndSerial.size() != 2 || issuerNameAndSerial.get(0) == null || issuerNameAndSerial.get(1) == null) {
        throw new SOAPException("Unable to find any X509 certificate token in the SOAP message.");
      }
      String x509IssuerName = (String) issuerNameAndSerial.get(0);
      BigInteger issuerSerial = (BigInteger) issuerNameAndSerial.get(1);

      //This issuer name is to be converted to RFC2253 format if not alredy in this format.
      String sortedIssuerName = X500PrincipalHelper.getOrderedRelativeDistinguishedName(x509IssuerName,
        X500PrincipalHelper.getDefaultOrder());

      //Retrieve the keystore to this certificate
      //read the entry from database
      KeyStoreIndex ksi = keystoreIndexDAO.findByIssuerNameAndSerial(sortedIssuerName, issuerSerial.toString());
      if (ksi == null) {
        throw new CertificateNotFoundException(sortedIssuerName, issuerSerial.toString());
      }

      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);

      Properties cryptoProperties = new Properties();
      cryptoProperties.put("org.apache.wss4j.crypto.provider", "org.apache.wss4j.common.crypto.Merlin");
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.type", ksi.getKeyStoreInfo().getStoreType());
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.keystore.password", new String(keystorePwd));
      cryptoProperties.put("org.apache.wss4j.crypto.merlin.file", ksi.getKeyStoreInfo().getStoreLocation());

      //Crypto crypto = CryptoFactory.getInstance("org.apache.ws.security.components.crypto.Merlin", cryptoProperties);
      Crypto crypto = CryptoFactory.getInstance(cryptoProperties);
      return new Object[] {
        crypto, ksi.getKeyStoreInfo().getStoreLocation(), new String(keystorePwd),
        ksi.getKeyStoreInfo().getStoreType()};
    } catch (SOAPException e) {
      return new Object[] {null};
    } catch (Exception frDAO) {
      logError(frDAO.getClass().getName() + " getSignatureInfo", frDAO);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "getSignatureInfo", frDAO);
    }
  }

  /**
   * Set the document into soap part.
   * @param doc XML document
   * @param message SOAP message
   * @return SOAP message
   * @throws Exception
   */
  private SOAPMessage updateSOAPMessage(Document doc, SOAPMessage message)
    throws Exception {
    DOMSource domSource = new DOMSource(doc);
    message.getSOAPPart().setContent(domSource);
    return message;
  }

  private boolean verifyKeyStoreIndexEntry(KeyStoreIndex ksi, Certificate cert)
    throws IOException {
    Properties properties = getRuntimeProperties();
    return verifyKeyStoreIndexEntry(ksi, cert, properties);
  }

  //This method is opened for PasswordOperations to use.
  static boolean verifyKeyStoreIndexEntry(KeyStoreIndex ksi, Certificate cert, Properties runtimeProperties) {
    byte[] dataBytes = null;
    byte[] signatureBytes = null;

    //This allows non Two-factor authentications
    //Certificate is not available, ignore signature checking
    if (cert == null) {
      return true;
    }
    String hashAlgo = runtimeProperties.getProperty(hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);

    //verify the entry
    StringBuffer data = new StringBuffer();
    data.append(ksi.getFriendlyAlias());
    data.append(ksi.getRealAlias());
    data.append(ksi.getValidFrom().getTime());
    data.append(ksi.getValidTo().getTime());
    data.append(ksi.getIssuerName());
    data.append(ksi.getSerialNo());
    try {
      dataBytes = data.toString().getBytes(PKIUtil.DEFAULT_ENCODING);
      signatureBytes = BASE64Coder.decode(ksi.getSignature().getBytes(PKIUtil.DEFAULT_ENCODING));
      Signature sig = Signature.getInstance(hashAlgo + "With" + cert.getPublicKey().getAlgorithm());
      sig.initVerify(cert);
      sig.update(dataBytes);
      return sig.verify(signatureBytes);
    } catch (NoSuchAlgorithmException e) {
      return false;
    } catch (InvalidKeyException e) {
      return false;
    } catch (SignatureException e) {
      return false;
    } catch (UnsupportedEncodingException e1) {
      return false; //never happens
    }
  }

//  private KeyStore getKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal, boolean refresh)
//    throws Exception {
//    logDebug("==>getKeyStore");
//
//    if (refresh) {
//      String refreshInterval = getRuntimeProperties().getProperty(KeyServiceManagerEJB.REFRESH_INTERVAL_MILLIS);
//      long refreshIntervalL = 0;
//      try {
//        refreshIntervalL = new Long(refreshInterval).longValue();
//      } catch (Exception e) {
//        refreshIntervalL = 0;
//      }
//
//      //determine if it should be refreshed
//      Date lastRefresh = (Date) keyStoreCacheLastRefresh.get(ksi.getKeyStoreInfo().getKeyStoreInfoId());
//      if (lastRefresh != null && ( System.currentTimeMillis() - lastRefresh.getTime() ) < refreshIntervalL) {
//        refresh = false;
//      }
//    }
//
//    if (!keyStoreCache.containsKey(ksi.getKeyStoreInfo().getKeyStoreInfoId())) {
//      logDebug("  == (no cached, force refresh)");
//      refresh = true;
//    }
//
//    KeyStore ks = null;
//    //Modified for ERACOM HSM.
//    refresh = true;
//    if (refresh) {
//      logDebug("  == (refresh=true)");
//      //access the keystore
//      String provider = ksi.getKeyStoreInfo().getProvider();
//
//      if (provider != null && !"".equals(provider)) {
//        ks = KeyStore.getInstance(ksi.getKeyStoreInfo().getStoreType(), provider);
//      } else {
//        ks = KeyStore.getInstance(ksi.getKeyStoreInfo().getStoreType());
//      }
//
//      //access the password to open the keystore
//      char[] keystorePwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
//        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);
//
//      //logDebug( "Loading keystore password:" + keystorePwd );
//
//      String storeLocation = ksi.getKeyStoreInfo().getStoreLocation();
//      if (storeLocation != null && !"".equals(storeLocation)) {
//        FileInputStream fis = new FileInputStream(storeLocation);
//        if (fis != null && fis.available() > 0) {
//          try {
//            ks.load(fis, keystorePwd);
//          } catch (IOException e){
//            fis.close();
//            logError("getKeyStore", e);
//          }
//        } else {
//          logInfo("Trying non file based.  Had problem loading keystore at:" + storeLocation);
//          ks.load(null, keystorePwd);
//        }
//        if (fis != null) {
//          try {
//            fis.close();
//          } catch (IOException e) {
//            logError("getKeyStore", e);
//          }
//        }
//      } else {
//        ks.load(null, keystorePwd);
//      }
//
//      keyStoreCacheLastRefresh.put(ksi.getKeyStoreInfo().getKeyStoreInfoId(), new Date());
//      keyStoreCache.put(ksi.getKeyStoreInfo().getKeyStoreInfoId(), ks);
//    } else {
//      ks = (KeyStore) keyStoreCache.get(ksi.getKeyStoreInfo().getKeyStoreInfoId());
//    }
//
//    logDebug("<==getKeyStore");
//    return ks;
//  }

  private Key getKeyFromKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal)
    throws Exception {
    //check to see if this is a key entry, and retrieve the key password.
    //PasswordNotFoundException will be thrown if this is not a key.
    char[] keyPassword = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

    //access the keystore
    KeyStore ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, false);

    if (!ks.containsAlias(ksi.getRealAlias())) {
      ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, true); //attemp to refresh
    }

    //access the password to open the actual key
    Key privateKey = ks.getKey(ksi.getRealAlias(), keyPassword);

    return privateKey;
  }

  private Certificate getCertFromKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal)
    throws Exception {
    //access the keystore
    KeyStore ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, false);

    if (!ks.containsAlias(ksi.getRealAlias())) {
       ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, true); //attemp to refresh
    }
    return ks.getCertificate(ksi.getRealAlias());
  }

  private Entry getEntryFromKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal)
    throws Exception {
    //check to see if this is a key entry, and retrieve the key password.
    //PasswordNotFoundException will be thrown if this is not a key.
    char[] keyPassword = null;
    try {
      keyPassword = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);
    } catch (PasswordNotFoundException e) {
      //not a key
      keyPassword = null;
    } catch (KeyServiceException e) {
      //not a key
      keyPassword = null;
    }

    //access the keystore
    KeyStore ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, false);
    if (!ks.containsAlias(ksi.getRealAlias())) {
      ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, true); //attemp to refresh
    }

    //access the password to open the actual key
    Entry entry = ks.getEntry(ksi.getRealAlias(), new KeyStore.PasswordProtection(keyPassword));

    return entry;
  }

  private Certificate[] getCertsFromKeyStore(KeyStoreIndex ksi, IPasswordOperationsLocal pwdOpsLocal)
    throws Exception {
    //access the keystore
    KeyStore ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, false);

    if (!ks.containsAlias(ksi.getRealAlias())) {
      ks = keystoreHolder.getKeyStore(ksi, pwdOpsLocal, true); //attemp to refresh
    }
    return ks.getCertificateChain(ksi.getRealAlias());
  }

  /**
   * This method cache the messaging client using the properties as a key.
   * If the cache is full, the least recently used (LRU) messaging client
   * is removed from cache.
   *
   * @param props Messaging client properties.
   * @return MessagingClient
   */
  private MessagingClient getMessagingClientFromCache(Properties props) {

    MessagingClient mc = (MessagingClient) messagingClientCache.get(props);
    if (mc == null) {
      mc = new MessagingClient(props);
      messagingClientCache.put(props, mc);
      logDebug("Created MessagingClient" + mc.hashCode());
    } else {
      logDebug("Re-use MessagingClient" + mc.hashCode());
    }
    return mc;
  }

    /**
     * This method cache the pki client using the properties as a key.
     * If the cache is full, the least recently used (LRU) messaging client
     * is removed from cache.
     *
     * @param props PKI client properties.
     * @return PkiClient
     */
    private PkiClient getPkiClientFromCache(Properties props) {
        PkiClient pkiClient = (PkiClient) pkiClientCache.get(props);
        if (pkiClient == null) {
            pkiClient = new PkiClient(props);
            pkiClientCache.put(props, pkiClient);
            logDebug("Created PkiClient" + pkiClient.hashCode());
        } else {
            logDebug("Re-use PkiClient" + pkiClient.hashCode());
        }
        return pkiClient;
    }

  private class PrivKeyCallbackHandler implements CallbackHandler {
    private String password;
    public PrivKeyCallbackHandler(String pwd) {
      password = pwd;
    }

    public void handle(Callback[] callbacks)
      throws UnsupportedCallbackException {
      for (int i = 0; i < callbacks.length; i++) {
        if (callbacks[i] instanceof WSPasswordCallback pc) {

          /*
           * here call a function/method to lookup the password for
           * the given identifier (e.g. a user name or keystore alias)
           * e.g.: pc.setPassword(passStore.getPassword(pc.getIdentfifier))
           * for Testing we supply a fixed name here.
           */
          pc.setPassword(password);
        } else {
          throw new UnsupportedCallbackException(callbacks[i], "Unrecognized Callback");
        }
      }
    }
  }


  /**
   * This keeps one instance across the JVM.
   */
  private static class LRUMessagingClientCache extends LimitedSizeCache {
    private static LRUMessagingClientCache instance = new LRUMessagingClientCache(20);

    private LRUMessagingClientCache(int maxEntries) {
      super(maxEntries, 1.0f, true);
    }

    private static LRUMessagingClientCache getInstance(int maxEntries) {
      if (instance.getMaxCachedEntries() != maxEntries) {
        instance.setMaxCachedEntries(maxEntries);
      }
      return instance;
    }
  }


  /**
   * This keeps one instance across the JVM.
   */
  private static class LRUPkiClientCache extends LimitedSizeCache {
    private static LRUPkiClientCache instance = new LRUPkiClientCache(20);

    private LRUPkiClientCache(int maxEntries) {
      super(maxEntries, 1.0f, true);
    }

    private static LRUPkiClientCache getInstance(int maxEntries) {
      if (instance.getMaxCachedEntries() != maxEntries) {
        instance.setMaxCachedEntries(maxEntries);
      }
      return instance;
    }
  }

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/keyservice/keyservice_app.properties";
}
