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

/**
 * User defined exception when there is error in encoding DR.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2017/05/08 09:16:47  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.8.2.1  2017/04/18 06:40:58  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:55  alexis
 * <br/>Payment sources revised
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
public class DRDecodingException extends Exception { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended> //$IGN_Avoid_Serialized_class_with_no_instance_variables$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
    @Serial
	private static final long serialVersionUID = 1L;
  /**
   * Constructor of DRDecodingException.
   */
  public DRDecodingException() //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
  {
    this(null, null);
  }
		
  /**
   * Constructor of DRDecodingException.
   * @param message Error message
   */
  public DRDecodingException(String message) { //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
    this(message, null);
  }
	
  /**
   * Constructor of DRDecodingException.
   * @param message Error message
   * @param t Error Throwable exception
   */
  public DRDecodingException(String message, Throwable t) { //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
    super(message, t);
  }

}
