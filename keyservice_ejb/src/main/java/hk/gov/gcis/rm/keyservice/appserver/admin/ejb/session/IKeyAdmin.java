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

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

import jakarta.ejb.Remote;

import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
/**
 * Key admin remote interface.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2015/04/08 12:18:42  kai
 * <br/>Encryption algorithm of master key is changed to configurable
 * <br/>
 * <br/>Revision 1.4  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.21  2012/02/07 05:49:41  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.20  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.19  2006/10/24 07:57:28  gary
 * <br/>Fix javadoc.
 * <br/>
 * <br/>Revision 1.18  2006/08/29 01:42:21  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.17  2006/07/11 14:13:10  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.16  2006/06/29 11:53:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.15  2006/06/15 10:01:52  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.14  2006/06/15 07:37:47  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.13  2006/06/02 03:58:45  gary
 * <br/>Add business method change master key.
 * <br/>
 * <br/>Revision 1.12  2006/05/22 11:32:57  gary
 * <br/>Add method getAliasesFromKeyStore
 * <br/>
 * <br/>Revision 1.11  2006/05/16 10:21:21  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.10  2006/05/16 10:19:18  gary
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
public interface IKeyAdmin {

	/**
	 * Initialize the key service with the master store password and key password.
	 * This step must be executed first before others.
	 *
	 * @see KeyAdminEJB#init(char[], char[], String)
	 * @param masterStorePassword Store password for two factor authentication
	 * @param masterKeyPassword Key password for two factor authentication
	 * @param callbackClass Fully qualified callback classname
	 * @throws Exception
	 */
	public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
			throws Exception;

	/**
	 * Add a trusted certificate.
	 *
	 * @see KeyAdminEJB#addCertificate(String, String, Date, Date, String, String, String, char[])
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
			throws KeyServiceException;

	/**
	 * Add a private key.
	 *
	 * @see KeyAdminEJB#addKey(String, String, Date, Date, String, String, String, char[], char[])
	 * @param friendlyAlias Assign a friendly alias for the certificate
	 * @param realAlias The real alias inside the keystore to identify the certificate
	 * @param validFrom Key valid from date
	 * @param validTo Key valid to date
	 * @param storeLocation The keystore location of this key
	 * @param storeType The store type of the keystore (PKCS12, JKS, NCIPHER.SWORLD)
	 * @param provider Provider for this keystore.  null recommended.
	 * @param keystorePassword Password required to open the keystore containing the key.
	 * @param keyPassword Password required to open the key within the keystore.
	 * @throws KeyServiceException exception in operation.
	 */
	public void addKey(String friendlyAlias, String realAlias, Date validFrom, Date validTo, String storeLocation, String storeType, String provider, char[] keystorePassword, char[] keyPassword)
			throws KeyServiceException;

	/**
	 * Change validity and or passwords for certs and keys.
	 *
	 * @see KeyAdminEJB#changeValidPeriodAndPasswords(String, Date, Date, Date, String, String)
	 * @param friendlyAlias Assign a friendly alias for the certificate
	 * @param oldValidFrom Old Key or Certificate valid from date
	 * @param newValidFrom New Key or Certificate valid from date
	 * @param newValidTo New Key or Certificate valid to date
	 * @param keystorePassword New keystore password (only if changed)
	 * @param keyPassword New key password (only if changed)
	 * @throws KeyServiceException
	 */
	public void changeValidPeriodAndPasswords(String friendlyAlias, Date oldValidFrom, Date newValidFrom, Date newValidTo, String keystorePassword, String keyPassword)
			throws KeyServiceException;

	/**
	 * Retrieves all aliases names in key store.
	 *
	 * @see KeyAdminEJB#getAliasesFromKeyStore(String, String, String, char[])
	 * @param storeLocation Store location
	 * @param storeType Store type
	 * @param provider Provider
	 * @param keystorePassword Keystore password
	 * @return ArrayList of key alias names
	 * @throws KeyServiceException
	 */
	public ArrayList getAliasesFromKeyStore(String storeLocation, String storeType, String provider, char[] keystorePassword)
			throws KeyServiceException;

	/**
	 * Delete a trusted certificate.
	 *
	 * @see KeyAdminEJB#deleteCert(String, Date)
	 * @param friendlyAlias Delete the underlying key with the given friendly alias.
	 * @param oldValidFrom Valid from date of the certificate to be deleted
	 * @throws KeyServiceException
	 */
	public void deleteCert(String friendlyAlias, Date oldValidFrom)
			throws KeyServiceException;

	/**
	 * Delete a private key.
	 *
	 * @see KeyAdminEJB#deleteKey(String, Date, char[])
	 * @param friendlyAlias Delete the underlying key with the given friendly alias.
	 * @param oldValidFrom The valid from date of the friendly alias to be deleted.
	 * @param password Key password for confirmation.
	 * @throws KeyServiceException
	 */
	public void deleteKey(String friendlyAlias, Date oldValidFrom, char[] password)
			throws KeyServiceException;

	/**
	 * This is used for the admin page home online screen.
	 *
	 * @see KeyAdminEJB#getAllEntries()
	 * @return Map of (keyStoreIndexID, KeyStoreIndexVO)
	 * @throws KeyServiceException
	 */
	public Map getAllEntries()
			throws KeyServiceException;

	/**
	 * This is used for the admin page home online screen.
	 *
	 * @see KeyAdminEJB#getByCriteria(String, String)
	 * @param friendlyAlias Friendly alias.
	 * @param validity VALIDITY_ALL | VALIDITY_EXPIRED | VALIDITY_VALID | VALIDITY_NOT_YET_VALID
	 * @return Map of (keyStoreIndexID, KeyStoreIndexVO)
	 * @throws KeyServiceException
	 */
	public Map getByCriteria(String friendlyAlias, String validity)
			throws KeyServiceException;

	/**
	 * Change the master key.
	 *
	 * @see KeyAdminEJB#changeMasterKey(String, String, String, char[], char[], char[], char[], String, String, String)
	 * @param realAlias Alias for the new master key
	 * @param storeLocation Location of new master key
	 * @param storeType Type for the new master key
	 * @param oldMasterStorePassword Old master store password.
	 * @param oldMasterKeyPassword Old master key password
	 * @param newMasterStorePassword New master store password
	 * @param newMasterKeyPassword New master key password
	 * @param newHashAlgo new hash algorithm
	 * @param newCipherAlgo new cipher algorithm
	 * @param callbackClass call back class in string
	 * @throws KeyServiceException
	 */
	public void changeMasterKey(String realAlias, String storeLocation, String storeType, char[] oldMasterStorePassword, char[] oldMasterKeyPassword, char[] newMasterStorePassword, char[] newMasterKeyPassword, String newHashAlgo, String newCipherAlgo, String newPBEKeyFacAlgo, String newPBEKeyFacSalt, String newPBEKeyFacIterations, String newPBECipherAlgo, String callbackClass)
			throws KeyServiceException;

	/**
	 * Remove the bean.
	 */
	public void remove();
}
