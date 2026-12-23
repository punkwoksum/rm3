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

import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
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
import jakarta.enterprise.inject.spi.Bean;
import jakarta.enterprise.inject.spi.BeanManager;
import jakarta.inject.Inject;
import javax.naming.InitialContext;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.javaee.logging.ILogger;
import hk.gov.gcis.rm.common.javaee.service.sequencegenerator.ISequenceGenerator;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManagerLocal;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.KeyServiceManagerEJB;
import hk.gov.gcis.rm.keyservice.authentication.IAuthenticationCallback;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.PasswordStoreException;
import hk.gov.gcis.rm.keyservice.jpa.PasswordStore;
import hk.gov.gcis.rm.keyservice.service.dao.IPasswordStoreDAO;
import hk.gov.gcis.rm.keyservice.service.dao.assembler.PasswordStoreAssembler;
import hk.gov.gcis.rm.keyservice.vo.PasswordStoreVO;

/**
 * For password administration.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.37  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.36  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.35  2012/02/07 05:49:41  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.34  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.33  2007/02/01 10:49:16  stanley
 * <br/>remove @run-as-principal-name weblogic, replace by weblogic-run-as-role-assignment.xml
 * <br/>
 * <br/>Revision 1.32  2007/01/31 06:56:59  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.31  2006/10/31 10:23:56  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.30  2006/10/27 11:01:44  gary
 * <br/>Add ejb reference.
 * <br/>
 * <br/>Revision 1.29  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.28  2006/08/29 01:42:21  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.27  2006/08/22 03:27:29  gary
 * <br/>Replace original sequence generator by UUID generator.
 * <br/>
 * <br/>Revision 1.26  2006/07/12 02:54:32  edmond
 * <br/>revise javadoc
 * <br/>
 * <br/>Revision 1.25  2006/07/11 14:13:10  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.24  2006/06/27 11:50:05  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.23  2006/06/27 08:33:01  stanley
 * <br/>trim space between role name
 * <br/>
 * <br/>Revision 1.22  2006/06/23 12:04:05  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.21  2006/06/17 05:20:12  gary
 * <br/>Keep entries in sync.
 * <br/>
 * <br/>Revision 1.20  2006/06/16 07:11:11  gary
 * <br/>Fix run as permission on password admin.
 * <br/>
 * <br/>Revision 1.19  2006/06/15 10:12:19  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.18  2006/06/15 07:37:48  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.17  2006/06/14 08:54:06  gary
 * <br/>Change password to passphrase
 * <br/>
 * <br/>Revision 1.16  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.15  2006/06/07 10:59:58  gary
 * <br/>minor bug fix
 * <br/>
 * <br/>Revision 1.14  2006/05/22 11:35:46  gary
 * <br/>Add signature for password table
 * <br/>
 * <br/>Revision 1.13  2006/05/16 11:27:27  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateful(name="PasswordAdmin")
@RolesAllowed({"keyservice_admin", "keyservice_internal"})
@RunAs("keyservice_internal")
public class PasswordAdminEJB extends EJBBase implements IPasswordAdmin, IPasswordAdminLocal {

  private IAuthenticationCallback callback = null;
  private Hashtable<String, char[]> passwordStoreTable = null;
  private Hashtable<String, char[]> internalPasswordStoreTable = null;
  private char[] masterPassword = null;
  private Properties runtimeProperties = null;

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "KeyServiceManager!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyServiceManagerLocal")
  private IKeyServiceManagerLocal ksm;

  @Inject
  private transient IPasswordStoreDAO pwdDAO;

  @Inject
  private transient ISequenceGenerator iSeq;

  private static final int DEBUG = 1;
  private static final int INFO = 2;
  private static final int WARN = 3;
  private static final int ERROR = 4;
  private static final int FATAL = 5;

  private static final String INIT_ACTION = "[InitPwdAdmin]";
  private static final String ADD_INT_PWD_ACTION = "[AddInternalPwd]";
  private static final String ADD_PWD_ACTION = "[AddPwd]";
  private static final String CHG_PWD_ACTION = "[ChgPwd]";
  private static final String DEL_PWD_ACTION = "[DeletePwd]";
  private static final String DEL_INT_PWD_ACTION = "[DeleteInternalPwd]";
  private static final String ENQUIRY_PWD_ACTION = "[EnquiryPwd]";
  private static final String CHG_MASTER_PWD_ACTION = "[ChgMasterPwd]";

  private static final String SUCCESS = "success";
  private static final String FAIL = "fail";

  public PasswordAdminEJB() {
    super();
  }

  /**
   * Initialize the key service with the master store password and key password.
   * This step must be executed first before others.
   *
   * @param masterStorePassword Store password for two factor authentication
   * @param masterKeyPassword Key password for two factor authentication
   * @param callbackClass Fully qualified callback classname
   * @throws Exception
   */
  public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
    throws Exception {
    try {
      runtimeProperties = getRuntimeProperties();

      ksm.init(masterStorePassword, masterKeyPassword, callbackClass);

      passwordStoreTable = ksm.getPasswordStoreTable();
      internalPasswordStoreTable = ksm.getInternalPasswordStoreTable();
      masterPassword = ksm.getMasterPassword();

      //use callback to help
      Class c = Class.forName(callbackClass);
      callback = (IAuthenticationCallback) c.getDeclaredConstructor().newInstance();
      callback.setMasterStorePassword(masterStorePassword);
      callback.setMasterKeyPassword(masterKeyPassword);
      callback.setRuntimeProperties(runtimeProperties);
      callback.init();

      log(INFO, INIT_ACTION, " callback class:" + callbackClass, SUCCESS);
    } catch (Exception e) {
      log(ERROR, INIT_ACTION, e.getMessage() + " callback class:" + callbackClass, FAIL);
      throw e;
    }

  }

  /**
   * Add a password (user).
   *
   * @param id Passphrase ID
   * @param usage Passphrase usage
   * @param newPassword New password
   * @return primary key
   * @throws PasswordStoreException exception in operation.
   */
  public String addPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException {

    try {
      if (usage == null || id == null || newPassword == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new password must be completed.");
      }

      //make sure usage is not one of the protected keywords
      if (usage.startsWith(KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "Usage type must not start with '" + KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX + "'");
      }

      //check it does not already exists
      if (passwordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "The user id:" + id + " usage:" + usage + " already exists.  Please delete first.");
      }

      //Write into DB
      String primaryKey = generateEntryAndPersist(true, id, usage, newPassword);

      //add to to hashtable, as plain text
      passwordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);

      ksm.addPassword(id, usage, newPassword);

      log(INFO, ADD_PWD_ACTION, "id:" + id + " usage:" + usage, SUCCESS);

      return primaryKey;

    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, ADD_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, ADD_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Add an internal password (Internal use only).
   *
   * @param id Passphrase ID
   * @param usage Internal usages always start with INTERNAL
   * @param newPassword new password
   * @return primary key
   * @throws PasswordStoreException exception in operation.
   */
  public String addInternalPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException {

    try {
      if (usage == null || id == null || newPassword == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new password must be completed.");
      }

      //check it does not already exists
      if (internalPasswordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "The user id:" + id + " usage:" + usage + " already exists.  Please delete first.");
      }

      //encrypt the password
      //Write into DB
      String primaryKey = generateEntryAndPersist(true, id, usage, newPassword);

      //add to to hashtable, as plain text
      internalPasswordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);

      ksm.addInternalPassword(id, usage, newPassword);

      log(INFO, ADD_INT_PWD_ACTION, " id:" + id + " usage:" + usage, SUCCESS);

      return primaryKey;

    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, ADD_INT_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, ADD_INT_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Change a user password.
   *
   * @param id Password ID
   * @param usage Password Usage
   * @param newPassword New password
   * @return primary key
   * @throws PasswordStoreException exception in operation.
   */
  public String changePassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException {

    String primaryKey = null;
    try {
      if (usage == null || id == null || newPassword == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new passphrase must be completed.");
      }
      //make sure usage is not one of the protected keywords
      if (usage.startsWith(KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "Usage type must not start with '" + KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX + "'");
      }

      //check it does exist
      if (!passwordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "The user id:" + id + " usage:" + usage + " do not exist.");
      }

      //update into DB
      primaryKey = generateEntryAndPersist(false, id, usage, newPassword);

      passwordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);

      ksm.addPassword(id, usage, newPassword);

      log(INFO, CHG_PWD_ACTION, "id:" + id + " usage:" + usage, SUCCESS);

      return primaryKey;

    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Change an internal password (Internal use only).
   *
   * @param id Password ID
   * @param usage Password Usage
   * @param newPassword new password
   * @return primary key
   * @throws PasswordStoreException exception in operation.
   */
  public String changeInternalPassword(String id, String usage, char[] newPassword)
    throws PasswordStoreException {

    try {
      if (usage == null || id == null || newPassword == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new passphrase must be completed.");
      }

      //check it does exist
      if (!internalPasswordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "The user id:" + id + " usage:" + usage + " do not exist.");
      }

      String primaryKey = null;
      //update into DB
      primaryKey = generateEntryAndPersist(false, id, usage, newPassword);

      //add to to hashtable, as plain text
      internalPasswordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);

      ksm.addInternalPassword(id, usage, newPassword);

      log(INFO, CHG_PWD_ACTION, " id:" + id + " usage:" + usage, SUCCESS);

      return primaryKey;

    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Delete a user password.
   *
   * @param id Password ID
   * @param usage Password Usage
   * @throws PasswordStoreException exception in operation.
   */
  public void deletePassword(String id, String usage)
    throws PasswordStoreException {

    try {
      if (usage == null || id == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new passphrase must be completed.");
      }

      //make sure usage is not one of the protected keywords
      if (usage.startsWith(KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1,
          "Usage type must not start with '" + KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX + "'");
      }

      //check it does exist
      if (!passwordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "The user id:" + id + " usage:" + usage + " does not exist.");
      }

      //lookup the primary key of password store
      PasswordStore pwdStore = pwdDAO.findByUserIdUsage(id, usage);

      //remove from DB.
      pwdDAO.delete(pwdStore);

      //remove from hashtable
      passwordStoreTable.remove(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage);

      ksm.deletePassword(id, usage);

      log(INFO, DEL_PWD_ACTION, "id:" + id + " usage:" + usage, SUCCESS);
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, DEL_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Delete an internal password (Internal use only).
   *
   * @param id Password ID
   * @param usage Password Usage
   * @throws PasswordStoreException exception in operation.
   */
  public void deleteInternalPassword(String id, String usage)
    throws PasswordStoreException {
    try {
      if (usage == null || id == null || "".equals(id) || "".equals(usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "ID, usage and new passphrase must be completed.");
      }

      //check it does exist
      if (!internalPasswordStoreTable.containsKey(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage)) {
        throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, "The user id:" + id + " usage:" + usage + " does not exist.");
      }

      //lookup the primary key of password store
      PasswordStore pwdStore = pwdDAO.findByUserIdUsage(id, usage);

      //remove from DB.
      pwdDAO.delete(pwdStore);

      //remove from hashtable
      internalPasswordStoreTable.remove(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage);

      ksm.deleteInternalPassword(id, usage);

      log(INFO, DEL_INT_PWD_ACTION, "id:" + id + " usage:" + usage, SUCCESS);
    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, DEL_INT_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, DEL_INT_PWD_ACTION, e.getMessage() + " id:" + id + " usage:" + usage, FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Retrieve a list of all id and usages of passwords.
   *
   * @return ArrayList of PasswordStoreVO
   * @throws PasswordStoreException exception in operation.
   */
  public ArrayList retrieveAllPasswords()
    throws PasswordStoreException {
    try {
      Iterator<PasswordStore> itor = pwdDAO.selectAll();
      ArrayList aList = new ArrayList();
      while (itor.hasNext()) {
        PasswordStoreVO pwdVO = PasswordStoreAssembler.assemble(itor.next());
        if (pwdVO.getUsageType().startsWith(KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX)) {
          continue;
        }
        pwdVO.setPassword(null); //not sent to online screen
        aList.add(pwdVO);
      }
      log(INFO, ENQUIRY_PWD_ACTION, "", SUCCESS);
      return aList;
    } catch (Exception e) {
      log(ERROR, ENQUIRY_PWD_ACTION, e.getMessage(), FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
    }
  }

  /**
   * Change master password.   Change the master encryption password for the database.
   * If used in a cluster, all other instances of KeyServiceManager must be re-started/ re-initiated.
   * Should only be used with extreme caution.
   *
   * @throws PasswordStoreException exception in operation.
   */
  public void changeMasterPassword()
    throws PasswordStoreException {
    changeMasterPassword(null);
  }

  /**
   * Change master password.   Change the master encryption password for the database.
   * If used in a cluster, all other instances of KeyServiceManager must be re-started/ re-initiated.
   * Should only be used with extreme caution.
   *
   * @param pcallback Callback class provided in order to replace a new signature.
   * @throws PasswordStoreException exception in operation.
   */
  public void changeMasterPassword(IAuthenticationCallback pcallback)
    throws PasswordStoreException {
    try {
      SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
      byte[] randomBytes = new byte[69];
      random.nextBytes(randomBytes);

      masterPassword = new String(BASE64Coder.encode(randomBytes), PKIUtil.DEFAULT_ENCODING).toCharArray();

      if (pcallback != null) {
        callback = pcallback;
      }

      //encrypt the new master password using the callback handler
      byte[] newEncryptedMasterPasswordBytes = callback.encrypt(new String(masterPassword).getBytes(PKIUtil.DEFAULT_ENCODING));
      String base64newEncryptedMasterPassword = new String(BASE64Coder.encode(newEncryptedMasterPasswordBytes),
        PKIUtil.DEFAULT_ENCODING);

      //persist to the password to DB
      PasswordStore masterPwd = pwdDAO.findByUserIdUsage(KeyServiceManagerEJB.MASTER_PASSWORD,
        KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX);
      if (masterPwd == null) {
        //creating new
        masterPwd = new PasswordStore();
        String pk = iSeq.getNext(IPasswordStoreDAO.SEQUENCE_NAME);
        masterPwd.setPasswordStoreId(pk);
        masterPwd.setUserId(KeyServiceManagerEJB.MASTER_PASSWORD);
        masterPwd.setUsageType(KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX);
      }
      masterPwd.setPassword(base64newEncryptedMasterPassword);

      StringBuffer sb = new StringBuffer();
      sb.append(masterPwd.getUserId()).append(masterPwd.getUsageType()).append(base64newEncryptedMasterPassword);
      byte[] signatureBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING) );
      String signature = new String(BASE64Coder.encode(signatureBytes), PKIUtil.DEFAULT_ENCODING);
      masterPwd.setSignature(signature);

      pwdDAO.attachDirty(masterPwd);

      reEncryptHelper(passwordStoreTable);
      reEncryptHelper(internalPasswordStoreTable);

      log(WARN, CHG_MASTER_PWD_ACTION, "", SUCCESS);
    } catch (PasswordStoreException e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_MASTER_PWD_ACTION, e.getMessage(), FAIL);
      throw e;
    } catch (Exception e) {
      m_sessionContext.setRollbackOnly();
      log(ERROR, CHG_MASTER_PWD_ACTION, e.getMessage(), FAIL);
      throw new PasswordStoreException(ErrorCodes.ERROR_CUSTOM_MSG_1, e.getMessage(), e);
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
      pwdDAO.setRuntimeProperties(runtimeProperties);
      iSeq.setRuntimeProperties(runtimeProperties);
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
		logDebug("PasswordAdminEJB.pa()");
    InitialContext context = null;
    try {
      context = new InitialContext();
      BeanManager beanManager = (BeanManager) context.lookup("java:comp/BeanManager");
      context.close(); context = null;

			if (m_logger == null) {
				logDebug("m_logger is null, lookup in BeanManager");
				Bean<ILogger> loggerBean = (Bean<ILogger>) beanManager.getBeans(ILogger.class).iterator().next();
				m_logger = (ILogger) beanManager.getReference(loggerBean, ILogger.class, beanManager.createCreationalContext(loggerBean));
			}

      Properties runtimeProperties = getRuntimeProperties();

			if (pwdDAO == null) {
				logDebug("pwdDAO is null, lookup in BeanManager");
        Bean<IPasswordStoreDAO> passwordStoreDAOBean = (Bean<IPasswordStoreDAO>) beanManager.getBeans(IPasswordStoreDAO.class).iterator().next();
        pwdDAO = (IPasswordStoreDAO) beanManager.getReference(passwordStoreDAOBean, IPasswordStoreDAO.class, beanManager.createCreationalContext(passwordStoreDAOBean));
        pwdDAO.setRuntimeProperties(runtimeProperties);
			}

			if (iSeq == null) {
				logDebug("iSeq is null, lookup in BeanManager");
        Bean<ISequenceGenerator> sequenceGeneratorBean = (Bean<ISequenceGenerator>) beanManager.getBeans(ISequenceGenerator.class).iterator().next();
        iSeq = (ISequenceGenerator) beanManager.getReference(sequenceGeneratorBean, ISequenceGenerator.class, beanManager.createCreationalContext(sequenceGeneratorBean));
        iSeq.setRuntimeProperties(runtimeProperties);
			}
    } catch (Exception e) {
      logError("Exception raised after EJB activation", e);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  private String generateEntryAndPersist(boolean insert, String id, String usage, char[] newPassword)
    throws IOException, Exception {
    //encrypt the password
    PKIUtil pkiutil = new PKIUtil(getRuntimeProperties());
    byte[] encrypted = pkiutil.passwordBaseEncrypt(StringUtils.convert2ByteArray(newPassword), masterPassword);
    String base64encrypted = new String(BASE64Coder.encode(encrypted), PKIUtil.DEFAULT_ENCODING);

    PasswordStore pwdStore = null;
    String primaryKey = null;
    if (insert) { //INSERT
      pwdStore = new PasswordStore();
      primaryKey = iSeq.getNext(IPasswordStoreDAO.SEQUENCE_NAME, true);
      pwdStore.setPasswordStoreId(primaryKey);
      pwdStore.setUserId(id);
      pwdStore.setUsageType(usage);
    } else { //UPDATE
      pwdStore = pwdDAO.findByUserIdUsage(id, usage);
      primaryKey = pwdStore.getPasswordStoreId();
    }
    pwdStore.setPassword(base64encrypted);
    //pwdStore(PasswordStoreVO.LAST_UPDATE_DT, new Date()); //automatic with hibernate
    //sign the entry
    StringBuffer sb = new StringBuffer();
    sb.append(id).append(usage).append(base64encrypted);
    byte[] signatureBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING));
    String signature = new String(BASE64Coder.encode(signatureBytes), PKIUtil.DEFAULT_ENCODING);
    pwdStore.setSignature(signature);

    //presist into database
    pwdDAO.attachDirty(pwdStore);

    return primaryKey;
  }
  
  private void reEncryptHelper(Hashtable<String, char[]> passwordTable)
    throws Exception {
    //encrypt all the passwords
    Iterator itor = passwordTable.keySet().iterator();

    while (itor.hasNext()) {
      String idUsage = (String) itor.next();
      int index = idUsage.indexOf(KeyServiceManagerEJB.ID_USAGE_SEPARATOR);

      String id = idUsage.substring(0, index);
      String usage = idUsage.substring(index + KeyServiceManagerEJB.ID_USAGE_SEPARATOR.length());
      if (KeyServiceManagerEJB.MASTER_PASSWORD.equals(id) && KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_PREFIX.equals(usage)) {
        continue;
      }
      char[] existingPassword = (char[]) passwordTable.get(idUsage);
      try {
      byte[] encrypted = new PKIUtil(getRuntimeProperties()).passwordBaseEncrypt(StringUtils.convert2ByteArray(existingPassword), masterPassword, 
    		  callback.getPBEKeyFacAlgo(), BASE64Coder.decode(callback.getPBEKeyFacSalt().getBytes(PKIUtil.DEFAULT_ENCODING)), 
    		  Integer.parseInt(callback.getPBEKeyFacIterations()), callback.getPBECipherAlgo(), true);
      String base64encrypted = new String(BASE64Coder.encode(encrypted), PKIUtil.DEFAULT_ENCODING);

      PasswordStore pwdStore = pwdDAO.findByUserIdUsage(id, usage);
      if (pwdStore == null) {
        continue;
      }
      pwdStore.setPassword(base64encrypted);
      
      //sign the entry
      StringBuffer sb = new StringBuffer();
      sb.append(pwdStore.getUserId()).append(pwdStore.getUsageType()).append(base64encrypted);
      byte[] signatureBytes = callback.sign(sb.toString().getBytes(PKIUtil.DEFAULT_ENCODING));
      String signature = new String(BASE64Coder.encode(signatureBytes), PKIUtil.DEFAULT_ENCODING);
      pwdStore.setSignature(signature);

      pwdDAO.attachDirty(pwdStore);
      } finally {
        if(existingPassword!=null) {
          Arrays.fill(existingPassword, ' ');
        }
      }
    }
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
