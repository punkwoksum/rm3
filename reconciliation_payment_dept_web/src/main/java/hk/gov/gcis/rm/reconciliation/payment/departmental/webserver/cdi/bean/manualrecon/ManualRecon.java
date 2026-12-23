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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean.manualrecon;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.common.utils.StringUtils;
//import internal library package(s) -- END
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
//import module package(s) -- BEGIN
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentManualReconResult;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.ManualReconciliatorDelegate;
//import module package(s) -- END

/**
 * Manual reconciliation bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.4  2017/07/11 08:18:45  shing
 * cannot throw exception in @PostConstruct
 *
 * Revision 1.3  2017/06/26 08:58:21  marcus
 * specify the list generic type
 *
 * Revision 1.2  2014/10/31 11:00:50  kai
 * Fix bugs of download file extensions and checkboxes values
 *
 * Revision 1.1  2014/02/07 09:44:55  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_payment_reconciliation_dept_manualrecon_manualRecon")
public class ManualRecon extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getValidateFlag() {
    return m_validateFlag;
  }

  public void setValidateFlag(String validateFlag) {
    m_validateFlag = validateFlag;
  }

  public String getMerchantId() {
    return m_merchantId;
  }

  public void setMerchantId(String merchantId) {
    m_merchantId = merchantId;
  }

  public String getPaymentMtdCode() {
    return m_paymentMtdCode;
  }

  public void setPaymentMtdCode(String paymentMtdCode) {
    m_paymentMtdCode = paymentMtdCode;
  }

  public String getPaymentMtdName() {
    return m_paymentMtdName;
  }

  public void setPaymentMtdName(String paymentMtdName) {
    m_paymentMtdName = paymentMtdName;
  }

  public String getFiCode() {
    return m_fiCode;
  }

  public void setFiCode(String fiCode) {
    m_fiCode = fiCode;
  }

  public String getFiName() {
    return m_fiName;
  }

  public void setFiName(String fiName) {
    m_fiName = fiName;
  }

  public String getTxDateFromDay() {
    return m_txDateFromDay;
  }

  public void setTxDateFromDay(String txDateFromDay) {
    m_txDateFromDay = txDateFromDay;
  }

  public String getTxDateFromMonth() {
    return m_txDateFromMonth;
  }

  public void setTxDateFromMonth(String txDateFromMonth) {
    m_txDateFromMonth = txDateFromMonth;
  }

  public String getTxDateFromYear() {
    return m_txDateFromYear;
  }

  public void setTxDateFromYear(String txDateFromYear) {
    m_txDateFromYear = txDateFromYear;
  }

  public String getTxDateToDay() {
    return m_txDateToDay;
  }

  public void setTxDateToDay(String txDateToDay) {
    m_txDateToDay = txDateToDay;
  }

  public String getTxDateToMonth() {
    return m_txDateToMonth;
  }

  public void setTxDateToMonth(String txDateToMonth) {
    m_txDateToMonth = txDateToMonth;
  }

  public String getTxDateToYear() {
    return m_txDateToYear;
  }

  public void setTxDateToYear(String txDateToYear) {
    m_txDateToYear = txDateToYear;
  }

  public String getErrorType() {
    return m_errorType;
  }

  public void setErrorType(String errorType) {
    m_errorType = errorType;
  }

  public String getManualReconStatus() {
    return m_manualReconStatus;
  }

  public void setManualReconStatus(String manualReconStatus) {
    m_manualReconStatus = manualReconStatus;
  }

  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  public String getTxDate() {
    return m_txDate;
  }

  public void setTxDate(String txDate) {
    m_txDate = txDate;
  }

  public String getErrorParty() {
    return m_errorParty;
  }

  public void setErrorParty(String errorParty) {
    m_errorParty = errorParty;
  }

  public String getRemarks() {
    return m_remarks;
  }

  public void setRemarks(String remarks) {
    m_remarks = remarks;
  }

  public String getRefundByBD() {
    return m_refundByBD;
  }

  public void setRefundByBD(String refundByBD) {
    m_refundByBD = refundByBD;
  }

  public boolean getRefundByBDUI() {
    if (m_refundByBD != null && m_refundByBD.equalsIgnoreCase("Y"))
      return true;
    else
      return false;
  }

  public void setRefundByBDUi(boolean refundByBDUI) {
    if (refundByBDUI)
      m_refundByBD = "Y";
    else
      m_refundByBD = "";
  }

  public String getCommissionFlag() {
    return m_commissionFlag;
  }

  public void setCommissionFlag(String commissionFlag) {
    m_commissionFlag = commissionFlag;
  }

  public boolean getCommissionFlagUI() {
    if (m_commissionFlag != null && m_commissionFlag.equalsIgnoreCase("Y"))
      return true;
    else
      return false;
  }

  public void setCommissionFlagUI(boolean commissionFlagUI) {
    if (commissionFlagUI)
      m_commissionFlag = "Y";
    else
      m_commissionFlag = "";
  }

  public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfoList() {
    return m_allPaymentMethodFiInfoList;
  }

  public void setAllPaymentMethodFiInfoList(List<PaymentMethodFiInfo> allPaymentMethodFiInfoList) {
    m_allPaymentMethodFiInfoList = allPaymentMethodFiInfoList;
  }

  public String search() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      if ("true".equalsIgnoreCase(m_validateFlag)) {
        boolean hasError = false;
        ResourceBundle bundle = null;

        try {
          SimpleDateFormat validateDf = new SimpleDateFormat("ddMMyyyy");
          validateDf.setLenient(false);

          if (m_txDateFromMonth.length() == 1) m_txDateFromMonth = "0" + m_txDateFromMonth;
          if (m_txDateFromDay.length() == 1) m_txDateFromDay = "0" + m_txDateFromDay;

          String validateTxDateFrom = m_txDateFromDay + m_txDateFromMonth + m_txDateFromYear;
          Date validateTxDateFromObject = null;

          //Check if tx from date is empty
          if ("".equals(validateTxDateFrom.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateFrom")));
            hasError = true;
          } else {
            //Check if tx from date is valid
            try {
              validateTxDateFromObject = validateDf.parse(validateTxDateFrom);
              if (!StringUtils.isAllDigit(validateTxDateFrom)) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidTxDateFrom")));
              hasError = true;
            }
          }

          if (m_txDateToMonth.length() == 1) m_txDateToMonth = "0" + m_txDateToMonth;
          if (m_txDateToDay.length() == 1) m_txDateToDay = "0" + m_txDateToDay;

          String validateTxDateTo = m_txDateToDay + m_txDateToMonth + m_txDateToYear;
          Date validateTxDateToObject = null;

          //Check if tx to date is empty
          if ("".equals(validateTxDateTo.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateTo")));
            hasError = true;
          } else {
            //Check if tx to date is valid
            try {
              validateTxDateToObject = validateDf.parse(validateTxDateTo);
              if (!StringUtils.isAllDigit(validateTxDateTo)) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidTxDateTo")));
              hasError = true;
            }
          }

          //Check tx to date cannot be eariler than tx from date
          if (validateTxDateFromObject != null && validateTxDateToObject != null) {
            if (validateTxDateToObject.before(validateTxDateFromObject)) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.txDateToCannotEarilerThanTxDateFrom")));
              hasError = true;
            }
          }

          facesContext.getExternalContext().getRequestMap().put(WebConstants.SHOW_DEFAULT_DATE_FLAG, "false");
        } catch (Exception e) {
          logDebug(e.toString(), e);
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.systemError")));
          hasError = true;
        }

        if (hasError) return "/manualrecon/manualReconSearch";
      }

      PaymentManualReconCriteria criteria = null;

      if (!"true".equalsIgnoreCase(m_validateFlag))
        criteria = (PaymentManualReconCriteria) facesContext.getExternalContext().getSessionMap().get("manualReconCriteria");
      else {
        SimpleDateFormat df = new SimpleDateFormat("ddMMyyyy");

        String txDateFrom = m_txDateFromDay + m_txDateFromMonth + m_txDateFromYear;
        String txDateTo = m_txDateToDay + m_txDateToMonth + m_txDateToYear;

        Date txDateFromDate = df.parse(txDateFrom);
        Date txDateToDate = df.parse(txDateTo);

        Calendar txDateToDateCal = Calendar.getInstance();
        txDateToDateCal.setTime(txDateToDate);
        txDateToDateCal.add(Calendar.DATE, 1);

        criteria = new PaymentManualReconCriteria();
        criteria.setTxDateFrom(txDateFromDate);
        criteria.setTxDateTo(txDateToDateCal.getTime());
        criteria.setPaymentMethodCode(m_paymentMtdCode);
        criteria.setFiCode(m_fiCode);
        if (m_merchantId != null && !m_merchantId.trim().equals("")) criteria.setMerchantID(m_merchantId);
        criteria.setErrorType(m_errorType);
        criteria.setManualReconStatus(m_manualReconStatus);
      }

      List<PaymentManualReconResult> reconResultList = new ManualReconciliatorDelegate(getRuntimeProperties()).getReconExcpLogsByCritieria(criteria);

      facesContext.getExternalContext().getRequestMap().put("manualReconResultList", reconResultList);
      facesContext.getExternalContext().getSessionMap().put("manualReconCriteria", criteria);

      return "/manualrecon/manualReconList";
    } catch (RuntimeException e) {
      logError("Runtime exception raised ", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised ", e);
      throw e;
    }
  }

  public String edit() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      if (m_paymentMtdCode == null || m_paymentMtdCode.length() > 2) throw new Exception("Invalid paymentMtdCode");

      if (m_paymentMtdName == null || m_paymentMtdName.length() > 15) throw new Exception("Invalid paymentMtdName");

      if (m_fiCode == null || m_fiCode.length() > 4) throw new Exception("Invalid fiCode");

      if (m_fiName == null || m_fiName.length() > 100) throw new Exception("Invalid fiName");

      if (m_merchantId == null || m_merchantId.length() > 15) throw new Exception("Invalid merchantID");

      if (m_fiLinkKey == null || m_fiLinkKey.length() > 50) throw new Exception("Invalid fiLinkKey");

      PaymentReconRecordKey key = new PaymentReconRecordKey(m_paymentMtdCode, m_fiCode, m_merchantId, m_fiLinkKey);

      PaymentManualReconResult reconResult = new ManualReconciliatorDelegate(getRuntimeProperties()).getReconExcpLogByRecordKey(key);

      m_txDate = reconResult.getTxDate();
      m_errorParty = reconResult.getErrorParty();
      m_remarks = reconResult.getRemarks();
      m_refundByBD = reconResult.getRefundByBD();
      m_commissionFlag = reconResult.getCommissionFlag();
      m_manualReconStatus = reconResult.getManualReconStatus();

      facesContext.getExternalContext().getRequestMap().put("manualReconResult", reconResult);

      return "/manualrecon/manualReconEdit";
    } catch (RuntimeException e) {
      logError("Runtime exception raised ", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised ", e);
      throw e;
    }
  }

  public String save() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      String manualReconBy = ((HttpServletRequest) facesContext.getExternalContext().getRequest()).getUserPrincipal().getName();

      PaymentReconRecordKey key = new PaymentReconRecordKey(m_paymentMtdCode, m_fiCode, m_merchantId, m_fiLinkKey);

      new ManualReconciliatorDelegate(getRuntimeProperties()).markManualReconciledStatus(key, m_errorParty, m_refundByBD, m_remarks, manualReconBy, m_commissionFlag);

      PaymentManualReconResult reconResult = new ManualReconciliatorDelegate(getRuntimeProperties()).getReconExcpLogByRecordKey(key);

      facesContext.getExternalContext().getRequestMap().put("manualReconResult", reconResult);
      facesContext.getExternalContext().getRequestMap().put("manualReconSuccess", "true");

      return "/manualrecon/manualReconEdit";
    } catch (RuntimeException e) {
      logError("Runtime exception raised ", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised ", e);
      throw e;
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  @PostConstruct
	private void pc() {
		try {
			setAllPaymentMethodFiInfoList(
			    new ManualReconciliatorDelegate(getRuntimeProperties()).getAllPaymentMethodFiInfo());
		} catch (IOException e) {
			logWarn("IOException caught in pc()", e);
		} catch (Exception e) {
			logWarn("Exception caught in pc()", e);
		}
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_validateFlag;
  private String m_merchantId;
  private String m_paymentMtdCode;
  private String m_paymentMtdName;
  private String m_fiCode;
  private String m_fiName;
  private String m_txDateFromDay;
  private String m_txDateFromMonth;
  private String m_txDateFromYear;
  private String m_txDateToDay;
  private String m_txDateToMonth;
  private String m_txDateToYear;
  private String m_errorType;
  private String m_manualReconStatus;
  private String m_fiLinkKey;
  private String m_txDate;
  private String m_errorParty;
  private String m_remarks;
  private String m_refundByBD;
  private String m_commissionFlag;

  private List<PaymentMethodFiInfo> m_allPaymentMethodFiInfoList;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
