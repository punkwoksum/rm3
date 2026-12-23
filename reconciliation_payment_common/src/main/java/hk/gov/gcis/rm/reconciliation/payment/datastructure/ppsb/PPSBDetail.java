/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold PPSB recon file detail.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7.2.1  2007/06/22 06:27:27  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/19 03:15:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/09 10:35:44  stanley
 * <br/>Sum the record length by all field length
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:32:58  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/07/06 08:14:47  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 05:44:20  alexis
 * <br/>Revise Payment Recon Source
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
public class PPSBDetail {

	/**
     * PPSB detail section code
     */
	public static final String DETAIL                   = "D1"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * PPSB record ID field length
     */
	public static final int RECORD_ID_LENGTH            = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB input sequence number field length
     */
	public static final int ISN_LENGTH                  = 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB input day field length
     */
	public static final int INPUT_DAY_LENGTH            = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB input time field length
     */
	public static final int INPUT_TIME_LENGTH           = 4; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB transaction code field length
     */
	public static final int TRAN_CODE_LENGTH            = 4; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB transaction status field length
     */
	public static final int TRAN_STATUS_LENGTH          = 1; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB transaction amount field length
     */
	public static final int TRAN_AMOUNT_LENGTH          = 8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB billing account field length
     */
	public static final int BILL_ACCOUNT_LENGTH         = 25; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB reserved field length
     */
	public static final int RESERVED_LENGTH             = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB input date field length
     */
	public static final int INPUT_DATE_LENGTH           = 8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB bank account number field length
     */
	public static final int BANK_ACCOUNT_NUMBER_LENGTH  = 15; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB filler field length
     */
	public static final int FILLER_LENGTH               = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB detail section length
     */
	public static final int DETAIL_LENGTH  =  RECORD_ID_LENGTH + ISN_LENGTH + INPUT_DAY_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		INPUT_TIME_LENGTH + TRAN_CODE_LENGTH + TRAN_STATUS_LENGTH + TRAN_AMOUNT_LENGTH + BILL_ACCOUNT_LENGTH +
		RESERVED_LENGTH + INPUT_DATE_LENGTH + BANK_ACCOUNT_NUMBER_LENGTH + FILLER_LENGTH;
	
	/**
     * PPSB record ID
     */
	private String  recordID;
	
	/**
     * PPSB input sequence number
     */
	private String  isn;
	
	/**
     * PPSB input day
     */
	private String  inputDay;
	
	/**
     * PPSB input time
     */
	private String  inputTime;
	
	/**
     * PPSB transaction code
     */
	private String  tranCode;
	
	/**
     * PPSB transaction status
     */
	private char    tranStatus;
	
	/**
     * PPSB transaction amount
     */
	private int     tranAmount;
	
	/**
     * PPSB billing account
     */
	private String  billAccount;
	
	/**
     * PPSB reserved field
     */
	private String  reserved;
	
	/**
     * PPSB input date
     */
	private Date    inputDate;
	
	/**
     * PPSB transaction date time
     */
	private Date    tranDt;
	
	/**
     * PPSB bank account number
     */
	private String  bankAccountNumber;
	
	/**
     * PPSB filler
     */
	private String  filler;
	
	/**
	 * Retrieve PPSB detail. 
	 * 
	 * @param line PPSB detail line
     *
	 * @return PPSB detail object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static PPSBDetail getPPSBDetail(String line) 
	throws InvalidFileFormatException {
		
		if (line != null && line.length() != DETAIL_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Detail should be " + DETAIL_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				PPSBDetail d1 = new PPSBDetail();
				d1.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				d1.setIsn(parser.parseString(ISN_LENGTH));
				d1.setInputDay(parser.parseString(INPUT_DAY_LENGTH));
				d1.setInputTime(parser.parseString(INPUT_TIME_LENGTH));
				d1.setTranCode(parser.parseString(TRAN_CODE_LENGTH));
				d1.setTranStatus(parser.parseChar());
				d1.setTranAmount(parser.parseInt(TRAN_AMOUNT_LENGTH));
				d1.setBillAccount(parser.parseString(BILL_ACCOUNT_LENGTH));
				d1.setReserved(parser.parseString(RESERVED_LENGTH));
				
				DateFormat       shortDateTimeFormat = new SimpleDateFormat("yyyyMMdd"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
				DateFormat       longDateTimeFormat  = new SimpleDateFormat("yyyyMMddHHmm"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
				
				Date inputDateLocal      = parser.parseDate(INPUT_DATE_LENGTH);
				String txDateLocal       = shortDateTimeFormat.format(inputDateLocal); //yyyyMMdd
				String txDateTimeLocal   = txDateLocal + d1.getInputTime(); //yyyyMMddHHmm
				
				d1.setInputDate( inputDateLocal );
				d1.setTranDt( longDateTimeFormat.parse(txDateTimeLocal) );
				
				d1.setBankAccountNumber(parser.parseString(BANK_ACCOUNT_NUMBER_LENGTH));
				d1.setFiller(parser.parseString(FILLER_LENGTH));
				
				return d1;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Detail", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Detail", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
	}
	
	/**
	 * Retrieve the bank account number.
	 * @return Bank account number is returned.
	 */
	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	/**
	 * Set the bank account number.
	 * @param bankAccountNumber Bank account number to set.
	 */
	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	/**
	 * Retrieve the billing account.
	 * @return Billing account is returned.
	 */
	public String getBillAccount() {
		return billAccount;
	}

