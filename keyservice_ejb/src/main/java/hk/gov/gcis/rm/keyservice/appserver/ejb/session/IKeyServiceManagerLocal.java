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

import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.exception.PasswordStoreException;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Hashtable;
import jakarta.ejb.Local;

/**
 * Key service manager local business method.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2006/08/30 06:41:48  gary
 * <br/>Add expiring key/certificate alert job.
 * <br/>
 * <br/>Revision 1.9  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.8  2006/06/17 05:20:27  gary
 * <br/>Keep entries in sync.
 * <br/>
 * <br/>Revision 1.7  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.6  2006/06/15 04:41:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.5  2006/05/25 04:32:19  gary
 * <br/>Remove useless variable
 * <br/>
 * <br/>Revision 1.4  2006/05/22 11:36:17  gary
 * <br/>Add key service initialised checking and refresh password mechanism
 * <br/>
 * <br/>Revision 1.3  2006/05/16 11:36:53  gary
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
public interface IKeyServiceManagerLocal {

  /**
   * Initialise the key service with the master keystore password and key password.
   *
   * @see KeyServiceManagerEJB#init(char[], char[], String)
   * @param masterStorePassword Master keystore password.
   * @param masterKeyPassword Master key password.
   * @param callbackClass Classname for callback.
   * @throws Exception
   */
  public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
    throws Exception;

  /**
   * Returns if Key Management Utility has been initialized by the master key.
   *
   * @see KeyServiceManagerEJB#isInitialized()
   * @return true if initialized; false otherwise.
   */
  public boolean isInitialized();

  /**
   * Get password table (Internal use).
   *
   * @see KeyServiceManagerEJB#getPasswordStoreTable()
   * @return Hashtable
   */
  public Hashtable<String, char[]> getPasswordStoreTable();

  /**
   * Get internal password table (Internal use).
   *
   * @see KeyServiceManagerEJB#getInternalPasswordStoreTable()
   * @return Hashtable
   */
  public Hashtable<String, char[]> getInternalPasswordStoreTable();

  /**
   * Get mater certificate.
   *
   * @see KeyServiceManagerEJB#getMasterCertificate()
   * @return Certificate
   */
  public Certificate getMasterCertificate();

  /**
   * Add a user password (internal use)
   *
   * @see KeyServiceManagerEJB#addPassword(String, String, char[])
   * @param id ID
   * @param usage Usage
   * @param newPassword new password
   */
  public void addPassword(String id, String usage, char[] newPassword);

  /**
   * Add an internal password (internal use)
   *
   * @see KeyServiceManagerEJB#addInternalPassword(String, String, char[])
   * @param id ID
   * @param usage Internal usages always start with INTERNAL
   * @param newPassword new password
   */
  public void addInternalPassword(String id, String usage, char[] newPassword);

  /**
   * Delete a user password (internal use)
   *
   * @see KeyServiceManagerEJB#deletePassword(String, String)
   * @param id ID
   * @param usage Usage
   * @throws Exception
   * @throws IOException
   */
  public void deletePassword(String id, String usage);

  /**
   * Delete an internal password (internal use)
   *
   * @see KeyServiceManagerEJB#deleteInternalPassword(String, String)
   * @param id ID
   * @param usage Usage
   * @throws Exception
   * @throws IOException
   */
  public void deleteInternalPassword(String id, String usage);

  /**
   * Refresh passwords, re-read from database.
   *
   * @see KeyServiceManagerEJB#refreshPasswords()
   * @return true if refresh occurred, false otherwise.
   * @throws KeyServiceException
   */
  public boolean refreshPasswords()
    throws KeyServiceException;

  /**
   * Get master password (internal use).
   *
   * @see KeyServiceManagerEJB#getMasterPassword()
   * @return master password.
   */
  public char[] getMasterPassword();

  /**
   * Checks if any keys or certificates are due to expire
   * but yet to have a replacment.<br/>
   *
   * @throws KeyServiceException exception in operation.
   */
  public void checkExpiringKeyCert()
    throws KeyServiceException;
}
