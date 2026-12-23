/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.jpa;

//import Java standard package(s) -- BEGIN

import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconFileDetail;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFiFileDtl;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFidrBcfp;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFidrBcmp;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFidrBcsp;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrFidrBoci;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IFIFileDetailDAO;
import jakarta.persistence.TypedQuery;
import org.apache.commons.lang3.StringUtils;
//import module package(s) -- END

/**
 * Implementation of fi file detail data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * 
 *
 * * Revision 1.6  2022/05/19 04:25:51  alvis ching
 * *** empty log message ***
 *
 * * Revision 1.5  2022/01/26 04:25:51  alvis ching
 * *** empty log message ***
 *
 * Revision 1.5  2014/09/01 04:25:51  lawman
 * *** empty log message ***
 *
 * Revision 1.4  2014/02/26 10:22:41  kai
 * *** empty log message ***
 *
 * Revision 1.3  2014/02/25 08:54:22  lawman
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/12 08:43:48  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/02/07 08:45:57  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerFIFileDetailDAO extends EntityManagerPaymentReconCommonDAO implements IFIFileDetailDAO
{
	//public constant(s) -- BEGIN
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	public EntityManagerFIFileDetailDAO()
	{
		super();
	}

	/**
	 * Create or update fi file details.
	 *
	 * @param fiFileDtl Fi file details
	 * @param isDecryptedFile Flag to indicate whether the file is decrypted or not
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIFileDetail(PrFiFileDtl fiFileDtl, boolean isDecryptedFile) throws Exception {
		try
		{
			TypedQuery<PrFiFileDtl> query = m_entityManager.createQuery(SELECT_FI_FILE_DETAIL_BY_FI_FILE_ID_JPQL, PrFiFileDtl.class);
      query.setParameter(SELECT_JPQL_PARAMETER_FI_FILE_ID, fiFileDtl.getFiFileId());

			List<PrFiFileDtl> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0) {
				PrFiFileDtl fiFileDtlLocal = result.get(0);
				if (isDecryptedFile) {
					fiFileDtlLocal.setFiFile(fiFileDtl.getFiFile());
					fiFileDtlLocal.setFileName(fiFileDtl.getFileName());
					fiFileDtlLocal.setMessageGroupId(fiFileDtl.getMessageGroupId());
				} else {
					fiFileDtlLocal.setOrigFiFile(fiFileDtl.getOrigFiFile());
					fiFileDtlLocal.setOrigFileName(fiFileDtl.getOrigFileName());
					fiFileDtlLocal.setOrigMessageGroupId(fiFileDtl.getOrigMessageGroupId());
				}

				m_entityManager.flush();
				m_entityManager.detach(fiFileDtlLocal);
			} else {
				m_entityManager.persist(fiFileDtl);
				m_entityManager.flush();
				m_entityManager.detach(fiFileDtl);
			}
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateFIFileDetail", e1);
			throw e1;
		}
	}

	/**
	 * Check if the merchant ID is valid.
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 *
	 * @return A boolean indicating whether the merchant ID is valid is returned.
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public boolean isMerchantIDValid(String paymentMethodCode, String fiCode, String merchantID) throws Exception {
		boolean isValid = false;
		try
		{
			String sql = SELECT_MERCAHNT_ID_JPQL;

			if (!StringUtils.isEmpty(paymentMethodCode)) sql += "	AND merchant.paymentMtdCode = :paymentMtdCode";
			if (!StringUtils.isEmpty(fiCode)) sql += " AND merchant.fiCode = :fiCode";

			TypedQuery<Integer> query = m_entityManager.createQuery(sql, Integer.class);
			query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);

			if (!StringUtils.isEmpty(paymentMethodCode)) query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
			if (!StringUtils.isEmpty(fiCode)) query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);

			List<Integer> result = query.setMaxResults(1).getResultList();

			if (result != null && result.size() > 0)
				isValid = true;
			else
				isValid = false;
		} catch (RuntimeException e1) {
			logError("Runtime exception raised in isMerchantIDValid", e1);
			throw e1;
		}

		return isValid;
	}

	/**
	 * Batch create or update BOCI FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBOCIByBatch(String paymentMethodCode, String fiCode, String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails) throws Exception {
		try {
			if (merchantID != null && paymentReconFileDetails != null && !paymentReconFileDetails.isEmpty()) {
				logInfo("createOrUpdateFIDRBOCIByBatch paymentMethodCode [" + paymentMethodCode + "] fiCode [" + fiCode + "] merchantID [" + merchantID + "] paymentReconFileDetails count [" + paymentReconFileDetails.size() + "]");

				for (int i = 0; i < paymentReconFileDetails.size(); i++) {
					PaymentReconFileDetail paymentReconFileDetail = paymentReconFileDetails.get(i);

					TypedQuery<PrFidrBoci> query = m_entityManager.createQuery(SELECT_FIDR_BOCI_BY_MERCHANT_ID_JPQL, PrFidrBoci.class);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
					query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, paymentReconFileDetail.getFiLinkKey());

					List<PrFidrBoci> result = query.setMaxResults(1).getResultList();

					if (result != null && result.size() > 0) {
						PrFidrBoci prFidrBociLocal = result.get(0);
						prFidrBociLocal.setCardCat(paymentReconFileDetail.getCardCategory());
						prFidrBociLocal.setBin(paymentReconFileDetail.getBin());
						prFidrBociLocal.setEci(paymentReconFileDetail.getEci());

						m_entityManager.flush();
						m_entityManager.detach(prFidrBociLocal);
					} else {
						PrFidrBoci prFidrBociLocal = new PrFidrBoci();
						prFidrBociLocal.setPaymentMtdCode(paymentMethodCode);
						prFidrBociLocal.setFiCode(fiCode);
						prFidrBociLocal.setMerchantId(merchantID);
						prFidrBociLocal.setFiLinkKey(paymentReconFileDetail.getFiLinkKey());
						prFidrBociLocal.setCardCat(paymentReconFileDetail.getCardCategory());
						prFidrBociLocal.setBin(paymentReconFileDetail.getBin());
						prFidrBociLocal.setEci(paymentReconFileDetail.getEci());

						m_entityManager.persist(prFidrBociLocal);
						m_entityManager.flush();
						m_entityManager.detach(prFidrBociLocal);
					}
				} //end for
			}
		}
		catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateFIDRBOCIByBatch", e1);
			throw e1;
		}
	}
	
	
	/**
	 * Batch create or update BCMP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCMPByBatch(String paymentMethodCode, String fiCode, String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails) throws Exception {
		try {
			if (merchantID != null && paymentReconFileDetails != null && !paymentReconFileDetails.isEmpty()) {
				logInfo("createOrUpdateFIDRBCMPByBatch paymentMethodCode [" + paymentMethodCode + "] fiCode [" + fiCode + "] merchantID [" + merchantID + "] paymentReconFileDetails count [" + paymentReconFileDetails.size() + "]");

				for (int i = 0; i < paymentReconFileDetails.size(); i++) {
					PaymentReconFileDetail paymentReconFileDetail = paymentReconFileDetails.get(i);

					TypedQuery<PrFidrBcmp> query = m_entityManager.createQuery(SELECT_FIDR_BCMP_BY_MERCHANT_ID_JPQL, PrFidrBcmp.class);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
					query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, paymentReconFileDetail.getFiLinkKey());

					List<PrFidrBcmp> result = query.setMaxResults(1).getResultList();

					if (result != null && result.size() > 0) {
						PrFidrBcmp prFidrBcmpLocal = result.get(0);
						prFidrBcmpLocal.setCardCat(paymentReconFileDetail.getCardCategory());
						prFidrBcmpLocal.setBin(paymentReconFileDetail.getBin());
						prFidrBcmpLocal.setEci(paymentReconFileDetail.getEci());

						m_entityManager.flush();
						m_entityManager.detach(prFidrBcmpLocal);
					} else {
						PrFidrBcmp prFidrBcmpLocal = new PrFidrBcmp();
						prFidrBcmpLocal.setPaymentMtdCode(paymentMethodCode);
						prFidrBcmpLocal.setFiCode(fiCode);
						prFidrBcmpLocal.setMerchantId(merchantID);
						prFidrBcmpLocal.setFiLinkKey(paymentReconFileDetail.getFiLinkKey());
						prFidrBcmpLocal.setCardCat(paymentReconFileDetail.getCardCategory());
						prFidrBcmpLocal.setBin(paymentReconFileDetail.getBin());
						prFidrBcmpLocal.setEci(paymentReconFileDetail.getEci());

						m_entityManager.persist(prFidrBcmpLocal);
						m_entityManager.flush();
						m_entityManager.detach(prFidrBcmpLocal);
					}
				} //end for
			}
		}
		catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateFIDRBCMPByBatch", e1);
			throw e1;
		}
	}
	
	
	
	/**
	 * Batch create or update BCFP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCFPByBatch(String paymentMethodCode, String fiCode, String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails) throws Exception {
		try {
			if (merchantID != null && paymentReconFileDetails != null && !paymentReconFileDetails.isEmpty()) {
				logInfo("createOrUpdateFIDRBCFPByBatch paymentMethodCode [" + paymentMethodCode + "] fiCode [" + fiCode + "] merchantID [" + merchantID + "] paymentReconFileDetails count [" + paymentReconFileDetails.size() + "]");

				for (int i = 0; i < paymentReconFileDetails.size(); i++) {
					PaymentReconFileDetail paymentReconFileDetail = paymentReconFileDetails.get(i);

					TypedQuery<PrFidrBcfp> query = m_entityManager.createQuery(SELECT_FIDR_BCFP_BY_MERCHANT_ID_JPQL, PrFidrBcfp.class);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
					query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, paymentReconFileDetail.getFiLinkKey());

					List<PrFidrBcfp> result = query.setMaxResults(1).getResultList();

					if (result != null && result.size() > 0) {
						PrFidrBcfp prFidrBcfpLocal = result.get(0);
						prFidrBcfpLocal.setProxyId(paymentReconFileDetail.getProxyID());
						prFidrBcfpLocal.setGovService(paymentReconFileDetail.getGovServiceName());
						prFidrBcfpLocal.setFpsPartCode(paymentReconFileDetail.getFpsPartCode());
						
						m_entityManager.flush();
						m_entityManager.detach(prFidrBcfpLocal);
					} else {
						PrFidrBcfp prFidrBcfpLocal = new PrFidrBcfp();
						prFidrBcfpLocal.setPaymentMtdCode(paymentMethodCode);
						prFidrBcfpLocal.setFiCode(fiCode);
						prFidrBcfpLocal.setMerchantId(merchantID);
						prFidrBcfpLocal.setFiLinkKey(paymentReconFileDetail.getFiLinkKey());
						prFidrBcfpLocal.setProxyId(paymentReconFileDetail.getProxyID());
						prFidrBcfpLocal.setGovService(paymentReconFileDetail.getGovServiceName());
						prFidrBcfpLocal.setFpsPartCode(paymentReconFileDetail.getFpsPartCode());

						m_entityManager.persist(prFidrBcfpLocal);
						m_entityManager.flush();
						m_entityManager.detach(prFidrBcfpLocal);
					}
				} //end for
			}
		}
		catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateFIDRBCFPByBatch", e1);
			throw e1;
		}
	}
	
	
	/**
	 * Batch create or update BCSP FIDR specific fields
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Fi code
	 * @param merchantID Merchant ID
	 * @param paymentReconFileDetails Payment recon file details
	 *
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createOrUpdateFIDRBCSPByBatch(String paymentMethodCode, String fiCode, String merchantID, List<PaymentReconFileDetail> paymentReconFileDetails) throws Exception {
		try {
			if (merchantID != null && paymentReconFileDetails != null && !paymentReconFileDetails.isEmpty()) {
				logInfo("createOrUpdateFIDRBCSPByBatch paymentMethodCode [" + paymentMethodCode + "] fiCode [" + fiCode + "] merchantID [" + merchantID + "] paymentReconFileDetails count [" + paymentReconFileDetails.size() + "]");

				for (int i = 0; i < paymentReconFileDetails.size(); i++) {
					PaymentReconFileDetail paymentReconFileDetail = paymentReconFileDetails.get(i);

					TypedQuery<PrFidrBcsp> query = m_entityManager.createQuery(SELECT_FIDR_BCSP_BY_MERCHANT_ID_JPQL, PrFidrBcsp.class);
					query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, paymentMethodCode);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, fiCode);
					query.setParameter(SELECT_JPQL_PARAMETER_MERCHANT_ID, merchantID);
					query.setParameter(SELECT_JPQL_PARAMETER_FI_LINK_KEY, paymentReconFileDetail.getFiLinkKey());

					List<PrFidrBcsp> result = query.setMaxResults(1).getResultList();

					if (result != null && result.size() > 0) {
						PrFidrBcsp prFidrBcspLocal = result.get(0);
						prFidrBcspLocal.setProxyId(paymentReconFileDetail.getProxyID());
						prFidrBcspLocal.setGovService(paymentReconFileDetail.getGovServiceName());
						prFidrBcspLocal.setLdwOperatorCode(paymentReconFileDetail.getLdwOperatorCode());
						
						prFidrBcspLocal.setLdwGatewayMerchantId(paymentReconFileDetail.getLdwGatewayMerchantId());
						prFidrBcspLocal.setLdwOperatorTransId(paymentReconFileDetail.getLdwOperatorTranId());
						prFidrBcspLocal.setLdwTransationType(paymentReconFileDetail.getLdwTransationType());
						
						m_entityManager.flush();
						m_entityManager.detach(prFidrBcspLocal);
					} else {
						PrFidrBcsp prFidrBcspLocal = new PrFidrBcsp();
						prFidrBcspLocal.setPaymentMtdCode(paymentMethodCode);
						prFidrBcspLocal.setFiCode(fiCode);
						prFidrBcspLocal.setMerchantId(merchantID);
						prFidrBcspLocal.setFiLinkKey(paymentReconFileDetail.getFiLinkKey());
						prFidrBcspLocal.setProxyId(paymentReconFileDetail.getProxyID());
						prFidrBcspLocal.setGovService(paymentReconFileDetail.getGovServiceName());
						prFidrBcspLocal.setLdwOperatorCode(paymentReconFileDetail.getLdwOperatorCode());

						prFidrBcspLocal.setLdwGatewayMerchantId(paymentReconFileDetail.getLdwGatewayMerchantId());
						prFidrBcspLocal.setLdwOperatorTransId(paymentReconFileDetail.getLdwOperatorTranId());
						prFidrBcspLocal.setLdwTransationType(paymentReconFileDetail.getLdwTransationType());
						
						m_entityManager.persist(prFidrBcspLocal);
						m_entityManager.flush();
						m_entityManager.detach(prFidrBcspLocal);
					}
				} //end for
			}
		}
		catch (RuntimeException e1) {
			logError("Runtime exception raised in createOrUpdateFIDRBCFPByBatch", e1);
			throw e1;
		}
	}
	
	//public method(s) -- END

	//protected constant(s) -- BEGIN
	//protected constant(s) -- END

	//protected data member(s) -- BEGIN
	//protected data member(s) -- END

	//protected method(s) -- BEGIN
	//protected method(s) -- END

	//private method(s) -- BEGIN
	//private method(s) -- END

	//private data member(s) -- BEGIN
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	private final static String SELECT_FI_FILE_DETAIL_BY_FI_FILE_ID_JPQL = "SELECT fiFileDtl FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFiFileDtl fiFileDtl WHERE fiFileDtl.fiFileId = :fiFileId";

	private final static String SELECT_MERCAHNT_ID_JPQL = "SELECT 1 FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrMerchant merchant WHERE merchant.merchantId = :merchantId";

	private final static String SELECT_FIDR_BOCI_BY_MERCHANT_ID_JPQL = "SELECT fidrBoci FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBoci fidrBoci WHERE fidrBoci.paymentMtdCode = :paymentMtdCode AND fidrBoci.fiCode = :fiCode AND fidrBoci.merchantId = :merchantId AND fidrBoci.fiLinkKey = :fiLinkKey";
	private final static String SELECT_FIDR_BCMP_BY_MERCHANT_ID_JPQL = "SELECT fidrBcmp FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcmp fidrBcmp WHERE fidrBcmp.paymentMtdCode = :paymentMtdCode AND fidrBcmp.fiCode = :fiCode AND fidrBcmp.merchantId = :merchantId AND fidrBcmp.fiLinkKey = :fiLinkKey";

	private final static String SELECT_FIDR_BCFP_BY_MERCHANT_ID_JPQL = "SELECT fidrBcfp FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcfp fidrBcfp WHERE fidrBcfp.paymentMtdCode = :paymentMtdCode AND fidrBcfp.fiCode = :fiCode AND fidrBcfp.merchantId = :merchantId AND fidrBcfp.fiLinkKey = :fiLinkKey";
	
	private final static String SELECT_FIDR_BCSP_BY_MERCHANT_ID_JPQL = "SELECT fidrBcsp FROM hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrFidrBcsp fidrBcsp WHERE fidrBcsp.paymentMtdCode = :paymentMtdCode AND fidrBcsp.fiCode = :fiCode AND fidrBcsp.merchantId = :merchantId AND fidrBcsp.fiLinkKey = :fiLinkKey";
	
	
	private final static String SELECT_JPQL_PARAMETER_FI_FILE_ID                = "fiFileId";
	private final static String SELECT_JPQL_PARAMETER_MERCHANT_ID               = "merchantId";
	private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
	private final static String SELECT_JPQL_PARAMETER_FI_CODE          = "fiCode";
	private final static String SELECT_JPQL_PARAMETER_FI_LINK_KEY         = "fiLinkKey";
	//private constant(s) -- END
}
