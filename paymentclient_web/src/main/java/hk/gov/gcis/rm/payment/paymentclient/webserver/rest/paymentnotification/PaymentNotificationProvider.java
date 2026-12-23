package hk.gov.gcis.rm.payment.paymentclient.webserver.rest.paymentnotification;

import java.util.Properties;

import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.OnlinePaymentDelegate;
import hk.gov.gcis.rm.payment.rest.RestUtils;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.paymentnotification.PaymentNotificationResponse;
import hk.gov.gcis.rm.payment.types.IErrorCodes;


@Path("/paynoti")
public class PaymentNotificationProvider extends PaymentRestBase {

	/**
	 * 
	 * REST web service for payment notification.
	 * @param paymentNotificationRequest PaymentNotificationRequest
	 * @return Response
	 * 
	 */
	@POST
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	public Response paymentNotification(
			@HeaderParam("Accept") String acceptHeader,
			String paymentNotificationRequest) throws Exception
	{
		logDebug("[paymentNotification] - " + hashCode() + " BEGIN");
		
		PaymentNotificationResponse paymentNotificationResponse = null;
		
		try {
			paymentNotificationResponse = processPaymentNotificationRequest(paymentNotificationRequest);
		} catch (Exception ex) {

			boolean logError = true;
			boolean logWarn = false;
			String logMsg = "General exception raised in paymentNotification:";

			if (ex instanceof PaymentException pe) {
				if (IErrorCodes.INVALID_PSDO_XML_FORMAT.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_TRANSACTION_ID.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_APP_REF_ID.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_APP_ID.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_APP_BRANCH_CODE.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_CURRENCY_CODE.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_PAYMENT_AMOUNT.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_LOCALE.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_RETURN_URL.equals(pe.getErrorCode()) ||
						IErrorCodes.INVALID_SENDER_IP_ADDRESS.equals(pe.getErrorCode()) ||						
						IErrorCodes.NO_AVAILABLE_PAYMENT_METHOD.equals(pe.getErrorCode()) ||
						IErrorCodes.DOUBLE_PAYMENT_NOT_ALLOWED.equals(pe.getErrorCode())) {
					logError = false;
					logWarn = false;
				}	else if (IErrorCodes.IP_ADDRESS_NOT_REGISTERED.equals(pe.getErrorCode())) {
					logError = false;
					logWarn = true;					
				}
				logMsg = logMsg + " " + pe.getMessage();
			}
			
			if (logError) 
				logError(logMsg, ex);
			else if (logWarn)
				logWarn(logMsg, ex);
			else
				logInfo(logMsg, ex);
				
			try {
				return RestUtils.buildFaultResponse(ex, acceptHeader);
			}
			catch (Exception ex2) {
				logError("General exception raised when generating fault in paymentNotification", ex2);
			}
		}
		logDebug("[paymentNotification] - " + hashCode() + " END");
		
		return RestUtils.buildOkResponse(paymentNotificationResponse, acceptHeader);
	}
	
	private PaymentNotificationResponse processPaymentNotificationRequest(String paymentNotificationRequest) throws Exception
	{
		Properties props = new Properties();
		
		OnlinePaymentDelegate onlinePaymentDelegate = new OnlinePaymentDelegate(props);
		
		return (PaymentNotificationResponse)RestUtils.documentToJAXB(onlinePaymentDelegate.processPaymentNotificationRequest(paymentNotificationRequest), PaymentNotificationResponse.class);
	}
	// private constant(s) -- END
}
