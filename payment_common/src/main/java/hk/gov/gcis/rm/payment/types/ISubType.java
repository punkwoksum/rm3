/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author:
 * Reviewer: 
 * Tester:
 *
 * Creation Date: 2017/04/26 00:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.types;

/**
 * Payment Sub Type constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br>
 * <br>
 */
public enum ISubType {

	VISA("Visa"), //
	MASTERCARD("MasterCard"), //
	APPLE_PAY("ApplePay"), //
	ANDROID_PAY("AndroidPay"), //
	PPS("PPS"), //
	CREDIT_CARD("CreditCard"), //
	FPS("FPS"),
	ALIPAY_QR("AliPay-QR"),
	ALIPAY_WEB2APP("AliPay-Web"),
	ALIPAY_APP2APP("AliPay-App"),
	WECHATPAY_QR("WeChatPay-QR"),
	WECHATPAY_WEB2APP("WeChatPay-Web"),
	WECHATPAY_APP2APP("WeChatPay-App"),
	UNIONPAY_QR("UnionPay-QR"),
	UNIONPAY_WEB2APP("UnionPay-Web"),
	UNIONPAY_APP2APP("UnionPay-App");


	private final String name;

	private ISubType(String s) {
		name = s;
	}

	public boolean equalsName(String otherName) {
		return name.equals(otherName);
	}

	public String toString() {
		return this.name;
	}

	public static ISubType parseString(String value) {
		for (ISubType v : values()){
			if (v.name.equalsIgnoreCase(value))
				return v;
		}
		throw new IllegalArgumentException();
	}
	public String getFriendlyName(){
		return toString();
	}
}
