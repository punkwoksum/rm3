/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.ejb.session;

import static hk.gov.gcis.rm.common.utils.CommonPropertyNames.APP_PROPERTIES_FILENAME;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import hk.gov.gcis.ss.common.utils.SoapUtils;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;
import hk.gov.gcis.rm.payment.datastructure.FiInfo;
import hk.gov.gcis.rm.payment.datastructure.PaymentMethodFiInfo;
import hk.gov.gcis.rm.payment.types.IFiCodes;
import hk.gov.gcis.rm.payment.types.IPaymentMethodCodes;
import hk.gov.gcis.rm.payment.types.ISupportedCardType;
import hk.gov.gcis.rm.payment.types.ILdwSubType;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPayMtd;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrPsdr;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrReconExcpLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.jpa.PrRefundLog;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IFIFileDetailDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt01DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt02DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt03DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt04DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt05DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt06DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt07DAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.report.IPaymentReconRpt08DAO;
import hk.gov.gcis.rm.reconciliation.payment.types.IReportConstants;

/**
 *
 *  Report generator session bean.<br>
 *  <br>
 *  Operation mode: Online<br>
 *  <br>
 *  <h3>Amendment History:</h3>
 *  <p>
 *  <br/>$Log$
 *  <br/>Revision 1.42  2022/05/26 09:00:45  alvis ching
 *  <br/>adapt BCSP LDW content
 *  
 *  <br/>Revision 1.41  2022/01/26 09:00:45  alvis ching
 *  <br/>adapt FPS content
 *  <br/>
 *  <br/>Revision 1.41  2018/04/20 09:47:45  marcus
 *  <br/>rollback content
 *  <br/>
 *  <br/>Revision 1.39  2018/01/17 12:55:49  lawman
 *  <br/>use bytes as return type instead of org.w3c.dom.Document
 *  <br/>
 *  <br/>Revision 1.38  2018/01/12 06:19:04  marcus
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.36  2017/10/27 02:34:29  marcus
 *  <br/>support pps method
 *  <br/>
 *  <br/>Revision 1.35  2017/10/27 01:52:43  marcus
 *  <br/>simplied the code
 *  <br/>
 *  <br/>Revision 1.34  2017/10/26 04:47:36  marcus
 *  <br/>merge IBCMPCardType and IBOCICardType to SupportedCardType
 *  <br/>
 *  <br/>Revision 1.33  2017/10/25 03:04:39  marcus
 *  <br/>support bcmp
 *  <br/>
 *  <br/>Revision 1.32  2017/06/26 08:21:08  marcus
 *  <br/>for BCMP
 *  <br/>
 *  <br/>Revision 1.31  2017/06/16 06:47:03  shing
 *  <br/>fixed javadoc
 *  <br/>
 *  <br/>Revision 1.30  2014/10/29 10:56:04  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.29  2014/09/01 04:25:04  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.28  2014/02/27 09:15:33  kai
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.27  2014/02/26 12:05:10  lawman
 *  <br/>*** empty log message ***
 *  <br/>
 *  <br/>Revision 1.26  2014/02/07 08:45:56  kai
 *  <br/>Updated to using JavaEE 6 technologies.
 *  <br/>
 *  <br/>Revision 1.25  2013/09/06 06:47:25  marcus
 *  <br/>remove max-beans-in-free-pool for performance issue
 *  <br/>
 *  <br/>Revision 1.24  2013/06/19 01:51:07  ericau
 *  <br/>remove coding of SCB and ESD
 *  <br/>
 *  <br/>Revision 1.23  2013/01/25 06:27:51  marcus
 *  <br/>SimpleDateFormat is not thread safe
 *  <br/>
 *  <br/>Revision 1.22  2013/01/02 07:36:52  marcus
 *  <br/>new payment provider
 *  <br/>
 *  <br/>Revision 1.21  2012/12/28 02:37:05  ericau
 *  <br/>enhancement for new FI - BOC
 *  <br/>
 *  <br/>Revision 1.20  2011/08/29 03:19:00  stanley
 *  <br/>move cvs CS branch to HEAD
 *  <br/>
 *  <br/>Revision 1.18.2.8  2009/05/26 02:33:27  stanley
 *  <br/>fix for handling SCBL - VISA and MasterCard commission calculation seperately
 *  <br/>
 *  <br/>Revision 1.18.2.7  2008/02/12 03:20:34  stanley
 *  <br/>Cater round() function for report 08 :
 *  <br/>
 *  <br/>with database mySQL,  return type is java.lang.integer;
 *  <br/>with database oracle,  return type is java.lang.double;
 *  <br/>
 *  <br/>Revision 1.18.2.6  2007/10/04 02:39:02  stanley
 *  <br/>bug-fix: use psdr txn dt on rpt 01
 *  <br/>
 *  <br/>Revision 1.18.2.5  2007/09/11 08:59:29  stanley
 *  <br/>fix: uncomment commission flag
 *  <br/>
 *  <br/>Revision 1.18.2.4  2007/08/27 07:33:48  alexis
 *  <br/>Cater round() function :
 *  <br/>
 *  <br/>with database mySQL,  return type is java.lang.integer;
 *  <br/>with database oracle,  return type is java.lang.double;
 *  <br/>
 *  <br/>Revision 1.18.2.3  2007/07/13 11:02:59  stanley
 *  <br/>fix: use drTranDt
 *  <br/>
 *  <br/>Revision 1.18.2.2  2007/07/10 02:11:34  stanley
 *  <br/>fix: add commission flag
 *  <br/>
 *  <br/>Revision 1.18.2.1  2007/06/15 11:15:11  stanley
 *  <br/>SCB credit card impl.
 *  <br/>
 *  <br/>Revision 1.18  2007/02/15 10:26:07  stanley
 *  <br/>set clusterable to false
 *  <br/>
 *  <br/>Revision 1.17  2007/02/15 04:04:38  stanley
 *  <br/>remove weblogic.cluster xdoclet tag
 *  <br/>
 *  <br/>Revision 1.16  2006/12/27 07:29:41  alexis
 *  <br/>Enable call by reference by default in weblogic 8.x
 *  <br/>
 *  <br/>Revision 1.15  2006/11/10 07:08:14  alexis
 *  <br/>Bug fix: Remove thousand dollar format before parsing the payment amount
 *  <br/>
 *  <br/>Revision 1.14  2006/10/26 07:00:07  alexis
 *  <br/>change JNDI name
 *  <br/>
 *  <br/>Revision 1.13  2006/10/24 10:46:54  alexis
 *  <br/>Bug fix: Fix commission rate calculation for percentage case
 *  <br/>
 *  <br/>Revision 1.12  2006/10/05 02:39:10  alexis
 *  <br/>Use merchant ID rather than application ID and branch code
 *  <br/>
 *  <br/>Revision 1.11  2006/09/06 10:58:31  alexis
 *  <br/>bug fix
 *  <br/>
 *  <br/>Revision 1.10  2006/09/05 07:19:34  alexis
 *  <br/>Payment method and fi are retrieved from table rather than hardcode in report and manual reconciliation parameter screens
 *  <br/>
 *  <br/>Revision 1.9  2006/08/30 03:08:14  alexis
 *  <br/>Add report rptrecon-r06
 *  <br/>
 *  <br/>Revision 1.8  2006/08/02 02:47:05  alexis
 *  <br/>Bug fix : Keep the payment method entries in the commission charge report when no transaction for commission charge computation
 *  <br/>
 *  <br/>Revision 1.7  2006/07/19 03:57:48  alexis
 *  <br/>Remove setRptDate() javascript. Report generation date is stored in xml
 *  <br/>
 *  <br/>Revision 1.6  2006/07/11 11:31:24  alexis
 *  <br/>Modify javadoc comment
 *  <br/>
 *  <br/>Revision 1.5  2006/07/05 10:31:44  stanley
 *  <br/>remove print stacktrace on exception
 *  <br/>
 *  <br/>Revision 1.4  2006/07/03 02:32:32  alexis
 *  <br/>Bug Fix
 *  <br/>
 *  <br/>Revision 1.3  2006/06/27 12:53:08  alexis
 *  <br/>Code revised
 *  <br/>
 *  <br/>Revision 1.2  2006/06/08 10:19:30  alexis
 *  <br/>Revise Payment Recon Source
 *  <br/>
 *  <br/>
 *  <br/>
 *  </p>
 *  <br>
 *  <br>
 *  @version $Revision$<br>
 *  <br>
 *  <br>
 */
@Stateless(name="ReportGeneratorSessionEJB")
@PermitAll
public class ReportGeneratorSessionEJB extends EJBBase implements ILocalReportGeneratorSession, IReportGeneratorSession {

	private Properties     runtimeProperties;

	private final static char   CONSTANT_Y             = 'Y';
	private final static char   CONSTANT_N             = 'N';
	private final static String CONSTANT_YES           = "Yes";
	private final static String CONSTANT_NO            = "No";

	private final static String BUREAU_DEPT            = "BD";
	private final static String PAYMENT_SERVER         = "PS";
	private final static String FINANCIAL_INSTITUTION  = "FI";

	private final static String DEFAULT_ENCODING       = "utf-8";

	private final static String SHORT_DATE_FORMAT = "dd/MM/yyyy";
	private final static String LONG_DATE_FORMAT  = "dd/MM/yyyy HH:mm:ss";
	private final DateFormat shortDateFormatter = new SimpleDateFormat(SHORT_DATE_FORMAT);
	private final DateFormat longDateFormatter  = new SimpleDateFormat(LONG_DATE_FORMAT);
	
	private final static String DEFAULT_BCMP_VISA_PAYMENT_METHOD_NAME = "BOCHK - Visa";
	private final static String DEFAULT_BCMP_MASTERCARD_PAYMENT_METHOD_NAME = "BOCHK - Mastercard";
	private final static String DEFAULT_BCMP_JCB_PAYMENT_METHOD_NAME = "BOCHK - JCB";
	private final static String DEFAULT_BCMP_UNIONPAY_PAYMENT_METHOD_NAME = "BOCHK - UnionPay";

