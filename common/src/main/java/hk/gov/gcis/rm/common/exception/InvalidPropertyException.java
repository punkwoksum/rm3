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

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * An exception to report invalid java property in a java.util.Properties object.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2006/05/29 10:59:52  gary
 * <br/>Typo
 * <br/>
 * <br/>Revision 1.2  2006/05/29 04:08:16  gary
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
public class InvalidPropertyException extends Exception {

  private final String m_invalidProperty; //$IGN_Use_transient_keyword$<working as intended>
	
  /**
   * Constructor.
   */
  protected InvalidPropertyException() {
    this(null);
  }

  /**
   * Constructor.
   * @param s Error message.
   */
  protected InvalidPropertyException(String s) {
    this(s, null);
  }

  /**
   * Constructor - to create an instance of InvalidPropertyException with reason and
   * the property name causing the exception.
   *
   * @param exceptionStr  Reason of the exception.
   * @param propertyName  Property name which is causing the exception.
   */
  public InvalidPropertyException(String exceptionStr, String propertyName) {
    super(exceptionStr);
    m_invalidProperty = propertyName;
  }

  /**
   * Returns the property name causing the exception.
   *
   * @return property name.
   */
  public String getInvalidProperty() {
    return m_invalidProperty;
  }
}
