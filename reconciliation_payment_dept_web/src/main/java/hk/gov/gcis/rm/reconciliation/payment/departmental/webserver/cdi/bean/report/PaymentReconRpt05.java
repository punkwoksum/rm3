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
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean.report;

//import Java standard package(s) -- BEGIN

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.ResourceBundle;

import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.xml.XsltTransformer;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria;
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
 * Payment reconciliation rpt05 bean.<br/>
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
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRpt05")
public class PaymentReconRpt05 extends PaymentReconRptBase {

    private static final String DF_YYYYMMDD = "yyyyMMdd";
    private static final String DF_DDMMYYYY = "dd/MM/yyyy";
    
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

  public String getUpdateDateDayFrom() {
    return m_updateDateDayFrom;
  }

  public void setUpdateDateDayFrom(String updateDateDayFrom) {
    m_updateDateDayFrom = updateDateDayFrom;
  }

  public String getUpdateDateMonthFrom() {
    return m_updateDateMonthFrom;
  }

  public void setUpdateDateMonthFrom(String updateDateMonthFrom) {
    m_updateDateMonthFrom = updateDateMonthFrom;
  }

  public String getUpdateDateYearFrom() {
    return m_updateDateYearFrom;
  }

  public void setUpdateDateYearFrom(String updateDateYearFrom) {
    m_updateDateYearFrom = updateDateYearFrom;
  }

  public String getUpdateDateDayTo() {
    return m_updateDateDayTo;
  }

  public void setUpdateDateDayTo(String updateDateDayTo) {
    m_updateDateDayTo = updateDateDayTo;
  }

  public String getUpdateDateMonthTo() {
    return m_updateDateMonthTo;
  }

  public void setUpdateDateMonthTo(String updateDateMonthTo) {
    m_updateDateMonthTo = updateDateMonthTo;
  }

  public String getUpdateDateYearTo() {
    return m_updateDateYearTo;
  }

