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
 * Data structure to hold BCSP ldw recon file merchant header.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.0  2022/05/15 06:27:27 alvis ching
 * <br/>BCSP detail header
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
public class BCSPDetailHeader {

	/**
     * BCSP header section code
     */
	public static final String DETAIL_HEADER     = "H"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * BCSP record ID field length
     */
	public static final int RECORD_ID_LENGTH     = 1; 
	
	/**
     * BCSP posting date field length
     */
	public static final int POSTING_DATE_LENGTH       =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCSP creation date field length
     */
	public static final int FILE_CREATION_DATE_LENGTH      =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCSP file creation time field length
     */
	public static final int FILE_CREATION_TIME_LENGTH =  6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCSP total bill count field length
     */
	public static final int TOTAL_BILL_CNT_LENGTH          =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * BCSP Total transaction amount field length
     */
	public static final int TOTAL_TRANS_AMT_LENGTH          =  16; 
	
	/**
     * BCSP merchant header section length
     */
	public static final int DETAIL_HEADER_LENGTH = RECORD_ID_LENGTH + POSTING_DATE_LENGTH + FILE_CREATION_DATE_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
			FILE_CREATION_TIME_LENGTH + TOTAL_BILL_CNT_LENGTH +TOTAL_TRANS_AMT_LENGTH;
	
	
	/**
     * BCSP record ID
     */
	private String  recordID;
	
	/**
     * BCSP value date
     */
	
	private Date  postingDate;
	
	private String  fileCreationDay;
	
	private String fileCreationTime;
	
	private Date fileCreationDate;
	/**
     * BCSP total bill count
     */
	private int  totalBillCnt;
	
	/**
     * BCSP total transaction amount
     */
	private double  totalTransAmt;
	
	/**
	 * Retrieve BCSP merchant header. 
	 * 
	 * @param line BCSP merchant header line
     *
	 * @return BCSP merchant header object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BCSPDetailHeader getBCSPDetailHeader(String line) 
		throws InvalidFileFormatException {
		
		if (line != null && line.length() != DETAIL_HEADER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Detail header should be " + DETAIL_HEADER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				BCSPDetailHeader dh = new BCSPDetailHeader();
				dh.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				dh.setPostingDate(parser.parseDate(POSTING_DATE_LENGTH));
				dh.setFileCreationDay(parser.parseString(FILE_CREATION_DATE_LENGTH));
				dh.setFileCreationTime(parser.parseString(FILE_CREATION_TIME_LENGTH));
				dh.setTotalBillCnt(parser.parseInt(TOTAL_BILL_CNT_LENGTH));
				dh.setTotalTransAmt(parser.parseDouble(TOTAL_TRANS_AMT_LENGTH));
				
//				DateFormat       shortDateTimeFormat = new SimpleDateFormat("yyyyMMdd");
				DateFormat       longDateTimeFormat  = new SimpleDateFormat("yyyyMMddHHmmss");
				
				String fileCreateDateStr = dh.getFileCreationDay()+dh.getFileCreationTime();
				if(fileCreateDateStr != null && fileCreateDateStr.length() >0)
				{
					dh.setFileCreationDate(longDateTimeFormat.parse(fileCreateDateStr));
				}
				return dh;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Detail header", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Detail header", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
	}


	public String getRecordID() {
		return recordID;
	}

	public void setRecordID(String recordID) {
		this.recordID = recordID;
	}

	public Date getPostingDate() {
		return postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public String getFileCreationDay() {
		return fileCreationDay;
	}

	public void setFileCreationDay(String fileCreationDay) {
		this.fileCreationDay = fileCreationDay;
	}

	public String getFileCreationTime() {
		return fileCreationTime;
	}

	public void setFileCreationTime(String fileCreationTime) {
		this.fileCreationTime = fileCreationTime;
	}

	public Date getFileCreationDate() {
		return fileCreationDate;
	}

	public void setFileCreationDate(Date fileCreationDate) {
		this.fileCreationDate = fileCreationDate;
	}

	public int getTotalBillCnt() {
		return totalBillCnt;
	}

	public void setTotalBillCnt(int totalBillCnt) {
		this.totalBillCnt = totalBillCnt;
	}

	public double getTotalTransAmt() {
		return totalTransAmt;
	}

	public void setTotalTransAmt(double totalTransAmt) {
		this.totalTransAmt = totalTransAmt;
	}
	
}
