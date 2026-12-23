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
 * Creation Date: 2006/08/02
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.exception;

import java.io.Serial;

/**
 * PasswordNotFoundException indicate no password had been found in the
 * Key Management Utility database.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2006/08/10 06:22:06  edmond
 * <br/>Update Javadoc for constructor
 * <br/>
 * <br/>Revision 1.2  2006/08/02 08:02:15  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.1  2006/08/02 07:18:05  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class PasswordNotFoundException extends PasswordStoreException {

	@Serial
	private static final long serialVersionUID = 1L;

  /**
   * Construct a PasswordNotFoundException.
   * @param userID User ID.
   * @param usageType Usage type.
   */
  public PasswordNotFoundException(String userID, String usageType) {
    super(ErrorCodes.ERROR_PASSWORD_NOT_FOUND, "Password was not found for user id [" + userID + "] usage type [" + usageType + "]");
  }

}