  public void setUpdateDateYearTo(String updateDateYearTo) {
    m_updateDateYearTo = updateDateYearTo;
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
      boolean isUpdateDateFromError = false;
      boolean isUpdateDateToError = false;

      Date validateTxDateFrom = null;
      Date validateTxDateTo = null;
      Date validateUpdateDateFrom = null;
      Date validateUpdateDateTo = null;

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

          if (m_updateDateMonthFrom.length() == 1) m_updateDateMonthFrom = "0" + m_updateDateMonthFrom;
          if (m_updateDateDayFrom.length() == 1) m_updateDateDayFrom = "0" + m_updateDateDayFrom;
          if (m_updateDateMonthTo.length() == 1) m_updateDateMonthTo = "0" + m_updateDateMonthTo;
          if (m_updateDateDayTo.length() == 1) m_updateDateDayTo = "0" + m_updateDateDayTo;

          String updateDateFromStr = m_updateDateDayFrom + m_updateDateMonthFrom + m_updateDateYearFrom;
          String updateDateToStr = m_updateDateDayTo + m_updateDateMonthTo + m_updateDateYearTo;

          //Check if both tx from/to date and update from/to date are empty
          if ("".equals(txDateFromStr.trim()) && "".equals(txDateToStr.trim()) && "".equals(updateDateFromStr.trim()) && "".equals(updateDateToStr.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.txDateUpdateDateCannotBothBeEmpty")));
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

            //For update from/to date

            //Check if update date from is empty
            if (!"".equals(updateDateToStr) && "".equals(updateDateFromStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyUpdateDateFrom")));
              hasError = true;
              isUpdateDateFromError = true;
            }

            if (!isUpdateDateFromError && !"".equals(updateDateFromStr.trim())) {
              //Check if update date from is valid
              try {
                validateUpdateDateFrom = validateDf.parse(updateDateFromStr);
                if (!StringUtils.isAllDigit(updateDateFromStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidUpdateDateFrom")));
                hasError = true;
                isUpdateDateFromError = true;
              }
            }

            //Check if update date to is empty
            if (!"".equals(updateDateFromStr) && "".equals(updateDateToStr.trim())) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyUpdateDateTo")));
              hasError = true;
              isUpdateDateToError = true;
            }

            if (!isUpdateDateToError && !"".equals(updateDateToStr.trim())) {
              //Check if update date to is valid
              try {
                validateUpdateDateTo = validateDf.parse(updateDateToStr);
                if (!StringUtils.isAllDigit(updateDateToStr)) throw new ParseException("No all digit", 0);
              } catch (ParseException e) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidUpdateDateTo")));
                hasError = true;
                isUpdateDateFromError = true;
              }
            }

            if (!isUpdateDateFromError && !isUpdateDateToError && !"".equals(updateDateFromStr.trim()) && !"".equals(updateDateToStr.trim())) {
              if (validateUpdateDateTo.before(validateUpdateDateFrom)) {
                if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
                facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.updateDateToCannotEarilerThanUpdateDateFrom")));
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

      if (hasError) return "/report/paymentReconRpt05Search";

      if (isGenerateReport()) {
        Properties properties = getRuntimeProperties();
        String txDateFrom = m_txDateDayFrom + "/" + m_txDateMonthFrom + "/" + m_txDateYearFrom;
        if ("//".equals(txDateFrom)) txDateFrom = "";
        String txDateTo = m_txDateDayTo + "/" + m_txDateMonthTo + "/" + m_txDateYearTo;
        if ("//".equals(txDateTo)) txDateTo = "";
        String updateDateFrom = m_updateDateDayFrom + "/" + m_updateDateMonthFrom + "/" + m_updateDateYearFrom;
        if ("//".equals(updateDateFrom)) updateDateFrom = "";
        String updateDateTo = m_updateDateDayTo + "/" + m_updateDateMonthTo + "/" + m_updateDateYearTo;
        if ("//".equals(updateDateTo)) updateDateTo = "";

        Criteria criteria = new Criteria();
        criteria.setMerchantID(getMerchantId());
        criteria.setPaymentMethodCode(getPaymentMtdCode());
        criteria.setPaymentMethodName(getPaymentMtdName());
        criteria.setFiCode(getFiCode());
        criteria.setFiName(getFiName());
        criteria.setTxDateFrom(txDateFrom);
        criteria.setTxDateTo(txDateTo);
        criteria.setUpdateDateFrom(updateDateFrom);
        criteria.setUpdateDateTo(updateDateTo);

        Document document = getDelegate().generatePaymentReconRpt05Report(criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = IReportConstants.RPTRECON05_ID.toLowerCase();
        String uniqueID = UUIDGenerator.getNext(properties);

        String txDateRange = "";
        if (!"".equals(txDateFrom) && !"".equals(txDateTo)) txDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateFrom)) + "-" + new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(txDateTo)) + "-";

        String updateDateRange = "";
        if (!"".equals(updateDateFrom) && !"".equals(updateDateTo)) updateDateRange = new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(updateDateFrom)) + "-" + new SimpleDateFormat(DF_YYYYMMDD).format(new SimpleDateFormat(DF_DDMMYYYY).parse(updateDateTo)) + "-";

        String rptName = new String(rptPrefix + "-" + getFiCode() + "-" + getPaymentMtdCode() + "-" + getMerchantId() + "-" + txDateRange + updateDateRange + uniqueID).toUpperCase();

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

        if (!new File(htmlTemplatePath).exists()) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.stylesheetNotExist")));
          return "/report/paymentReconRpt05Search";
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

      return "/report/paymentReconRpt05Search";
    } catch (Exception e) {
      logError("Exception raised ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.genreport.fail")));
      return "/report/paymentReconRpt05Search";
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
  private String m_updateDateDayFrom;
  private String m_updateDateMonthFrom;
  private String m_updateDateYearFrom;
  private String m_updateDateDayTo;
  private String m_updateDateMonthTo;
  private String m_updateDateYearTo;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
