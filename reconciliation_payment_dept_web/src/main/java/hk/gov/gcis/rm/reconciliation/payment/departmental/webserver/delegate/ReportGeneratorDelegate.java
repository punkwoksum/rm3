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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppConstants.GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames.PROPERTY_NAME_REPORT_GENERATOR_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IReportGeneratorSession;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Properties;

import org.w3c.dom.Document;

import javax.naming.InitialContext;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

/**
 * Report generator delegate.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.14  2017/06/26 08:58:21  marcus
 * <br/>specify the list generic type
 * <br/>
 * <br/>Revision 1.13  2014/03/20 09:57:03  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.12  2014/03/13 11:03:38  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.11  2014/03/13 08:10:08  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.10  2014/02/07 09:44:55  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.9  2011/08/29 03:24:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.7.2.1  2007/06/15 11:19:04  stanley
 * <br/>SCB credit card impl.
 * <br/>
 * <br/>Revision 1.7  2006/10/05 02:41:08  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.6  2006/09/05 07:21:29  alexis
 * <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 * <br/>
 * <br/>Revision 1.5  2006/08/30 03:18:06  alexis
 * <br/>add report rptrecon-r06
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:26:11  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/07/06 03:27:49  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:13  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:57:57  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 *
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class ReportGeneratorDelegate {

    private IReportGeneratorSession reportGenerator = null;

    /**
     * Constructor of report generator delegate.
     */
    public ReportGeneratorDelegate() throws Exception {
        init(null);
    }

    /**
     * Constructor of report generator delegate.
     *
     * @param props Runtime properties
     */
    public ReportGeneratorDelegate(Properties props) throws Exception {
        init(props);
    }

    private void init(Properties props) throws Exception {
        InitialContext context = null;
        try {
            Properties properties = new Properties();
            if (props != null) {properties.putAll(props);}
            context = new InitialContext(properties);
            String reportGeneratorJNDIName = properties.getProperty(PROPERTY_NAME_REPORT_GENERATOR_EJB_REMOTE_JNDI_NAME,
                                                                    GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR +
                                                                    GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR +
                                                                    GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME +
                                                                    DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR +
                                                                    "ReportGeneratorSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IReportGeneratorSession");
            reportGenerator = (IReportGeneratorSession) context.lookup(reportGeneratorJNDIName);
        } finally {
            try {
                if (context != null) {context.close();}
            } catch (Exception ignore) {}
        }
    }

    /**
     * Generate payment recon report (rpt01) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt01).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt01Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt01Report(criteria);
    }

    /**
     * Generate payment recon report (rpt02) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt02).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt02Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt02Report(criteria);
    }

    /**
     * Generate payment recon report (rpt03) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt03).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt03Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt03Report(criteria);
    }

    /**
     * Generate payment recon report (rpt04) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt04).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt04Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt04Report(criteria);
    }

    /**
     * Generate payment recon report (rpt05) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt05).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt05Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt05Report(criteria);
    }

    /**
     * Generate payment recon report (rpt06) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt06).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt06Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt06Report(criteria);
    }

    /**
     * Generate payment recon report (rpt07) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt07).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt07Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt07Report(criteria);
    }

    /**
     * Generate payment recon report (rpt08) from Departmental System.
     *
     * @param criteria Criteria for generating payment recon report (rpt08).
     * @return Report details in <code>org.w3c.dom.Document</code> is returned.
     * @throws Exception Occurs when fails to generate payment recon report.
     */
    public Document generatePaymentReconRpt08Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria) throws Exception {
        return reportGenerator.generatePaymentReconRpt08Report(criteria);
    }

    /**
     * Check if the merchant ID exists.
     *
     * @param merchantID     Merchant ID
     * @param paymentMtdCode Payment method code
     * @param fiCode         FI code
     * @return A boolean showing existence of the merchant ID is returned
     * @throws Exception Occurs when fails to check merchant ID.
     */
    public boolean checkMerchantID(String merchantID, String paymentMtdCode, String fiCode) throws Exception {
        return reportGenerator.checkMerchantID(merchantID, paymentMtdCode, fiCode);
    }

    /**
     * Get credit card payment method and financial institution information.
     *
     * @return List of payment method and financial institution is returned.
     * @throws Exception Occurs when fails to get credit card payment method and financial institution.
     */
    public List<PaymentMethodFiInfo> getCreditCardPaymentMethodFiInfo() throws Exception {
        return reportGenerator.getCreditCardPaymentMethodFiInfo();
    }

    /**
     * Get all payment method and financial institution information.
     *
     * @return List of payment method and financial institution is returned.
     * @throws Exception Occurs when fails to get all payment method and financial institution.
     */
    public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo() throws Exception {
        return reportGenerator.getAllPaymentMethodFiInfo();
    }
}
