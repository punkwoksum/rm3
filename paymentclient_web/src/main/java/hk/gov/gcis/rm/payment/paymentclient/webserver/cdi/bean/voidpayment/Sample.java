/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.voidpayment;

//import Java standard package(s) -- BEGIN
import java.util.Map;

        import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.VoidResultInfo;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import internal library package(s) -- END
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END
//import module package(s) -- BEGIN
        import hk.gov.gcis.rm.payment.utils.LocaleConverter;

/**
 * Void sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * </p>
 * <br/>
 * 
 * @version $Revision$<br/>
 *          <br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_void_sample")
public class Sample extends EnvPropertiesBase {
	public Sample() {
		super();
		applicationId = "TEST";
		branchCode = "00";
		paymentID = "";
	}

	public String submitRequest() {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		try {
			 
		    
		      //Get Application ID
		      if (applicationId.length() > 8) {
		        facesContext.addMessage(null, new FacesMessage("Invalid applicationID"));
		        return null;
		      }
		      //Get Branch Code ('00' if no branch code)
		      if (branchCode.length() > 2) {
		        facesContext.addMessage(null, new FacesMessage("Invalid branchCode"));
		        return null;
		      }
		      //Get Currency Code (e.g. HKD)
		      if (paymentID.length() > 16) {
		        facesContext.addMessage(null, new FacesMessage("Invalid paymentID"));
		        return null;
		      }

		      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

		      //Optional : Save the attribute values in http session (used in payment error/fail case)
		      ///////////////////////////////////////////////////////////////////////////////////////////
 		      sessionMap.put(WebConstants.FORM_APP_ID, applicationId);
		      sessionMap.put(WebConstants.FORM_BRANCH_CODE,  branchCode);
		      sessionMap.put(WebConstants.FORM_PAYMENT_ID,  paymentID);
		 
		      ///////////////////////////////////////////////////////////////////////////////////////////
		  	// Start calling payment API
				IPaymentClient client = new PaymentClient();

				VoidResultInfo response = client.voidPaymentRequest(applicationId, branchCode, paymentID);
			if (response != null) {
				facesContext.getExternalContext().getRequestMap().put(WebConstants.VOID_STATUS,
						response);
				return "/voidpayment/sample/enqsuccess";
			}else{
				return "/voidpayment/sample/enqerror";
			}
		} catch (PaymentException e) {
			logError("Payment Exception when calling IPaymentClient#voidPaymentRequest e.getErrorCode() : "
					+ e.getErrorCode() + " e.getCause() : " + e.getCause() + " e.getMessage() : " + e.getMessage()
					+ " e.getCanRetry() : " + e.getCanRetry(), e);
			VoidResultInfo response = new VoidResultInfo(e.getErrorCode(), e.getMessage());
			facesContext.getExternalContext().getRequestMap().put(WebConstants.VOID_STATUS,
					response);
			return "/voidpayment/sample/enqerror";
		} catch (Exception e) {
			logError("Exception in voidPaymentRequest: ", e);
			VoidResultInfo response = new VoidResultInfo("N/A", e.getMessage());
			facesContext.getExternalContext().getRequestMap().put(WebConstants.VOID_STATUS,
					response);
			return "/voidpayment/sample/enqerror";
		}
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	
	public String getPaymentID() {
		return paymentID;
	}

	public void setPaymentID(String paymentID) {
		this.paymentID = paymentID;
	}
	
 
	// public method(s) -- END

	// protected constant(s) -- BEGIN
	// protected constant(s) -- END

	// protected method(s) -- BEGIN
	// protected method(s) -- END

	// private method(s) -- BEGIN
	// private method(s) -- END






	// private data member(s) -- BEGIN
	private String applicationId;
	private String branchCode;
	private String paymentID;
 
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}
