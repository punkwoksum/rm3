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

import java.io.Serial;

/**
 * Password Store Exception.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/08/02 07:18:05  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.5  2006/07/11 13:04:18  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.3  2006/06/13 11:21:19  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/16 08:25:16  gary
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
public class PasswordStoreException extends KeyServiceException {

	@Serial
	private static final long serialVersionUID = 1L;

  /**
   * Construct a PasswordStoreException.
   * @deprecated To be removed
   */
  public PasswordStoreException() {
    super("", "");
  }

  /**
   * Construct a PasswordStoreException.
   * @deprecated To be removed
   * @param errorMessage error message.
   */
  public PasswordStoreException(String errorMessage) {
    super("", errorMessage);
  }

  /**
   * Construct a PasswordStoreException.
   * @deprecated To be removed
   * @param errorMessage Message
   * @param cause Cause of exception.
   */
  public PasswordStoreException(String errorMessage, Throwable cause) {
    super("", errorMessage, cause);
  }

  /**
   * Construct a PasswordStoreException.
   * @param errorCode  Error code (refer to ErrorCodes)
   * @param errorMessage Message
   * @param cause Reason
   */
  public PasswordStoreException(String errorCode, String errorMessage, Throwable cause) {
    super(errorCode, errorMessage, cause);
  }

  /**
   * Construct a PasswordStoreException.
   * @param errorCode  Error code (refer to ErrorCodes)
   * @param errorMessage Message
   */
  public PasswordStoreException(String errorCode, String errorMessage) {
    super(errorCode, errorMessage);
  }
}
