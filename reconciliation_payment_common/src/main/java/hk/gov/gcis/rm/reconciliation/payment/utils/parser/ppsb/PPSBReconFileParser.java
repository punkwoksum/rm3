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
package hk.gov.gcis.rm.reconciliation.payment.utils.parser.ppsb;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFile;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb.PPSBDetail;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb.PPSBMerchantHeader;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb.PPSBMerchantTrailer;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb.PPSBTerminalHeader;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.ppsb.PPSBTerminalTrailer;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ValidationException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.IReconFileParser;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Implementation to parse PPSB recon file.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5.2.1  2011/06/23 03:31:16  marcus
 * <br/>security audit comment (1.3.3), Mechanism in Logging Detailed and Error Messages (System.err/ System.out/ PrintStackTrace)
 * <br/>
 * <br/>Revision 1.5  2006/10/09 10:34:43  stanley
 * <br/>user IPaymentStatus.APPROVED directly as TxnStatus
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:58:40  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/07/11 11:33:25  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 05:44:27  alexis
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
public class PPSBReconFileParser extends FileParserHelper implements IReconFileParser  {
	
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

	private String ppsbReconFile;
	
	/** 
	 * Constructor of PPSBReconFileParser.
	 * @param ppsbReconFile Payment recon file details
	 */
	public PPSBReconFileParser(String ppsbReconFile) {
		this.ppsbReconFile = ppsbReconFile;
	}
	
	/**
	 * Parse PPSB recon file. Also perform simple cross checking of 
	 * major fields (eg. merchant ID, status, amount) and # of header/trailer records.
     *	
     * @return PPSB recon file details are returned.  
     * @throws ValidationException Occurs when fails to validate PPSB recon file content.
     * @throws InvalidFileFormatException Occurs when PPSB recon file format is invalid.
	 */
	public PaymentReconFile parse() throws ValidationException, InvalidFileFormatException {
		
		BufferedReader reader = null;
		int noOfMerchantHeaderRecords   = 0;
		int noOfMerchantTrailerRecords  = 0;
		int noOfTerminalHeaderRecords   = 0;
		int noOfTerminalTrailerRecords  = 0;
		
		try {
			reader = new BufferedReader( 
					new FileReader(this.ppsbReconFile) );
		
			String reconFileString;
			
			PaymentReconFile reconFile = new PaymentReconFile();
			
			while ( (reconFileString = reader.readLine()) != null ) {
				if (reconFileString.startsWith(PPSBMerchantHeader.MERCHANT_HEADER)) {
					
					PPSBMerchantHeader mh = PPSBMerchantHeader.getPPSBMerchantHeader(reconFileString);
					
					//Validate merchant ID
					if (mh.getMerchantNumber() == null || mh.getMerchantNumber().length() == 0)
						throw new ValidationException("Merchant Number cannot be null or empty");
					
					reconFile.setMerchantID    ( mh.getMerchantNumber() );
					reconFile.setSettlementDate( mh.getValueDate() );
					
					noOfMerchantHeaderRecords++;
				
				} else if (reconFileString.startsWith(PPSBTerminalHeader.TERMINAL_HEADER)) {
					
//					PPSBTerminalHeader rh = 
					PPSBTerminalHeader.getPPSBTerminalHeader(reconFileString);
										
					noOfTerminalHeaderRecords++;
				
				} else if (reconFileString.startsWith(PPSBDetail.DETAIL)) {
					
					PPSBDetail d1 = PPSBDetail.getPPSBDetail(reconFileString);
					
					//Validate tx status and amount
					if (d1.getTranStatus() != TX_STATUS_APPROVED.charAt(0) &&
							d1.getTranStatus() != TX_STATUS_REJECTED.charAt(0) &&
							d1.getTranStatus() != TX_STATUS_REVERSED.charAt(0) ) {
						throw new ValidationException("Invalid Tx Status");
					}
					
					//Only return those approved transactions
					if (d1.getTranStatus() != TX_STATUS_APPROVED.charAt(0)) {
						continue;
					}
						
					if (d1.getTranAmount() <= 0) {
						throw new ValidationException("Invalid Tx Amount");
					}
					
					PaymentReconFileDetail reconFileDetail  = new PaymentReconFileDetail();

					reconFileDetail.setFiTraceKey (d1.getIsn());
					reconFileDetail.setFiLinkKey  (d1.getBillAccount());
					reconFileDetail.setTxStatus   (IPaymentStatus.APPROVED);
					reconFileDetail.setTxAmount   (d1.getTranAmount());
					reconFileDetail.setFiTranDt   (d1.getTranDt());
					
					reconFile.addPaymentReconFileDetail  (reconFileDetail);
					
				} else if (reconFileString.startsWith(PPSBTerminalTrailer.TERMINAL_TRAILER)) {

//					PPSBTerminalTrailer rt = 
					PPSBTerminalTrailer.getPPSBTerminalTrailer(reconFileString);
					
					noOfTerminalTrailerRecords++;
					
				} else if (reconFileString.startsWith(PPSBMerchantTrailer.MERCHANT_TRAILER)) {
					
//					PPSBMerchantTrailer mt = 
					PPSBMerchantTrailer.getPPSBMerchantTrailer(reconFileString);
					
					noOfMerchantTrailerRecords++;
					
				}
				
			} //end while
			
			if (noOfMerchantHeaderRecords != noOfMerchantTrailerRecords)
				throw new ValidationException("# of merchant header record does not match with trailer record");
			
			if (noOfTerminalHeaderRecords != noOfTerminalTrailerRecords)
				throw new ValidationException("# of terminal header record does not match with trailer record");
			
			return reconFile;
			
		} catch (Exception ex) {
			
			throw new InvalidFileFormatException("PPSB file format is invalid", ex);
			
		} finally {
			if (reader != null) {
				try {
					reader.close();
				} catch (Exception ex) {
					Logger.getLogger(PPSBReconFileParser.class).logError(ex.toString(),ex);
				}
				
			}	
		}
	
	}
	
}
