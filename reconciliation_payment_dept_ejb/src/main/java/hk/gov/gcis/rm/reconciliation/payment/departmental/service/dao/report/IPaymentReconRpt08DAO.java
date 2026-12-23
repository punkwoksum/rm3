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
package hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.types.ISupportedCardType;
import hk.gov.gcis.rm.payment.types.ILdwSubType;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPayMtd;

import java.util.List;

/**
 * Interface of rpt08 data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * 
 * <br/>Revision 1.6  2022/05/26 08:44:15  alvis
 * <br/>add functions for BCSP lDW
 * 
 * <br/>Revision 1.5  2017/06/26 08:44:15  marcus
 * <br/>specify the list generic type
 * <br/>
 * <br/>Revision 1.4  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.3  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1.2.2  2009/05/26 02:46:03  stanley
 * <br/>fix for handling SCBL - VISA and MasterCard commission calculation seperately
 * <br/>
 * <br/>Revision 1.1.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public interface IPaymentReconRpt08DAO extends IDAO {

	/**
	 * Get refund commission charge scheme based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the commission charge scheme
	 * @return List of commission charge scheme satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PrPayMtd> getRefundCommissionChargeScheme(Criteria criteria) throws Exception;

	/**
	 * Get PR payment method name by card type.
	 *
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment Method Code
	 * @param cardType Card Type
	 * @return List of PR Payment Method name is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<String> getPrPaymentMtdNameByCardType(String fiCode, String paymentMtdCode, ISupportedCardType cardType) throws Exception;

	/**
	 * Calculate the refund commission charge based on the criteria.
	 *
	 * @param criteria Criteria to calculate the commission charge
	 * @param paymentMtdCode Payment method code
	 * @param commChargeScheme Commission charge scheme
	 * @param cardType Card type
	 * @return List of record count, total payment amount and total commission charge satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> calculateRefundCommissionCharge(Criteria criteria, String paymentMtdCode, char commChargeScheme, ISupportedCardType cardType) throws Exception;

	/**
	 * Get refund transaction based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the refund transaction
	 * @param paymentMtdCode Payment method code
	 * @param cardType Card type
	 * @return List of refund transaction satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> getRefundTxn(Criteria criteria, String paymentMtdCode, ISupportedCardType cardType) throws Exception;
	
	/**
	 * Get BCSP LDW refund commission charge scheme based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the commission charge scheme
	 * @return List of commission charge scheme satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> calculateBCSPLDWRefundCommissionCharge(Criteria criteria, String paymentMtdCode,
			char commChargeScheme, ILdwSubType digitalWalletType) throws Exception ;
	
	/**
	 * Get BCSP LDW refund transaction based on the criteria.
	 *
	 * @param criteria Criteria to retrieve the refund transaction
	 * @param paymentMtdCode Payment method code
	 * @param digitalWalletType Digital wallet type
	 * @return The List of refund transaction satisfying the criteria is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<Object[]> getBCSPRefundTxn(Criteria criteria, String paymentMtdCode, ILdwSubType digitalWalletType) throws Exception;
}