	private final static String DEFAULT_BCSP_ALIPAY_PAYMENT_METHOD_NAME = "LDW - AliPay";
	private final static String DEFAULT_BCSP_WECHATPAY_PAYMENT_METHOD_NAME = "LDW - WeChatPay";
	private final static String DEFAULT_BCSP_UNIONPAY_PAYMENT_METHOD_NAME = "LDW - UnionPay";
	
			
	@Inject
	private IFIFileDetailDAO fIFileDetailDAO;

	@Inject
	private IPaymentReconRpt01DAO paymentReconRpt01DAO;

	@Inject
	private IPaymentReconRpt02DAO paymentReconRpt02DAO;

	@Inject
	private IPaymentReconRpt03DAO paymentReconRpt03DAO;

	@Inject
	private IPaymentReconRpt04DAO paymentReconRpt04DAO;

	@Inject
	private IPaymentReconRpt05DAO paymentReconRpt05DAO;

	@Inject
	private IPaymentReconRpt06DAO paymentReconRpt06DAO;

	@Inject
	private IPaymentReconRpt07DAO paymentReconRpt07DAO;

	@Inject
	private IPaymentReconRpt08DAO paymentReconRpt08DAO;

	@Resource(name=APP_PROPERTIES_FILENAME)
	private String m_appPropertiesFilename = "/config/reconciliation/payment/departmental/paymentrecon_dept_app.properties";

	/**
	 * Load the necessary properties used in report generation.
	 *
	 * @throws Exception Occurs when properties cannot be loaded.
	 */
	@PostConstruct
	private void pc() {
		try
		{
			runtimeProperties = getRuntimeProperties();
			paymentReconRpt01DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt02DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt03DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt04DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt05DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt06DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt07DAO.setRuntimeProperties(runtimeProperties);
			paymentReconRpt08DAO.setRuntimeProperties(runtimeProperties);
			fIFileDetailDAO.setRuntimeProperties(runtimeProperties);
		}
		catch (RuntimeException e)
		{
			logError("Runtime exception raised in pc", e);
			throw e;
		}
		catch (Exception e)
		{
			logError("General exception raised in pc", e);
			throw new RuntimeException(e);
		}
	}

