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
package hk.gov.gcis.rm.keyservice.exception;

/**
 * Error codes constants.<br>
 * <br>
 * Operation mode: Online / Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.12  2006/09/15 07:24:56  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.11  2006/08/28 09:31:20  gary
 * <br/>Add exception.
 * <br/>
 * <br/>Revision 1.10  2006/08/02 07:18:05  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.9  2006/07/11 12:51:32  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.8  2006/06/28 12:02:08  gary
 * <br/>Add error.
 * <br/>
 * <br/>Revision 1.7  2006/06/15 07:33:58  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.6  2006/06/15 04:21:50  gary
 * <br/>Fix error handling.
 * <br/>
 * <br/>Revision 1.5  2006/06/14 08:58:19  gary
 * <br/>Add error messages.
 * <br/>
 * <br/>Revision 1.4  2006/06/07 04:18:34  gary
 * <br/>Add code.
 * <br/>
 * <br/>Revision 1.3  2006/05/16 08:20:02  gary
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

public class ErrorCodes {
	
  private ErrorCodes() {}

  /**
   * General error code.
   */
  public static final String CD_GENERAL_ERROR = "ERR-";
	
  /**
   * General error.
   */
  public static final String GENERAL_ERROR = "An exception was encountered.";

  /**
   * No friendly alias code.
   */
  public static final String CD_NO_FRIENDLY_ALIAS = "ERR-";
	
  /**
   * No friendly alias.
   */
  public static final String NO_FRIENDLY_ALIAS = "friendly alias not specified";

  /**
   * Custom message error 1.
   */
  public static final String ERROR_CUSTOM_MSG_1 = "error.keyservice.customMessage1";
	
  /**
   * Custom message error 2.
   */
  public static final String ERROR_CUSTOM_MSG_2 = "error.keyservice.customMessage2";

  //POJO error codes
  /**
   * No friendly alias error.
   */
  public static final String ERROR_NO_FRIENDLY_ALIAS = "error.keyservice.no.friendly.alias";

  /**
   * No message given error.
   */
  public static final String ERROR_MESSAGE_NOT_GIVEN = "error.keyservice.no.message.given";

  //============ EJB error codes ============

  /**
   * Keyservice has not been initialized error.
   */
  public static final String ERROR_KEY_SERVICE_NOT_INITIALIZED = "error.keyservice.not.initialized";
	
  //cert related
  /**
   * Key already exists error.
   */
  public static final String ERROR_ALREADY_EXISTS_KEY = "error.keyservice.already.exists.key";

  /**
   * No certificate found error.
   */
  public static final String ERROR_NO_CERT_FOUND = "error.keyservice.no.cert.found";

  /**
   * No certificate found for alias error.
   */
  public static final String ERROR_NO_CERT_FOUND_FOR_ALIAS = "error.keyservice.no.cert.found.for.alias";

  //key related
  /**
   * Certificate already exists error.
   */
  public static final String ERROR_ALREADY_EXISTS_CERT = "error.keyservice.already.exists.cert";

  /**
   * Wrong key password error.
   */
  public static final String ERROR_WRONG_KEY_PASSWORD = "error.keyservice.wrong.key.password";
	
  /**
   * No key password found error.
   */
  public static final String ERROR_NO_KEY_PASSWORD_FOUND = "error.keyservice.no.key.password";
	
  /**
   * No key found error.
   */
  public static final String ERROR_NO_KEY_FOUND = "error.keyservice.no.key.found";
	
  /**
   * No key found for alias error.
   */
  public static final String ERROR_NO_KEY_FOUND_FOR_ALIAS = "error.keyservice.no.key.found.for.alias";

  //keystore related
  /**
   * File not found exception. */
  public static final String ERROR_FILE_NOT_FOUND = "error.keyservice.file.not.found";
	
  /**
   * Wrong key store type or location or password error.
   */
  public static final String ERROR_WRONG_KEYSTORE_TYPE_LOC_OR_PASSWORD = "error.keyservice.wrong.keystore.type.location.password";
  
  /**
   * Wrong key store setting
   */
  public static final String ERROR_WRONG_KEYSTORE_SETTING ="error.keyservice.wrong.keystore.setting";
	
  /**
   * Store location not specified. */
  public static final String ERROR_NO_STORE_LOCAION = "error.keyservice.no.store.location";
	
  /**
   * Unknown key store type error.
   */
  public static final String ERROR_UNKNOWN_KEYSTORE_TYPE = "error.keyservice.unknown.keystore.type";
	
  /**
   * Wrong key store password error.
   */
  public static final String ERROR_WRONG_KEYSTORE_PASSWORD = "error.keyservice.wrong.keystore.password";
	
  /**
   * No key store password found error.
   */
  public static final String ERROR_NO_KEYSTORE_PASSWORD_FOUND = "error.keyservice.no.keystore.password";

  /**
   * No real alias specified. */
  public static final String ERROR_NO_REAL_ALIAS = "error.keyservice.admin.input.no.real.alias";
	
  /**
   * Old master key store password specified. */ 
  public static final String ERROR_NO_OLD_MASTER_KEYSTORE_PASSWORD = "error.keyservice.admin.input.no.old.master.keystore.password";
	
  /**
   * Old master keys password specified. */ 
  public static final String ERROR_NO_OLD_MASTER_KEY_PASSWORD = "error.keyservice.admin.input.no.old.master.key.password";
	
  /**
   * New master key store password specified. */ 
  public static final String ERROR_NO_NEW_MASTER_KEYSTORE_PASSWORD = "error.keyservice.admin.input.no.new.master.keystore.password";
	
  /**
   * New master key password specified. */ 
  public static final String ERROR_NO_NEW_MASTER_KEY_PASSWORD = "error.keyservice.admin.input.no.new.master.key.password";
  /**
   * New master key password specified. */ 
  	public static final String ERROR_NO_NEW_HASH_ALGO = "error.keyservice.admin.input.no.new.hash.algo";	
  //provider
  /**
   * No such provider error.
   */
  public static final String ERROR_NO_SUCH_PROVIDER = "error.keyservice.no.such.provider";

  /**
   * Key or certificate validity overlapped error.
   */
  public static final String ERROR_KEYCERT_VALIDITY_OVERLAP = "error.keyservice.keycert.validity.overlap";
	
  /**
   * KeyStoreInfo record has been tempered.
   */
  public static final String ERROR_KEYSTORE_INFO_RECORD_TEMPERED = "error.keystore.info.record.tempered";
	
  /**
   * Password was not found in the Key Management Utility database.
   */
  public static final String ERROR_PASSWORD_NOT_FOUND = "error.keyservice.password.not.found";
}
