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
package hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import static jakarta.ejb.TransactionAttributeType.SUPPORTS;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.EJB;
import jakarta.ejb.PostActivate;
import jakarta.ejb.Remove;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateful;
import jakarta.ejb.TransactionAttribute;
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.inject.Inject;
import javax.naming.InitialContext;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.javaee.logging.ILogger;
import hk.gov.gcis.rm.common.javaee.service.sequencegenerator.ISequenceGenerator;
import hk.gov.gcis.rm.common.pki.utils.X509CertificateInfoExtractor;
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperationsLocal;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.KeyServiceManagerEJB;
import hk.gov.gcis.rm.keyservice.authentication.IAuthenticationCallback;
import hk.gov.gcis.rm.keyservice.authentication.SettingException;
import hk.gov.gcis.rm.keyservice.common.Constants;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.exception.PasswordNotFoundException;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreInfo;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreIndexDAO;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreInfoDAO;
import hk.gov.gcis.rm.keyservice.service.dao.assembler.KeyStoreIndexAssembler;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreIndexVO;

/**
 * For key or certificate administration.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.57  2017/06/16 04:19:03  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.56  2016/08/03 09:18:52  marcus
 * <br/>Close input stream after use
 * <br/>
 * <br/>Revision 1.55  2015/04/08 12:18:42  kai
 * <br/>Encryption algorithm of master key is changed to configurable
 * <br/>
 * <br/>Revision 1.54  2015/02/25 11:45:14  lawman
 * <br/>bug fix
 * <br/>
 * <br/>Revision 1.53  2014/02/12 08:16:42  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.52  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.51  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.50  2012/02/07 05:49:41  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.49  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.48  2007/02/01 10:49:16  stanley
 * <br/>remove @run-as-principal-name weblogic, replace by weblogic-run-as-role-assignment.xml
 * <br/>
 * <br/>Revision 1.47  2007/01/31 06:56:59  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.46  2006/12/21 04:29:56  gary
 * <br/>Add logging exception.
 * <br/>
 * <br/>Revision 1.45  2006/12/19 08:15:44  gary
 * <br/>Add logging to tempered records.
 * <br/>
 * <br/>Revision 1.44  2006/10/31 10:23:57  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.43  2006/10/27 11:01:44  gary
 * <br/>Add ejb reference.
 * <br/>
 * <br/>Revision 1.42  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.41  2006/09/13 06:46:22  stanley
 * <br/>add some spacing for the error message
 * <br/>
 * <br/>Revision 1.40  2006/08/29 01:42:21  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.39  2006/08/22 03:27:29  gary
 * <br/>Replace original sequence generator by UUID generator.
 * <br/>
 * <br/>Revision 1.38  2006/08/18 07:16:48  gary
 * <br/>Fix key/ cert test for online screen.
 * <br/>
 * <br/>Revision 1.37  2006/08/03 08:57:56  gary
 * <br/>Bug fix.
 * <br/>
 * <br/>Revision 1.36  2006/07/19 09:19:48  gary
 * <br/>Change serial number to string format.
 * <br/>
 * <br/>Revision 1.35  2006/07/12 02:54:32  edmond
 * <br/>revise javadoc
 * <br/>
 * <br/>Revision 1.34  2006/07/11 14:13:10  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.33  2006/07/06 07:05:02  gary
 * <br/>Bug fix extremely large serial numbers.
 * <br/>
 * <br/>Revision 1.32  2006/06/29 11:53:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.31  2006/06/27 11:49:31  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.30  2006/06/27 08:30:23  stanley
 * <br/>trim space between role name
 * <br/>
 * <br/>Revision 1.29  2006/06/23 11:59:48  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.28  2006/06/17 05:19:42  gary
 * <br/>Improve error handling.
 * <br/>
 * <br/>Revision 1.27  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.26  2006/06/15 04:21:35  gary
 * <br/>Fix error handling.
 * <br/>
 * <br/>Revision 1.25  2006/06/14 08:53:36  gary
 * <br/>Change password to passphrase
 * <br/>
 * <br/>Revision 1.24  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.23  2006/06/08 04:30:48  gary
 * <br/>Fix serial number too small.
 * <br/>
 * <br/>Revision 1.22  2006/06/07 11:00:27  gary
 * <br/>Additional password verification check.
 * <br/>
 * <br/>Revision 1.21  2006/06/07 04:10:10  gary
 * <br/>Change from entity to hibernate.
 * <br/>
 * <br/>Revision 1.20  2006/05/29 10:58:48  gary
 * <br/>Typo
 * <br/>
 * <br/>Revision 1.19  2006/05/25 04:31:49  gary
 * <br/>Use hibernate for persistent
 * <br/>
 * <br/>Revision 1.18  2006/05/22 11:35:00  gary
 * <br/>Add getAliasesFromKeyStore, changeMasterKey methods
 * <br/>
 * <br/>Revision 1.17  2006/05/16 11:11:02  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateful(name="KeyAdmin")
@RolesAllowed({"keyservice_admin", "keyservice_internal"})
@RunAs("keyservice_internal")
public class KeyAdminEJB extends EJBBase implements IKeyAdmin, IKeyAdminLocal {

	public KeyAdminEJB() {
		super();
	}

	private IAuthenticationCallback callback = null;
	private Properties runtimeProperties = null;

	@EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PasswordAdmin!hk.gov.gcis.rm.keyservice.appserver.admin.ejb.session.IPasswordAdminLocal")
	private IPasswordAdminLocal passwordAdminLocal; //KeyAdmin is stateful session, ok to cache.

	@EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperationsLocal")
	private IPasswordOperationsLocal pwdOpsLocal;

	@Inject
	private transient IKeyStoreIndexDAO keystoreIndexDAO;

	@Inject
	private transient IKeyStoreInfoDAO keystoreInfoDAO;

	@Inject
	private transient ISequenceGenerator iseq;

	private static final int DEBUG = 1;
	private static final int INFO = 2;
	private static final int WARN = 3;
	private static final int ERROR = 4;
	private static final int FATAL = 5;

	private static final String ADD_CERT_ACTION = "[AddCert]";
	private static final String ADD_KEY_ACTION = "[AddKey]";
	private static final String DELETE_CERT_ACTION = "[DeleteCert]";
	private static final String DELETE_KEY_ACTION = "[DeleteKey]";
	private static final String CHG_VALID_PERIOD_ACTION = "[ChgValidPeriod]";
	private static final String KEY_CERT_ENQUIRY = "[KeyCertEnquiry]";
	private static final String CHG_MASTER_KEY = "[ChangeMasterKey]";

	private static final String SUCCESS = "success";
	private static final String FAIL = "fail";

	/**
	 * Initialize the key service with the master store password and key password.
	 * This step must be executed first before others.
	 *
	 * @param masterStorePassword Store password for two factor authentication
	 * @param masterKeyPassword Key password for two factor authentication
	 * @param callbackClass Fully qualified callback classname
	 * @throws Exception
	 */
	@RolesAllowed("keyservice_admin")
	public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
			throws Exception {
		runtimeProperties = getRuntimeProperties();

		passwordAdminLocal.init(masterStorePassword, masterKeyPassword, callbackClass);

		//use callback to help
		Class c = Class.forName(callbackClass);
		callback = (IAuthenticationCallback) c.getDeclaredConstructor().newInstance();
		callback.setMasterStorePassword(masterStorePassword);
		callback.setMasterKeyPassword(masterKeyPassword);
		callback.setRuntimeProperties(runtimeProperties);
		callback.init();
	}

	/**
	 * Add a trusted certificate.
	 *
	 * @param friendlyAlias Assign a friendly alias for the certificate
	 * @param realAlias The real alias inside the keystore to identify the certificate
	 * @param validFrom Certificate valid from date
	 * @param validTo Certificate valid to date
	 * @param storeLocation The keystore location of this certificate
	 * @param storeType The store type of the keystore (PKCS12, JKS, NCIPHER.SWORLD)
	 * @param provider Provider for this keystore.  null recommended.
	 * @param keystorePassword Password required to open the keystore containing the certificate.
	 * @throws KeyServiceException
	 */
	public void addCertificate(String friendlyAlias, String realAlias, Date validFrom, Date validTo, String storeLocation, String storeType, String provider, char[] keystorePassword)
			throws KeyServiceException {
		try {

			if (friendlyAlias == null || realAlias == null || validFrom == null || validTo == null || storeLocation == null
					|| storeType == null || keystorePassword == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"All parameters: friendly alias, real alias, valid from, valid to, store location, store type, keystore passphrase must be specified.");
			}

			if ("".equals(provider)) {
				provider = null;
			}

			if (validFrom.getTime() >= validTo.getTime()) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Valid from must be earlier than valid to.");
			}

			//check for existing cert
			//read possible entries from database
			if (keystoreIndexDAO.checkAnyEntryExistsWithin(friendlyAlias, validFrom, validTo)) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"The friendly alias, valid from, valid to period overlaps with an existing entry.");
			}

			//check for a key that already exists for this alias.
			if (keystoreIndexDAO.existsKey(friendlyAlias)) {
				throw new KeyServiceException(ErrorCodes.ERROR_ALREADY_EXISTS_KEY, (String) null);
			}

			//attempt to read the certificate in keystore to make sure it is readable.
			KeyStore ks = getKeyStore(storeLocation, storeType, provider, keystorePassword);
			if (ks == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Wrong keystore password.");
			}
			Certificate cert = ks.getCertificate(realAlias);
			if (cert == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Certificate not found under alias:" + realAlias);
			}

			//add the keystore if it does not already exists
			//add the keystore's password
			KeyStoreInfo ksinfo = new KeyStoreInfo();
			ksinfo.setStoreLocation(storeLocation);
			ksinfo.setStoreType(storeType);
			ksinfo.setProvider(provider);

			List results = keystoreInfoDAO.findByExample(ksinfo);

			String keystoreInfoID = null;

			if (results == null || results.size() == 0) {
				//generate new keystoreInfoID
				keystoreInfoID = iseq.getNext(IKeyStoreInfoDAO.SEQUENCE_NAME, true);

				//add new keystore info to database
				ksinfo.setKeyStoreInfoId(keystoreInfoID);
				keystoreInfoDAO.attachDirty(ksinfo);

				//add new internal password
				passwordAdminLocal.addInternalPassword(keystoreInfoID, KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE, keystorePassword);
			} else {
				ksinfo = (KeyStoreInfo) results.get(0);
				keystoreInfoID = ksinfo.getKeyStoreInfoId();
			}

			//generate the record signature
			KeyStoreIndex keystoreIndex = new KeyStoreIndex();
			String keystoreIndexID = iseq.getNext(IKeyStoreIndexDAO.SEQUENCE_NAME, true);
			keystoreIndex.setKeyStoreIndexId(keystoreIndexID);
			keystoreIndex.setKeyStoreInfo(ksinfo);
			keystoreIndex.setRealAlias(realAlias);
			keystoreIndex.setFriendlyAlias(friendlyAlias);
			keystoreIndex.setValidFrom(validFrom);
			keystoreIndex.setValidTo(validTo);
			keystoreIndex.setStatus(KeyStoreIndex.STATUS_ACTIVE);

			if (cert instanceof X509Certificate x509cert) {
				X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(x509cert);
				keystoreIndex.setIssuerName(extractor.getIssuerDNName());
				keystoreIndex.setSerialNo(x509cert.getSerialNumber().toString());
			}

			//GENERATE SIGNATURE
			if (callback.getMasterCertificate() != null) {
				StringBuffer sb = new StringBuffer();
				sb.append(friendlyAlias);
				sb.append(realAlias);
				sb.append(validFrom.getTime());
				sb.append(validTo.getTime());
				if (cert instanceof X509Certificate x509cert) {
					X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(x509cert);
					sb.append(extractor.getIssuerDNName());
					sb.append(x509cert.getSerialNumber().toString());
				}
				byte[] signedBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING));
				byte[] base64Encoded = BASE64Coder.encode(signedBytes);
				keystoreIndex.setSignature(new String(base64Encoded, PKIUtil.DEFAULT_ENCODING));
			}
			ksinfo.getKeyStoreIndexes().add(keystoreIndex);
			keystoreIndexDAO.attachDirty(keystoreIndex);

			log(INFO, ADD_CERT_ACTION,
					"friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom) + " validTo:"
							+ date2String(validTo),
							SUCCESS);
		} catch (KeyServiceException e) {
			log(ERROR, ADD_CERT_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom)
					+ " validTo:" + date2String(validTo) + " " + e.getMessage(),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw e;
		} catch (Exception e) {
			log(ERROR, ADD_CERT_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom)
					+ " validTo:" + date2String(validTo) + " " + e.getMessage(),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
	}

	/**
	 * Retrieves all aliases names in key store.
	 *
	 * @param storeLocation Store location
	 * @param storeType Store type
	 * @param provider Provider
	 * @param keystorePassword Keystore password
	 * @return ArrayList of key alias names
	 * @throws KeyServiceException
	 */
	public ArrayList getAliasesFromKeyStore(String storeLocation, String storeType, String provider, char[] keystorePassword)
			throws KeyServiceException {

		logInfo("=>getAliasesFromKeyStore");
		if (storeType == null || keystorePassword == null) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
					"All parameters: store type, keystore passphrase must be specified.");
		}

		KeyStore ks = null;
		try {
			ks = getKeyStore(storeLocation, storeType, provider, keystorePassword);
		} catch (KeyStoreException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
		} catch (IOException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD,
					"Wrong keystore type, location or passphrase.");
		} catch (NoSuchAlgorithmException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
		} catch (CertificateException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
		} catch (NoSuchProviderException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "No such provider:" + provider, null, new Object[] {provider});
		}

		if (ks == null) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Wrong keystore passphrase.");
		}

		Enumeration aliases;
		ArrayList results = new ArrayList();
		try {

			aliases = ks.aliases();
			while (aliases.hasMoreElements()) {
				results.add(aliases.nextElement());
			}
			logDebug("get aliases, found:" + results.size());
		} catch (KeyStoreException e) {
			logError("getAliasesFromKeyStore", e);
			throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD,
					"Wrong keystore type, location or passphrase.");
		}
		logInfo("<=getAliasesFromKeyStore");
		return results;
	}

	/**
	 * Add a private key.
	 *
	 * @param friendlyAlias Assign a friendly alias for the certificate
	 * @param realAlias The real alias inside the keystore to identify the certificate
	 * @param validFrom Key valid from date
	 * @param validTo Key valid to date
	 * @param storeLocation The keystore location of this key
	 * @param storeType The store type of the keystore (PKCS12, JKS, NCIPHER.SWORLD)
	 * @param provider Provider for this keystore.  null recommended.
	 * @param keystorePassword Password required to open the keystore containing the key.
	 * @param keyPassword Password required to open the key within the keystore.
	 * @throws KeyServiceException
	 */
	public void addKey(String friendlyAlias, String realAlias, Date validFrom, Date validTo, String storeLocation, String storeType, String provider, char[] keystorePassword, char[] keyPassword)
			throws KeyServiceException {

		logInfo("=>addKey");
		try {
			if (friendlyAlias == null || realAlias == null || validFrom == null || validTo == null || storeType == null
					|| keystorePassword == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"All parameters: friendly alias, real alias, valid from, valid to, store location, store type, keystore passphrase, key passphrase must be specified.");
			}

			if (validFrom.getTime() >= validTo.getTime()) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Valid from must be earlier than valid to");
			}

			//check for existing key
			//read possible entries from database
			if (keystoreIndexDAO.checkAnyEntryExistsWithin(friendlyAlias, validFrom, validTo)) {
				throw new KeyServiceException(ErrorCodes.ERROR_KEYCERT_VALIDITY_OVERLAP,
						"The friendly alias, valid from, valid to period overlaps with an existing entry.");
			}

			//check for existing cert
			if (keystoreIndexDAO.existsCert(friendlyAlias)) {
				throw new KeyServiceException(ErrorCodes.ERROR_ALREADY_EXISTS_CERT, "A certificate already exists for the friendly alias.");
			}

			//attempt to read the certificate in keystore to make sure it is readable.
			KeyStore ks = null;
			try {
				ks = getKeyStore(storeLocation, storeType, provider, keystorePassword);
			} catch (KeyStoreException e) {
				throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
			} catch (IOException e) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD,
						"Wrong keystore type, location or passphrase.");
			} catch (NoSuchAlgorithmException e) {
				throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
			}

			if (ks == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_PASSWORD, "Wrong keystore passphrase.");
			}

			try {
				Key key = ks.getKey(realAlias, keyPassword);
				if (key == null) {
					throw new KeyServiceException(ErrorCodes.ERROR_NO_KEY_FOUND_FOR_ALIAS, "Key not found under alias:" + realAlias, null,
							new Object[] {realAlias});
				}
			} catch (UnrecoverableKeyException e) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEY_PASSWORD, "Wrong key passphrase.");
			}

			Certificate cert = ks.getCertificate(realAlias);
			if (cert == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_NO_CERT_FOUND_FOR_ALIAS, "Certificate not found under alias:" + realAlias,
						null, new Object[] {realAlias});
			}

			//add the keystore if it does not already exists
			//add the keystore's password
			KeyStoreInfo ksinfo = new KeyStoreInfo();
			ksinfo.setStoreLocation(storeLocation);
			ksinfo.setStoreType(storeType);
			ksinfo.setProvider(provider);

			List results = keystoreInfoDAO.findByExample(ksinfo);

			String keystoreInfoID = null;

			if (results == null || results.size() == 0) {
				//generate new keystoreInfoID
				keystoreInfoID = iseq.getNext(IKeyStoreInfoDAO.SEQUENCE_NAME, true);

				//add new keystore info to database
				ksinfo.setKeyStoreInfoId(keystoreInfoID);
				ksinfo.setStoreLocation(storeLocation);
				ksinfo.setStoreType(storeType);
				ksinfo.setProvider(provider);
				keystoreInfoDAO.attachDirty(ksinfo);

				//add new internal password for keystore
				passwordAdminLocal.addInternalPassword(keystoreInfoID, KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE, keystorePassword);
			} else {
				ksinfo = (KeyStoreInfo) results.get(0);
				keystoreInfoID = ksinfo.getKeyStoreInfoId();
			}

			KeyStoreIndex ksIndex = new KeyStoreIndex();
			//generate the record signature
			if (iseq == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Please configure sequence generator");
			}

			String keystoreIndexID = iseq.getNext(IKeyStoreIndexDAO.SEQUENCE_NAME, true);
			ksIndex.setKeyStoreInfo(ksinfo);
			ksIndex.setKeyStoreIndexId(keystoreIndexID);
			ksIndex.setRealAlias(realAlias);
			ksIndex.setFriendlyAlias(friendlyAlias);
			ksIndex.setValidFrom(validFrom);
			ksIndex.setValidTo(validTo);
			ksIndex.setStatus(KeyStoreIndex.STATUS_ACTIVE);

			if (cert instanceof X509Certificate x509cert) {
				X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(x509cert);
				ksIndex.setIssuerName(extractor.getIssuerDNName());
				ksIndex.setSerialNo(x509cert.getSerialNumber().toString());
			}

			//GENERATE SIGNATURE
			if (callback.getMasterCertificate() != null) {
				StringBuffer sb = new StringBuffer();
				sb.append(friendlyAlias);
				sb.append(realAlias);
				sb.append(validFrom.getTime());
				sb.append(validTo.getTime());
				if (cert instanceof X509Certificate x509cert) {
					X509CertificateInfoExtractor extractor = new X509CertificateInfoExtractor(x509cert);
					sb.append(extractor.getIssuerDNName());
					sb.append(x509cert.getSerialNumber().toString());
				}
				byte[] signedBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING));
				byte[] base64Encoded = BASE64Coder.encode(signedBytes);
				ksIndex.setSignature(new String(base64Encoded, PKIUtil.DEFAULT_ENCODING));
			}
			//persist into db
			ksinfo.getKeyStoreIndexes().add(ksIndex);
			keystoreIndexDAO.attachDirty(ksIndex);

			//add new internal password for key
			passwordAdminLocal.addInternalPassword(keystoreIndexID, KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY, keyPassword);

			logInfo("<=addKey");

			log(INFO, ADD_KEY_ACTION,
					"friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom) + " validTo:"
							+ date2String(validTo),
							SUCCESS);
		} catch (KeyServiceException e) {
			log(ERROR, ADD_KEY_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom)
					+ " validTo:" + date2String(validTo),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw e;
		} catch (Exception e) {
			log(ERROR, ADD_KEY_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " realAlias:" + realAlias + " validFrom:" + date2String(validFrom)
					+ " validTo:" + date2String(validTo),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
	}

	/**
	 * Change validity and or passwords for certs and keys.
	 *
	 * @param friendlyAlias Assign a friendly alias for the certificate
	 * @param oldValidFrom Old Key or Certificate valid from date
	 * @param newValidFrom New Key or Certificate valid from date
	 * @param newValidTo New Key or Certificate valid to date
	 * @param keystorePassword New keystore password (only if changed)
	 * @param keyPassword New key password (only if changed)
	 * @throws KeyServiceException
	 */
	public void changeValidPeriodAndPasswords(String friendlyAlias, Date oldValidFrom, Date newValidFrom, Date newValidTo, String keystorePassword, String keyPassword)
			throws KeyServiceException {
		try {
			if (friendlyAlias == null || oldValidFrom == null || newValidFrom == null || newValidTo == null) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"All parameters: friendly alias, old valid from, new valid from, new valid to must be specified.");
			}

			if (newValidFrom.getTime() >= newValidTo.getTime()) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Valid from must be earlier than valid to");
			}

			//check for valid from changes
			if (!oldValidFrom.equals(newValidFrom)) {
				Date today = new Date();
				if (newValidFrom.before(today)) {
					throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "New valid from must be a future date/time.");
				}
			}

			//check for existing cert
			//read possible entries from database
			KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, oldValidFrom);
			if (ksi == null) {
				throw new KeyStoreException("No entry is found for friendlyAlias:" + friendlyAlias + " validation period:" + oldValidFrom);
			}

			if (keystorePassword != null && !"".equals(keystorePassword)) {
				//attempt to read the certificate in keystore to make sure it is readable.
				KeyStore ks = null;
				try {
					KeyStoreInfo ksInfo = ksi.getKeyStoreInfo();
					ks = getKeyStore(ksInfo.getStoreLocation(), ksInfo.getStoreType(), ksInfo.getProvider(), keystorePassword.toCharArray());
				} catch (KeyStoreException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
				} catch (IOException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_PASSWORD, "Wrong keystore passphrase.");
				} catch (NoSuchAlgorithmException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_UNKNOWN_KEYSTORE_TYPE, "Unknown keystore type.");
				}
				if (ks == null) {
					throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_PASSWORD, "Wrong keystore passphrase.");
				}
			} else {
				if (keyPassword != null && !"".equals(keyPassword)) {
					//retrieve keystore password
					keystorePassword = new String(
							pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE));
				}
			}

			if (keyPassword != null && !"".equals(keyPassword)) {
				KeyStore ks = null;
				try {
					KeyStoreInfo ksInfo = ksi.getKeyStoreInfo();
					ks = getKeyStore(ksInfo.getStoreLocation(), ksInfo.getStoreType(), ksInfo.getProvider(), keystorePassword.toCharArray());
				} catch (KeyStoreException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Unknown keystore type.");
				} catch (IOException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Wrong keystore type/location or wrong keystore passphrase.");
				} catch (NoSuchAlgorithmException e) {
					throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Unknown keystore type.");
				}
				Key key = ks.getKey(ksi.getRealAlias(), keyPassword.toCharArray());
				if (key == null) {
					throw new KeyStoreException("Key not found under alias:" + ksi.getRealAlias());
				}

				Certificate cert = ks.getCertificate(ksi.getRealAlias());
				if (cert == null) {
					throw new KeyStoreException("Certificate not found under alias:" + ksi.getRealAlias());
				}
			}

			ksi.setStatus(KeyStoreIndex.STATUS_DELETED);
			keystoreIndexDAO.attachDirty(ksi);

			if (keystoreIndexDAO.checkAnyEntryExistsWithin(friendlyAlias, newValidFrom, newValidTo)) {
				throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
						"The friendly alias, valid from, valid to period overlaps with an existing entry.");
			}

			ksi.setStatus(KeyStoreIndex.STATUS_ACTIVE);
			ksi.setValidFrom(newValidFrom);
			ksi.setValidTo(newValidTo);

			//GENERATE SIGNATURE
			String signature = null;
			if (callback.getMasterCertificate() != null) {
				StringBuffer sb = new StringBuffer();
				sb.append(ksi.getFriendlyAlias());
				sb.append(ksi.getRealAlias());
				sb.append(newValidFrom.getTime());
				sb.append(newValidTo.getTime());
				sb.append(ksi.getIssuerName());
				sb.append(ksi.getSerialNo());

				byte[] signedBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING));
				byte[] base64Encoded = BASE64Coder.encode(signedBytes);
				signature = new String(base64Encoded, PKIUtil.DEFAULT_ENCODING);
				ksi.setSignature(signature);
			}
			keystoreIndexDAO.attachDirty(ksi);

			//Now change the password (if given)
			if (keystorePassword != null && !"".equals(keystorePassword.trim())) {
				passwordAdminLocal.changeInternalPassword(ksi.getKeyStoreInfo().getKeyStoreInfoId(),
						KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE, keystorePassword.toCharArray());
			}
			if (keyPassword != null && !"".equals(keyPassword)) {
				passwordAdminLocal.changeInternalPassword(ksi.getKeyStoreIndexId(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY,
						keyPassword.toCharArray());
			}

			log(INFO, CHG_VALID_PERIOD_ACTION,
					"friendlyAlias:" + friendlyAlias + " oldValidFrom:" + date2String(oldValidFrom) + " newValidFrom:"
							+ date2String(newValidFrom) + " validTo:" + date2String(newValidTo),
							SUCCESS);
		} catch (KeyServiceException e) {
			log(ERROR, CHG_VALID_PERIOD_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " oldValidFrom:" + date2String(oldValidFrom) + " newValidFrom:"
							+ date2String(newValidFrom) + " validTo:" + date2String(newValidTo),
							FAIL);
			m_sessionContext.setRollbackOnly();
			throw e;
		} catch (java.security.UnrecoverableKeyException e) {
			log(ERROR, CHG_VALID_PERIOD_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " oldValidFrom:" + date2String(oldValidFrom) + " newValidFrom:"
							+ date2String(newValidFrom) + " validTo:" + date2String(newValidTo),
							FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEY_PASSWORD, "Wrong key passphrase.", e);
		} catch (Exception e) {
			log(ERROR, CHG_VALID_PERIOD_ACTION,
					e.getMessage() + " friendlyAlias:" + friendlyAlias + " oldValidFrom:" + date2String(oldValidFrom) + " newValidFrom:"
							+ date2String(newValidFrom) + " validTo:" + date2String(newValidTo),
							FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
	}

	/**
	 * Delete a private key.
	 *
	 * @param friendlyAlias Delete the underlying key with the given friendly alias.
	 * @param oldValidFrom The valid from date of the friendly alias to be deleted.
	 * @param password Key password for confirmation.
	 * @throws KeyServiceException
	 */
	public void deleteKey(String friendlyAlias, Date oldValidFrom, char[] password)
			throws KeyServiceException {
		try {
			if (friendlyAlias == null || oldValidFrom == null || password == null) {
				throw new KeyStoreException("friendly alias, old valid from and passphrase must be supplied.");
			}
			//check for existing key
			//read possible entries from database

			KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, oldValidFrom);
			if (ksi == null) {
				throw new KeyStoreException("No entry is found for friendly alias:" + friendlyAlias + " validation period:" + oldValidFrom);
			}

			//check password
			char[] retrievedPwd = pwdOpsLocal.retrieveKeystorePassword(ksi.getKeyStoreIndexId(),
					KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY);

			if (retrievedPwd == null || !Arrays.equals(retrievedPwd, password)) {
				throw new KeyStoreException("Incorrect password for key.");
			}

			ksi.setStatus(KeyStoreIndex.STATUS_DELETED);
			keystoreIndexDAO.attachDirty(ksi);

			log(WARN, DELETE_KEY_ACTION, "friendlyAlias:" + friendlyAlias + " validFrom:" + date2String(oldValidFrom), SUCCESS);
		} catch (Exception e) {
			log(ERROR, DELETE_KEY_ACTION, e.getMessage() + " friendlyAlias:" + friendlyAlias + " validFrom:" + date2String(oldValidFrom),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
	}

	/**
	 * Delete a trusted certificate.
	 *
	 * @param friendlyAlias Delete the underlying key with the given friendly alias.
	 * @param oldValidFrom Valid from date of the certificate to be deleted.
	 * @throws KeyServiceException
	 */
	public void deleteCert(String friendlyAlias, Date oldValidFrom)
			throws KeyServiceException {
		try {
			if (friendlyAlias == null || oldValidFrom == null) {
				throw new KeyStoreException("Both friendly alias and old valid from must be supplied.");
			}
			//check for existing key
			//read possible entries from database
			KeyStoreIndex ksi = keystoreIndexDAO.findByFriendlyAlias(friendlyAlias, oldValidFrom);
			if (ksi == null) {
				throw new KeyStoreException("No entry is found for friendlyAlias:" + friendlyAlias + " validation period:" + oldValidFrom);
			}
			ksi.setStatus(KeyStoreIndex.STATUS_DELETED);
			keystoreIndexDAO.attachDirty(ksi);

			log(WARN, DELETE_CERT_ACTION, "friendlyAlias:" + friendlyAlias + " validFrom:" + date2String(oldValidFrom), SUCCESS);
		} catch (Exception e) {
			log(ERROR, DELETE_CERT_ACTION, e.getMessage() + " friendlyAlias:" + friendlyAlias + " validFrom:" + date2String(oldValidFrom),
					FAIL);
			m_sessionContext.setRollbackOnly();
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
	}

	/**
	 * This is used for the admin page home online screen.
	 *
	 * @return Map of (keyStoreIndexID, KeyStoreIndexVO)
	 * @throws KeyServiceException exception in operation.
	 */
	@TransactionAttribute(SUPPORTS)
	public Map getAllEntries()
			throws KeyServiceException {
		Map entries = null;
		try {
			List ksiList = keystoreIndexDAO.selectAll();

			Certificate masterCert = callback.getMasterCertificate();
			for (int i = 0; i < ksiList.size();) {
				KeyStoreIndex ksi = (KeyStoreIndex) ksiList.get(i);

				if (!verifyKeyStoreIndexEntry(ksi, masterCert)) {
					logWarn(
							"This KeyStoreInfo record has been tempered. friendlyAlias:" + ksi.getFriendlyAlias() + " validFrom:"
									+ ksi.getValidFrom() + " validTo:" + ksi.getValidTo());
					ksiList.remove(i); //do not i++;
				} else {
					i++; //next
				}
			}

			entries = KeyStoreIndexAssembler.assemble(ksiList.iterator());

			//check for cert or key entry
			Iterator keyItor = entries.keySet().iterator();
			while (keyItor.hasNext()) {
				String pk = (String) keyItor.next();
				KeyStoreIndexVO ksiVO = (KeyStoreIndexVO) entries.get(pk);

				try {
					if (pwdOpsLocal.retrieveKeystorePassword(ksiVO.getKeyStoreIndexID(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY) != null) {
						ksiVO.setKey(true);
					}
				} catch (PasswordNotFoundException e) {
					ksiVO.setKey(false);
				}
			}
			log(DEBUG, KEY_CERT_ENQUIRY, "", SUCCESS);
		} catch (Exception e) {
			log(ERROR, KEY_CERT_ENQUIRY, "", FAIL);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
		return entries;
	}

	/**
	 * This is used for the admin page home online screen.
	 *
	 * @param friendlyAlias Friendly alias.
	 * @param validity VALIDITY_ALL | VALIDITY_EXPIRED | VALIDITY_VALID | VALIDITY_NOT_YET_VALID
	 * @return Map of (keyStoreIndexID, KeyStoreIndexVO)
	 * @throws KeyServiceException exception in operation.
	 */
	@TransactionAttribute(SUPPORTS)
	public Map getByCriteria(String friendlyAlias, String validity)
			throws KeyServiceException {
		if ( ( friendlyAlias == null || "".equals(friendlyAlias) )
				&& ( validity == null || "".equals(validity) || Constants.VALIDITY_ALL.equals(validity) )) {
			return getAllEntries();
		}

		Map entries = null;
		try {
			Iterator itor = keystoreIndexDAO.selectByCriteria(friendlyAlias, validity);
			entries = KeyStoreIndexAssembler.assemble(itor);

			//check for cert or key entry
			Iterator keyItor = entries.keySet().iterator();
			while (keyItor.hasNext()) {
				String pk = (String) keyItor.next();
				KeyStoreIndexVO ksiVO = (KeyStoreIndexVO) entries.get(pk);
				try {
					if (pwdOpsLocal.retrieveKeystorePassword(ksiVO.getKeyStoreIndexID(), KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY) != null) {
						ksiVO.setKey(true);
					}
				} catch (PasswordNotFoundException e) {
					ksiVO.setKey(false);
				}
			}
			log(DEBUG, KEY_CERT_ENQUIRY, "", SUCCESS);
		} catch (Exception e) {
			log(ERROR, KEY_CERT_ENQUIRY, "", FAIL);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
		}
		return entries;
	}

	/**
	 * Change the master key.
	 *
	 * @param realAlias Alias for the new master key
	 * @param storeLocation Location of new master key
	 * @param storeType Type for the new master key
	 * @param oldMasterStorePassword Old master store password.
	 * @param oldMasterKeyPassword Old master key password
	 * @param newMasterStorePassword New master store password
	 * @param newMasterKeyPassword New master key password
	 * @param newHashAlgo New hash algorithm
	 * @param newCipherAlgo New cipher algorithm
	 * @param callbackClass call back class in string
	 * @throws KeyServiceException
	 */
	public void changeMasterKey(String realAlias, String storeLocation, String storeType, char[] oldMasterStorePassword, char[] oldMasterKeyPassword, char[] newMasterStorePassword, char[] newMasterKeyPassword,
			String newHashAlgo, String newCipherAlgo, String newPBEKeyFacAlgo, String newPBEKeyFacSalt, String newPBEKeyFacIterations, String newPBECipherAlgo,
			String callbackClass)
					throws KeyServiceException {
		try {
			//verify the old master key and password to be valid
			//use callback to help
			Class c = Class.forName(callbackClass);
			callback = (IAuthenticationCallback) c.getDeclaredConstructor().newInstance();
			callback.setMasterStorePassword(oldMasterStorePassword);
			callback.setMasterKeyPassword(oldMasterKeyPassword);
			callback.setRuntimeProperties(runtimeProperties);
			try {
				callback.init();
			} catch (Exception e) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEY_PASSWORD, "Incorrect old master key/keystore password.");
			}

			//first load the private key of master key
			FileInputStream fis = null;
			try {
				fis = new FileInputStream(storeLocation);
				KeyStore ks = KeyStore.getInstance(storeType);
				ks.load(fis, newMasterStorePassword);
			} catch (FileNotFoundException e) {
				throw new KeyServiceException(ErrorCodes.ERROR_FILE_NOT_FOUND, "File not found in location: " + storeLocation);
			} catch (Exception e) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD,
						"Incorrect new master keystore type, or keystore passphrase.");
			} finally{
				if(fis!=null){
					fis.close();
				}
			}

			IAuthenticationCallback newCallback = (IAuthenticationCallback) c.getDeclaredConstructor().newInstance();
			newCallback.setMasterStorePassword(newMasterStorePassword);
			newCallback.setMasterKeyPassword(newMasterKeyPassword);
			newCallback.setHashAlgo(newHashAlgo);
			newCallback.setCipherAlgo(newCipherAlgo);
			newCallback.setPBEKeyFacAlgo(newPBEKeyFacAlgo);
			newCallback.setPBEKeyFacSalt(newPBEKeyFacSalt);
			newCallback.setPBEKeyFacIterations(newPBEKeyFacIterations);
			newCallback.setPBECipherAlgo(newPBECipherAlgo);
			Properties newRuntimeProperties = (Properties) runtimeProperties.clone();
			newRuntimeProperties.setProperty(IAuthenticationCallback.MASTER_KEY_REAL_ALIAS, realAlias);
			newRuntimeProperties.setProperty(IAuthenticationCallback.MASTER_KEY_STORE_LOCATION, storeLocation);
			newRuntimeProperties.setProperty(IAuthenticationCallback.MASTER_KEY_STORE_TYPE, storeType);
			newCallback.setRuntimeProperties(newRuntimeProperties);

			try {
				newCallback.init();
			}catch (SettingException e){
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_SETTING, "Wrong newCipherAlgo settings.");

			} catch (Exception e) {
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD, "Incorrect new master key password.");
			}
			
			try {
				newCallback.testPBE();
			}catch (SettingException e){
				throw new KeyServiceException(ErrorCodes.ERROR_WRONG_KEYSTORE_SETTING, "Wrong newPBE settings.");
			}

			callback = newCallback;

			//update master password
			Iterator<KeyStoreIndex> itor = keystoreIndexDAO.selectAll().iterator();
			KeyStoreIndex ksi = null;
			while (itor.hasNext()) {
				//re-gen signature
				ksi = itor.next();

				//sign the entry
				StringBuffer data = new StringBuffer();
				data.append(ksi.getFriendlyAlias());
				data.append(ksi.getRealAlias());
				data.append(ksi.getValidFrom().getTime());
				data.append(ksi.getValidTo().getTime());
				data.append(ksi.getIssuerName());
				data.append(ksi.getSerialNo());
				byte[] dataBytes = data.toString().getBytes(PKIUtil.DEFAULT_ENCODING);
				byte[] signatureBytes = newCallback.sign(dataBytes );

				String signature = new String(BASE64Coder.encode(signatureBytes), PKIUtil.DEFAULT_ENCODING);
				ksi.setSignature(signature);
				keystoreIndexDAO.attachDirty(ksi);
			}

			//call change password
			passwordAdminLocal.changeMasterPassword(newCallback);

			log(WARN, CHG_MASTER_KEY,
					"changeMasterKey realAlias:" + realAlias + " storeLocation:" + storeLocation + " storeType:" + storeType 
					+ " cipherAlgorithm:" + newCipherAlgo + " pbeKeyFactoryAlgorithm:" + newPBEKeyFacAlgo 
					+ " pbeKeyFactorySalt:" + newPBEKeyFacSalt + " pbeKeyFactoryIterations:" + newPBEKeyFacIterations 
					+ " pbeCipherAlgorithm:" + newPBECipherAlgo, SUCCESS);

		} catch (KeyServiceException e) {
			log(ERROR, CHG_MASTER_KEY,
					"changeMasterKey realAlias:" + realAlias + " storeLocation:" + storeLocation + " storeType:" + storeType 
					+ " cipherAlgorithm:" + newCipherAlgo + " pbeKeyFactoryAlgorithm:" + newPBEKeyFacAlgo 
					+ " pbeKeyFactorySalt:" + newPBEKeyFacSalt + " pbeKeyFactoryIterations:" + newPBEKeyFacIterations 
					+ " pbeCipherAlgorithm:" + newPBECipherAlgo, FAIL);

			throw e;
		} catch (Exception e) {
			log(ERROR, CHG_MASTER_KEY,
					"changeMasterKey realAlias:" + realAlias + " storeLocation:" + storeLocation + " storeType:" + storeType 
					+ " cipherAlgorithm:" + newCipherAlgo + " pbeKeyFactoryAlgorithm:" + newPBEKeyFacAlgo 
					+ " pbeKeyFactorySalt:" + newPBEKeyFacSalt + " pbeKeyFactoryIterations:" + newPBEKeyFacIterations 
					+ " pbeCipherAlgorithm:" + newPBECipherAlgo, FAIL);
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1,
					"changeMasterKey realAlias:" + realAlias + " storeLocation:" + storeLocation + " storeType:" + storeType 
					+ " cipherAlgorithm:" + newCipherAlgo + " pbeKeyFactoryAlgorithm:" + newPBEKeyFacAlgo 
					+ " pbeKeyFactorySalt:" + newPBEKeyFacSalt + " pbeKeyFactoryIterations:" + newPBEKeyFacIterations 
					+ " pbeCipherAlgorithm:" + newPBECipherAlgo, e);
		}
	}

	/**
	 * Remove the EJB.
	 */
	@Remove
	public void remove() {
		callback.purge();
		callback = null;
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

	@PostConstruct
	private void pc() {
		try {
			Properties runtimeProperties = getRuntimeProperties();
			keystoreIndexDAO.setRuntimeProperties(runtimeProperties);
			keystoreInfoDAO.setRuntimeProperties(runtimeProperties);
			iseq.setRuntimeProperties(runtimeProperties);
		} catch (RuntimeException e) {
			logError("Runtime exception raised in pc", e);
			throw e;
		} catch (Exception e) {
			logError("Exception raised in pc", e);
			throw new RuntimeException(e);
		}
	}

	// this method is used to cope with the immature support of CDI in stateful bean environment
	@PostActivate
	private void pa() {
		InitialContext context = null;
		try {
			context = new InitialContext();
			BeanManager beanManager = (BeanManager) context.lookup("java:comp/BeanManager");
			context.close(); context = null;

			if (m_logger == null) {
				Bean<ILogger> loggerBean = (Bean<ILogger>) beanManager.getBeans(ILogger.class).iterator().next();
				m_logger = (ILogger) beanManager.getReference(loggerBean, ILogger.class, beanManager.createCreationalContext(loggerBean));
			}

			Properties runtimeProperties = getRuntimeProperties();

			if (keystoreIndexDAO == null) {
				Bean<IKeyStoreIndexDAO> keyStoreIndexDAOBean = (Bean<IKeyStoreIndexDAO>) beanManager.getBeans(IKeyStoreIndexDAO.class).iterator().next();
				keystoreIndexDAO = (IKeyStoreIndexDAO) beanManager.getReference(keyStoreIndexDAOBean, IKeyStoreIndexDAO.class, beanManager.createCreationalContext(keyStoreIndexDAOBean));
				keystoreIndexDAO.setRuntimeProperties(runtimeProperties);
			}

			if (keystoreInfoDAO == null) {
				Bean<IKeyStoreInfoDAO> keystoreInfoDAOBean = (Bean<IKeyStoreInfoDAO>) beanManager.getBeans(IKeyStoreInfoDAO.class).iterator().next();
				keystoreInfoDAO = (IKeyStoreInfoDAO) beanManager.getReference(keystoreInfoDAOBean, IKeyStoreInfoDAO.class, beanManager.createCreationalContext(keystoreInfoDAOBean));
				keystoreInfoDAO.setRuntimeProperties(runtimeProperties);
			}

			if (iseq == null) {
				Bean<ISequenceGenerator> sequenceGeneratorBean = (Bean<ISequenceGenerator>) beanManager.getBeans(ISequenceGenerator.class).iterator().next();
				iseq = (ISequenceGenerator) beanManager.getReference(sequenceGeneratorBean, ISequenceGenerator.class, beanManager.createCreationalContext(sequenceGeneratorBean));
				iseq.setRuntimeProperties(runtimeProperties);
			}
		} catch (Exception e) {
			logError("Exception raised after EJB activation", e);
		} finally {
			try {
				if (context != null) context.close();
			} catch (Exception ignore) {}
		}
	}

	/**
	 * NOTE: DO NOT CACHE KEYSTORE OBJECT AS IT WILL BE OUT-OF-SYNC
	 *       IF THE UNDERLYING KEYSTORE CHANGES.
	 * @throws KeyStoreException
	 * @throws IOException
	 * @throws CertificateException
	 * @throws NoSuchAlgorithmException
	 * @throws NoSuchProviderException
	 */
	private KeyStore getKeyStore(String storeLocation, String storeType, String provider, char[] keystorePassword)
			throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, NoSuchProviderException {

		logInfo("=>getKeyStore");
		//access the keystore
		KeyStore ks = null;
		if (provider == null || "".equals(provider.trim())) {
			ks = KeyStore.getInstance(storeType);
		} else {
			ks = KeyStore.getInstance(storeType, provider);
		}

		if (storeLocation != null && !"".equals(storeLocation.trim())) {
			FileInputStream fis = null;
			try {
				fis = new FileInputStream(storeLocation);
				//load the keystore with password
				if (fis.available() > 0) {
					ks.load(fis, keystorePassword);
				}
			} catch (Exception e) {
				logError("getKeyStore,load. location:" + storeLocation, e);
				if (fis != null) {
					try {
						fis.close();
					} catch (Exception ignored) {}
				}

				ks.load(null, keystorePassword);
			}
		} else {
			//no file location, try anyway
			ks.load(null, keystorePassword);
		}

		logInfo("<=getKeyStore");

		return ks;
	}


	private boolean verifyKeyStoreIndexEntry(KeyStoreIndex ksi, Certificate cert)
			throws KeyServiceException {
		byte[] dataBytes = null;
		byte[] signatureBytes = null;

		//This allows non Two-factor authentications
		//Certificate is not available, ignore signature checking
		if (cert == null) {
			return true;
		}
		String hashAlgo = null;
		try {
			hashAlgo = getRuntimeProperties().getProperty(Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);
		} catch (IOException e) {
			throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "Cannot read runtime properties.", e);
		}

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
			if (!sig.verify(signatureBytes)) {
				logInfo("=== KeyStoreIndex FAIL signature test ===");
				logInfo("Using signature provider:" + sig.getProvider().getName());
				logInfo("Cert:" + ( new String(BASE64Coder.encode(cert.getEncoded())) ));
				logInfo("Using sigAlgo:" + sig.getAlgorithm() + "Provider:" + sig.getProvider().getName());
				logInfo("Signature class:" + sig.getClass().getName());
				logInfo("Temper data content:" + data.toString());
				logInfo("Temper data bytes:" + dataBytes.length + " content:" + byteArrayToHexString(dataBytes));
				logInfo("Signature bytes:" + signatureBytes.length + " content:" + byteArrayToHexString(signatureBytes));
				return false;
			}
			return true;
		} catch (NoSuchAlgorithmException e) {
			return false;
		} catch (InvalidKeyException e) {
			return false;
		} catch (SignatureException e) {
			return false;
		} catch (UnsupportedEncodingException e1) {
			return false; //never happens
		} catch (CertificateEncodingException e) {
			return false; //from cert.getEncoded()
		}
	}

	private String date2String(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat(DatetimeUtils.RM_DATE_FORMAT_WITH_SECOND);
		return sdf.format(date);
	}

	private void log(int level, String action, String message, String result) {
		String user = m_sessionContext.getCallerPrincipal().getName();
		StringBuffer sb = new StringBuffer();
		sb.append(action).append(" user:").append(user);
		sb.append(" ").append(message).append(" result:").append(result);

		switch (level) {
		case FATAL:
			logFatal(sb.toString());
			break;
		case ERROR:
			logError(sb.toString());
			break;
		case WARN:
			logWarn(sb.toString());
			break;
		case INFO:
			logInfo(sb.toString());
			break;
		case DEBUG:
			logDebug(sb.toString());
			break;
		}

	}

	private static String byteArrayToHexString(byte in[]) {
		byte ch = 0x00;
		int i = 0;
		if (in == null || in.length <= 0) {
			return null;
		}

		String pseudo[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};

		StringBuffer out = new StringBuffer(in.length * 2);

		while (i < in.length) {
			ch = (byte) ( in[i] & 0xF0 ); //Strip off high nibble

			ch = (byte) ( ch >>> 4 ); //shift the bits down

			ch = (byte) ( ch & 0x0F ); //must do this is high order bit is on!

			out.append(pseudo[ ch]); //convert the nibble to a String Character

			ch = (byte) ( in[i] & 0x0F ); //Strip off low nibble

			out.append(pseudo[ ch]); //convert the nibble to a String Character

			i++;
		}

		String rslt = new String(out);
		return rslt;
	}

	@Resource(name=APP_PROPERTIES_FILENAME)
	private String m_appPropertiesFilename = "/config/keyservice/keyservice_app.properties";

	@Resource
	private SessionContext m_sessionContext;
}
