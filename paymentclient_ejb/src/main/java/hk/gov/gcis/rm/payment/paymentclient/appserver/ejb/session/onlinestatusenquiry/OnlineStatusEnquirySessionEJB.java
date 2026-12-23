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

import hk.gov.gcis.rm.payment.paymentclient.appserver.ejb.session.PaymentSessionBeanBase;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinestatusenquiry.IOnlineStatusEnquiryDAO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.SessionContext;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import hk.gov.gcis.rm.payment.datastructure.PSDR;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;

/**
 * Local business interface to perform online status enquiry business logic.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2017/06/13 09:22:51  marcus
 * <br/>add enquirePaymentStatusHistory
 * <br/>
 * <br/>Revision 1.9  2014/02/27 08:59:47  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.7  2011/08/18 03:08:30  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.6  2006/12/27 07:26:26  alexis
 * <br/>Enable call by reference by default in weblogic 8.x
 * <br/>
 * <br/>Revision 1.5  2006/10/26 06:54:26  alexis
 * <br/>change JNDI name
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
@Stateless(name="OnlineStatusEnquirySessionEJB")
@PermitAll
@RunAs("keyservice_readonly")
public class OnlineStatusEnquirySessionEJB extends PaymentSessionBeanBase implements ILocalOnlineStatusEnquirySession, IOnlineStatusEnquirySession {

  /**
   * Enquire online payment status from Portal System.
   * <p>
   * <ol>
   * <li>Retrieve payment status from Portal System database</li>
   * </ol>
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return PSDR is returned.
   * @throws PaymentException Occurs when Portal System fails to retrieve PSDR from local database.
   */
  public PSDR enquirePaymentStatus(String applicationID, String branchCode, String applicationRefID)
    throws PaymentException {
    try {

      return m_onlineStatusEnquiryDAO.enquirePaymentStatus(applicationID, branchCode, applicationRefID);

    } catch (Exception ex) {

      m_sessionContext.setRollbackOnly();

      //For other exception, treat it as system exception
      PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
      logError("System Exception", pe);
      throw pe;
    }
  }
  /**
   * Enquire full list of online payment status history from Portal System.
   * <p>
   * <ol>
   * <li>Retrieve payment status from Portal System database</li>
   * </ol>
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param applicationRefID Application reference ID
   * @return PSDR is returned.
   * @throws PaymentException Occurs when Portal System fails to retrieve PSDR from local database.
   */
  public List<PSDR> enquirePaymentStatusHistory(String applicationID, String branchCode, String applicationRefID)
    throws PaymentException {
    try {
      return m_onlineStatusEnquiryDAO.enquirePaymentStatusHistory(applicationID, branchCode, applicationRefID);
    } catch (Exception ex) {
      m_sessionContext.setRollbackOnly();
      //For other exception, treat it as system exception
      PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
      logError("System Exception", pe);
      throw pe;
    }
  }
  
  @PostConstruct
  private void pc() {
    try {
      m_onlineStatusEnquiryDAO.setRuntimeProperties(getRuntimeProperties());
    } catch (RuntimeException e) {
      logError("Runtime exception raised in pc", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised in pc", e);
      throw new RuntimeException(e);
    }
  }

  @Inject
  private IOnlineStatusEnquiryDAO m_onlineStatusEnquiryDAO;

  @Resource
  private SessionContext m_sessionContext;

	/**
	 * Enquire online payment status from Portal System.
	 * <p>
	 * <ol>
	 * <li>Retrieve payment status from Portal System database</li>
	 * </ol>
	 * 
	 * @param transactionID
	 *            transaction ID
	 * @param receiptToken
	 *            receiptToken
   	 * @param dataOnly set to true if paymentSummaryXML and paymentSummaryHTML fields are not required
	 * @return PSDR is returned.
	 * @throws PaymentException
	 *             Occurs when Portal System fails to retrieve PSDR from local
	 *             database.
	 */
	public PSDR enquirePaymentStatus(String transactionID, String receiptToken, boolean dataOnly) throws PaymentException {
		
		try {
			return m_onlineStatusEnquiryDAO.enquirePaymentStatus(transactionID, receiptToken, dataOnly);
		} catch (Exception ex) {
			logDebug("got error:" + ex.toString());
			ex.printStackTrace();
			m_sessionContext.setRollbackOnly();
			// For other exception, treat it as system exception
			PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
			logError("System Exception", pe);
			throw pe;
		}
	}
}

