/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alvis Ching
 * Reviewer: 
 * Tester: 
 *
 * Creation Date: 2022/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure.bcsp;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BCSP LDW recon file detail.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.0  2022/05/15 12:22:22 alvis ching
 * <br/>BOC LDW implementation
 * <br/>
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BCSPDetail {

	/**
     * BCSP detail section code
     */
	public static final String DETAIL    = "S"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * BCSP record ID field length
     */
	public static final int RECORD_ID_LENGTH   = 1; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	

	public static final int MERCHANT_ID_LENGTH    = 9; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	
	public static final int PROXY_ID_LENGTH    = 34; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	
	public static final int TRANSACTION_DATE_LENGTH     = 8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	public static final int TRANSACTION_TIME_LENGTH     = 6;
	
	public static final int NONBILL_GOVT_SERVICE_NAME_LENGTH  = 100; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	public static final int TRANSACTION_AMT_LENGTH            = 14;
	
	public static final int LDW_OPERATOR_CODE_LENGTH            = 3;
	public static final int MERCHANTS_TRANS_REF_LENGTH      = 25;
	public static final int TRANSACTION_ID_LENGTH           = 35;
	public static final int LDW_GATEWAY_MERCHANT_ID_LENGTH    = 32;
	public static final int LDW_OPERATOR_TRANS_ID_LENGTH       = 32;
	
	public static final int FILLER_LENGTH            = 3;
	public static final int LDW_TRANS_TYPE_LENGTH            = 1;
	public static final int RESERVED_FIELD_1_LENGTH            = 47;
	public static final int RESERVED_FIELD_2_LENGTH            = 48;
	public static final int RESERVED_FIELD_3_LENGTH            = 48;
	
	/**
     * BCSP detail section length
     */
	public static final int DETAIL_LENGTH  =  RECORD_ID_LENGTH + MERCHANT_ID_LENGTH + PROXY_ID_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
			TRANSACTION_DATE_LENGTH + TRANSACTION_TIME_LENGTH + NONBILL_GOVT_SERVICE_NAME_LENGTH + TRANSACTION_AMT_LENGTH + LDW_OPERATOR_CODE_LENGTH +
		MERCHANTS_TRANS_REF_LENGTH + TRANSACTION_ID_LENGTH + LDW_GATEWAY_MERCHANT_ID_LENGTH + LDW_OPERATOR_TRANS_ID_LENGTH +
		FILLER_LENGTH + LDW_TRANS_TYPE_LENGTH + RESERVED_FIELD_1_LENGTH + RESERVED_FIELD_2_LENGTH + RESERVED_FIELD_3_LENGTH;
	
	
	private String  recordID;
	
	private String  merchantID;
	
	private String  proxyID;
	
	private String  tranDay;
	
	private String  tranTime;
	
	private Date    transactionDate;
	
	private String  nonBillGovtServiceName;
	
	private int  tranAmount;
	
	private String  ldwOperatorCode;
	
	private String  merchantTranRef;
	
	private String  tranID;
	
	private String  ldwGatewayMerchantID;
	
	private String  ldwOperatorTranID;
	
	private String  filler;
	
	private String  ldwTranType;
	
	private String  reserveField1;
	
	private String  reserveField2;
	
	private String  reserveField3;
	
	/**
	 * Retrieve FPS detail. 
	 * 
	 * @param line FPS detail line
     *
	 * @return FPS detail object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BCSPDetail getBCSPDetail(String line) throws InvalidFileFormatException {
		
		if (line != null && line.length() != DETAIL_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Detail should be " + DETAIL_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				BCSPDetail bcspDl = new BCSPDetail();
				bcspDl.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				bcspDl.setMerchantID(parser.parseString(MERCHANT_ID_LENGTH));
				bcspDl.setProxyID(parser.parseString(PROXY_ID_LENGTH));
				bcspDl.setTranDay(parser.parseString(TRANSACTION_DATE_LENGTH));
				bcspDl.setTranTime(parser.parseString(TRANSACTION_TIME_LENGTH));
				bcspDl.setNonBillGovtServiceName(parser.parseString(NONBILL_GOVT_SERVICE_NAME_LENGTH));
				bcspDl.setTranAmount(parser.parseInt(TRANSACTION_AMT_LENGTH));
				bcspDl.setLdwOperatorCode(parser.parseString(LDW_OPERATOR_CODE_LENGTH));
				bcspDl.setMerchantTranRef(parser.parseString(MERCHANTS_TRANS_REF_LENGTH));
				bcspDl.setTranID(parser.parseString(TRANSACTION_ID_LENGTH));
				bcspDl.setLdwGatewayMerchantID(parser.parseString(LDW_GATEWAY_MERCHANT_ID_LENGTH));
				bcspDl.setLdwOperatorTranID(parser.parseString(LDW_OPERATOR_TRANS_ID_LENGTH));			
				bcspDl.setFiller(parser.parseString(FILLER_LENGTH));
				bcspDl.setLdwTranType(parser.parseString(LDW_TRANS_TYPE_LENGTH));
				bcspDl.setReserveField1(parser.parseString(RESERVED_FIELD_1_LENGTH));
				bcspDl.setReserveField2(parser.parseString(RESERVED_FIELD_2_LENGTH));
				bcspDl.setReserveField3(parser.parseString(RESERVED_FIELD_3_LENGTH));
				
				DateFormat       longDateTimeFormat  = new SimpleDateFormat("yyyyMMddHHmmss");
				
				String tranDateStr = bcspDl.getTranDay() + bcspDl.getTranTime();
				if(tranDateStr != null && tranDateStr.length() >0)
				{
					bcspDl.setTransactionDate(longDateTimeFormat.parse(tranDateStr));
				}
				
				return bcspDl;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Detail", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Detail", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
	}

	public String getRecordID() {
		return recordID;
	}

	public void setRecordID(String recordID) {
		this.recordID = recordID;
	}

	public String getMerchantID() {
		return merchantID;
	}

	public void setMerchantID(String merchantID) {
		this.merchantID = merchantID;
	}

	public String getProxyID() {
		return proxyID;
	}

	public void setProxyID(String proxyID) {
		this.proxyID = proxyID;
	}

	public String getTranDay() {
		return tranDay;
	}

	public void setTranDay(String tranDay) {
		this.tranDay = tranDay;
	}

	public String getTranTime() {
		return tranTime;
	}

	public void setTranTime(String tranTime) {
		this.tranTime = tranTime;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getNonBillGovtServiceName() {
		return nonBillGovtServiceName;
	}

	public void setNonBillGovtServiceName(String nonBillGovtServiceName) {
		this.nonBillGovtServiceName = nonBillGovtServiceName;
	}

	public int getTranAmount() {
		return tranAmount;
	}

	public void setTranAmount(int tranAmount) {
		this.tranAmount = tranAmount;
	}

	public String getLdwOperatorCode() {
		return ldwOperatorCode;
	}

	public void setLdwOperatorCode(String ldwOperatorCode) {
		this.ldwOperatorCode = ldwOperatorCode;
	}

	public String getMerchantTranRef() {
		return merchantTranRef;
	}

	public void setMerchantTranRef(String merchantTranRef) {
		this.merchantTranRef = merchantTranRef;
	}

	public String getTranID() {
		return tranID;
	}

	public void setTranID(String tranID) {
		this.tranID = tranID;
	}

	public String getLdwGatewayMerchantID() {
		return ldwGatewayMerchantID;
	}

	public void setLdwGatewayMerchantID(String ldwGatewayMerchantID) {
		this.ldwGatewayMerchantID = ldwGatewayMerchantID;
	}

	public String getLdwOperatorTranID() {
		return ldwOperatorTranID;
	}

	public void setLdwOperatorTranID(String ldwOperatorTranID) {
		this.ldwOperatorTranID = ldwOperatorTranID;
	}

	public String getFiller() {
		return filler;
	}

	public void setFiller(String filler) {
		this.filler = filler;
	}

	public String getLdwTranType() {
		return ldwTranType;
	}

	public void setLdwTranType(String ldwTranType) {
		this.ldwTranType = ldwTranType;
	}

	public String getReserveField1() {
		return reserveField1;
	}

	public void setReserveField1(String reserveField1) {
		this.reserveField1 = reserveField1;
	}

	public String getReserveField2() {
		return reserveField2;
	}

	public void setReserveField2(String reserveField2) {
		this.reserveField2 = reserveField2;
	}

	public String getReserveField3() {
		return reserveField3;
	}

	public void setReserveField3(String reserveField3) {
		this.reserveField3 = reserveField3;
	}
	
}
