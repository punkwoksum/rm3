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
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session;

import java.util.List;

import jakarta.ejb.Local;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;

/**
 *  Local Business interface to generate report.<br>
 *  <br>
 *  Operation mode: Online<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.5  2017/06/26 08:01:57  marcus
 *  <br/>specify the list generic type
 *  <br/>
 *  <br/>Revision 1.4  2014/02/07 08:50:30  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.8  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.6.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.6  2006/10/05 02:39:10  alexis
 *  <br/>Use merchant ID rather than application ID and branch code
 *  <br/>
 *  <br/>Revision 1.5  2006/09/05 07:19:34  alexis
 *  <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 *  <br/>
 *  <br/>Revision 1.4  2006/08/30 03:08:14  alexis
 *  <br/>Add report rptrecon-r06
 *  <br/>
 *  <br/>Revision 1.3  2006/07/11 11:30:12  alexis
 *  <br/>Modify javadoc comment
 *  <br/>
 *  <br/>Revision 1.2  2006/06/08 10:19:30  alexis
 *  <br/>Revise Payment Recon Source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 *
 */
@Local
public interface ILocalReportGeneratorSession {

  /**
   * Generate payment recon report (rpt01) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt01).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   *
   */
  Document generatePaymentReconRpt01Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt02) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt02).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   *
   */
  Document generatePaymentReconRpt02Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt03) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt03).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   *
   */
  Document generatePaymentReconRpt03Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt04) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt04).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   *
   */
  Document generatePaymentReconRpt04Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt05) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt05).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   *
   */
  Document generatePaymentReconRpt05Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt06) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt06).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   */
  Document generatePaymentReconRpt06Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt07) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt07).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   */
  Document generatePaymentReconRpt07Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria criteria) throws Exception;

  /**
   * Generate payment recon report (rpt08) from Departmental System.
   *
   * @param criteria Criteria for generating payment recon report (rpt08).
   * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
   *
   */
  Document generatePaymentReconRpt08Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria) throws Exception;

  /**
   * Check if the merchant ID exists.
   *
   * @param merchantID Merchant ID
   * @param paymentMtdCode Payment method code
   * @param fiCode FI code
   * @return A boolean showing existence of the merchant ID is returned
   * @throws Exception Occurs when fails to check merchant ID.
   *
   */
  boolean checkMerchantID (String merchantID, String paymentMtdCode, String fiCode) throws Exception;

  /**
   * Get credit card payment method and financial institution information.
   *
   * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get credit card payment method and financial institution.
   *
   */
  List<PaymentMethodFiInfo>  getCreditCardPaymentMethodFiInfo () throws Exception;

  /**
   * Get all payment method and financial institution information.
   *
   * @return List of payment method and financial institution is returned.
   * @throws Exception Occurs when fails to get all payment method and financial institution.
   *
   */
  List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo () throws Exception;
}
