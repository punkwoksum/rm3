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
package hk.gov.gcis.rm.reconciliation.payment.utils.parser.bcmp;

import java.io.BufferedReader;
import java.io.FileReader;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFile;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcmp.BCMPDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcmp.BCMPDetailHeader;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcmp.BCMPDetailTrailer;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ValidationException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.IReconFileParser;

/**
 * Implementation to parse BCMP recon file.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BCMPReconFileParser extends FileParserHelper implements IReconFileParser {

	private String bcmpReconFile;

	/** 
	 * Constructor of BCMPReconFileParser.
	 * @param bcmpReconFile Payment recon file details
	 */
	public BCMPReconFileParser(String bcmpReconFile) {
		this.bcmpReconFile = bcmpReconFile;
	}

	/**
	 * Parse BCMP recon file. Also perform simple cross checking of 
	 * major fields (eg. merchant ID, status, amount) and # of header/trailer records.
	 *	
	 * @return BCMP recon file details are returned.  
	 * @throws ValidationException Occurs when fails to validate BCMP recon file content.
	 * @throws InvalidFileFormatException Occurs when BCMP recon file format is invalid.
	 */
	public PaymentReconFile parse() throws ValidationException, InvalidFileFormatException {

		BufferedReader reader = null;
		//		String posID = "";

		int noOfHeaderRecords = 0;
		int noOfTrailerRecords = 0;
		int noOfDetailRecords = 0;
		int totalCount = 0;

		try {
			reader = new BufferedReader(new FileReader(this.bcmpReconFile));

			String reconFileString;

			PaymentReconFile reconFile = new PaymentReconFile();

			while ((reconFileString = reader.readLine()) != null) {
				if (reconFileString.startsWith(BCMPDetailHeader.DETAIL_HEADER)) {

					BCMPDetailHeader mh = BCMPDetailHeader.getBCMPDetailHeader(reconFileString);

					reconFile.setSettlementDate(mh.getSettlementDate());

					noOfHeaderRecords++;

				} else if (reconFileString.startsWith(BCMPDetail.DETAIL)) {

					BCMPDetail d1 = BCMPDetail.getBCMPDetail(reconFileString);

					if (reconFile.getMerchantID() == null) {
						//Validate merchant ID = Organization + Merchant Number
						if (d1.getOrganization() == null || d1.getOrganization().length() == 0)
							throw new ValidationException("Organization cannot be null or empty");

						if (d1.getMerchantID() == null || d1.getMerchantID().length() == 0)
							throw new ValidationException("Merchant Number cannot be null or empty");

						reconFile.setMerchantID(d1.getOrganization() + d1.getMerchantID());
					}

					if (d1.getTranAmount() <= 0) {
						throw new ValidationException("Invalid Tx Amount");
					}

					PaymentReconFileDetail reconFileDetail = new PaymentReconFileDetail();

					reconFileDetail.setFiTraceKey(d1.getApprovalCode());
					reconFileDetail.setFiLinkKey(d1.getXID());
					reconFileDetail.setTxStatus(IPaymentStatus.APPROVED);
					reconFileDetail.setTxAmount(d1.getTranAmount());
					// No FI tran date in recon file, use settlement date instead
					reconFileDetail.setFiTranDt(d1.getSettlementDate());
					reconFileDetail.setCardCategory(d1.getCardCategory());
					reconFileDetail.setBin(d1.getAccountNumPrefix());
					reconFileDetail.setEci(d1.getECI());
					reconFile.addPaymentReconFileDetail(reconFileDetail);

					noOfDetailRecords++;

				} else if (reconFileString.startsWith(BCMPDetailTrailer.DETAIL_TRAILER)) {

					BCMPDetailTrailer mh = BCMPDetailTrailer.getBCMPDetailTrailer(reconFileString);
					totalCount = mh.getTotalCount();
					noOfTrailerRecords++;

				}

			} //end while

			if (noOfHeaderRecords != noOfTrailerRecords)
				throw new ValidationException("# of merchant header record does not match with trailer record");

			if (totalCount != noOfDetailRecords)
				throw new ValidationException(
						"# of detail records does not match with total count specified in trailer record");

			return reconFile;

		} catch (Exception ex) {

			throw new InvalidFileFormatException("BCMP file format is invalid", ex);

		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (Exception ex) {
					Logger.getLogger(BCMPReconFileParser.class).logError(ex.toString(), ex);
				}

			}
		}

	}

}
