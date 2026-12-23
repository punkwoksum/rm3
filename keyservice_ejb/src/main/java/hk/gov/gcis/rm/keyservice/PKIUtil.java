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
package hk.gov.gcis.rm.keyservice;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;

import hk.gov.gcis.rm.keyservice.appserver.AppPropertyNames;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.PKIUtilEJB;
import hk.gov.gcis.rm.common.javaee.LogBase;
import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.common.utils.CommonPropertyNames;
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.SimpleXPathUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPKIUtil;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations;

import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

import hk.gov.gcis.rm.keyservice.appserver.jwt.SerializeMode;
import hk.gov.gcis.rm.keyservice.exception.CertificateNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.vo.EncryptionPartVO;
import hk.gov.gcis.rm.keyservice.vo.XMLSignatureDocumentVO;
import hk.gov.gcis.ss.common.types.IWssPropertyNames;
import hk.gov.gcis.ss.common.utils.WssUtils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

import jakarta.annotation.security.RolesAllowed;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.naming.InitialContext;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;

import javax.xml.transform.dom.DOMSource;
import javax.xml.xpath.XPathExpressionException;

import org.apache.wss4j.common.ext.WSSecurityException;
import org.apache.xml.security.signature.XMLSignature;
import org.apache.xml.security.utils.Constants;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * This class contains PKI related methods.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.43  2014/09/12 04:10:42  kai
 * <br/>Exclude Axis2 from EAR due to classloading problem of JBoss.
 * <br/>
 * <br/>Revision 1.42  2014/09/02 06:44:52  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.41  2014/08/25 07:01:56  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.40  2014/08/25 04:54:56  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.39  2014/03/20 07:26:26  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.38  2014/03/13 09:19:08  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.37  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.36  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.35  2006/10/31 09:03:10  gary
 * <br/>Use updated API.
 * <br/>
 * <br/>Revision 1.34  2006/10/27 11:01:30  gary
 * <br/>Remove deprecation.
 * <br/>
 * <br/>Revision 1.33  2006/10/04 07:48:20  gary
 * <br/>Add method.
 * <br/>
 * <br/>Revision 1.32  2006/10/03 09:16:15  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.31  2006/09/05 10:32:55  gary
 * <br/>Add optional actor
 * <br/>
 * <br/>Revision 1.30  2006/07/12 04:09:56  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.29  2006/07/11 14:13:10  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.28  2006/07/06 03:00:33  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.27  2006/06/29 04:04:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.26  2006/06/28 13:17:09  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.25  2006/06/15 04:21:08  gary
 * <br/>Fix error handling.
 * <br/>
 * <br/>Revision 1.24  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.23  2006/05/16 10:17:40  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class PKIUtil extends LogBase {

  /**
   * Default properties file.
   */
  public static final String DEFAULT_PROPERTIES_FILE = "/config/keyservice/keyservice_app.properties";

  /**
   * Default XML signature namespace prefix.
   */
  public static final String DEFAULT_XML_SIGNATURE_NS_PREFIX = PKIUtilEJB.DEFAULT_XML_SIGNATURE_NS_PREFIX;

  /**
   * Default encoding.
   */
  public static final String DEFAULT_ENCODING = "UTF-8";

  /**
   * Default SCOPES password usage.
   */
  public static final String DEFAULT_PASSWORD_USAGE_SCOPES = "scopes";

  private static byte[] DEFAULT_SALT = { (byte) 0x3e, (byte) 0xb7, (byte) 0x81, (byte) 0xba, (byte) 0x4a, (byte) 0x69, (byte) 0xd0, (byte) 0x33};
  private static int DEFAULT_ITERATIONS = 20;

  private IPKIUtil remotePKIUtil = null;

  private Properties runtimeProperties = null;

  private String DEFAULT_HASH_ALGORITHM = null;
  private String DEFAULT_PASSWORD_BASED_ENCRYPT_KEYFAC_ALGORITHM = null;
  private String DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM = null;
  
  private boolean pbeUseIV = true;
  
  private final int IV_LENGTH = 16;
  private final int GCM_IV_LENGTH = 12;

  static {
    org.apache.xml.security.Init.init();
  }

  /**
   * Constructor.
   * This reads the property file with prefix in System property "hk.gov.gcis.rm.common.PROPERTIES_FILEPATH",
   * and a suffix /config/keyservice/keyservice_app.properties.
   * ie. -Dhk.gov.gcis.rm.common.PROPERTIES_FILEPATH=<config directory prefix> must be present
   * and <config directory prefix>/config/keyservice/keyservice_app.properties file must exist.
   *
   * @deprecated Replaced by PKIUtil(Properties), where properties is common_rm_web.properties or common_rm_app.properties
   * @throws IOException
   */
  public PKIUtil()
    throws IOException {
    this(null);
  }

  /**
   * Constructor.
   * @param runtimeProperties Reads keys: DEFAULT_SIGNATURE_ALGORITHM, DEFAULT_PASSWORD_BASED_ENCRYPT_ALGORITHM, DEFAULT_HASH_ALGORITHM
   * @throws IOException
   */
  public PKIUtil(Properties runtimeProperties)
    throws IOException {
    if (runtimeProperties == null) {
      //read properties file
      String prefix = new CommonPropertyNames().PROPERTIES_FILEPATH;
      try {
        Properties props = PropertiesUtils.loadPropertiesFile(prefix + DEFAULT_PROPERTIES_FILE);
        this.runtimeProperties = props;
      } catch (IOException e) {
        logError("IOException loading properties file:" + prefix + DEFAULT_PROPERTIES_FILE, e);
        throw e;
      }
    } else {
      this.runtimeProperties = new Properties();
      this.runtimeProperties.putAll(runtimeProperties);
    }

    InitialContext context = null;
    try {
      context = new InitialContext(this.runtimeProperties);
      String PKIUtilJNDIName = this.runtimeProperties.getProperty(AppPropertyNames.PROPERTY_NAME_PKI_UTIL_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PKIUtil!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPKIUtil");
      remotePKIUtil = (IPKIUtil) context.lookup(PKIUtilJNDIName);
      context.close(); context = null;
      this.DEFAULT_HASH_ALGORITHM = remotePKIUtil.getDefaultHashAlgorithm();
      this.DEFAULT_PASSWORD_BASED_ENCRYPT_KEYFAC_ALGORITHM = remotePKIUtil.getDefaultPasswordBasedEncryptAlgorithm();
      String defaultPasswordBasedEncryptKeyFacSalt = remotePKIUtil.getDefaultPasswordBasedEncryptSalt();
      if(defaultPasswordBasedEncryptKeyFacSalt!=null) {
    	  DEFAULT_SALT = BASE64Coder.decode(defaultPasswordBasedEncryptKeyFacSalt.getBytes(PKIUtil.DEFAULT_ENCODING));
      }
      String defaultPasswordBasedEncryptIterations = remotePKIUtil.getDefaultPasswordBasedEncryptIterations();
      if(defaultPasswordBasedEncryptIterations!=null) {
    	  DEFAULT_ITERATIONS = Integer.parseInt(defaultPasswordBasedEncryptIterations);
      }
      this.DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM = remotePKIUtil.getDefaultPasswordBasedEncryptCipherAlgorithm();
      if (this.DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM == null) {
    	  pbeUseIV = false;//DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM is null in older KMU versions that don't support IV
    	  this.DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM = this.DEFAULT_PASSWORD_BASED_ENCRYPT_KEYFAC_ALGORITHM;
      }
    } catch (Exception e) {
      throw new IOException("init: Exception", e);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  /**
   * Sign a message using friendly alias as key identifier, using default signature algorithm.
   * @param friendlyAlias Friendly alias
   * @param message Message to sign
   * @return signature bytes
   * @throws KeyServiceException
   */
  public byte[] sign(String friendlyAlias, String message)
    throws KeyServiceException {
    return sign(friendlyAlias, message, null);
  }

  /**
   * Sign a message using friendly alias as key identifier, given signature algorithm.
   * @param friendlyAlias Friendly alias
   * @param message Message to sign
   * @param signatureAlgorithm SHA256WithRSA,...  Will use default signature algorithm if null.
   * @return signature bytes
   * @throws KeyServiceException
   */
  public byte[] sign(String friendlyAlias, String message, String signatureAlgorithm)
    throws KeyServiceException {
    if (friendlyAlias == null || friendlyAlias.length() == 0) {
      throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias given.");
    }
    if (message == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_MESSAGE_NOT_GIVEN, "Message not given.");
    }

    try {
      return remotePKIUtil.sign(friendlyAlias, message, signatureAlgorithm);
    } catch (Exception e) {
      logError("sign: Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Sign a XML document given friendly alias.
   * @param friendlyAlias Friendly alias
   * @param xmlMessage XML document to sign
   * @return signed xml document
   * @throws KeyServiceException
   */
  public Document signXML(String friendlyAlias, Document xmlMessage)
    throws KeyServiceException {
    return signXML(friendlyAlias, xmlMessage, null, null, null, null);
  }

  /**
   * Sign a XML document.
   * @param friendlyAlias Friendly alias
   * @param xmlMessage XML document to sign
   * @param signatureNSPrefix Prefix for xml signature name space.  Usually ds
   * @param xPathMsgToSign This is the xpath evaluated to a node for which the XML should be signed
   * @param signatureID A signature identifier string.  Typically to show whoever is the signer of this document.
   * @param xPathSignatureDestination This is the xpath for where the signature should be placed.
   * @return signed xml document
   * @throws KeyServiceException
   */
  public org.w3c.dom.Document signXML(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
    throws KeyServiceException {

    if (friendlyAlias == null || "".equals(friendlyAlias)) {
      throw new KeyServiceException("friendly alias not specified");
    }
    if (xmlMessage == null) {
      throw new KeyServiceException("xml message not specified");
    }

    XMLSignatureDocumentVO docVO = signXMLWithCanonicalizedDataOutput(friendlyAlias, xmlMessage, signatureNSPrefix, xPathMsgToSign,
      signatureID, xPathSignatureDestination);
    return docVO.getXmlDocument();
  }

  /**
   * Sign an XML document, returning the signature document value object such that
   * the data can be given to client side for re-generation.
   *
   * @param friendlyAlias Friendly alias.
   * @param xmlMessage  XML document to sign.
   * @param signatureNSPrefix Prefix for xml signature name space.  Usually ds
   * @param xPathMsgToSign This is the xpath evaluated to a node for which the XML should be signed
   * @param signatureID A signature identifier string.  Typically to show whoever is the signer of this document.
   * @param xPathSignatureDestination This is the xpath for where the signature should be placed.
   * @return Value object containing data which client side should replace and regenerate the signature
   * @throws KeyServiceException
   */
  public XMLSignatureDocumentVO signXMLWithCanonicalizedDataOutput(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
    throws KeyServiceException {

    try {
      XMLSignatureDocumentVO docVO = remotePKIUtil.signXMLWithCanonicalizedDataOutput(friendlyAlias, xmlMessage, signatureNSPrefix,
        xPathMsgToSign, signatureID, xPathSignatureDestination);
      return docVO;
    } catch (Exception e) {
      logError("signXMLWithCanonicalizedDataOutput Exception", e);
      throw new KeyServiceException("Exception", e);
    }
  }
  
  /**
	 * Use JOSE JWS to sign a message using friendly alias as key identifier.
	 * @deprecated Replaced by signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType) for method name alignment
	 * @param friendlyAlias Friendly alias
	 * @param contentToBeSigned content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	public Map<String,Object> signUsingJasonWebSignature(String friendlyAlias, byte[] contentToBeSigned, String contentType) throws KeyServiceException {
		if (friendlyAlias == null || friendlyAlias.length() == 0) {
			throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias given.");
		}
		if (contentToBeSigned == null) {
			throw new KeyServiceException(ErrorCodes.ERROR_MESSAGE_NOT_GIVEN, "Message not given.");
		}

		try {
			return remotePKIUtil.signUsingJasonWebSignature(friendlyAlias, contentToBeSigned, contentType);
		} catch (Exception e) {
			logError("sign: Exception", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
		}
	}

	/**
	 * Use JWS to sign a message using friendly alias as key identifier.
	 * @param friendlyAlias Friendly alias
	 * @param contentToBeSigned content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	public Map<String,Object> signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType) throws KeyServiceException {
		return signWithJWS(friendlyAlias, contentToBeSigned, contentType, SerializeMode.LEGACY_JJWT_0_11_5);
	}

    /**
     * Use JWS to sign a message using friendly alias as key identifier.
     * @param friendlyAlias Friendly alias
     * @param contentToBeSigned content to be signed
     * @param contentType content type
     * @param mode serialize mode to manipulate the content of JWT
     * @return map containing signed content and cert info
     * @throws KeyServiceException
     */
    public Map<String,Object> signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType, SerializeMode mode) throws KeyServiceException {
        if (friendlyAlias == null || friendlyAlias.length() == 0) {
            throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias given.");
        }
        if (contentToBeSigned == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_MESSAGE_NOT_GIVEN, "contentToBeSigned not given.");
        }

        try {
            return remotePKIUtil.signWithJWS(friendlyAlias, contentToBeSigned, contentType, mode);
        } catch (Exception e) {
            logError("sign: Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
        }
    }
	
	/**
	 * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
	 * @param friendlyAlias Friendly alias
	 * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
	 * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
	 * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
	 * @throws KeyServiceException
	 */
	public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
			Map<String, Object> contentMap) throws KeyServiceException{
		return signWithJWS(friendlyAlias, headerMap, contentMap, null);
	}
	

	/**
	 * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
	 * @param friendlyAlias Friendly alias
	 * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
	 * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
	 * @param kidRadix Radix to use for representing the cert's serial number in the to-be-added "kid" headerMap entry. E.g. a value of 16 will use hex representation. If not present, no "kid" headerMap entry will be added.
	 * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
	 * @throws KeyServiceException
	 */
	public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
			Map<String, Object> contentMap, Integer kidRadix) throws KeyServiceException{
        return signWithJWS(friendlyAlias, headerMap, contentMap, null, SerializeMode.LEGACY_JJWT_0_11_5);
	}
    
    /**
     * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
     * @param friendlyAlias Friendly alias
     * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
     * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
     * @param kidRadix Radix to use for representing the cert's serial number in the to-be-added "kid" headerMap entry. E.g. a value of 16 will use hex representation. If not present, no "kid" headerMap entry will be added.
     * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
     * @throws KeyServiceException
     */
    public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
                                           Map<String, Object> contentMap, Integer kidRadix, SerializeMode mode) throws KeyServiceException{
        if (friendlyAlias == null || friendlyAlias.length() == 0) {
            throw new KeyServiceException(ErrorCodes.ERROR_NO_FRIENDLY_ALIAS, "No friendly alias given.");
        }
        if (contentMap == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_MESSAGE_NOT_GIVEN, "contentMap not given.");
        }

        try {
            return remotePKIUtil.signWithJWS(friendlyAlias, headerMap, contentMap, kidRadix, mode);
        } catch (Exception e) {
            logError("sign: Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
        }
    }
			
	/**
	 * Verify a JWS with detached content.
	 * @param friendlyAlias Friendly alias
	 * @param jwsWithoutPayload JWS without payload, i.e. "&lt;header&gt;..&lt;signature&gt;"
	 * @param jwsPayload JWS payload in JSON format
	 * @param kidRadix Radix that represents the cert's serial number in the "kid" header entry. E.g. a value of 16 means the kid value uses hex representation. If kidRadix is present, this method will convert the kid value to a serial number and verify whether the kid value matches the serial number of the friendlyAlias cert. If kidRadix is not present, the "kid" header entry will be ignored.
	 * @return boolean whether the verification was successful
	 * @throws KeyServiceException
	 */
	public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix) throws KeyServiceException{
		try {
			return remotePKIUtil.verifyDetachedJWS(friendlyAlias, jwsWithoutPayload, jwsPayload, kidRadix);
		} catch (Exception e) {
			logError("verifyDetachedJWS: Exception", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
		}
	}
    
    /**
     * Verify a JWS with detached content.
     * @param friendlyAlias Friendly alias
     * @param jwsWithoutPayload JWS without payload, i.e. "&lt;header&gt;..&lt;signature&gt;"
     * @param jwsPayload JWS payload in JSON format
     * @param kidRadix Radix that represents the cert's serial number in the "kid" header entry. E.g. a value of 16 means the kid value uses hex representation. If kidRadix is present, this method will convert the kid value to a serial number and verify whether the kid value matches the serial number of the friendlyAlias cert. If kidRadix is not present, the "kid" header entry will be ignored.
     * @param critHeader if 'crit' header exists in the incoming JWS, then critical headers are essential for resolving JWS
     * @return boolean whether the verification was successful
     * @throws KeyServiceException
     */
    public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix, List<String> critHeader) throws KeyServiceException{
        try {
            return remotePKIUtil.verifyDetachedJWS(friendlyAlias, jwsWithoutPayload, jwsPayload, kidRadix, critHeader);
        } catch (Exception e) {
            logError("verifyDetachedJWS: Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
        }
    }

	/**
	 * Verify a JWS.
	 * @param jws The JWS to be verified
	 * @param signatureID   A string to identify which signature ID is to be verified.
	 *                      Multiple signatures can exist in a single XML document, the signatureID
	 *                      identifies which signature block is to be verified.
	 *                      If null value is given, all signatures within the XML will be verified.
	 *
	 * @param verifyTrustedCertificate If true, the certificate(s) associated with the signatureID
	 *                                 will be looked up in the Key Management Utility.
	 *                                 The function will return true if such certificate/key entry is
	 *                                 available in Key Management Utility.  Otherwise, CertificateNotFoundException
	 *                                 will be thrown.<br/>
	 *                                 Default is false/ null -- This means only the integrity of the XML
	 *                                 will be checked.
	 *
	 * @return true if signature is ok, false otherwise.
	 *
	 * @throws KeyServiceException exception in operation.
	 * @throws CertificateNotFoundException if the certificate(s) in the XML is not available in Key Management Utility
	 *                                      and the verifyTrustedCertificate flag is set to true.
	 */
	public boolean verifySignatureJWS(String jws, String signatureID, Boolean verifyTrustedCertificate)
			throws KeyServiceException {
		try {
			return remotePKIUtil.verifySignatureJWS(jws, signatureID, verifyTrustedCertificate);
		} catch (Exception e) {
			logError("verifySignatureJWS: Exception", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
		}
	}
	
  /**
   * Helper method to add a x509 cert header.
   *
   * @param soapMsg SOAP message.
   * @param friendlyAlias A friendly alias in the database to be used for adding cert header
   * @param propertiesMap Expected to have at least the following properties in the map:
   * (IWssPropertyNames.WSU_EXPIRY_FLAG_PROPERTY, new Boolean(timestamp))
   * (IWssPropertyNames.WSU_EXPIRY_PERIOD_PROPERTY, new Integer(duration))
   * (IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY, actor)
   * @return SOAPMessage with user-name password header.
   * @throws Exception
   */
  public SOAPMessage addWssX509CertHeader(SOAPMessage soapMsg, String friendlyAlias, Properties propertiesMap)
    throws Exception {
    Document doc = XmlUtils.soapMessageToDocument(soapMsg);
    Document added = remotePKIUtil.addWssX509CertHeader(doc, friendlyAlias, propertiesMap);
    soapMsg.getSOAPPart().setContent(new DOMSource(added));
    return soapMsg;
  }

  /**
   * Helper method to retrieve the password for wss user pass.
   *
   * @param soapMsg SOAP message.
   * @param inMap Expected to have at least the following properties in the map:
   * (IWssPropertyNames.WSS_USERNAME_PROPERTY, username)
   * (IWssPropertyNames.WSS_PASSWORD_TYPE_PROPERTY, passwordType) where passwordType = { "PasswordText" | "PasswordDigest" }
   * (IWssPropertyNames.WSU_EXPIRY_FLAG_PROPERTY, new Boolean(timestamp))
   * (IWssPropertyNames.WSU_EXPIRY_PERIOD_PROPERTY, new Integer(duration))
   * (IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY, actor)
   * @param userID The user id to look for in the database.
   * @return SOAPMessage with user-name password header.
   * @throws Exception
   */
  public SOAPMessage addWssUserPassHeader(SOAPMessage soapMsg, Map inMap, String userID)
    throws Exception {
    InitialContext context = null;
    try {
      context = new InitialContext(this.runtimeProperties);
      String pwdOpsJNDIName = this.runtimeProperties.getProperty(AppPropertyNames.PROPERTY_NAME_PASSWORD_OPERATIONS_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordOperations");
      IPasswordOperations remotePwdOps = (IPasswordOperations) context.lookup(pwdOpsJNDIName);
      context.close(); context = null;
      Map copyOfMap = new HashMap(inMap);
      char[] userPass = remotePwdOps.retrieve(userID, DEFAULT_PASSWORD_USAGE_SCOPES);
      copyOfMap.put(IWssPropertyNames.WSS_PASSWORD_PROPERTY, new String(userPass));
      return WssUtils.addWssUserPassHeader(soapMsg, inMap);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  /**
   * This method signs a SOAP message with WSS X509 cert header.
   * @deprecated Replaced by session.ejb.appserver.hk.gov.gcis.rm.keyservice.IKeyOperations#getMessagingClientWithFriendlyAlias(java.lang.String,java.util.Properties)
   * @param soapMsg SOAP message.
   * @param friendlyAlias Friendly alias.
   * @param timestamp True if timestamp is required.  False otherwise.
   * @param duration Time-out duration.
   * @param actor SOAP actor.
   * @return signed message
   * @throws Exception
   */
  public SOAPMessage signSOAPMessageWithWssX509(SOAPMessage soapMsg, String friendlyAlias, Boolean timestamp, Integer duration, String actor)
    throws Exception {
    Document doc = remotePKIUtil.signSOAPMessageWithWssX509(XmlUtils.soapMessageToDocument(soapMsg), friendlyAlias, timestamp,
      duration, actor);
    soapMsg.getSOAPPart().setContent(new DOMSource(doc));
    return soapMsg;
  }

  /**
   * Verifies a wss soap message.  (Must be x509 issuer name+serial or binary security token)
   * @param soapMsg SOAP message.
   * @param actor SOAP actor.
   * @throws Exception If there is an error.
   */
  public void verifySOAPMessageWithWssX509(SOAPMessage soapMsg, String actor)
    throws WSSecurityException, Exception {
	  remotePKIUtil.verifySOAPMessageWithWssX509(XmlUtils.soapMessageToDocument(soapMsg), actor);
  }

  /**
   * Verifies a wss soap message.  (Must be x509 issuer name+serial or binary security token)
   * @param soapMsg SOAP message.
   * @param actor SOAP actor.
   * @throws WSSecurityException If it does not verify.
   * @throws Exception If there is an error.
   */
  public void verifySOAPMessageWithWssX509(Document soapMsg, String actor)
    throws WSSecurityException, Exception {
    remotePKIUtil.verifySOAPMessageWithWssX509(soapMsg, actor);
  }

  /**
   * Uses SSL client authentication to send a soap message.
   * This method is INCOMPATIBLE with addWssX509CertHeader.
   * Either this or the addWssX509CertHeader can be used, not both.
   * @deprecated Replaced by session.ejb.appserver.hk.gov.gcis.rm.keyservice.IKeyOperations#getMessagingClientWithFriendlyAlias(java.lang.String,java.util.Properties)
   * @param requestMsg SOAP message.
   * @param endpoint URL endpoint.
   * @param timeout Time-out duration.
   * @param prop Properties.
   * @param friendlyAlias Friendly alias.
   * @return XML Document.
   * @throws SOAPException
   * @throws KeyServiceException
   */
  public Document sendMessageWithSSLClientX509Cert(Document requestMsg, String endpoint, Integer timeout, Properties prop, String friendlyAlias)
    throws SOAPException, KeyServiceException {
    try {
      return remotePKIUtil.sendMessageWithSSLClientX509Cert(requestMsg, endpoint, timeout, prop, friendlyAlias);
    } catch (Exception e) {
      throw new KeyServiceException("Exception", e);
    }
  }

  /**
   * Encrypts a SOAP message with X509 certificate.
   *
   * @param soapMsg SOAP message.
   * @param friendlyAlias Friendly alias.
   * @param encryptionParts EncryptionPartVO array of parts to be encrypted.
   * @return Encrypted SOAP message.
   * @throws Exception
   */
  public SOAPMessage encryptSOAPMessageWithWssX509(SOAPMessage soapMsg, String friendlyAlias, EncryptionPartVO[] encryptionParts)
    throws Exception {
    return encryptSOAPMessageWithWssX509(soapMsg, friendlyAlias, encryptionParts, null);
  }

  /**
   * Encrypts a SOAP message with X509 certificate.
   *
   * @param soapMsg SOAP message.
   * @param friendlyAlias Friendly alias.
   * @param encryptionParts EncryptionPartVO array of parts to be encrypted.
   * @param actor SOAP actor.
   * @return Encrypted SOAP message.
   * @throws Exception
   */
  public SOAPMessage encryptSOAPMessageWithWssX509(SOAPMessage soapMsg, String friendlyAlias, EncryptionPartVO[] encryptionParts, String actor)
    throws Exception {
    Document resultDoc = remotePKIUtil.encryptSOAPMessageWithWssX509(XmlUtils.soapMessageToDocument(soapMsg), friendlyAlias,
      encryptionParts, actor);
    soapMsg.getSOAPPart().setContent(new DOMSource(resultDoc));
    return soapMsg;
  }

  /**
   * Decrypts a SOAP message encrypted with WSS X509 certificate.
   *
   * @param soapXMLDocument SOAP XML document.
   * @param actor SOAP actor.
   * @return Decrypted XML Document.
   * @throws KeyServiceException
   */
  public Document decryptSOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException {
    try {
      return remotePKIUtil.decryptSOAPMessageWithWssX509(soapXMLDocument, actor);
    } catch (Exception e) {
      logError("decryptSOAPMessageWithWssX509: Exception", e);
      throw new KeyServiceException("Exception", e);
    }
  }

  /**
   * Automatically process all WSS security headers.
   * @param soapXMLDocument SOAP XML document.
   * @return Processed XML Document.
   * @throws KeyServiceException
   */
  public Document processWssSecurityHeaders(Document soapXMLDocument)
    throws KeyServiceException {
    try {
      return remotePKIUtil.processWssSecurityHeaders(soapXMLDocument);
    } catch (Exception e) {
      logError("processWssSecurityHeaders: Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Output the XML document into the given output stream.
   * @param doc org.w3c.dom.Document Input document.
   * @param os java.io.OutputStream Output stream.
   */
  public void outputDocument(Document doc, OutputStream os) {
    XMLUtils.outputDOMc14nWithComments(doc, os);
  }

  /**
   * Re-attache the signature pieces into the XML document.
   * It will not perform signature verification after reattach.
   *
   * @param xmlMessage DOM XML document with signature
   * @param signatureID The signature ID identifying the signature block for which this operation should apply to.
   * @param clientSignature BASE64 encoded client signature value of the SignedInfo block
   * @param clientCertificate BASE64 encoded client certificate (public)
   * @param timestamp String of the timestamp at which the client signed the xml.  Format: yyyy/mm/dd hh24:mi
   * @param timestampDigestValue BASE64 string of the sha( timestamp )
   * @return The changed XML document
   * @throws KeyServiceException exception in operation.
   */
  public Document reattachSignature(Document xmlMessage, String signatureID, String clientSignature, String clientCertificate, String timestamp, String timestampDigestValue)
    throws KeyServiceException {
    return reattachSignature(xmlMessage, signatureID, clientSignature, clientCertificate, timestamp, timestampDigestValue, false, XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA256);
  }
  
  /**
   * Re-attache the signature pieces into the XML document.
   * It will not perform signature verification after reattach.
   *
   * @param xmlMessage DOM XML document with signature
   * @param signatureID The signature ID identifying the signature block for which this operation should apply to.
   * @param clientSignature BASE64 encoded client signature value of the SignedInfo block
   * @param clientCertificate BASE64 encoded client certificate (public)
   * @param timestamp String of the timestamp at which the client signed the xml.  Format: yyyy/mm/dd hh24:mi
   * @param timestampDigestValue BASE64 string of the sha( timestamp )
   * @param rsaSignatureMethod RSA signature method
   * @return The changed XML document
   * @throws KeyServiceException exception in operation.
   */
  public Document reattachSignature(Document xmlMessage, String signatureID, String clientSignature, String clientCertificate, String timestamp, String timestampDigestValue, String rsaSignatureMethod)
    throws KeyServiceException {
    return reattachSignature(xmlMessage, signatureID, clientSignature, clientCertificate, timestamp, timestampDigestValue, false, rsaSignatureMethod);
  }

  /**
   * Re-attache the signature pieces into the XML document.
   *
   * @param xmlMessage DOM XML document with signature
   * @param signatureID The signature ID identifying the signature block for this operation.
   * @param clientSignature BASE64 encoded client signature value of the SignedInfo block
   * @param clientCertificate BASE64 encoded client certificate (public)
   * @param timestamp String of the timestamp at which the client signed the xml.  Format: yyyy/mm/dd hh24:mi
   * @param timestampDigestValue BASE64 string of the sha( timestamp )
   * @param verifyAfterReattach Performs xml signature verification after reattach
   * @return The changed XML document
   * @throws KeyServiceException exception in operation.
   */
  public Document reattachSignature(Document xmlMessage, String signatureID, String clientSignature, String clientCertificate, String timestamp, String timestampDigestValue, boolean verifyAfterReattach, String rsaSignatureMethod)
    throws KeyServiceException {
    if (xmlMessage == null || clientSignature == null || clientCertificate == null || signatureID == null || timestamp == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ALL parameters must be specified and not null.");
    }

    //First find the correct signature block
    Element sigElement = findSigBlockWithSignatureID(xmlMessage, signatureID);

    if (sigElement == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No xml signature block had been found for id:" + signatureID);
    }

    //Find the <SignatureValue> block, replace the contents
    NodeList sigValNodeList = sigElement.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATUREVALUE);
    if (sigValNodeList.getLength() != 1) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, Constants._TAG_SIGNATUREVALUE + " tag cannot be found.");
    }
    Element signatureValue = (Element) sigValNodeList.item(0);
    //Pretty print the clientSignature
    if (clientSignature.indexOf("\n") == -1) {
      StringBuffer tempSB = new StringBuffer();
      tempSB.append("\n");
      for (int i = 0; i < clientSignature.length(); i += 78) {
        tempSB.append(clientSignature.substring(i, Math.min(i + 78, clientSignature.length())));
        tempSB.append("\n");
      }
      clientSignature = tempSB.toString();
    }
    signatureValue.getFirstChild().setNodeValue(clientSignature);

    //Find the <X509Certificate> block, replace the contents
    NodeList x509NodeList = sigElement.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_X509CERTIFICATE);
    if (x509NodeList.getLength() == 0) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, Constants._TAG_X509CERTIFICATE + " tag cannot be found.");
    }
    Element x509Cert = (Element) x509NodeList.item(0);
    //Pretty print clientCertificate
    if (clientCertificate.indexOf("\n") == -1) {
      StringBuffer tempSB = new StringBuffer();
      tempSB.append("\n");
      for (int i = 0; i < clientCertificate.length(); i += 78) {
        tempSB.append(clientCertificate.substring(i, Math.min(i + 78, clientCertificate.length())));
        tempSB.append("\n");
      }
      clientCertificate = tempSB.toString();
    }
    x509Cert.getFirstChild().setNodeValue(clientCertificate);

    //Read and parse the certificate to find out the algorithm.
    byte[] clientCertBytes = base64Decode(clientCertificate);
    CertificateFactory cf;
    try {
      cf = CertificateFactory.getInstance("X.509");
      Certificate clientCert = cf.generateCertificate(new ByteArrayInputStream(clientCertBytes));

      //Find the signature method tag
      String clientCertAlgo = clientCert.getPublicKey().getAlgorithm();
      String signatureMethod = null;
      if ("RSA".equals(clientCertAlgo.toUpperCase())) {
        signatureMethod = rsaSignatureMethod;
      } else if ("DSA".equals(clientCertAlgo.toUpperCase())) {
        signatureMethod = XMLSignature.ALGO_ID_SIGNATURE_DSA;
      }
      NodeList sigMethodList = sigElement.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATUREMETHOD);
      if (sigMethodList.getLength() != 1) {
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, Constants._TAG_SIGNATUREMETHOD + " tag cannot be found.");
      }
      //Replace the signature method algorithm (because it depends on the private key of client, RSA or DSA)
      Element sigMethod = (Element) sigMethodList.item(0);
      sigMethod.setAttribute(Constants._ATT_ALGORITHM, signatureMethod);
    } catch (CertificateException e) {
      logError("reattachSignature: CertificateException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "CertificateException", e);
    }

    //Find the <SignatureProperty> block, with ID = "timestamp_" + signatureID, replace the timestamp
    NodeList sigPropNodeList = sigElement.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATUREPROPERTY);
    if (sigPropNodeList.getLength() == 0) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, Constants._TAG_SIGNATUREPROPERTY + " tag cannot be found.");
    }
    boolean foundTimestamp = false;
    for (int i = 0; i < sigPropNodeList.getLength(); i++) {
      //Locate the timestamp signature property
      Element sigProp = (Element) sigPropNodeList.item(i);
      if ( ( PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX + signatureID ).equals(sigProp.getAttribute(Constants._ATT_ID))) {
        foundTimestamp = true;
        sigProp.getFirstChild().setNodeValue(timestamp);
      }
    }

    //Get the signature namespace prefix
    String sigPrefix = sigElement.getPrefix();
    if (sigPrefix == null) {
      sigPrefix = "";
    } else {
      sigPrefix += ":";
    }

    //Find the <DigestValue> block, replace the contents
    try {
      //"//ds:SignedInfo/ds:Reference[@Id='ref_timestamp_signatureID']/ds:DigestValue"
      //StringBuilder xpath = new StringBuilder();
      //xpath.append("//").append(sigPrefix).append(Constants._TAG_SIGNEDINFO).append("/").append(sigPrefix).append(Constants._TAG_REFERENCE).append("[@").append(Constants._ATT_ID).append("='").append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_REF_PREFIX).append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX).append(signatureID).append("']/").append(sigPrefix).append(
      //  Constants._TAG_DIGESTVALUE);

      // //*[name()='ds:Reference'][@Id='ref_timestamp_signatureID']/*[name()='ds:DigestValue']
      StringBuilder xpath = new StringBuilder();
      xpath.append("//").append("*[name()='").append(sigPrefix).append(Constants._TAG_REFERENCE).append("']")
           .append("[@").append(Constants._ATT_ID).append("='").append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_REF_PREFIX).append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX).append(signatureID).append("']")
           .append("/") .append("*[name()='").append(sigPrefix).append(Constants._TAG_DIGESTVALUE).append("']");

      Optional<Node> digestValueOpt = SimpleXPathUtils.selectSingleNode(sigElement, xpath.toString());
      if (digestValueOpt.isEmpty()) {
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          Constants._TAG_DIGESTVALUE + " tag cannot be found. xpath:" + xpath.toString());
      }
        digestValueOpt.get().getFirstChild().setNodeValue(timestampDigestValue);
      
    } catch (XPathExpressionException e) {
        logError("XPathExpressionException", e);
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XPathExpressionException", e);
    }

    //try {
    //FileOutputStream fos = new FileOutputStream("/u01/app/rm/reattached.xml");
    //this.outputDocument(xmlMessage, fos);
    //fos.close();
    //} catch (IOException e) {
    //}

    //Verify to make sure everything went fine.
    if (verifyAfterReattach && !verifySignatureXML(xmlMessage)) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error occurred -- signature do not match.");
    }
    return xmlMessage;
  }

  /**
   * Verify a signature.
   * @param cert Certificate
   * @param signature signature bytes
   * @param message message bytes
   * @return true if verifies correctly, false otherwise
   * @throws KeyServiceException
   */
  public boolean verifySignature(Certificate cert, byte[] signature, byte[] message)
    throws KeyServiceException {
    String algorithm = cert.getPublicKey().getAlgorithm();
    try {
      Signature sig = Signature.getInstance(DEFAULT_HASH_ALGORITHM + "with" + algorithm);
      sig.initVerify(cert);
      sig.update(message);
      return sig.verify(signature);
    } catch (NoSuchAlgorithmException e) {
      logError("verifySignature: NoSuchAlgorithmException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
        "Unknown algorithm:" + DEFAULT_HASH_ALGORITHM + "with" + algorithm);
    } catch (InvalidKeyException e) {
      logError("verifySignature: InvalidKeyException", e);
      return false;
    } catch (SignatureException e) {
      logError("verifySignature: SignatureException", e);
      return false;
    }
  }

  /**
   * Verify a signature.
   * @param friendlyAlias Friendly alias which the signature was produced with.
   * @param signature signature bytes
   * @param forDate The date which the signature was produced
   * @return true if verifies correctly, false otherwise
   * @throws KeyServiceException
   */
  public boolean verifySignature(String friendlyAlias, byte[] signature, Date forDate)
    throws KeyServiceException {
    try {
      return remotePKIUtil.verifySignature(friendlyAlias, signature, forDate, null);
    } catch (KeyStoreException e) {
      logError("verifySignature: KeyStoreException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "KeyStoreException", e);
    } catch (NoSuchAlgorithmException e) {
      logError("verifySignature: NoSuchAlgorithmException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "NoSuchAlgorithmException", e);
    } catch (Exception e) {
      logError("verifySignature: Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }
  
	/**
	 * Verify signature cert
	 * 
	 * @param cert for verification
	 * @return whether cert could be verified
	 * @throws KeyServiceException
	 */
	public boolean verifySignatureCert(X509Certificate cert) throws KeyServiceException {
		try {
			return remotePKIUtil.verifySignatureCert(cert);
		} catch (Exception e) {
			logError("verifySignatureCert: Exception", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
		}
	}

  /**
   * This method *only* check the integrity of the XML message against the signature object inside.
   * There is no checking on whether the certificate is trusted or not.
   *
   * @param xmlMessage XML document.
   * @return true if verifies correctly, false otherwise
   * @throws KeyServiceException
   */
  public boolean verifySignatureXML(Document xmlMessage)
    throws KeyServiceException {
    return verifySignatureXML(null, xmlMessage, null, null);
  }

  /**
   * This method checks if the signature in XML is correct and the certificate is
   * trusted, generated by the friendly alias which was valid at the given date.
   *
   * @param friendlyAlias Friendly alias which the signature was generated by.
   * @param xmlMessage XML document
   * @param forDate The date which the signature was generated.
   * @return true if verifies correctly, false otherwise
   * @throws KeyServiceException
   */
  public boolean verifySignatureXML(String friendlyAlias, Document xmlMessage, Date forDate)
    throws KeyServiceException {
    return verifySignatureXML(friendlyAlias, xmlMessage, forDate, null);
  }

  /**
   * This method checks if the signature in XML is correct and the certificate is
   * trusted, generated by the friendly alias which was valid at the given date.
   *
   * @param friendlyAlias The friendly alias which the signature was generated with.
   * @param xmlMessage XML document
   * @param forDate The date which the signature was generated.
   * @param signatureID The signatureID identifying the signature block to be verified.
   * @return true if verifies correctly, false otherwise.
   * @throws KeyServiceException
   */
  public boolean verifySignatureXML(String friendlyAlias, Document xmlMessage, Date forDate, String signatureID)
    throws KeyServiceException {
    try {
      return remotePKIUtil.verifySignatureXML(friendlyAlias, xmlMessage, forDate, signatureID);
    } catch (Exception e) {
      logError("verifySignatureXML: Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Verify the signature in a XML.
   *
   * @param xmlMessage    XML Document containing xml signature.
   *
   * @param signatureID   A string to identify which signature ID is to be verified.
   *                      Multiple signatures can exist in a single XML document, the signatureID
   *                      identifies which signature block is to be verified.
   *                      If null value is given, all signatures within the XML will be verified.
   *
   * @param verifyTrustedCertificate If true, the certificate(s) associated with the signatureID
   *                                 will be looked up in the Key Management Utility.
   *                                 The function will return true if such certificate/key entry is
   *                                 available in Key Management Utility.  Otherwise, CertificateNotFoundException
   *                                 will be thrown.<br/>
   *                                 Default is false/ null -- This means only the integrity of the XML
   *                                 will be checked.
   *
   * @return true if signature is ok, false otherwise.
   *
   * @throws KeyServiceException exception in operation.
   * @throws CertificateNotFoundException if the certificate(s) in the XML is not available in Key Management Utility
   *                                      and the verifyTrustedCertificate flag is set to true.
   */
  public boolean verifySignatureXML(Document xmlMessage, String signatureID, Boolean verifyTrustedCertificate)
    throws KeyServiceException {
    try {
      return remotePKIUtil.verifySignatureXML(xmlMessage, signatureID, verifyTrustedCertificate);
    } catch (Exception e) {
      logError("verifySignatureXML: Exception", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }
  
  /**
   * This method retrieves the timestamp of the signature from the SignatureProperty tag,
   * for the given signatureID.
   *
   * @param xmlMessage XML document.
   * @param signatureID The signature ID identifying the signature block which the timestamp should be retrieved.
   * @return The date the signature was generated.
   * @throws KeyServiceException exception in operation.
   */
  public Date getSignatureDate(Document xmlMessage, String signatureID)
    throws KeyServiceException {
    if (signatureID == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Signature ID must be specified or empty.");
    }
    if (xmlMessage == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XML document is null");
    }

    //Find the signature block with the correct signature id.
    Element sigElement = findSigBlockWithSignatureID(xmlMessage, signatureID);

    if (sigElement == null) {
      //no signature block was found
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No signature found for signatureID:" + signatureID);
    }

    //Get the signature namespace prefix
    String sigPrefix = sigElement.getPrefix();
    if (sigPrefix == null) {
      sigPrefix = "";
    } else {
      sigPrefix += ":";
    }

    //Find the <SignatureProperty> block
    String signatureDate = null;
    try {
      //"//ds:Object/ds:SignatureProperties/ds:SignatureProperty[@Id='timestamp_signatureID']"
      //StringBuffer xpath = new StringBuffer();
      //xpath.append("//").append(sigPrefix).append(Constants._TAG_OBJECT).append("/").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTIES).append("/").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTY).append("[@").append(Constants._ATT_ID).append("='").append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX).append(signatureID).append(
      //  "']");
      
      // //*[name()='ds:SignatureProperty'][@Id='timestamp_signatureID']
      StringBuilder xpath = new StringBuilder();
      xpath.append("//").append("*[name()='").append(sigPrefix).append(Constants._TAG_SIGNATUREPROPERTY).append("']")
           .append("[@").append(Constants._ATT_ID).append("='").append(PKIUtilEJB.DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX).append(signatureID).append("']");

        Optional<Node> signaturePropertyOpt = SimpleXPathUtils.selectSingleNode(sigElement, xpath.toString());
        if (signaturePropertyOpt.isEmpty()) {
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          Constants._TAG_SIGNATUREPROPERTY + " tag cannot be found. xpath:" + xpath.toString());
      }
      signatureDate = signaturePropertyOpt.get().getFirstChild().getNodeValue();
      SimpleDateFormat sdf = new SimpleDateFormat(DatetimeUtils.CLIENT_DATE_FORMAT_WITH_SECOND);
      return sdf.parse(signatureDate);
      
    } catch (XPathExpressionException e) {
        logError("getSignatureDate: XPathExpressionException", e);
        throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XPathExpressionException", e);
        
    } catch (ParseException e) {
      logError("getSignatureDate: ParseException", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ParseException:" + signatureDate, e);
    }
  }

  /**
   * This method find all signature IDs in the document.
   * Since multiple signers can co-exist in a single XML document,
   * this method retrieves all the signatureIDs identifying all the signature blocks.
   *
   * @param xmlMessage XML document.
   * @return ArrayList of signature IDs (String).  May be empty if no signatures exist, never null.
   * @throws KeyServiceException
   */
  public ArrayList getSignatureIDs(Document xmlMessage)
    throws KeyServiceException {
    if (xmlMessage == null) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XML document is null");
    }

    ArrayList signatureIDs = new ArrayList();
    NodeList sigNodes = xmlMessage.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE);
    for (int i = 0; i < sigNodes.getLength(); i++) {
      Element sigElement = (Element) sigNodes.item(i);
      String sigID = sigElement.getAttribute(Constants._ATT_ID);
      signatureIDs.add(sigID);
    }
    return signatureIDs;
  }

  /**
   * Encrypts a message with a password using default encryption algorithm given in properties file.
   *
   * @param encryptedMessage Cipher bytes.
   * @param password Password character array.
   * @return decrypted bytes
   */
  public byte[] passwordBaseDecrypt(byte[] encryptedMessage, char[] password) {
    try {
      return passwordBaseDecrypt(encryptedMessage, password, DEFAULT_PASSWORD_BASED_ENCRYPT_KEYFAC_ALGORITHM, 
    		  DEFAULT_SALT, DEFAULT_ITERATIONS,
    		  DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM, pbeUseIV);
    } catch (InvalidAlgorithmParameterException e) {
      return null;
    } catch (NoSuchAlgorithmException e) {
      return null;
    } catch (Exception e) {
      return null; //java.lang.IllegalArgumentException may occurr.
    }
  }
  
  /**
   * Decrypts a message with a password given an algorithm.
   *
   * @param encryptedMessage Encrypted bytes.
   * @param password Password to decrypt.
   * @param pbeKeyFacAlgo PBE based (password-based-encryption) key factory algorithm.
   * @param pbeKeyFacSalt PBE based (password-based-encryption) key factory salt.
   * @param pbeKeyFacIterations PBE based (password-based-encryption) key factory iterations.
   * @param pbeCipherAlgo PBE based (password-based-encryption) cipher algorithm.
   * @param pbeUseIV PBE based (password-based-encryption) use IV.
   * @return decrypted bytes
   * @throws InvalidAlgorithmParameterException If the salt initial values or iterations are set incorrectly.
   * @throws NoSuchAlgorithmException If algorithm does not exists.
   */
  public byte[] passwordBaseDecrypt(byte[] encryptedMessage, char[] password,  
		  String pbeKeyFacAlgo, byte[] pbeKeyFacSalt, int pbeKeyFacIterations, String pbeCipherAlgo, boolean pbeUseIV)
    throws InvalidAlgorithmParameterException, NoSuchAlgorithmException {
    PBEKeySpec pbeKeySpec;
    PBEParameterSpec pbeParamSpec;
    SecretKeyFactory keyFac;

    //Create PBE parameter set
    try {
        if(pbeCipherAlgo.startsWith("AES/GCM")) {
            return this.passwordBaseDecryptGCM(encryptedMessage, password, pbeKeyFacAlgo, pbeKeyFacSalt, pbeKeyFacIterations, pbeCipherAlgo);
        }
	    if (pbeUseIV) {
			IvParameterSpec ivSpec = new IvParameterSpec(encryptedMessage, 0, IV_LENGTH);
			pbeParamSpec = new PBEParameterSpec(pbeKeyFacSalt, pbeKeyFacIterations, ivSpec);
		} else {
			pbeParamSpec = new PBEParameterSpec(pbeKeyFacSalt, pbeKeyFacIterations);
		}

      pbeKeySpec = new PBEKeySpec(password);
      keyFac = SecretKeyFactory.getInstance(pbeKeyFacAlgo);
      SecretKey pbeKey;

      pbeKey = keyFac.generateSecret(pbeKeySpec);

      //Create PBE Cipher
      Cipher pbeCipher = Cipher.getInstance(pbeKeyFacAlgo);

      //Initialize PBE Cipher with key and parameters
      pbeCipher.init(Cipher.DECRYPT_MODE, pbeKey, pbeParamSpec);

      //Decrypt
      return pbeUseIV?pbeCipher.doFinal(encryptedMessage, IV_LENGTH, encryptedMessage.length - IV_LENGTH):pbeCipher.doFinal(encryptedMessage);
    } catch (InvalidKeySpecException e) {
      return null;
    } catch (IllegalBlockSizeException e) {
      return null;
    } catch (BadPaddingException e) {
      return null;
    } catch (InvalidKeyException e) {
      return null;
    } catch (NoSuchPaddingException e) {
      return null;
    }
  }
  
	private byte[] passwordBaseDecryptGCM(byte[] encryptedMessage, char[] password, String pbeKeyFacAlgo,
			byte[] pbeKeyFacSalt, int pbeKeyFacIterations, String pbeCipherAlgo)
			throws InvalidAlgorithmParameterException, NoSuchAlgorithmException {
		PBEKeySpec pbeKeySpec;
		SecretKeyFactory keyFac;

		// Create PBE parameter set
		try {
			keyFac = SecretKeyFactory.getInstance(pbeKeyFacAlgo);

			pbeKeySpec = new PBEKeySpec(password, pbeKeyFacSalt, pbeKeyFacIterations, 128);
			SecretKey tempKey = keyFac.generateSecret(pbeKeySpec);

			SecretKey pbeKey = new SecretKeySpec(tempKey.getEncoded(), "AES");

			final Cipher cipherDec = Cipher.getInstance(pbeCipherAlgo);
			// use first GCM_IV_LENGTH bytes for iv
			AlgorithmParameterSpec gcmIV = new GCMParameterSpec(128, encryptedMessage, 0, GCM_IV_LENGTH);
			cipherDec.init(Cipher.DECRYPT_MODE, pbeKey, gcmIV);
			// use everything from GCM_IV_LENGTH bytes on as ciphertext
			return cipherDec.doFinal(encryptedMessage, GCM_IV_LENGTH, encryptedMessage.length - GCM_IV_LENGTH);

		} catch (InvalidKeySpecException e) {
			return null;
		} catch (IllegalBlockSizeException e) {
			return null;
		} catch (BadPaddingException e) {
			return null;
		} catch (InvalidKeyException e) {
			return null;
		} catch (NoSuchPaddingException e) {
			return null;
		}
	}

  /**
   * Encrypts a message with a password using default encryption parameters given in properties file.
   * @param clearText Plain text.
   * @param password Password character array.
   * @return encrypted bytes
   */
  public byte[] passwordBaseEncrypt(byte[] clearTextBytes, char[] password) {
    try {
      return passwordBaseEncrypt(clearTextBytes, password, DEFAULT_PASSWORD_BASED_ENCRYPT_KEYFAC_ALGORITHM, 
    		  DEFAULT_SALT, DEFAULT_ITERATIONS,
    		  DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM, pbeUseIV);
    } catch (NoSuchAlgorithmException e) {
      return null;
    } catch (InvalidAlgorithmParameterException e) {
      return null;
    }
  }

  /**
   * Encrypts a message with a password given the encryption algorithm.
   * @param clearText Plain text.
   * @param password Password to encrypt with.
   * @param pbeKeyFacAlgo Password-based-encryption (PBE) key factory algorithm.
   * @param pbeKeyFacSalt Password-based-encryption (PBE) key factory salt.
   * @param pbeKeyFacIterations Password-based-encryption (PBE) key factory iterations.
   * @param pbeCipherAlgo Password-based-encryption (PBE) cipher algorithm.
   * @param pbeUseIV Password-based-encryption (PBE) use IV.
   * @return encrypted bytes
   * @throws NoSuchAlgorithmException
   * @throws InvalidAlgorithmParameterException
   */
  public byte[] passwordBaseEncrypt(byte[] clearTextBytes, char[] password, 
		  String pbeKeyFacAlgo, byte[] pbeKeyFacSalt, int pbeKeyFacIterations, String pbeCipherAlgo, boolean pbeUseIV)
    throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
    PBEKeySpec pbeKeySpec;
    PBEParameterSpec pbeParamSpec;
    SecretKeyFactory keyFac;

    Logger logger = Logger.getLogger(PKIUtil.class);

    //Create PBE parameter set
    try {
      if(pbeCipherAlgo.startsWith("AES/GCM")) {
    	  return passwordBaseEncryptGCM(clearTextBytes, password, pbeKeyFacAlgo, pbeKeyFacSalt, pbeKeyFacIterations, pbeCipherAlgo);
      }
      byte[] iv = null;
      if(pbeUseIV) {
          SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
          iv = new byte[IV_LENGTH];
          random.nextBytes(iv);
          
          IvParameterSpec ivSpec = new IvParameterSpec(iv);
	      pbeParamSpec = new PBEParameterSpec(pbeKeyFacSalt, pbeKeyFacIterations, ivSpec);
      } else {
    	  pbeParamSpec = new PBEParameterSpec(pbeKeyFacSalt, pbeKeyFacIterations);
      }

      pbeKeySpec = new PBEKeySpec(password);
      keyFac = SecretKeyFactory.getInstance(pbeKeyFacAlgo);
      SecretKey pbeKey;

      pbeKey = keyFac.generateSecret(pbeKeySpec);

      //Create PBE Cipher
      Cipher pbeCipher = Cipher.getInstance(pbeCipherAlgo);

      //Initialize PBE Cipher with key and parameters
      pbeCipher.init(Cipher.ENCRYPT_MODE, pbeKey, pbeParamSpec);

      //Encrypt
      byte[] enc = pbeCipher.doFinal(clearTextBytes);
      
      if(pbeUseIV) {
          ByteBuffer byteBuffer = ByteBuffer.allocate(IV_LENGTH + enc.length);
	      byteBuffer.put(iv);
          byteBuffer.put(enc);
	      return byteBuffer.array();
      } else {
    	  return enc;
      }
		
    } catch (InvalidKeySpecException e) {
      logger.logError("passwordBaseEncrypt: InvalidKeySpecException", e);
      return null;
    } catch (IllegalBlockSizeException e) {
      logger.logError("passwordBaseEncrypt: IllegalBlockSizeException", e);
      return null;
    } catch (BadPaddingException e) {
      logger.logError("passwordBaseEncrypt: BadPaddingException", e);
      return null;
    } catch (InvalidKeyException e) {
      logger.logError("passwordBaseEncrypt: InvalidKeyException", e);
      return null;
    } catch (NoSuchAlgorithmException e) {
      logger.logError("passwordBaseEncrypt: NoSuchAlgorithmException", e);
      return null;
    } catch (NoSuchPaddingException e) {
      logger.logError("passwordBaseEncrypt: NoSuchPaddingException", e);
      return null;
    }
  }
  
  private byte[] passwordBaseEncryptGCM(byte[] clearTextBytes, char[] password, 
		  String pbeKeyFacAlgo, byte[] pbeKeyFacSalt, int pbeKeyFacIterations, String pbeCipherAlgo)
    throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
    PBEKeySpec pbeKeySpec;
    SecretKeyFactory keyFac;

    Logger logger = Logger.getLogger(PKIUtil.class);

    //Create PBE parameter set
    try {
    	keyFac = SecretKeyFactory.getInstance(pbeKeyFacAlgo);
		
		//iterations at least 10k https://pages.nist.gov/800-63-3/sp800-63b.html#sec5
		pbeKeySpec = new PBEKeySpec(password, pbeKeyFacSalt, pbeKeyFacIterations, 128);
		SecretKey tempKey = keyFac.generateSecret(pbeKeySpec);
		
		SecretKey pbeKey = new SecretKeySpec(tempKey.getEncoded(), "AES");
		
		SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
		byte[] iv = new byte[GCM_IV_LENGTH];
		secureRandom.nextBytes(iv);
		
		final Cipher cipher = Cipher.getInstance(pbeCipherAlgo);
		GCMParameterSpec parameterSpec = new GCMParameterSpec(128, iv);
		cipher.init(Cipher.ENCRYPT_MODE, pbeKey, parameterSpec);
		
		byte[] cipherText = cipher.doFinal(clearTextBytes);
		
		
		ByteBuffer byteBuffer = ByteBuffer.allocate(GCM_IV_LENGTH + cipherText.length);
		byteBuffer.put(iv);
		byteBuffer.put(cipherText);
		return byteBuffer.array();
    } catch (InvalidKeySpecException e) {
      logger.logError("passwordBaseEncryptGCM: InvalidKeySpecException", e);
      return null;
    } catch (IllegalBlockSizeException e) {
      logger.logError("passwordBaseEncryptGCM: IllegalBlockSizeException", e);
      return null;
    } catch (BadPaddingException e) {
      logger.logError("passwordBaseEncryptGCM: BadPaddingException", e);
      return null;
    } catch (InvalidKeyException e) {
      logger.logError("passwordBaseEncryptGCM: InvalidKeyException", e);
      return null;
    } catch (NoSuchAlgorithmException e) {
      logger.logError("passwordBaseEncryptGCM: NoSuchAlgorithmException", e);
      return null;
    } catch (NoSuchPaddingException e) {
      logger.logError("passwordBaseEncryptGCM: NoSuchPaddingException", e);
      return null;
    }
  }

  /**
   * Encrypts an XML portion given the xPath.
   *
   * @param friendlyAlias The friendly alias to a key/ certificate for the encryption
   * @param xmlMessage XML document
   * @param xPath The xPath evaluate to a node of the XML to encrypt.
   * @return Original XML document with the given node encrypted.
   * @throws KeyServiceException
   */
  public Document encryptXML(String friendlyAlias, Document xmlMessage, String xPath)
    throws KeyServiceException {
    try {
      return remotePKIUtil.encryptXML(friendlyAlias, xmlMessage, xPath);
    } catch (Exception e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Decrypt a XML.
   *
   * @param friendlyAlias Friendly alias which the XML was encrypted with.  If null, the program will try to find automatically.
   * @param xmlMessage XML document to decrypt.
   * @param forDate Date which the document was encrypted.  If null, the program will try to find automatically.
   * @return decrypted XML document
   * @throws KeyServiceException
   */
  public Document decryptXML(String friendlyAlias, Document xmlMessage, Date forDate)
    throws KeyServiceException {
    try {
      return remotePKIUtil.decryptXML(friendlyAlias, xmlMessage, forDate);
    } catch (Exception e) {
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
    }
  }

  /**
   * Generate a base64 coded hash with the default hash algorithm.
   *
   * @param message Message to be hashed.
   * @return base64 encoded hash
   */
  public String generateHashBase64(String message) {
    try {
      return generateHashBase64(message, DEFAULT_HASH_ALGORITHM);
    } catch (NoSuchAlgorithmException e) {
      //does not happen.
      logError("generateHashBase64: NoSuchAlgorithmException", e);
    }
    return null;
  }

  /**
   * Generate a base64 encoded hash with the given hash algorithm.
   *
   * @param message Message to be hashed.
   * @param algorithm Algorithm name.
   * @return base 64 encoded hash
   * @throws NoSuchAlgorithmException wrong algorithm.
   */
  public String generateHashBase64(String message, String algorithm)
    throws NoSuchAlgorithmException {
    byte[] hashed = generateHash(message, algorithm);
    return base64Encode(hashed);
  }

  /**
   * Generate a hash with the default hash algorithm.
   *
   * @param message Message to be hashed.
   * @return hash bytes
   */
  public byte[] generateHash(String message) {
    try {
      return generateHash(message, DEFAULT_HASH_ALGORITHM);
    } catch (NoSuchAlgorithmException e) {
      //does not happen.
      logError("generateHash: NoSuchAlgorithmException", e);
    }
    return null;
  }

  /**
   * Generate a hash with default hash algorithm.
   *
   * @param message Message to be hashed.
   * @return hash bytes
   */
  public byte[] generateHash(byte[] message) {
    try {
      return generateHash(message, DEFAULT_HASH_ALGORITHM);
    } catch (NoSuchAlgorithmException e) { //does not happen.
      logError("generateHash NoSuchAlgorithmException", e);
    }
    return null;
  }

  /**
   * Generate a hash with given hash algorithm.
   *
   * @param message Message to be hashed.
   * @param algorithm Hashing algorithm.
   * @return hash bytes
   * @throws NoSuchAlgorithmException
   */
  public byte[] generateHash(String message, String algorithm)
    throws NoSuchAlgorithmException {
    byte[] bytes = null;
    try {
      bytes = message.getBytes(DEFAULT_ENCODING);
    } catch (UnsupportedEncodingException e) { //does not happen
      logError(e.getMessage(), e);
    }
    return generateHash(bytes, algorithm);
  }

  /**
   * Generate a hash with given hash algorithm.
   * @param message bytes.
   * @param algorithm Hashing algorithm.
   * @return hash bytes.
   * @throws NoSuchAlgorithmException
   */
  public byte[] generateHash(byte[] message, String algorithm)
    throws NoSuchAlgorithmException {
    MessageDigest md = MessageDigest.getInstance(algorithm);
    return md.digest(message);
  }

  /**
   * Generate a base64 encoded hash with default hash algorithm.
   * @param inputBytes Input bytes for hashing.
   * @return base64 encoded hash
   */
  public static String base64Encode(byte[] inputBytes) {
    return new String(BASE64Coder.encode(inputBytes));
  }

  /**
   * Decode a base 64 encoded string.
   * @param inputString Input string for hashing.
   * @return decoded bytes
   */
  public static byte[] base64Decode(String inputString) {
    try {
      return BASE64Coder.decode(inputString.getBytes(DEFAULT_ENCODING));
    } catch (UnsupportedEncodingException e) {
      return null;
    }
  }

  private Element findSigBlockWithSignatureID(Document xmlMessage, String signatureID) {
    Element sigElement = null;

    NodeList sigNodes = xmlMessage.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE);
    for (int i = 0; i < sigNodes.getLength(); i++) {
      sigElement = (Element) sigNodes.item(i);
      String sigID = sigElement.getAttribute(Constants._ATT_ID);
      if (signatureID.equals(sigID)) {
        return sigElement;
      }
    }
    return null;
  }
}
