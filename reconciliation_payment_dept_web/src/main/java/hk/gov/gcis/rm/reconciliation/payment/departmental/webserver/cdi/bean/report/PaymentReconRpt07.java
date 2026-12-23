/* *******************************************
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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean.report;

//import Java standard package(s) -- BEGIN

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.ResourceBundle;

import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.xml.XsltTransformer;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodInfo;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import hk.gov.gcis.rm.reconciliation.utils.UUIDGenerator;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import org.w3c.dom.Document;
//import module package(s) -- END

/**
 * Payment reconciliation rpt07 bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/03/11 09:14:58  kai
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
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRpt07")
public class PaymentReconRpt07 extends PaymentReconRptBase {

    private static final String DF_YYYYMMDD = "yyyyMMdd";
    private static final String DF_DDMMYYYY = "dd/MM/yyyy";
    
  @Override
  public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfoList() {
    //add filtering because payment refund logic is only for credit card, but not for PPSB
    List<PaymentMethodFiInfo> fiInfos = super.getAllPaymentMethodFiInfoList();
    this.filterPPSB(fiInfos);
    return fiInfos;
  }

  private void filterPPSB(List<PaymentMethodFiInfo> list) {
    //add filtering because payment refund logic is only for credit card, but not for PPSB
    if (list != null) {
      Iterator<PaymentMethodFiInfo> fiIterator = list.iterator();
      while (fiIterator.hasNext()) {
        PaymentMethodFiInfo fiInfo = fiIterator.next();
        List<PaymentMethodInfo> methodInfos = fiInfo.getPaymentMethodInfoList();
        boolean isOnlyPPSB = true;
        if (methodInfos != null) {
          Iterator<PaymentMethodInfo> paymentMethodIterator = methodInfos.iterator();
          while (paymentMethodIterator.hasNext()) {
            PaymentMethodInfo methodInfo = paymentMethodIterator.next();
            String paymentMethodCode = methodInfo.getPaymentMethodCode();
            if(paymentMethodCode.equalsIgnoreCase(IPaymentMethodCodes.METHOD_CODE_01)){
              //remove ppsb payment method
              paymentMethodIterator.remove();
            }else{//
              isOnlyPPSB = false;
            }
          }
        }

        //remove fi if only have ppsb method
        if (isOnlyPPSB) {
          fiIterator.remove();
        }
      }

    }
  }


  public String getTxDateDayFrom() {
    return m_txDateDayFrom;
  }

  public void setTxDateDayFrom(String txDateDayFrom) {
    m_txDateDayFrom = txDateDayFrom;
  }

  public String getTxDateMonthFrom() {
    return m_txDateMonthFrom;
  }

  public void setTxDateMonthFrom(String txDateMonthFrom) {
    m_txDateMonthFrom = txDateMonthFrom;
  }

  public String getTxDateYearFrom() {
    return m_txDateYearFrom;
  }

  public void setTxDateYearFrom(String txDateYearFrom) {
    m_txDateYearFrom = txDateYearFrom;
  }

  public String getTxDateDayTo() {
    return m_txDateDayTo;
  }

  public void setTxDateDayTo(String txDateDayTo) {
    m_txDateDayTo = txDateDayTo;
  }

  public String getTxDateMonthTo() {
    return m_txDateMonthTo;
  }

  public void setTxDateMonthTo(String txDateMonthTo) {
    m_txDateMonthTo = txDateMonthTo;
  }

  public String getTxDateYearTo() {
    return m_txDateYearTo;
  }

  public void setTxDateYearTo(String txDateYearTo) {
    m_txDateYearTo = txDateYearTo;
  }

  public String getRefundAckDateDayFrom() {
    return m_refundAckDateDayFrom;
  }

  public void setRefundAckDateDayFrom(String refundAckDateDayFrom) {
    m_refundAckDateDayFrom = refundAckDateDayFrom;
  }

  public String getRefundAckDateMonthFrom() {
    return m_refundAckDateMonthFrom;
  }

  public void setRefundAckDateMonthFrom(String refundAckDateMonthFrom) {
    m_refundAckDateMonthFrom = refundAckDateMonthFrom;
  }

  public String getRefundAckDateYearFrom() {
    return m_refundAckDateYearFrom;
  }

  public void setRefundAckDateYearFrom(String refundAckDateYearFrom) {
    m_refundAckDateYearFrom = refundAckDateYearFrom;
  }

  public String getRefundAckDateDayTo() {
    return m_refundAckDateDayTo;
  }

  public void setRefundAckDateDayTo(String refundAckDateDayTo) {
    m_refundAckDateDayTo = refundAckDateDayTo;
  }

  public String getRefundAckDateMonthTo() {
    return m_refundAckDateMonthTo;
  }

  public void setRefundAckDateMonthTo(String refundAckDateMonthTo) {
    m_refundAckDateMonthTo = refundAckDateMonthTo;
  }

  public String getRefundAckDateYearTo() {
    return m_refundAckDateYearTo;
  }

  public void setRefundAckDateYearTo(String refundAckDateYearTo) {
    m_refundAckDateYearTo = refundAckDateYearTo;
  }

  public String submit() {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    ResourceBundle bundle = null;
    FileOutputStream fileOutputStream = null;
    try {
      boolean hasError = false;

      if (super.validate()) {
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        hasError = true;
      }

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
        if (isGenerateReport()) {
          if (m_txDateMonthFrom.length() == 1) m_txDateMonthFrom = "0" + m_txDateMonthFrom;
          if (m_txDateDayFrom.length() == 1) m_txDateDayFrom = "0" + m_txDateDayFrom;
          if (m_txDateMonthTo.length() == 1) m_txDateMonthTo = "0" + m_txDateMonthTo;
          if (m_txDateDayTo.length() == 1) m_txDateDayTo = "0" + m_txDateDayTo;

          String txDateFromStr = m_txDateDayFrom + m_txDateMonthFrom + m_txDateYearFrom;
          String txDateToStr = m_txDateDayTo + m_txDateMonthTo + m_txDateYearTo;

          if (m_refundAckDateMonthFrom.length() == 1) m_refundAckDateMonthFrom = "0" + m_refundAckDateMonthFrom;
          if (m_refundAckDateDayFrom.length() == 1) m_refundAckDateDayFrom = "0" + m_refundAckDateDayFrom;
          if (m_refundAckDateMonthTo.length() == 1) m_refundAckDateMonthTo = "0" + m_refundAckDateMonthTo;
          if (m_refundAckDateDayTo.length() == 1) m_refundAckDateDayTo = "0" + m_refundAckDateDayTo;

          String refundAckDateFromStr = m_refundAckDateDayFrom + m_refundAckDateMonthFrom + m_refundAckDateYearFrom;
          String refundAckDateToStr = m_refundAckDateDayTo + m_refundAckDateMonthTo + m_refundAckDateYearTo;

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

            //Check if refundAck date from is empty
            if (!"".equals(refundAckDateToStr) && "".equals(refundAckDateFromStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyRefundAckDateFrom")));
              hasError = true;
              isRefundAckDateFromError = true;
            }

            if (!isRefundAckDateFromError && !"".equals(refundAckDateFromStr.trim())) {
              //Check if refundAck date from is valid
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

            //Check if refundAck date to is empty
            if (!"".equals(refundAckDateFromStr) && "".equals(refundAckDateToStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyRefundAckDateTo")));
              hasError = true;
              isRefundAckDateToError = true;
            }

            if (!isRefundAckDateToError && !"".equals(refundAckDateToStr.trim())) {
              //Check if refundAck date to is valid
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
        }
      } catch (Exception e) {
        logError(e.toString(), e);
        if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
        facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.systemError")));
        hasError = true;
      }

      if (hasError) return "/report/paymentReconRpt07Search";

      if (isGenerateReport()) {
        Properties properties = getRuntimeProperties();
        String txDateFrom = m_txDateDayFrom + "/" + m_txDateMonthFrom + "/" + m_txDateYearFrom;
        if ("//".equals(txDateFrom)) txDateFrom = "";
        String txDateTo = m_txDateDayTo + "/" + m_txDateMonthTo + "/" + m_txDateYearTo;
        if ("//".equals(txDateTo)) txDateTo = "";
        String refundAckDateFrom = m_refundAckDateDayFrom + "/" + m_refundAckDateMonthFrom + "/" + m_refundAckDateYearFrom;
        if ("//".equals(refundAckDateFrom)) refundAckDateFrom = "";
        String refundAckDateTo = m_refundAckDateDayTo + "/" + m_refundAckDateMonthTo + "/" + m_refundAckDateYearTo;
        if ("//".equals(refundAckDateTo)) refundAckDateTo = "";

        Criteria criteria = new Criteria();
        criteria.setMerchantID(getMerchantId());
        criteria.setPaymentMethodCode(getPaymentMtdCode());
        criteria.setPaymentMethodName(getPaymentMtdName());
        criteria.setFiCode(getFiCode());
        criteria.setFiName(getFiName());
        criteria.setTxDateFrom(txDateFrom);
        criteria.setTxDateTo(txDateTo);
        criteria.setRefundAckDateFrom(refundAckDateFrom);
        criteria.setRefundAckDateTo(refundAckDateTo);

        Document document = getDelegate().generatePaymentReconRpt07Report(criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = IReportConstants.RPTRECON07_ID.toLowerCase();
        String uniqueID = UUIDGenerator.getNext(properties);

        String txDateRange = "";
        if (!"".equals(txDateFrom) && !"".equals(txDateTo)) txDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateFrom)) + "-" + new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateTo)) + "-";

        String refundAckDateRange = "";
        if (!"".equals(refundAckDateFrom) && !"".equals(refundAckDateTo)) refundAckDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(refundAckDateFrom)) + "-" + new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(refundAckDateTo)) + "-";

        String rptName = new String(rptPrefix + "-" + getFiCode() + "-" + getPaymentMtdCode() + "-" + getMerchantId() + "-" + txDateRange + refundAckDateRange + uniqueID).toUpperCase();

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

        if (!new File(htmlTemplatePath).exists()) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.stylesheetNotExist")));
          return "/report/paymentReconRpt07Search";
        }

        fileOutputStream = new FileOutputStream(xmlDataPath);
        ByteArrayOutputStream xmlOut = new ByteArrayOutputStream(8192);
        XmlUtils.printXMLToStream(document, xmlOut);
        xmlOut.writeTo(fileOutputStream);
        xmlOut.flush();
        xmlOut.close();
        fileOutputStream.close(); fileOutputStream = null;
        
        logInfo("Please find the xml report in ["+xmlDataPath+"]");

        fileOutputStream = new FileOutputStream(htmlRptPath);
        ByteArrayOutputStream htmlOut = new ByteArrayOutputStream(8192);
        XsltTransformer.transform(htmlOut, document, htmlTemplatePath);
        htmlOut.writeTo(fileOutputStream);
        htmlOut.flush();
        htmlOut.close();
        fileOutputStream.close(); fileOutputStream = null;
        
        logInfo("Please find the xml report in ["+htmlRptPath+"]");

        facesContext.getExternalContext().getRequestMap().put(WebConstants.HTML_RPT_LINK, rptName);
        facesContext.getExternalContext().getRequestMap().put(WebConstants.XML_DATA_LINK, rptName);
      }

      return "/report/paymentReconRpt07Search";
    } catch (Exception e) {
      logError("Exception raised ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.genreport.fail")));
      return "/report/paymentReconRpt07Search";
    } finally {
      try {
        if (fileOutputStream != null) fileOutputStream.close();
      } catch (Exception ignore) {}
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_txDateDayFrom;
  private String m_txDateMonthFrom;
  private String m_txDateYearFrom;
  private String m_txDateDayTo;
  private String m_txDateMonthTo;
  private String m_txDateYearTo;
  private String m_refundAckDateDayFrom;
  private String m_refundAckDateMonthFrom;
  private String m_refundAckDateYearFrom;
  private String m_refundAckDateDayTo;
  private String m_refundAckDateMonthTo;
  private String m_refundAckDateYearTo;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END



}
