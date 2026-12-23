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
 * Data structure to hold PPSB recon file terminal trailer.<br>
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
public class PPSBTerminalTrailer {
	
	/**
     * PPSB terminal trailer section code
     */
	public static final String TERMINAL_TRAILER                 = "RT"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * PPSB record ID field length
     */
	public static final int RECORD_ID_LENGTH                    = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB start input sequence number field length
     */
	public static final int START_ISN_LENGTH      				= 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB end input sequence number field length
     */
	public static final int END_ISN_LENGTH      				= 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB total approved debit count field length
     */
	public static final int TOTAL_APPROVED_DEBIT_COUNT_LENGTH   = 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB total approved debit amount field length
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
	public static final int FILLER3_LENGTH          			= 36; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * PPSB terminal trailer section length
     */
	public static final int TERMINAL_TRAILER_LENGTH = RECORD_ID_LENGTH + START_ISN_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		END_ISN_LENGTH + TOTAL_APPROVED_DEBIT_COUNT_LENGTH + TOTAL_APPROVED_DEBIT_AMOUNT_LENGTH +
		FILLER1_LENGTH + FILLER2_LENGTH + FILLER3_LENGTH;
		
	/**
     * PPSB record ID
     */
	private String  recordID;
	
	/**
     * PPSB start input sequence number
     */
	private String  startIsn;
	
	/**
     * PPSB end input sequence number
     */
	private String  endIsn;
	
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
	 * Retrieve PPSB terminal trailer. 
	 * 
	 * @param line PPSB terminal trailer line
     *
	 * @return PPSB terminal trailer object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static PPSBTerminalTrailer getPPSBTerminalTrailer(String line) 
	throws InvalidFileFormatException {
		
		if (line != null && line.length() != TERMINAL_TRAILER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Terminal trailer should be " + TERMINAL_TRAILER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				PPSBTerminalTrailer rt = new PPSBTerminalTrailer();
				rt.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				rt.setStartIsn(parser.parseString(START_ISN_LENGTH));
				rt.setEndIsn(parser.parseString(END_ISN_LENGTH));
				rt.setTotalApprovedDebitCount(parser.parseInt(TOTAL_APPROVED_DEBIT_COUNT_LENGTH));
				rt.setTotalApprovedAmount(parser.parseDouble(TOTAL_APPROVED_DEBIT_AMOUNT_LENGTH));
				rt.setFiller1(parser.parseString(FILLER1_LENGTH));
				rt.setFiller2(parser.parseString(FILLER2_LENGTH));
				rt.setFiller3(parser.parseString(FILLER3_LENGTH));
				
				return rt;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Terminal trailer", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Terminal trailer", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
	}
	
	/**
	 * Retrieve the end input sequence number.
	 * @return End input sequence number is returned.
	 */
	public String getEndIsn() {
		return endIsn;
	}
	
	/**
	 * Set the end input sequence number.
	 * @param endIsn End input sequence number to set.
	 */
	public void setEndIsn(String endIsn) {
		this.endIsn = endIsn;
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
	 * Retrieve the start input sequence number.
	 * @return Start input sequence number is returned.
	 */
	public String getStartIsn() {
		return startIsn;
	}
	
	/**
	 * Set the start input sequence number.
	 * @param startIsn Start input sequence number to set.
	 */
	public void setStartIsn(String startIsn) {
		this.startIsn = startIsn;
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
