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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.paymentmethodselection;

//import Java standard package(s) -- BEGIN
import java.util.Locale;
import java.util.Map;

        import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.payselect.SelectionPageInfo;
import hk.gov.gcis.rm.payment.exception.PaymentException;
//import internal library package(s) -- END
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;

/**
 * Payment configuration enquiry sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1.2.3  2017/04/25 03:57:42  marcus
 * remove the preference payment method code
 *
 * Revision 1.1.2.2  2017/03/28 09:18:24  marcus
 * update point to notes
 *
 * Revision 1.1.2.1  2017/03/23 08:17:01  marcus
 * payment method selection
 * Revision 1.1.2.1 2017/03/21 02:56:57 marcus Support
 * mobile payment
 *
 * Revision 1.1 2014/01/29 09:08:12 kai Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * 
 * @version $Revision$<br/>
 *          <br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_paymentmethodselection_sample")
public class Sample extends EnvPropertiesBase {
	public Sample() {
		super();
		applicationId = "TEST";
		branchCode = "00";
		currencyCode = "HKD";
		paymentAmount = "999.99";
		locale = "en";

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
		      if (currencyCode.length() > 3) {
		        facesContext.addMessage(null, new FacesMessage("Invalid currencyCode"));
		        return null;
		      }

		      double paymentAmountDouble = 0.0;
		      try {
		        paymentAmountDouble = Double.parseDouble(paymentAmount);
		      } catch (Exception e) {
		        //Set an invalid value
		        paymentAmountDouble = -9999;
		      }

		     
		      //Convert the locale variant to standard java locale code (i.e. Locale.ENGLISH | Locale.TRADITIONAL_CHINESE | Locale.SIMPLIFIED_CHINESE)
		      Locale localeCode = LocaleConverter.convertLocale( locale);

		      Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

		      //Optional : Save the attribute values in http session (used in payment error/fail case)
		      ///////////////////////////////////////////////////////////////////////////////////////////
 		      sessionMap.put(WebConstants.FORM_APP_ID, applicationId);
		      sessionMap.put(WebConstants.FORM_BRANCH_CODE,  branchCode);
		      sessionMap.put(WebConstants.FORM_PAYMENT_AMOUNT,  paymentAmount);
		      sessionMap.put(WebConstants.FORM_LOCALE,   locale);
		      sessionMap.put(WebConstants.FORM_CURRENCY_CODE,  currencyCode);
		 
		      ///////////////////////////////////////////////////////////////////////////////////////////
		  	// Start calling payment API
				IPaymentClient client = new PaymentClient();

		      SelectionPageInfo response = client.getPaymentMethodSelection(  applicationId,   branchCode,   currencyCode,
					paymentAmountDouble, localeCode) ;
			if (response != null) {
				facesContext.getExternalContext().getRequestMap().put(WebConstants.PAYMENT_METHOD_SELECTION,
						response);
				return "/paymentmethodselection/sample/enqsuccess";
			}else{
				return "/paymentmethodselection/sample/enqerror";
			}
		} catch (PaymentException e) {
			logError("Payment Exception when calling IPaymentClient#enquirePaymentMethodAvailStatus e.getErrorCode() : "
					+ e.getErrorCode() + " e.getCause() : " + e.getCause() + " e.getMessage() : " + e.getMessage()
					+ " e.getCanRetry() : " + e.getCanRetry());
			return "/paymentmethodselection/sample/enqerror";
		} catch (Exception e) {
			logError("Exception in submitPaymentConfigEnquiryRequest: ", e);
			return "/paymentmethodselection/sample/enqerror";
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

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(String paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public String getLocale() {
		return locale;
	}

	public void setLocale(String locale) {
		this.locale = locale;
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
	private String currencyCode;
	private String paymentAmount;
	private String locale;
 
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}
