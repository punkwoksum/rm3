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
package hk.gov.gcis.rm.reconciliation.payment.datastructure.bcmp;

import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BCMP recon file merchant header.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BCMPDetailHeader {

	/**
	 *  merchant header section code
	 */
	public static final String DETAIL_HEADER = "00"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  record ID field length
	 */
	public static final int RECORD_ID_LENGTH = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  FI Code field length
	 */
	public static final int FI_CODE_LENGTH = 4; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  settlement date field length
	 */
	public static final int SETTLEMENT_DATE_LENGTH = 8; //$IGN_Always_define_constants_in_an_interface$

	/**
	 *  detail header section length
	 */
	public static final int DETAIL_HEADER_LENGTH = RECORD_ID_LENGTH + FI_CODE_LENGTH + SETTLEMENT_DATE_LENGTH; //$IGN_Always_define_constants_in_an_interface$

	/**
	 *  record ID
	 */
	private String recordID;

	/**
	 *  Processing date
	 */
	private Date settlementDate;

	/**
	 * bcmp FI Code
	 */
	private String bcmpFiCode;

	/**
	 * Retrieve BCMP merchant header. 
	 * 
	 * @param line  merchant header line
	 *
	 * @return  merchant header object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BCMPDetailHeader getBCMPDetailHeader(String line) throws InvalidFileFormatException {

		if (line != null && line.length() != DETAIL_HEADER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Merchant header should be " + DETAIL_HEADER_LENGTH + " bytes in length");
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);

				BCMPDetailHeader mh = new BCMPDetailHeader();
				mh.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				mh.setBcmpFiCode(parser.parseString(FI_CODE_LENGTH));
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
	public String getBcmpFiCode() {
		return bcmpFiCode;
	}

	/**
	 * Set the BCMP fi code.
	 * @param bcmpFiCode BCMP fi code to set.
	 */
	public void setBcmpFiCode(String bcmpFiCode) {
		this.bcmpFiCode = bcmpFiCode;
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
