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

import hk.gov.gcis.rm.reconciliation.IReconRecordFinder;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecord;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPSDRDAO;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.inject.Inject;

/**
 * Payment reconciliation record finder.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2017/05/08 08:36:49  marcus
 * <br/>For mobile payment, add channel type and sub type in the psdr
 * <br/>
 * <br/>Revision 1.8.2.1  2017/05/05 09:31:51  marcus
 * <br/>add channel type and sub type
 * <br/>
 * <br/>Revision 1.8  2014/02/24 08:29:52  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.7  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.6  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.4.2.2  2007/07/18 10:33:15  stanley
 * <br/>no message
 * <br/>
 * <br/>Revision 1.4.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.4  2006/10/09 10:50:32  stanley
 * <br/>remove the FI status to EGIS status mapping logic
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
public class PaymentReconRecordFinder extends Object implements IReconRecordFinder <PaymentReconRecordKey,PaymentReconRecord> {

	/**
	 * Retrieve PSDR records by the key fields.
	 *
	 * @param  keys Collection of key fields
	 * @return Mapping of PSDR records with their corresponding keys is returned.
	 */
	public Map <PaymentReconRecordKey,PaymentReconRecord> getRecordsByKeys(Collection<PaymentReconRecordKey> keys) {

		Map<PaymentReconRecordKey,PaymentReconRecord> results = new HashMap<PaymentReconRecordKey,PaymentReconRecord>();
		try {
			List<PrPsdr> psdrList = psdrDAO.getPSDRByFiLinkKeys (keys);

			for (int i=0; i<psdrList.size(); i++) {
				PrPsdr psdr = (PrPsdr)psdrList.get(i);
				PaymentReconRecordKey reconRecordKey = new PaymentReconRecordKey(
						psdr.getPaymentMtdCode(),
						psdr.getFiCode(),
						psdr.getMerchantId(),
						psdr.getFiLinkKey()
						);

				PaymentReconRecord reconRecord = new PaymentReconRecord();

				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_METHOD_CODE, psdr.getPaymentMtdCode());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_CHANNEL_TYPE,        psdr.getChannelType());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_SUB_TYPE,            psdr.getSubType());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_CODE,             psdr.getFiCode());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_LINK_KEY,         psdr.getFiLinkKey());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRACE_KEY,        psdr.getFiTraceKey());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_MERCHANT_ID,         psdr.getMerchantId());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_CURRENCY_CODE,       psdr.getCurrencyCode());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_AMOUNT,      psdr.getPaymentAmt());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_STATUS,      psdr.getPaymentStatus());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_DR_TRAN_DT,          psdr.getDrTranDt());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_PAYMENT_ID,          psdr.getPaymentId());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_APP_REF_ID,          psdr.getAppRefId());
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_TRAN_DT,          null);
				reconRecord.putFieldValue(PaymentReconRecord.KEY_SETTLEMENT_DATE,     null);
				reconRecord.putFieldValue(PaymentReconRecord.KEY_FI_FILE_ID,          null);
				results.put(reconRecordKey, reconRecord);
			}
		} catch (Exception ex) {
			throw new RuntimeException("Exception caught at PaymentReconRecordFinder.getRecordsByKeys(): ", ex);
		}
		return results;
	}

	@Inject
	private IPSDRDAO psdrDAO;
}
