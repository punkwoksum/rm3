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
 * Creation Date: 2022/05/19 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.utils.parser.bcsp;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFile;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcsp.BCSPDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcsp.BCSPDetailHeader;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.bcsp.BCSPDetailTrailer;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ValidationException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.IReconFileParser;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Implementation to parse FPS recon file.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.0  2022/05/19 05:41:08  alvis
 * <br/>initial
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
public class BCSPReconFileParser extends FileParserHelper implements IReconFileParser  {
	
	/** 
	 * Approved transaction status constant.
	 */
	public static final String TX_STATUS_APPROVED = "A";
	
	/** 
	 * Rejected transaction status constant.
	 */
	public static final String TX_STATUS_REJECTED = "R";
	
	/** 
	 * Reversed transaction status constant.
	 */
	public static final String TX_STATUS_REVERSED = "V";

	private String fpsReconFile;
	
	/** 
	 * Constructor of BCFPReconFileParser.
	 * @param fpsReconFile Payment recon file details
	 */
	public BCSPReconFileParser(String fpsReconFile) {
		this.fpsReconFile = fpsReconFile;
	}
	
	/**
	 * Parse BCFP recon file. Also perform simple cross checking of 
	 * major fields (eg. merchant ID, status, amount) and # of header/trailer records.
     *	
     * @return BCFP recon file details are returned.  
     * @throws ValidationException Occurs when fails to validate BCFP recon file content.
     * @throws InvalidFileFormatException Occurs when BCFP recon file format is invalid.
	 */
	public PaymentReconFile parse() throws ValidationException, InvalidFileFormatException {
		
		BufferedReader reader = null;
		int noOfMerchantHeaderRecords   = 0;
		int noOfMerchantTrailerRecords  = 0;
//		int noOfTerminalHeaderRecords   = 0;
//		int noOfTerminalTrailerRecords  = 0;
		
		try {
			reader = new BufferedReader(new FileReader(this.fpsReconFile) );
		
			String reconFileString;
			
			PaymentReconFile reconFile = new PaymentReconFile();
			
			while ( (reconFileString = reader.readLine()) != null ) {
				if (reconFileString.startsWith(BCSPDetailHeader.DETAIL_HEADER)) {
					
					BCSPDetailHeader  dh = BCSPDetailHeader.getBCSPDetailHeader(reconFileString);
					
					//Validate merchant ID
//					if (mh.getMerchantNumber() == null || mh.getMerchantNumber().length() == 0)
//						throw new ValidationException("Merchant Number cannot be null or empty");
//					
//					reconFile.setMerchantID    ( mh.getMerchantNumber() );
					reconFile.setSettlementDate( dh.getPostingDate());
					
					noOfMerchantHeaderRecords++;
								
				} else if (reconFileString.startsWith(BCSPDetail.DETAIL)) {
					
					BCSPDetail dl = BCSPDetail.getBCSPDetail(reconFileString);
					
					
					if (dl.getMerchantID() == null || dl.getMerchantID().length() == 0)
						throw new ValidationException("Merchant ID cannot be null or empty");
			
					reconFile.setMerchantID(dl.getMerchantID());
//					reconFile.setSettlementDate(d1.getTransactionDate());
					
//					//Validate tx status and amount
//					if (d1.getTranStatus() != TX_STATUS_APPROVED.charAt(0) &&
//							d1.getTranStatus() != TX_STATUS_REJECTED.charAt(0) &&
//							d1.getTranStatus() != TX_STATUS_REVERSED.charAt(0) ) {
//						throw new ValidationException("Invalid Tx Status");
//					}
//					
//					//Only return those approved transactions
//					if (d1.getTranStatus() != TX_STATUS_APPROVED.charAt(0)) {
//						continue;
//					}
						
					if (dl.getTranAmount() <= 0) {
						throw new ValidationException("Invalid Tx Amount");
					}
					
					PaymentReconFileDetail reconFileDetail  = new PaymentReconFileDetail();

					reconFileDetail.setFiTraceKey (dl.getTranID());
					reconFileDetail.setFiLinkKey  (dl.getMerchantTranRef());
					reconFileDetail.setTxStatus   (IPaymentStatus.APPROVED);
					reconFileDetail.setTxAmount   (dl.getTranAmount());
					reconFileDetail.setFiTranDt   (dl.getTransactionDate());
					reconFileDetail.setProxyID(dl.getProxyID());
					reconFileDetail.setGovServiceName(dl.getNonBillGovtServiceName());
					reconFileDetail.setLdwOperatorCode(dl.getLdwOperatorCode());
					reconFileDetail.setLdwGatewayMerchantId(dl.getLdwGatewayMerchantID());
					reconFileDetail.setLdwOperatorTranId(dl.getLdwOperatorTranID());
					reconFileDetail.setLdwTransationType(dl.getLdwTranType());

					  
					reconFile.addPaymentReconFileDetail  (reconFileDetail);
										
				} else if (reconFileString.startsWith(BCSPDetailTrailer.DETAIL_TRAILER)) {
					
					BCSPDetailTrailer.getBCSPDetailTrailer(reconFileString);
					
					noOfMerchantTrailerRecords++;					
				}				
			}
			
			if (noOfMerchantHeaderRecords != noOfMerchantTrailerRecords)
				throw new ValidationException("# of merchant header record does not match with trailer record");
			
			return reconFile;
			
		} catch (Exception ex) {
			
			throw new InvalidFileFormatException("BCSP file format is invalid", ex);
			
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (Exception ex) {
					Logger.getLogger(BCSPReconFileParser.class).logError(ex.toString(),ex);
				}
				
			}	
		}
	
	}
	
}
