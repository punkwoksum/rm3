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
package hk.gov.gcis.rm.payment.paymentclient.webserver.cdi.bean.ldwpayment;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

import hk.gov.gcis.rm.payment.paymentclient.webserver.WebConstants;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import javax.imageio.ImageIO;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.payment.datastructure.LDWOrderResponse;
import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;
//import module package(s) -- END
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.types.ICurrencyCodes;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.payment.types.ISubType;
import hk.gov.gcis.rm.payment.utils.LocaleConverter;
//import internal library package(s) -- END
import hk.gov.gcis.rm.payment.utils.QRCodeImageUtils;

/**
 * LDW payment sample bean.<br/>
 */
@RequestScoped
@Named("gcis_rm_paymentclient_ldwpayment_sample")
public class Sample extends EnvPropertiesBase {
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	// public method(s) -- BEGIN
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

		HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext()
				.getRequest();
		String requestURL = request.getRequestURL().toString();
		String contextPath = request.getContextPath();
		
		m_portalSystemReturnURL = requestURL.substring(0, requestURL.indexOf(contextPath) + contextPath.length())
				+ "/ldwpayment/sample/callback.jsf";
		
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
	
	public String getPayOptionValue() {
		return m_payOptionValue;
	}

	public void setPayOptionValue(String payOptionValue) {
		this.m_payOptionValue = payOptionValue;
	}
	
	public String getPortalSystemReturnURL() {
		return m_portalSystemReturnURL;
	}

	public void setPortalSystemReturnURL(String portalSystemReturnURL) {
		m_portalSystemReturnURL = portalSystemReturnURL;
	}

