/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.exception;

import java.io.Serial;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * User defined exception when there is error in performing payment operations.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.19  2017/05/08 09:16:47  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.18.2.1  2017/04/18 06:40:58  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.18  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.17.2.1  2007/06/22 06:06:57  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.17  2007/01/26 02:50:46  stanley
 * <br/>Do not extends to ApplicationException such that it will not depend on RM common
 * <br/>
 * <br/>Revision 1.16  2006/10/13 08:56:28  alexis
 * <br/>revise error message format
 * <br/>
 * <br/>Revision 1.15  2006/07/17 09:50:03  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.14  2006/07/17 09:24:25  alexis
 * <br/>Set retry indicator
 * <br/>
 * <br/>Revision 1.13  2006/07/17 09:07:29  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.12  2006/07/17 09:04:58  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.11  2006/07/17 02:40:00  alexis
 * <br/>Add payment exception constructor
 * <br/>
 * <br/>Revision 1.10  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.9  2006/07/06 08:14:07  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.8  2006/06/30 03:31:35  stanley
 * <br/>change date format to yyyy/MM/dd HH:mm:ss
 * <br/>
 * <br/>Revision 1.7  2006/06/29 07:25:02  alexis
 * <br/>Exception format revised
 * <br/>
 * <br/>Revision 1.6  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:06:48  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:37  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentException extends Exception {
    
	@Serial
	private static final long serialVersionUID = 1L;
  /**
   * errorCode generally used for associating an error from back end EJB layer to front end
   *  web layer.  This code can then be translated/ customized at the front end layer, say,
   *  ActionMessages of struts. 
   */
  protected String errorCode = null;
		
  /**
   * Recorded timestamp when exception occurs.
   */
  protected Date timestamp = null;
	
  /**
   * Retry indicator.
   */
  protected boolean canRetry = false;
	
  /**
   * Parameters for this exception.
   */
  protected Object[] params = null;
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   */
  public PaymentException(String errorCode, String errorDesc) {
    this(errorCode, errorDesc, false, null, new Date());
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param canRetry Retry indicator
   */
  public PaymentException(String errorCode, String errorDesc, boolean canRetry) {
    this(errorCode, errorDesc, canRetry, null, new Date());
	}
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param actualThrowable Actual throwable exception
   */
  public PaymentException(String errorCode, String errorDesc, Throwable actualThrowable) {
    this(errorCode, errorDesc, false, actualThrowable, new Date());
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param actualThrowable Actual throwable exception
   * @param params Parameters for this exception
   */
  public PaymentException(String errorCode, String errorDesc, Throwable actualThrowable, Object[] params) {
    this(errorCode, errorDesc, false, actualThrowable, new Date());
    this.params = params; //$IGN_Avoid_Storing_Array_Directly$<Working as intended>
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param canRetry Retry indicator
   * @param params Parameters for this exception
   */
  public PaymentException(String errorCode, String errorDesc, boolean canRetry, Object[] params) { //$IGN_Avoid_overloading_methods_on_argument_types$<Working as intended>
    this(errorCode, errorDesc, canRetry, null, new Date());
    this.params = params; //$IGN_Avoid_Storing_Array_Directly$<Working as intended>
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param canRetry Retry indicator
   * @param actualThrowable Actual throwable exception
   */
  public PaymentException(String errorCode, String errorDesc, boolean canRetry, Throwable actualThrowable) {
    this(errorCode, errorDesc, canRetry, actualThrowable, new Date());
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param canRetry Retry indicator
   * @param actualThrowable Actual throwable exception
   * @param timestamp Recorded timestamp when exception occurs
   */
  public PaymentException(String errorCode, String errorDesc, boolean canRetry, Throwable actualThrowable, Date timestamp) {
    this(errorCode, errorDesc, canRetry, actualThrowable, timestamp, true);
  }
	
  /**
   * Constructor of PaymentException.
   * @param errorCode Error code
   * @param errorDesc Error message
   * @param canRetry Retry indicator
   * @param actualThrowable Actual throwable exception
   * @param timestamp Recorded timestamp when exception occurs
   * @param appendErrorCode2Desc Indicator to append error code to error message
   */
  public PaymentException(String errorCode, String errorDesc, boolean canRetry, Throwable actualThrowable, Date timestamp, boolean appendErrorCode2Desc) {
    super(appendErrorCode2Desc == true ? ( errorCode + "-" + errorDesc ) : errorDesc, actualThrowable); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
    this.errorCode = errorCode;		
    this.timestamp = timestamp;
    this.canRetry = canRetry;
  }

  /**
   * Get error code.
   * @return Returns the error code.
   */
  public String getErrorCode() {
    return this.errorCode;
  }
		
  /**
   * Get the error timestamp.
   * @return the error timestamp.
   */
  public Date getTimestamp() {
    return timestamp;
  }
	
  /**
   * Set the error timestamp.
   * @param timestamp The error timestamp to set.
   */
  public void setTimestamp(Date timestamp) {
    this.timestamp = timestamp;
  }
	
  /**
   * Get can retry indicator.
   * @return Returns the can retry indicator.
   */
  public boolean getCanRetry() {
    return canRetry;
  }
	
  /**
   * Set the can retry indicator.
   * @param canRetry The can retry indicator to set.
   */
  public void setCanRetry(boolean canRetry) {
    this.canRetry = canRetry;
  }

  /**
   * Get the error parameters.
   * @return Returns the error parameters.
   */
  public Object[] getParams() {
    return params; //$IGN_Avoid_returning_internal_array$<Working as intended>
  }

  /**
   * Set the error parameters.
   * @param params The error parameters to set.
   */
  public void setParams(Object[] params) {
    this.params = params; //$IGN_Avoid_Storing_Array_Directly$<Working as intended>
  }
	
  /**
   * Construct the full error string.
   * @return Returns the full error string.
   */
  public String toString() {
		
    String exception = ""; //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
    exception +=   "[PaymentException] "+getMessage(); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
    if (getTimestamp() != null) {
      exception += "\n\tTimestamp        : " + new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(getTimestamp()); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
    }
    if (getErrorCode() != null) {
      exception += "\n\tError Code       : " + getErrorCode(); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
    }
    if (getMessage() != null) {
      exception += "\n\tError Message    : " + getMessage(); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
    }
    exception += "\n\tRetry Indicator  : " + getCanRetry(); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
    if (getCause() != null) {
      exception += "\n\tWrapped Cause    : " + getCause(); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
    }
    if (getParams() != null) {
      for (int i = 0; i < getParams().length; i++) { //$IGN_Avoid_method_calls_in_loop$<Working as intended>
        exception += "\n\tParam " + ( i + 1 ) + "       : " + getParams()[i]; //$IGN_Avoid_string_concatenation_in_loop$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }
    }
    return exception;
  }

}
