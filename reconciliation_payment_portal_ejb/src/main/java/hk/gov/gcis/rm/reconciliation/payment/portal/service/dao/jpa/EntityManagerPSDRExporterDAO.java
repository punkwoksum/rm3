/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.portal.service.dao.jpa;

import static jakarta.persistence.TemporalType.TIMESTAMP;

//import Java standard package(s) -- BEGIN
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.payment.paymentclient.jpa.merchant.Merchant;
import hk.gov.gcis.rm.payment.paymentclient.jpa.merchant.MerchantPK;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtdPK;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTran;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran.PayTranPK;
import hk.gov.gcis.rm.payment.types.IPaymentStatus;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.PSDR;
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.reconciliation.payment.portal.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.portal.jpa.PrPsdrExpLog;
import hk.gov.gcis.rm.reconciliation.payment.portal.service.dao.IPSDRExporterDAO;
//import module package(s) -- END
import hk.gov.gcis.rm.reconciliation.payment.types.IExportLogStatus;
import hk.gov.gcis.rm.reconciliation.payment.types.IExportStatus;
//import internal library package(s) -- END

/**
 * Implementation of PSDR exporter data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.12  2017/06/16 06:36:22  shing
 * fixed javadoc
 *
 * Revision 1.11  2017/05/08 08:36:49  marcus
 * For mobile payment, add channel type and sub type in the psdr
 *
 * Revision 1.10.2.1  2017/05/05 09:32:01  marcus
 * add channel type and sub type
 *
 * Revision 1.10  2014/10/09 09:39:03  kai
 * Align JPA beans property names to that of old RM entity beans
 *
 * Revision 1.9  2014/09/01 04:18:40  lawman
 * *** empty log message ***
 *
 * Revision 1.8  2014/02/27 08:22:10  lawman
 * *** empty log message ***
 *
 * Revision 1.7  2014/02/26 10:24:32  kai
 * *** empty log message ***
 *
 * Revision 1.6  2014/02/24 11:34:15  kai
 * *** empty log message ***
 *
 * Revision 1.5  2014/02/21 04:44:12  lawman
 * *** empty log message ***
 *
 * Revision 1.4  2014/02/12 08:43:48  kai
 * *** empty log message ***
 *
 * Revision 1.3  2014/02/07 06:14:43  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/01/30 05:11:28  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/01/29 11:01:26  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerPSDRExporterDAO extends DAOBase implements IPSDRExporterDAO
{
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public EntityManagerPSDRExporterDAO()
	{
		super();
	}

  /**
   * Get PSDR export list by application ID and branch code.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param exportBatchSize Export batch size
   * @param defaultMaxRecoveryDay Default maximum recovery day
   *
   * @return List of PSDR records is returned.
   *
   * @throws Exception Occurs when there is database related error.
   */
  public List<PSDR> getPSDRExportList(String applicationID, String branchCode, int exportBatchSize, int defaultMaxRecoveryDay) throws Exception {

    List<PayTran> tmpResult = new ArrayList<>();
    List<PSDR> finalResult = new ArrayList<>();
    TypedQuery<PayTran> query = null;
    Calendar thresholdDate = null;

    try {
      List<PayMtd> paymentMethodList = getPaymentMethodList();
      Map<MerchantPK, Integer> maxRecoveryDayMap = getMaxRecoveryDayMap();

      //When payment method code, fi code is known, use the maximum recovery day setting in merchant table
      if (paymentMethodList != null) {
        for (int i = 0; i < paymentMethodList.size(); i++) {
          PayMtd payMtd = paymentMethodList.get(i);

          query = m_entityManager.createQuery(SELECT_PSDR_EXPORT_LIST_WITH_PAYMENT_MTD_CODE_FI_CODE_JPQL, PayTran.class);
          query.setMaxResults(exportBatchSize); //Set batch size
          query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
          query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
          query.setParameter(SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE, payMtd.getPaymentMethodCode());
          query.setParameter(SELECT_JPQL_PARAMETER_FI_CODE, payMtd.getFiCode());
          query.setParameter(SELECT_JPQL_PARAMETER_EXPORT_STATUS, IExportStatus.PENDING);

          Integer maxRecoveryDay = maxRecoveryDayMap.get(new MerchantPK(new PayMtdPK(payMtd.getFiCode(), payMtd.getPaymentMethodCode()), applicationID, branchCode));

          thresholdDate = Calendar.getInstance();
          thresholdDate.add(Calendar.DATE, -1 * (maxRecoveryDay == null?defaultMaxRecoveryDay:maxRecoveryDay.intValue()));

          query.setParameter(SELECT_JPQL_PARAMETER_THRESHOLD_DATE, thresholdDate.getTime(), TIMESTAMP);

          tmpResult = query.getResultList();

          if (tmpResult != null) {
            for (int j = 0; j < tmpResult.size(); j++) {
              PayTran payTran = tmpResult.get(j);

              PSDR psdr = new PSDR();
              psdr.setTransactionID(payTran.getTransactionID());
              psdr.setAttemptNo((long) payTran.getAttemptNo());
              psdr.setApplicationID(payTran.getApplicationID());
              psdr.setBranchCode(payTran.getBranchCode());
              psdr.setApplicationRefID(payTran.getApplicationRefID());
              psdr.setPaymentID(payTran.getPaymentID());
              psdr.setCurrencyCode(payTran.getCurrencyCode());
              psdr.setMerchantID(payTran.getMerchantID());
              psdr.setPaymentMethodCode(payTran.getSelectedPaymentMethodCode());
              psdr.setChannelType(payTran.getSelectedChannelType());
              psdr.setSubType(payTran.getSelectedSubType());
              psdr.setFiCode(payTran.getSelectedFiCode());
              psdr.setFiLinkKey(payTran.getFiLinkKey());
              psdr.setFiTraceKey(payTran.getFiTraceKey());
              psdr.setPaymentAmount((long) payTran.getPaymentAmount());
              psdr.setPaymentStatus(payTran.getPaymentStatus());
              psdr.setTranDt(payTran.getPsdrGenDateTime() != null ? payTran.getPsdrGenDateTime().toInstant() : payTran.getCreateDateTime().toInstant());

              finalResult.add(psdr);
            } //for each PSDR with payment method code, fi code
          }
        } //for each payment method
      }

      //When payment method code, fi code is not known, use the default maximum recovery day setting
      query = m_entityManager.createQuery(SELECT_PSDR_EXPORT_LIST_WITHOUT_PAYMENT_MTD_CODE_FI_CODE_JPQL, PayTran.class);
      query.setMaxResults(exportBatchSize); //Set batch size
      query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
      query.setParameter(SELECT_JPQL_PARAMETER_EXPORT_STATUS, IExportStatus.PENDING);

      thresholdDate = Calendar.getInstance();
      thresholdDate.add(Calendar.DATE, -1 * defaultMaxRecoveryDay);
      query.setParameter(SELECT_JPQL_PARAMETER_THRESHOLD_DATE, thresholdDate.getTime(), TIMESTAMP);

      tmpResult = query.getResultList();

      if (tmpResult != null) {
        for (int k = 0; k < tmpResult.size(); k++) {
          PayTran payTran = tmpResult.get(k);

          PSDR psdr = new PSDR();
          psdr.setTransactionID(payTran.getTransactionID());
          psdr.setAttemptNo(Long.valueOf(payTran.getAttemptNo()).longValue());
          psdr.setApplicationID(payTran.getApplicationID());
          psdr.setBranchCode(payTran.getBranchCode());
          psdr.setApplicationRefID(payTran.getApplicationRefID());
          psdr.setPaymentID(payTran.getPaymentID());
          psdr.setCurrencyCode(payTran.getCurrencyCode());
          psdr.setMerchantID(payTran.getMerchantID());
          psdr.setPaymentMethodCode(payTran.getSelectedPaymentMethodCode());
          psdr.setChannelType(payTran.getSelectedChannelType());
          psdr.setSubType(payTran.getSelectedSubType());
          psdr.setFiCode(payTran.getSelectedFiCode());
          psdr.setFiLinkKey(payTran.getFiLinkKey());
          psdr.setFiTraceKey(payTran.getFiTraceKey());
          psdr.setPaymentAmount(Long.valueOf(payTran.getPaymentAmount()));
          psdr.setPaymentStatus(payTran.getPaymentStatus());
          psdr.setTranDt(payTran.getPsdrGenDateTime() != null? payTran.getPsdrGenDateTime().toInstant() : payTran.getCreateDateTime().toInstant());

          finalResult.add(psdr);
        } //for each PSDR without payment method code, fi code
      }
    }
    catch (RuntimeException e) {
      logError("Runtime exception raised in getPSDRExportList", e);
      throw e;
    }

    return finalResult;
  }

  /**
   * Batch update PSDR export status.
   *
   * @param payTranIdKeys List of transaction ID and attempt number
   * @param exportBatchID Export batch ID
   * @param exportStatus Export status
   *
   * @throws Exception Occurs when there is database related error.
   */
  public void updateExportStatusByBatch(PayTranPK[] payTranIdKeys, String exportBatchID, String exportStatus) throws Exception {
    try {
      String jpql = SELECT_PSDR_EXPORT_LIST_BY_PAYMENT_ID_JPQL + " WHERE" + buildTranIDAttemptNoJPQL(payTranIdKeys);

      TypedQuery<PayTran> query = m_entityManager.createQuery(jpql, PayTran.class);

      List<PayTran> result = query.getResultList();

      if (result != null) {
        for (PayTran payTran : result) {
          payTran.setExportBatchID(exportBatchID);
          payTran.setExportStatus(exportStatus);
        }

        m_entityManager.flush();
        m_entityManager.clear();
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in updateExportStatus", e);
      throw e;
    }
  }

  /**
   * Create PSDR export log.
   *
   * @param exportLog PSDR export log details
   *
   * @throws Exception Occurs when there is database related error.
   */
  public void createExportLog(PrPsdrExpLog exportLog) throws Exception {
    try {
      m_entityManager.persist(exportLog);
      m_entityManager.flush();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in createExportLog", e);
      throw e;
    }
  }

  /**
   * Update PSDR export log.
   *
   * @param prPsdrExpLog PSDR export log details
   *
   * @throws Exception Occurs when there is database related error.
   */
  public void updateExportLog(PrPsdrExpLog prPsdrExpLog) throws Exception {
    try {
      TypedQuery<PrPsdrExpLog> query = m_entityManager.createQuery(SELECT_EXPORT_LOG_BY_BATCH_ID_JPQL, PrPsdrExpLog.class);
      query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, prPsdrExpLog.getBatchId());

      List<PrPsdrExpLog> result = query.setMaxResults(1).getResultList();

      if (result != null && result.size() > 0) {
        PrPsdrExpLog prPsdrExpLogLocal = result.get(0);
        prPsdrExpLogLocal.setBatchId(prPsdrExpLog.getBatchId());
        prPsdrExpLogLocal.setEndDt(prPsdrExpLog.getEndDt());
        prPsdrExpLogLocal.setFileName(prPsdrExpLog.getFileName());
        prPsdrExpLogLocal.setMessageGroupId(prPsdrExpLog.getMessageGroupId());
        prPsdrExpLogLocal.setRecordCount(prPsdrExpLog.getRecordCount());
        prPsdrExpLogLocal.setStartDt(prPsdrExpLog.getStartDt());
        prPsdrExpLogLocal.setStatus(prPsdrExpLog.getStatus());

        m_entityManager.flush();
        m_entityManager.detach(prPsdrExpLogLocal);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in updateExportLog", e);
      throw e;
    }
  }

  /**
   * Update PSDR export log status.
   *
   * @param exportBatchID Export batch ID
   * @param exportStatus  Export status
   *
   * @throws Exception Occurs when there is database related error.
   */
  public void updateExportLogStatus(String exportBatchID, String exportStatus) throws Exception {
    updateExportLogStatus(exportBatchID, null, exportStatus);
  }

  /**
   * Update PSDR export log status and message group ID.
   *
   * @param exportBatchID Export batch ID
   * @param groupID Message group ID
   * @param exportStatus  Export status
   *
   * @throws Exception Occurs when there is database related error.
   */
  public void updateExportLogStatus(String exportBatchID, String groupID, String exportStatus) throws Exception {
    try {
      TypedQuery<PrPsdrExpLog> query = m_entityManager.createQuery(SELECT_EXPORT_LOG_BY_BATCH_ID_JPQL, PrPsdrExpLog.class);
      query.setParameter(SELECT_JPQL_PARAMETER_BATCH_ID, exportBatchID);

      List<PrPsdrExpLog> result = query.setMaxResults(1).getResultList();

      if (result != null && result.size() > 0) {
        PrPsdrExpLog prPsdrExpLogLocal = result.get(0);
        prPsdrExpLogLocal.setStatus(exportStatus);

        if (groupID != null) prPsdrExpLogLocal.setMessageGroupId(groupID);
        if (IExportLogStatus.SENT.equals(exportStatus)) prPsdrExpLogLocal.setEndDt(new Date());

        m_entityManager.flush();
        m_entityManager.detach(prPsdrExpLogLocal);
      }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in updateExportLog", e);
      throw e;
    }
  }

  /**
   * Get PSDR filename by export status.
   *
   * @param exportStatus Export status
   *
   * @return List of PSDR filename with the specified export status is returned.
   *
   * @throws Exception Occurs when there is database related error.
   */
  public List<String> getPSDRFilenameByExportStatus(String exportStatus) throws Exception {
    List<String> result = new ArrayList<String>();

    try {
      TypedQuery<String> query = m_entityManager.createQuery(SELECT_PSDR_FILENAME_BY_EXPORT_STATUS_JPQL, String.class);
      query.setParameter(SELECT_JPQL_PARAMETER_EXPORT_LOG_STATUS, exportStatus);

      List<String> tmp = query.getResultList();

      if (tmp != null && !tmp.isEmpty())
        for (int i = 0; i < tmp.size(); i++)
          if (tmp.get(i) != null)
            result.add(tmp.get(i));

    } catch (RuntimeException e) {
      logError("Runtime exception raised in getPSDRFilenameByExportStatus", e);
      throw e;
    }

    return result;
  }

  /**
   * Get PSDR filename by export status. Only files not earlier than the specified day are processed.
   *
   * @param exportStatus Export status
   * @param processDay Files not earlier than the specified day are processed
   *
   * @return List of PSDR filename with the specified export status is returned.
   *
   * @throws Exception Occurs when there is database related error.
   */
  public List<String> getPSDRFilenameByExportStatus(String exportStatus, int processDay) throws Exception {

    List<String> result = new ArrayList<String>();

    try
    {
      TypedQuery<String> query = m_entityManager.createQuery(SELECT_PSDR_FILENAME_BY_EXPORT_STATUS_AND_PROCESS_DAY_LIMIT_JPQL, String.class);
      query.setParameter(SELECT_JPQL_PARAMETER_EXPORT_LOG_STATUS, exportStatus);

      Calendar cal = Calendar.getInstance();
      cal.add(Calendar.DATE, -1 * processDay);
      query.setParameter(SELECT_JPQL_PARAMETER_PROCESS_DAY_LIMIT, cal.getTime(), TIMESTAMP);

      List<String> tmp = query.getResultList();

      if (tmp != null && !tmp.isEmpty())
        for (int i = 0 ; i < tmp.size(); i++)
          if (tmp.get(i) != null)
            result.add(tmp.get(i));
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getPSDRFilenameByExportStatus", e);
      throw e;
    }

    return result;
  }

  /**
   * Retrieve application properties by application ID and branch code.
   *
   * @param applicationID Application ID
   * @param branchCode Application branch code
   * @param propKey Property key
   *
   * @return Properties value is returned
   *
   * @throws Exception  Occurs when there is database related error.
   */
  public String getApplicationProperties(String applicationID, String branchCode, String propKey) throws Exception {

    List<String> result = null;
    try {
      TypedQuery<String> query = m_entityManager.createQuery(SELECT_APPLICATION_PROPERTIES_VALUE_BY_APP_ID_JPQL, String.class);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_ID, applicationID);
      query.setParameter(SELECT_JPQL_PARAMETER_APP_BRANCH_CODE, branchCode);
      query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, propKey);

      result = query.getResultList();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getApplicationProperties", e);
      throw e;
    }

    if (result != null && !result.isEmpty()) return result.get(0);

    return null;
  }

  /**
   * Retrieve application list which reconciliation active indicator is active .
   *
   * @return Application list which reconciliation active indicator is active is returned
   *
   * @throws Exception  Occurs when there is database related error.
   */
  public List<Object[]> getReconActiveApplicationList() throws Exception {
    List<Object[]> result = null;
    try {
      TypedQuery<Object[]> query = m_entityManager.createQuery(SELECT_RECON_ACTIVE_APPLICATION_LIST_JPQL, Object[].class);
      query.setParameter(SELECT_JPQL_PARAMETER_PROP_KEY, AppPropertyNames.RECON_ACTIVE_IND_PROPERTY);
      query.setParameter(SELECT_JPQL_PARAMETER_PROP_VALUE, "Y");

      result = query.getResultList();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getReconActiveApplicationList", e);
      throw e;
    }

    return result;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected data member(s) -- BEGIN
  //protected data member(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private Map<MerchantPK, Integer> getMaxRecoveryDayMap() throws Exception {
    Map<MerchantPK, Integer> finalResult = new HashMap<MerchantPK, Integer>();
    try {
      TypedQuery<Merchant> query = m_entityManager.createQuery(SELECT_MAX_REC_DAY_MAP_JPQL, Merchant.class);
      List<Merchant> tmpResult = query.getResultList();

      if (tmpResult != null)
        for (int i = 0; i < tmpResult.size(); i++) {
          Merchant merchant = tmpResult.get(i);
          MerchantPK merchantKey = new MerchantPK(new PayMtdPK(merchant.getPayMtd().getFiCode(), merchant.getPayMtd().getPaymentMethodCode()), merchant.getAppId(), merchant.getAppBranchCode());

          finalResult.put(merchantKey, merchant.getMaxRecDay());
        }
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getMaxRecoveryDayMap", e);
      throw e;
    }

    return finalResult;
  }

  private List<PayMtd> getPaymentMethodList() throws Exception {
    List<PayMtd> result = null;
    try {
      TypedQuery<PayMtd> query = m_entityManager.createQuery(SELECT_PAYMENT_MTD_LIST_JPQL, PayMtd.class);
      result = query.getResultList();
    } catch (RuntimeException e) {
      logError("Runtime exception raised in getPaymentMethodList", e);
      throw e;
    }
    return result;
  }

  private String buildTranIDAttemptNoJPQL(PayTranPK[] payTranIdKeys) {
    if (payTranIdKeys == null || payTranIdKeys.length == 0)
      return " (tran.transactionID = 'XXX' AND tran.attemptNo = -1)";
    else {
      String tmp = "";
      for (int i = 0; i < payTranIdKeys.length; i++)
        if (i == payTranIdKeys.length - 1)
          tmp += " (tran.transactionID = '" + payTranIdKeys[i].getTransactionID() + "' AND tran.attemptNo = " + payTranIdKeys[i].getAttemptNo() + ")";
        else
          tmp += " (tran.transactionID = '" + payTranIdKeys[i].getTransactionID() + "' AND tran.attemptNo = " + payTranIdKeys[i].getAttemptNo() + ") OR";
      return tmp;
    }
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  private final static String SELECT_PSDR_EXPORT_LIST_WITH_PAYMENT_MTD_CODE_FI_CODE_JPQL = "SELECT tran FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran tran WHERE tran.applicationID = :appId AND tran.branchCode = :appBranchCode AND tran.selectedPaymentMethodCode = :paymentMtdCode AND tran.selectedFiCode = :fiCode AND tran.exportStatus = :exportStatus AND (tran.paymentStatus NOT IN ('" + IPaymentStatus.IN_PROGRESS + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '" + IPaymentStatus.TEMP_UNAVAILABLE + "') OR (tran.paymentStatus IN ('" + IPaymentStatus.IN_PROGRESS + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '"+ IPaymentStatus.TEMP_UNAVAILABLE +"') AND tran.createDateTime < :thresholdDate))";

  private final static String SELECT_PSDR_EXPORT_LIST_WITHOUT_PAYMENT_MTD_CODE_FI_CODE_JPQL = "SELECT tran FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran tran WHERE tran.applicationID = :appId AND tran.branchCode = :appBranchCode AND ((tran.selectedPaymentMethodCode IS NULL OR tran.selectedPaymentMethodCode = '') AND (tran.selectedFiCode IS NULL OR tran.selectedFiCode = '')) AND tran.exportStatus = :exportStatus AND (tran.paymentStatus NOT IN ('" + IPaymentStatus.IN_PROGRESS + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '"+ IPaymentStatus.TEMP_UNAVAILABLE +"') OR (tran.paymentStatus IN ('" + IPaymentStatus.IN_PROGRESS + "', '" + IPaymentStatus.FI_ERROR + "', '" + IPaymentStatus.PAYMENT_SERVER_ERROR + "', '"+ IPaymentStatus.TEMP_UNAVAILABLE +"') AND tran.createDateTime < :thresholdDate))";

  private final static String SELECT_MAX_REC_DAY_MAP_JPQL = "SELECT merchant FROM hk_gov_gcis_rm_payment_paymentclient_jpa_merchant_Merchant merchant";

  private final static String SELECT_PAYMENT_MTD_LIST_JPQL = "SELECT payMtd FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentMethod_PaymentMethod payMtd";

  private final static String SELECT_PSDR_EXPORT_LIST_BY_PAYMENT_ID_JPQL = "SELECT tran FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_PayTran tran";

  private final static String SELECT_EXPORT_LOG_BY_BATCH_ID_JPQL = "SELECT psdrExpLog FROM hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrPsdrExpLog psdrExpLog WHERE psdrExpLog.batchId = :batchId";

  private final static String SELECT_PSDR_FILENAME_BY_EXPORT_STATUS_JPQL = "SELECT psdrExpLog.fileName FROM hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrPsdrExpLog psdrExpLog WHERE psdrExpLog.status = :status";

  private final static String SELECT_PSDR_FILENAME_BY_EXPORT_STATUS_AND_PROCESS_DAY_LIMIT_JPQL = "SELECT psdrExpLog.fileName FROM hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrPsdrExpLog psdrExpLog WHERE psdrExpLog.status = :status AND psdrExpLog.lastUpdateTime >= :processDayLimit";

  private final static String SELECT_APPLICATION_PROPERTIES_VALUE_BY_APP_ID_JPQL = "SELECT appProperties.propValue FROM hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrAppProperties appProperties WHERE appProperties.appId = :appId AND appProperties.appBranchCode = :appBranchCode AND appProperties.propKey = :propKey";

  private final static String SELECT_RECON_ACTIVE_APPLICATION_LIST_JPQL = "SELECT appProperties.appId, appProperties.appBranchCode FROM hk_gov_gcis_rm_reconciliation_payment_portal_jpa_PrAppProperties appProperties WHERE appProperties.propKey = :propKey AND appProperties.propValue = :propValue";

  private final static String SELECT_JPQL_PARAMETER_EXPORT_STATUS             = "exportStatus";
  private final static String SELECT_JPQL_PARAMETER_BATCH_ID                  = "batchId";
  private final static String SELECT_JPQL_PARAMETER_APP_ID                    = "appId";
  private final static String SELECT_JPQL_PARAMETER_APP_BRANCH_CODE         = "appBranchCode";
  private final static String SELECT_JPQL_PARAMETER_PAYMENT_MTD_CODE          = "paymentMtdCode";
  private final static String SELECT_JPQL_PARAMETER_FI_CODE                   = "fiCode";
  private final static String SELECT_JPQL_PARAMETER_EXPORT_LOG_STATUS         = "status";
  private final static String SELECT_JPQL_PARAMETER_THRESHOLD_DATE            = "thresholdDate";
  private final static String SELECT_JPQL_PARAMETER_PROCESS_DAY_LIMIT         = "processDayLimit";
  private final static String SELECT_JPQL_PARAMETER_PROP_KEY                  = "propKey";
  private final static String SELECT_JPQL_PARAMETER_PROP_VALUE              = "propValue";
  //private constant(s) -- END
}
