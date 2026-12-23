/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author: Alvis Ching
 * Reviewer: 
 * Tester:
 *
 * Creation Date: 2022/05/23 00:00:00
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
 * <br/>Revision 1.0  2022/05/23 02:18:51 Alvis
 * <br/> add BCSP LDW subtypes
 * <p>
 * <br>
 * <br>
 */
public enum ILdwSubType {

	ALIPAY("ALI"),
	WECHATPAY("WEP"),
	UNIONPAY("UPI");
	
	private String value;
	 
	ILdwSubType(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }
}


