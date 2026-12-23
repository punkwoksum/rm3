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
 * Creation Date: 2007/06/01 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure.boci;

import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BOCI recon file merchant header.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1.2.1  2007/06/15 11:10:20  stanley
 * <br/>BOC credit card impl.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BOCIDetailHeader {

	/**
     * BOCI merchant header section code
     */
	public static final String DETAIL_HEADER     = "00";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BOCI record ID field length
     */
	public static final int RECORD_ID_LENGTH =  2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BOCI FI Code field length
     */
	public static final int FI_CODE_LENGTH =  4; //$IGN_Always_define_constants_in_an_interface$<Working as intended>
	
	/**
     * BOCI settlement date field length
     */
	public static final int SETTLEMENT_DATE_LENGTH =  8; //$IGN_Always_define_constants_in_an_interface$
	
	/**
     * BOCI detail header section length
     */
	public static final int DETAIL_HEADER_LENGTH =  RECORD_ID_LENGTH + FI_CODE_LENGTH + SETTLEMENT_DATE_LENGTH; //$IGN_Always_define_constants_in_an_interface$
	
	/**
     * BOCI record ID
     */
	private String recordID;
	
	/**
     * BOCI Processing date
     */
	private Date settlementDate;
	
	/**
     * BOCI FI Code
     */
	private String bocFiCode;
	
	/**
	 * Retrieve BOCI merchant header. 
	 * 
	 * @param line BOCI merchant header line
     *
	 * @return BOCI merchant header object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BOCIDetailHeader getBOCIDetailHeader(String line) 
		throws InvalidFileFormatException {
		
		if (line != null && line.length() != DETAIL_HEADER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Merchant header should be " + DETAIL_HEADER_LENGTH + " bytes in length");
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);				

				BOCIDetailHeader mh = new BOCIDetailHeader();
				mh.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				mh.setBocFiCode(parser.parseString(FI_CODE_LENGTH));				
				mh.setSettlementDate(parser.parseDate(SETTLEMENT_DATE_LENGTH));
				return mh;				

			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Merchant header", pe);
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Merchant header", e);
			}			
		}
	}
	
	/**
	 * Retrieve the ESD fi code.
	 * @return ESD fi code is returned.
	 */
	public String getBocFiCode() {
		return bocFiCode;
	}

	/**
	 * Set the BOC fi code.
	 * @param bocFiCode ESD fi code to set.
	 */
	public void setBocFiCode(String bocFiCode) {
		this.bocFiCode = bocFiCode;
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
	 * Retrieve the settlement date.
	 * @return Settlement date is returned.
	 */
	public Date getSettlementDate() {
		return settlementDate;
	}

	/**
	 * Set the settlement date.
	 * @param settlementDate  Settlement date to set.
	 */
	public void setSettlementDate(Date settlementDate) {
		this.settlementDate = settlementDate;
	}

	
}
