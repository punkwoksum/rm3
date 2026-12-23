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
package hk.gov.gcis.rm.reconciliation.payment.departmental.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import jakarta.inject.Inject;
import jakarta.transaction.UserTransaction;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hk.gov.gcis.rm.reconciliation.ReconAgentBase;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPSDRDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IReconProcessStatus;
import hk.gov.gcis.rm.reconciliation.utils.JTAHelper;

/**
 * Payment reconciliation agent which triggers the reconciliation process.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.17  2017/05/08 08:36:49  marcus
 * <br/>For mobile payment, add channel type and sub type in the psdr
 * <br/>
 * <br/>Revision 1.16.2.1  2017/05/05 09:31:51  marcus
 * <br/>add channel type and sub type
 * <br/>
 * <br/>Revision 1.16  2014/09/01 04:25:51  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2014/02/25 08:54:39  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.14  2014/02/24 08:29:52  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.13  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.12  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.10.2.1  2011/06/02 05:24:24  marcus
 * <br/>security audit comment (1.2.4), stack overflow may occur in the integer multiplication
 * <br/>
 * <br/>Revision 1.10  2007/01/08 08:52:24  alexis
 * <br/>change getLastReconRecTxDt by payment mtd code and fi code
 * <br/>
 * <br/>Revision 1.9  2006/07/19 11:39:00  alexis
 * <br/>Revise package, use reconciliation util package
 * <br/>
 * <br/>Revision 1.8  2006/07/13 11:16:44  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.7  2006/07/11 11:31:47  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/06/30 04:25:32  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.5  2006/06/28 04:15:09  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/09 11:31:27  alexis
 * <br/>Bug fix
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:35  alexis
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
public class PaymentReconAgent extends ReconAgentBase <PaymentReconRecordKey,PaymentReconRecord>  {

	private static Log logger = LogFactory.getLog( PaymentReconAgent.class );

	private UserTransaction transactionCtx   = null;
	private Properties properties            = null;
	private String     paymentMtdCode        = null;
	private String     fiCode                = null;

	private int        reconBatchSize        = 50; //default size
	private int        exceptionThresholdDay = 3;  //default exception threshold

	@Inject
	private IPaymentReconDAO paymentReconDAO;

	@Inject
	private IPSDRDAO psdrDAO;
	
	@Inject
	private PaymentReconRecordIterator m_recordIterator;
	
	@Inject
	private PaymentReconResultHandler m_resultHandler;
	
	@Inject
	private PaymentReconRecordFinder m_recordFinder;
	
	/**
	 * Perform initialization of properties, create recon agent, matcher, finder, iterator and handler instances.
	 *
	 * @throws Exception Occurs when fails to initialize properties or create instances.
	 */
	public void init() throws Exception {

		paymentReconDAO.setRuntimeProperties(properties);
		psdrDAO.setRuntimeProperties(properties);

		String reconBatchSizeStr          = properties.getProperty(AppPropertyNames.RECON_BATCH_SIZE_PROPERTY);
		String exceptionThresholdDayStr   = properties.getProperty(AppPropertyNames.EXCEPTION_THRESHOLD_DAY_PROPERTY);

		reconBatchSize                    = Integer.parseInt(reconBatchSizeStr);
		exceptionThresholdDay             = Integer.parseInt(exceptionThresholdDayStr);

		//Recon record iterator (store fi records)
		m_recordIterator.setPaymentMtdCode( paymentMtdCode );
		m_recordIterator.setFiCode( fiCode );
		m_recordIterator.open();
		//Recon record finder  (base on payment method code, fi code, fi link key and merchant id,
		//find the corresponding record in psdr summary)
		//PaymentReconRecordFinder  recordFinder          = new PaymentReconRecordFinder();

		//Recon record matcher (match payment amount and payment status)
		PaymentReconMatcher       recordMatcher         = new PaymentReconMatcher();

		//Recon record handler (write recon result to db)
		m_resultHandler.setPaymentMtdCode( paymentMtdCode );
		m_resultHandler.setFiCode( fiCode );
		m_resultHandler.init( new Object[] { getProperties() } );

		//Reference datetime
		Date cutOffThresholdDatetime = null;
		Date lastReconRecTxDt = getLastReconRecTxDt(paymentMtdCode, fiCode);

		cutOffThresholdDatetime = new Date( lastReconRecTxDt.getTime() - exceptionThresholdDay * 24 * 60 * 60 * 1000L );

		logger.info("Cutoff Threshold Date Time [" + cutOffThresholdDatetime + "]");
		 
		super.init( m_recordIterator, m_recordFinder, recordMatcher, m_resultHandler, cutOffThresholdDatetime, reconBatchSize );
	
	}

	/**
	 * Perform pre-processing logic before the reconciliation.
	 *
	 * @throws Exception Occurs when fails to perform pre-processing.
	 */
	public void preMatching() throws Exception {

	}

	/**
	 * Start matching of FI records with PSDR records.
	 * <p>
	 * <ol>
	 * <li>Retrieve fi records.</li>
	 * <li>For each fi record, find psdr summary based on payment mtd code, fi code, merchant ID and fi link key </li>
	 * <li>Write the recon result (reconciled, mismatched, not in PSDR and exceeds threshold) to database.</li>
	 * </ol>
	 * <p>
	 *
	 * @throws Exception Occurs when fails to perform matching.
	 */
	public void startMatching() throws Exception {

		Collection<PaymentReconRecord> records = recordIterator.getNextRecords( reconBatchSize );

		while (records!=null && records.size()>0) {

			JTAHelper.beginTransaction(getTransactionCtx());

			//List to store payment recon record key
			List<PaymentReconRecordKey> fiRecordkeys = new ArrayList<PaymentReconRecordKey> ( records.size() );

			//Map to store records by fi file ID
			Map<String, Collection<PaymentReconRecord>> fiFileIDRecordPair = new HashMap<String, Collection<PaymentReconRecord> >();

			for (Iterator <PaymentReconRecord> iter = records.iterator(); iter.hasNext(); ) {
				PaymentReconRecord record = iter.next();

				//Populate record keys to fiRecordkeys
				fiRecordkeys.add(record.getKeyValue());

				//Group records by file id, stored in the map fiFileIDRecordPair
				String fiFileID = (String)record.getFieldValue(PaymentReconRecord.KEY_FI_FILE_ID);

				Collection<PaymentReconRecord> fiFileIDRecordList = fiFileIDRecordPair.get(fiFileID);
				if (fiFileIDRecordList == null) {
					fiFileIDRecordList = new ArrayList<PaymentReconRecord>();
				}
				fiFileIDRecordList.add(record);
				fiFileIDRecordPair.put(fiFileID, fiFileIDRecordList);
			}

			//Find psdr summary based on payment mtd code, fi code, merchant id and fi link key
			Map<PaymentReconRecordKey, PaymentReconRecord> keyRecordPairs = recordFinder.getRecordsByKeys(fiRecordkeys);

			//Start matching from fi recon records to psdr summary records
			//Note:Each batch stores records of one fi file only

			for ( Iterator<String> iter = fiFileIDRecordPair.keySet().iterator(); iter.hasNext(); ) {

				String fiFileID = iter.next();

				//Update recon status as RECON_START for this fi file
				updateReconLogStatus(fiFileID, IReconProcessStatus.RECON_START);

				((PaymentReconResultHandler)reconResultHandler).setFiFileID(fiFileID);
				reconResultHandler.open();

				Collection<PaymentReconRecord> aFiFileIDRecordList = fiFileIDRecordPair.get(fiFileID);

				for ( Iterator<PaymentReconRecord> iter2 = aFiFileIDRecordList.iterator(); iter2.hasNext(); ) {
					PaymentReconRecord recordFromFi     = iter2.next();
					PaymentReconRecord recordFromPSDR   = (PaymentReconRecord)keyRecordPairs.get(recordFromFi.getKeyValue());

					//PSDR not found in fi recon records and  tx date < last rec recon date - threshold day
					if (recordFromPSDR == null) {

						Date fiTranDt           = (Date)recordFromFi.getFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT);
						if (cutOffThresholdDatetime != null) {
							if ( fiTranDt.getTime() <= cutOffThresholdDatetime.getTime() ) {
								//Not in PSDR
								reconResultHandler.addNotInSummaryRecord(recordFromFi);
							}
						}

					} else {
						if (reconRecordMatcher.match( recordFromFi, recordFromPSDR )) {

							//reconciled
							recordFromFi.putFieldValue(PaymentReconRecord.KEY_PAYMENT_ID,
									(String)recordFromPSDR.getFieldValue(PaymentReconRecord.KEY_PAYMENT_ID) );

							reconResultHandler.addReconciledRecord(recordFromFi);

						} else {
							//mismatch
							reconResultHandler.addMismatchRecord(recordFromFi, recordFromPSDR);
						}
					}
				} //end for

				//Start to commit this batch (by fi file id)
				reconResultHandler.writeBatch();
				reconResultHandler.close();

				//Update recon status as completed for this fi file (if all records are reconcilied)
				updateReconLogStatus(fiFileID, IReconProcessStatus.COMPLETED);

			} //end for
			
			JTAHelper.commitTransaction(getTransactionCtx());

			//start next batch
			records = recordIterator.getNextRecords(reconBatchSize);

		} //end while

	}

	/**
	 * Handle those overdue PSDR records.
	 * <p>
	 * <ol>
	 * <li>Get those overdue records with PSDR, but no corresponding FI records</li>
	 * <li>Mark them as exception records (not in FI) and write to database</li>
	 * </ol>
	 * <p>
	 *
	 * @throws Exception Occurs when fails to perform matching.
	 */
	public void startOverdueUnreconciledRecordingHandling() throws Exception {

		//Handle those record with PSDR, but no FI found
		((PaymentReconResultHandler)reconResultHandler).setFiFileID(null); //as no fi record
		reconResultHandler.open();
		List<PrPsdr> overdueUnreconciledRecord = getOverdueUnreconciledPSDRRecord();

		for (int i=0; i<overdueUnreconciledRecord.size(); i++) {
			PrPsdr psdr = overdueUnreconciledRecord.get(i);

			PaymentReconRecord reconRecord = new PaymentReconRecord();

			reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE, psdr.getPaymentMtdCode());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_CHANNEL_TYPE,        psdr.getChannelType());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_SUB_TYPE,            psdr.getSubType());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_CODE,             psdr.getFiCode());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY,         psdr.getFiLinkKey());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY,        psdr.getFiTraceKey());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_MERCHANT_ID,         psdr.getMerchantId());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_ID,          psdr.getPaymentId());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_APP_REF_ID,          psdr.getAppRefId());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT,      psdr.getPaymentAmt());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS,      psdr.getPaymentStatus());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_DR_TRAN_DT,          psdr.getDrTranDt());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_CURRENCY_CODE,       psdr.getCurrencyCode());
			reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT,          null);
			reconRecord.putFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE,     null);
			reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_FILE_ID,          null);

			//Not in FI
			reconResultHandler.addNotInDetailsRecord(reconRecord);
		}
		JTAHelper.beginTransaction(getTransactionCtx());
		reconResultHandler.writeBatch();
		JTAHelper.commitTransaction(getTransactionCtx());
		reconResultHandler.close();
	}


	/**
	 * Retrieve the financial institution code.
	 * @return Financial institution code is returned.
	 */
	public String getFiCode() {
		return fiCode;
	}

	/**
	 * Set the financial institution code.
	 * @param fiCode Financial institution code to set.
	 */
	public void setFiCode(String fiCode) {
		this.fiCode = fiCode;
	}

	/**
	 * Retrieve the payment method code.
	 * @return Payment method code is returned.
	 */
	public String getPaymentMtdCode() {
		return paymentMtdCode;
	}

	/**
	 * Set the payment method code.
	 * @param paymentMtdCode Payment method code to set.
	 */
	public void setPaymentMtdCode(String paymentMtdCode) {
		this.paymentMtdCode = paymentMtdCode;
	}

	/**
	 * Retrieve the runtime properties.
	 * @return Runtime properties is returned.
	 */
	public Properties getProperties() {
		return properties;
	}

	/**
	 * Set the runtime properties.
	 * @param properties Runtime properties to set.
	 */
	public void setProperties(Properties properties) {
		this.properties = properties;
	}


	/**
	 * Retrieve the transaction context.
	 * @return Transaction context is returned.
	 */
	public UserTransaction getTransactionCtx() {
		return transactionCtx;
	}

	/**
	 * Set the transaction context.
	 * @param transactionCtx Transaction context to set.
	 */
	public void setTransactionCtx(UserTransaction transactionCtx) {
		this.transactionCtx = transactionCtx;
	}


	private Date getLastReconRecTxDt(String paymentMtdCode, String fiCode) throws Exception {

		Date lastReconRecTxDt = paymentReconDAO.getLastReconRecTxDt(paymentMtdCode, fiCode);

		// truncate to date
		if (lastReconRecTxDt == null) lastReconRecTxDt = new SimpleDateFormat("yyyyMMdd").parse(
				new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()));

		return lastReconRecTxDt;
	}

	private List<PrPsdr> getOverdueUnreconciledPSDRRecord() throws Exception {

		List<PrPsdr> overdueUnreconciledPSDRList = null;

		overdueUnreconciledPSDRList = psdrDAO.getOverdueUnreconciledPSDRRecord( getPaymentMtdCode(), getFiCode(), cutOffThresholdDatetime );

		if (overdueUnreconciledPSDRList == null){
			overdueUnreconciledPSDRList = new ArrayList<PrPsdr>();
		}

		return overdueUnreconciledPSDRList;
	}

	private void updateReconLogStatus(String fiFileID, String reconProcessStatus) throws Exception {

		paymentReconDAO.updateReconLogStatus( fiFileID, reconProcessStatus );
	}



}
