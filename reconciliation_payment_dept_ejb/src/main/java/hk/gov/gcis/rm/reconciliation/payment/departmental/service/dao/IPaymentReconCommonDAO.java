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

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.datastructure.FiInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodInfo;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrMerchantProperties;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantProperties;

import java.util.Date;
import java.util.List;

/**
 * Interface of payment recon common data access object.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2017/06/26 08:21:53  marcus
 * <br/>for BCMP
 * <br/>
 * <br/>Revision 1.12  2014/08/04 08:01:29  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.11  2014/02/07 08:45:57  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.10  2011/08/29 03:19:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.8.2.1  2007/06/15 11:15:11  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.8  2006/10/06 09:08:38  alexis
 * <br/>Add table PR_APP_PROPERTIES
 * <br/>
 * <br/>Revision 1.7  2006/10/05 02:40:37  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.6  2006/09/15 06:12:47  alexis
 * <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
 * <br/>
 * <br/>Revision 1.5  2006/09/05 07:21:06  alexis
 * <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 * <br/>
 * <br/>Revision 1.4  2006/08/30 03:09:59  alexis
 * <br/>add application ID and branch code checking
 * <br/>
 * <br/>Revision 1.3  2006/08/28 11:14:28  stanley
 * <br/>add PAYMENT_MTD_CODE to PR_FI and PR_FI_CUTOFF table
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:19:34  alexis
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
public interface IPaymentReconCommonDAO extends IDAO {

	/**
	 * Get the payment credit date.
	 *
	 * @param fiCode Fi code
	 * @param settlementDate Fi file settlement date
	 * @return Payment credit date is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getPaymentCreditDate(String fiCode, String paymentMtdCode, Date settlementDate) throws Exception ;

	/**
	 * Get the departmental business date.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application Branch Code
	 * @param txDatetime Transaction datetime
	 * @return Departmental business date is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public Date getDeptBusDate(String applicationID, String branchCode, Date txDatetime) throws Exception;

	/**
	 * Get all financial institutions by Fi Code and payment method code.
	 *
	 * @param fiCode Fi code
	 * @param paymentMtdCode Payment method code
	 * @return List of financial institution detail is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List <FiInfo> getFiByFiCodePaymentMtdCode (String fiCode, String paymentMtdCode) throws Exception;

	
	/**
	 * Get all financial institutions by FI Code and payment method code.
	 *
	 * @param fiCodes FI code list
	 * @param paymentMtdCodeList Payment method code list
	 * @return List of financial institution detail is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List <FiInfo> getFiByFiCodePaymentMtdCode (String[] fiCodes, String... paymentMtdCodeList ) throws Exception;
	
 
	/**
	 * Get all financial institutions.
	 *
	 * @return List of financial institution detail is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List <FiInfo> getAllFi () throws Exception ;

	/**
	 * Get payment method details by financial institution code.
	 *
	 * @param fiCode Financial institution code
	 * @return List of payment method detail is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PaymentMethodInfo> getPaymentMethodByFi (String fiCode) throws Exception ;

	/**
	 * Retrieve application properties by application ID and branch code.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 * @param propKey Property key
	 * @return Properties value is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public String getApplicationProperties (String applicationID,
			String branchCode,
			String propKey ) throws Exception ;


	/**
	 * Retrieve merchant properties by merchant ID.
	 *
	 * @param merchantID Merchant ID
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	 * @param propKey Property key
	 * @return Properties value is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public String getMerchantProperties ( String merchantID,
			String paymentMethodCode,
			String fiCode,
			String propKey ) throws Exception ;

  /**
   * Retrieve merchant properties by merchant ID.
   *
   * @param merchantID Merchant ID
   * @param paymentMethodCode Payment method code
   * @param fiCode Financial institution code
   * @return Properties value is returned
   * @throws Exception  Occurs when there is database related error.
   */
  public MerchantProperties getMerchantProperties ( String merchantID,
      String paymentMethodCode,
      String fiCode ) throws Exception ;

	/**
	 * Retrieve application list which reconciliation active indicator is active .
	 *
	 * @return Application list which reconciliation active indicator is active is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<Object[]> getReconActiveApplicationList () throws Exception ;

	/**
	 * Retrieve merchant list which reconciliation active indicator is active .
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	 * @return Merchant list which reconciliation active indicator is active is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<PrMerchantProperties> getReconActiveMerchantList (String paymentMethodCode, String fiCode) throws Exception ;

	/**
	 * Retrieve application list by merchant ID .
	 *
	 * @param paymentMethodCode Payment method code
	 * @param fiCode Financial institution code
	 * @param merchantID Merchant ID
	 * @return Merchant list which reconciliation active indicator is active is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<Object[]> getApplicationListByMerchantID (String paymentMethodCode, String fiCode, String merchantID) throws Exception ;

}
