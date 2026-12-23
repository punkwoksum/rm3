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

import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Date;
import java.util.Properties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.EJB;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.inject.Inject;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.keyservice.exception.CertificateNotFoundException;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.exception.KeyStoreInfoRecordTemperedException;
import hk.gov.gcis.rm.keyservice.exception.PasswordNotFoundException;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreIndexDAO;
import hk.gov.gcis.ss.messaging.client.MessagingClient;
import hk.gov.gcis.ss.messaging.client.PropertyNames;

/**
 * This EJB contains operations dealing with passwords, both internal and external (users passwords).<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.30  2014/03/20 08:08:11  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.29  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.28  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.27  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.26  2007/02/01 10:49:36  stanley
 * <br/>remove @run-as-principal-name weblogic, replace by weblogic-run-as-role-assignment.xml
 * <br/>
 * <br/>Revision 1.25  2007/01/31 06:58:40  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.24  2006/10/31 04:29:10  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.23  2006/10/27 11:02:05  gary
 * <br/>Add ejb reference.
 * <br/>
 * <br/>Revision 1.22  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.21  2006/09/15 03:05:15  gary
 * <br/>Add trust alias.
 * <br/>
 * <br/>Revision 1.20  2006/08/02 07:19:31  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.19  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.18  2006/06/30 03:09:30  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.17  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.16  2006/06/27 08:55:38  stanley
 * <br/>1) add getMessagingClientWithIDUsage(String id, String usage, Properties prop)
 * <br/>2) remove attribute on class level ejb.permission
 * <br/>
 * <br/>Revision 1.15  2006/06/23 12:18:22  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.14  2006/06/17 05:24:02  gary
 * <br/>Keep entries in sync.
 * <br/>
 * <br/>Revision 1.13  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.12  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.11  2006/05/22 11:38:27  gary
 * <br/>Add signature for password table
 * <br/>
 * <br/>Revision 1.10  2006/05/17 02:13:28  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateless(name="PasswordOperations")
@TransactionAttribute(SUPPORTS)
@DenyAll
@RunAs("keyservice_internal")
public class PasswordOperationsEJB extends EJBBase implements IPasswordOperations, IPasswordOperationsLocal {

  /**
   * Initialization flag.
   */
  protected boolean initialized = false;

  private Certificate masterCertificate = null;

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "KeyServiceManager!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManagerLocal")
  private IKeyServiceManagerLocal ksml;

  @Inject
  private IKeyStoreIndexDAO keystoreIndexDAO;

  private static final int DEBUG = 1;
  private static final int INFO = 2;
  private static final int WARN = 3;
  private static final int ERROR = 4;
  private static final int FATAL = 5;

  private static final String RETRIEVE_PWD_ACTION = "[RetrievePwd]";
  private static final String VERIFY_PWD_ACTION = "[VerifyPwd]";

  private static final String SUCCESS = "success";
  private static final String FAIL = "fail";

  @PostConstruct
  private void pc() {
    try {
      Properties runtimeProperties = getRuntimeProperties();
      keystoreIndexDAO.setRuntimeProperties(runtimeProperties);

      if (!ksml.isInitialized()) {
        throw new Exception("KeyServiceManager has not been initialized.");
      }

      masterCertificate = ksml.getMasterCertificate();

      initialized = true;
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  /**
   * Retrieve an external password (user password) by the id and usage.
   *
   * @param id ID
   * @param usageType The id, usageType forms a unique identifier associated with the password.
   *                  Usage type should be something that can signify the usage of the password.
   * @return password Null if no password was found.
   * @throws KeyStoreException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public char[] retrieve(String id, String usageType)
    throws KeyStoreException {
    if (!initialized) {
      throw new KeyStoreException("KeyService has not been initialized.");
    }

    char[] password = (char[]) ksml.getPasswordStoreTable().get(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usageType);
    if (password == null) {
      log(INFO, RETRIEVE_PWD_ACTION, "No password found, refreshing for id:" + id + " usage:" + usageType, FAIL);
      //refresh passwords
      try {
        if (ksml.refreshPasswords()) {
          return retrieve(id, usageType);
        }
        return null;
      } catch (Exception e) {
        log(ERROR, RETRIEVE_PWD_ACTION, "Refresh password failed", FAIL);
        return null;
      }
    }
    log(INFO, RETRIEVE_PWD_ACTION, "id:" + id + " usage:" + usageType, SUCCESS);

    return password;
  }

  /**
   * Retrieves an internal password. Not for external usage.
   *
   * @param pk Primary key
   * @param usageType Usage
   * @return password
   * @throws KeyServiceException exception in operation or password not found.
   */
  @RolesAllowed("keyservice_internal")
  public char[] retrieveKeystorePassword(String pk, String usageType)
    throws KeyServiceException {
    if (!initialized) {
      throw new KeyServiceException(ErrorCodes.ERROR_KEY_SERVICE_NOT_INITIALIZED, "KeyService has not been initialized.");
    }

    char[] password = (char[]) ksml.getInternalPasswordStoreTable().get(pk + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usageType); //PK of keystoreinfo
    if (password == null || password.length == 0) {
      throw new PasswordNotFoundException(pk, usageType);
    }
    return password;
  }

  /**
   * Verifies (compare) an external password (user password).
   *
   * @param id ID
   * @param usageType Usage
   * @param password Password
   * @return true if the given password matches the id, usageType.  false otherwise.
   * @throws KeyStoreException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public boolean verify(String id, String usageType, char[] password)
    throws KeyStoreException {
    if (!initialized) {
      throw new KeyStoreException("KeyService has not been initialized.");
    }

    char[] retrievedPassword = retrieve(id, usageType);

    return Arrays.equals(retrievedPassword, password);
  }

  /**
   * Create a EGIS messaging client using WSS username-password as security method.
   *
   * @param id passphrase ID
   * @param usage passphrase usage
   * @return MessagingClient	EGIS MessagingClient object
   * @throws KeyServiceException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage)
    throws KeyServiceException {
    return getMessagingClientWithIDUsage(id, usage, null);
  }

  /**
   * Create a EGIS messaging client using WSS username-password as security method.
   *
   * @param id passphrase ID
   * @param usage passphrase usage
   * @param props Other properties for EGIS MessagingClient
   * @return MessagingClient	EGIS MessagingClient object
   * @throws KeyServiceException exception in operation.
   */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage, Properties props)
    throws KeyServiceException {
    return getMessagingClientWithIDUsage(id, usage, null, props);
  }

  	/**
	 * Create a EGIS messaging client using WSS username-password as security method.
	 *
	 * @param id passphrase ID
	 * @param usage passphrase usage
	 * @param trustFriendlyAlias Trusted friendly alias for authenticating server.  Highly recommended to specify.
	 *                           If this value is null, the system property -Djavax.net.ssl.trustStore= will be used instead.
	 * @param properties Other properties for EGIS MessagingClient
	 * @return MessagingClient	EGIS MessagingClient object
	 * @throws KeyServiceException exception in operation.
	 */
  @RolesAllowed({"keyservice_readonly", "keyservice_admin", "keyservice_internal"})
  public MessagingClient getMessagingClientWithIDUsage(String id, String usage, String trustFriendlyAlias, Properties properties)
    throws KeyServiceException {
    char[] password = new char[0];
    try {
      if (!initialized) {
        throw new KeyStoreException("KeyService has not been initialized.");
      }

      Properties props = null;
      if (properties == null)
        props = getRuntimeProperties();
      else {
        props = new Properties();
        props.putAll(properties);
      }

      props.setProperty(PropertyNames.AUTH_TYPE_PROPERTY, PropertyNames.AUTH_WSS_USERNAME_PASSWORD);
      props.setProperty(PropertyNames.WSS_USERNAME_PROPERTY, id);

      password = retrieve(id, usage);
      if (password == null || password.length == 0) {
        throw new PasswordNotFoundException(id, usage);
      }

      props.setProperty(PropertyNames.WSS_PASSWORD_PROPERTY, new String(password));

      //TRUST STORE
      if (trustFriendlyAlias != null) {
        Date today = new Date();
        ///////////////////////////////////////
        //Access the truststore.
        KeyStoreIndex ksiTrust = keystoreIndexDAO.findByFriendlyAlias(trustFriendlyAlias, today);
        if (ksiTrust == null) {
          throw new CertificateNotFoundException(trustFriendlyAlias, today);
        }
        //verify the entry
        if (!KeyOperationsEJB.verifyKeyStoreIndexEntry(ksiTrust, masterCertificate, getRuntimeProperties())) {
          logWarn("This KeyStoreInfo record has been tempered. trustFriendlyAlias:" + trustFriendlyAlias + " date:" + today);
          throw new KeyStoreInfoRecordTemperedException(trustFriendlyAlias, today);
        }
        char[] trustStorePwd = retrieveKeystorePassword(ksiTrust.getKeyStoreInfo().getKeyStoreInfoId(),
          KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEYSTORE);
        props.put(PropertyNames.TRUST_STORE_FILE_NAME_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreLocation());
        props.put(PropertyNames.TRUST_STORE_PASSWORD_PROPERTY, new String(trustStorePwd));
        props.put(PropertyNames.TRUST_STORE_TYPE_PROPERTY, ksiTrust.getKeyStoreInfo().getStoreType());
      }

      MessagingClient mclient = new MessagingClient(props);
      return mclient;
    } catch (KeyServiceException e) {
      logError("getMessagingClientWithIDUsage", e);
      throw e;
    } catch (Exception e) {
      logError("getMessagingClientWithIDUsage", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "getMessagingClientWithIDUsage", e);
    }
    finally {
      if(password!=null) {
        Arrays.fill(password, ' ');
      }
    }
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

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/keyservice/keyservice_app.properties";

  @Resource
  private SessionContext m_sessionContext;
}
