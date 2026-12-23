/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li, Gary Tse
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.datastructure;

import java.util.Date;

/**
 * Manual reconciliation exception record.<br/>
 * <br/>
 * Operation mode: Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.8  2006/07/12 03:08:56  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/06 11:40:47  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.6  2006/06/30 04:11:13  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.5  2006/06/27 12:12:55  gary
 * <br/>Update comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/15 07:38:46  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.3  2006/06/13 12:19:33  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/18 04:26:42  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public interface IManualReconExceptionRecord {

	/**
	 * Get transaction id.
	 * @return transaction id.
	 */
	public String getTxnId();

	/**
	 * Set transaction id.
	 * @param txnId transaction id.
	 */
	public void setTxnId(String txnId);

	/**
	 * Get error type.
	 * @return error type.
	 */
	public String getErrorType();

	/**
	 * Set error type.
	 * @param errorType error type.
	 */
	public void setErrorType(String errorType);

	/**
	 * Get batch id.
	 * @return batch id.
	 */
	public String getBatchId();

	/**
	 * Set batch id.
	 * @param batchId batch id.
	 */
	public void setBatchId(String batchId);

	/**
	 * Get application id.
	 * @return appId application id.
	 */
	public String getAppId();

	/**
	 * Set application Id.
	 * @param appId application Id.
	 */
	public void setAppId(String appId);

	/**
	 * Get Site ID.
	 * @return Site ID.
	 */
	public String getSiteId();

	/**
	 * Set site id.
	 * @param siteId site id.
	 */
	public void setSiteId(String siteId);

	/**
	 * Get application reference id.
	 * @return appRefId application reference id.
	 */
	public String getAppRefId();

	/**
	 * Set application reference id.
	 * @param appRefId application reference id.
	 */
	public void setAppRefId(String appRefId);

	/**
	 * Get transaction summary hash value.
	 * @return transaction summary hash value.
	 */
	public String getTxnSumHashValue();

	/**
	 * Set transaction summary hash value.
	 * @param txnSumHashValue transaction summary hash value.
	 */
	public void setTxnSumHashValue(String txnSumHashValue);

	/**
	 * Get transaction hash value.
	 * @return transaction hash value.
	 */
	public String getTxnHashValue();

	/**
	 * Set transaction hash value.
	 * @param txnHashValue transaction hash value.
	 */
	public void setTxnHashValue(String txnHashValue);

	/**
	 * Get end date time.
	 * @return end date time.
	 */
	public Date getEndDt();

	/**
	 * Set end date.
	 * @param endDt end date.
	 */
	public void setEndDt(Date endDt);

	/**
	 * Get manual reconciliation status.
	 * @return manual reconciliation status.
	 */
	public Character getManualReconStatus();

	/**
	 * Set manual reconciliation status.
	 * @param manualReconStatus manual reconciliation status.
	 */
	public void setManualReconStatus(Character manualReconStatus);

	/**
	 * Get manual reconciliation by.
	 * @return manual reconciliation by.
	 */
	public String getManualReconBy();

	/**
	 * Set manual reconciliation by.
	 * @param manualReconBy manual reconciliation by.
	 */
	public void setManualReconBy(String manualReconBy);

	/**
	 * Get manual reconciliation date time.
	 * @return manual reconciliation date time.
	 */
	public Date getManualReconDt();

	/**
	 * Set manual reconciliation date time.
	 * @param manualReconDt manual reconciliation date time.
	 */
	public void setManualReconDt(Date manualReconDt);

	/**
	 * Get remarks.
	 * @return remarks.
	 */
	public String getRemarks();

	/**
	 * Set remarks.
	 * @param remarks remarks.
	 */
	public void setRemarks(String remarks);

}
