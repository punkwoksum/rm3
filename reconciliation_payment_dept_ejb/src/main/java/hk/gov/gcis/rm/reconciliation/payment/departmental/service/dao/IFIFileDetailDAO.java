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
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao;

import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFiFileDtl;

/**
 * Interface of fi file detail data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 2.1  2022/05/19 08:45:57  alvis ching
 * <br/>Batch create or update BCSP FIDR specific fields
 * <br/>
 * <br/>Revision 2.0  2021/12/07 08:45:57  alvis ching
 * <br/>Batch create or update BCFP FIDR specific fields
 * <br/>
 * <br/>Revision 1.9  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.8  2013/06/19 01:55:46  ericau
 * <br/>remove coding of SCB and ESD
 * <br/>
 * <br/>Revision 1.7  2012/12/28 02:37:48  ericau
 * <br/>enhancement for new FI - BOC
 * <br/>
 * <br/>Revision 1.6  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.4.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.4  2006/09/15 06:12:47  alexis
 * <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
 * <br/>
 * <br/>Revision 1.3  2006/06/08 10:19:34  alexis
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
public interface IFIFileDetailDAO extends IPaymentReconCommonDAO
{
	/**
	 * Create or update fi file details.
	 *
	 * @param fiFileDtl Fi file details
	 * @param isDecryptedFile Flag to indicate whether the file is decrypted or not
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIFileDetail (PrFiFileDtl fiFileDtl, boolean isDecryptedFile) throws Exception ;

	/**
	 * Check if the merchant ID is valid.
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @return A boolean indicating whether the merchant ID is valid is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean isMerchantIDValid( String paymentMethodCode, String fiCode, String merchantID ) throws Exception ;

 	/**
	 * Batch create or update BOCI FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBOCIByBatch (String paymentMethodCode, String fiCode,
			String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails ) throws Exception ;
	
	/**
	 * Batch create or update BCMP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCMPByBatch (String paymentMethodCode, String fiCode,
			String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails ) throws Exception ;
	
	/**
	 * Batch create or update BCFP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCFPByBatch (String paymentMethodCode, String fiCode,
			String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails ) throws Exception ;
	
	/**
	 * Batch create or update BCSP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCSPByBatch (String paymentMethodCode, String fiCode,
			String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails ) throws Exception ;
}
