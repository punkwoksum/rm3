/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li, Gary Tse
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/08/23
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.exception;

import java.io.Serial;

import hk.gov.gcis.rm.common.exception.ApplicationException;

/**
 * Reconciliation report exception.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.1  2006/08/25 02:58:37  gary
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
public class ReportException extends ApplicationException {

	@Serial
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor.  Create a report exception.
	 * @param errorCode Error code.
	 * @param errorMessage Error message.
	 * @param cause Cause of exception.
	 * @param messageParameters Error message parameters.
	 */
	public ReportException(String errorCode, String errorMessage, Throwable cause, Object[] messageParameters) {
		super(errorCode, errorMessage, cause, messageParameters);
	}

	/**
	 * Constructor.  Create a report exception.
	 * @param errorCode Error code.
	 * @param errorMessage Error message.
	 * @param cause Cause of exception.
	 */
	public ReportException(String errorCode, String errorMessage, Throwable cause) {
		super(errorCode, errorMessage, cause);
	}

	/**
	 * Constructor.  Create a report exception.
	 * @param errorCode Error code.
	 * @param errorMessage Error message.
	 */
	public ReportException(String errorCode, String errorMessage) {
		super(errorCode, errorMessage);
	}	
}
