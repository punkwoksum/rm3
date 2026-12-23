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
import hk.gov.gcis.ss.messaging.client.MessagingClient;

import java.util.Properties;
import java.security.KeyStoreException;

import jakarta.ejb.Remote;

/**
 * Password operations remote business method.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.11  2006/10/04 02:57:44  gary
 * <br/>Add new method for trust alias.
 * <br/>
 * <br/>Revision 1.10  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/06/30 03:08:47  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.8  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.7  2006/06/27 08:33:52  stanley
 * <br/>add getMessagingClientWithIDUsage(String id, String usage, Properties prop)
 * <br/>
 * <br/>Revision 1.6  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.5  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.4  2006/06/15 04:44:28  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/17 02:13:28  gary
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
public interface IPasswordOperations {

  /**
   * Retrieve an external password (user password) by the id and usage.
   *
   * @see PasswordOperationsEJB#retrieve(String, String)
   * @param id ID
   * @param usageType The id, usageType forms a unique identifier associated with the password.
   *                  Usage type should be something that can signify the usage of the password.
   * @return password
   * @throws KeyStoreException
   */
  public char[] retrieve(String id, String usageType)
    throws KeyStoreException;

  /**
   * Verifies (compare) an external password (user password).
   *
   * @see PasswordOperationsEJB#verify(String, String, char[])
   * @param id ID
   * @param usageType Usage
   * @param password Password
   * @return true if password is correct, false otherwise.
   * @throws KeyStoreException
   */
  public boolean verify(String id, String usageType, char[] password)
    throws KeyStoreException;

  /**
   * Create a EGIS messaging client using WSS username-password as security method.
   *
   * @see PasswordOperationsEJB#getMessagingClientWithIDUsage(String, String)
   * @param id passphrase ID
   * @param usage passphrase usage
   * @return MessagingClient	EGIS MessagingClient object
   * @throws KeyServiceException
   */
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage)
    throws KeyServiceException;

  /**
   * Create a EGIS messaging client using WSS username-password as security method.
   *
   * @see PasswordOperationsEJB#getMessagingClientWithIDUsage(String, String, Properties)
   * @param id passphrase ID
   * @param usage passphrase usage
   * @param prop Other properties for EGIS MessagingClient
   * @return EGIS MessagingClient
   * @throws KeyServiceException
   */
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage, Properties prop)
    throws KeyServiceException;

  /**
   * Create a EGIS messaging client using WSS username-password as security method.
   *
   * @see PasswordOperationsEJB#getMessagingClientWithIDUsage(String, String, String, Properties)
   * @param id passphrase ID
   * @param usage passphrase usage
   * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
   *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
   * @param props Other properties for EGIS MessagingClient
   * @return MessagingClient	EGIS MessagingClient object
   * @throws KeyServiceException exception in operation.
   */
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage, String trustFriendlyAlias, Properties props)
    throws KeyServiceException;
}
