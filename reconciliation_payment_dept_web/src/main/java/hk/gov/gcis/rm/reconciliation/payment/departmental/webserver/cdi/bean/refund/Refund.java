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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean.refund;

import java.io.IOException;
//import Java standard package(s) -- BEGIN
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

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
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentReconRecordKey;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundCriteria;
import hk.gov.gcis.rm.reconciliation.payment.datastructure.PaymentRefundResult;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.ManualReconciliatorDelegate;

//import module package(s) -- END

/**
 * Refund records bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.5  2017/06/26 08:58:21  marcus
 * specify the list generic type
 *
 * Revision 1.4  2014/02/26 12:06:55  lawman
 * *** empty log message ***
 *
 * Revision 1.3  2014/02/25 08:55:20  lawman
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/25 04:54:23  lawman
 * *** empty log message ***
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
@Named("gcis_rm_payment_reconciliation_dept_refund_refund")
public class Refund extends EnvPropertiesBase {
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

  public String getRefundAckDateFromDay() {
    return m_refundAckDateFromDay;
  }

  public void setRefundAckDateFromDay(String refundAckDateFromDay) {
    m_refundAckDateFromDay = refundAckDateFromDay;
  }

  public String getRefundAckDateFromMonth() {
    return m_refundAckDateFromMonth;
  }

  public void setRefundAckDateFromMonth(String refundAckDateFromMonth) {
    m_refundAckDateFromMonth = refundAckDateFromMonth;
  }

  public String getRefundAckDateFromYear() {
    return m_refundAckDateFromYear;
  }

  public void setRefundAckDateFromYear(String refundAckDateFromYear) {
    m_refundAckDateFromYear = refundAckDateFromYear;
  }

  public String getRefundAckDateToDay() {
    return m_refundAckDateToDay;
  }

  public void setRefundAckDateToDay(String refundAckDateToDay) {
    m_refundAckDateToDay = refundAckDateToDay;
  }

  public String getRefundAckDateToMonth() {
    return m_refundAckDateToMonth;
  }

  public void setRefundAckDateToMonth(String refundAckDateToMonth) {
    m_refundAckDateToMonth = refundAckDateToMonth;
  }

  public String getRefundAckDateToYear() {
    return m_refundAckDateToYear;
  }

  public void setRefundAckDateToYear(String refundAckDateToYear) {
    m_refundAckDateToYear = refundAckDateToYear;
  }

  public String getRefundStatus() {
    return m_refundStatus;
  }

  public void setRefundStatus(String refundStatus) {
    m_refundStatus = refundStatus;
  }

  public String getFiLinkKey() {
    return m_fiLinkKey;
  }

  public void setFiLinkKey(String fiLinkKey) {
    m_fiLinkKey = fiLinkKey;
  }

  public String getFiTraceKey() {
    return m_fiTraceKey;
  }

  public void setFiTraceKey(String fiTraceKey) {
    m_fiTraceKey = fiTraceKey;
  }

  public String getTxDate() {
    return m_txDate;
  }

  public void setTxDate(String txDate) {
    m_txDate = txDate;
  }

  public String getSettlementDate() {
    return m_settlementDate;
  }

  public void setSettlementDate(String settlementDate) {
    m_settlementDate = settlementDate;
  }

  public String getFiFileId() {
    return m_fiFileId;
  }

  public void setFiFileId(String fiFileId) {
    m_fiFileId = fiFileId;
  }

  public String getFiPaymentAmount() {
    return m_fiPaymentAmount;
  }

  public void setFiPaymentAmount(String fiPaymentAmount) {
    m_fiPaymentAmount = fiPaymentAmount;
  }

  public String getRefundBy() {
    return m_refundBy;
  }

  public void setRefundBy(String refundBy) {
    m_refundBy = refundBy;
  }

  public String getRefundAckDate() {
    return m_refundAckDate;
  }

  public void setRefundAckDate(String refundAckDate) {
    m_refundAckDate = refundAckDate;
  }

  public String getRemarks() {
    return m_remarks;
  }

  public void setRemarks(String remarks) {
    m_remarks = remarks;
  }

/*
  public String getRefundByBD() {
    return m_refundByBD;
  }

  public void setRefundByBD(String refundByBD) {
    m_refundByBD = refundByBD;
  }

  public String getCommissionFlag() {
    return m_commissionFlag;
  }

  public void setCommissionFlag(String commissionFlag) {
    m_commissionFlag = commissionFlag;
  }
*/

  public List<PaymentMethodFiInfo>  getAllPaymentMethodFiInfoList() {
    return m_allPaymentMethodFiInfoList;
  }

  public void setAllPaymentMethodFiInfoList(List<PaymentMethodFiInfo> allPaymentMethodFiInfoList) {
    m_allPaymentMethodFiInfoList = allPaymentMethodFiInfoList;
  }

  public String search() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;
    try {
      if ("true".equalsIgnoreCase(m_validateFlag)) {
        boolean hasError = false;

        boolean isTxDateFromError = false;
        boolean isTxDateToError = false;
        boolean isRefundAckDateFromError = false;
        boolean isRefundAckDateToError = false;

        Date validateTxDateFrom = null;
        Date validateTxDateTo = null;
        Date validateRefundAckDateFrom = null;
        Date validateRefundAckDateTo = null;

        SimpleDateFormat validateDf = new SimpleDateFormat("ddMMyyyy");
        validateDf.setLenient(false);

        try {
          if (m_txDateFromMonth.length() == 1) m_txDateFromMonth = "0" + m_txDateFromMonth;
          if (m_txDateFromDay.length() == 1) m_txDateFromDay = "0" + m_txDateFromDay;
          if (m_txDateToMonth.length() == 1) m_txDateToMonth = "0" + m_txDateToMonth;
          if (m_txDateToDay.length() == 1) m_txDateToDay = "0" + m_txDateToDay;

          String txDateFromStr = m_txDateFromDay + m_txDateFromMonth + m_txDateFromYear;
          String txDateToStr = m_txDateToDay + m_txDateToMonth + m_txDateToYear;

          if (m_refundAckDateFromMonth.length() == 1) m_refundAckDateFromMonth = "0" + m_refundAckDateFromMonth;
          if (m_refundAckDateFromDay.length() == 1) m_refundAckDateFromDay = "0" + m_refundAckDateFromDay;
          if (m_refundAckDateToMonth.length() == 1) m_refundAckDateToMonth = "0" + m_refundAckDateToMonth;
          if (m_refundAckDateToDay.length() == 1) m_refundAckDateToDay = "0" + m_refundAckDateToDay;

          String refundAckDateFromStr = m_refundAckDateFromDay + m_refundAckDateFromMonth + m_refundAckDateFromYear;
          String refundAckDateToStr = m_refundAckDateToDay + m_refundAckDateToMonth + m_refundAckDateToYear;

          //Check if both tx from/to date and refundAck from/to date are empty
          if ("".equals(txDateFromStr.trim()) && "".equals(txDateToStr.trim()) && "".equals(refundAckDateFromStr.trim()) && "".equals(refundAckDateToStr.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.txDateRefundAckDateCannotBothBeEmpty")));
            hasError = true;
          } else {

            //Check if tx date from is empty
            if (!"".equals(txDateToStr) && "".equals(txDateFromStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateFrom")));
              hasError = true;
              isTxDateFromError = true;
            }

            if (!isTxDateFromError && !"".equals(txDateFromStr.trim())) {
              //Check if tx date from is valid
              try {
                validateTxDateFrom = validateDf.parse(txDateFromStr);
                if (!StringUtils.isAllDigit(txDateFromStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidTxDateFrom")));
                hasError = true;
                isTxDateFromError = true;
              }
            }

            //Check if tx date to is empty
            if (!"".equals(txDateFromStr) && "".equals(txDateToStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateTo")));
              hasError = true;
              isTxDateToError = true;
            }

            if (!isTxDateToError && !"".equals(txDateToStr.trim())) {
              //Check if tx date to is valid
              try {
                validateTxDateTo = validateDf.parse(txDateToStr);
                if (!StringUtils.isAllDigit(txDateToStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidTxDateTo")));
                hasError = true;
                isTxDateFromError = true;
              }
            }

            if (!isTxDateFromError && !isTxDateToError && !"".equals(txDateFromStr.trim()) && !"".equals(txDateToStr.trim())) {
              if (validateTxDateTo.before(validateTxDateFrom)) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.txDateToCannotEarilerThanTxDateFrom")));
                hasError = true;
              }
            }

            //For refundAck from/to date

            //Check if refund ack date from is empty
            if (!"".equals(refundAckDateToStr) && "".equals(refundAckDateFromStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyRefundAckDateFrom")));
              hasError = true;
              isRefundAckDateFromError = true;
            }

            if (!isRefundAckDateFromError && !"".equals(refundAckDateFromStr.trim())) {
              //Check if refund ack date from is valid
              try {
                validateRefundAckDateFrom = validateDf.parse(refundAckDateFromStr);
                if (!StringUtils.isAllDigit(refundAckDateFromStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidRefundAckDateFrom")));
                hasError = true;
                isRefundAckDateFromError = true;
              }
            }

            //Check if refund ack date to is empty
            if (!"".equals(refundAckDateFromStr) && "".equals(refundAckDateToStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyRefundAckDateTo")));
              hasError = true;
              isRefundAckDateToError = true;
            }

            if (!isRefundAckDateToError && !"".equals(refundAckDateToStr.trim())) {
              //Check if refund ack date to is valid
              try {
                validateRefundAckDateTo = validateDf.parse(refundAckDateToStr);
                if (!StringUtils.isAllDigit(refundAckDateToStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidRefundAckDateTo")));
                hasError = true;
                isRefundAckDateFromError = true;
              }
            }

            if (!isRefundAckDateFromError && !isRefundAckDateToError && !"".equals(refundAckDateFromStr.trim()) && !"".equals(refundAckDateToStr.trim())) {
              if (validateRefundAckDateTo.before(validateRefundAckDateFrom)) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.refundAckDateToCannotEarilerThanRefundAckDateFrom")));
                hasError = true;
              }
            }
          }

          facesContext.getExternalContext().getRequestMap().put(WebConstants.SHOW_DEFAULT_DATE_FLAG, "false");
        } catch (Exception e) {
          logError(e.toString(), e);
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.systemError")));
          hasError = true;
        }

        if (hasError) return "/refund/refundSearch";
      }

      PaymentRefundCriteria criteria = null;

      if (m_txDateFromDay == null || m_refundAckDateFromDay == null) {
        criteria = (PaymentRefundCriteria) facesContext.getExternalContext().getSessionMap().get("refundCriteria");

        if (criteria == null) return "/refund/refund";
      } else {
        SimpleDateFormat df = new SimpleDateFormat("ddMMyyyy");

        String txDateFrom = m_txDateFromDay + m_txDateFromMonth + m_txDateFromYear;
        String txDateTo = m_txDateToDay + m_txDateToMonth + m_txDateToYear;
        Date txDateFromDate = null;
        Date txDateToDate = null;
        Calendar txDateToDateCal = null;

        if (!"".equals(txDateFrom) && !"".equals(txDateTo)) {
          txDateFromDate = df.parse(txDateFrom);
          txDateToDate = df.parse(txDateTo);

          txDateToDateCal = Calendar.getInstance();
          txDateToDateCal.setTime(txDateToDate);
          txDateToDateCal.add(Calendar.DATE, 1);
        }

        String refundAckDateFrom = m_refundAckDateFromDay + m_refundAckDateFromMonth + m_refundAckDateFromYear;
        String refundAckDateTo = m_refundAckDateToDay + m_refundAckDateToMonth + m_refundAckDateToYear;
        Date refundAckDateFromDate = null;
        Date refundAckDateToDate = null;
        Calendar refundAckDateToDateCal = null;

        if (!"".equals(refundAckDateFrom) && !"".equals(refundAckDateTo)) {
          refundAckDateFromDate = df.parse(refundAckDateFrom);
          refundAckDateToDate = df.parse(refundAckDateTo);

          refundAckDateToDateCal = Calendar.getInstance();
          refundAckDateToDateCal.setTime(refundAckDateToDate);
          refundAckDateToDateCal.add(Calendar.DATE, 1);
        }

        criteria = new PaymentRefundCriteria();
        if (txDateFromDate != null) criteria.setTxDateFrom(txDateFromDate);
        if (txDateToDateCal != null) criteria.setTxDateTo(txDateToDateCal.getTime());
        if (refundAckDateFromDate != null) criteria.setRefundAckDateFrom(refundAckDateFromDate);
        if (refundAckDateToDateCal != null) criteria.setRefundAckDateTo(refundAckDateToDateCal.getTime());
        criteria.setPaymentMethodCode(m_paymentMtdCode);
        criteria.setFiCode(m_fiCode);
        if (m_merchantId != null && !m_merchantId.trim().equals("")) criteria.setMerchantID(m_merchantId);
        if (m_refundStatus != null && !m_refundStatus.trim().equals("")) criteria.setRefundStatus(m_refundStatus);
      }

      List<PaymentRefundResult> refundResultList = new ManualReconciliatorDelegate(getRuntimeProperties()).getRefundLogsByCriteria(criteria);

      facesContext.getExternalContext().getRequestMap().put("refundResultList", refundResultList);
      facesContext.getExternalContext().getSessionMap().put("refundCriteria", criteria);

      return "/refund/refundList";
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

      PaymentRefundResult refundResult = new ManualReconciliatorDelegate(getRuntimeProperties()).getRefundLogByRecordKey(key);

      m_fiTraceKey = refundResult.getFiTraceKey();
      m_txDate = refundResult.getTxDate();
      m_settlementDate = refundResult.getSettlementDate();
      m_fiFileId = refundResult.getFiFileId();
      m_fiPaymentAmount = refundResult.getFiPaymentAmount();
      m_refundStatus = refundResult.getRefundStatus();
      m_refundBy = refundResult.getRefundBy();
      m_refundAckDate = refundResult.getRefundAckDate();
      m_remarks = refundResult.getRemarks();

      facesContext.getExternalContext().getSessionMap().put("refundResult", refundResult);
      facesContext.getExternalContext().getSessionMap().put("refundUpdate", "true");
      facesContext.getExternalContext().getSessionMap().put("refundCreate", null);

      return "/refund/refundEdit";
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
    ResourceBundle bundle = null;
    try {
      if ("true".equalsIgnoreCase(m_validateFlag)) {
        boolean hasError = false;

        SimpleDateFormat validateDf = new SimpleDateFormat("dd/MM/yyyy");
        validateDf.setLenient(false);

        try {
          //Check if refund ack date is empty
          if (!"".equals(m_refundAckDate.trim())) {
            //Check if refund ack date is valid
            try {
//              Date refundAckDateObject = 
            	//test the string
          		  validateDf.parse(m_refundAckDate);
              if (!StringUtils.isAllDigit(m_refundAckDate.replace("/", ""))) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidRefundAckDate")));
              hasError = true;
            }
          }

          if (!Pattern.matches("^\\d+(\\.?\\d{0,2})$", m_fiPaymentAmount)) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidRefundAmount")));
            hasError = true;
          } else
            m_fiPaymentAmount = String.valueOf(getMultipliedPaymentAmount(Double.parseDouble(m_fiPaymentAmount)));
        } catch (Exception e) {
          logError(e.toString(), e);
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.systemError")));
          hasError = true;
        }

        if (hasError) return "/refund/refundEdit";
      }

      String refundBy = ((HttpServletRequest) facesContext.getExternalContext().getRequest()).getUserPrincipal().getName();

      PaymentReconRecordKey key = new PaymentReconRecordKey(m_paymentMtdCode, m_fiCode, m_merchantId, m_fiLinkKey);

      PaymentRefundResult result = new PaymentRefundResult();
      result.setMerchantID(m_merchantId);
      result.setFiLinkKey(m_fiLinkKey);
      result.setFiTraceKey(m_fiTraceKey);
      result.setTxDate(m_txDate);
      result.setSettlementDate(m_settlementDate);
      result.setFiFileId(m_fiFileId);
      result.setFiPaymentAmount(m_fiPaymentAmount);
      result.setRefundStatus(m_refundStatus);
      result.setRefundBy(refundBy);
      result.setRefundAckDate(m_refundAckDate);
      result.setRemarks(m_remarks);

      PaymentRefundResult refundResult = new ManualReconciliatorDelegate(getRuntimeProperties()).prepareRefundLogByRecordKey(key);

      if (refundResult == null) {
        bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString("refundCreate.msg.notExistsInFiRec")));
        return "/refund/refundEdit";
      } else {
        // refund amount must less than or equal to payment amount
        int refundAmount = Integer.parseInt(m_fiPaymentAmount);
        int paymentAmount = Integer.parseInt(refundResult.getFiPaymentAmount());
        if ( refundAmount > paymentAmount ) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.refundAmountTooLarge")));
          return "/refund/refundEdit";
        }
      }

      boolean isNew = new ManualReconciliatorDelegate(getRuntimeProperties()).createOrUpdateRefundLog(key, result);

      refundResult = new ManualReconciliatorDelegate(getRuntimeProperties()).getRefundLogByRecordKey(key);

      facesContext.getExternalContext().getSessionMap().put("refundResult", refundResult);

      if (isNew) {
        facesContext.getExternalContext().getRequestMap().put("refundCreateSuccess", "true");
        facesContext.getExternalContext().getRequestMap().put("refundUpdateSuccess", null);
      } else {
        facesContext.getExternalContext().getRequestMap().put("refundCreateSuccess", null);
        facesContext.getExternalContext().getRequestMap().put("refundUpdateSuccess", "true");
      }

      facesContext.getExternalContext().getSessionMap().put("refundUpdate", "true");
      facesContext.getExternalContext().getSessionMap().put("refundCreate", null);

      return "/refund/refundEdit";
    } catch (RuntimeException e) {
      logError("Runtime exception raised ", e);
      throw e;
    } catch (Exception e) {
      logError("General exception raised ", e);
      throw e;
    }
  }

  public String createSearch() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    facesContext.getExternalContext().getSessionMap().put("refundCreate", "true");
    facesContext.getExternalContext().getSessionMap().put("refundUpdate", null);
    return "/refund/refundCreateSearch";
  }

  public String create() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;
    try {
      if ("true".equalsIgnoreCase(m_validateFlag)) {
        boolean hasError = false;

        if ("".equals(m_fiLinkKey)) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyFiLinkKey")));
          hasError = true;
        }
        if ("".equals(m_merchantId)) {
          if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyMerchantID")));
          hasError = true;
        }

        if (hasError) return "/refund/refundCreateSearch";;
      }

      PaymentReconRecordKey key = new PaymentReconRecordKey(m_paymentMtdCode, m_fiCode, m_merchantId, m_fiLinkKey);

      PaymentRefundResult refundResult = new ManualReconciliatorDelegate(getRuntimeProperties()).getRefundLogByRecordKey(key);

      if (refundResult != null) {
        bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString("refundCreate.msg.alreadyExistsInRefundLog")));
        return "/refund/refundCreateSearch";
      }
      
      refundResult = new ManualReconciliatorDelegate( getRuntimeProperties() ).prepareRefundLogByRecordKey(key);
      if (refundResult == null) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("refundCreate.msg.notExistsInFiRec")));
          return "/refund/refundCreateSearch";
      }
      
      m_fiTraceKey = refundResult.getFiTraceKey();
      m_txDate = refundResult.getTxDate();
      m_settlementDate = refundResult.getSettlementDate();
      m_fiFileId = refundResult.getFiFileId();
      m_fiPaymentAmount = refundResult.getFiPaymentAmount();
      m_refundStatus = refundResult.getRefundStatus();
      m_refundBy = refundResult.getRefundBy();
      m_refundAckDate = refundResult.getRefundAckDate();
      m_remarks = refundResult.getRemarks();

      facesContext.getExternalContext().getSessionMap().put("refundResult", refundResult);
      facesContext.getExternalContext().getSessionMap().put("refundUpdate", null);
      facesContext.getExternalContext().getSessionMap().put("refundCreate", "true");

      return "/refund/refundEdit";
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
  private int getMultipliedPaymentAmount(double amount) {
    BigDecimal bd1 = new BigDecimal(amount);
    bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
    BigDecimal bd2 = new BigDecimal(100); //$IGN_Always_reuse_immutable_constant_objects_for_better_memory_utilization$<Working as intended>
    bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
    bd1 = bd1.multiply(bd2);

    return bd1.intValue();
  }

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
  private String m_refundAckDateFromDay;
  private String m_refundAckDateFromMonth;
  private String m_refundAckDateFromYear;
  private String m_refundAckDateToDay;
  private String m_refundAckDateToMonth;
  private String m_refundAckDateToYear;
  private String m_refundStatus;
  private String m_fiLinkKey;
  private String m_fiTraceKey;
  private String m_txDate;
  private String m_settlementDate;
  private String m_fiFileId;
  private String m_fiPaymentAmount;
  private String m_refundBy;
  private String m_refundAckDate;
  private String m_remarks;

  private List<PaymentMethodFiInfo> m_allPaymentMethodFiInfoList;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
