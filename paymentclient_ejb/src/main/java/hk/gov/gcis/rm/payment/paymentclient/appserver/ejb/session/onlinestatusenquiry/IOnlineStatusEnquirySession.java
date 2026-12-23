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
package hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.onlinestatusenquiry;

import java.util.List;

import jakarta.ejb.Remote;

import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.exception.PaymentException;

/**
 * Local business interface to perform online status enquiry business logic.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2017/06/13 09:22:32  marcus
 * <br/>add enquirePaymentStatusHistory
 * <br/>
 * <br/>Revision 1.2  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.5  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.4  2006/06/08 04:17:05  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:42:54  alexis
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
@Remote
public interface IOnlineStatusEnquirySession {

  /**
   * Enquire online payment status from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return PSDR is returned.
   * @throws PaymentException Occurs when Portal System fails to retrieve PSDR from local database.
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID)
    throws PaymentException;
  
  /**
   * Enquire full list of online payment status history from Portal System.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return List of PSDR is returned.
   * @throws PaymentException Occurs when Portal System fails to retrieve PSDR from local database.
   */
  public List<PSDR> enquirePaymentStatusHistory(String applicationID, String branchCode, String applicationRefID)
    throws PaymentException;
  
  
	/**
	 * Enquire online payment status from Portal System. 
	 * 
	 * @param transactionID Transaction ID
	 * @param receiptToken Receipt Token
   	 * @param dataOnly set to true if paymentSummaryXML and paymentSummaryHTML fields are not required
   	 * @return PSDR is returned.
	 * @throws PaymentException Occurs when Portal System fails to retrieve PSDR from local database.
	 * @throws RemoteException Occurs when there are communication-related exceptions invoking online status enquiry session bean. 
	 */  
  public PSDR enquirePaymentStatus(String transactionID, String receiptToken, boolean dataOnly) throws PaymentException ;


}
