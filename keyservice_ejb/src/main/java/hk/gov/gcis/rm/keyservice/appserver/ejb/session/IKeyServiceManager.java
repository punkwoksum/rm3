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

import jakarta.ejb.Remote;

/**
 * Key service manager remote business method.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2006/08/30 06:41:48  gary
 * <br/>Add expiring key/certificate alert job.
 * <br/>
 * <br/>Revision 1.7  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.6  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.5  2006/06/15 04:41:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/05/22 11:36:17  gary
 * <br/>Add key service initialised checking and refresh password mechanism
 * <br/>
 * <br/>Revision 1.3  2006/05/16 11:37:15  gary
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
public interface IKeyServiceManager {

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
   * @return true if initialized, false otherwise
   */
  public boolean isInitialized();

  /**
   * Refresh passwords, re-read from database.
   *
   * @see KeyServiceManagerEJB#refreshPasswords()
   * @return true if refresh occurred, false otherwise
   * @throws KeyServiceException
   */
  public boolean refreshPasswords()
    throws KeyServiceException;

  /**
   * Checks if any keys or certificates are due to expire
   * but yet to have a replacment.<br/>
   *
   * @throws KeyServiceException exception in operation.
   */
  public void checkExpiringKeyCert()
    throws KeyServiceException;

}
