/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.exception;

import java.io.Serial;

/**
 * User defined exception when fails to validate recon file content.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2017/06/26 04:28:51  marcus
 * <br/>add serialVersionUID
 * <br/>
 * <br/>Revision 1.7  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/06/28 04:13:42  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 05:44:26  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class ValidationException extends Exception { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended> //$IGN_Avoid_Serialized_class_with_no_instance_variables$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>
	
	@Serial
	private static final long serialVersionUID = -4489758160878695771L;

	/**
     * Constructor of ValidationException.
     */
	public ValidationException() //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
	{
		this(null, null);
	}
		
	/**
     * Constructor of ValidationException.
     * @param message Error message
     */
	public ValidationException(String message) { //$IGN_Avoid_overloading_methods_on_argument_types$<Working as intended> //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
		this(message, null);

	}
	
	/**
     * Constructor of ValidationException.
     * @param t Throwable exception
     */
	public ValidationException(Throwable t) { //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
		this(null, t);

	}
	
	/**
     * Constructor of ValidationException.
     * @param message Error message
     * @param t Throwable exception
     */
	public ValidationException(String message, Throwable t) { //$IGN_Declare_only_private_constructors_in_utility_classes$<Working as intended> //$IGN_Declare_static_class_constructor_private$<Working as intended>
		super(message, t);

	}

}
