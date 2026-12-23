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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.*;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.StringTokenizer;

import hk.gov.gcis.rm.common.utils.SimpleXPathUtils;
import hk.gov.gcis.rm.keyservice.appserver.jwt.JJWTHeaderHelper;
import hk.gov.gcis.rm.keyservice.appserver.jwt.SerializeMode;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Serializer;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ws.rs.core.MediaType;
import javax.xml.namespace.NamespaceContext;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import hk.gov.gcis.ss.pki.crl.client.PkiClient;
import hk.gov.gcis.ss.pki.crl.webserver.elements.CRLCheckingResponse;
import org.apache.wss4j.common.ext.WSSecurityException;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.apache.xml.security.c14n.Canonicalizer;
import org.apache.xml.security.encryption.EncryptedData;
import org.apache.xml.security.encryption.EncryptedKey;
import org.apache.xml.security.encryption.XMLCipher;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.KeyInfo;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import org.apache.xml.security.signature.ObjectContainer;
import org.apache.xml.security.signature.SignatureProperties;
import org.apache.xml.security.signature.SignatureProperty;
import org.apache.xml.security.signature.SignedInfo;
import org.apache.xml.security.signature.XMLSignature;
import org.apache.xml.security.signature.XMLSignatureException;
import org.apache.xml.security.transforms.Transforms;
import org.apache.xml.security.transforms.params.XPathContainer;
import org.apache.xml.security.utils.Constants;
import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.utils.EncryptionConstants;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.fasterxml.jackson.databind.ObjectMapper;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.pki.utils.X509CertificateInfoExtractor;
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.exception.CertificateNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.vo.EncryptionPartVO;
import hk.gov.gcis.rm.keyservice.vo.XMLSignatureDocumentVO;

