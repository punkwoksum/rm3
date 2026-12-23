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
package hk.gov.gcis.rm.reconciliation.payment.portal.service.dao;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranPK;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDR;
import hk.gov.gcis.rm.reconciliation.payment.portal.jpa.PrPsdrExpLog;

import java.util.List;

/**
 * Interface of psdr exporter data access object.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2014/01/29 11:01:26  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.9  2011/08/29 06:06:17  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.7  2006/10/06 09:09:45  alexis
 * <br/>Add table PR_APP_PROPERTIES, remove  PR_MERCHANT_PROPERTIES in portal
 * <br/>
 * <br/>Revision 1.6  2006/10/05 02:42:52  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.5  2006/07/03 02:32:57  alexis
 * <br/>Bug Fix
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:16:30  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/09 08:03:14  alexis
 * <br/>Revise payment recon source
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

public interface IPSDRExporterDAO extends IDAO
{
	//PSDR Summary Table

	/**
	 * Get PSDR export list by application ID and branch code.
	 *
	 * @param applicationID Application ID
	 * @param branchCode Application branch code
	 * @param exportBatchSize Export batch size
	 * @param defaultMaxRecoveryDay Default recovery day
	 * @return List of PSDR records is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<PSDR>  getPSDRExportList ( String applicationID, String branchCode, int exportBatchSize, int defaultMaxRecoveryDay )  throws Exception ;

	/**
	 * Batch update PSDR export status.
	 *
	 * @param payTranIdKeys List of transaction ID and attempt number
	 * @param exportBatchID Export batch ID
	 * @param exportStatus Export status
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateExportStatusByBatch ( PayTranPK[] payTranIdKeys,
			String exportBatchID, String exportStatus )  throws Exception ;

	//PSDR Export Table

	/**
	 * Create PSDR export log.
	 *
	 * @param exportLog PSDR export log details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void createExportLog (PrPsdrExpLog exportLog)  throws Exception ;

	/**
	 * Update PSDR export log.
	 *
	 * @param exportLog PSDR export log details
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateExportLog (PrPsdrExpLog exportLog)  throws Exception ;

	/**
	 * Update PSDR export log status.
	 *
	 * @param exportBatchID Export batch ID
	 * @param exportStatus  Export status
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateExportLogStatus (String exportBatchID, String exportStatus)  throws Exception ;

	/**
	 * Update PSDR export log status and message group ID.
	 *
	 * @param exportBatchID Export batch ID
	 * @param groupID Message group ID
	 * @param exportStatus  Export status
	 * @throws Exception Occurs when there is database related error.
	 */
	public void updateExportLogStatus (String exportBatchID, String groupID, String exportStatus)  throws Exception ;

	/**
	 * Get PSDR filename by export status.
	 *
	 * @param exportStatus Export status
	 * @return List of PSDR filename with the specified export status is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<String> getPSDRFilenameByExportStatus(String exportStatus)  throws Exception ;

	/**
	 * Get PSDR filename by export status. Only files not earlier than the specified day are processed.
	 *
	 * @param exportStatus Export status
	 * @param processDay Files not earlier than the specified day are processed
	 * @return List of PSDR filename with the specified export status is returned.
	 * @throws Exception Occurs when there is database related error.
	 */
	public List<String>  getPSDRFilenameByExportStatus(String exportStatus, int processDay)  throws Exception ;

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
	 * Retrieve application list which reconciliation active indicator is active .
	 *
	 * @return Application list which reconciliation active indicator is active is returned
	 * @throws Exception  Occurs when there is database related error.
	 */
	public List<Object[]> getReconActiveApplicationList () throws Exception ;



}
