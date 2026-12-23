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
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session.IFIReconFileImporterSession;

import java.util.Properties;

import javax.naming.InitialContext;

/**
 * FI recon file importer delegate.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2014/03/13 11:03:38  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2014/02/07 09:44:55  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.7  2011/08/29 03:24:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2006/07/06 03:27:49  alexis
 * <br/>Add runtime properties parameter in ServiceLocator.getInstance()
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:16:00  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/15 10:37:26  edmond
 * <br/>Rename SCOPES to EGIS
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:14  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:57:57  alexis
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
public class FIReconFileImporterDelegate {

	private IFIReconFileImporterSession fiReconFileImporter = null;

	/**
	 * Constructor of FI recon file importer delegate.
	 *
	 */
	public FIReconFileImporterDelegate() throws Exception
	{
		init( null );
	}

	/**
	 * Constructor of FI recon file importer delegate.
	 *
	 * @param props Runtime properties
	 */
	public FIReconFileImporterDelegate( Properties props ) throws Exception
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


}
