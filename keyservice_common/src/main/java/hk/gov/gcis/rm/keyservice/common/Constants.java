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
 * Creation Date: 2006/05/22
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.common;

/**
 * Common constants shared amongst Web and EJB layer.<br>
 * <br>
 * Operation mode: Online / Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.11  2014/01/28 11:57:39  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.10  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.9  2006/12/27 09:48:52  gary
 * <br/>Fix typing mistake certificate.
 * <br/>
 * <br/>Revision 1.8  2006/10/31 09:56:51  gary
 * <br/>Add constants.
 * <br/>
 * <br/>Revision 1.7  2006/10/26 03:30:08  gary
 * <br/>Add prameter driven to signature algorithm
 * <br/>
 * <br/>Revision 1.6  2006/09/15 07:22:58  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/09/07 10:44:27  gary
 * <br/>Updated algorithm for improved compatibility with JDK14 + BouncyCastle.
 * <br/>
 * <br/>Revision 1.4  2006/09/07 07:47:32  gary
 * <br/>Add for CRL checking.
 * <br/>
 * <br/>Revision 1.3  2006/07/11 12:47:45  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.2  2006/06/15 07:33:58  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.1  2006/05/22 03:34:55  gary
 * <br/>New constants shared amongst web and ejb layer
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class Constants {

  private Constants() {}

  /**
   * All validity periods.
   */
  public static final String VALIDITY_ALL = "VALIDITY_ALL";

  /**
   * Expired.
   */
  public static final String VALIDITY_EXPIRED = "VALIDITY_EXPIRED";

  /**
   * Valid.
   */
  public static final String VALIDITY_VALID = "VALIDITY_VALID";

  /**
   * Not yet valid.
   */
  public static final String VALIDITY_NOT_YET_VALID = "VALIDITY_NOT_YET_VALID";

  /**
   * Value of certificate status valid.
   */
  public static final String CERTIFICATE_STATUS_VALID = "V";

  /**
   * Value of certificate status expired.
   */
  public static final String CERTIFICATE_STATUS_EXPIRED = "E";

  /**
   * Value of certificate status not yet valid.
   */
  public static final String CERTIFICATE_STATUS_NOT_YET_VALID = "N";

  /**
   * Value of certificate status revoked.
   */
  public static final String CERTIFICATE_STATUS_REVOKED = "R";

  /**
   * Property name of CRL_CHECKING_AUTHENTICATION_TYPE.
   */
  public static final String CRL_CHECK_AUTH_TYPE_KEY = "CRL_CHECKING_AUTHENTICATION_TYPE";

  /**
   * Property name of WSS_X509_CERTIFICATE.
   */
  public static final String CRL_CHECK_AUTH_TYPE_VALUE_WSS_X509_CERTIFICATE = "WSS_X509_CERTIFICATE";

  /**
   * Property name of SSL_CLIENT_X509_CERTIFCATE.
   * @deprecated Replaced by CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFICIATE
   */
  public static final String CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFCATE = "SSL_CLIENT_X509_CERTIFCATE";

  /**
   * Property name of SSL_CLIENT_X509_CERTIFICATE.
   */
  public static final String CRL_CHECK_AUTH_TYPE_VALUE_SSL_CLIENT_X509_CERTIFICATE = "SSL_CLIENT_X509_CERTIFICATE";

  /**
   * Property name of CRL_CHECKING_AUTHENTICATION_TRUST_FRIENDLY_ALIAS.
   */
  public static final String CRL_CHECKING_AUTHENTICATION_TRUST_FRIENDLY_ALIAS = "CRL_CHECKING_AUTHENTICATION_TRUST_FRIENDLY_ALIAS";

  /**
   * Property name of CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS.
   */
  public static final String CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS = "CRL_CHECKING_AUTHENTICATION_FRIENDLY_ALIAS";

  /**
   * Property name of CRL_CHECKING_AUTHENTICATION_USERNAME.
   */
  public static final String CRL_CHECK_AUTH_USERNAME_KEY = "CRL_CHECKING_AUTHENTICATION_USERNAME";

  /**
   * Property name of CRL_CHECKING_AUTHENTICATION_USERNAME_USAGE.
   */
  public static final String CRL_CHECKING_AUTHENTICATION_USERNAME_USAGE_KEY = "CRL_CHECKING_AUTHENTICATION_USERNAME_USAGE";

  /**
   * Property name of WSS_USERNAME_PASSWORD.
   */
  public static final String CRL_CHECK_AUTH_TYPE_VALUE_WSS_USERNAME_PASSWORD = "WSS_USERNAME_PASSWORD";

  /**
   * Property name of CRL_CHECKING_WAIT_MODE.
   */
  public static final String CRL_CHECKING_WAIT_MODE = "CRL_CHECKING_WAIT_MODE";

  /**
   * Property name of CRL_CHECKING_SIGN_REPLY.
   */
  public static final String CRL_CHECKING_SIGN_REPLY = "CRL_CHECKING_SIGN_REPLY";

  /**
   * Property name of DEFAULT_XML_SIGNATURE_ALGORITHM_URI.
   */
  public static final String DEFAULT_XML_SIGNATURE_ALGORITHM_URI_PROPERTY_NAME = "DEFAULT_XML_SIGNATURE_ALGORITHM_URI";

  /**
   * Property name of DEFAULT_XML_HASH_ALGORITHM_URI.
   */
  public static final String DEFAULT_XML_HASH_ALGORITHM_URI_PROPERTY_NAME = "DEFAULT_XML_HASH_ALGORITHM_URI";

  /**
   * Property name of DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_URI.
   */
  public static final String DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_URI_PROPERTY_NAME = "DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_URI";

  /**
   * Property name of DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_NAME.
   */
  public static final String DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_NAME_PROPERTY_NAME = "DEFAULT_XML_DATA_ENCRYPTION_ALGORITHM_NAME";

  /**
   * Property name of DEFAULT_XML_DATA_ENCRYPTION_KEY_SIZE.
   */
  public static final String DEFAULT_XML_DATA_ENCRYPTION_KEY_SIZE_PROPERTY_NAME = "DEFAULT_XML_DATA_ENCRYPTION_KEY_SIZE";

  /**
   * Property name of DEFAULT_XML_KEY_ENCRYPTION_ALGORITHM_URI.
   */
  public static final String DEFAULT_XML_KEY_ENCRYPTION_ALGORITHM_URI_PROPERTY_NAME = "DEFAULT_XML_KEY_ENCRYPTION_ALGORITHM_URI";

  /**
   * Default password based encryption key factory algorithm property.
   */
  public static final String PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_ALGORITHM = "DEFAULT_PASSWORD_BASED_ENCRYPT_ALGORITHM";
  
  /**
   * Default password based encryption salt property.
   */
  public static final String PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_SALT = "DEFAULT_PASSWORD_BASED_ENCRYPT_SALT";
  
  /**
   * Default password based encryption iterations property.
   */
  public static final String PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_ITERATIONS = "DEFAULT_PASSWORD_BASED_ENCRYPT_ITERATIONS";
  
  /**
   * Default password based encryption cipher algorithm property.
   */
  public static final String PROPERTY_DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM = "DEFAULT_PASSWORD_BASED_ENCRYPT_CIPHER_ALGORITHM";
  
  /**
   * Password based encryption use IV propertyy.
   */
  public static final String PROPERTY_PASSWORD_BASED_ENCRYPT_USE_IV = "PASSWORD_BASED_ENCRYPT_USE_IV";

  /**
   * Default hash algorithm property.
   */
  public static final String PROPERTY_DEFAULT_HASH_ALGORITHM = "DEFAULT_HASH_ALGORITHM";

  /**
   * Default cipher algorithm property.
   */
  public static final String PROPERTY_DEFAULT_CIPHER_ALGORITHM = "DEFAULT_CIPHER_ALGORITHM";

  /**
   * Key service module name.
   */
  public static final String GCIS_RM_KEYSERVICE_MODULE_NAME = "gcis_rm_keyservice";
}
