/* *******************************************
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

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IFIFileDetailDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler.DefaultFiFileHandler;
import hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler.IFiHandler;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;

import java.lang.reflect.Constructor;
import java.util.Properties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.transaction.UserTransaction;

/**
 *  FI recon file importer session bean.<br>
 *  <br>
 *  Operation mode: Batch<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.39  2014/08/29 07:47:41  kai
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.38  2014/08/04 08:01:29  kai
 *  <br/>Code merge with latest reference modules for java ee 1.4.
 *  <br/>
 *  <br/>Revision 1.37  2014/02/27 09:12:25  kai
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.36  2014/02/21 09:45:55  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.35  2014/02/07 08:45:56  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.34  2013/09/06 06:43:59  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.33  2013/06/19 01:49:58  ericau
 *  <br/>remove coding of SCB and ESD
 *  <br/>
 *  <br/>Revision 1.32  2013/01/25 06:27:51  marcus
 *  <br/>SimpleDateFormat is not thread safe
 *  <br/>
 *  <br/>Revision 1.31  2012/12/28 02:37:05  ericau
 *  <br/>enhancement for new FI - BOC
 *  <br/>
 *  <br/>Revision 1.30  2011/08/29 03:18:59  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.28.2.5  2007/09/24 09:19:50  stanley
 *  <br/>bug-fix: commit txn on other FI files (e.g. summary files)
 *  <br/>
 *  <br/>Revision 1.28.2.4  2007/09/13 08:31:23  stanley
 *  <br/>add FI_FILE_IMPORT_FLAG and FI_FILE_DOWNLOAD_FLAG
 *  <br/>
 *  <br/>Revision 1.28.2.3  2007/08/01 08:26:56  stanley
 *  <br/>remove the checking logic of settlement date eariler than fi file threshold date
 *  <br/>such that old settlement file can be re-run
 *  <br/>
 *  <br/>Revision 1.28.2.2  2007/07/18 10:30:12  stanley
 *  <br/>bug-fix: update status logic in pr_recon_log
 *  <br/>
 *  <br/>Revision 1.28.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.28  2007/02/15 10:26:07  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.27  2007/02/15 04:05:23  stanley
 *  <br/>1. remove weblogic.cluster xdoclet tag
 *  <br/>2. align loadfile() logic with payment server
 *  <br/>
 *  <br/>Revision 1.26  2007/01/08 08:53:48  alexis
 *  <br/>Skip file with
 *  <br/>(1) future settlement date
 *  <br/>(2) settlement date eariler than the fi file threshold date
 *  <br/>
 *  <br/>Revision 1.25  2006/12/27 07:29:41  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.24  2006/10/26 07:00:07  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.23  2006/10/12 10:57:21  stanley
 *  <br/>Handle no settlement date and merchant id situation on FI's recon file
 *  <br/>
 *  <br/>Revision 1.22  2006/10/10 10:14:27  alexis
 *  <br/>revise file acknowledgement logic
 *  <br/>
 *  <br/>Revision 1.21  2006/10/09 10:49:10  stanley
 *  <br/>1) add FI File Parser Class logic 2) enhance load and ack logic
 *  <br/>
 *  <br/>Revision 1.20  2006/10/05 02:39:10  alexis
 *  <br/>Use merchant ID rather than application ID and branch code
 *  <br/>
 *  <br/>Revision 1.19  2006/09/15 06:12:47  alexis
 *  <br/>Extract scopes sender app id, sender app type, recipient  app id, recipient  app type from properties file to table PR_MERCHANT_PROPERTIES.
 *  <br/>
 *  <br/>Revision 1.18  2006/08/01 08:18:04  alexis
 *  <br/>support SSL client authentication
 *  <br/>
 *  <br/>Revision 1.17  2006/07/31 04:42:13  alexis
 *  <br/>Add SSL client auth
 *  <br/>
 *  <br/>Revision 1.16  2006/07/25 03:39:35  stanley
 *  <br/>bug-fix: log message format
 *  <br/>
 *  <br/>Revision 1.15  2006/07/19 11:38:40  alexis
 *  <br/>Revise package, use reconciliation util package
 *  <br/>
 *  <br/>Revision 1.14  2006/07/13 11:03:27  stanley
 *  <br/>bug-fix: use FilenameFilter to filter valid fi file only and set filename to case-sensitive
 *  <br/>
 *  <br/>Revision 1.13  2006/07/11 12:18:14  alexis
 *  <br/>Revise javadoc comment
 *  <br/>
 *  <br/>Revision 1.12  2006/07/07 11:42:20  stanley
 *  <br/>add debug message
 *  <br/>
 *  <br/>Revision 1.11  2006/07/05 10:47:50  stanley
 *  <br/>fix: throw exception if any exception found on the entire import process
 *  <br/>
 *  <br/>Revision 1.10  2006/07/05 07:53:02  alexis
 *  <br/>Revise java doc comment
 *  <br/>
 *  <br/>Revision 1.9  2006/07/03 02:32:32  alexis
 *  <br/>Bug Fix
 *  <br/>
 *  <br/>Revision 1.8  2006/06/28 04:14:32  alexis
 *  <br/>Update javadoc comment
 *  <br/>
 *  <br/>Revision 1.7  2006/06/15 10:37:26  edmond
 *  <br/>Rename SCOPES to EGIS
 *  <br/>
 *  <br/>Revision 1.6  2006/06/09 08:00:32  alexis
 *  <br/>Add X509 wss auth type
 *  <br/>
 *  <br/>Revision 1.5  2006/06/09 02:56:39  alexis
 *  <br/>Update fi file importer
 *  <br/>
 *  <br/>Revision 1.4  2006/06/08 12:21:12  alexis
 *  <br/>Revise Payment Recon Source
 *  <br/>
 *  <br/>Revision 1.3  2006/06/08 10:19:31  alexis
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
 */
