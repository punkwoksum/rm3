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
package hk.gov.gcis.rm.keyservice.webserver.struts.action;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Web Constants.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2015/02/25 11:47:48  lawman
 * <br/>add chgMasterKey function
 * <br/>
 * <br/>Revision 1.11  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2006/09/15 09:23:52  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.9  2006/06/15 07:33:58  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.8  2006/06/14 08:57:45  gary
 * <br/>Add regular expression to password handling.  Now only accept a-z, A-Z, 0-9.
 * <br/>
 * <br/>Revision 1.7  2006/06/07 08:14:45  gary
 * <br/>Add new message.
 * <br/>
 * <br/>Revision 1.6  2006/06/07 04:20:59  gary
 * <br/>Add constant.
 * <br/>
 * <br/>Revision 1.5  2006/05/22 11:40:10  gary
 * <br/>Fix time format.  Add alias selection
 * <br/>
 * <br/>Revision 1.4  2006/05/16 08:53:02  gary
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
public class WebConstants {
	
  private WebConstants() {}
	
  public static final String SYSTEM_DATE_TIME_FORMAT = "yyyy-MM-dd HH:m:s.S";
  public static final String KEY_SERVICE_DATE_TIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
  public static final String KEY_COLLECTION_ATTRIBUTE_NAME = "keyCollection";
  public static final String PASSWORD_COLLECTION_ATTRIBUTE_NAME = "passwordCollection";
  public static final String KEY_TYPE_COLLECTION_ATTRIBUTE_NAME = "keyTypeCollection";
  public static final String ALIAS_COLLECTION_ATTRIBUTE_NAME = "aliasCollection";
  public static final String PRIVATE_KEY_ATTRIBUTE_NAME = "privateKey";
  public static final String LOGIN_SUCCESS_ATTRIBUTE_NAME = "loginSuccess";
  public static final String LOGIN_SUCCESS_FLAG = "Y";

  public static final String KEY_PASSPHRASE_ERROR = "admin.error.login.failure";
  public static final String KEY_INPUT_ALIAS_ERROR = "admin.error.input.alias";
  public static final String KEY_INPUT_STORE_LOCATION_ERROR = "admin.error.input.store.location";
  public static final String KEY_INPUT_PROVIDER_ERROR = "admin.error.input.provider";
  public static final String KEY_INPUT_KEY_PASSWORD_ERROR = "admin.error.input.key.password";
  public static final String KEY_INPUT_KEY_STORE_PASSWORD_ERROR = "admin.error.input.key.store.password";
  public static final String KEY_INPUT_CERT_LOCATION_ERROR = "admin.error.input.certification.location";
  public static final String KEY_INPUT_VALID_FROM_DATE_ERROR = "admin.error.input.valid.from.date";
  public static final String KEY_INPUT_VALID_FROM_TIME_ERROR = "admin.error.input.valid.from.time";
  public static final String KEY_INPUT_VALID_TO_DATE_ERROR = "admin.error.input.valid.to.date";
  public static final String KEY_INPUT_VALID_TO_TIME_ERROR = "admin.error.input.valid.to.time";
  public static final String KEY_INPUT_VALID_FROM_TO_ERROR = "admin.error.input.valid.from.valid.to";
  public static final String KEY_INPUT_VALID_FROM_IN_FUTURE = "admin.error.input.valid.from.in.future";
  
  //change master key
  public static final String KEY_INPUT_NEW_MASTER_KEY_ALIAS_ERROR = "admin.error.input.new.master.key.alias";
  public static final String KEY_INPUT_NEW_MASTER_KEYSTORE_LOCATION_ERROR = "admin.error.input.new.master.keystore.location";
  public static final String KEY_INPUT_OLD_MASTER_KEYSTORE_PASSPHRASE_ERROR = "admin.error.input.old.master.keystore.passphrase";
  public static final String KEY_INPUT_OLD_MASTER_KEY_PASSPHRASE_ERROR = "admin.error.input.old.master.key.passphrase";
  public static final String KEY_INPUT_NEW_MASTER_KEYSTORE_PASSPHRASE_ERROR = "admin.error.input.new.master.keystore.passphrase";
  public static final String KEY_INPUT_NEW_MASTER_KEY_PASSPHRASE_ERROR = "admin.error.input.new.master.key.passphrase";
  public static final String KEY_INPUT_NEW_HASH_ALOGRITHM_ERROR = "admin.error.input.new.hash.algorithm";
  public static final String KEY_INPUT_NEW_CIPHER_ALOGRITHM_ERROR = "admin.error.input.new.cipher.algorithm";
  public static final String KEY_INPUT_NEW_PBE_KEYFAC_ALGORITHM_ERROR = "admin.error.input.new.pbe.keyfac.algorithm";
  public static final String KEY_INPUT_NEW_PBE_KEYFAC_SALT_ERROR = "admin.error.input.new.pbe.keyfac.salt";
  public static final String KEY_INPUT_NEW_PBE_KEYFAC_ITERATIONS_ERROR = "admin.error.input.new.pbe.keyfac.iterations";
  public static final String KEY_INPUT_NEW_PBE_CIPHER_ALGORITHM_ERROR = "admin.error.input.new.pbe.cipher.algorithm";
  
  public static final String PASSWORD_INPUT_ID_ERROR = "admin.error.input.id";
  public static final String PASSWORD_INPUT_ID_INVALID_CHAR = "admin.error.input.id.invalid.char";
  public static final String PASSWORD_INPUT_USAGE_ERROR = "admin.error.input.usage";
  public static final String PASSWORD_INPUT_USAGE_INVALID_CHAR = "admin.error.input.usage.invalid.char";
  public static final String PASSWORD_INPUT_PASSWORD_TWICE_ERROR = "admin.error.input.password.twice";
  public static final String PASSWORD_INPUT_PASSWORD_ERROR = "admin.error.input.password";
  public static final String PASSWORD_INPUT_PASSWORD_INVALID_CHAR = "admin.error.input.password.invalid.char";

}
