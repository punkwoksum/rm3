/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang 
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.exception;

/**
 * Application exceptions are those related to user or manual error which
 * generally means the end user has the capability to fix it by themselves.
 * This class contains an error code, error parameters and a cause.  The error
 * code, error parameters are useful for sending them back for display at presentation
 * layer for user to view.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.18  2006/11/06 10:26:41  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.17  2006/09/13 03:18:38  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.16  2006/09/13 02:53:58  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.15  2006/07/10 09:07:33  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.14  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.13  2006/06/30 02:36:03  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.12  2006/06/27 08:41:31  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.11  2006/06/05 09:44:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.10  2006/05/29 04:06:43  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 *
 */
public class ApplicationException extends Exception {

  /**
   * errorCode generally used for associating an error from back end EJB layer to front end
   *  web layer.  This code can then be translated/ customized at the front end layer, say,
   *  ActionMessages of struts. 
   */
  protected final String errorCode; //$IGN_Always_declare_instance_fields_private$<working as intended> //$IGN_Use_transient_keyword$<working as intended>
	
  /**
   * messageParameters for plugging customized parameters into error messages.
   */
  protected final Object[] messageParameters; //$IGN_Always_declare_instance_fields_private$<working as intended> //$IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<working as intended> //$IGN_Use_transient_keyword$<working as intended>

  /**
   * Constructor.
   * @param errorCode Error code.
   * @param errorMessage Error message.
   */
  public ApplicationException(String errorCode, String errorMessage) {
    this(errorCode, errorMessage, (Throwable) null);
  }
	
  /**
   * Constructor.
   * @param errorCode Error code.
   * @param errorMessage Error message.
   * @param cause Cause of the exception.
   */
  public ApplicationException(String errorCode, String errorMessage, Throwable cause) {
    this(errorCode, errorMessage, cause, (Object[]) null);
  }

  /**
   * Constructor.
   * @param errorCode Error code.
   * @param errorMessage Error message.
   * @param cause Cause of the exception.
   * @param messageParameters Error message parameters that can be dynamically added to error messages.
   */
  public ApplicationException(String errorCode, String errorMessage, Throwable cause, Object[] messageParameters) {
    super(errorMessage, cause);
    this.errorCode = errorCode;
    this.messageParameters = messageParameters;
  }	
	
  /**
   * Return error message parameters as an array.
   * 
   * @return Returns the error message parameters.
   */
  public Object[] getMessageParameters() {
    return messageParameters; //$IGN_Avoid_returning_internal_array$<working as intended>
  }

  /**
   * Get error code.
   * @return Returns the error code.
   */
  public String getErrorCode() {
    return this.errorCode;
  }
	
  /**
   * Return string representation of the application
   * exception.
   * 
   * @return String representing the application exception.
   */
  public String toString() {
    return this.errorCode + " : " + super.toString();
  }
}
