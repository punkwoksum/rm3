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

import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold PPSB recon file merchant header.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6.2.1  2007/06/22 06:27:27  alexis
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
public class PPSBMerchantHeader {

	/**
     * PPSB merchant header section code
     */
	public static final String MERCHANT_HEADER     = "MH"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * PPSB record ID field length
     */
	public static final int RECORD_ID_LENGTH       =  2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB value date field length
     */
	public static final int VALUE_DATE_LENGTH      =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB merchant number field length
     */
	public static final int MERCHANT_NUMBER_LENGTH =  9; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB filler field length
     */
	public static final int FILLER_LENGTH          =  60; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * PPSB merchant header section length
     */
	public static final int MERCHANT_HEADER_LENGTH = RECORD_ID_LENGTH + VALUE_DATE_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		MERCHANT_NUMBER_LENGTH + FILLER_LENGTH;
		
	/**
     * PPSB record ID
     */
	private String  recordID;
	
	/**
     * PPSB value date
     */
	private Date  valueDate;
	
	/**
     * PPSB merchant number
     */
	private String  merchantNumber;
	
	/**
     * PPSB filler
     */
	private String  filler;
	
	/**
	 * Retrieve PPSB merchant header. 
	 * 
	 * @param line PPSB merchant header line
     *
	 * @return PPSB merchant header object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static PPSBMerchantHeader getPPSBMerchantHeader(String line) 
		throws InvalidFileFormatException {
		
		if (line != null && line.length() != MERCHANT_HEADER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Merchant header should be " + MERCHANT_HEADER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
				
				PPSBMerchantHeader mh = new PPSBMerchantHeader();
				mh.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				mh.setValueDate(parser.parseDate(VALUE_DATE_LENGTH));
				mh.setMerchantNumber(parser.parseString(MERCHANT_NUMBER_LENGTH));
				mh.setFiller(parser.parseString(FILLER_LENGTH));
				
				return mh;
				
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Merchant header", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Merchant header", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			}
			
		}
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
	 * Retrieve the merchant number.
	 * @return Merchant number is returned.
	 */
	public String getMerchantNumber() {
		return merchantNumber;
	}

	/**
	 * Set the merchant number.
	 * @param merchantNumber Merchant number to set.
	 */
	public void setMerchantNumber(String merchantNumber) {
		this.merchantNumber = merchantNumber;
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
	 * Retrieve the value date.
	 * @return Value date is returned.
	 */
	public Date getValueDate() {
		return valueDate;
	}

	/**
	 * Set the value date.
	 * @param valueDate  Value date to set.
	 */
	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	
}
