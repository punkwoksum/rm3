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
import java.util.Properties;
import java.util.ResourceBundle;

import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.XmlUtils;
import hk.gov.gcis.rm.common.utils.xml.XsltTransformer;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import hk.gov.gcis.rm.reconciliation.utils.UUIDGenerator;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import org.w3c.dom.Document;
//import internal library package(s) -- END

/**
 * Payment reconciliation rpt01 bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.3  2014/04/03 03:49:41  lawman
 * *** empty log message ***
 *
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
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRpt01")
public class PaymentReconRpt01 extends PaymentReconRptBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getPaymentCreditDateDay() {
    return m_paymentCreditDateDay;
  }

  public void setPaymentCreditDateDay(String paymentCreditDateDay) {
    m_paymentCreditDateDay = paymentCreditDateDay;
  }

  public String getPaymentCreditDateMonth() {
    return m_paymentCreditDateMonth;
  }

  public void setpaymentCreditDateMonth(String paymentCreditDateMonth) {
    m_paymentCreditDateMonth = paymentCreditDateMonth;
  }

  public String getPaymentCreditDateYear() {
    return m_paymentCreditDateYear;
  }

  public void setPaymentCreditDateYear(String paymentCreditDateYear) {
    m_paymentCreditDateYear = paymentCreditDateYear;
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

      boolean isDateError = false;
//      Date validatePaymentCreditDate = null;
      SimpleDateFormat validateDf = new SimpleDateFormat("ddMMyyyy");
      validateDf.setLenient(false);

      try {
        if (isGenerateReport()) {
          if (m_paymentCreditDateMonth.length() == 1) m_paymentCreditDateMonth = "0" + m_paymentCreditDateMonth;
          if (m_paymentCreditDateDay.length() == 1) m_paymentCreditDateDay = "0" + m_paymentCreditDateDay;

          String paymentCreditDateStr = m_paymentCreditDateDay + m_paymentCreditDateMonth + m_paymentCreditDateYear;

          //Check if payment credit date is empty
          if ("".equals(paymentCreditDateStr)) {
            if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
            facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.emptyPaymentCreditDate")));
            hasError = true;
            isDateError = true;
          }

          if (!isDateError) {
            //Check if payment credit date is valid
            try {
//              validatePaymentCreditDate = 
            	validateDf.parse(paymentCreditDateStr);
              if (!StringUtils.isAllDigit(paymentCreditDateStr)) throw new ParseException("No all digit", 0);
            } catch (ParseException e) {
              if (!hasError) bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
              facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.invalidPaymentCreditDate")));
              hasError = true;
              isDateError = true;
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

      if (hasError) return "/report/paymentReconRpt01Search";

      if (isGenerateReport()) {
        Properties properties = getRuntimeProperties();
        String paymentCreditDate = m_paymentCreditDateDay + "/" + m_paymentCreditDateMonth + "/" + m_paymentCreditDateYear;

        Criteria criteria = new Criteria();
        criteria.setMerchantID(getMerchantId());
        criteria.setPaymentMethodCode(getPaymentMtdCode());
        criteria.setPaymentMethodName(getPaymentMtdName());
        criteria.setFiCode(getFiCode());
        criteria.setFiName(getFiName());
        criteria.setPaymentCreditDate(paymentCreditDate);
          

        Document document = getDelegate().generatePaymentReconRpt01Report(criteria);

        String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
        String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
        String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);
        String htmlTemplate = properties.getProperty(WebPropertyNames.REPORT_HTML_TEMPLATE_PROPERTY);
        String rptPrefix = IReportConstants.RPTRECON01_ID.toLowerCase();
        String uniqueID = UUIDGenerator.getNext(properties);
        String rptName = new String(rptPrefix + "-" + getFiCode() + "-" + getPaymentMtdCode() + "-" + getMerchantId() + "-" + new SimpleDateFormat("yyyyMMdd").format(new SimpleDateFormat("dd/MM/yyyy").parse(paymentCreditDate)) + "-" + uniqueID).toUpperCase();

        String htmlRptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, rptName + ".html", true);
        String xmlDataPath = FileUtils.getFileFullPath(rootPath, xmlData, rptName + ".xml", true);
        String htmlTemplatePath = FileUtils.getFileFullPath(rootPath, htmlTemplate, rptPrefix + ".xsl");

        if (!new File(htmlTemplatePath).exists()) {
          bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
          facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.stylesheetNotExist")));
          return "/report/paymentReconRpt01Search";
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

      return "/report/paymentReconRpt01Search";
    } catch (Exception e) {
      logError("Exception raised ", e);
      bundle = ResourceBundle.getBundle(facesContext.getApplication().getMessageBundle(), facesContext.getViewRoot().getLocale());
      facesContext.addMessage(null, new FacesMessage(bundle.getString("common.msg.genreport.fail")));
      return "/report/paymentReconRpt01Search";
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
  private String m_paymentCreditDateDay;
  private String m_paymentCreditDateMonth;
  private String m_paymentCreditDateYear;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
