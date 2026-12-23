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
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria;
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
 * Payment reconciliation rpt03 bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2014/03/11 09:14:58  kai
 * *** empty log message ***
 *
 * Revision 1.2  2014/02/24 08:30:33  lawman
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
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRpt03")
public class PaymentReconRpt03 extends PaymentReconRptBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getFiBusDayFromDay() {
    return m_fiBusDayFromDay;
  }

  public void setFiBusDayFromDay(String fiBusDayFromDay) {
    m_fiBusDayFromDay = fiBusDayFromDay;
  }

  public String getFiBusDayFromMonth() {
    return m_fiBusDayFromMonth;
  }

  public void setFiBusDayFromMonth(String fiBusDayFromMonth) {
    m_fiBusDayFromMonth = fiBusDayFromMonth;
  }

  public String getFiBusDayFromYear() {
    return m_fiBusDayFromYear;
  }

  public void setFiBusDayFromYear(String fiBusDayFromYear) {
    m_fiBusDayFromYear = fiBusDayFromYear;
  }

  public String getFiBusDayToDay() {
    return m_fiBusDayToDay;
  }

  public void setFiBusDayToDay(String fiBusDayToDay) {
    m_fiBusDayToDay = fiBusDayToDay;
  }

  public String getFiBusDayToMonth() {
    return m_fiBusDayToMonth;
  }

  public void setFiBusDayToMonth(String fiBusDayToMonth) {
    m_fiBusDayToMonth = fiBusDayToMonth;
  }

  public String getFiBusDayToYear() {
    return m_fiBusDayToYear;
  }

  public void setFiBusDayToYear(String fiBusDayToYear) {
    m_fiBusDayToYear = fiBusDayToYear;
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

      boolean isFiBusFromDayError = false;
      boolean isFiBusToDayError = false;
      Date validateFiBusFromDay = null;
      Date validateFiBusToDay = null;
      SimpleDateFormat validateDf = new SimpleDateFormat("ddMMyyyy");
      validateDf.setLenient(false);

      try {
        if (isGenerateReport()) {
          if (m_fiBusDayFromMonth.length() == 1) m_fiBusDayFromMonth = "0" + m_fiBusDayFromMonth;
          if (m_fiBusDayFromDay.length() == 1) m_fiBusDayFromDay = "0" + m_fiBusDayFromDay;

          String fiBusFromDayStr = m_fiBusDayFromDay + m_fiBusDayFromMonth + m_fiBusDayFromYear;

          //Check if fi business from day is empty
          if ("".equals(fiBusFromDayStr)) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyFiBusDayFrom")));
            hasError = true;
            isFiBusFromDayError = true;
          }

          if (!isFiBusFromDayError) {
            //Check if fi business from day is valid
            try {
              validateFiBusFromDay = validateDf.parse(fiBusFromDayStr);
              if (!StringUtils.isAllDigit(fiBusFromDayStr)) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidFiBusDayFrom")));
              hasError = true;
              isFiBusFromDayError = true;
            }
          }

          if (m_fiBusDayToMonth.length() == 1) m_fiBusDayToMonth = "0" + m_fiBusDayToMonth;
          if (m_fiBusDayToDay.length() == 1) m_fiBusDayToDay = "0" + m_fiBusDayToDay;

          String fiBusToDayStr = m_fiBusDayToDay + m_fiBusDayToMonth + m_fiBusDayToYear;

          //Check if fi business to day is empty
          if ("".equals(fiBusToDayStr)) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyFiBusDayTo")));
            hasError = true;
            isFiBusToDayError = true;
          }

          if (!isFiBusToDayError) {
            //Check if fi business to day is valid
            try {
              validateFiBusToDay = validateDf.parse(fiBusToDayStr);
              if (!StringUtils.isAllDigit(fiBusToDayStr)) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidFiBusDayTo")));
              hasError = true;
              isFiBusToDayError = true;
            }
          }

          if (!isFiBusFromDayError && !isFiBusToDayError) {
            if (validateFiBusToDay.before(validateFiBusFromDay)) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.fiBusToDayCannotEarilerThanFromDay")));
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

      if (hasError) return "/report/paymentReconRpt03Search";

      if (isGenerateReport()) {
        Properties properties = getRuntimeProperties();
        String fiBusDayFrom = m_fiBusDayFromDay + "/" + m_fiBusDayFromMonth + "/" + m_fiBusDayFromYear;
        String fiBusDayTo = m_fiBusDayToDay + "/" + m_fiBusDayToMonth + "/" + m_fiBusDayToYear;

        Criteria criteria = new Criteria();
        criteria.setMerchantID(getMerchantId());
        criteria.setFiCode(getFiCode());
        criteria.setFiName(getFiName());
        criteria.setFiBusDayFrom(fiBusDayFrom);
        criteria.setFiBusDayTo(fiBusDayTo);

        Document document = getDelegate().generatePaymentReconRpt03Report(criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = IReportConstants.RPTRECON03_ID.toLowerCase();
        String uniqueID = UUIDGenerator.getNext(properties);
        String rptName = new String(rptPrefix + "-" + getFiCode() + "-" + getMerchantId() + "-" + new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(fiBusDayFrom)) + "-" + new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(fiBusDayTo)) + "-" + uniqueID).toUpperCase();

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

        if (!new File(htmlTemplatePath).exists()) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.stylesheetNotExist")));
          return "/report/paymentReconRpt03Search";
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

      return "/report/paymentReconRpt03Search";
    } catch (Exception e) {
      logError("Exception raised ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.genreport.fail")));
      return "/report/paymentReconRpt03Search";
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
  private String m_fiBusDayFromDay;
  private String m_fiBusDayFromMonth;
  private String m_fiBusDayFromYear;
  private String m_fiBusDayToDay;
  private String m_fiBusDayToMonth;
  private String m_fiBusDayToYear;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
