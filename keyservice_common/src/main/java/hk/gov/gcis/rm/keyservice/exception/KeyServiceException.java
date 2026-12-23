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

import hk.gov.gcis.rm.common.exception.ApplicationException;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * KeyServiceException for exception handling.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2006/08/02 04:01:28  gary
 * <br/>Improved error handling.
 * <br/>
 * <br/>Revision 1.11  2006/07/11 13:04:18  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.10  2006/06/15 07:33:58  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.9  2006/06/13 11:21:19  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.8  2006/06/07 04:18:48  gary
 * <br/>Add constructor.
 * <br/>
 * <br/>Revision 1.7  2006/05/16 08:23:47  gary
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


public class KeyServiceException extends ApplicationException {

  /**
   * Construct a KeyServiceException.
   * @deprecated To be removed.
   */
  public KeyServiceException() {
    super("", "");
  }

  /**
   * Construct a KeyServiceException.
   * @deprecated To be removed.
   * @param errorMessage error message.
   */
  public KeyServiceException(String errorMessage) {
    super("", errorMessage);
  }

  /**
   * Construct a KeyServiceException.
   * @deprecated To be removed.
   * @param errorMessage Error message.
   * @param cause Cause of exception.
   */
  public KeyServiceException(String errorMessage, Throwable cause) {
    super("", errorMessage, cause);
  }

  /**
   * Construct a KeyServiceException.
   * @param errorCode Error code (refer to ErrorCodes).
   * @param errorMessage Error message.
   * @param cause Cause of exception.
   */
  public KeyServiceException(String errorCode, String errorMessage, Throwable cause) {
    super(errorCode, errorMessage, cause);
  }

  /**
   * Construct a KeyServiceException.
   * @param errorCode Error code (refer to ErrorCodes).
   * @param errorMessage Error message.
   */
  public KeyServiceException(String errorCode, String errorMessage) {
    super(errorCode, errorMessage);
  }

  /**
   * Construct a KeyServiceException.
   * @param errorCode  Error code (refer to ErrorCodes).
   * @param errorMessage Error message.
   * @param cause Cause of exception.
   * @param messageParameters Error message parameters.
   */
  public KeyServiceException(String errorCode, String errorMessage, Throwable cause, Object[] messageParameters) {
    super(errorCode, errorMessage, cause, messageParameters);
  }

  /**
   * Return a string representation of date object.
   * @param date Date to convert to string
   * @return Date format in DD/MM/YYYY HH24:MI:SS
   */
  protected static String dateToString(Date date) {
    if (date == null) {
      return null;
    }
    try {
      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
      return sdf.format(date);
    } catch (Exception impossible) {
      return null;
    }
  }
}
