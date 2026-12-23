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

package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.paymentmanagement;

import hk.gov.gcis.rm.payment.jaxb.cancelpayment.CancelPaymentResponse;
import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.PaymentSessionBeanBase;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.Stateless;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.payment.datastructure.PSDOStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.ComparisonUtils;
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;

/**
 * Implementation to perform Local business interface to perform payment management business logic.<br>
 * <br>
 *          <br>
 *          <br>
 */
@Stateless(name = "PaymentManagementSessionEJB")
@PermitAll
@RunAs("keyservice_readonly")
public class PaymentManagementSessionEJB extends PaymentSessionBeanBase implements ILocalPaymentManagementSession, IPaymentManagementSession {

	/**
	 * Logger used by online payment session bean.
	 */
	private static PaymentLogger logger = PaymentLogger.getLogger(PaymentManagementSessionEJB.class);

	/**
	 * Submit void payment request to EGIS Payment Server (through EGIS messaging).
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code
	 * @param paymentID       	   Payment ID
	 * @return Signed PSDO is returned.
	 * @throws PaymentException Occurs when void payment request cannot be sent to EGIS Payment Server.
	 */
	public hk.gov.gcis.rm.payment.datastructure.VoidResultInfo voidPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {
		try {

			//Call payment client kit to receive payment result
			hk.gov.gcis.rm.payment.datastructure.VoidResultInfo voidResultInfo = paymentClientKit.voidPaymentRequest(applicationID, branchCode, paymentID);

			//Raw document
//			Document rawDocument = XmlUtils.createDomDocument(voidResultInfo..getPSDRSignature());
//
//			Element dsElement = (Element) rawDocument.getElementsByTagNameNS(Constants.SignatureSpecNS, Constants._TAG_SIGNATURE).item(0);
//			dsElement.getParentNode().removeChild(dsElement);
//
//			//Data Unmarshalling (ReceiveDigitalReceiptResponse)
//			ReceiveDigitalReceiptResponse receiveDigitalReceiptResponse = (ReceiveDigitalReceiptResponse) CastorUtils.unmarshal(
//					ReceiveDigitalReceiptResponse.class, rawDocument);
//
//			//Update selected FI, payment method and payment status and PSDR fields
//			PayTran payTran = updatePaymentTran(receiveDigitalReceiptResponse);
//
//			//Create PSDR
//			createPSDR(receiveDigitalReceiptResponse, receiptToken, psdrStatusInfo, payTran);
//
//			//Create payment transaction summary page
//			createPaymentTranSummary(receiveDigitalReceiptResponse, payTran);
//
//			return psdrStatusInfo.getPSDR();
			return voidResultInfo;

		} catch (Exception ex) {

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);

				logError("System Exception", pe);
				throw pe;
			}
		}
	}
	
	/**
	 * Submit cancel payment request to EGIS Payment Server (through EGIS messaging).
	 *
	 * @param applicationID          Application ID
	 * @param branchCode             Application Branch Code
	 * @param paymentID       	   Payment ID
	 * @return Signed PSDO is returned.
	 * @throws PaymentException Occurs when cancel payment request cannot be sent to EGIS Payment Server.
	 */
	public hk.gov.gcis.rm.payment.datastructure.CancelResultInfo cancelPaymentRequest(String applicationID, String branchCode, String paymentID)
			throws PaymentException {
		try {
			
			//Call payment client kit to receive payment result
			hk.gov.gcis.rm.payment.datastructure.CancelResultInfo cancelResultInfo = paymentClientKit.cancelPaymentRequest(applicationID, branchCode, paymentID);
			
			PSDRStatusInfo psdrStatusInfo = cancelResultInfo.getPsdrStatusInfo();
			
			if(psdrStatusInfo!=null) {
				Document rawDocument = XmlUtils.createDomDocument(psdrStatusInfo.getRawUnsignedPSDR());
				CancelPaymentResponse cancelPaymentResponse = SoapUtils.documentToJaxb(rawDocument, CancelPaymentResponse.class);
				
				//Update selected FI, payment method and payment status and PSDR fields
				PayTran payTran = updatePaymentTran(cancelPaymentResponse.getPSDR());

				//Create PSDR
				createPSDR("N/A", psdrStatusInfo, payTran);

				//Create payment transaction summary page
				//createPaymentTranSummary(cancelPaymentResponse.getPSDR(), payTran);
			}
			
			return cancelResultInfo;

		} catch (Exception ex) {

			if (ex instanceof PaymentException exception) {
				throw exception;
			} else {
				//For other exception, treat it as system exception
				PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);

				logError("System Exception", pe);
				throw pe;
			}
		}
	}

}
