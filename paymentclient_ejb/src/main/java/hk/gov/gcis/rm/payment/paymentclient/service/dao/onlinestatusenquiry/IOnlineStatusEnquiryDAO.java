/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinestatusenquiry;

import java.util.List;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.datastructure.PSDR;

/**
 * Interface of online status enquiry data access object.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2017/06/13 09:25:53  marcus
 * <br/>add enquirePaymentStatusHistory
 * <br/>
 * <br/>Revision 1.4  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.3  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:42:13  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public interface IOnlineStatusEnquiryDAO extends IDAO {

  /**
   * Enquire payment status from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return PSDR is returned
   * @throws Exception Occurs when there is database related error.
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID)
    throws Exception;

  /**
   * Enquire payment status history from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return List of PSDR is returned
   * @throws Exception Occurs when there is database related error.
   */
  public List<PSDR> enquirePaymentStatusHistory(String applicationID, String branchCode, String applicationRefID)
    throws Exception;
  
	/**
	 * Enquire payment status from Portal System.
	 * 
	 * @param transactionID transaction ID
	 * @param receiptToken receipt token
	 * @param dataOnly set to true if paymentSummaryXML and paymentSummaryHTML fields are not required
	 * @return PSDR is returned
	 * @throws Excpetion
	 */
	public PSDR enquirePaymentStatus(String transactionID, String receiptToken, boolean dataOnly) throws Exception;

}
