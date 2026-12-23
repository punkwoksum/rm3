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
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.client;

import java.util.Properties;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.ss.messaging.client.MessagingClient;

/**
 * Default Implementation of payment client kit using SOAP<br>
 * In this implementation, NO signature verification is done on verifyPSDO() and verifyPSDR() API.<br>
 * Therefore, it just return true on this implementation.
 *
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2017/06/30 05:01:47  marcus
 * <br/>formatting
 * <br/>
 * <br/>Revision 1.5  2017/06/30 02:46:09  marcus
 * <br/>add javadoc
 * <br/>
 * <br/>Revision 1.4  2017/05/08 09:20:18  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.3.8.2  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.3.8.1  2017/03/23 08:17:01  marcus
 * <br/>payment method selection
 * <br/>
 * <br/>Revision 1.3  2007/02/22 10:42:13  stanley
 * <br/>1) return PSDRStatusInfo instead of PSDR
 * <br/>2) proximity config of SCOPES messaging client
 * <br/>3) add getSignatureDate()
 * <br/>
 * <br/>Revision 1.2  2007/01/23 11:52:56  stanley
 * <br/>amend javadoc
 * <br/>
 * <br/>Revision 1.1.1.1  2006/08/23 04:51:47  stanley
 * <br/>no message
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class DefaultPaymentClientKitSoapImpl extends PaymentClientKitSoapBase {

	/**
	 * Create and return the Messaging Client Kit object.
	 *
	 * @param runtimeProperties  Runtime properties
	 * @return Messaging Client Kit object
	 * @throws Exception Occurs when unexpected exception occur.
	 *
	 */
	public MessagingClient getMessagingClient(Properties runtimeProperties) throws Exception {
		return new MessagingClient(runtimeProperties);
	}

	/**
	 * Verify PSDO to ensure that the payment details is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract PSDO digital signature from the document.</li>
	 * <li>Verify PSDO digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedPSDO Signed PSDO
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyPSDO(Object signedPSDO) throws PaymentException {
		logger.logDebug("Call verifyPSDO()");
		return true;
	}

	/**
	 * Verify PSDR to ensure that the payment receipt is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract PSDR digital signature from the document.</li>
	 * <li>Verify PSDR digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedPSDR Signed PSDR
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when the payment details are modified by another.
	 *
	 */
	public boolean verifyPSDR(Object signedPSDR) throws PaymentException {
		logger.logDebug("Call verifyPSDO()");
		return true;
	}

	/**
	 * Verify payment authorization response to ensure that the payment receipt is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract payment authorization response from the document.</li>
	 * <li>Verify payment authorization response digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedPAR Signed payment authorization response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when the payment details are modified by another.
	 *
	 */
	public boolean verifyPAR(Object signedPAR) throws PaymentException {
		logger.logDebug("Call verifyPAR()");
		return true;
	}
	
	/**
	 * Verify void response to ensure that the payment details is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract Void digital signature from the document.</li>
	 * <li>Verify Void digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedVoid Signed Void response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyVoid(Object signedVoid) throws PaymentException {
		logger.logDebug("Call verifyVoid()");
		return true;
	}
	
	 /**
	  * Verify Cancellation Response to ensure that the response details are not modified by someone else.
	  * <p>
	  * <ol>
	  * <li>Extract Cancellation Response digital signature from the document.</li>
	  * <li>Verify Cancellation Response digital signature.</li>
	  * </ol>
	  * <p>
	  *
	  * @param signedCancel Signed Cancellation Response
	  * @return A boolean value showing whether the signature is valid or not
	  * @throws PaymentException Occurs when unexpected exception occur.
	  *
	  */
	 public boolean verifyCancel(Object signedCancel) throws PaymentException {
		logger.logDebug("Call verifyCancel()");
		return true;
	}
	
	/**
	   * Verify FPS order response to ensure that the payment details is not modified by another.
	   * <p>
	   * <ol>
	   * <li>Extract FPS order response signature from the document.</li>
	   * <li>Verify FPS order response digital signature.</li>
	   * </ol>
	   * <p>
	   *
	   * @param signedFPSOrderResponse Signed FPS Order Response
	   * @return A boolean value showing whether the signature is valid or not
	   * @throws PaymentException Occurs when unexpected exception occur.
	   *
	   */
	public boolean verifyFPSOR(Object signedFPSOrderResponse) throws PaymentException {
		logger.logDebug("Call verifyFPSOR()");
		return true;
	}
	
	@Override
	public boolean verifyLDWOR(Object signedLDWOrderResponse) throws PaymentException {
		logger.logDebug("Call verifyLDWOR()");
		return true;
	}
	
	/**
	   * Verify PSDR from payment notification request to ensure that it was not modified.
	   * <p>
	   * <ol>
	   * <li>Extract PSDR digital signature from the document.</li>
	   * <li>Verify PSDR digital signature.</li>
	   * </ol>
	   * <p>
	   *
	   * @param signedFPSPSDR Signed PSDR
	   * @return A boolean value showing whether the signature is valid or not
	   * @throws PaymentException Occurs when the payment details are modified by another.
	   *
	   */
	public boolean verifyNotiPSDR(Object signedFPSPSDR) throws PaymentException {
		logger.logDebug("Call verifyNotiPSDR()");
		return true;
	}
}
