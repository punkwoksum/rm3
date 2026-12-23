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

import hk.gov.gcis.rm.keyservice.authentication.IAuthenticationCallback;
import hk.gov.gcis.rm.keyservice.exception.PasswordStoreException;

import java.util.ArrayList;
import jakarta.ejb.Local;

/**
 * Password admin local interface.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.17  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.16  2006/08/29 01:42:21  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.15  2006/06/29 11:53:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.14  2006/06/15 10:11:18  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.13  2006/06/15 07:37:47  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.12  2006/05/22 11:33:32  gary
 * <br/>changeMasterPassword auto generate secure random
 * <br/>
 * <br/>Revision 1.11  2006/05/16 10:21:21  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.10  2006/05/16 10:19:54  gary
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
public interface IPasswordAdminLocal {

  /**
   * Initialize the key service with the master store password and key password.
   * This step must be executed first before others.
   *
   * @see PasswordAdminEJB#init(char[], char[], String)
   * @param masterStorePassword Store password for two factor authentication
   * @param masterKeyPassword Key password for two factor authentication
   * @param callbackClass Fully qualified callback classname
   * @throws Exception
   */
  public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
    throws Exception;

  /**
   * Add a password (user).
   *
   * @see PasswordAdminEJB#addPassword(String, String, char[])
   * @param id ID
   * @param usage Usage
   * @param newPassword New password
   * @return primary key
   * @throws PasswordStoreException
   */
  public String addPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException;

  /**
   * Add an internal password (Internal use only).
   *
   * @see PasswordAdminEJB#addInternalPassword(String, String, char[])
   * @param id ID
   * @param usage Internal usages always start with INTERNAL
   * @param newPassword new password
   * @return primary key
   * @throws PasswordStoreException
   */
  public String addInternalPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException;

  /**
   * Change a user password.
   *
   * @see PasswordAdminEJB#changePassword(String, String, char[])
   * @param id ID
   * @param usage Usage
   * @param newPassword New password
   * @return primary key
   * @throws PasswordStoreException
   */
  public String changePassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException;

  /**
   * Change an internal password (Internal use only).
   *
   * @see PasswordAdminEJB#changeInternalPassword(String, String, char[])
   * @param id ID
   * @param usage Usage
   * @param newPassword new password
   * @return primary key
   * @throws PasswordStoreException
   */
  public String changeInternalPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException;

  /**
   * Delete a user password.
   *
   * @see PasswordAdminEJB#deletePassword(String, String)
   * @param id ID
   * @param usage Usage
   * @throws PasswordStoreException
   */
  public void deletePassword(String id, String usage)
    throws PasswordStoreException;

  /**
   * Delete an internal password (Internal use only).
   *
   * @see PasswordAdminEJB#deleteInternalPassword(String, String)
   * @param id ID
   * @param usage Usage
   * @throws PasswordStoreException
   */
  public void deleteInternalPassword(String id, String usage)
    throws PasswordStoreException;

  /**
   * Retrieve a list of all id and usages of passwords.
   *
   * @see PasswordAdminEJB#retrieveAllPasswords()
   * @return ArrayList of PasswordStoreVO
   * @throws PasswordStoreException
   */
  public ArrayList retrieveAllPasswords()
    throws PasswordStoreException;

  /**
   * Change master password.   Change the master encryption password for the database.
   * If used in a cluster, all other instances of KeyServiceManager must be re-started/ re-initiated.
   * Should only be used with extreme caution.
   *
   * @see PasswordAdminEJB#changeMasterPassword()
   * @throws PasswordStoreException
   */
  public void changeMasterPassword()
    throws PasswordStoreException;

  /**
   * Change master password.   Change the master encryption password for the database.
   * If used in a cluster, all other instances of KeyServiceManager must be re-started/ re-initiated.
   * Should only be used with extreme caution.
   *
   * @see PasswordAdminEJB#changeMasterPassword()
   * @param pcallback Callback class provided in order to replace a new signature.
   * @throws PasswordStoreException
   */
  public void changeMasterPassword(IAuthenticationCallback pcallback)
    throws PasswordStoreException;

  /**
   * Remove the bean.
   */
  public void remove();
}
