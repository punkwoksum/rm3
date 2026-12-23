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
 * KeyStoreInfoRecordTemperedException indicates a record in the database table 
 * KEY_STORE_INFO had been changed outside the Key Management Utility.  
 * The signature of the record is invalid.
 * <br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1  2006/08/02 04:01:28  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class KeyStoreInfoRecordTemperedException extends KeyServiceException {

	@Serial
	private static final long serialVersionUID = 1L;
	
  /**
   * Construct a KeyStoreInfoRecordTemperedException.
   * @param friendlyAlias The friendly alias which has a corrupted database record.
   * @param date Date for which the certificate/key is valid.
   */
  public KeyStoreInfoRecordTemperedException(String friendlyAlias, Date date) {
		
    super(ErrorCodes.ERROR_KEYSTORE_INFO_RECORD_TEMPERED, 
      "This KeyStoreInfo record has been tempered. friendlyAlias [" + friendlyAlias + "] date [" + dateToString(date) + "]", null);
  }
	
  /**
   * Construct a KeyStoreInfoRecordTemperedException.
   * @param issuerName The issuer name of the certificate/key
   * @param serialNo Serial number of the certificate/key.
   */
  public KeyStoreInfoRecordTemperedException(String issuerName, String serialNo) {
		
    super(ErrorCodes.ERROR_KEYSTORE_INFO_RECORD_TEMPERED, 
      "This KeyStoreInfo record has been tempered. IssuerName [" + issuerName + "] SerialNo [" + serialNo + "]", null);
  }
}
