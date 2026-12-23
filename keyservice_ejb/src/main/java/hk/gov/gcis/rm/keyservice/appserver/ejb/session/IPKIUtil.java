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

import hk.gov.gcis.rm.keyservice.appserver.jwt.SerializeMode;
import hk.gov.gcis.rm.keyservice.exception.CertificateNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.vo.EncryptionPartVO;
import hk.gov.gcis.rm.keyservice.vo.XMLSignatureDocumentVO;

import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import jakarta.ejb.Remote;
import jakarta.xml.soap.SOAPException;

import hk.gov.gcis.ss.pki.crl.webserver.elements.CRLCheckingResponse;
import org.apache.wss4j.common.ext.WSSecurityException;
import org.w3c.dom.Document;

/**
 * PKI utility remote business method.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.21  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.20  2006/10/31 10:24:47  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.19  2006/10/24 07:57:45  gary
 * <br/>Fix javadoc.
 * <br/>
 * <br/>Revision 1.18  2006/10/04 07:48:54  gary
 * <br/>Add method.
 * <br/>
 * <br/>Revision 1.17  2006/10/03 09:17:27  gary
 * <br/>Add CRL method to Key Management Utility.
 * <br/>This allows web server to be located in another server than the app server.
 * <br/>
 * <br/>Revision 1.16  2006/09/05 10:35:12  gary
 * <br/>Add optional actor
 * <br/>
 * <br/>Revision 1.15  2006/07/12 02:20:49  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.14  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.13  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.12  2006/06/16 08:56:44  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.11  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.10  2006/06/15 04:56:16  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.9  2006/05/17 02:13:28  gary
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
@Remote
public interface IPKIUtil {

	/**
	 * Signing cert
	 */
	public static final String SIGNING_CERT = "SIGNING_CERT";

	/**
	 * Signed content
	 */
	public static final String SIGNED_CONTENT = "SIGNED_CONTENT";

	/**
	 * Signed date
	 */
	public static final String SIGNED_DATE = "SIGNED_DATE";
	
	/**
	 * JWS header
	 */
	public static final String JWS_HEADER = "JWS_HEADER";
	
	/**
	 * JWS payload
	 */
	public static final String JWS_PAYLOAD = "JWS_PAYLOAD";
	
	/**
	 * JWS signature
	 */
	public static final String JWS_SIGNATURE = "JWS_SIGNATURE";

  /**
   * Sign an XML.
   *
   * @see PKIUtilEJB#signXML(String, Document)
   * @param friendlyAlias Friendly alias associated with a private key to sign with.
   * @param xmlMessage XML document to sign
   * @return Signed XML document
   * @throws KeyServiceException
   */
  public Document signXML(String friendlyAlias, Document xmlMessage)
    throws KeyServiceException;

  /**
   * Sign an XML.
   *
   * @see PKIUtilEJB#signXML(String, Document, String, String, String, String)
   * @param friendlyAlias Friendly alias associated with a private key to sign with.
   * @param xmlMessage XML document to sign
   * @param xPathMsgToSign The xpath evaluating to a node to be signed.
   * @param signatureNSPrefix Signature namespace prefix.
   * @param signatureID Give the signature a unique identifier within the XML. ie. name the signer of signature.
   * @param xPathSignatureDestination Xpath to the location of where the signature should be placed.
   * @return Signed XML document
   * @throws KeyServiceException
   */
  public Document signXML(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
    throws KeyServiceException;

  /**
   * Sign an XML document, returning the signature document value object such that
   * the data can be given to client side for re-generation.
   *
   * @see PKIUtilEJB#signXMLWithCanonicalizedDataOutput(String, Document, String, String, String, String)
   * @param friendlyAlias Friendly alias.
   * @param xmlMessage XML document.
   * @param signatureNSPrefix Prefix for xml signature name space.  Usually ds
   * @param xPathMsgToSign This is the xpath evaluated to a node for which the XML should be signed
   * @param signatureID A signature identifier string.  Typically to show whoever is the signer of this document.
   * @param xPathSignatureDestination This is the xpath for where the signature should be placed.
   * @return Value object containing data which client side should replace and regenerate the signature
   * @throws KeyServiceException
   */
  public XMLSignatureDocumentVO signXMLWithCanonicalizedDataOutput(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
    throws KeyServiceException;

  /**
   * Sign a message using friendly alias as key identifier, given signature algorithm.
   *
   * @see PKIUtilEJB#sign(String, String, String)
   * @param friendlyAlias Friendly alias.
   * @param message Message to be signed.
   * @param signatureAlgorithm SHA256WithRSA,...  Will use default signature algorithm if null.
   * @return signature bytes
   * @throws KeyServiceException
   */
  public byte[] sign(String friendlyAlias, String message, String signatureAlgorithm)
    throws KeyServiceException;
  
	/**
	 * Use JOSE JWS to sign a message using friendly alias as key identifier.
	 * @deprecated Replaced by signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType) for method name alignment
	 * @param friendlyAlias Friendly alias
	 * @param contentToBeSigned content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	public Map<String,Object> signUsingJasonWebSignature(String friendlyAlias, byte[] contentToBeSigned, String contentType) throws KeyServiceException;

	/**
	 * Use JWS to sign a message using friendly alias as key identifier.
	 * @param friendlyAlias Friendly alias
	 * @param contentToBeSigned content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	public Map<String,Object> signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType) throws KeyServiceException;

    /**
     * Use JWS to sign a message using friendly alias as key identifier.
     * @param friendlyAlias Friendly alias
     * @param contentToBeSigned content to be signed
     * @param contentType content type
     * @param mode serialize mode to manipulate the content of JWT
     * @return map containing signed content and cert info
     * @throws KeyServiceException
     */
    public Map<String,Object> signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType, SerializeMode mode) throws KeyServiceException;
	
	/**
	 * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
	 * @param friendlyAlias Friendly alias
	 * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
	 * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
	 * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
	 * @throws KeyServiceException
	 */
	public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
			Map<String, Object> contentMap) throws KeyServiceException;
	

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
			Map<String, Object> contentMap, Integer kidRadix) throws KeyServiceException;

    /**
     * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
     * @param friendlyAlias Friendly alias
     * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
     * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
     * @param kidRadix Radix to use for representing the cert's serial number in the to-be-added "kid" headerMap entry. E.g. a value of 16 will use hex representation. If not present, no "kid" headerMap entry will be added.
     * @param mode serialize mode to manipulate the content of JWT
     * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
     * @throws KeyServiceException
     */
    public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
                                           Map<String, Object> contentMap, Integer kidRadix, SerializeMode mode) throws KeyServiceException;
			
	/**
	 * Verify a JWS with detached content.
	 * @param friendlyAlias Friendly alias
	 * @param jwsWithoutPayload JWS without payload, i.e. "&lt;header&gt;..&lt;signature&gt;"
	 * @param jwsPayload JWS payload in JSON format
	 * @param kidRadix Radix that represents the cert's serial number in the "kid" header entry. E.g. a value of 16 means the kid value uses hex representation. If kidRadix is present, this method will convert the kid value to a serial number and verify whether the kid value matches the serial number of the friendlyAlias cert. If kidRadix is not present, the "kid" header entry will be ignored.
	 * @return boolean whether the verification was successful
	 * @throws KeyServiceException
	 */
	public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix) throws KeyServiceException;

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
    public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix, List<String> critHeader) throws KeyServiceException;
	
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
	public boolean verifySignatureJWS(String jws, String signatureID, Boolean verifyTrustedCertificate) throws KeyServiceException;

  /**
   * Encrypts an XML portion given the xPath.
   *
   * @see PKIUtilEJB#encryptXML(String, Document, String)
   * @param friendlyAlias The friendly alias to a key/ certificate for the encryption
   * @param xmlMessage XML document
   * @param xPath The xPath evaluate to a node of the XML to encrypt.
   * @return Original XML document with the given node encrypted.
   * @throws KeyServiceException
   */
  public Document encryptXML(String friendlyAlias, Document xmlMessage, String xPath)
    throws KeyServiceException;

  /**
   * Decrypt a XML.
   *
   * @see PKIUtilEJB#decryptXML(String, Document, Date)
   * @param friendlyAlias Friendly alias which the XML was encrypted with.  If null, the program will try to find automatically.
   * @param xmlMessage XML document
   * @param forDate Date which the document was encrypted.  If null, the program will try to find automatically.
   * @return decrypted XML document
   * @throws KeyServiceException
   */
  public Document decryptXML(String friendlyAlias, Document xmlMessage, Date forDate)
    throws KeyServiceException;

  /**
   * Add a WSS X509 certificate header.
   *
   * @see PKIUtilEJB#addWssX509CertHeader(Document, String, Properties)
   * @param soapXMLDocument SOAP XML Document.
   * @param friendlyAlias Friendly alias
   * @param propertiesMap Properties
   * @return XML Document.
   * @throws KeyServiceException
   * @throws SOAPException
   */
  public Document addWssX509CertHeader(Document soapXMLDocument, String friendlyAlias, Properties propertiesMap)
    throws KeyServiceException, SOAPException;

  /**
   * Sign a SOAP message using WSS X509 authentication method.
   *
   * @see PKIUtilEJB#signSOAPMessageWithWssX509(Document, String, Boolean, Integer, String)
   * @param soapXMLDocument SOAP XML Document
   * @param friendlyAlias friendly alias
   * @param timestamp whether the timestamp is added to SOAPMessage
   * @param duration if include timestamp, the expiry duration in seconds
   * @param actor the actor of wss security header
   * @return the SOAPMessage with Wss X.509 token
   * @throws KeyServiceException
   * @throws SOAPException
   */
  public Document signSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, Boolean timestamp, Integer duration, String actor)
    throws KeyServiceException, SOAPException;

  /**
   * Verifies a SOAP message signed by WSS X509 certificate header.
   *
   * @see PKIUtilEJB#verifySOAPMessageWithWssX509(Document, String)
   * @param soapXMLDocument the SOAPMessage to be verified
   * @param actor SOAP actor
   * @throws KeyServiceException No exception thrown if the message verifies correctly.
   * @throws SOAPException No exception thrown if the message verifies correctly.
   * @throws WSSecurityException No exception thrown if the message verifies correctly.
   */
  public void verifySOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException, SOAPException, WSSecurityException;

  /**
   * Encrypt a SOAP document.
   *
   * @see PKIUtilEJB#encryptSOAPMessageWithWssX509(Document, String, EncryptionPartVO[], String)
   * @param soapXMLDocument the SOAPMessage to encrypt
   * @param friendlyAlias the friendly alias to the certificate for encryption
   * @param encryptionParts A collection of org.apache.ws.security.WSEncryptionPart
   *                        containing the parts to be encrypted
   * @param actor SOAP actor. Null for final destination.
   * @return the Message with Wss X.509 token
   * @throws Exception  exception in operation.
   */
  public Document encryptSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, EncryptionPartVO[] encryptionParts, String actor)
    throws Exception;

  /**
   * Decrypt a SOAP document. Only X509IssuerSerial is supported.
   *
   * @see PKIUtilEJB#decryptSOAPMessageWithWssX509(Document, String)
   * @param soapXMLDocument SOAP XML Document
   * @param actor SOAP actor
   * @return Decrypted SOAP XML Document
   * @throws KeyServiceException  exception in operation.
   */
  public Document decryptSOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException;

  /**
   * Only X509IssuerSerial is supported.  This method is capable of both verifying the signature of soap header
   * and decryption.
   *
   * @see PKIUtilEJB#processWssSecurityHeaders(Document)
   * @param soapXMLDocument SOAP XML Document
   * @return document
   * @throws KeyServiceException  exception in operation.
   */
  public Document processWssSecurityHeaders(Document soapXMLDocument)
    throws WSSecurityException, KeyServiceException;

  /**
   * Uses SSL client authentication to send a soap message.
   * This method is INCOMPATIBLE with addWssX509CertHeader.
   * Either this or the addWssX509CertHeader can be used, not both.
   *
   * @see PKIUtilEJB#sendMessageWithSSLClientX509Cert(Document, String, Integer, Properties, String)
   * @param requestMsg Request SOAP XML Document.
   * @param endpoint EGIS end point.
   * @param timeout Time out duration.
   * @param prop Runtime properties or additional properties.
   * @param friendlyAlias Friendly alias.
   * @return XML Document
   * @throws SOAPException exception in SOAP.
   * @throws KeyServiceException exception in operation.
   */
  public Document sendMessageWithSSLClientX509Cert(Document requestMsg, String endpoint, Integer timeout, Properties prop, String friendlyAlias)
    throws SOAPException, KeyServiceException;

  /**
   * Verifies a signature using the certificate associated with the friendly alias.
   *
   * @see PKIUtilEJB#verifySignature(String, byte[], Date, String)
   * @param friendlyAlias Friendly alias associated with the certificate of signature
   * @param signature signature bytes
   * @param forDate Date the signature was generated
   * @param signatureAlgorithm Signing algorithm
   * @return true if signature is ok, false otherwise
   * @throws KeyServiceException exception in operation.
   * @throws KeyStoreException exception in keystore.
   * @throws NoSuchAlgorithmException wrong algorithm
   */
  public boolean verifySignature(String friendlyAlias, byte[] signature, Date forDate, String signatureAlgorithm)
    throws KeyServiceException, KeyStoreException, NoSuchAlgorithmException;

  /**
   * Verify the signature in a XML.
   *
   * @see PKIUtilEJB#verifySignatureXML(String, Document, Date, String)
   * @param friendlyAlias A friendly alias linking to a certificate that will be checked
   *                      against the certificate found in the signature object.
   *                      If no friendlyAlias is given, it will try to locate the certificate
   *                      from the keystores using issuer name and serial number.
   * @param xmlMessage    XML Document containing xml signature.
   * @param forDate       The expected date of which the document was signed.
   *                      Should be specified if friendlyAlias is given.  If this is null,
   *                      it will try to locate the certificate from keystores using issuer name and serial number.
   * @param signatureID   A string to identify which signature ID is to be verified.
   *                      Multiple signatures can exist in a single XML document, the signatureID
   *                      identifies which signature block is to be verified.
   * @return true if signature is ok, false otherwise
   * @throws KeyServiceException exception in operation.
   */
  public boolean verifySignatureXML(String friendlyAlias, Document xmlMessage, Date forDate, String signatureID)
    throws KeyServiceException;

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
   * @throws KeyServiceException exception in operation.
   * @throws CertificateNotFoundException if the certificate(s) in the XML is not available in Key Management Utility
   *                                      and the verifyTrustedCertificate flag is set to true.
   */
  public boolean verifySignatureXML(Document xmlMessage, String signatureID, Boolean verifyTrustedCertificate)
    throws KeyServiceException;

  /**
   * Checks the certificate against the CA's certificate revocation list using Scopes PKI CRL service.
   *
   * @param certificate Certificate to check against CRL.
   * @param authenMethod hk.gov.gcis.rm.keyservice.common.Constants#CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE = Use WSS X509 certificate as authentication method against CRL checking service.
   *                     hk.gov.gcis.rm.keyservice.common.Constants#CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE = Use SSL client authentication as authentication method against CRL checking service.
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
   *                           for server authentication.
   * @param props Other runtime properties required for Scopes.
   * @param waitMode W = wait for up to date, P = use previous CRL, R = withdraw
   * @param signReply Y = sign reply, N = no sign reply
   * @return CRLCheckingResponse see Scopes PKI CRL for reference.
   * @throws Exception exception in operation.
   */
  public CRLCheckingResponse checkCRL(Certificate certificate, String authenMethod, String authenFriendlyAlias, String trustFriendlyAlias, Properties props, String waitMode, String signReply)
    throws Exception;

    /**
     * Checks the certificate against the CA's certificate revocation list using Scopes PKI CRL RESTful service.
     *
     * @param certificate Certificate to check against CRL.
     * @param authenMethod hk.gov.gcis.rm.keyservice.common.Constants#CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE = Use WSS X509 certificate as authentication method against CRL checking service.
     *                     hk.gov.gcis.rm.keyservice.common.Constants#CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE = Use SSL client authentication as authentication method against CRL checking service.
     * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
     *                            information to the server.
     * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
     *                           for server authentication.
     * @param props Other runtime properties required for Scopes.
     * @param waitMode W = wait for up to date, P = use previous CRL, R = withdraw
     * @param signReply Y = sign reply, N = no sign reply
     * @return properties for RESTful client
     * @throws Exception exception in operation.
     */
    public Properties checkCRLUsingRestful(Certificate certificate, String authenMethod, String authenFriendlyAlias, String trustFriendlyAlias,
                                           Properties props, String waitMode, String signReply) throws Exception;

  /**
   * Return the Key Management Utility default hash algorithm name.
   * @return Hash algorithm name.
   */
  public String getDefaultHashAlgorithm()
    throws KeyServiceException;

  /**
   * Return the Key Management Utility default password based encryption key factory algorithm.
   * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
   *
   * @return Password based encryption key factory algorithm name.
   */
  public String getDefaultPasswordBasedEncryptAlgorithm()
    throws KeyServiceException;
  
  /**
   * Return the Key Management Utility default password based encryption key factory salt.
   * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
   *
   * @return Password based encryption key factory salt.
   */
  public String getDefaultPasswordBasedEncryptSalt()
    throws KeyServiceException;
  
  /**
   * Return the Key Management Utility default password based encryption key factory iterations.
   * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
   *
   * @return Password based encryption key factory iterations.
   */
  public String getDefaultPasswordBasedEncryptIterations()
    throws KeyServiceException;
  
  /**
   * Return the Key Management Utility default password based encryption cipher algorithm.
   * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
   *
   * @return Password based encryption cipher algorithm name.
   */
  public String getDefaultPasswordBasedEncryptCipherAlgorithm()
    throws KeyServiceException;

  /**
   * Output a XML document in bytes.
   *
   * @see PKIUtilEJB#outputDocument(Document)
   * @param doc XML Document for output
   * @return XML document in byte array.
   */
  public byte[] outputDocument(Document doc);
  
	/**
	 * Verify signature cert
	 * 
	 * @param cert for verification
	 * @return whether cert could be verified
	 * @throws KeyServiceException
	 */
	public boolean verifySignatureCert(X509Certificate cert) throws KeyServiceException;
}
