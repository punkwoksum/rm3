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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.mobilepayment;

import java.text.SimpleDateFormat;
//import Java standard package(s) -- BEGIN
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.datastructure.PaymentAuthResponse;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
//import internal library package(s) -- END

/**
 * Mobile payment sample bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.4  2017/07/31 09:24:18  marcus
 * display reject message to ui
 *
 * Revision 1.3  2017/06/13 09:27:28  marcus
 * handle exception
 *
 *
 * Revision 1.1.2.2  2017/04/28 09:29:11  marcus
 * *** empty log message ***
 *
 * Revision 1.1.2.1  2017/04/13 08:56:33  marcus
 * for mobile payment
 *
 *
 * </p>
 * <br/>
 * 
 * @version $Revision$<br/>
 *          <br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_mobilepayment_sample")
public class Sample extends EnvPropertiesBase {

	public Sample() {
		super();

		String currentDt = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		m_transactionId = "TXNID" + currentDt;
		m_applicationRefId = "APPREFID" + currentDt;
		m_applicationId = "TEST";
		m_branchCode = "00";
		m_currencyCode = ICurrencyCodes.HKD;
		m_paymentAmount = "999.99";
		m_locale = "en";
		m_paymentWalletToken = "";

		HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext()
				.getRequest();
		String requestURL = request.getRequestURL().toString();
		String contextPath = request.getContextPath();
		m_portalSystemReturnURL = requestURL.substring(0, requestURL.indexOf(contextPath) + contextPath.length())
				+ "/mobilepayment/sample/receivePaymentResult.jsf";

		m_payOptionValue = request.getParameter("payOption");

		Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
		if (sessionMap != null) {
			m_applicationId = (String) sessionMap.get(WebConstants.FORM_APP_ID);
			m_branchCode = (String) sessionMap.get(WebConstants.FORM_BRANCH_CODE);
			m_currencyCode = (String) sessionMap.get(WebConstants.FORM_CURRENCY_CODE);
			m_paymentAmount = (String) sessionMap.get(WebConstants.FORM_PAYMENT_AMOUNT);
			m_locale = (String) sessionMap.get(WebConstants.FORM_LOCALE);
		}
	}

	public String getTransactionId() {
		return m_transactionId;
	}

	public void setTransactionId(String transactionId) {
		m_transactionId = transactionId;
	}

	public String getApplicationRefId() {
		return m_applicationRefId;
	}

	public void setApplicationRefId(String applicationRefId) {
		m_applicationRefId = applicationRefId;
	}

	public String getApplicationId() {
		return m_applicationId;
	}

	public void setApplicationId(String applicationId) {
		m_applicationId = applicationId;
	}

	public String getBranchCode() {
		return m_branchCode;
	}

	public void setBranchCode(String branchCode) {
		m_branchCode = branchCode;
	}

	public String getCurrencyCode() {
		return m_currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		m_currencyCode = currencyCode;
	}

	public String getPaymentAmount() {
		return m_paymentAmount;
	}

	public void setPaymentAmount(String paymentAmount) {
		m_paymentAmount = paymentAmount;
	}

	public String getLocale() {
		return m_locale;
	}

	public void setLocale(String locale) {
		m_locale = locale;
	}

	public String getPortalSystemReturnURL() {
		return m_portalSystemReturnURL;
	}

	public void setPortalSystemReturnURL(String portalSystemReturnURL) {
		m_portalSystemReturnURL = portalSystemReturnURL;
	}

	public String getPrefPaymentMethods() {
		return m_prefPaymentMethods;
	}

	public void setPrefPaymentMethods(String prefPaymentMethods) {
		m_prefPaymentMethods = prefPaymentMethods;
	}

	public String getPayOptionValue() {
		return m_payOptionValue;
	}

	public void setPayOptionValue(String payOptionValue) {
		this.m_payOptionValue = payOptionValue;
	}

	public String getPaymentWalletToken() {
		return m_paymentWalletToken;
	}

	public void setPaymentWalletToken(String paymentWalletToken) {
		this.m_paymentWalletToken = paymentWalletToken;
	}

	public String submitPaymentRequest() {
		FacesContext facesContext = FacesContext.getCurrentInstance();
		try {
			// Get Tx ID (Generated from TP modules)
			if (m_transactionId.length() > 40) {
				facesContext.addMessage(null, new FacesMessage("Invalid transactionID"));
				return null;
			}
			// Get Application Ref. ID (Generated by application)
			if (m_applicationRefId.length() > 40) {
				facesContext.addMessage(null, new FacesMessage("Invalid applicationRefID"));
				return null;
			}
			// Get Application ID
			if (m_applicationId.length() > 8) {
				facesContext.addMessage(null, new FacesMessage("Invalid applicationID"));
				return null;
			}
			// Get Branch Code ('00' if no branch code)
			if (m_branchCode.length() > 2) {
				facesContext.addMessage(null, new FacesMessage("Invalid branchCode"));
				return null;
			}
			// Get Currency Code (e.g. HKD)
			if (m_currencyCode.length() > 3) {
				facesContext.addMessage(null, new FacesMessage("Invalid currencyCode"));
				return null;
			}

			// Get Currency Code (e.g. HKD)
			if (m_paymentWalletToken.trim().length() == 0) {
				facesContext.addMessage(null, new FacesMessage("Invalid paymentWalletToken"));
				return null;
			}

			double paymentAmountDouble = 0.0;
			try {
				paymentAmountDouble = Double.parseDouble(m_paymentAmount);
			} catch (Exception e) {
				// Set an invalid value
				paymentAmountDouble = -9999;
			}

			// Get Return URL
			if (m_portalSystemReturnURL.length() > 512) {
				facesContext.addMessage(null, new FacesMessage("Invalid returnURL"));
				return null;
			}
			// Get Preferred payment methods (if override the value from local
			// database)
			if (m_prefPaymentMethods == null)
				m_prefPaymentMethods = "";
			// Convert the locale variant to standard java locale code (i.e.
			// Locale.ENGLISH | Locale.TRADITIONAL_CHINESE |
			// Locale.SIMPLIFIED_CHINESE)
			Locale localeCode = LocaleConverter.convertLocale(m_locale);
			FacesContext.getCurrentInstance().getViewRoot().setLocale(localeCode);
			Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

			// Optional : Save the attribute values in http session (used in
			// payment error/fail case)
			///////////////////////////////////////////////////////////////////////////////////////////
			sessionMap.put(WebConstants.FORM_TRAN_ID, m_transactionId);
			sessionMap.put(WebConstants.FORM_APP_ID, m_applicationId);
			sessionMap.put(WebConstants.FORM_BRANCH_CODE, m_branchCode);
			sessionMap.put(WebConstants.FORM_APP_REF_ID, m_applicationRefId);
			sessionMap.put(WebConstants.FORM_PAYMENT_AMOUNT, m_paymentAmount);
			sessionMap.put(WebConstants.FORM_LOCALE, m_locale);
			sessionMap.put(WebConstants.FORM_CURRENCY_CODE, m_currencyCode);
			sessionMap.put(WebConstants.FORM_PORTAL_SYSTEM_RETURN_URL, m_portalSystemReturnURL);
			sessionMap.put(WebConstants.FORM_PREF_PAYMENT_METHODS, m_prefPaymentMethods);
			sessionMap.put(WebConstants.FORM_PAY_OPTION_VALUE, m_payOptionValue);
			sessionMap.put(WebConstants.FORM_PAYMENT_WALLET_TOKEN, m_paymentWalletToken);
			///////////////////////////////////////////////////////////////////////////////////////////

			// Start calling payment API
			IPaymentClient client = new PaymentClient();

			List<String> preferredPaymentMethodsList = new ArrayList<String>();
			if (m_prefPaymentMethods == null || "".equals(m_prefPaymentMethods))
				// Get available payment methods from local database
				preferredPaymentMethodsList = client.getAvailablePaymentMethodList(m_applicationId, m_branchCode,
						m_currencyCode, paymentAmountDouble);
			else {
				// for testing only
				StringTokenizer tokenizer = new StringTokenizer(m_prefPaymentMethods, ",");
				while (tokenizer.hasMoreTokens())
					preferredPaymentMethodsList.add(tokenizer.nextToken().trim());
			}

			PaymentAuthResponse paymentAuthResponse = client.submitPaymentAuthRequest(m_transactionId, //
					m_applicationId, //
					m_branchCode, //
					m_applicationRefId, //
					m_currencyCode, //
					paymentAmountDouble, //
					localeCode, //
					m_payOptionValue, //
					m_paymentWalletToken);

			logDebug("finish to submit payment auth request");

			if (paymentAuthResponse != null) {
				logDebug("payment auth resonse is not null");
				// sessionMap.put(WebConstants.PSDR_STATUS, psdr );
				logDebug("payment status = " + paymentAuthResponse.getPaymentStatus());
				if (IPaymentStatus.APPROVED.equals(paymentAuthResponse.getPaymentStatus())) {
					logDebug("APPROVED!");
					// returnValue= mapping.findForward("success") ;
					PSDR psdr = paymentAuthResponse.getPsdr();
					facesContext.getExternalContext().getRequestMap().put(WebConstants.PSDR_STATUS, psdr);
					logDebug("payment summary html" + psdr.getPaymentSummaryHTML());
					logDebug("foward to success page");
					return "/mobilepayment/sample/ack";
				} else {
					// returnValue= mapping.findForward("fail") ;
					PSDR psdr = paymentAuthResponse.getPsdr();
					facesContext.getExternalContext().getRequestMap().put(WebConstants.PSDR_STATUS, psdr);
					logDebug("NOT APPORVED");
					logDebug("foward to fail page");
					return "/mobilepayment/sample/fail";
				}
			} else {
				logDebug("payment auth resonse is null");

				return "/mobilepayment/sample/error";

			}
			// }
			// End calling payment API

			// facesContext.getExternalContext().redirect(paymentServerRedirectURL);
			// facesContext.responseComplete();

			// return null;
		} catch (PaymentException e) {
			logError("Exception in submitPaymentRequest: ", e);
			facesContext.addMessage(null, new FacesMessage(e.getLocalizedMessage()));
			return null;
		} catch (Exception e) {

			logError("Exception in submitPaymentRequest: ", e);
			facesContext.addMessage(null, new FacesMessage("System error"));
			return null;
		}
	}

	// public method(s) -- END

	// protected constant(s) -- BEGIN
	// protected constant(s) -- END

	// protected method(s) -- BEGIN
	// protected method(s) -- END

	// private method(s) -- BEGIN
	// private method(s) -- END

	// private data member(s) -- BEGIN
	private String m_transactionId;
	private String m_applicationRefId;
	private String m_applicationId;
	private String m_branchCode;
	private String m_currencyCode;
	private String m_paymentAmount;
	private String m_locale;
	private String m_portalSystemReturnURL;
	private String m_prefPaymentMethods;
	private String m_payOptionValue;
	private String m_paymentWalletToken;
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}