	/**
	 * Set the billing account.
	 * @param billAccount Billing account to set.
	 */
	public void setBillAccount(String billAccount) {
		this.billAccount = billAccount;
	}

	/**
	 * Retrieve the filler.
	 * @return Filler is returned.
	 */
	public String getFiller() {
		return filler;
	}

	/**
	 * Set the filler.
	 * @param filler Filler to set.
	 */
	public void setFiller(String filler) {
		this.filler = filler;
	}

	/**
	 * Retrieve the input day.
	 * @return Input day is returned.
	 */
	public String getInputDay() {
		return inputDay;
	}

	/**
	 * Set the input day.
	 * @param inputDay Input day to set.
	 */
	public void setInputDay(String inputDay) {
		this.inputDay = inputDay;
	}

	/**
	 * Retrieve the input time.
	 * @return Input time is returned.
	 */
	public String getInputTime() {
		return inputTime;
	}

	/**
	 * Set the input time.
	 * @param inputTime Input time to set.
	 */
	public void setInputTime(String inputTime) {
		this.inputTime = inputTime;
	}

	/**
	 * Retrieve the input sequence number.
	 * @return Input sequence number is returned.
	 */
	public String getIsn() {
		return isn;
	}

	/**
	 * Set the input sequence number.
	 * @param isn Input sequence number to set.
	 */
	public void setIsn(String isn) {
		this.isn = isn;
	}

	/**
	 * Retrieve the record ID.
	 * @return Record ID is returned.
	 */
	public String getRecordID() {
		return recordID;
	}

	/**
	 * Set the record ID.
	 * @param recordID Record ID to set.
	 */
	public void setRecordID(String recordID) {
		this.recordID = recordID;
	}

	/**
	 * Retrieve the reserved field.
	 * @return Reserved field is returned.
	 */
	public String getReserved() {
		return reserved;
	}

	/**
	 * Set the reserved field.
	 * @param reserved Reserved field to set.
	 */
	public void setReserved(String reserved) {
		this.reserved = reserved;
	}

	/**
	 * Retrieve the transaction amount.
	 * @return Transaction amount is returned.
	 */
	public int getTranAmount() {
		return tranAmount;
	}

	/**
	 * Set the transaction amount.
	 * @param tranAmount Transaction amount to set.
	 */
	public void setTranAmount(int tranAmount) {
		this.tranAmount = tranAmount;
	}

	/**
	 * Retrieve the transaction code.
	 * @return Transaction code is returned.
	 */
	public String getTranCode() {
		return tranCode;
	}

	/**
	 * Set the transaction code.
	 * @param tranCode Transaction code to set.
	 */
	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	/**
	 * Retrieve the transaction status.
	 * @return Transaction status is returned.
	 */
	public char getTranStatus() {
		return tranStatus;
	}

	/**
	 * Set the transaction status.
	 * @param tranStatus Transaction status to set.
	 */
	public void setTranStatus(char tranStatus) {
		this.tranStatus = tranStatus;
	}

	/**
	 * Retrieve the transaction date time.
	 * @return Transaction date time is returned.
	 */
	public Date getTranDt() {
		return tranDt;
	}

	/**
	 * Set the transaction date time.
	 * @param tranDt Transaction date time to set.
	 */
	public void setTranDt(Date tranDt) {
		this.tranDt = tranDt;
	}

	/**
	 * Retrieve the input date.
	 * @return Input date is returned.
	 */
	public Date getInputDate() {
		return inputDate;
	}

	/**
	 * Set the input date.
	 * @param inputDate Input date to set.
	 */
	public void setInputDate(Date inputDate) {
		this.inputDate = inputDate;
	}

	
}
