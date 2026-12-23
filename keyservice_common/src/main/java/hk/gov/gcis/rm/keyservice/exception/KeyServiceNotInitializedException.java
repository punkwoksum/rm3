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
 * Creation Date: 2006/08/03
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.exception;

import java.io.Serial;

/**
 * KeyServiceNotInitializedException indicates that Key Management Utility has not
 * been properly initialized by the master key. 
 *  
 * A call to the KeyServiceManager#init(char[], String, String) 
 * is required to start the utility.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1  2006/08/03 09:11:39  gary
 * <br/>Improve error handling.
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
public class KeyServiceNotInitializedException extends KeyServiceException {

	@Serial
	private static final long serialVersionUID = 1L;

  /**
   * Error message for Key Management Utility not initialized.
   */
  public static final String ERROR_MESSAGE = "Keyservice has not been initialized.";
	
  public KeyServiceNotInitializedException() {
    super(ErrorCodes.ERROR_KEY_SERVICE_NOT_INITIALIZED, ERROR_MESSAGE);
  }
}
