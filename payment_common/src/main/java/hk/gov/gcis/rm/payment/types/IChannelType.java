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
 * Payment Channel Type constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br>
 * <br>
 */
public enum IChannelType { 
	WEB("Web"), MOBILE_WALLET("MobileWallet");

	private final String name;

	private IChannelType(String s) {
		name = s;
	}

	public boolean equalsName(String otherName) {
		return name.equals(otherName);
	}

	public String toString() {
		return this.name;
	}

	public static IChannelType parseString(String value) {
		for (IChannelType v : values()){
			if (v.name.equalsIgnoreCase(value))
				return v;
		}
		throw new IllegalArgumentException();
	}
	
	public String getFriendlyName(){
		return toString();
	}

}
