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
 * Supported Card Type constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br>
 * <br>
 */
public enum ISupportedCardType { 
	

	VISA("Visa", new String[] { "4" }), //
	MASTERCARD("MasterCard", new String[] { "2", "5" }), //
	JCB("JCB", new String[] { "3" }),//
	UNIONPAY("UnionPay", new String[] { "6" });

	private final String name;
	private final String[] cardPrefix;

	private ISupportedCardType(String name, String[] cardPrefix) {
		this.name = name;
		this.cardPrefix = cardPrefix;
	}

	public boolean equalsName(String otherName) {
		return name.equals(otherName);
	}

	public String toString() {
		return this.name;
	}

	public static ISupportedCardType parseString(String value) {
		for (ISupportedCardType v : values()){
			if (v.name.equalsIgnoreCase(value))
				return v;
		}
		throw new IllegalArgumentException();
	}
	public String getFriendlyName(){
		return toString();
	}
	public String[] getCardPrefix(){
		return this.cardPrefix;
	}
}
