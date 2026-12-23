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
 * Data structure to hold PPSB recon file terminal header.<br>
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
public class PPSBTerminalHeader {

	/**
     * PPSB terminal header section code
     */
	public static final String TERMINAL_HEADER     = "RH"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		
	/**
     * PPSB record ID field length
     */
	public static final int RECORD_ID_LENGTH       =  2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB value date field length
     */
	public static final int VALUE_DATE_LENGTH      =  8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB POS ID field length
     */
	public static final int POS_ID_LENGTH          =  15; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * PPSB filler field length
     */
	public static final int FILLER_LENGTH          =  54; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
     * PPSB terminal header section length
     */
	public static final int TERMINAL_HEADER_LENGTH = RECORD_ID_LENGTH + VALUE_DATE_LENGTH +  //$IGN_Always_define_constants_in_an_interface$<Working as intended>
		POS_ID_LENGTH + FILLER_LENGTH;
		
	/**
     * PPSB record ID
     */
	private String  recordID;
	
	/**
     * PPSB value date
     */
	private Date    valueDate;
	
	/**
     * PPSB POS ID
     */
	private String  posID;
	
	/**
     * PPSB filler
     */
	private String  filler;
	
	/**
	 * Retrieve PPSB terminal header. 
	 * 
	 * @param line PPSB terminal header line
     *
	 * @return PPSB terminal header object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static PPSBTerminalHeader getPPSBTerminalHeader(String line) 
		throws InvalidFileFormatException {
	
		if (line != null && line.length() != TERMINAL_HEADER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
				"Merchant header should be " + TERMINAL_HEADER_LENGTH + " bytes in length"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);
			
				PPSBTerminalHeader rh = new PPSBTerminalHeader();
				rh.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				rh.setValueDate(parser.parseDate(VALUE_DATE_LENGTH));
				rh.setPosID(parser.parseString(POS_ID_LENGTH));
				rh.setFiller(parser.parseString(FILLER_LENGTH));
			
				return rh;
			
			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Parsing exception in Terminal header", pe); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"General exception in Terminal header", e); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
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
	 * Retrieve the POS ID.
	 * @return POS ID is returned.
	 */
	public String getPosID() {
		return posID;
	}

	/**
	 * Set the POS ID.
	 * @param posID POS ID to set.
	 */
	public void setPosID(String posID) {
		this.posID = posID;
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
	 * @param valueDate Value date to set.
	 */
	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	
}
