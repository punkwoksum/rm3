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

import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import static jakarta.ejb.TransactionAttributeType.NOT_SUPPORTED;
import static jakarta.ejb.TransactionAttributeType.SUPPORTS;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.authentication.IAuthenticationCallback;
import hk.gov.gcis.rm.keyservice.job.CheckExpiringKeyCertTask;
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.keyservice.jpa.PasswordStore;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreIndexDAO;
import hk.gov.gcis.rm.keyservice.service.dao.IPasswordStoreDAO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.Singleton;
import jakarta.ejb.Stateless;
import jakarta.ejb.Timeout;
import jakarta.ejb.Timer;
import jakarta.ejb.TimerConfig;
import jakarta.ejb.TimerService;
import jakarta.ejb.TransactionAttribute;
import jakarta.inject.Inject;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.common.Constants;
import hk.gov.gcis.rm.keyservice.exception.ErrorCodes;
import hk.gov.gcis.rm.keyservice.exception.KeyServiceException;
import hk.gov.gcis.rm.keyservice.exception.PasswordStoreException;

/**
 * Key service manager EJB responsible for storing password and keys.
 * Normal developers should not need to know anything regarding this EJB
 * other than the init method for initialization.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.35  2014/01/28 12:53:50  kai
 * <br/>PostConstruct should not throws checked exceptions.
 * <br/>
 * <br/>Revision 1.34  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.33  2013/09/19 04:07:02  marcus
 * <br/>add key_cacheable parameter
 * <br/>
 * <br/>Revision 1.32  2011/08/18 03:01:01  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.31  2007/01/31 06:58:18  gary
 * <br/>Removed duplicated resource reference.
 * <br/>
 * <br/>Revision 1.30  2007/01/03 03:51:18  gary
 * <br/>Allow method to be called from external.
 * <br/>
 * <br/>Revision 1.29  2006/10/31 12:25:51  gary
 * <br/>Remove new pkiutil for faster access.
 * <br/>
 * <br/>Revision 1.28  2006/10/31 12:08:03  gary
 * <br/>Missing role
 * <br/>
 * <br/>Revision 1.27  2006/10/31 10:24:47  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.26  2006/10/27 04:01:18  gary
 * <br/>Change log value so that it will go into audit log.
 * <br/>
 * <br/>Revision 1.25  2006/10/24 10:02:24  gary
 * <br/>Change the JNDI tree.
 * <br/>
 * <br/>Revision 1.24  2006/10/10 08:17:06  stanley
 * <br/>update the message for checking key/cert expiry
 * <br/>
 * <br/>Revision 1.23  2006/08/30 06:41:48  gary
 * <br/>Add expiring key/certificate alert job.
 * <br/>
 * <br/>Revision 1.22  2006/07/11 14:13:36  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.21  2006/06/29 11:54:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.20  2006/06/27 08:54:00  stanley
 * <br/>1) trim space between role name
 * <br/>2) remove attribute on class level ejb.permission
 * <br/>
 * <br/>Revision 1.19  2006/06/23 12:16:26  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.18  2006/06/23 04:14:29  gary
 * <br/>Updated security.
 * <br/>
 * <br/>Revision 1.17  2006/06/17 05:21:28  gary
 * <br/>Remove useless code.  Add password handling.
 * <br/>
 * <br/>Revision 1.16  2006/06/09 07:01:22  gary
 * <br/>Change default interval period.
 * <br/>
 * <br/>Revision 1.15  2006/06/09 06:51:10  gary
 * <br/>Bug fix.
 * <br/>
 * <br/>Revision 1.14  2006/05/25 04:32:19  gary
 * <br/>Remove useless variable
 * <br/>
 * <br/>Revision 1.13  2006/05/24 08:52:06  gary
 * <br/>Null pointer precaution.
 * <br/>
 * <br/>Revision 1.12  2006/05/22 11:37:11  gary
 * <br/>Add key service initialised checking and refresh password mechanism
 * <br/>
 * <br/>Revision 1.11  2006/05/17 02:13:28  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@Stateless(name="KeyServiceManager")
@TransactionAttribute(SUPPORTS)
@DenyAll
@RunAs("keyservice_internal")
public class KeyServiceManagerEJB extends EJBBase implements IKeyServiceManager, IKeyServiceManagerLocal {

  /**
   * ID-Usage separator.
   */
  public static final String ID_USAGE_SEPARATOR = "~~~";

  /**
   * Master password keyword.
   */
  public static final String MASTER_PASSWORD = "MASTER_PASSWORD";

  /**
   * Internal usage.
   */
  public static final String USAGE_TYPE_INTERNAL_PREFIX = "INTERNAL";

  /**
   * Internal keystore usage.
   */
  public static final String USAGE_TYPE_INTERNAL_KEYSTORE = USAGE_TYPE_INTERNAL_PREFIX + "_KEYSTORE";

  /**
   * Internal key usage.
   */
  public static final String USAGE_TYPE_INTERNAL_KEY = USAGE_TYPE_INTERNAL_PREFIX + "_KEY";

  /**
   * This property set true (or 1) if KMU can refresh the key
   */
  public static final String KEY_CACHEABLE  = "KEY_CACHEABLE";

  /**
   * Refresh interval in milliseconds (positive long).
   */
  public static final String REFRESH_INTERVAL_MILLIS = "REFRESH_INTERVAL_MILLIS";

  /**
   * This property sets the number of days prior to the valid
   * end of keys/certs to be included for a pre-alert warning.
   */
  public static final String EXPIRING_KEY_CERT_ALERT_DAYS = "EXPIRING_KEY_CERT_ALERT_DAYS";

  /**
   * This property set the first run time of the expiring key/cert alert
   * after server has been restarted.  The display format is HH24:MI. eg. 23:59
   */
  public static final String EXPIRING_KEY_CERT_ALERT_FIRST_RUN_TIME_HH24_MI = "EXPIRING_KEY_CERT_ALERT_FIRST_RUN_TIME_HH24_MI";

  /**
   * This property set the number of times the job is executed in a day,
   * since the time given in EXPIRING_KEY_CERT_PRE_ALERT_FIRST_RUN_TIME_HH24_MI.
   */
  public static final String EXPIRING_KEY_CERT_ALERT_RUNS_PER_DAY = "EXPIRING_KEY_CERT_ALERT_RUNS_PER_DAY";

	private Hashtable<String, char[]> passwordStoreTable; //store all external password           ( "<id>~~~<usage>"    , "password" )
	private Hashtable<String, char[]> internalPasswordStoreTable; //store all internal passwords          ( "<id>~~~INTERNAL"   , "password" )

  @Inject
  private IPasswordStoreDAO passwordStoreDAO;

  @Inject
  private IKeyStoreIndexDAO ksiDAO;
  
  @Resource
	private TimerService m_timerService;

	private static final String TIMER_NAME = "checkExpiringKeyCert";

  /**
   * Default create method.
   */
  @PostConstruct
  private void pc() {
    try {
      passwordStoreTable = Storage.getPasswordStoreTable();
      internalPasswordStoreTable = Storage.getInternalPasswordStoreTable();
      Properties runtimeProperties = getRuntimeProperties();
      passwordStoreDAO.setRuntimeProperties(runtimeProperties);
      ksiDAO.setRuntimeProperties(runtimeProperties);
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("Exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  /**
   * Initialise the key service with the master keystore password and key password.
   *
   * @param masterStorePassword Master keystore password.
   * @param masterKeyPassword Master key password.
   * @param callbackClass Classname for callback.
   * @throws Exception
   */
  @RolesAllowed({"keyservice_admin", "keyservice_internal"})
  public void init(char[] masterStorePassword, char[] masterKeyPassword, String callbackClass)
    throws Exception {

    //add provider
    //Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

    //Runtime properties
    Properties runtimeProperties = getRuntimeProperties();

    //use callback to help
		Class<?> c = Class.forName(callbackClass);
    IAuthenticationCallback callback = (IAuthenticationCallback) c.getDeclaredConstructor().newInstance();
    callback.setMasterStorePassword(masterStorePassword);
    callback.setMasterKeyPassword(masterKeyPassword);
    callback.setRuntimeProperties(runtimeProperties);
    callback.init();
    //Load the master certificate
    Storage.setMasterCert(callback.getMasterCertificate());

    //Decrypt the password store contents
    if (!Storage.isReady()) {
      PasswordStore masterPwd = passwordStoreDAO.findByUserIdUsage(MASTER_PASSWORD, USAGE_TYPE_INTERNAL_PREFIX);
      if (masterPwd == null) {
        throw new PasswordStoreException(
          "Master key:" + MASTER_PASSWORD + " and usage type: " + USAGE_TYPE_INTERNAL_PREFIX + " not found in database.");
      }
      if (!verifyPasswordStoreEntry(masterPwd, Storage.getMasterCert())) {
        logError("Master key has been tempered!!!");
        throw new Exception("Master key has been tempered!!!");
      }

      //decrypt master password
      byte[] encryptedMasterPassword = BASE64Coder.decode(masterPwd.getPassword().getBytes(PKIUtil.DEFAULT_ENCODING));

      //logDebug("PWD:"+masterPwd.getPassword());

      byte[] decryptedMasterPassword = callback.decrypt(encryptedMasterPassword);

      //logDebug("DEC PWD:"+decryptedMasterPassword);

      char[] masterPassword = new String(decryptedMasterPassword, PKIUtil.DEFAULT_ENCODING).toCharArray();
      Storage.setMasterPassword(masterPassword);

      refreshPassword(passwordStoreDAO, internalPasswordStoreTable, passwordStoreTable, masterPassword);

			//set up a timer task to run the expiring key/cert pre-alert
			//retrieve the next run time
			String firstRunTimeStr = runtimeProperties.getProperty(EXPIRING_KEY_CERT_ALERT_FIRST_RUN_TIME_HH24_MI);
			Date today = new Date();
			String todayDateStr = DatetimeUtils.formatDate(today, DatetimeUtils.JAVA_DISPLAY_DATE_FORMAT);

			//firstRunTimeStr
			String firstRunDatetimeStr = todayDateStr + " " + firstRunTimeStr;
			SimpleDateFormat sdf = new SimpleDateFormat(DatetimeUtils.RM_DATE_FORMAT);
				Date firstRuntimeDate = null;
			try {
				firstRuntimeDate = sdf.parse(firstRunDatetimeStr);
			} catch (ParseException e) {
				throw new Exception("Unable to parse the expiring key/cert job execution time:" + firstRunDatetimeStr);
			}

			if (firstRuntimeDate.before(today)) {
				//advance 1 day
				firstRuntimeDate = new Date(firstRuntimeDate.getTime() + 1000 * 60 * 60 * 24);
			}

			//retrieve how many times to execute in a day.
			String runsPerDayStr = runtimeProperties.getProperty(EXPIRING_KEY_CERT_ALERT_RUNS_PER_DAY);

			int runsPerDay = Integer.parseInt(runsPerDayStr);
			long timeBetweenRun = 1000 * 60 * 60 * 24 / runsPerDay;

			Timer timer = m_timerService.createIntervalTimer(firstRuntimeDate, timeBetweenRun,
			    new TimerConfig(TIMER_NAME, false /* persistent */));
			Storage.setTimer(timer);

			logInfo(
	          "First expiring key/certificate alert job scheduled at:" + sdf.format(firstRuntimeDate) + ".  The job will be executed "
	          + runsPerDayStr + " times a day.");
	      
      Storage.setReadyTrue();
    }
    callback.purge();
  }

  /**
   * Get password table (Internal use).
   *
   * @return Password table.
   */
  @RolesAllowed("keyservice_internal")
	public Hashtable<String, char[]> getPasswordStoreTable() {
    return passwordStoreTable;
  }

  /**
   * Get internal password table (Internal use).
   *
   * @return Password table.
   */
  @RolesAllowed("keyservice_internal")
	public Hashtable<String, char[]> getInternalPasswordStoreTable() {
    return internalPasswordStoreTable;
  }

  /**
   * Get mater certificate.
   *
   * @return Master certificate.
   */
  @RolesAllowed("keyservice_internal")
  public Certificate getMasterCertificate() {
    return Storage.getMasterCert();
  }

  /**
   * Get master password (internal use).
   *
   * @return Master password.
   */
  @RolesAllowed("keyservice_internal")
  public char[] getMasterPassword() {
    return Storage.getMasterPassword();
  }

  /**
   * Returns if Key Management Utility has been initialized by the master key.
   *
   * @return True if Key Management Utility has been initialized by the master key, false otherwise.
   */
  @PermitAll
  public boolean isInitialized() {
    return Storage.isReady();
  }

  /**
   * Add a user password (internal use).
   *
   * @param id ID
   * @param usage Usage
   * @param newPassword new password
   */
  @RolesAllowed("keyservice_internal")
  public void addPassword(String id, String usage, char[] newPassword) {
    passwordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);
  }

  /**
   * Add an internal password (internal use).
   *
   * @param id ID
   * @param usage Internal usages always start with INTERNAL
   * @param newPassword new password
   */
  @RolesAllowed("keyservice_internal")
  public void addInternalPassword(String id, String usage, char[] newPassword) {
    internalPasswordStoreTable.put(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage, newPassword);
  }

  /**
   * Delete a user password (internal use).
   *
   * @param id ID
   * @param usage Usage
   */
  @RolesAllowed("keyservice_internal")
  public void deletePassword(String id, String usage) {
    passwordStoreTable.remove(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage);
  }

  /**
   * Delete an internal password (internal use).
   *
   * @param id ID
   * @param usage Usage
   */
  @RolesAllowed("keyservice_internal")
  public void deleteInternalPassword(String id, String usage) {
    internalPasswordStoreTable.remove(id + KeyServiceManagerEJB.ID_USAGE_SEPARATOR + usage);
  }

  /**
   * Checks if any keys or certificates are due to expire
   * but yet to have a replacment.<br/>
   *
   * @throws KeyServiceException exception in operation.
   */
  @PermitAll
  public void checkExpiringKeyCert()
    throws KeyServiceException {
    try {
      Properties runtimeProperties = getRuntimeProperties();

      //Get the threshold of number of days to alert expiring keys and certs.
      String alertDaysStr = runtimeProperties.getProperty(EXPIRING_KEY_CERT_ALERT_DAYS);
      if (alertDaysStr == null) {
        throw new KeyServiceException(ErrorCodes.CD_GENERAL_ERROR,
          "No EXPIRING_KEY_CERT_ALERT_DAYS specified in Key Management Utility properties file.");
      }
      long preAlertDaysLong = 0;
      try {
        preAlertDaysLong = Long.parseLong(alertDaysStr);
      } catch (NumberFormatException e) {
        throw new KeyServiceException(ErrorCodes.CD_GENERAL_ERROR,
          "Invalid EXPIRING_KEY_CERT_ALERT_DAYS specified in Key Management Utility properties file.");
      }

      //Calculate the actual threshold date
      Date today = new Date();
      long nowLong = today.getTime();
      //add date by number of alert days.
      long thresholdLong = nowLong + preAlertDaysLong * 1000 * 60 * 60 * 24;

      Date thresholdDate = new Date(thresholdLong);

      //Look for keys and certificates expiring from now until thresholdDate.
      List<KeyStoreIndex> ksiList = ksiDAO.getExpiringKeysCerts(today, thresholdDate);

      for (int i = 0; i < ksiList.size(); i++) {
        //Look for another key/cert following this.
        KeyStoreIndex ksi = ksiList.get(i);
        if (ksiDAO.findByFriendlyAlias(ksi.getFriendlyAlias(), ksi.getValidTo()) == null) {
          //nothing to follow, log a info
          logInfo(
            "Key/certificate with friendly alias [" + ksi.getFriendlyAlias() + "]" + " key alias [" + ksi.getRealAlias() + "]"
            + " will expire on " + DatetimeUtils.formatDate(ksi.getValidTo(), DatetimeUtils.RM_DATE_FORMAT_WITH_SECOND));
        }
      }
    } catch (Exception e) {
      throw new KeyServiceException(ErrorCodes.CD_GENERAL_ERROR, "Exception getting instance of ServiceFactory", e);
    }
  }

  /**
   * Refresh passwords, re-read from database.
   *
   * @return true if passwords were refreshed, false otherwise.
   * @throws KeyServiceException
   */
  @RolesAllowed({"keyservice_admin", "keyservice_internal"})
  public boolean refreshPasswords()
    throws KeyServiceException {
    Date now = new Date();
    try {
      String refreshInterval = getRuntimeProperties().getProperty(REFRESH_INTERVAL_MILLIS);
      long refreshIntervalL = 1000 * 60; //1min
      try {
        refreshIntervalL = Long.parseLong(refreshInterval);
      } catch (Exception e) {
        refreshIntervalL = 1000 * 60; //1min
      }

      if (Storage.getLastPasswordRefreshDatetime() == null
        || ( now.getTime() - Storage.getLastPasswordRefreshDatetime().getTime() ) < refreshIntervalL) {
        //do not refresh, recently been done
        return false;
      }

      refreshPassword(passwordStoreDAO, internalPasswordStoreTable, passwordStoreTable, Storage.getMasterPassword());
      return true;
    } catch (KeyServiceException e) {
      logError("refreshPasswords", e);
      throw e;
    } catch (Exception e) {
      logError("refreshPasswords", e);
      throw new KeyServiceException(ErrorCodes.ERROR_CUSTOM_MSG_1, "refreshPasswords", e);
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

	private void refreshPassword(IPasswordStoreDAO passwordStoreDAO, Hashtable<String, char[]> internalPasswordStoreTable, Hashtable<String, char[]> passwordStoreTable, char[] masterPassword)
            throws Exception {
    Iterator<PasswordStore> itor = passwordStoreDAO.selectAll();

		Hashtable<String, char[]> internal = new Hashtable<String, char[]>();
		Hashtable<String, char[]> passwordStore = new Hashtable<String, char[]>();
    while (itor.hasNext()) {
      PasswordStore ps = itor.next();

      if (!verifyPasswordStoreEntry(ps, Storage.getMasterCert())) {
        logError("This PasswordStore record has been tempered." + " id:" + ps.getUserId() + " usageType:" + ps.getUsageType());
        continue;
      }

      String base64EncryptedPassword = ps.getPassword();

      byte[] encryptedPassword = BASE64Coder.decode(base64EncryptedPassword.getBytes(PKIUtil.DEFAULT_ENCODING));

      byte[] decryptedPassword = new PKIUtil(getRuntimeProperties()).passwordBaseDecrypt(encryptedPassword, masterPassword);

      if (decryptedPassword == null) {
        //password is not encrypted.
        decryptedPassword = ps.getPassword().getBytes(PKIUtil.DEFAULT_ENCODING);
      }
      if (ps.getUsageType() != null && ps.getUsageType().startsWith(USAGE_TYPE_INTERNAL_PREFIX)) {
        internal.put(ps.getUserId() + ID_USAGE_SEPARATOR + ps.getUsageType(), 
                     new String(decryptedPassword, PKIUtil.DEFAULT_ENCODING).toCharArray());
      } else {
        passwordStore.put(ps.getUserId() + ID_USAGE_SEPARATOR + ps.getUsageType(),
                          new String(decryptedPassword, PKIUtil.DEFAULT_ENCODING).toCharArray());
      }
    }

    synchronized (internalPasswordStoreTable) {
      internalPasswordStoreTable.clear();
      internalPasswordStoreTable.putAll(internal);
    }

    synchronized (passwordStoreTable) {
      passwordStoreTable.clear();
      passwordStoreTable.putAll(passwordStore);
    }

    Storage.setLastPasswordRefreshDatetime(new Date());
  }

  private boolean verifyPasswordStoreEntry(PasswordStore ps, Certificate masterCert)
    throws Exception {
    //TODO: FIXME:
    //if (true) return true;

    byte[] dataBytes = null;
    byte[] signatureBytes = null;

    //This allows non Two-factor authentications
    //Certificate is not available, ignore signature checking
    if (masterCert == null) {
      return true;
    }

    String hashAlgo = getRuntimeProperties().getProperty(
      hk.gov.gcis.rm.keyservice.common.Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);

    //verify the entry
    StringBuffer data = new StringBuffer();
    data.append(ps.getUserId());
    data.append(ps.getUsageType());
    data.append(ps.getPassword());
    try {
      if (ps.getSignature() == null) {
        return false;
      }
      dataBytes = data.toString().getBytes(PKIUtil.DEFAULT_ENCODING);
      signatureBytes = BASE64Coder.decode(ps.getSignature().getBytes(PKIUtil.DEFAULT_ENCODING));
      Signature sig = Signature.getInstance(hashAlgo + "With" + masterCert.getPublicKey().getAlgorithm());
      sig.initVerify(masterCert);
      sig.update(dataBytes);
      return sig.verify(signatureBytes);
    } catch (NoSuchAlgorithmException e) {
      return false;
    } catch (InvalidKeyException e) {
      return false;
    } catch (SignatureException e) {
      return false;
    } catch (UnsupportedEncodingException e1) {
      return false; //never happens
    }
  }

	/**
	 * OnTimer - schedule task to replace {@link CheckExpiringKeyCertTask} 
	 * @param timer
	 */
	@Timeout
	@TransactionAttribute(NOT_SUPPORTED)
	public void onTimer(Timer timer) {
		logInfo("onTimer");
		try {
			checkExpiringKeyCert();
		} catch (KeyServiceException e) {
			logWarn("exception caught in checkExpiringKeyCert");
		}
	}

	/**
	 * cleanUp - to cancel the timer on shutdown
	 */
	@PreDestroy
	public void cleanUp() {
		logDebug("cleanUp");
		Timer timer = Storage.getTimer();
		if (timer != null) {
			logDebug("cancelling the timer");
			try {
				timer.cancel();
				logDebug("timer cancelled");
			} catch (Exception e) {
				logInfo("cannot cancel timer :" + e.getMessage());
			}
		}
	}

	private static class Storage {
		private static final Hashtable<String, char[]> passwordStoreTable = new Hashtable<String, char[]>(); //store all external password           ( "<id>~~~<usage>"    , "password" )
		private static final Hashtable<String, char[]> internalPasswordStoreTable = new Hashtable<String, char[]>(); //store all internal passwords ( "<id>~~~INTERNAL_???"   , "password" )
    private static boolean ready = false;
    private static Certificate masterCert = null; //store the master certificate (no private key)
    private static char[] masterPassword = null; //master password for encrypt/decrypt all database passwords
    private static Date lastPasswordRefreshDatetime = null;
    private static Timer timer = null;

		private static Hashtable<String, char[]> getPasswordStoreTable() {
      return passwordStoreTable;
    }

		private static Hashtable<String, char[]> getInternalPasswordStoreTable() {
      return internalPasswordStoreTable;
    }

    private static void setReadyTrue() {
      ready = true;
    }

    private static boolean isReady() {
      return ready;
    }

    private static Certificate getMasterCert() {
      return masterCert;
    }

    private static void setMasterCert(Certificate masterCert) {
      Storage.masterCert = masterCert;
    }

    public static char[] getMasterPassword() {
      return masterPassword;
    }

    public static void setMasterPassword(char[] masterPassword) {
      Storage.masterPassword = masterPassword;
    }

    public static Date getLastPasswordRefreshDatetime() {
      return lastPasswordRefreshDatetime;
    }

    public static void setLastPasswordRefreshDatetime(Date plastPasswordRefreshDatetime) {
      lastPasswordRefreshDatetime = plastPasswordRefreshDatetime;
    }

		public static Timer getTimer() {
			return timer;
		}

		public static void setTimer(Timer timer) {
			Storage.timer = timer;
		}
  }

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/keyservice/keyservice_app.properties";
}
