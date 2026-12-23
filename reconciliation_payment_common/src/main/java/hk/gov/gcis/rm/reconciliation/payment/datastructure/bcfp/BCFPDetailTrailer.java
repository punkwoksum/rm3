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
 * Creation Date: 2022/02/22 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure.bcfp;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BCFP recon file merchant trailer.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7.2.1  2022/02/22 06:27:27  alvis
 * <br/>Creation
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
public class BCFPDetailTrailer {
	
	/**
     * BCFP merchant trailer section code
     */
	public static final String DETAIL_TRAILER                = "T"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * BCFP record ID field length
     */
	public static final int RECORD_ID_LENGTH                    = 1; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCFP posting date field length
     */
	public static final int POSTING_DATE_LENGTH       =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCFP creation date field length
     */
	public static final int FILE_CREATION_DATE_LENGTH      =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCFP file creation time field length
     */
	public static final int FILE_CREATION_TIME_LENGTH =  6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BCFP total bill count field length
     */
	public static final int TOTAL_BILL_CNT_LENGTH          =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * BCFP Total transaction amount field length
     */
	public static final int TOTAL_TRANS_AMT_LENGTH          =  16; 
	
	
	public static final int DETAIL_TRAILER_LENGTH = RECORD_ID_LENGTH + POSTING_DATE_LENGTH + FILE_CREATION_DATE_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
			FILE_CREATION_TIME_LENGTH + TOTAL_BILL_CNT_LENGTH +TOTAL_TRANS_AMT_LENGTH;
	
	
	/**
     * BCFP record ID
     */
	private String  recordID;
	
	/**
     * BCFP value date
     */
	
	private Date  postingDate;
	
	private String  fileCreationDay;
	
	private String fileCreationTime;
	
	private Date fileCreationDate;
	/**
     * BCFP total bill amount
     */
	private int  totalBillCnt;
	
	/**
     * BCFP total transaction amount
     */
	private double  totalTransAmt;
	/**
	 * Retrieve BCFP merchant trailer. 
	 * 
	 * @param line BCFP merchant trailer line
     *
	 * @return BCFP merchant trailer object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BCFPDetailTrailer getBCFPDetailTrailer(String line) throws InvalidFileFormatException 
	{
		
		if (line != null && line.length() != DETAIL_TRAILER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Detail trailer should be " + DETAIL_TRAILER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
	
				BCFPDetailTrailer dt = new BCFPDetailTrailer();
				dt.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				dt.setPostingDate(parser.parseDate(POSTING_DATE_LENGTH));
				dt.setFileCreationDay(parser.parseString(FILE_CREATION_DATE_LENGTH));
				dt.setFileCreationTime(parser.parseString(FILE_CREATION_TIME_LENGTH));
				dt.setTotalBillCnt(parser.parseInt(TOTAL_BILL_CNT_LENGTH));
				dt.setTotalTransAmt(parser.parseDouble(TOTAL_TRANS_AMT_LENGTH));
				

				DateFormat       longDateTimeFormat  = new SimpleDateFormat("yyyyMMddHHmmss");
				
				String fileCreateDateStr = dt.getFileCreationDay()+dt.getFileCreationTime();
				if(fileCreateDateStr != null && fileCreateDateStr.length() >0)
				{
					dt.setFileCreationDate(longDateTimeFormat.parse(fileCreateDateStr));
				}
				return dt;
				
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Detail trailer", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Detail trailer", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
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