/**
 * Contains methods for PKI related operations.<br/>
 * <br/>
 * Operation mode: Online/ Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.53  2016/08/03 09:22:29  marcus
 * <br/>Close output stream after use
 * <br/>
 * <br/>Revision 1.52  2015/05/19 13:00:09  lawman
 * <br/>use SHA256 if possible
 * <br/>
 * <br/>Revision 1.51  2014/10/10 08:35:51  kai
 * <br/>The new XML Security library does not resolve id attributes automatically.
 * <br/>
 * <br/>Revision 1.50  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.49  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.48  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.47  2008/02/04 06:56:00  gary
 * <br/>Read the runtime properties from the EJB and mergie with the supplied properties.
 * <br/>This allows common property such as proximity file to be read.
 * <br/>
 * <br/>Revision 1.46  2007/11/07 06:52:46  stanley
 * <br/>revise logDebug message and fix keystore cache mechanism
 * <br/>
 * <br/>Revision 1.45  2007/11/05 06:19:52  gary
 * <br/>Add debug log.
 * <br/>
 * <br/>Revision 1.44  2007/01/31 06:59:16  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.43  2006/12/27 09:47:12  gary
 * <br/>Fix typing mistake certificate.
 * <br/>
 * <br/>Revision 1.42  2006/12/27 06:22:33  gary
 * <br/>Add call by reference with weblogic.
 * <br/>
 * <br/>Revision 1.41  2006/11/06 07:20:22  gary
 * <br/>Update to RSA-OAEP by recommendation.
 * <br/>
 * <br/>Revision 1.40  2006/11/01 13:21:42  gary
 * <br/>Remove creation permission.
 * <br/>
 * <br/>Revision 1.39  2006/10/31 10:34:28  gary
 * <br/>Missing role
 * <br/>
 * <br/>Revision 1.38  2006/10/31 10:24:47  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.37  2006/10/27 11:02:05  gary
 * <br/>Add ejb reference.
 * <br/>
 * <br/>Revision 1.36  2006/10/25 07:29:01  gary
 * <br/>Add default algorithms if not specified.
 * <br/>
 * <br/>Revision 1.35  2006/10/25 07:02:01  gary
 * <br/>Add prameter driven to signature algorithm
 * <br/>
 * <br/>Revision 1.34  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.33  2006/10/20 11:02:44  gary
 * <br/>Improved exception handling.
 * <br/>
 * <br/>Revision 1.32  2006/10/03 09:17:27  gary
 * <br/>Add CRL method to Key Management Utility.
 * <br/>This allows web server to be located in another server than the app server.
 * <br/>
 * <br/>Revision 1.31  2006/09/07 07:50:00  gary
 * <br/>Overload verifySignatureXML for checking the certificate against DB of trusted keys/certs.
 * <br/>
 * <br/>Revision 1.30  2006/09/05 10:35:45  gary
 * <br/>Add optional actor
 * <br/>
 * <br/>Revision 1.29  2006/07/12 03:02:36  edmond
 * <br/>revise javadoc
 * <br/>
 * <br/>Revision 1.28  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.27  2006/06/29 11:54:20  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.25  2006/06/28 13:18:21  gary
 * <br/>Add error handling.
 * <br/>
 * <br/>Revision 1.24  2006/06/23 12:24:24  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.23  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.22  2006/06/15 04:23:41  gary
 * <br/>Fix error handling.
 * <br/>
 * <br/>Revision 1.21  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.20  2006/06/07 04:11:54  gary
 * <br/>Add verify signature without friendly alias.
 * <br/>
 * <br/>Revision 1.19  2006/06/05 02:57:14  gary
 * <br/>Bug fix
 * <br/>
 * <br/>Revision 1.18  2006/05/17 02:13:28  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateless(name="PKIUtil")
@TransactionAttribute(SUPPORTS)
@DenyAll
@SuppressWarnings("unchecked")
public class PKIUtilEJB extends EJBBase implements IPKIUtil, IPKIUtilLocal {

	@EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "KeyOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperationsLocal")
	private IKeyOperationsLocal keyOps;

	/**
	 * Default XML signature namespace prefix.
	 */
	public static final String DEFAULT_XML_SIGNATURE_NS_PREFIX = "ds";

	/**
	 * Default signature property timestamp prefix.
	 */
	public static final String DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX = "timestamp_";

	/**
	 * Default signature property timestamp reference prefix.
	 */
	public static final String DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_REF_PREFIX = "ref_";

	/**
	 * Key name separator.
	 */
	public static final String KEY_NAME_SEPARATOR = "@";

	private XPathFactory factory = XPathFactory.newInstance();
	private XPathExpression encryptedKeyX509PathExpression;

	@PostConstruct
	private void pc() {
		org.apache.xml.security.Init.init();
	}

	/**
	 * Sign an XML.
	 *
	 * @param friendlyAlias Friendly alias associated with a private key to sign with.
	 * @param xmlMessage XML document to sign
	 * @return Signed XML document
	 * @throws KeyServiceException exception in operation.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document signXML(String friendlyAlias, Document xmlMessage)
			throws KeyServiceException {
		return signXML(friendlyAlias, xmlMessage, null, null, null, null);
	}

	/**
	 * Sign an XML.
	 *
	 * @param friendlyAlias Friendly alias associated with a private key to sign with.
	 * @param xmlMessage XML document to sign
	 * @param signatureNSPrefix Signature namespace prefix.
	 * @param xPathMsgToSign The xpath evaluating to a node to be signed.
	 * @param signatureID Give the signature a unique identifier within the XML. ie. name the signer of signature.
	 * @param xPathSignatureDestination Xpath to the location of where the signature should be placed.
	 * @return Signed XML document
	 * @throws KeyServiceException exception in operation.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document signXML(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
			throws KeyServiceException {

		XMLSignatureDocumentVO xmlSigDocVO = signXMLWithCanonicalizedDataOutput(friendlyAlias, xmlMessage, signatureNSPrefix,
				xPathMsgToSign, signatureID, xPathSignatureDestination);
		return xmlSigDocVO.getXmlDocument();
	}

	/**
	 * Sign an XML document, returning the signature document value object such that
	 * the data can be given to client side for re-generation.
	 *
	 * @param friendlyAlias Friendly alias.
	 * @param xmlMessage XML document.
	 * @param signatureNSPrefix Prefix for xml signature name space.  Usually ds
	 * @param xPathMsgToSign This is the xpath evaluated to a node for which the XML should be signed
	 * @param signatureID A signature identifier string.  Typically to show whoever is the signer of this document.
	 * @param xPathSignatureDestination This is the xpath for where the signature should be placed.
	 * @return Value object containing data which client side should replace and regenerate the signature
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public XMLSignatureDocumentVO signXMLWithCanonicalizedDataOutput(String friendlyAlias, Document xmlMessage, String signatureNSPrefix, String xPathMsgToSign, String signatureID, String xPathSignatureDestination)
			throws KeyServiceException {

		/*
		 * StringBuffer sb = new StringBuffer("==>signXMLWithCanonicalizedDataOutput (")
     .append(friendlyAlias).append(",xmlMessage,")
     .append(signatureNSPrefix).append(",")
     .append(xPathMsgToSign).append(",")
     .append(signatureID).append(",")
     .append(xPathSignatureDestination).append(")");
     logDebug(sb.toString());
		 */
		XMLSignatureDocumentVO xmlSigDocVO = new XMLSignatureDocumentVO();
		String sigNSPrefix = null;

		try {
			Properties runtimeProps = getRuntimeProperties();
			String xmlHashAlgoURI = runtimeProps.getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_HASH_ALGORITHM_URI_PROPERTY_NAME);

			String xmlSigAlgoURI = runtimeProps.getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_SIGNATURE_ALGORITHM_URI_PROPERTY_NAME);

			///// DEFAULT HASH & SIGNATURE ALGORITHM IF NOT FOUND
			if (xmlHashAlgoURI == null || "".equals(xmlHashAlgoURI) || xmlSigAlgoURI == null || "".equals(xmlSigAlgoURI)) {
				xmlHashAlgoURI = MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256;
				xmlSigAlgoURI = XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA256;
			}

			if (signatureNSPrefix == null || "".equals(signatureNSPrefix)) {
				sigNSPrefix = PKIUtilEJB.DEFAULT_XML_SIGNATURE_NS_PREFIX;
			} else {
				sigNSPrefix = signatureNSPrefix;
			}

			Date today = new Date();

			ElementProxy.setDefaultPrefix(Constants.SignatureSpecNS, sigNSPrefix);

			//Grab the private key from key operations

			PrivateKey privateKey = (PrivateKey) keyOps.retrieveKey(friendlyAlias, today);

			//String baseURI = xmlMessage.getBaseURI();
			String baseURI = null;

			//Create an XML Signature object from the document, BaseURI and
			//signature algorithm (RSA/DSA)
			String privateKeyAlgorithm = privateKey.getAlgorithm();
			XMLSignature sig = null;
			if (privateKeyAlgorithm != null && "RSA".equals(privateKeyAlgorithm.toUpperCase())) {
				sig = new XMLSignature(xmlMessage, baseURI, xmlSigAlgoURI);
			} else if (privateKeyAlgorithm != null && "DSA".equals(privateKeyAlgorithm.toUpperCase())) {
				sig = new XMLSignature(xmlMessage, baseURI, XMLSignature.ALGO_ID_SIGNATURE_DSA);
			} else {
				throw new XMLSecurityException("privateKeyAlgorithm is null");
			}

			if (signatureID != null) {
				sig.setId(signatureID);
			} //set signature ID

			//Append the signature element to the root element before signing because
			//this is going to be an enveloped signature.
			//This means the signature is going to be enveloped by the document.

			Element secuBlock = null; //use XPath to retrieve the xPathSignatureDestination
			if (xPathSignatureDestination != null) {
                //NodeList secuBlockTemp = XPathAPI.selectNodeList(xmlMessage, xPathSignatureDestination);
                Optional<NodeList> secuBlockTempOpt = SimpleXPathUtils.selectNodeList(xmlMessage, xPathSignatureDestination);
				secuBlock = (Element) secuBlockTempOpt.orElseThrow(() -> new XPathExpressionException("Signature tag cannot be found. xpath:" +
                                                                                                      xPathSignatureDestination))
                                                      .item(0);
				secuBlock.appendChild(sig.getElement());
                
			} else {
				xmlMessage.getDocumentElement().appendChild(sig.getElement());
			}

			//create the transforms object for the Document/Reference
			Transforms transforms = new Transforms(xmlMessage);

			if (xPathMsgToSign != null) {
				XPathContainer xpath = new XPathContainer(xmlMessage);
				xpath.setXPathNamespaceContext(sigNSPrefix, Constants.SignatureSpecNS);
				xpath.setXPath("\n" + xPathMsgToSign + "\n");
				transforms.addTransform(Transforms.TRANSFORM_XPATH, xpath.getElementPlusReturns());
				sig.addDocument("", transforms, xmlHashAlgoURI);
			} else {
				//First we have to strip away the signature element (it's not part of the
				//signature calculations). The enveloped transform can be used for this.
				transforms.addTransform(Transforms.TRANSFORM_ENVELOPED_SIGNATURE);
				//Part of the signature element needs to be canonicalized. It is a kind
				//of normalizing algorithm for XML. For more information please take a
				//look at the W3C XML Digital Signature webpage.
				transforms.addTransform(Transforms.TRANSFORM_C14N_WITH_COMMENTS);
				//Add the above Document/Reference
				sig.addDocument("", transforms, xmlHashAlgoURI);
			}

			//Add in the KeyInfo for the certificate that we used the private key of
			X509Certificate cert = (X509Certificate) keyOps.retrieveCert(friendlyAlias, today);
			sig.addKeyInfo(cert);

			//Adding timestamp as signature property, only if signature ID is not null
			if (signatureID != null) {
				String timestampID = DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_PREFIX + signatureID;
				String referenceID = DEFAULT_SIGNATURE_PROPERTY_TIMESTAMP_REF_PREFIX + timestampID;
				String target = "#" + referenceID;
				String uriTarget = "#" + timestampID;

				SignatureProperty timestampSigProp = new SignatureProperty(xmlMessage, target, timestampID);

				String signDatetime = DatetimeUtils.formatDate(today, DatetimeUtils.CLIENT_DATE_FORMAT_WITH_SECOND);

				timestampSigProp.getElement().appendChild(xmlMessage.createTextNode(signDatetime));
				SignatureProperties sigProps = new SignatureProperties(xmlMessage);
				sigProps.addSignatureProperty(timestampSigProp);

				ObjectContainer objCon = new ObjectContainer(xmlMessage);
				objCon.appendChild(sigProps.getElement());
				sig.appendObject(objCon);

				Transforms transform4Timestamp = new Transforms(xmlMessage);
				transform4Timestamp.addTransform(Transforms.TRANSFORM_ENVELOPED_SIGNATURE);
				transform4Timestamp.addTransform(Transforms.TRANSFORM_C14N_WITH_COMMENTS);
				sig.addDocument(uriTarget, transform4Timestamp, xmlHashAlgoURI, referenceID, //reference id
						null//optional MIME reference type
						);

				//Canonicalize the signature property
				Canonicalizer c14nWithComments = Canonicalizer.getInstance(Canonicalizer.ALGO_ID_C14N_WITH_COMMENTS);
				try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
					c14nWithComments.canonicalizeSubtree(timestampSigProp.getElement(), byteArrayOutputStream);
					xmlSigDocVO.setCanonicalizedTimestamp(new String(BASE64Coder.encode(byteArrayOutputStream.toByteArray())));
					SimpleDateFormat sdf = new SimpleDateFormat(DatetimeUtils.CLIENT_DATE_FORMAT_WITH_SECOND);
					xmlSigDocVO.setSignatureTimestamp(sdf.parse(signDatetime));
				} catch (ParseException e) {
					throw new KeyServiceException("ParseException while formatting signature date.", e);
				}
			}

			//logDebug("Start signing");
			sig.sign(privateKey);
			//logDebug("Finished signing");

			//Returning signing content
			SignedInfo signedInfo = sig.getSignedInfo();
			byte[] signedInfoBytes = signedInfo.getCanonicalizedOctetStream();

			xmlSigDocVO.setXmlDocument(xmlMessage);
			xmlSigDocVO.setCanonicalizedSignedInfo(new String(BASE64Coder.encode(signedInfoBytes)));

			//dumpDocumentToFile(xmlMessage, "/u01/app/rm/sig.xml");
		} catch (XMLSecurityException e) {
			logError("signXMLWithCanonicalizedDataOutput", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XMLSecurityException", e);
            
		} catch (KeyStoreException e) {
			logError("signXMLWithCanonicalizedDataOutput", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "KeyStoreException", e);
                
        } catch (XPathExpressionException e) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XPathExpressionException", e);
            
        } catch (IOException e) {
			logError("signXMLWithCanonicalizedDataOutput", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "IOException", e);
		}
		return xmlSigDocVO;
	}

	/**
	 * Sign a message using friendly alias as key identifier, given signature algorithm.
	 *
	 * @param friendlyAlias Friendly alias.
	 * @param message Message to be signed.
	 * @param signatureAlgorithm SHA256WithRSA,...  Will use default signature algorithm if null.
	 * @return signature bytes
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public byte[] sign(String friendlyAlias, String message, String signatureAlgorithm)
			throws KeyServiceException {

		if (friendlyAlias == null || "".equals(friendlyAlias)) {
			throw new KeyServiceException("friendly alias not specified");
		}
		if (message == null) {
			throw new KeyServiceException("message not specified");
		}

		Signature sig = null;
		Key privateKey = null;
		try {
			Date today = new Date();
			privateKey = keyOps.retrieveKey(friendlyAlias, today);

			if (signatureAlgorithm == null || "".equals(signatureAlgorithm)) {
				signatureAlgorithm = this.getDefaultSignatureAlgorithm(privateKey);
			}
			sig = Signature.getInstance(signatureAlgorithm);

			sig.initSign( (PrivateKey) privateKey);
			byte[] bytes = message.getBytes(PKIUtil.DEFAULT_ENCODING);
			sig.update(bytes);
			return sig.sign();
		} catch (KeyStoreException e) {
			logError("sign", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "KeyStoreException", e);
		} catch (InvalidKeyException e) {
			logError("sign", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "InvalidKeyException", e);
		} catch (SignatureException e) {
			logError("sign", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "SignatureException", e);
		} catch (NoSuchAlgorithmException e) {
			logError("sign", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "NoSuchAlgorithmException", e);
		} catch (UnsupportedEncodingException e) {
			logError("sign", e);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "UnsupportedEncodingException", e);
		}
	}
	
	/**
	 * Use JOSE JWS to sign a message using friendly alias as key identifier.
	 * @deprecated Replaced by signWithJWS(String friendlyAlias, byte[] contentToBeSigned, String contentType) to align method names
	 * @param friendlyAlias Friendly alias
	 * @param contentToBeSigned content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Map<String,Object> signUsingJasonWebSignature(String friendlyAlias, byte[] contentToBeSigned, String contentType) throws KeyServiceException {
		return signWithJWS(friendlyAlias, contentToBeSigned, contentType);
	}
	
	/**
	 * Use JWS to sign a message using friendly alias as key identifier, content and contentType.
	 * @param friendlyAlias Friendly alias
	 * @param content content to be signed
	 * @param contentType content type
	 * @return map containing signed content and cert info
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Map<String,Object> signWithJWS(String friendlyAlias, byte[] content, String contentType) throws KeyServiceException {
		return signWithJWS(friendlyAlias, content, contentType, SerializeMode.LEGACY_JJWT_0_11_5);
	}

    /**
     * Use JWS to sign a message using friendly alias as key identifier, content and contentType.
     * @param friendlyAlias Friendly alias
     * @param content content to be signed
     * @param contentType content type
     * @param mode serialize mode to manipulate the content of JWT
     * @return map containing signed content and cert info
     * @throws KeyServiceException
     */
    @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
    public Map<String,Object> signWithJWS(String friendlyAlias, byte[] content, String contentType, SerializeMode mode) throws KeyServiceException {

        Map<String,Object> returnMap = new HashMap<String,Object>();
        String signedContent = null;

        if (friendlyAlias == null || "".equals(friendlyAlias)) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "friendly alias not specified");
        }
        if (content == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "content to be signed not specified");
        }

        PrivateKey privateKey = null;
        try {
            Date today = new Date();
            privateKey = (PrivateKey) keyOps.retrieveKey(friendlyAlias, today);

            X509Certificate cert = (X509Certificate) keyOps.retrieveCert(friendlyAlias, today);

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = mapper.readValue(new String(content, PKIUtil.DEFAULT_ENCODING), Map.class);

            logDebug("JWT serialization mode: %s".formatted(mode));
            Serializer<Map<String, ?>> serializer = JJWTHeaderHelper.getSerializer(mode);
            signedContent = Jwts.builder()
                                .issuedAt(today)
                                .json(serializer)
                                .header().x509Chain(Collections.singletonList(cert)).and()
                                .header().contentType(contentType).and()
                                .claims().add(map).and()
                                .signWith(privateKey)
                                .compact();

            returnMap.put(SIGNING_CERT, cert);
            returnMap.put(SIGNED_CONTENT, signedContent);
            returnMap.put(SIGNED_DATE, today);
        }
        catch (Exception e) {
            logError("signUsingJasonWebSignature Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Exception", e);
        }

        return returnMap;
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
	 * @return true if signature is ok, fal otherwise.
	 *
	 * @throws KeyServiceException exception in operation.
	 * @throws CertificateNotFoundException if the certificate(s) in the XML is not available in Key Management Utility
	 *                                      and the verifyTrustedCertificate flag is set to true.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifySignatureJWS(String jws, String signatureID, Boolean verifyTrustedCertificate) throws KeyServiceException {
        Jws<byte[]> jwsWrapper;
        X509Certificate x509Cert;
        try {
            logDebug("calling new JJWT APIs");
            jwsWrapper = Jwts.parser()
                             .keyLocator(JJWTHeaderHelper.getJwsKeyLocator())
                             .build()
                             .parseSignedContent(jws);
            x509Cert = jwsWrapper.getHeader().getX509Chain().get(0);

        } catch (Exception e) {
			logError("Signature verification failed", e);
			return false;
		}
		logDebug("Signature verification successful");

		String cty = (String) jwsWrapper.getHeader().get("cty");
		if (!MediaType.APPLICATION_JSON.contains(cty)) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "JWT content was not of type " + MediaType.APPLICATION_JSON);
		}

        if (verifyTrustedCertificate) {
			return verifySignatureCert(x509Cert);
		}
		return true;
	}
	
	/**
	 * Use JWS to sign a message using a friendly alias as key identifier, headerMap and contentMap.
	 * @param friendlyAlias Friendly alias
	 * @param headerMap The header key/value pairs to be used for JWS. Can be null. No need to pass in the "alg" header, it will be set automatically. 
	 * @param contentMap The key/value pairs used to build the JSON payload. Must not be null.
	 * @return map containing the cert, signed content (full JWS), JWS header, JWS payload, JWS signature and signing date
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
			Map<String, Object> contentMap) throws KeyServiceException {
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
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
			Map<String, Object> contentMap, Integer kidRadix) throws KeyServiceException {
        return signWithJWS(friendlyAlias, headerMap, contentMap, kidRadix, SerializeMode.LEGACY_JJWT_0_11_5);
	}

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
    @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
    public Map<String, Object> signWithJWS(String friendlyAlias, Map<String, Object> headerMap,
                                           Map<String, Object> contentMap, Integer kidRadix, SerializeMode mode) throws KeyServiceException {

        Map<String, Object> returnMap = new HashMap<>();

        if (friendlyAlias == null || "".equals(friendlyAlias)) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "friendly alias not specified");
        }
        if (headerMap == null) {
            headerMap = new HashMap<String, Object>();// basic headers will be set during signing
        }
        if (contentMap == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "contentMap not specified");
        }

        PrivateKey privateKey = null;
        try {
            Date today = new Date();
            privateKey = (PrivateKey) keyOps.retrieveKey(friendlyAlias, today);

            X509Certificate cert = (X509Certificate) keyOps.retrieveCert(friendlyAlias, today);

            if(kidRadix!=null&&!headerMap.containsKey(JwsHeader.KEY_ID)) {
                headerMap.put(JwsHeader.KEY_ID, cert.getSerialNumber().toString(kidRadix));
            }

            logDebug("JWT serialization mode: %s".formatted(mode));
            Serializer<Map<String, ?>> serializer = JJWTHeaderHelper.getSerializer(mode);
            String signedContent = Jwts.builder()
                                       .json(serializer)
                                       .header().add(headerMap).and()
                                       .claims().add(contentMap).and()
                                       .signWith(privateKey)
                                       .compact();

            returnMap.put(SIGNING_CERT, cert);
            returnMap.put(SIGNED_CONTENT, signedContent);
            StringTokenizer result = new StringTokenizer(signedContent, ".");
            returnMap.put(JWS_HEADER, result.hasMoreTokens() ? result.nextToken() : "");
            returnMap.put(JWS_PAYLOAD, result.hasMoreTokens() ? result.nextToken() : "");
            returnMap.put(JWS_SIGNATURE, result.hasMoreTokens() ? result.nextToken() : "");
            returnMap.put(SIGNED_DATE, today);
        } catch (Exception e) {
            logError("signWithJWS Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "signWithJWS Exception", e);
        }

        return returnMap;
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
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix) throws KeyServiceException {
		return verifyDetachedJWS(friendlyAlias, jwsWithoutPayload, jwsPayload, kidRadix, Collections.EMPTY_LIST);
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
    @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
    public boolean verifyDetachedJWS(String friendlyAlias, String jwsWithoutPayload, String jwsPayload, Integer kidRadix,
                                     List<String> critHeaders) throws KeyServiceException {

        if (friendlyAlias == null || "".equals(friendlyAlias)) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "friendly alias not specified");
        }
        if (jwsWithoutPayload == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "jwsWithoutPayload not specified");
        }
        if (jwsPayload == null) {
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "jwsPayloads not specified");
        }

        try {
            String encodedJwsPayload = new String(org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(jwsPayload.getBytes(PKIUtil.DEFAULT_ENCODING)), PKIUtil.DEFAULT_ENCODING);
            int headerEnd = jwsWithoutPayload.indexOf(".")+1;
            String encodedJWT = jwsWithoutPayload.substring(0, headerEnd)+encodedJwsPayload+jwsWithoutPayload.substring(headerEnd);

            try {
                logDebug("JWT critical headers: %s".formatted(critHeaders));
                Jwts.parser()
                    .keyLocator(new PKIUtilSigningKeyLocator(friendlyAlias, kidRadix))
                    .critical().add(critHeaders).and()
                    .build()
                    .parse(encodedJWT);
            }
            catch (Exception e) {
                //if jwsWithoutPayload is already encoded (and payload thus encoded twice), a misleading error is thrown:
                //java.lang.IllegalArgumentException: The default resolveSigningKey(JwsHeader, String) implementation cannot be used for asymmetric key algorithms (RSA, Elliptic Curve)
                logError("Signature verification failed with encodedJWT:\n"+encodedJWT, e);
                return false;
            }
        }
        catch (Exception e) {
            logError("verifyDetachedJWS Exception", e);
            throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "verifyDetachedJWS Exception", e);
        }
        logDebug("Signature verification successful");
        return true;
    }

	/**
	 * Encrypts an XML portion given the xPath.
	 *
	 * @param friendlyAlias The friendly alias to a key/ certificate for the encryption
	 * @param xmlMessage XML document
	 * @param xPath The xPath evaluate to a node of the XML to encrypt. (single node only)
	 * @return Original XML document with the given node encrypted.
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document encryptXML(String friendlyAlias, Document xmlMessage, String xPath)
			throws KeyServiceException {

		Properties runtimeProperties = null;
		try {
			runtimeProperties = getRuntimeProperties();
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Unable to load runtime properties.", e);
		}

		String dataEncAlgoName = runtimeProperties.getProperty(
				hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_NAME_PROPERTY_NAME);
		String dataEncKeySize = runtimeProperties.getProperty(
				hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_DATA_ENCRYPTION_KEY_SIZE_PROPERTY_NAME);

		String dataEncAlgoURI = runtimeProperties.getProperty(
				hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_URI_PROPERTY_NAME);

		String keyEncAlgoURI = runtimeProperties.getProperty(
				hk.gov.gcis.rm.keyservice.common.Constants.DEFAULT_XML_KEY_ENCRYPTION_ALGORITHM_URI_PROPERTY_NAME);

		//DEFAULT SET OF ALGORITHMS FOR XML ENCRYPTION IF NOT SPECIFIED.
		if (dataEncAlgoName == null || "".equals(dataEncAlgoName) || dataEncKeySize == null || "".equals(dataEncKeySize)
				|| dataEncAlgoURI == null || "".equals(dataEncAlgoURI) || keyEncAlgoURI == null || "".equals(keyEncAlgoURI)) {
			dataEncAlgoName = "aes";
			dataEncKeySize = "128";
			dataEncAlgoURI = XMLCipher.AES_128;
			keyEncAlgoURI = XMLCipher.RSA_OAEP;
		}

		try {
			//Generate a data encryption key randomly
			Date today = new Date();
			SecretKey dataEncKey = generateDataEncryptionKey(dataEncAlgoName, Integer.parseInt(dataEncKeySize));

			//Use public key to encrypt
			Certificate cert = keyOps.retrieveCert(friendlyAlias, today);
			if (cert == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_NO_CERT_FOUND,
						"No certificate had been found for friendlyAlias:" + friendlyAlias + " date:" + today.toString(), null,
						new Object[] {friendlyAlias, today});
			}

			if (!"RSA".equals(cert.getPublicKey().getAlgorithm())) {
				logError("Unsupported algorithm for encryptXML. algorithm:" + cert.getPublicKey().getAlgorithm());
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"Unsupported algorithm for encryptXML. algorithm:" + cert.getPublicKey().getAlgorithm());
			}

			Key keyEnc_dataEncKey = cert.getPublicKey();

			//This step encryptes the randomly generated data encryption key (dataEncKey)
			//using the given friendlyAlias
			XMLCipher keyCipher = XMLCipher.getInstance(keyEncAlgoURI);
			keyCipher.init(XMLCipher.WRAP_MODE, keyEnc_dataEncKey);
			EncryptedKey encryptedKey = keyCipher.encryptKey(xmlMessage, dataEncKey);

			/*
			 * //Enable this section for key info inside encrypted key
       //Put information into the encrypted key
       KeyInfo keyInfoForEncryptedKey = new KeyInfo(xmlMessage);
       //Give name to the encrypted key
       keyInfoForEncryptedKey.addKeyName(friendlyAlias);

       //Give cert to the encrypted key
       X509Certificate x509Cert = (X509Certificate)cert;
       X509Data x509data = new X509Data(xmlMessage);
       x509data.addCertificate(x509Cert);
       keyInfoForEncryptedKey.add(x509data);
       encryptedKey.setKeyInfo(keyInfoForEncryptedKey);
			 */

			XMLCipher xmlCipher = XMLCipher.getInstance(dataEncAlgoURI);
			xmlCipher.init(XMLCipher.ENCRYPT_MODE, dataEncKey);

			//Setting keyinfo inside the encrypted data being prepared.
			EncryptedData encryptedData = xmlCipher.getEncryptedData();
			KeyInfo keyInfo = new KeyInfo(xmlMessage);
			keyInfo.add(encryptedKey);
			keyInfo.addKeyName(friendlyAlias + KEY_NAME_SEPARATOR + today.getTime());

			encryptedData.setKeyInfo(keyInfo);

			//Retrieve the element that requires to be encrypted through XPath
			Element elementToEncrypt = null;
			//if (!xmlMessage.getImplementation().hasFeature("XPath", "3.0")) {
			//throw new XMLEncryptionException("XPath 3.0 is not supported.");
			//}
			XPathContainer xpath = new XPathContainer(xmlMessage);
			xpath.setXPath("\n" + xPath + "\n");

			Optional<NodeList> encryptingElementOpt = SimpleXPathUtils.selectNodeList(xmlMessage, xPath);
			if (encryptingElementOpt.isEmpty() || encryptingElementOpt.get().getLength() == 0) {
				throw new KeyServiceException("No element for encryption was found in xpath:" + xPath);
			}

			elementToEncrypt = (Element) encryptingElementOpt.get().item(0);

			xmlCipher.doFinal(xmlMessage, elementToEncrypt, true);

			//outputDocToFile(xmlMessage, "/encrypted.xml");
			//this.dumpDocumentToFile(xmlMessage,"/u01/app/rm/encrypted.xml");
		} catch (Exception e) {
			throw new KeyServiceException(e.getClass().getName(), e);
		}
		return xmlMessage;
	}

	/**
	 * Decrypt a XML.
	 *
	 * @param friendlyAlias Friendly alias which the XML was encrypted with.  If null, the program will try to find automatically.
	 * @param xmlMessage XML document
	 * @param forDate Date which the document was encrypted.  If null, the program will try to find automatically.
	 * @return decrypted XML document
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document decryptXML(String friendlyAlias, Document xmlMessage, Date forDate)
			throws KeyServiceException {

		try {

			/*
			 * Load the key to be used for decrypting the xml data
			 * encryption key.
			 */
			Key kek = null;

			if (friendlyAlias == null || "".equals(friendlyAlias) || forDate == null) {
				kek = loadKeyEncryptionKeyFromDocument(xmlMessage);
			} else {
				kek = loadKey(friendlyAlias, forDate);
			}

			XMLCipher xmlCipher = XMLCipher.getInstance();

			NodeList encryptedDataList = xmlMessage.getDocumentElement().getElementsByTagNameNS(EncryptionConstants.EncryptionSpecNS,
					EncryptionConstants._TAG_ENCRYPTEDDATA);

			while (encryptedDataList.getLength() > 0) {
				//The key to be used for decrypting xml data would be obtained
				//from the keyinfo of the EncrypteData using the kek.
				xmlCipher.init(XMLCipher.DECRYPT_MODE, null);
				xmlCipher.setKEK(kek);

				logInfo("Cipher nodes to proces:" + encryptedDataList.getLength());
				Element encryptedDataElement = (Element) encryptedDataList.item(0);

				xmlCipher.doFinal(xmlMessage, encryptedDataElement);

				encryptedDataList = xmlMessage.getElementsByTagNameNS(EncryptionConstants.EncryptionSpecNS,
						EncryptionConstants._TAG_ENCRYPTEDDATA);
			}

			//dumpDocumentToFile(xmlMessage, "/u01/app/rm/decrypted.xml");

			return xmlMessage;
		} catch (Exception e) {
			throw new KeyServiceException(e.getClass().getName(), e);
		}
	}

	/**
	 * Add a WSS X509 certificate header.
	 *
	 * @param soapXMLDocument SOAP XML Document.
	 * @param friendlyAlias Friendly alias
	 * @param propertiesMap Properties
	 * @return XML Document.
	 * @throws KeyServiceException
	 * @throws SOAPException
	 *
	 * @see KeyOperationsEJB#addWssX509CertHeader(Document, String, Properties)
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document addWssX509CertHeader(Document soapXMLDocument, String friendlyAlias, Properties propertiesMap)
			throws KeyServiceException, SOAPException {
		return keyOps.addWssX509CertHeader(soapXMLDocument, friendlyAlias, propertiesMap);
	}

	/**
	 * Sign a SOAP message using WSS X509 authentication method.
	 *
	 * @param soapXMLDocument SOAP XML Document
	 * @param friendlyAlias friendly alias
	 * @param timestamp whether the timestamp is added to SOAPMessage
	 * @param duration if include timestamp, the expiry duration in seconds
	 * @param actor the actor of wss security header
	 * @return the SOAPMessage with Wss X.509 token
	 *
	 * @see KeyOperationsEJB#signSOAPMessageWithWssX509(Document, String, Boolean, Integer, String)
	 * @throws KeyServiceException exception in operation.
	 * @throws SOAPException exception from SOAP.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document signSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, Boolean timestamp, Integer duration, String actor)
			throws KeyServiceException, SOAPException {
		return keyOps.signSOAPMessageWithWssX509(soapXMLDocument, friendlyAlias, timestamp, duration, actor);
	}

	/**
	 * Verifies a SOAP message signed by WSS X509 certificate header.
	 *
	 * @param soapXMLDocument the SOAPMessage to be verified
	 * @param actor SOAP actor
	 * @throws KeyServiceException No exception thrown if the message verifies correctly.
	 * @throws SOAPException No exception thrown if the message verifies correctly.
	 * @throws WSSecurityException No exception thrown if the message verifies correctly.
	 * @see KeyOperationsEJB#verifySOAPMessageWithWssX509(Document, String)
	 *
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public void verifySOAPMessageWithWssX509(Document soapXMLDocument, String actor)
			throws KeyServiceException, SOAPException, WSSecurityException {
		keyOps.verifySOAPMessageWithWssX509(soapXMLDocument, actor);
	}

	/**
	 * Encrypt a SOAP document.
	 *
	 * @param soapXMLDocument the SOAPMessage to encrypt
	 * @param friendlyAlias the friendly alias to the certificate for encryption
	 * @param encryptionParts A collection of org.apache.ws.security.WSEncryptionPart
	 *                        containing the parts to be encrypted
	 * @param actor SOAP actor.
	 * @return the Message with Wss X.509 token
	 *
	 * @see KeyOperationsEJB#encryptSOAPMessageWithWssX509(Document, String, EncryptionPartVO[], String)
	 * @throws Exception exception in operation.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document encryptSOAPMessageWithWssX509(Document soapXMLDocument, String friendlyAlias, EncryptionPartVO[] encryptionParts, String actor)
			throws Exception {
		Document xmlSOAPDoc = keyOps.encryptSOAPMessageWithWssX509(soapXMLDocument, friendlyAlias, encryptionParts, actor);
		//FileWriter fwAfter = new FileWriter("/u01/app/rm/AfterEncryptionRSAv15-PKIUtilEJB.xml");
		//org.apache.axis.utils.XMLUtils.PrettyElementToWriter( xmlSOAPDoc.getDocumentElement(), fwAfter);
		//fwAfter.close();

		return xmlSOAPDoc;
	}

	/**
	 * Decrypt a SOAP document. Only X509IssuerSerial is supported.
	 *
	 * @param soapXMLDocument SOAP XML Document
	 * @param actor SOAP actor
	 * @return Decrypted SOAP XML Document
	 * @throws KeyServiceException
	 * @see KeyOperationsEJB#decryptSOAPMessageWithWssX509(Document, String)
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document decryptSOAPMessageWithWssX509(Document soapXMLDocument, String actor)
			throws KeyServiceException {
		return keyOps.decryptSOAPMessageWithWssX509(soapXMLDocument, actor);
	}

	/**
	 * Only X509IssuerSerial is supported.  This method is capable of both verifying the signature of soap header
	 * and decryption.
	 *
	 * @param soapXMLDocument SOAP XML Document
	 * @throws KeyServiceException
	 * @throws WSSecurityException
	 * @see KeyOperationsEJB#processWssSecurityHeaders(Document)
	 * @return Decrypted (if originally encrypted) and verified SOAP XML document.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document processWssSecurityHeaders(Document soapXMLDocument)
			throws WSSecurityException, KeyServiceException {
		return keyOps.processWssSecurityHeaders(soapXMLDocument);
	}

	/**
	 * Uses SSL client authentication to send a soap message.
	 * This method is INCOMPATIBLE with addWssX509CertHeader.
	 * Either this or the addWssX509CertHeader can be used, not both.
	 *
	 * @param requestMsg Request SOAP XML Document.
	 * @param endpoint EGIS end point.
	 * @param timeout Time out duration.
	 * @param prop Runtime properties or additional properties.
	 * @param friendlyAlias Friendly alias.
	 * @return XML Document
	 * @throws SOAPException
	 * @throws KeyServiceException
	 *
	 * @see KeyOperationsEJB#sendMessageWithSSLClientX509Cert(Document, String, Integer, Properties, String)
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public Document sendMessageWithSSLClientX509Cert(Document requestMsg, String endpoint, Integer timeout, Properties prop, String friendlyAlias)
			throws SOAPException, KeyServiceException {
		return keyOps.sendMessageWithSSLClientX509Cert(requestMsg, endpoint, timeout, prop, friendlyAlias);
	}

	/**
	 * Verifies a signature using the certificate associated with the friendly alias.
	 *
	 * @param friendlyAlias Friendly alias associated with the certificate of signature
	 * @param signature signature bytes
	 * @param forDate Date the signature was generated
	 * @param signatureAlgorithm Signing algorithm
	 * @return true if correct, false otherwise.
	 * @throws KeyServiceException exception in operation.
	 * @throws KeyStoreException exception in keystore.
	 * @throws NoSuchAlgorithmException Invalid signature algorithm.
	 *
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifySignature(String friendlyAlias, byte[] signature, Date forDate, String signatureAlgorithm)
			throws KeyServiceException, KeyStoreException, NoSuchAlgorithmException {
		Certificate cert = keyOps.retrieveCert(friendlyAlias, forDate);
		if (signatureAlgorithm == null || "".equals(signatureAlgorithm)) {
			Key key = cert.getPublicKey();
			signatureAlgorithm = this.getDefaultSignatureAlgorithm(key);
		}

		try {
			Signature sig = Signature.getInstance(signatureAlgorithm);
			sig.initVerify(cert);
			return sig.verify(signature);
		} catch (SignatureException e) {
			logError("verifySignature:", e);
			throw new KeyServiceException("SignatureException", e);
		} catch (InvalidKeyException e) {
			logError("verifySignature:", e);
			throw new KeyServiceException("InvalidKeyException", e);
		}
	}

	/**
	 * Verify the signature in a XML.
	 *
	 * @deprecated Replaced by verifySignatureXML(Document, String, Boolean).  It is no longer required
	 *             to specify the friendlyAlias and forDate when verifying an XML.
	 *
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
	 *                      If null value is given, all signatures within the XML will be verified.
	 *
	 * @return true if signature is ok, false otherwise.
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifySignatureXML(String friendlyAlias, Document xmlMessage, Date forDate, String signatureID)
			throws KeyServiceException {
		return verifySignatureXML(friendlyAlias, xmlMessage, forDate, signatureID, Boolean.FALSE);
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
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifySignatureXML(Document xmlMessage, String signatureID, Boolean verifyTrustedCertificate)
			throws KeyServiceException {
		return verifySignatureXML(null, xmlMessage, null, signatureID, verifyTrustedCertificate);
	}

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
	 * @param props Other runtime properties required for Scopes or PKI.  This properties will be merged, and may be overridden by the runtime properties found in the EJB.
	 * @param waitMode W = wait for up to date, P = use previous CRL, R = withdraw
	 * @param signReply Y = sign reply, N = no sign reply
	 * @return CRLCheckingResponse see Scopes PKI CRL for reference.
	 * @throws Exception exception in operation.
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public CRLCheckingResponse checkCRL(Certificate certificate, String authenMethod, String authenFriendlyAlias, String trustFriendlyAlias, Properties props, String waitMode, String signReply)
			throws Exception {
		logInfo(
				"checkCRL using authenMehtod [" + authenMethod + " authenFriendlyAlias [" + authenFriendlyAlias + "] trustFriendlyAlias ["
						+ trustFriendlyAlias + "]");

		Properties combinedProperties = PropertiesUtils.combineProperties(props, getRuntimeProperties());

		PkiClient pkiClient = null;
		if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE.equals(authenMethod)
				|| hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFICATE.equals(authenMethod)) {
			pkiClient = keyOps.getSSLClientAuthenPkiClientWithFriendlyAlias(authenFriendlyAlias, trustFriendlyAlias,
					combinedProperties);
		} else if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE.equals(authenMethod)) {
			pkiClient = keyOps.getPkiClientWithFriendlyAlias(authenFriendlyAlias, trustFriendlyAlias, combinedProperties);
		}

		if (pkiClient == null) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Fail to generate client");
		}

		SOAPMessage message = pkiClient.createCheckCRLRequest(certificate, waitMode, signReply);

		//send the request to SCOPES
		try {
			SOAPMessage response = pkiClient.sendCheckCRLRequest(message);

			SOAPBody soapBody = response.getSOAPPart().getEnvelope().getBody();
			if (soapBody.hasFault()) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						soapBody.getFault().getFaultCode() + soapBody.getFault().getFaultString());
			}

			//verify response signature, if any
			if (!pkiClient.verifyCheckCRLResponse(response)) {
				throw new SignatureException("Invalid signature on the response of CRL checking!");
			}

			//parse the response
			CRLCheckingResponse result = pkiClient.getCheckCRLResponse(response);
			return result;
		} catch (Exception e) {
			//For debug
			logError("Error encountered in sending CRL", e);
			//logError("System properties:" + System.getProperties().toString());
			//logError("PkiClient properties:" + pkiClient.getProperties().toString());
			throw e;
		}
	}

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
     * @param props Other runtime properties required for Scopes or PKI.  This properties will be merged, and may be overridden by the runtime properties found in the EJB.
     * @param waitMode W = wait for up to date, P = use previous CRL, R = withdraw
     * @param signReply Y = sign reply, N = no sign reply
     * @return properties for RESTful client 
     * @throws Exception exception in operation.
     */
    @RolesAllowed({ "keyservice_readonly", "keyservice_admin", "keyservice_internal" })
    public Properties checkCRLUsingRestful(Certificate certificate, String authenMethod, String authenFriendlyAlias, String trustFriendlyAlias,
                                                    Properties props, String waitMode, String signReply) throws Exception {
        logInfo("checkCRLUsingRestful using authenMehtod [" + authenMethod + " authenFriendlyAlias [" + authenFriendlyAlias + "] trustFriendlyAlias [" +
                trustFriendlyAlias + "]");

        Properties prop = null;

        Properties combinedProperties = PropertiesUtils.combineProperties(props, getRuntimeProperties());
        if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE.equals(authenMethod) ||
            hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFICATE.equals(authenMethod)) {
            prop = keyOps.getSSLClientAuthPropWithFriendlyAlias(authenFriendlyAlias, trustFriendlyAlias, combinedProperties);

        } else if (hk.gov.gcis.rm.keyservice.common.Constants.CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE.equals(authenMethod)) {
            prop = keyOps.getPropWithFriendlyAlias(authenFriendlyAlias, trustFriendlyAlias, combinedProperties);
        }

        return prop;
    }

	/**
	 * Return the Key Management Utility default hash algorithm name.
	 *
	 * @return Hash algorithm name.
	 */
	@PermitAll
	public String getDefaultHashAlgorithm()
			throws KeyServiceException {
		try {
			return getRuntimeProperties().getProperty(hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}

	/**
	 * Return the Key Management Utility default password based encryption key factory algorithm.
	 * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
	 *
	 * @return Password based encryption key factory algorithm name.
	 */
	@PermitAll
	public String getDefaultPasswordBasedEncryptAlgorithm()
			throws KeyServiceException {
		try {
			return getRuntimeProperties().getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_ALGORITHM);
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}
	
	/**
	 * Return the Key Management Utility default password based encryption key factory salt.
	 * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
	 *
	 * @return Password based encryption key factory salt.
	 */
	@PermitAll
	public String getDefaultPasswordBasedEncryptSalt()
			throws KeyServiceException {
		try {
			return getRuntimeProperties().getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_SALT);
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}
	
	/**
	 * Return the Key Management Utility default password based encryption key factory iterations.
	 * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
	 *
	 * @return Password based encryption key factory iterations.
	 */
	@PermitAll
	public String getDefaultPasswordBasedEncryptIterations()
			throws KeyServiceException {
		try {
			return getRuntimeProperties().getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_ITERATIONS);
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}
	
	/**
	 * Return the Key Management Utility default password based encryption cipher algorithm.
	 * This string is suitable for Crypto.getAlgorithm( String ).  eg PBEWithHmacSHA256AndAES_256
	 *
	 * @return Password based encryption cipher algorithm name.
	 */
	@PermitAll
	public String getDefaultPasswordBasedEncryptCipherAlgorithm()
			throws KeyServiceException {
		try {
			return getRuntimeProperties().getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM);
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}

	private boolean verifySignatureXML(String friendlyAlias, Document xmlMessage, Date forDate, String signatureID, Boolean verifyTrustedCertificate)
			throws KeyServiceException {

		//dumpDocumentToFile(xmlMessage,"/u01/app/rm/signatureToVerify.xml");

		//NodeIterator nodeItor = null;
		NodeList signatureNodeList = null;
		Element sigElement = null;

		signatureNodeList = xmlMessage.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE);
		//Element nscontext = XMLUtils.createDSctx(xmlMessage, signatureNSPrefix,Constants.SignatureSpecNS);
		//NodeIterator nodeItor = XPathAPI.selectNodeIterator(xmlMessage,"//ds:Signature",nscontext);
		//nodeItor = XPathAPI.selectNodeIterator(xmlMessage,"//"+signatureNSPrefix+":Signature",nscontext);
		//sigElement = (Element) nodeItor.nextNode();

		if (signatureNodeList.getLength() == 0) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No signature element has been found.");
		}

		NodeList nodeList = xmlMessage.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATUREPROPERTY);
		for (int i = 0; i < nodeList.getLength(); i++) {
			((Element) nodeList.item(i)).setIdAttributeNS(null, Constants._ATT_ID, true);
		}

		boolean atLeast1SignatureExists = false;
		for (int i = 0; i < signatureNodeList.getLength(); i++) {
			sigElement = (Element) signatureNodeList.item(i);

			if (signatureID != null) {
				//if signature ID is given, only check this given signature id.
				String sigID = sigElement.getAttribute(Constants._ATT_ID);
				if (sigID == null || !sigID.equals(signatureID)) {
					continue;
				} //wrong signature ID found, skipping...
			} else {
				String sigID = sigElement.getAttribute(Constants._ATT_ID);
				logDebug("Checking signature ID:" + sigID);
			}

			atLeast1SignatureExists = true;
			//Single signature element
			//Element sigElement = (Element) XPathAPI.selectSingleNode(xmlMessage,
			//"//ds:Signature[1]", nscontext);
			if (!checkSignatureElement(xmlMessage, sigElement, friendlyAlias, forDate, Boolean.TRUE.equals(verifyTrustedCertificate))) {
				return false;
			}  //check next signature element
		}

		if (atLeast1SignatureExists) {
			return true;
		} else {
			throw new KeyServiceException("No signature element had been found. id:" + signatureID);
		}
	}

	private boolean checkSignatureElement(Document xmlMessage, Element sigElement, String friendlyAlias, Date forDate, boolean verifyTrustedCertificate)
			throws KeyServiceException {
		try {
			//XMLSignature signature = new XMLSignature(sigElement, xmlMessage.getBaseURI());
			XMLSignature signature = new XMLSignature(sigElement, null);

			//Add resolver if required
			//signature.addResourceResolver( ... );

			//Debug only
			//XMLUtils.outputDOMc14nWithComments(signature.getElement(), System.out);
			KeyInfo ki = signature.getKeyInfo();

			if (ki == null) {
				logError("Did not find a KeyInfo object, can't check signature");
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Did not find a KeyInfo object, can't check signature");
			}

			if (ki.containsX509Data()) {
				logInfo("Found X509Data element in the KeyInfo");
			}

			X509Certificate cert = signature.getKeyInfo().getX509Certificate();
			if (cert == null) {
				logError("Did not find a Certificate for signature verification.");
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Did not find a Certificate for signature verification.");
			}
			logDebug("Found cert:" + cert.getSubjectDN().getName());

			if (!signature.checkSignatureValue(cert)) {
				logError("Signature was incorrect against certificate.");
				return false; //verification failed
			}

			//Now check the cert is same as the one from friendlyAlias
			if (friendlyAlias != null && !"".equals(friendlyAlias) && forDate != null) {
				Certificate retrievedCert = keyOps.retrieveCert(friendlyAlias, forDate);
				//match the certificate from xml signature against the certificate found from
				//the key service.  return true if they are the same certificate.
				if (!cert.equals(retrievedCert)) {
					logError("Certificate from signature did not match against certificate from friendly alias.");
					return false; //verification failed
				}
				return true;
			} else {
				if (verifyTrustedCertificate) {
					X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(cert);
					try {
						Certificate retrievedCert = keyOps.retrieveCertByIssuerNameAndSerial(extractor.getIssuerDNName(), cert.getSerialNumber());
						//match the certificate from xml signature against the certificate found from
						//the key service.  return true if they are the same certificate.
						if (!cert.equals(retrievedCert)) {
							logError("Certificate from signature did not match against certificate from friendly alias.");
							return false; //verification failed
						}
						return true;
					} catch (KeyServiceException e) {
						if (ErrorCodes.ERROR_NO_CERT_FOUND.equals(e.getErrorCode())) {
							throw new KeyServiceException(
									"The certificate is not trusted.  IssuerName:" + extractor.getIssuerDNName() + " Serial No:"
											+ cert.getSerialNumber());
						}
						throw e;
					}
				}
				return true;
			}
		} catch (XMLSignatureException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XMLSignatureException", e);
		} catch (KeyResolverException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "KeyResolverException", e);
		} catch (XMLSecurityException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "XMLSecurityException", e);
		} catch (KeyStoreException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "KeyStoreException", e);
		}
	}
	
	/**
	 * Verify signature cert
	 * @param cert for verification
	 * @return whether cert could be verified
	 * @throws KeyServiceException
	 */
	@RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
	public boolean verifySignatureCert(X509Certificate cert) throws KeyServiceException {
		X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(cert);
		try {
			Certificate retrievedCert = keyOps.retrieveCertByIssuerNameAndSerial(extractor.getIssuerDNName(),
					cert.getSerialNumber());
			// match the certificate from xml signature against the certificate found from
			// the key service. return true if they are the same certificate.
			if (!cert.equals(retrievedCert)) {
				logError("Certificate from signature did not match against certificate from friendly alias.");
				return false; // verification failed
			}
			return true;
		} catch (KeyServiceException e) {
			if (ErrorCodes.ERROR_NO_CERT_FOUND.equals(e.getErrorCode())) {
				throw new KeyServiceException("The certificate is not trusted.  IssuerName:"
						+ extractor.getIssuerDNName() + " Serial No:" + cert.getSerialNumber());
			}
			throw e;
		}
	}

	/**
	 * Output a XML document in bytes.
	 *
	 * @param doc XML Document for output
	 * @return XML document in byte array.
	 */
	public byte[] outputDocument(Document doc) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		XMLUtils.outputDOMc14nWithComments(doc, baos);
		return baos.toByteArray();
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

	private void dumpDocumentToFile(Document doc, String filename) {
		FileOutputStream fos=null;
		try {
			fos = new FileOutputStream(filename);
			//System.out.println("dump document to:" + filename);
			XMLUtils.outputDOMc14nWithComments(doc, fos);

		} catch (Exception ignored) {
			logError("dumpDocumentToFile error", ignored);
		}finally{
			if(fos!=null){
				try {
					fos.close();
				} catch (IOException ignore) {}
			}
		}
	}

	private SecretKey generateDataEncryptionKey(String algorithm, int keySize)
			throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(algorithm);
		if (keySize != -1) {
			keyGenerator.init(keySize);
		} //auto
		return keyGenerator.generateKey();
	}

	private Key loadKey(String friendlyAlias, Date forDate)
			throws KeyStoreException {
		return keyOps.retrieveKey(friendlyAlias, forDate);
	}

	private Key loadKey(String issuerName, BigInteger serialNo)
			throws KeyStoreException {
		try {
			return keyOps.retrieveKeyByIssuerNameAndSerial(issuerName, serialNo);
		} catch (KeyServiceException e) {
			throw new KeyStoreException(e);
		}
	}

	private Key loadKeyEncryptionKeyFromDocument(Document xmlMessage)
			throws KeyServiceException, KeyStoreException {

		//Look for EncryptedKey/KeyInfo/X509Data/X509Certificate
		XPath xpath = factory.newXPath();
		xpath.setNamespaceContext(new DefaultNSContextImpl());

		try {
			if (encryptedKeyX509PathExpression == null) {
				encryptedKeyX509PathExpression = xpath.compile("//xenc:EncryptedKey/ds:KeyInfo/ds:X509Data/ds:X509Certificate");
			}
			NodeList encryptingCerts = (NodeList) encryptedKeyX509PathExpression.evaluate(xmlMessage, XPathConstants.NODESET);

			CertificateFactory certFact = CertificateFactory.getInstance("X509");
			for (int i = 0; i < encryptingCerts.getLength(); i++) {
				String cert = encryptingCerts.item(i).getTextContent();
				//resolve cert to issuer name serial
				X509Certificate x509Cert = (X509Certificate) certFact.generateCertificate(new ByteArrayInputStream(Base64.getDecoder().decode(cert)));
				String issuerName = x509Cert.getIssuerX500Principal().getName();
				BigInteger serialNo = x509Cert.getSerialNumber();
				return loadKey(issuerName, serialNo);
			}
		} catch (XPathExpressionException e1) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error resolving XPath");
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error resolving X509Certificate");
		}

		//EncryptedKey/KeyInfo/X509Data/X509Certificate was not found, look for KeyName instead
		Element rootElement = xmlMessage.getDocumentElement();
		NodeList nl = rootElement.getElementsByTagNameNS(Constants.SignatureSpecNS, "KeyName");
		if (nl.getLength() == 0) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No X509Certificate or KeyName found.");
		}

		for (int i = 0; i < nl.getLength(); i++) {
			String keyValue = nl.item(0).getFirstChild().getNodeValue();
			//Parse the separator
			int separator = keyValue.indexOf("@");
			if (separator == -1) {
				continue;
			}
			String friendlyAlias = keyValue.substring(0, separator);
			String encryptionDatetimeStr = keyValue.substring(separator + 1);
			Date encryptionDate = new Date(Long.parseLong(encryptionDatetimeStr));

			return loadKey(friendlyAlias, encryptionDate);
		}
		throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No X509Certificate or KeyName found.");
	}

	private class DefaultNSContextImpl implements NamespaceContext {

		public String getNamespaceURI(String arg0) {
			if ("ds".equals(arg0)) {
				return Constants.SignatureSpecNS;
			} else if ("xenc".equals(arg0)) {
				return EncryptionConstants.EncryptionSpecNS;
			} else {
				return null;
			}
		}

		public String getPrefix(String arg0) {
			if (Constants.SignatureSpecNS.equals(arg0)) {
				return "ds";
			} else if (EncryptionConstants.EncryptionSpecNS.equals(arg0)) {
				return "xenc";
			} else {
				return null;
			}
		}

		public Iterator getPrefixes(String arg0) {
			LinkedList ll = new LinkedList();
			if (Constants.SignatureSpecNS.equals(arg0)) {
				ll.add("ds");
				return ll.iterator();
			} else if (EncryptionConstants.EncryptionSpecNS.equals(arg0)) {
				ll.add("xenc");
				return ll.iterator();
			} else {
				return ll.iterator();
			}
		}
	}

	private String getDefaultSignatureAlgorithm(Key key)
			throws KeyServiceException {
		String algo = key.getAlgorithm();
		try {
			String hashAlgo = getRuntimeProperties().getProperty(
					hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);
			return hashAlgo + "With" + algo;
		} catch (Exception e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Error getting runtime properties.", e);
		}
	}
	
	private class PKIUtilSigningKeyLocator extends LocatorAdapter<Key> {

		private final String friendlyAlias;
		private final Integer kidRadix;

		PKIUtilSigningKeyLocator(String friendlyAlias, Integer kidRadix) {
			this.friendlyAlias = friendlyAlias;
			this.kidRadix = kidRadix;
		}

		@Override
        public Key locate(ProtectedHeader jwsHeader) {

			X509Certificate cert;
			try {
				cert = (X509Certificate) keyOps.retrieveCert(friendlyAlias, new Date());
			} catch (KeyStoreException e) {
				logError("Retrieving public key failed", e);
				return null;
			}
			if(cert==null) {
				logError("Keystore not found for " + friendlyAlias);
				return null;
			}
			Key publicKey = cert.getPublicKey();

			if (kidRadix!=null) {
				String keyIdStr = jwsHeader.getKeyId(); // or any other field that you need to inspect
				BigInteger keyId;
				try {
					keyId = new BigInteger(keyIdStr, kidRadix);
				} catch(Exception e) {
					logError("Kid not present or kid format issue", e);
					return null;
				}
				if(keyId.compareTo(cert.getSerialNumber())!=0){
					logError("Serial number of certificate does not match kid");
					return null;
				}
			}
			return publicKey;
		}
	}

	@Resource(name=APP_PROPERTIES_FILENAME)
	private String m_appPropertiesFilename = "/config/keyservice/keyservice_app.properties";
}