	/**
	 * Generate payment recon report (rpt01) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt01).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt01Report(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Criteria criteria) throws Exception {
		try
		{
			int grandTotalNumOfTxn = 0;
			long grandTotalPaymentAmount = 0;

			//before dept business day cutoff
//			List<PrPsdr> reconciledTxnBeforeDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndBeforeDeptBusDayTxn(criteria);
			List<Object[]> reconciledTxnBeforeDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndBeforeDeptBusDayTxn(criteria);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff beforeDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff();

			long totalPaymentAmount = 0;

			if (reconciledTxnBeforeDeptBusDay != null && !reconciledTxnBeforeDeptBusDay.isEmpty()) {

				for (int i=0; i <reconciledTxnBeforeDeptBusDay.size(); i++) {
//					PrPsdr psdr = reconciledTxnBeforeDeptBusDay.get(i);
					Object[] details = reconciledTxnBeforeDeptBusDay.get(i);
					PrPsdr psdr = (PrPsdr) details[0];
					String ldwGatewayMerchantID = (String) details[1];
					String ldwOperatorTranId = (String) details[2];
					
					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail();
                    detail.setAppRefNo((psdr.getAppRefId() == null) ? "" : psdr.getAppRefId());
                    detail.setFiLinkKey((psdr.getFiLinkKey() == null) ? "" : psdr.getFiLinkKey());
                    detail.setFiTraceKey((psdr.getFiTraceKey() == null) ? "" : psdr.getFiTraceKey());
                    detail.setPaymentId((psdr.getPaymentId() == null) ? "" : psdr.getPaymentId());
                    detail.setTxnDateTime(longDateFormatter.format(psdr.getDrTranDt()));
                    detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(psdr.getPaymentAmt()));
                    detail.setDeptBusDay(shortDateFormatter.format(psdr.getDeptBusDate()));
                    detail.setCustomerId("");
                    detail.setLdwGatewayMerchantId(ldwGatewayMerchantID);
                    detail.setLdwOperatorTranId(ldwOperatorTranId);
					
					beforeDeptBusDayCutoff.getDetailList().add(detail);

					totalPaymentAmount += psdr.getPaymentAmt();

				}
			}

			grandTotalNumOfTxn      += (reconciledTxnBeforeDeptBusDay == null) ? 0 : reconciledTxnBeforeDeptBusDay.size();
			grandTotalPaymentAmount += totalPaymentAmount;

            beforeDeptBusDayCutoff.setTotalNumOfTxn(reconciledTxnBeforeDeptBusDay == null ? "0" : String.valueOf(reconciledTxnBeforeDeptBusDay.size()));
            beforeDeptBusDayCutoff.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));

			//within dept business day cutoff
//			List<PrPsdr> reconciledTxnWithinDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndWithinDeptBusDayTxn(criteria);
			List<Object[]> reconciledTxnWithinDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndWithinDeptBusDayTxn(criteria);
			
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff withinDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff();

			totalPaymentAmount = 0;

			if (reconciledTxnWithinDeptBusDay != null && !reconciledTxnWithinDeptBusDay.isEmpty()) {

				for (int i=0; i <reconciledTxnWithinDeptBusDay.size(); i++) {
//					PrPsdr psdr = reconciledTxnWithinDeptBusDay.get(i);
					Object[] details = reconciledTxnWithinDeptBusDay.get(i);
					PrPsdr psdr = (PrPsdr) details[0];
					String ldwGatewayMerchantID = (String) details[1];
					String ldwOperatorTranId = (String) details[2];

                    hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail detail =
                            new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail();
                    detail.setAppRefNo((psdr.getAppRefId() == null) ? "" : psdr.getAppRefId());
                    detail.setFiLinkKey((psdr.getFiLinkKey() == null) ? "" : psdr.getFiLinkKey());
                    detail.setFiTraceKey((psdr.getFiTraceKey() == null) ? "" : psdr.getFiTraceKey());
                    detail.setPaymentId((psdr.getPaymentId() == null) ? "" : psdr.getPaymentId());
                    detail.setTxnDateTime(longDateFormatter.format(psdr.getDrTranDt()));
                    detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(psdr.getPaymentAmt()));
                    detail.setDeptBusDay(shortDateFormatter.format(psdr.getDeptBusDate()));
                    detail.setCustomerId("");
                    detail.setLdwGatewayMerchantId(ldwGatewayMerchantID);
                    detail.setLdwOperatorTranId(ldwOperatorTranId);
					
					withinDeptBusDayCutoff.getDetailList().add(detail);

					totalPaymentAmount += psdr.getPaymentAmt();
				}
			}
			grandTotalNumOfTxn      += (reconciledTxnWithinDeptBusDay == null) ? 0 : reconciledTxnWithinDeptBusDay.size();
			grandTotalPaymentAmount += totalPaymentAmount;

            withinDeptBusDayCutoff.setTotalNumOfTxn(reconciledTxnWithinDeptBusDay == null ? "0" : String.valueOf(reconciledTxnWithinDeptBusDay.size()));
			withinDeptBusDayCutoff.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));

			//after dept business day cutoff
//			List<PrPsdr> reconciledTxnAfterDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndAfterDeptBusDayTxn(criteria);
			List<Object[]> reconciledTxnAfterDeptBusDay = paymentReconRpt01DAO.getCurrentDayCreditedAndAfterDeptBusDayTxn(criteria);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff afterDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.DeptBusDayCutoff();

			totalPaymentAmount = 0;

			if (reconciledTxnAfterDeptBusDay != null && !reconciledTxnAfterDeptBusDay.isEmpty()) {

				for (int i=0; i <reconciledTxnAfterDeptBusDay.size(); i++) {
//					PrPsdr psdr = reconciledTxnAfterDeptBusDay.get(i);
					Object[] details = reconciledTxnAfterDeptBusDay.get(i);
					PrPsdr psdr = (PrPsdr) details[0];
					String ldwGatewayMerchantID = (String) details[1];
					String ldwOperatorTranId = (String) details[2];
					
					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Detail();
					detail.setAppRefNo ( (psdr.getAppRefId() == null) ? "" : psdr.getAppRefId() );
					detail.setFiLinkKey ( (psdr.getFiLinkKey() == null) ? "" : psdr.getFiLinkKey() );
					detail.setFiTraceKey( (psdr.getFiTraceKey() == null) ? "" : psdr.getFiTraceKey() );
					detail.setPaymentId( (psdr.getPaymentId() == null) ? "" : psdr.getPaymentId() );
                    detail.setTxnDateTime(longDateFormatter.format(psdr.getDrTranDt()));
                    detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(psdr.getPaymentAmt()));
                    detail.setDeptBusDay(shortDateFormatter.format(psdr.getDeptBusDate()));
					detail.setCustomerId( "" );
					detail.setLdwGatewayMerchantId(ldwGatewayMerchantID);
					detail.setLdwOperatorTranId(ldwOperatorTranId);
					
					afterDeptBusDayCutoff.getDetailList().add(detail);

					totalPaymentAmount += psdr.getPaymentAmt();
				}
			}

			grandTotalNumOfTxn      += (reconciledTxnAfterDeptBusDay == null) ? 0 : reconciledTxnAfterDeptBusDay.size();
			grandTotalPaymentAmount += totalPaymentAmount;

            afterDeptBusDayCutoff.setTotalNumOfTxn(reconciledTxnAfterDeptBusDay == null ? "0" : String.valueOf(reconciledTxnAfterDeptBusDay.size()));
			afterDeptBusDayCutoff.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));

			//Build report object
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Summary();
			summary.setBeforeDeptBusDayCutoff(beforeDeptBusDayCutoff);
			summary.setWithinDeptBusDayCutoff(withinDeptBusDayCutoff);
			summary.setAfterDeptBusDayCutoff(afterDeptBusDayCutoff);
            summary.setGrandTotalNumOfTxn(String.valueOf(grandTotalNumOfTxn));
            summary.setGrandTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(grandTotalPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.Result();
			result.setSummary(summary);

            hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.PaymentReconRpt report = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON01_ID);
			report.setName(IReportConstants.RPTRECON01_NAME);
            report.setRptGenDateTime( longDateFormatter.format(new Date()) );
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01.PaymentReconRpt.class);

		} catch (Exception ex) {

			logError("Exception caught at generatePaymentReconRpt01Report()", ex);
			throw ex;
		}
	}

	/**
	 * Generate payment recon report (rpt02) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt02).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt02Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Criteria criteria) throws Exception {
		try
		{
			long totalNumOfTxnForCurrentDayCreditedPayment = 0;
			long totalPaymentAmountForCurrentDayCreditedPayment = 0;

			Number[] currentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount =
					paymentReconRpt02DAO.getCurrentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount(criteria);

			Number[] currentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount =
					paymentReconRpt02DAO.getCurrentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(criteria);

			Number[] currentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount =
					paymentReconRpt02DAO.getCurrentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount(criteria);

			Number[] erroneousTxnCountTotalAmount =
					paymentReconRpt02DAO.getErroneousTxnCountTotalAmount(criteria);

			Number[] prevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount =
					paymentReconRpt02DAO.getPrevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount(criteria);

			Number[] notCreditedAndWithinDeptBusDayTxnCountTotalAmount =
					paymentReconRpt02DAO.getNotCreditedAndWithinDeptBusDayTxnCountTotalAmount(criteria);


			//A. Current Day Credited - Before Dept BusDay Cutoff
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff beforeDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff();

			long totalNumOfTxn = (currentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount[0] == null) ?
					0 : currentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount[0].intValue();

			totalNumOfTxnForCurrentDayCreditedPayment += totalNumOfTxn;

			long totalPaymentAmount = (currentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount[1] == null) ?
					0 : currentDayCreditedAndBeforeDeptBusDayTxnCountTotalAmount[1].longValue();

			totalPaymentAmountForCurrentDayCreditedPayment += totalPaymentAmount;

            beforeDeptBusDayCutoff.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            beforeDeptBusDayCutoff.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			//B. Current Day Credited - Within Dept BusDay Cutoff
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff withinDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff();

			totalNumOfTxn = (currentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[0] == null) ?
					0 : currentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[0].intValue();

			totalNumOfTxnForCurrentDayCreditedPayment += totalNumOfTxn;

			totalPaymentAmount = (currentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[1] == null) ?
					0 : currentDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[1].longValue();

			totalPaymentAmountForCurrentDayCreditedPayment += totalPaymentAmount;

            withinDeptBusDayCutoff.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            withinDeptBusDayCutoff.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			//C. Current Day Credited - After Dept BusDay Cutoff
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff afterDeptBusDayCutoff = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff();
			totalNumOfTxn = (currentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount[0] == null) ?
					0 : currentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount[0].intValue();

			totalNumOfTxnForCurrentDayCreditedPayment += totalNumOfTxn;

			totalPaymentAmount = (currentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount[1] == null) ?
					0 : currentDayCreditedAndAfterDeptBusDayTxnCountTotalAmount[1].longValue();

			totalPaymentAmountForCurrentDayCreditedPayment += totalPaymentAmount;

            afterDeptBusDayCutoff.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            afterDeptBusDayCutoff.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			//D. Erroneous Payment
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.ErroneousPayment erroneousPayment = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.ErroneousPayment();

			totalNumOfTxn = (erroneousTxnCountTotalAmount[0] == null) ?
					0 : erroneousTxnCountTotalAmount[0].intValue();

			totalNumOfTxnForCurrentDayCreditedPayment += totalNumOfTxn;

			totalPaymentAmount = (erroneousTxnCountTotalAmount[1] == null) ?
					0 : erroneousTxnCountTotalAmount[1].longValue();

			totalPaymentAmountForCurrentDayCreditedPayment += totalPaymentAmount;

            erroneousPayment.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            erroneousPayment.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.CurrentDateCredited    currentDateCredited    = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.CurrentDateCredited();
			currentDateCredited.setBeforeDeptBusDayCutoff( beforeDeptBusDayCutoff );
			currentDateCredited.setWithinDeptBusDayCutoff( withinDeptBusDayCutoff );
			currentDateCredited.setAfterDeptBusDayCutoff( afterDeptBusDayCutoff );
			currentDateCredited.setErroneousPayment( erroneousPayment );
            currentDateCredited.setGrandTotalNumOfTxn(String.valueOf(totalNumOfTxnForCurrentDayCreditedPayment));
            currentDateCredited.setGrandTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmountForCurrentDayCreditedPayment) );

			//E. Prev Day Credited - Within Dept BusDay Cutoff
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff withinDeptBusDayCutoff2 = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff();

			totalNumOfTxn = (prevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[0] == null) ?
					0 : prevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[0].intValue();

			totalPaymentAmount = (prevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[1] == null) ?
					0 : prevDayCreditedAndWithinDeptBusDayTxnCountTotalAmount[1].longValue();

            withinDeptBusDayCutoff2.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            withinDeptBusDayCutoff2.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PrevDateCredited prevDateCredited = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PrevDateCredited();
			prevDateCredited.setWithinDeptBusDayCutoff(withinDeptBusDayCutoff2);
            prevDateCredited.setGrandTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            prevDateCredited.setGrandTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			//F. Not Credited - Within Dept BusDay Cutoff
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff withinDeptBusDayCutoff3 = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.DeptBusDayCutoff();
			totalNumOfTxn = (notCreditedAndWithinDeptBusDayTxnCountTotalAmount[0] == null) ?
					0 : notCreditedAndWithinDeptBusDayTxnCountTotalAmount[0].intValue();

			totalPaymentAmount = (notCreditedAndWithinDeptBusDayTxnCountTotalAmount[1] == null) ?
					0 : notCreditedAndWithinDeptBusDayTxnCountTotalAmount[1].longValue();

            withinDeptBusDayCutoff3.setTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            withinDeptBusDayCutoff3.setTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PaymentNotCredited paymentNotCredited = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PaymentNotCredited();
			paymentNotCredited.setWithinDeptBusDayCutoff(withinDeptBusDayCutoff3);
            paymentNotCredited.setGrandTotalNumOfTxn(String.valueOf(totalNumOfTxn));
            paymentNotCredited.setGrandTotalPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.Result();
			result.setCurrentDateCredited( currentDateCredited );
			result.setPrevDateCredited( prevDateCredited );
			result.setPaymentNotCredited( paymentNotCredited );

            hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PaymentReconRpt report = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON02_ID);
            report.setName(IReportConstants.RPTRECON02_NAME);
            report.setRptGenDateTime( longDateFormatter.format(new Date()) );
            report.setCriteria(criteria);
            report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt02.PaymentReconRpt.class);

		} catch (Exception ex) {
			logError("Exception caught at generatePaymentReconRpt02Report()", ex);
			throw ex;
		}
	}

	/**
	 * Generate payment recon report (rpt03) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt03).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt03Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria) throws Exception {
		try
		{
			//get commission charge scheme
			List<PrPayMtd> commissionChargeSchemeList = paymentReconRpt03DAO.getCommissionChargeScheme(criteria);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Summary();

			int grandTotalNumOfTxn = 0;
			long grandTotalPaymentAmount = 0;
			long grandTotalCommissionCharge = 0;

			//get commission charge details
			if (commissionChargeSchemeList != null) {
				for (int i=0; i<commissionChargeSchemeList.size(); i++) {

					PrPayMtd payMtd = commissionChargeSchemeList.get(i);

					// for BOCI payment method
					if (IFiCodes.BOCI.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_02.equals(payMtd.getPaymentMtdCode()) ) {

						String paymentMtdNameVISA = ""; // "BOCHK - VC";
						String paymentMtdNameMasterCard = ""; //"BOCHK - MC";

						List<String> allPrPaymentMtdNameList = paymentReconRpt03DAO.getPrPaymentMtdNameByCardType( payMtd.getFiCode(), payMtd.getPaymentMtdCode(), ISupportedCardType.VISA  );
						if (allPrPaymentMtdNameList != null && !allPrPaymentMtdNameList.isEmpty()) {
							paymentMtdNameVISA = allPrPaymentMtdNameList.get(0);
						}

						allPrPaymentMtdNameList = paymentReconRpt03DAO.getPrPaymentMtdNameByCardType( payMtd.getFiCode(), payMtd.getPaymentMtdCode(), ISupportedCardType.MASTERCARD );
						if (allPrPaymentMtdNameList != null && !allPrPaymentMtdNameList.isEmpty()) {
							paymentMtdNameMasterCard = allPrPaymentMtdNameList.get(0);
						}

						/* calculation for Visa */
						Report03Detail visaDetail =this.getCommReportDetail( paymentMtdNameVISA, ISupportedCardType.VISA, criteria, payMtd,true);
						if(visaDetail!=null){
							summary.getDetailList().add(visaDetail.getDetail());
							grandTotalNumOfTxn += visaDetail.getTotalNumOfTxn();
							grandTotalPaymentAmount += visaDetail.getTotalPaymentAmount();
							grandTotalCommissionCharge += visaDetail.getTotalCommissionCharge();	
						}
  

