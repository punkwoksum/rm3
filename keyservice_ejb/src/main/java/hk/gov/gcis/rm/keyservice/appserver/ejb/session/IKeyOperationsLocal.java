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

import java.io.IOException;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.Properties;

import jakarta.ejb.Local;
import jakarta.xml.soap.SOAPException;

import hk.gov.gcis.ss.pki.crl.client.PkiClient;
import org.apache.wss4j.common.ext.WSSecurityException;
import org.w3c.dom.Document;

import hk.gov.gcis.rm.keyservice.common.SerializableKeyEntry;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.vo.EncryptionPartVO;
import hk.gov.gcis.ss.messaging.client.MessagingClient;

/**
 * Key operations local business method.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.25  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.24  2006/10/24 07:56:56  gary
 * <br/>Fix javadoc.
 * <br/>
 * <br/>Revision 1.23  2006/10/20 10:59:55  gary
 * <br/>Updated comment
 * <br/>
 * <br/>Revision 1.22  2006/09/13 10:38:17  gary
 * <br/>Add trust alias.
 * <br/>
 * <br/>Revision 1.21  2006/09/05 10:35:01  gary
 * <br/>Add optional actor
 * <br/>
 * <br/>Revision 1.20  2006/07/26 04:21:09  gary
 * <br/>Updated comments.
 * <br/>
 * <br/>Revision 1.19  2006/07/19 09:15:57  gary
 * <br/>Change serial number to string format.
 * <br/>
 * <br/>Revision 1.18  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.17  2006/07/06 12:14:39  edmond
 * <br/>Amend inline comment
 * <br/>
 * <br/>Revision 1.16  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.15  2006/06/17 07:34:40  gary
 * <br/>Add SSL client authen.
 * <br/>
 * <br/>Revision 1.14  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.13  2006/06/15 04:38:13  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.12  2006/06/09 04:13:53  gary
 * <br/>Add PkiClient support.
 * <br/>
 * <br/>Revision 1.11  2006/06/07 04:10:27  gary
 * <br/>Add retrieveCertByIssuerNameAndSerial
 * <br/>
 * <br/>Revision 1.10  2006/05/16 11:36:11  gary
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
@Local
public interface IKeyOperationsLocal {

  /**
   * Retrieve a private key.
   *
   * @see KeyOperationsEJB#retrieveKey(String, Date)
   * @param friendlyAlias Friendly alias associated with the key
   * @param forDate Date for which the friendly alias would be valid
   * @return Private key
   * @throws KeyStoreException exception in operation.
   */
  public Key retrieveKey(String friendlyAlias, Date forDate)
    throws KeyStoreException;

  /**
   * Retrieve a certificate.
   *
   * @see KeyOperationsEJB#retrieveCert(String, Date)
   * @param friendlyAlias Friendly alias associated with the certificate
   * @param forDate Date for which the certificate is valid
   * @return Certificate
   * @throws KeyStoreException exception in operation.
   */
  public Certificate retrieveCert(String friendlyAlias, Date forDate)
    throws KeyStoreException;

  /**
   * Retrieve certificate chain.
   *
   * @see KeyOperationsEJB#retrieveCertChain(String, Date)
   * @param friendlyAlias Friendly alias associated with the certificate
   * @param forDate Date for which the certificate is valid
   * @return Certificate chain
   * @throws KeyStoreException exception in operation.
   */
  public Certificate[] retrieveCertChain(String friendlyAlias, Date forDate)
    throws KeyStoreException;

  /**
   * Add a WSS header with X509 certificate.
   *
   * @see KeyOperationsEJB#addWssX509CertHeader(Document, String, Properties)
   * @param soapXMLDocument SOAP xml document
   * @param friendlyAlias Friendly alias associated with a key
   * @param propertiesMap Expects in the properties: IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY, actor
   *			                                       IWssPropertyNames.WSU_EXPIRY_FLAG_PROPERTY, new Boolean(timestamp)
   *                                                 IWssPropertyNames.WSU_EXPIRY_PERIOD_PROPERTY, new Integer(duration)
   * @return Document
   * @throws KeyServiceException
   * @throws SOAPException
   */
  public Document addWssX509CertHeader(Document soapXMLDocument, String friendlyAlias, Properties propertiesMap)
    throws KeyServiceException, SOAPException;

  /**
   * Sign a SOAP message with WSS X509 certificate.
   *
   * @see KeyOperationsEJB#signSOAPMessageWithWssX509(Document, String, Boolean, Integer, String)
   * @param soapXMLDocument SOAP xml document
   * @param friendlyAlias Friendly alias associated with a key to sign with
   * @param timestamp Response should have timestamp or not
   * @param duration Duration of message
   * @param actor SOAP actor
   * @return Document signed soap xml document.
   * @throws KeyServiceException
   * @throws SOAPException
   */
  public Document signSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, Boolean timestamp, Integer duration, String actor)
    throws KeyServiceException, SOAPException;

  /**
   * Verify SOAP message with WSS X509 header.
   * This is only suitable for security header with single content.
   *
   * @see KeyOperationsEJB#verifySOAPMessageWithWssX509(Document, String)
   * @param soapXMLDocument SOAP xml document
   * @param actor SOAP actor.
   * @throws KeyServiceException
   * @throws SOAPException
   * @throws WSSecurityException
   */
  public void verifySOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException, SOAPException, WSSecurityException;

  /**
   * Encrypts a SOAP message with X509 certificate.
   *
   * @see KeyOperationsEJB#encryptSOAPMessageWithWssX509(Document, String, EncryptionPartVO[], String)
   * @param soapXMLDocument SOAP xml document
   * @param friendlyAlias Friendly alias for encryption.
   * @param encryptionParts Array of EncryptionPartVO for which the parts will be encrypted.
   * @param actor SOAP actor.
   * @return Document
   * @throws Exception
   */
  public Document encryptSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, EncryptionPartVO[] encryptionParts, String actor)
    throws Exception;

  /**
   * Only X509IssuerSerial is supported.  ONLY use this method when
   * no other security headers exists (decrypt only).
   *
   * @see KeyOperationsEJB#decryptSOAPMessageWithWssX509(Document, String)
   * @param soapXMLDocument SOAP XML document
   * @param actor SOAP actor
   * @return Document
   * @throws KeyServiceException
   */
  public Document decryptSOAPMessageWithWssX509(Document soapXMLDocument, String actor)
    throws KeyServiceException;

  /**
   * This method is able to decrypt & verify soap messages
   * containing WSS Security headers.
   *
   * @see KeyOperationsEJB#processWssSecurityHeaders(Document)
   * @param soapXMLDocument SOAP XML Document.
   * @return Decrypted (if originally encrypted) and verified SOAP XML document.
   * @throws WSSecurityException
   * @throws KeyServiceException
   */
  public Document processWssSecurityHeaders(Document soapXMLDocument)
          throws WSSecurityException, KeyServiceException;

  /**
   * This method is INCOMPATIBLE with addWssX509CertHeader.
   * Either this or the addWssX509CertHeader can be used, not both.
   *
   * @see KeyOperationsEJB#sendMessageWithSSLClientX509Cert(Document, String, Integer, Properties, String)
   * @param requestMsg SOAP XML document request
   * @param endpoint SOAP end point
   * @param timeout Time-out duration
   * @param prop Properties
   * @param friendlyAlias Friendly alias for SSL client authen.
   * @return Document SOAP XML document.
   * @throws SOAPException
   * @throws KeyServiceException
   */
  public Document sendMessageWithSSLClientX509Cert(Document requestMsg, String endpoint, Integer timeout, Properties prop, String friendlyAlias)
    throws SOAPException, KeyServiceException;

  /**
   * Returns a messaging client of EGIS with the key, keystore content readied.
   * @deprecated replaced by getMessagingClientWithFriendlyAlias(String, String, Properties)
   * @see KeyOperationsEJB#getMessagingClientWithFriendlyAlias(String)
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @return MessagingClient EGIS messaging client.
   * @throws KeyServiceException
   */
  public MessagingClient getMessagingClientWithFriendlyAlias(String authenFriendlyAlias)
    throws KeyServiceException;

  /**
   * Returns a messaging client of EGIS with the key, keystore content readied,
   * AUTH_WSS_X509_CERTIFICATE authentication method is used.
   * @deprecated replaced by getMessagingClientWithFriendlyAlias(String, String, Properties)
   * @see KeyOperationsEJB#getMessagingClientWithFriendlyAlias(String, Properties)
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param props Other properties for EGIS
   * @return MessagingClient EGIS messaging client.
   * @throws KeyServiceException exception in operation.
   */
  public MessagingClient getMessagingClientWithFriendlyAlias(String authenFriendlyAlias, Properties props)
    throws KeyServiceException;

  /**
   * Returns a messaging client of EGIS with the key, keystore content readied,
   * AUTH_WSS_X509_CERTIFICATE authentication method is used.
   *
   * @see KeyOperationsEJB#getMessagingClientWithFriendlyAlias(String, Properties)
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
   *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
   * @param props Other properties for EGIS
   * @return MessagingClient EGIS messaging client.
   * @throws KeyServiceException exception in operation.
   */
  public MessagingClient getMessagingClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties props)
    throws KeyServiceException;

    /**
     * Returns a Pki client of EGIS with the key, keystore content readied.
     * @deprecated replaced by getPkiClientWithFriendlyAlias(String, String, Properties)
     * @param authenFriendlyAlias Friendly alias.
     * @param props Other properties for EGIS.
     * @return PkiClient
     * @throws KeyServiceException exception in operation.
     */
    public PkiClient getPkiClientWithFriendlyAlias(String authenFriendlyAlias, Properties props)
            throws KeyServiceException;

    /**
     * Returns a Pki client of EGIS with the key, keystore content readied.
     *
     * @see KeyOperationsEJB#getPkiClientWithFriendlyAlias(String, String, Properties)
     * @param authenFriendlyAlias Friendly alias.
     * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
     *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
     * @param props Other properties for EGIS.
     * @return PkiClient
     * @throws KeyServiceException exception in operation.
     */
    public PkiClient getPkiClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties props)
            throws KeyServiceException;

  /**
   * This uses SSL Client authentication.
   * Returns a messaging client of EGIS with the key, keystore content readied.
   *
   * @see KeyOperationsEJB#getSSLClientAuthMessagingClientWithFriendlyAlias(String,String,Properties)
   * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
   *                            information to the server.
   * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
   *                           for server authentication.
   * @param props Other properties for SCOPES
   * @return MessagingClient of EGIS with the key, keystore content readied.
   * @throws KeyServiceException exception in operation.
   */
  public MessagingClient getSSLClientAuthMessagingClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties props)
    throws KeyServiceException;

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
            throws IOException, KeyServiceException;
  
  /**
   * Get properties for SSL Client Auth
   * @param authenFriendlyAlias friendly alias of key store
   * @param trustFriendlyAlias friendly alias of truststore
   * @param properties Other properties for EGIS
   * @return properties for SSL Client Auth
   * @throws KeyServiceException
   */
  public Properties getSSLClientAuthPropWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties properties)
    throws KeyServiceException;

    /**
     * Returns a Pki client of EGIS with the key, keystore content ready,
     * using SSL Client authentication method to authen with EGIS.
     *
     * @see KeyOperationsEJB#getSSLClientAuthenPkiClientWithFriendlyAlias(String,String,Properties)
     * @param authenFriendlyAlias This is the friendly alias (key entry) used for presenting authentication
     *                            information to the server.
     * @param trustFriendlyAlias This is the friendly alias (cert entry) of the server that you trust
     *                           for server authentication.
     * @param props Other properties for SCOPES
     * @return PkiClient of EGIS with the key, keystore content ready.
     * @throws KeyServiceException exception in operation.
     */
    public PkiClient getSSLClientAuthenPkiClientWithFriendlyAlias(String authenFriendlyAlias, String trustFriendlyAlias, Properties props)
            throws KeyServiceException;

  /**
   * Retrieve a private key by the certificate issuer name and certificate serial no.
   *
   * @see KeyOperationsEJB#retrieveKeyByIssuerNameAndSerial(String, BigInteger)
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no
   * @return Private Key
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  public Key retrieveKeyByIssuerNameAndSerial(String issuerName, BigInteger serialNo)
    throws KeyServiceException;

  /**
   * Retrieve a private key by the certificate issuer name and certificate serial no.
   *
   * @see KeyOperationsEJB#retrieveKeyByIssuerNameAndSerial(String, String)
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no in string format, radix 10.
   * @return Private key
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  public Key retrieveKeyByIssuerNameAndSerial(String issuerName, String serialNo)
    throws KeyServiceException;

  /**
   * Retrieve a certificate by issuer name and serial no.
   *
   * @see KeyOperationsEJB#retrieveCertByIssuerNameAndSerial(String, BigInteger)
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no
   * @return Certificate
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  public Certificate retrieveCertByIssuerNameAndSerial(String issuerName, BigInteger serialNo)
    throws KeyServiceException;

  /**
   * Retrieve a certificate by issuer name and serial no.
   *
   * @see KeyOperationsEJB#retrieveCertByIssuerNameAndSerial(String, String)
   * @param issuerName Certificate issuers name
   * @param serialNo Certificate serial no in string format, radix 10.
   * @return Certificate
   * @throws KeyServiceException will be thrown when no issuer name, serial no can be found.
   */
  public Certificate retrieveCertByIssuerNameAndSerial(String issuerName, String serialNo)
    throws KeyServiceException;

  /**
   * Retrieve an entry by friendly alias and date.
   *
   * @param friendlyAlias Friendly alias for encryption.
   * @param forDate Date for which the friendly alias would be valid
   * @return Entry
   * @throws KeyStoreException will be thrown when the friendly alias cannot be found for that date.
   */
  public SerializableKeyEntry retrieveEntry(String friendlyAlias, Date forDate)
    throws KeyStoreException;

  /**
   * This method encrypts a file's data with Cryptographic Messaging Syntax (CMS).
   * Since this is a stream implementation, the size limitation is arbitrary to the underlying OS.
   *
   * @see KeyOperationsEJB#encryptCMSDataStream(String, String, String)
   * @param friendlyAlias Friendly alias of the recipient associated with the certificate
   * @param inFilename file path and name to encrypt
   * @param outFilename file path and name to encrypt
   * @throws KeyServiceException exception in operation.
   */
  public void encryptCMSDataStream(String friendlyAlias, String inFilename, String outFilename)
    throws KeyServiceException;

  /**
   * This method decrypts a file's data with Cryptographic Messaging Syntax (CMS).
   * Since this is a stream implementation, the size limitation is arbitrary to the underlying OS.
   * Note: This implementation is file (stream) based.  The side-effect is having decrypted (plain)
   *       data stored in a media which may be unsecured.
   *
   * @see KeyOperationsEJB#decryptCMSDataStream(String, String)
   * @param inFilename Input encrypted file path and name
   * @param outFilename Output decrypted file path and name
   * @throws KeyServiceException exception in operation.
   */
  public void decryptCMSDataStream(String inFilename, String outFilename)
    throws KeyServiceException;

}
