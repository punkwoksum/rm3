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

import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BCMP recon file detail trailer.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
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
public class BCMPDetailTrailer {

	/**
	 *  detail trailer section code
	 */
	public static final String DETAIL_TRAILER = "99"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  record ID field length
	 */
	public static final int RECORD_ID_LENGTH = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  total count field length
	 */
	public static final int TOTAL_COUNT_LENGTH = 8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  detail trailer section length
	 */
	public static final int DETAIL_TRAILER_LENGTH = RECORD_ID_LENGTH + TOTAL_COUNT_LENGTH; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 *  record ID
	 */
	private String recordID;

	/**
	 *  total count
	 */
	private int totalCount;

	/**
	 * Retrieve  detail trailer. 
	 * 
	 * @param line BCMP detail trailer line
	 *
	 * @return BCMP detail trailer object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BCMPDetailTrailer getBCMPDetailTrailer(String line) throws InvalidFileFormatException {

		if (line != null && line.length() != DETAIL_TRAILER_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Merchant trailer should be " + DETAIL_TRAILER_LENGTH + " bytes in length");
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);

				BCMPDetailTrailer mt = new BCMPDetailTrailer();
				mt.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				mt.setTotalCount(parser.parseInt(TOTAL_COUNT_LENGTH));
				return mt;

			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Merchant trailer", pe);
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Merchant trailer", e);
			}
		}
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
	 * Retrieve the total count.
	 * @return Terminal count is returned.
	 */
	public int getTotalCount() {
		return totalCount;
	}

	/**
	 * Set the total count.
	 * @param totalCount Terminal count to set.
	 */
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

}
