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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria;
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
 * Payment reconciliation rpt06 bean.<br/>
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
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRpt06")
public class PaymentReconRpt06 extends PaymentReconRptBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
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

      Date validateTxDateFrom = null;
      Date validateTxDateTo = null;

      SimpleDateFormat validateDf = new SimpleDateFormat("ddMMyyyy");
      validateDf.setLenient(false);

      try {
        if (isGenerateReport()) {
          if (m_txDateMonthFrom.length() == 1) m_txDateMonthFrom = "0" + m_txDateMonthFrom;
          if (m_txDateDayFrom.length() == 1) m_txDateDayFrom = "0" + m_txDateDayFrom;

          String txDateFromStr = m_txDateDayFrom + m_txDateMonthFrom + m_txDateYearFrom;

          //Check if tx date from is empty
          if ("".equals(txDateFromStr.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateFrom")));
            hasError = true;
            isTxDateFromError = true;
          }

          if (!isTxDateFromError) {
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

          if (m_txDateMonthTo.length() == 1) m_txDateMonthTo = "0" + m_txDateMonthTo;
          if (m_txDateDayTo.length() == 1) m_txDateDayTo = "0" + m_txDateDayTo;

          String txDateToStr = m_txDateDayTo + m_txDateMonthTo + m_txDateYearTo;

          //Check if tx date to is empty
          if ("".equals(txDateToStr.trim())) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyTxDateTo")));
            hasError = true;
            isTxDateToError = true;
          }

          if (!isTxDateToError) {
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

          if (!isTxDateFromError && !isTxDateToError) {
            if (validateTxDateTo.before(validateTxDateFrom)) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.txDateToCannotEarilerThanTxDateFrom")));
              hasError = true;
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

      if (hasError) return "/report/paymentReconRpt06Search";

      if (isGenerateReport()) {
        Properties properties = getRuntimeProperties();
        String txDateFrom = m_txDateDayFrom + "/" + m_txDateMonthFrom + "/" + m_txDateYearFrom;
        String txDateTo = m_txDateDayTo + "/" + m_txDateMonthTo + "/" + m_txDateYearTo;

        Criteria criteria = new Criteria();
        criteria.setMerchantID(getMerchantId());
        criteria.setPaymentMethodCode(getPaymentMtdCode());
        criteria.setPaymentMethodName(getPaymentMtdName());
        criteria.setFiCode(getFiCode());
        criteria.setFiName(getFiName());
        criteria.setTxDateFrom(txDateFrom);
        criteria.setTxDateTo(txDateTo);

        Document document = getDelegate().generatePaymentReconRpt06Report(criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = IReportConstants.RPTRECON06_ID.toLowerCase();
        String uniqueID = UUIDGenerator.getNext(properties);
        String rptName = new String(rptPrefix + "-" + getFiCode() + "-" + getPaymentMtdCode() + "-" + getMerchantId() + "-" + new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(txDateFrom)) + "-" + new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(txDateTo)) + "-" + uniqueID).toUpperCase();

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

        if (!new File(htmlTemplatePath).exists()) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.stylesheetNotExist")));
          return "/report/paymentReconRpt06Search";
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

      return "/report/paymentReconRpt06Search";
    } catch (Exception e) {
      logError("Exception raised ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.genreport.fail")));
      return "/report/paymentReconRpt06Search";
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
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
