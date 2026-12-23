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
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames.PROPERTY_NAME_FI_RECON_FILE_IMPORTER_EJB_REMOTE_JNDI_NAME;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames.PROPERTY_NAME_PAYMENT_RECONCILIATOR_EJB_REMOTE_JNDI_NAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IFIReconFileImporterSession;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IPaymentReconciliatorSession;

import java.util.Properties;

import javax.naming.InitialContext;

/**
 * Payment reconciliator batch job delegate.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2014/03/13 11:03:38  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.3  2014/03/12 11:54:30  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.2  2014/02/07 09:44:55  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.1  2014/01/21 05:12:17  marcus
 * <br/>script for jboss7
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
public class PaymentReconciliatorBatchJobDelegate {

  private IPaymentReconciliatorSession paymentReconciliator = null;
  private IFIReconFileImporterSession fiReconFileImporter = null;

  /**
   * Constructor of payment reconciliator schedule job.
   *
   */
  public PaymentReconciliatorBatchJobDelegate() throws Exception
  {
    init( null );
  }

  /**
   * Constructor of payment reconciliator schedule job.
   *
   * @param props Runtime properties
   */
  public PaymentReconciliatorBatchJobDelegate( Properties props ) throws Exception
  {
    init( props );
  }


  private void init( Properties props ) throws Exception
  {
    InitialContext context = null;
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);
      context = new InitialContext(properties);
      String paymentReconciliatorJNDIName = properties.getProperty(PROPERTY_NAME_PAYMENT_RECONCILIATOR_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PaymentReconciliatorSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IPaymentReconciliatorSession");
      paymentReconciliator = (IPaymentReconciliatorSession) context.lookup(paymentReconciliatorJNDIName);
      String fiReconFileImporterJNDIName = properties.getProperty(PROPERTY_NAME_FI_RECON_FILE_IMPORTER_EJB_REMOTE_JNDI_NAME, GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_PAYMENT_RECONCILIATION_DEPARTMENTAL_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "FIReconFileImporterSessionEJB!hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IFIReconFileImporterSession");
      fiReconFileImporter = (IFIReconFileImporterSession) context.lookup(fiReconFileImporterJNDIName);
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  /**
   * Download and import fi recon file to Departmental System.
   * <p>
   * <ol>
     * <li>Read and process the fi recon file(s) left in the working directory.</li>
     * <li>Start to download fi recon file(s) from EGIS message system.</li>
     * <li>Send acknowledgement to EGIS message system to indicate that the file is received.</li>
     * <li>Process this fi recon file and import to Departmental System.</li>
     * </ol>
   * <p>
   *
   * @param paymentMethodCode Payment method code
   * @param fiCode FI code
   * @throws Exception Occurs when fails to download or import fi recon file.
   */
  public void importFIReconFile (String paymentMethodCode, String fiCode) throws Exception {
    fiReconFileImporter.importFIReconFile (paymentMethodCode, fiCode);
  }
  /**
   * Perform payment reconciliation.
   * <p>
   * <ol>
     * <li>Initialize the reconciliation agent.</li>
     * <li>Start the reconciliation agent and perform payment reconciliation.</li>
     * </ol>
   * <p>
   *
   * @param paymentMethodCode Payment method code
   * @param fiCode FI code
   * @throws Exception Occurs when fails to perform payment reconciliation.
   *
   *
   */
  public void performPaymentReconciliation (String paymentMethodCode, String fiCode) throws Exception {
    paymentReconciliator.performPaymentReconciliation(paymentMethodCode, fiCode);
  }

}
