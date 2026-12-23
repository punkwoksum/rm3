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

import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold PPSB recon file merchant trailer.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7.2.1  2007/06/22 06:27:27  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/19 03:15:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/09 10:35:44  stanley
 * <br/>Sum the record length by all field length
 * <br/>
 * <br/>Revision 1.3  2006/07/11 11:32:58  alexis
 * <br/>Modify javadoc comment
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
public class PPSBMerchantTrailer {
	
	/**
     * PPSB merchant trailer section code
     */
	public static final String MERCHANT_TRAILER                = "MT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * PPSB record ID field length
     */
	public static final int RECORD_ID_LENGTH                    = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB terminal count field length
     */
	public static final int TERMINAL_COUNT_LENGTH      			= 3; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB total approved debit count field length
     */
	public static final int TOTAL_APPROVED_DEBIT_COUNT_LENGTH   = 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB total approved debit count field length
     */
	public static final int TOTAL_APPROVED_DEBIT_AMOUNT_LENGTH  = 11; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB first filler field length
     */
	public static final int FILLER1_LENGTH          			= 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB second filler field length
     */
	public static final int FILLER2_LENGTH          			= 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB third filler field length
     */
	public static final int FILLER3_LENGTH          			= 45; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * PPSB merchant trailer section length
     */
	public static final int MERCHANT_TRAILER_LENGTH = RECORD_ID_LENGTH +  //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		TERMINAL_COUNT_LENGTH + TOTAL_APPROVED_DEBIT_COUNT_LENGTH + TOTAL_APPROVED_DEBIT_AMOUNT_LENGTH +
		FILLER1_LENGTH + FILLER2_LENGTH + FILLER3_LENGTH;
		
	/**
     * PPSB record ID
     */
	private String  recordID;
	
	/**
     * PPSB terminal count
     */
	private int     terminalCount;
	
	/**
     * PPSB total approved debit count
     */
	private int     totalApprovedDebitCount;
	
	/**
     * PPSB total approved debit amount
     */
	private double  totalApprovedAmount;
	
	/**
     * PPSB first filler
     */
	private String  filler1;
	
	/**
     * PPSB second filler
     */
	private String  filler2;
	
	/**
     * PPSB third filler
     */
	private String  filler3;
	
	/**
	 * Retrieve PPSB merchant trailer. 
	 * 
	 * @param line PPSB merchant trailer line
     *
	 * @return PPSB merchant trailer object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static PPSBMerchantTrailer getPPSBMerchantTrailer(String line) 
	throws InvalidFileFormatException {
		
		if (line != null && line.length() != MERCHANT_TRAILER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Merchant trailer should be " + MERCHANT_TRAILER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				PPSBMerchantTrailer mt = new PPSBMerchantTrailer();
				mt.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				mt.setTerminalCount(parser.parseInt(TERMINAL_COUNT_LENGTH));
				mt.setTotalApprovedDebitCount(parser.parseInt(TOTAL_APPROVED_DEBIT_COUNT_LENGTH));
				mt.setTotalApprovedAmount(parser.parseDouble(TOTAL_APPROVED_DEBIT_AMOUNT_LENGTH));
				mt.setFiller1(parser.parseString(FILLER1_LENGTH));
				mt.setFiller2(parser.parseString(FILLER2_LENGTH));
				mt.setFiller3(parser.parseString(FILLER3_LENGTH));
				
				return mt;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Merchant trailer", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Merchant trailer", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
	}
	
	/**
	 * Retrieve the first filler.
	 * @return First filler is returned.
	 */
	public String getFiller1() {
		return filler1;
	}
	
	/**
	 * Set the first filler.
	 * @param filler1 First filler to set.
	 */
	public void setFiller1(String filler1) {
		this.filler1 = filler1;
	}
	
	/**
	 * Retrieve the second filler.
	 * @return Second filler is returned.
	 */
	public String getFiller2() {
		return filler2;
	}
	
	/**
	 * Set the second filler.
	 * @param filler2 Second filler to set.
	 */
	public void setFiller2(String filler2) {
		this.filler2 = filler2;
	}
	
	/**
	 * Retrieve the third filler.
	 * @return Third filler is returned.
	 */
	public String getFiller3() {
		return filler3;
	}
	
	/**
	 * Set the third filler.
	 * @param filler3 Third filler to set.
	 */
	public void setFiller3(String filler3) {
		this.filler3 = filler3;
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
	 * Retrieve the terminal count.
	 * @return Terminal count is returned.
	 */
	public int getTerminalCount() {
		return terminalCount;
	}
	
	/**
	 * Set the terminal count.
	 * @param terminalCount Terminal count to set.
	 */
	public void setTerminalCount(int terminalCount) {
		this.terminalCount = terminalCount;
	}
	
	/**
	 * Retrieve the total approved debit amount.
	 * @return Total approved debit amount is returned.
	 */
	public double getTotalApprovedAmount() {
		return totalApprovedAmount;
	}
	
	/**
	 * Set the total approved debit amount.
	 * @param totalApprovedAmount Total approved debit amount to set.
	 */
	public void setTotalApprovedAmount(double totalApprovedAmount) {
		this.totalApprovedAmount = totalApprovedAmount; //$IGN_Avoid_using_float_or_double$<Working as intended>
	}
	
	/**
	 * Retrieve the total approved debit count.
	 * @return Total approved debit count is returned.
	 */
	public int getTotalApprovedDebitCount() {
		return totalApprovedDebitCount;
	}
	
	/**
	 * Set the total approved debit count.
	 * @param totalApprovedDebitCount Total approved debit count to set.
	 */
	public void setTotalApprovedDebitCount(int totalApprovedDebitCount) {
		this.totalApprovedDebitCount = totalApprovedDebitCount;
	}
	
	
}
