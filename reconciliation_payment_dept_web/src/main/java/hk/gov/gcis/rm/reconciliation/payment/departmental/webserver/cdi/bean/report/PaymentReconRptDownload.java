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

import java.io.OutputStream;
import java.util.Properties;

import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.file.ReaderUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebConstants;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.WebPropertyNames;
import hk.gov.gcis.rm.reconciliation.utils.FileUtils;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;
//import module package(s) -- END

/**
 * Download payment reconciliation report bean.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/02/07 09:44:55  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@RequestScoped
@Named("gcis_rm_payment_reconciliation_dept_report_paymentReconRptDownload")
public class PaymentReconRptDownload extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getRptName() {
    return m_rptName;
  }

  public void setRptName(String rptName) {
    m_rptName = rptName;
  }

  public String getRptFormat() {
    return m_rptFormat;
  }

  public void setRptFormat(String rptFormat) {
    m_rptFormat = rptFormat;
  }

  public void submit() throws Exception {
    FacesContext facesContext = FacesContext.getCurrentInstance();
    try {
      Properties properties = getRuntimeProperties();

      String rootPath = properties.getProperty(WebPropertyNames.REPORT_ROOT_PATH_PROPERTY);
      String htmlRpt = properties.getProperty(WebPropertyNames.REPORT_HTML_RPT_PROPERTY);
      String xmlData = properties.getProperty(WebPropertyNames.REPORT_XML_DATA_PROPERTY);

      String rptPath = "";

      if (!m_rptFormat.equalsIgnoreCase(WebConstants.HTML_FORMAT) && !m_rptFormat.equalsIgnoreCase(WebConstants.XML_FORMAT)) throw new Exception("Incorrect report format");

      if (StringUtils.contains(m_rptName, StringUtils.INVALID_FILENAME_CHARACTERS)) throw new Exception("Invalid report name");

      if (m_rptFormat.equalsIgnoreCase(WebConstants.HTML_FORMAT))
        rptPath = FileUtils.getFileFullPath(rootPath, htmlRpt, m_rptName + "." + m_rptFormat, true);
      else
        rptPath = FileUtils.getFileFullPath(rootPath, xmlData, m_rptName + "." + m_rptFormat, true);

      HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();

      response.setHeader("Content-Disposition", "attachment; filename=" + m_rptName + "." + m_rptFormat);
      OutputStream toClient = response.getOutputStream();
      toClient.write(ReaderUtils.loadFileToByteArray(rptPath));
      toClient.flush();

      facesContext.responseComplete();
    } catch (Exception e) {
      logError("Exception raised ", e);
      throw e;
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
  private String m_rptName;
  private String m_rptFormat;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
