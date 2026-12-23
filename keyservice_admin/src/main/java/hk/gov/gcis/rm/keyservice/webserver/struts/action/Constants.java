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

/**
 * Constants.<br/>
 * <br/>
 * Operation mode: Online<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2006/09/15 09:21:59  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.4  2006/06/15 07:33:58  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.3  2006/05/16 08:35:16  gary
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
public class Constants {
	
  private Constants() {}

  public static final String KEY_ADMIN_EJB = "keyAdminEjb";
  public static final String PASSWORD_ADMIN_EJB = "passwordAdminEjb";

  public static final String KEY_STORE_INDEX_ID = "keyStoreIndexID";
  public static final String KEY_REAL_ALIAS_ATTRIBUTE_NAME = "realAlias";
  public static final String KEY_FRIENDLY_ALIAS_ATTRIBUTE_NAME = "friendlyAlias";
  public static final String KEY_VALID_FROM_ATTRIBUTE_NAME = "validFrom";
  public static final String KEY_VALID_TO_ATTRIBUTE_NAME = "validTo";
  public static final String KEY_STATUS_ATTRIBUTE_NAME = "status";
  public static final String KEY_ISSUER_NAME_ATTRIBUTE_NAME = "issuerName";
  public static final String KEY_SERIAL_NO_ATTRIBUTE_NAME = "serialNo";
  public static final String KEY_SIGNATURE_ATTRIBUTE_NAME = "signature";
  public static final String KEY_LAST_UPDATE_DT_ATTRIBUTE_NAME = "lastUpdateDt";
  public static final String KEY_KS_INFO_ATTRIBUTE_NAME = "ksInfo";
  public static final String KEY_ATTRIBUTE_NAME = "key";
  public static final String KEY_STORE_INFO_ID = "keyStoreInfoID";
  public static final String KEY_STORE_TYPE = "storeType";
  public static final String KEY_STORE_LOCATION = "storeLocation";
  public static final String KEY_PROVIDER = "provider";
  public static final String KEY_LAST_UPDATE_DT = "lastUpdateDt";
    
  //Can be uncommented when required later
  //private static final String PASSWORD_STORE_ID = "passwordStoreId";
  //private static final String PASSWORD_ID = "id";
  //private static final String PASSWORD_USAGE_TYPE = "usageType";
  //private static final String PASSWORD_PASSWORD = "password";
  //private static final String PASSWORD_LAST_UPDATE_DT = "lastUpdateDt";
  public static final String SUPPORTED_KEY_STORE_TYPES = "SUPPORTED_KEY_STORE_TYPES";
}