@Stateless(name="FIReconFileImporterSessionEJB")
@TransactionManagement(TransactionManagementType.BEAN)
@PermitAll
@RunAs("keyservice_readonly")
public class FIReconFileImporterSessionEJB extends EJBBase implements IFIReconFileImporterSession, ILocalFIReconFileImporterSession {

  private Properties runtimeProperties;

  @Inject
  private IFIFileDetailDAO fiFileDetailDao;

  @Inject
  private IPaymentReconDAO paymentReconDao;

  @Resource
  private UserTransaction utx;

  @Resource(name=APP_PROPERTIES_FILENAME)
  private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

  /**
   * Load the necessary properties used in fi recon file import.
   *
   * @throws Exception Occurs when properties cannot be loaded.
   */
  @PostConstruct
  public void pc() {
    try {
      runtimeProperties = getRuntimeProperties();
      fiFileDetailDao.setRuntimeProperties(runtimeProperties);
      paymentReconDao.setRuntimeProperties(runtimeProperties);
    } catch (RuntimeException ex) {
      logError("Runtime exception raised in pc", ex);
      throw ex;
    } catch (Exception ex) {
      logError("General exception raised in pc", ex);
      throw new RuntimeException(ex);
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
  public void importFIReconFile(String paymentMethodCode, String fiCode) throws Exception {

    //DOWNLOADED -> IMPORTED -> ACKED (when scopes is up)
    //DOWNLOADED -> IMPORTED (when scopes is down; no message group id to ack scopes)

    logDebug("==>FiReconFileImporter.importFiReconFile");
    logInfo("BEGIN -- importFIReconFile() : " + paymentMethodCode + "-" + fiCode);

    MerchantFiProperties merchantFiProperties;
    //    try {
    //find merchant fi properties from properties files
    merchantFiProperties = new MerchantFiProperties(runtimeProperties, paymentMethodCode, fiCode);
    String fiHandlerClassName = merchantFiProperties.getFiFileHandler();
    logDebug("fiHandlerClassName=" + fiHandlerClassName);
    IFiHandler handler = null;

    if (fiHandlerClassName != null && fiHandlerClassName.trim().length() > 0) {
      try {
        logDebug("use user defined fi handler:" + fiHandlerClassName);
        //          handler = (IFiHandler) Class.forName(fiHandlerClassName)
        //              .newInstance();
        Class<?>[] parameters = new Class[4];
        parameters[0] = Properties.class;
        parameters[1] = UserTransaction.class;
        parameters[2] = String.class;
        parameters[3] = String.class;

        Constructor<?> c = Class.forName(fiHandlerClassName)
            .getConstructor(parameters);
        Object[] objects = new Object[4];
        objects[0] = runtimeProperties;
        objects[1] = utx;
        objects[2] = merchantFiProperties.getPaymentMethodCode();
        objects[3] = merchantFiProperties.getFiCode();
        handler = (IFiHandler) c.newInstance(objects);
        handler.setFIFileDetailDAO(fiFileDetailDao);
        handler.setPaymentReconDAO(paymentReconDao);
        //          logDebug("create instance success, try to initialzied");

        //          handler.initialzied(runtimeProperties, utx,
        //              merchantFiProperties.getPaymentMethodCode(),
        //              merchantFiProperties.getFiCode());
        //          logDebug("initialize success, try to import fi recon file");

      } catch (Exception e) {
        throw new RuntimeException("can't initialized "
            + fiHandlerClassName
            + ".  Please make sure the name is correct and the class is in the class path or deployed in app server");
      }
      try {
        handler.importFIReconFile();
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
    } else {
      //user default fi handler
      logDebug("use default fi file handler");
      try {
        handler = new DefaultFiFileHandler(runtimeProperties, utx,
            merchantFiProperties.getPaymentMethodCode(),
            merchantFiProperties.getFiCode());
        handler.setFIFileDetailDAO(fiFileDetailDao);
        handler.setPaymentReconDAO(paymentReconDao);
        logDebug("initialize success, try to import fi recon file");
        handler.importFIReconFile();
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
      //        logDebug("create instance success, try to initialzied");
      //        handler.initialzied(runtimeProperties, utx,
      //              merchantFiProperties.getPaymentMethodCode(),
      //            merchantFiProperties.getFiCode());

    }
    //    } catch (Exception e1) {
    //      e1.printStackTrace();
    //    }
    logDebug("<==FiReconFileImporter.importFiReconFile");
  }

  /**
   * Get the filename containing the component specific runtime configurable properties.
   *
   * @return the filename containing the component specific runtime configurable properties.
   */
  @Override
  protected String getAppPropertiesFilename() {
    return m_appPropertiesFilename;
  }
}
