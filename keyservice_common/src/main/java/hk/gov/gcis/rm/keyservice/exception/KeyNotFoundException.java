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
import java.util.Date;

/**
 * KeyNotFoundException indicates no key record was located in the 
 * Key Management Utility database.
 * <br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1  2006/08/02 07:18:05  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.1  2006/08/02 04:00:57  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class KeyNotFoundException extends KeyServiceException {

	@Serial
	private static final long serialVersionUID = 1L;
	
  /**
   * Construct a KeyNotFoundException.
   * @param friendlyAlias The friendly alias for the key to be located.
   * @param date The date of which the key is valid. 
   */
  public KeyNotFoundException(String friendlyAlias, Date date) {
    super(ErrorCodes.ERROR_NO_KEY_FOUND_FOR_ALIAS, 
      "No private key has been found for friendlyAlias [" + friendlyAlias + "] Date [" + dateToString(date) + "]");
  }
	
  /**
   * Construct a KeyNotFoundException.
   * @param issuerName Issuer name of the key to be located.
   * @param serialNo Serial number of the key to be located.  
   */
  public KeyNotFoundException(String issuerName, String serialNo) {
    super(ErrorCodes.ERROR_NO_KEY_FOUND, 
      "No private key has been found for issuer name [" + issuerName + "] serial no [" + serialNo + "]");
  }
}