						/* calculation for MasterCard */
						Report03Detail masterCardDetail = this.getCommReportDetail(paymentMtdNameMasterCard,
								ISupportedCardType.MASTERCARD, criteria, payMtd, true);
						if (masterCardDetail != null) {
							summary.getDetailList().add(masterCardDetail.getDetail());
							grandTotalNumOfTxn += masterCardDetail.getTotalNumOfTxn();
							grandTotalPaymentAmount += masterCardDetail.getTotalPaymentAmount();
							grandTotalCommissionCharge += masterCardDetail.getTotalCommissionCharge();
						}
  
						// end for BOCI payment method
						
					}else if (IFiCodes.BCMP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_02.equals(payMtd.getPaymentMtdCode()) ) {
						//BCMP
						String paymentMtdNameVISA = runtimeProperties.getProperty(AppPropertyNames.BCMP_VISA_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_VISA_PAYMENT_METHOD_NAME);
			            String paymentMtdNameMasterCard = runtimeProperties.getProperty(AppPropertyNames.BCMP_MASTERCARD_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_MASTERCARD_PAYMENT_METHOD_NAME);
						String paymentMtdNameJCB = runtimeProperties.getProperty(AppPropertyNames.BCMP_JCB_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_JCB_PAYMENT_METHOD_NAME);
						
						/* calculation for JCB */ 
						Report03Detail jcbCardDetail = this.getCommReportDetail(paymentMtdNameJCB,
								ISupportedCardType.JCB, criteria, payMtd, false);
						if (jcbCardDetail != null) {
							summary.getDetailList().add(jcbCardDetail.getDetail());
						}
 						 
						/* calculation for MasterCard */
						Report03Detail masterCardDetail = this.getCommReportDetail(paymentMtdNameMasterCard,
								ISupportedCardType.MASTERCARD, criteria, payMtd, false);
						if (masterCardDetail != null) {
							summary.getDetailList().add(masterCardDetail.getDetail());
						}

						/* calculation for VISA */
						Report03Detail visaCardDetail = this.getCommReportDetail(paymentMtdNameVISA,
								ISupportedCardType.VISA, criteria, payMtd, false);
						if (visaCardDetail != null) {
							summary.getDetailList().add(visaCardDetail.getDetail());
						}

						// calculation for commission charge in JCB / Visa / MasterCard group 
						List<Object[]> commissionChargeDetail = paymentReconRpt03DAO.calculateTotalCommissionCharge(criteria, payMtd.getPaymentMtdCode(),
								payMtd.getCommChargeScheme());
	
						int totalNumOfTxnAllCreditCards = 0;
						long totalPaymentAmountAllCreditCards = 0;
						long totalCommissionCharge = 0;
						
						if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
                            for (Object[] details : commissionChargeDetail) {
                                if (details[0] != null)
                                    totalNumOfTxnAllCreditCards += ((Number) details[0]).intValue();
                                if (details[1] != null)
                                    totalPaymentAmountAllCreditCards += (Long) details[1];

                                if (details[2] != null) {
                                    if (details[2] instanceof Long longValue) {
                                        totalCommissionCharge += longValue;
                                        
                                    } else if (details[2] instanceof Double doubleValue) {
                                        totalCommissionCharge += Math.round(doubleValue);
                                        
                                    } else if (details[2] instanceof BigDecimal bigDecimalValue) {
                                        totalCommissionCharge += Math.round(bigDecimalValue.doubleValue());
                                    }
                                }
                            }
						}

						grandTotalNumOfTxn += totalNumOfTxnAllCreditCards;
						grandTotalPaymentAmount += totalPaymentAmountAllCreditCards;
						grandTotalCommissionCharge += totalCommissionCharge;
 
						// end for BCMP payment method
					} else if (IFiCodes.BCMP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_03.equals(payMtd.getPaymentMtdCode()) ) {
			            String paymentMtdNameUnionPay = runtimeProperties.getProperty(AppPropertyNames.BCMP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_UNIONPAY_PAYMENT_METHOD_NAME);

						/* calculation for UnionPay */ 
						Report03Detail unionPayDetail = this.getCommReportDetail(paymentMtdNameUnionPay,
								ISupportedCardType.UNIONPAY, criteria, payMtd, true);
						if (unionPayDetail != null) {
							summary.getDetailList().add(unionPayDetail.getDetail());
							grandTotalNumOfTxn += unionPayDetail.getTotalNumOfTxn();
							grandTotalPaymentAmount += unionPayDetail.getTotalPaymentAmount();
							grandTotalCommissionCharge += unionPayDetail.getTotalCommissionCharge();
						}
			        // end for BCFP payment method    
					}else if (IFiCodes.BCFP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_04.equals(payMtd.getPaymentMtdCode()) ) 
					{
						/* calculation for MasterCard */
						Report03Detail bcfpDetail = this.getCommReportDetail(payMtd.getPaymentMtdName(),null, criteria, payMtd, true);
						if (bcfpDetail != null) {
							summary.getDetailList().add(bcfpDetail.getDetail());
							grandTotalNumOfTxn += bcfpDetail.getTotalNumOfTxn();
							grandTotalPaymentAmount += bcfpDetail.getTotalPaymentAmount();
							grandTotalCommissionCharge += bcfpDetail.getTotalCommissionCharge();
						}
					}else if (IFiCodes.BCSP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_05.equals(payMtd.getPaymentMtdCode()) ) {
						//BCSP
						String paymentMtdNameAlipay = runtimeProperties.getProperty(AppPropertyNames.BCSP_ALIPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_ALIPAY_PAYMENT_METHOD_NAME);
			            String paymentMtdNameWeChatPay = runtimeProperties.getProperty(AppPropertyNames.BCSP_WECHATPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_WECHATPAY_PAYMENT_METHOD_NAME);
						String paymentMtdNameUnionPay = runtimeProperties.getProperty(AppPropertyNames.BCSP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_UNIONPAY_PAYMENT_METHOD_NAME);
						
						/* calculation for Alipay */ 
						Report03Detail alipayDetail = this.getLDWCommReportDetail(paymentMtdNameAlipay,ILdwSubType.ALIPAY, criteria, payMtd, true);
						if (alipayDetail != null) {
							summary.getDetailList().add(alipayDetail.getDetail());
						}
 						 
						/* calculation for WeChatPay */
						Report03Detail wechatpayDetail = this.getLDWCommReportDetail(paymentMtdNameWeChatPay,ILdwSubType.WECHATPAY, criteria, payMtd, true);
						if (wechatpayDetail != null) {
							summary.getDetailList().add(wechatpayDetail.getDetail());
						}

						/* calculation for UnionPay */
						Report03Detail unionPayDetail = this.getLDWCommReportDetail(paymentMtdNameUnionPay,ILdwSubType.UNIONPAY, criteria, payMtd, true);
						if (unionPayDetail != null) {
							summary.getDetailList().add(unionPayDetail.getDetail());
						}

						// calculation for commission charge in LDW group 
						grandTotalNumOfTxn += alipayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += alipayDetail.getTotalPaymentAmount();
						grandTotalCommissionCharge += alipayDetail.getTotalCommissionCharge();	
						
						grandTotalNumOfTxn += wechatpayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += wechatpayDetail.getTotalPaymentAmount();
						grandTotalCommissionCharge += wechatpayDetail.getTotalCommissionCharge();	
						
						grandTotalNumOfTxn += unionPayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += unionPayDetail.getTotalPaymentAmount();
						grandTotalCommissionCharge += unionPayDetail.getTotalCommissionCharge();
						
						
//						List<Object[]> commissionChargeDetail = paymentReconRpt03DAO.calculateBCSPLdwTotalCommissionCharge(criteria, payMtd.getPaymentMtdCode(), 
//							payMtd.getCommChargeScheme().charValue());
//	
//						int totalNumOfTxnAllCreditCards           = 0;
//						int totalPaymentAmountAllCreditCards      = 0;
//						int totalCommissionCharge   = 0;	
//						
//						if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
//							for (int j=0; j <commissionChargeDetail.size(); j++) {				
//								Object[] details = (Object[])commissionChargeDetail.get(j);
//								
//								if (details[0] != null) totalNumOfTxnAllCreditCards            += ((Long)details[0]).intValue();	
//								if (details[1] != null) totalPaymentAmountAllCreditCards        += ((Long)details[1]).intValue();	
//								
//								if (details[2] != null) {
//									if (details[2] instanceof Long) {
//										 totalCommissionCharge   += ((Long)details[2]).intValue();	
//									} else if (details[2] instanceof Double) {
//										 totalCommissionCharge   += (int)((Double)details[2]).doubleValue();
//										 totalCommissionCharge   += Math.round(((Double)details[2]).doubleValue());
//									}
//								}
//							}
//						}
//
//						grandTotalNumOfTxn += totalNumOfTxnAllCreditCards;
//						grandTotalPaymentAmount += totalPaymentAmountAllCreditCards;
//						grandTotalCommissionCharge += 100 * parseDouble( PaymentAmountFormatter.getDisplayFormat(totalCommissionCharge) );
 
						// end for BCSP payment method
					} else{
						Report03Detail otherDetail = this.getCommReportDetail(payMtd.getPaymentMtdName(), null,
								criteria, payMtd, true);
						if (otherDetail != null) {
							summary.getDetailList().add(otherDetail.getDetail());
							grandTotalNumOfTxn += otherDetail.getTotalNumOfTxn();
							grandTotalPaymentAmount += otherDetail.getTotalPaymentAmount();
							grandTotalCommissionCharge += otherDetail.getTotalCommissionCharge();
						}
					}
				} /* for all payment method */

			}

            summary.setTotalNumOfTxn(String.valueOf(grandTotalNumOfTxn));
            summary.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(grandTotalPaymentAmount));
            summary.setTotalCommissionCharge(PaymentAmountFormatter.getDisplayFormat(grandTotalCommissionCharge));

			//Build report object
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON03_ID);
			report.setName(IReportConstants.RPTRECON03_NAME);
            report.setRptGenDateTime( longDateFormatter.format(new Date()) );
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.PaymentReconRpt.class);
            
		} catch (Exception ex) {
			logError("Exception caught at generatePaymentReconRpt03Report()", ex);
			throw ex;
		}
	}

	/**
	 * Generate payment recon report (rpt04) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt04).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt04Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Criteria criteria) throws Exception {
		try
		{
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Summary();

			int totalNumOfErroneousTxn = 0;
			long totalErroneousPaymentAmount = 0;

//			List<PrReconExcpLog> erroneousTxnList = paymentReconRpt04DAO.getErroneousTxn(criteria);
			List<Object[]> erroneousTxnList = paymentReconRpt04DAO.getErroneousTxn(criteria);
			
			if (erroneousTxnList != null && !erroneousTxnList.isEmpty()) {

				for (int i=0; i <erroneousTxnList.size(); i++) 
				{
//					PrReconExcpLog reconExcpLog = (PrReconExcpLog)erroneousTxnList.get(i);
					
					Object[] details = erroneousTxnList.get(i);
					PrReconExcpLog reconExcpLog = (PrReconExcpLog) details[0];
					String ldwOperatorTranId = (String) details[1];
					
					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Detail();
					detail.setFiLinkKey( reconExcpLog.getFiLinkKey() );
					if (reconExcpLog.getFiPaymentAmt() != null)
                        detail.setPaymentAmount( PaymentAmountFormatter.getDisplayFormat(reconExcpLog.getFiPaymentAmt()) );
                    else
                        detail.setPaymentAmount("");
                    
					detail.setFiTraceKey( reconExcpLog.getFiTraceKey() == null ? "" : reconExcpLog.getFiTraceKey() );
                    
					if (reconExcpLog.getSettlementDate() != null)
                        detail.setFiBusDay( shortDateFormatter.format(reconExcpLog.getSettlementDate()) );
                    else
                        detail.setFiBusDay("");
                    
					detail.setAppRefNo( reconExcpLog.getAppRefId() == null ? "" : reconExcpLog.getAppRefId() );
					detail.setLdwOperatorTranId(ldwOperatorTranId);
					
					summary.getDetailList().add(detail);

					totalErroneousPaymentAmount +=
							(reconExcpLog.getFiPaymentAmt() == null) ? 0 : reconExcpLog.getFiPaymentAmt();


				}
				totalNumOfErroneousTxn      = erroneousTxnList.size();
			}

			//Build report object
            summary.setErrPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalErroneousPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON04_ID);
			report.setName(IReportConstants.RPTRECON04_NAME);
			report.setRptGenDateTime(longDateFormatter.format(new Date()));
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt04.PaymentReconRpt.class);

		} catch (Exception ex) {
			logError("Exception caught at generatePaymentReconRpt04Report()", ex);
			throw ex;
		}
	}

	/**
	 * Generate payment recon report (rpt05) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt05).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt05Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Criteria criteria) throws Exception {
		try
		{
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Summary();

			int totalNumOfManualReconciliedTxn = 0;
			long totalManualReconciliedPaymentAmount = 0;

//			List<PrReconExcpLog> manualReconciliedTxnList = paymentReconRpt05DAO.getManualReconciliedTxn(criteria);
			List<Object[]> manualReconciliedTxnList = paymentReconRpt05DAO.getManualReconciliedTxn(criteria);

			if (manualReconciliedTxnList != null && !manualReconciliedTxnList.isEmpty()) {

				for (int i=0; i <manualReconciliedTxnList.size(); i++) 
				{
//					PrReconExcpLog reconExcpLog = manualReconciliedTxnList.get(i);
					Object[] details = manualReconciliedTxnList.get(i);
					PrReconExcpLog reconExcpLog = (PrReconExcpLog) details[0];
					String ldwOperatorTranId = (String) details[1];
					
					
					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Detail();
					detail.setFiLinkKey( reconExcpLog.getFiLinkKey() );
					if (reconExcpLog.getFiPaymentAmt() != null)
						detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(reconExcpLog.getFiPaymentAmt()));

					detail.setFiTraceKey( reconExcpLog.getFiTraceKey() == null ? "" : reconExcpLog.getFiTraceKey() );
					
					detail.setLdwOperatorTranId(ldwOperatorTranId);
					
					detail.setAppRefNo( reconExcpLog.getAppRefId() == null ? "" : reconExcpLog.getAppRefId() );
					if (reconExcpLog.getSettlementDate() != null)
						detail.setFiBusDay(Instant.ofEpochMilli(reconExcpLog.getSettlementDate().getTime()).atZone(ZoneId.systemDefault()).toLocalDate());

					Character refundByBD = reconExcpLog.getRefundByBD();
					if (refundByBD == null) {
						refundByBD = CONSTANT_N;
					}
					Character commissionFlag = reconExcpLog.getCommissionFlag();
					if (commissionFlag == null) {
						commissionFlag = CONSTANT_N;
					}
					detail.setRefundByBD(refundByBD == CONSTANT_Y ? CONSTANT_YES : CONSTANT_NO);
					detail.setCommissionFlag(commissionFlag == CONSTANT_Y ? CONSTANT_YES : CONSTANT_NO);

					String errorParty = reconExcpLog.getErrorParty();
					errorParty = (errorParty == null) ? "" : errorParty.trim();
                    detail.setBdError(BUREAU_DEPT.equals(errorParty) ? CONSTANT_YES : CONSTANT_NO);
                    detail.setPsError(PAYMENT_SERVER.equals(errorParty) ? CONSTANT_YES : CONSTANT_NO);
                    detail.setFiError(FINANCIAL_INSTITUTION.equals(errorParty) ? CONSTANT_YES : CONSTANT_NO);

					if ( reconExcpLog.getRemarks() == null ) {
						detail.setRemark( "" );
					}
					else {
						detail.setRemark(new String(reconExcpLog.getRemarks(), DEFAULT_ENCODING));
					}
					if ( reconExcpLog.getFiTranDt() != null ) {
						detail.setTxDate(longDateFormatter.format(reconExcpLog.getFiTranDt()));
					}
                    
					if ( reconExcpLog.getManualReconDt() != null ) {
						detail.setUpdateDate(longDateFormatter.format(reconExcpLog.getManualReconDt()));
					}
                    
                    
					summary.getDetailList().add(detail);

					totalManualReconciliedPaymentAmount +=
							(reconExcpLog.getFiPaymentAmt() == null) ? 0 : reconExcpLog.getFiPaymentAmt();

				}
				totalNumOfManualReconciliedTxn      = manualReconciliedTxnList.size();
			}

			//Build report object
			summary.setErrPaymentAmountUpdated(PaymentAmountFormatter.getDisplayFormat(totalManualReconciliedPaymentAmount));

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON05_ID);
			report.setName(IReportConstants.RPTRECON05_NAME);
			report.setRptGenDateTime(longDateFormatter.format(new Date()));
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt05.PaymentReconRpt.class);

		} catch (Exception ex) {

			logError("Exception caught at generatePaymentReconRpt05Report()", ex);
			throw ex;
		}
	}

	/**
	 * Generate payment recon report (rpt06) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt06).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt06Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Criteria criteria) throws Exception {
		try
		{
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Summary();

			int totalNumOfOverduePSDRTxn = 0;
			long totalOverduePSDRPaymentAmount = 0;

			List<PrReconExcpLog> overduePSDRTxnList = paymentReconRpt06DAO.getOverduePSDRTxn (criteria);

			if (overduePSDRTxnList != null && !overduePSDRTxnList.isEmpty()) {

				for (int i=0; i <overduePSDRTxnList.size(); i++) {
					PrReconExcpLog reconExcpLog = overduePSDRTxnList.get(i);

					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Detail();
					detail.setFiLinkKey( reconExcpLog.getFiLinkKey() );
                    if (reconExcpLog.getDrPaymentAmt() != null)
                        detail.setPaymentAmount( PaymentAmountFormatter.getDisplayFormat(reconExcpLog.getDrPaymentAmt()) );
                    else
                        detail.setPaymentAmount( "" );

					detail.setFiTraceKey( reconExcpLog.getFiTraceKey() == null ? "" : reconExcpLog.getFiTraceKey());
                    detail.setTxDate( longDateFormatter.format(reconExcpLog.getFiTranDt()) );
					detail.setAppRefNo( reconExcpLog.getAppRefId() == null ? "" : reconExcpLog.getAppRefId() );

					summary.getDetailList().add(detail);

					totalOverduePSDRPaymentAmount +=
							(reconExcpLog.getDrPaymentAmt() == null) ? 0 : reconExcpLog.getDrPaymentAmt();


				}
				totalNumOfOverduePSDRTxn      = overduePSDRTxnList.size();
			}

			//Build report object
            summary.setErrPaymentAmount( PaymentAmountFormatter.getDisplayFormat(totalOverduePSDRPaymentAmount) );

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON06_ID);
			report.setName(IReportConstants.RPTRECON06_NAME);
			report.setRptGenDateTime(longDateFormatter.format(new Date()));
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt06.PaymentReconRpt.class);

		} catch (Exception ex) {

			logError("Exception caught at generatePaymentReconRpt06Report()", ex);
			throw ex;
		}
	}


	/**
	 * Generate payment recon report (rpt07) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt07).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt07Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Criteria criteria) throws Exception {
		try
		{
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Summary();

			int totalNumOfRefundTxn = 0;
			long totalRefundPaymentAmount = 0;

//			List<PrRefundLog> refundTxnList = paymentReconRpt07DAO.getRefundTxn(criteria);
			List<Object[]> refundTxnList = paymentReconRpt07DAO.getRefundTxn(criteria);
			
			if (refundTxnList != null && !refundTxnList.isEmpty()) {

				for (int i=0; i <refundTxnList.size(); i++) 
				{
//					PrRefundLog refundLog = refundTxnList.get(i);

					Object[] details = refundTxnList.get(i);
					PrRefundLog refundLog = (PrRefundLog) details[0];
					String ldwOperatorTranId = (String) details[1];
					
					hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Detail();
					detail.setFiLinkKey( refundLog.getFiLinkKey() );
                    detail.setPaymentAmount( PaymentAmountFormatter.getDisplayFormat(refundLog.getPaymentAmt()) );
					detail.setFiTraceKey( refundLog.getFiTraceKey() == null ? "" : refundLog.getFiTraceKey() );
					
					detail.setLdwOperatorTranId(ldwOperatorTranId);

                    if (refundLog.getSettlementDate() != null) {
                        detail.setFiBusDay(shortDateFormatter.format(refundLog.getSettlementDate()));
                    } else {
                        detail.setFiBusDay("");
                    }

                    if (refundLog.getRefundBy() != null) {
                        detail.setRefundBy(refundLog.getRefundBy());
                    } else {
                        detail.setRefundBy("");
                    }

                    if (refundLog.getRemarks() == null) {
                        detail.setRemark("");
                    } else {
                        detail.setRemark(new String(refundLog.getRemarks(), DEFAULT_ENCODING));
                    }

                    if (refundLog.getFiTranDt() != null) {
                        detail.setTxDate(longDateFormatter.format(refundLog.getFiTranDt()));
                    } else {
                        detail.setTxDate("");
                    }

                    if (refundLog.getRefundAckDate() != null) {
                        detail.setRefundAckDate(shortDateFormatter.format(refundLog.getRefundAckDate()));
                    } else {
                        detail.setRefundAckDate("");
                    }
                    
					summary.getDetailList().add(detail);

					totalRefundPaymentAmount += refundLog.getPaymentAmt();

				}
				totalNumOfRefundTxn = refundTxnList.size();
			}

			//Build report object
            summary.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalRefundPaymentAmount));

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON07_ID);
			report.setName(IReportConstants.RPTRECON07_NAME);
			report.setRptGenDateTime(longDateFormatter.format(new Date()));
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt07.PaymentReconRpt.class);

		} catch (Exception ex) {

			logError("Exception caught at generatePaymentReconRpt07Report()", ex);
			throw ex;
		}
	}


	/**
	 * Generate payment recon report (rpt08) from Departmental System.
	 *
	 * @param criteria Criteria for generating payment recon report (rpt08).
	 * @return Report details in <code>org.w3c.dom.Document</code> is returned.
	 * @throws Exception Occurs when fails to generate payment recon report.
	 */
	public Document generatePaymentReconRpt08Report (hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria) throws Exception {
		try
		{
			//get refund commission charge scheme (same as commission charge scheme)
			List<PrPayMtd> commissionChargeSchemeList = paymentReconRpt08DAO.getRefundCommissionChargeScheme(criteria);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Summary summary = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Summary();

			long grandTotalNumOfTxn = 0;
			long grandTotalPaymentAmount = 0;
			long grandTotalRefundCommissionCharge = 0;

			//get commission charge detail
			if (commissionChargeSchemeList != null) {
				for (int i=0; i<commissionChargeSchemeList.size(); i++) {

					PrPayMtd payMtd =  commissionChargeSchemeList.get(i);

					// for BOCI payment method
					if (IFiCodes.BOCI.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_02.equals(payMtd.getPaymentMtdCode()) ) {
						/* calculation for VISA */
						String paymentMtdNameVISA = ""; // "BOC - VC";

						List<String> allPrPaymentMtdNameList = paymentReconRpt08DAO.getPrPaymentMtdNameByCardType( payMtd.getFiCode(), payMtd.getPaymentMtdCode(), ISupportedCardType.VISA  );
						if (allPrPaymentMtdNameList != null && allPrPaymentMtdNameList.size() != 0) {
							paymentMtdNameVISA = allPrPaymentMtdNameList.get(0);
						}

						Report08Detail visaDetail =this.getRefundReportDetail( paymentMtdNameVISA, ISupportedCardType.VISA, criteria, payMtd);
						summary.getDetailList().add(visaDetail.getDetail());

						grandTotalNumOfTxn += visaDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += visaDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += visaDetail.getTotalRefundCommissionCharge();	
						
						
						/* calculation for MasterCard */
						String paymentMtdNameMasterCard = ""; //"BOC - MC";						
						allPrPaymentMtdNameList = paymentReconRpt08DAO.getPrPaymentMtdNameByCardType( payMtd.getFiCode(), payMtd.getPaymentMtdCode(), ISupportedCardType.MASTERCARD );
						if (allPrPaymentMtdNameList != null && !allPrPaymentMtdNameList.isEmpty()) {
							paymentMtdNameMasterCard = allPrPaymentMtdNameList.get(0);
						}
						  
						Report08Detail unionPayDetail =this.getRefundReportDetail( paymentMtdNameMasterCard, ISupportedCardType.MASTERCARD, criteria, payMtd);
						summary.getDetailList().add(unionPayDetail.getDetail());

						grandTotalNumOfTxn += unionPayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += unionPayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += unionPayDetail.getTotalRefundCommissionCharge();	
		 
						// end for BOCI payment method
						
					}else if (IFiCodes.BCMP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_02.equals(payMtd.getPaymentMtdCode()) ) {
						//for BCMP
						String paymentMtdNameVISA = runtimeProperties.getProperty(AppPropertyNames.BCMP_VISA_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_VISA_PAYMENT_METHOD_NAME);
			            String paymentMtdNameMasterCard = runtimeProperties.getProperty(AppPropertyNames.BCMP_MASTERCARD_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_MASTERCARD_PAYMENT_METHOD_NAME);
						String paymentMtdNameJCB = runtimeProperties.getProperty(AppPropertyNames.BCMP_JCB_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_JCB_PAYMENT_METHOD_NAME);						
						 
						/* calculation for JCB */

						Report08Detail jcbDetail =this.getRefundReportDetail( paymentMtdNameJCB, ISupportedCardType.JCB, criteria, payMtd);
						summary.getDetailList().add(jcbDetail.getDetail());

						grandTotalNumOfTxn += jcbDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += jcbDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += jcbDetail.getTotalRefundCommissionCharge();						
						
						/* calculation for VISA */

						Report08Detail visaDetail =this.getRefundReportDetail( paymentMtdNameVISA, ISupportedCardType.VISA, criteria, payMtd);
						summary.getDetailList().add(visaDetail.getDetail());

						grandTotalNumOfTxn += visaDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += visaDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += visaDetail.getTotalRefundCommissionCharge();	
						
						/* calculation for MasterCard */

						Report08Detail masterCardDetail =this.getRefundReportDetail( paymentMtdNameMasterCard, ISupportedCardType.MASTERCARD, criteria, payMtd);
						summary.getDetailList().add(masterCardDetail.getDetail());

						grandTotalNumOfTxn += masterCardDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += masterCardDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += masterCardDetail.getTotalRefundCommissionCharge();	
						
					 
					}else if (IFiCodes.BCMP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_03.equals(payMtd.getPaymentMtdCode()) ) {
						//for BCMP
						String paymentMtdNameUnionPay = runtimeProperties.getProperty(AppPropertyNames.BCMP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCMP_UNIONPAY_PAYMENT_METHOD_NAME);
						/* calculation for JCB */

						Report08Detail unionPayDetail =this.getRefundReportDetail( paymentMtdNameUnionPay, ISupportedCardType.UNIONPAY, criteria, payMtd);
						summary.getDetailList().add(unionPayDetail.getDetail());

						grandTotalNumOfTxn += unionPayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += unionPayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += unionPayDetail.getTotalRefundCommissionCharge();				
						// end for BCMP payment method						
					
					}else if(IFiCodes.BCFP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_04.equals(payMtd.getPaymentMtdCode()) ) {
						//for BCFP
						Report08Detail fpsPayDetail =this.getRefundReportDetail( payMtd.getPaymentMtdName(), null, criteria, payMtd);
						summary.getDetailList().add(fpsPayDetail.getDetail());

						grandTotalNumOfTxn += fpsPayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += fpsPayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += fpsPayDetail.getTotalRefundCommissionCharge();				
						// end for BCFP payment method
					} else if (IFiCodes.BCSP.equals(payMtd.getFiCode()) && IPaymentMethodCodes.METHOD_CODE_05.equals(payMtd.getPaymentMtdCode()) ) {
						//for BCSP
						String paymentMtdNameAlipay = runtimeProperties.getProperty(AppPropertyNames.BCSP_ALIPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_ALIPAY_PAYMENT_METHOD_NAME);
			            String paymentMtdNameWeChatPay = runtimeProperties.getProperty(AppPropertyNames.BCSP_WECHATPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_WECHATPAY_PAYMENT_METHOD_NAME);
						String paymentMtdNameUnionPay = runtimeProperties.getProperty(AppPropertyNames.BCSP_UNIONPAY_PAYMENT_METHOD_NAME_PROPERTY, DEFAULT_BCSP_UNIONPAY_PAYMENT_METHOD_NAME);
						
						/* calculation for ALIPAY */

						Report08Detail alipayDetail =this.getBCSPLDWRefundReportDetail(paymentMtdNameAlipay, ILdwSubType.ALIPAY, criteria, payMtd);
						summary.getDetailList().add(alipayDetail.getDetail());

						grandTotalNumOfTxn += alipayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += alipayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += alipayDetail.getTotalRefundCommissionCharge();						
						
						/* calculation for WECHATPAY */

						Report08Detail webchatpayDetail =this.getBCSPLDWRefundReportDetail( paymentMtdNameWeChatPay, ILdwSubType.WECHATPAY, criteria, payMtd);
						summary.getDetailList().add(webchatpayDetail.getDetail());

						grandTotalNumOfTxn += webchatpayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += webchatpayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += webchatpayDetail.getTotalRefundCommissionCharge();	
						
						/* calculation for UNIONPAY */

						Report08Detail unionpayDetail =this.getBCSPLDWRefundReportDetail( paymentMtdNameUnionPay, ILdwSubType.UNIONPAY, criteria, payMtd);
						summary.getDetailList().add(unionpayDetail.getDetail());

						grandTotalNumOfTxn += unionpayDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += unionpayDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += unionpayDetail.getTotalRefundCommissionCharge();
						//end BCSP
					}else 
					{
						//for other payment method 

						Report08Detail otherDetail =this.getRefundReportDetail( payMtd.getPaymentMtdName(), null, criteria, payMtd);
						summary.getDetailList().add(otherDetail.getDetail());

						grandTotalNumOfTxn += otherDetail.getTotalNumOfTxn();
						grandTotalPaymentAmount += otherDetail.getTotalPaymentAmount();
						grandTotalRefundCommissionCharge += otherDetail.getTotalRefundCommissionCharge();	
						
						 
					}
				}
			}

            summary.setTotalNumOfTxn(String.valueOf(grandTotalNumOfTxn));
            summary.setTotalPaymentAmount(PaymentAmountFormatter.getDisplayFormat(grandTotalPaymentAmount));
            summary.setTotalRefundCommissionCharge(PaymentAmountFormatter.getDisplayFormat(grandTotalRefundCommissionCharge));

			//Build report object
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Result result   = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Result();
			result.setSummary(summary);

			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.PaymentReconRpt report  = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.PaymentReconRpt();
			report.setId(IReportConstants.RPTRECON08_ID);
			report.setName(IReportConstants.RPTRECON08_NAME);
			report.setRptGenDateTime(longDateFormatter.format(new Date()));
			report.setCriteria(criteria);
			report.setResult(result);

            return SoapUtils.jaxbToDocument(report, hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.PaymentReconRpt.class);
            
		} catch (Exception ex) {
			logError("Exception caught at generatePaymentReconRpt08Report()", ex);
			throw ex;
		}
	}

	private class Report08Detail{
		private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail detail;
		private int totalNumOfTxn = 0;
		private long totalPaymentAmount = 0;
		private long totalRefundCommissionCharge = 0;
		public hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail getDetail() {
			return detail;
		}
		public void setDetail(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail detail) {
			this.detail = detail;
		}
		public int getTotalNumOfTxn() {
			return totalNumOfTxn;
		}
		public void setTotalNumOfTxn(int totalNumOfTxn) {
			this.totalNumOfTxn = totalNumOfTxn;
		}
		public long getTotalPaymentAmount() {
			return totalPaymentAmount;
		}
		public void setTotalPaymentAmount(long totalPaymentAmount) {
			this.totalPaymentAmount = totalPaymentAmount;
		}
		public long getTotalRefundCommissionCharge() {
			return totalRefundCommissionCharge;
		}
		public void setTotalRefundCommissionCharge(long totalRefundCommissionCharge) {
			this.totalRefundCommissionCharge = totalRefundCommissionCharge;
		}
	}
	
	private class Report03Detail{
		private hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail detail;
		private int totalNumOfTxn = 0;
		private long totalPaymentAmount = 0;
		private long totalCommissionCharge = 0;

		public hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail getDetail() {
			return detail;
		}

		public void setDetail(hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail detail) {
			this.detail = detail;
		}

		public int getTotalNumOfTxn() {
			return totalNumOfTxn;
		}

		public void setTotalNumOfTxn(int totalNumOfTxn) {
			this.totalNumOfTxn = totalNumOfTxn;
		}

		public long getTotalPaymentAmount() {
			return totalPaymentAmount;
		}

		public void setTotalPaymentAmount(long totalPaymentAmount) {
			this.totalPaymentAmount = totalPaymentAmount;
		}

		public long getTotalCommissionCharge() {
			return totalCommissionCharge;
		}

		public void setTotalCommissionCharge(long totalRefundCommissionCharge) {
			this.totalCommissionCharge = totalRefundCommissionCharge;
		}
	}
	
	private Report03Detail getCommReportDetail(String paymentMethodName, ISupportedCardType supportedCardType,
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria, PrPayMtd payMtd,
			boolean showCommCharge) throws Exception {
		Report03Detail returnValue = new Report03Detail();
		List<Object[]> commissionChargeDetail = paymentReconRpt03DAO.calculateCommissionCharge(criteria,
				payMtd.getPaymentMtdCode(), payMtd.getCommChargeScheme(), supportedCardType);

		int totalNumOfTxn = 0;
		long totalPaymentAmount = 0;
		long totalCommCharge = 0;

		if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
			for (int j = 0; j < commissionChargeDetail.size(); j++) {
				Object[] details = commissionChargeDetail.get(j);

				if (details[0] != null)
					totalNumOfTxn += ((Number) details[0]).intValue();
				if (details[1] != null)
					totalPaymentAmount += (Long) details[1];

				if (details[2] != null) {
					if (details[2] instanceof Long long1) {
						totalCommCharge += long1;
					} else if (details[2] instanceof Double double1) {
						totalCommCharge += double1;
					} else if (details[2] instanceof BigDecimal bigDecimalValue) {
						totalCommCharge += Math.round(bigDecimalValue.doubleValue());
					}
				}
			}
		}

		hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail();
		detail.setFiName(criteria.getFiName());
		detail.setPaymentMethodName(paymentMethodName);
        detail.setNumOfTxn(String.valueOf(totalNumOfTxn));
        detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));
        if (showCommCharge) {
            detail.setCommissionCharge(PaymentAmountFormatter.getDisplayFormat(totalCommCharge));
        }

		returnValue.setTotalNumOfTxn(totalNumOfTxn);
		returnValue.setTotalPaymentAmount(totalPaymentAmount);
		returnValue.setTotalCommissionCharge(totalCommCharge);
		returnValue.setDetail(detail);

		return returnValue;
	}
	
	private Report03Detail getLDWCommReportDetail(String paymentMethodName, ILdwSubType supportedDigitalWallet,
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Criteria criteria, PrPayMtd payMtd,
			boolean showCommCharge) throws Exception {
		Report03Detail returnValue = new Report03Detail();
		List<Object[]> commissionChargeDetail = paymentReconRpt03DAO.ccalculateBCSPLdwCommissionChargeByType(criteria, payMtd.getPaymentMtdCode(),
				payMtd.getCommChargeScheme(), supportedDigitalWallet);
		int totalNumOfTxn = 0;
		long totalPaymentAmount = 0;
		long totalCommCharge = 0;

		if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
			for (int j = 0; j < commissionChargeDetail.size(); j++) {
				Object[] details = commissionChargeDetail.get(j);

				if (details[0] != null)
					totalNumOfTxn += ((Number) details[0]).intValue();
				if (details[1] != null)
					totalPaymentAmount += (Long) details[1];

				if (details[2] != null) {
					if (details[2] instanceof Long long1) {
						totalCommCharge += long1;
					} else if (details[2] instanceof Double double1) {
						totalCommCharge += double1;
                    } else if (details[2] instanceof BigDecimal bigDecimalValue) {
                        totalCommCharge += Math.round(bigDecimalValue.doubleValue());
                    }
				}
			}
		}

		hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt03.Detail();
		detail.setFiName(criteria.getFiName());
		detail.setPaymentMethodName(paymentMethodName);
        detail.setNumOfTxn(String.valueOf(totalNumOfTxn));
        detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));
        if (showCommCharge) {
            detail.setCommissionCharge(PaymentAmountFormatter.getDisplayFormat(totalCommCharge));
        }

		returnValue.setTotalNumOfTxn(totalNumOfTxn);
		returnValue.setTotalPaymentAmount(totalPaymentAmount);
		returnValue.setTotalCommissionCharge(totalCommCharge);
		returnValue.setDetail(detail);

		return returnValue;
	}
	
	private Report08Detail getRefundReportDetail(
			  String paymentMethodName, ISupportedCardType supportedCardType,
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria, PrPayMtd payMtd)
			throws Exception {
		Report08Detail returnValue = new Report08Detail();
		// calculate refund commission charge
		List<Object[]> commissionChargeDetail = paymentReconRpt08DAO.calculateRefundCommissionCharge(criteria,
				payMtd.getPaymentMtdCode(), payMtd.getCommChargeScheme(), supportedCardType);

		int totalNumOfTxn = 0;
		long totalPaymentAmount = 0;
		long totalRefundCommissionCharge = 0;

		if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
			for (int j = 0; j < commissionChargeDetail.size(); j++) {
				Object[] details = commissionChargeDetail.get(j);

				if (details[0] != null){
					totalNumOfTxn += ((Number) details[0]).intValue();
				}
				if (details[1] != null){
					totalPaymentAmount += (Long) details[1];
				}

				if (details[2] != null) {
					if (details[2] instanceof Integer integer){
						totalRefundCommissionCharge += integer;
					}else if (details[2] instanceof Long long1) {
						totalRefundCommissionCharge += long1;
					} else if (details[2] instanceof Double double1) {
						totalRefundCommissionCharge += double1;
					} else if (details[2] instanceof BigDecimal bigDecimalValue) {
                        totalRefundCommissionCharge += Math.round(bigDecimalValue.doubleValue());
                    }
				}
			}
		}

		hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail();
		detail.setFiName(criteria.getFiName());
		detail.setPaymentMethodName(paymentMethodName);
        detail.setNumOfTxn(String.valueOf(totalNumOfTxn));
        detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));
        detail.setRefundCommissionCharge(PaymentAmountFormatter.getDisplayFormat(totalRefundCommissionCharge));

		// get refund txns
		List<Object[]> refundTxnList = paymentReconRpt08DAO.getRefundTxn(criteria, payMtd.getPaymentMtdCode(),
				supportedCardType);

		if (refundTxnList != null && !refundTxnList.isEmpty()) {

			for (int j = 0; j < refundTxnList.size(); j++) {

				Object[] objArray = refundTxnList.get(j);
				PrRefundLog refundLog = (PrRefundLog) objArray[0];
				String cardCat = (String) objArray[1];
				String bin = (String) objArray[2];

				hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.RefundDetail refundDetail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.RefundDetail();
				refundDetail.setFiLinkKey(refundLog.getFiLinkKey());
                refundDetail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(refundLog.getPaymentAmt()));
				refundDetail.setFiTraceKey(refundLog.getFiTraceKey() == null ? "" : refundLog.getFiTraceKey());
                if (refundLog.getSettlementDate() != null) {
                    refundDetail.setFiBusDay(shortDateFormatter.format(refundLog.getSettlementDate()));
                } else {
                    refundDetail.setFiBusDay("");
                }

				refundDetail.setCardCat(cardCat == null ? "" : cardCat);
				refundDetail.setBin(bin == null ? "" : bin);

                if (refundLog.getFiTranDt() != null) {
                    refundDetail.setTxDate(longDateFormatter.format(refundLog.getFiTranDt()));
                } else {
                    refundDetail.setTxDate("");
                }
                if (refundLog.getRefundAckDate() != null) {
                    refundDetail.setRefundAckDate(shortDateFormatter.format(refundLog.getRefundAckDate()));
                } else {
                    refundDetail.setRefundAckDate("");
                }
                
				detail.getRefundDetailList().add(refundDetail);
			} // end for
		}
		returnValue.setDetail(detail);
		returnValue.setTotalNumOfTxn(totalNumOfTxn);
		returnValue.setTotalPaymentAmount (totalPaymentAmount);
		returnValue.setTotalRefundCommissionCharge (totalRefundCommissionCharge);
		return returnValue;

	}
	
	
	private Report08Detail getBCSPLDWRefundReportDetail(String paymentMethodName, ILdwSubType supportedDigitalWalletType,
			hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Criteria criteria, PrPayMtd payMtd)
			throws Exception {
		Report08Detail returnValue = new Report08Detail();
		// calculate refund commission charge
		List<Object[]> commissionChargeDetail = paymentReconRpt08DAO.calculateBCSPLDWRefundCommissionCharge(criteria,
				payMtd.getPaymentMtdCode(), payMtd.getCommChargeScheme().charValue(), supportedDigitalWalletType);

		int totalNumOfTxn = 0;
		long totalPaymentAmount = 0;
		long totalRefundCommissionCharge = 0;

		if (commissionChargeDetail != null && !commissionChargeDetail.isEmpty()) {
			for (int j = 0; j < commissionChargeDetail.size(); j++) {
				Object[] details = commissionChargeDetail.get(j);

				if (details[0] != null){
					totalNumOfTxn += ((Number) details[0]).intValue();
				}
				if (details[1] != null){
					totalPaymentAmount += (Long) details[1];
				}

				if (details[2] != null) {
					if (details[2] instanceof Integer integer){
						totalRefundCommissionCharge += integer;
					}else if (details[2] instanceof Long long1) {
						totalRefundCommissionCharge += long1;
					} else if (details[2] instanceof Double double1) {
						totalRefundCommissionCharge += double1;
					} else if (details[2] instanceof BigDecimal bigDecimalValue) {
                        totalRefundCommissionCharge += Math.round(bigDecimalValue.doubleValue());
                    }
				}
			}
		}

		hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail detail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.Detail();
		detail.setFiName(criteria.getFiName());
		detail.setPaymentMethodName(paymentMethodName);
        detail.setNumOfTxn(String.valueOf(totalNumOfTxn));
        detail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(totalPaymentAmount));
        detail.setRefundCommissionCharge(PaymentAmountFormatter.getDisplayFormat(totalRefundCommissionCharge));

		// get refund txns
		List<Object[]> refundTxnList = paymentReconRpt08DAO.getBCSPRefundTxn(criteria, payMtd.getPaymentMtdCode(),supportedDigitalWalletType);

		if (refundTxnList != null && !refundTxnList.isEmpty()) {

			for (int j = 0; j < refundTxnList.size(); j++) {

				Object[] objArray = refundTxnList.get(j);
				PrRefundLog refundLog = (PrRefundLog) objArray[0];
				String cardCat = (String) objArray[1];
				String bin = (String) objArray[2];

				hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.RefundDetail refundDetail = new hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt08.RefundDetail();
				refundDetail.setFiLinkKey(refundLog.getFiLinkKey());
                refundDetail.setPaymentAmount(PaymentAmountFormatter.getDisplayFormat(refundLog.getPaymentAmt()));
				refundDetail.setFiTraceKey(refundLog.getFiTraceKey() == null ? "" : refundLog.getFiTraceKey());
                if (refundLog.getSettlementDate() != null) {
                    refundDetail.setFiBusDay(shortDateFormatter.format(refundLog.getSettlementDate()));
                } else {
                    refundDetail.setFiBusDay("");
                }

				refundDetail.setCardCat(cardCat == null ? "" : cardCat);
				refundDetail.setBin(bin == null ? "" : bin);

                if (refundLog.getFiTranDt() != null) {
                    refundDetail.setTxDate(longDateFormatter.format(refundLog.getFiTranDt()));
                } else {
                    refundDetail.setTxDate("");
                }
                if (refundLog.getRefundAckDate() != null) {
                    refundDetail.setRefundAckDate(shortDateFormatter.format(refundLog.getRefundAckDate()));
                } else {
                    refundDetail.setRefundAckDate("");
                }
                
				detail.getRefundDetailList().add(refundDetail);
			} // end for
		}
		returnValue.setDetail(detail);
		returnValue.setTotalNumOfTxn(totalNumOfTxn);
		returnValue.setTotalPaymentAmount (totalPaymentAmount);
		returnValue.setTotalRefundCommissionCharge (totalRefundCommissionCharge);
		return returnValue;

	}
	
	/**
	 * Check if the merchant ID exists.
	 *
	 * @param merchantID Merchant ID
	 * @param paymentMtdCode Payment method code
	 * @param fiCode FI code
	 * @return A boolean showing existence of the merchant ID is returned
	 * @throws Exception Occurs when fails to check merchant ID.
	 *
	 */
	public boolean checkMerchantID (String merchantID, String paymentMtdCode, String fiCode) throws Exception {
		try {
			return fIFileDetailDAO.isMerchantIDValid(paymentMtdCode, fiCode, merchantID);

		} catch (Exception ex) {

			logError("Exception caught at checkMerchantID()", ex);
			throw ex;
		}
	}

	/**
	 * Get all payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
	 * @throws Exception Occurs when fails to get credit card payment method and financial institution.
	 *
	 */
	public List<PaymentMethodFiInfo> getAllPaymentMethodFiInfo () throws Exception {
		List <PaymentMethodFiInfo> result = new ArrayList<PaymentMethodFiInfo>();
		try {
			List<FiInfo> allFis = fIFileDetailDAO.getAllFi();

			if ( allFis!= null ) {
				for (int i=0; i<allFis.size(); i++) {
					PaymentMethodFiInfo paymentMethodFiInfo = new PaymentMethodFiInfo();

					FiInfo fiInfo = allFis.get(i);
					paymentMethodFiInfo.setFiCode( fiInfo.getFiCode() );
					paymentMethodFiInfo.setFiName( fiInfo.getFiName() );
					paymentMethodFiInfo.setPaymentMethodInfoList(
							fIFileDetailDAO.getPaymentMethodByFi( fiInfo.getFiCode() )
							);

					result.add( paymentMethodFiInfo );
				}
			}

			return result;
		} catch (Exception ex) {
			logError("Exception caught at getAllPaymentMethodFiInfo()", ex);
			throw ex;
		}
	}

	/**
	 * Get credit card payment method and financial institution information.
	 *
	 * @return List of payment method and financial institution is returned.
	 * @throws Exception Occurs when fails to get all payment method and financial institution.
	 *
	 */
	public List<PaymentMethodFiInfo> getCreditCardPaymentMethodFiInfo () throws Exception {
		List<PaymentMethodFiInfo> result = new ArrayList<PaymentMethodFiInfo>();
		try {

			String[] fiCodeList = {IFiCodes.BOCI, IFiCodes.BCMP};
			String[] paymentMtdCodeList = {IPaymentMethodCodes.METHOD_CODE_02, IPaymentMethodCodes.METHOD_CODE_03};
			//find boci
			List <FiInfo> allBociFis =  fIFileDetailDAO.getFiByFiCodePaymentMtdCode(fiCodeList, paymentMtdCodeList);

			if ( allBociFis!= null ) {
				for (int i=0; i<allBociFis.size(); i++) {
					PaymentMethodFiInfo paymentMethodFiInfo = new PaymentMethodFiInfo();

					FiInfo fiInfo = allBociFis.get(i);
					paymentMethodFiInfo.setFiCode( fiInfo.getFiCode() );
					paymentMethodFiInfo.setFiName( fiInfo.getFiName() );
					paymentMethodFiInfo.setPaymentMethodInfoList(
							fIFileDetailDAO.getPaymentMethodByFi( fiInfo.getFiCode() )
							);

					result.add( paymentMethodFiInfo );
				}
			}

			return result;
		} catch (Exception ex) {
			logError("Exception caught at getCreditCardPaymentMethodFiInfo()", ex);
			throw ex;
		}
	}

	/**
	 * Get the filename containing the component specific runtime configurable properties.
	 *
	 * @return the filename containing the component specific runtime configurable properties.
	 */
	@Override
	protected String getAppPropertiesFilename() {
		return m_appPropertiesFilename;
	}

	private double parseDouble(String amount) {
		if ( amount == null ) return 0.0d;

		return Double.parseDouble( amount.replaceAll(",", "") );
	}
}