	public String submitLDWOrderRequest() {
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
			//Get callback URL
			if (m_payOptionValue.endsWith(ISubType.UNIONPAY_WEB2APP.getFriendlyName()) && (m_portalSystemReturnURL.length() ==0||m_portalSystemReturnURL.length() > 255)) {
				facesContext.addMessage(null, new FacesMessage("Invalid callbackURL"));
				return null;
			}

			double paymentAmountDouble = 0.0;
			try {
				paymentAmountDouble = Double.parseDouble(m_paymentAmount);
			} catch (Exception e) {
				// Set an invalid value
				paymentAmountDouble = -9999;
			}

			// Convert the locale variant to standard java locale code (i.e. Locale.ENGLISH
			// | Locale.TRADITIONAL_CHINESE | Locale.SIMPLIFIED_CHINESE)
			Locale localeCode = LocaleConverter.convertLocale(m_locale);

			Map<String, Object> sessionMap = facesContext.getExternalContext().getSessionMap();

			// Optional : Save the attribute values in http session (used in payment
			// error/fail case)
			///////////////////////////////////////////////////////////////////////////////////////////
			sessionMap.put(WebConstants.FORM_TRAN_ID, m_transactionId);
			sessionMap.put(WebConstants.FORM_APP_ID, m_applicationId);
			sessionMap.put(WebConstants.FORM_BRANCH_CODE, m_branchCode);
			sessionMap.put(WebConstants.FORM_APP_REF_ID, m_applicationRefId);
			sessionMap.put(WebConstants.FORM_PAYMENT_AMOUNT, m_paymentAmount);
			sessionMap.put(WebConstants.FORM_LOCALE, m_locale);
			sessionMap.put(WebConstants.FORM_PAY_OPTION_VALUE, m_payOptionValue);
			sessionMap.put(WebConstants.FORM_CURRENCY_CODE, m_currencyCode);
			sessionMap.put(WebConstants.FORM_PORTAL_SYSTEM_RETURN_URL, m_portalSystemReturnURL);
			///////////////////////////////////////////////////////////////////////////////////////////

			// Start calling payment API
			IPaymentClient client = new PaymentClient();
			LDWOrderResponse ldwOrderResponse;
			if (m_payOptionValue.endsWith(ISubType.WECHATPAY_WEB2APP.getFriendlyName())) {
				String userIP;
				HttpServletRequest request = (HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest();
				userIP = request.getHeader("X-FORWARDED-FOR");
	            if (userIP == null || "".equals(userIP)) {
	            	userIP = request.getRemoteAddr();
	            }
				ldwOrderResponse = client.submitLDWOrderRequest(m_transactionId, m_applicationId,
						m_branchCode, m_applicationRefId, m_currencyCode, paymentAmountDouble, localeCode, m_payOptionValue, userIP);
			} else if (m_payOptionValue.endsWith(ISubType.UNIONPAY_WEB2APP.getFriendlyName())) {
				ldwOrderResponse = client.submitLDWOrderRequest(m_transactionId, m_applicationId,
						m_branchCode, m_applicationRefId, m_currencyCode, paymentAmountDouble, localeCode, m_payOptionValue, m_portalSystemReturnURL);
			} else {
				ldwOrderResponse = client.submitLDWOrderRequest(m_transactionId, m_applicationId,
						m_branchCode, m_applicationRefId, m_currencyCode, paymentAmountDouble, localeCode, m_payOptionValue);
			}

			logDebug("finished to submit ldw orderrequest");

			if (ldwOrderResponse != null) {
				logDebug("ldw order response is not null");
				logDebug("payment status = " + ldwOrderResponse.getPaymentStatus());
				if (IPaymentStatus.IN_PROGRESS.equals(ldwOrderResponse.getPaymentStatus())) {
					logDebug("Payment status is \"In Progress\" as expected.");
					String ldwPaymentData = ldwOrderResponse.getLDWPaymentData();
					
					if (m_payOptionValue.endsWith(ISubType.ALIPAY_QR.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.UNIONPAY_QR.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.WECHATPAY_QR.getFriendlyName())) {
						BufferedImage ldwQRCodeAsufferedImage = QRCodeImageUtils.generateQRCodeAsBufferedImage(ldwPaymentData,
								300, 300);
						ByteArrayOutputStream out = new ByteArrayOutputStream();
						ImageIO.write(ldwQRCodeAsufferedImage, "PNG", out);
						byte[] bytes = out.toByteArray();

						String base64bytes = new String(BASE64Coder.encode(bytes));
						String imageSrc = "data:image/png;base64," + base64bytes;
						facesContext.getExternalContext().getRequestMap().put(WebConstants.LDW_QR_CODE, imageSrc);
						facesContext.getExternalContext().getRequestMap().put(WebConstants.LDW_QR_CODE_URL, ldwPaymentData);
						logDebug("qr code image src = " + imageSrc);
					} else if (m_payOptionValue.endsWith(ISubType.ALIPAY_WEB2APP.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.UNIONPAY_WEB2APP.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.WECHATPAY_WEB2APP.getFriendlyName())) {
						facesContext.getExternalContext().getRequestMap().put(WebConstants.LDW_PAYMENT_URL, ldwPaymentData);
					} else if (m_payOptionValue.endsWith(ISubType.ALIPAY_APP2APP.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.UNIONPAY_APP2APP.getFriendlyName())
							|| m_payOptionValue.endsWith(ISubType.WECHATPAY_APP2APP.getFriendlyName())) {
						facesContext.getExternalContext().getRequestMap().put(WebConstants.LDW_PAYLOAD, ldwPaymentData);
					}
					
					facesContext.getExternalContext().getRequestMap().put(WebConstants.FORM_APP_REF_ID, m_applicationRefId);
					facesContext.getExternalContext().getRequestMap().put(WebConstants.FORM_APP_ID, m_applicationId);
					facesContext.getExternalContext().getRequestMap().put(WebConstants.FORM_BRANCH_CODE, m_branchCode);
					facesContext.getExternalContext().getRequestMap().put(WebConstants.FORM_PAYMENT_ID, ldwOrderResponse.getPaymentId());
					Date ldwerchantTimeoutDateTime = ldwOrderResponse.getLDWMerchantTimeoutDateTime();
					facesContext.getExternalContext().getRequestMap().put(WebConstants.LDW_MERCHANT_TIMEOUT, ldwerchantTimeoutDateTime!=null?new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(ldwerchantTimeoutDateTime):"");
					
					logDebug("foward to success page");
					return "/ldwpayment/sample/ack";
				} else {
					PSDR psdr = ldwOrderResponse.getPsdr();
					facesContext.getExternalContext().getRequestMap().put(WebConstants.PSDR_STATUS, psdr);
					logDebug("Payment status is NOT \"In Progress\"!");
					logDebug("foward to fail page");
					return "/ldwpayment/sample/fail";
				}
			} else {
				logDebug("ldw order response is null");

				return "/ldwpayment/sample/error";

			}
		} catch (Exception e) {
			logError("Exception in submitLDWOrderRequest: ", e);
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
	private String m_payOptionValue;
	private String m_portalSystemReturnURL;
	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END
}
