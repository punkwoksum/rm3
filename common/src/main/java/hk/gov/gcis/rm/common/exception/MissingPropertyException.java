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
 * Exception to report a missing property in a java.util.Properties object.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/11/06 11:03:24  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/09/13 03:28:35  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.7  2006/07/11 03:03:46  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/10 09:11:32  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/27 08:41:31  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 09:47:46  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 04:08:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class MissingPropertyException extends Exception {

  private final String m_missingProperty; //$IGN_Use_transient_keyword$<working as intended>
	
  /**
   * Default constructor.
   */
  protected MissingPropertyException() {
    this(null);
  }

  /**
   * Constructor that accepts error message as parameter.
   *  
   * @param s Error message.
   */
  protected MissingPropertyException(String s) {
    this(s, null);
  }

  /**
   * Constructor.
   * 
   * @param exceptionStr The error message.
   * @param propertyName The missing property name.
   */
  public MissingPropertyException(String exceptionStr, String propertyName) {
    super(exceptionStr);
    m_missingProperty = propertyName;
  }

  /**
   * Return missing property name.
   * 
   * @return The missing property name.
   */
  public String getMissingProperty() {
    return m_missingProperty;
  }
	
}
