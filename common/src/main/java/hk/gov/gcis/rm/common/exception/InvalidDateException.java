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
 * Invalid date exception.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/11/06 11:07:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/09/13 03:21:56  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/10 09:08:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/16 08:21:47  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.2  2006/05/29 04:07:40  gary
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
public class InvalidDateException extends Exception { //$IGN_Avoid_Serialized_class_with_no_instance_variables$<working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<not a util class>
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN

  /**
   * Constructor.
   */
  public InvalidDateException() { //$IGN_Declare_only_private_constructors_in_utility_classes$<not a util class> //$IGN_Declare_static_class_constructor_private$<working as intended>
    this(null);
  }

  /**
   * Constructor.
   * @param s Error message.
   */
  public InvalidDateException(String s) { //$IGN_Declare_only_private_constructors_in_utility_classes$<not a util class> //$IGN_Declare_static_class_constructor_private$<working as intended>
    super(s);
  }

  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
