/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.client;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.DEFAULT_EJB_MODULE_NAME_SUFFIX;
import static hk.gov.gcis.rm.common.javaee.Constants.GLOBAL_CONTEXT_NAME;
import static hk.gov.gcis.rm.keyservice.common.Constants.GCIS_RM_KEYSERVICE_MODULE_NAME;

import java.util.Properties;

import hk.gov.gcis.rm.payment.paymentclient.appserver.AppPropertyNames;
import hk.gov.gcis.rm.payment.paymentclient.service.dao.onlinepayment.IOnlinePaymentDAO;
import jakarta.ejb.EJB;
import jakarta.inject.Inject;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations;
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;
import hk.gov.gcis.rm.payment.types.IKeyServiceConstants;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.ss.common.client.PropertyNames;
import hk.gov.gcis.ss.common.types.IWssPropertyNames;
import hk.gov.gcis.ss.messaging.client.MessagingClient;

/**
 * Implementation of payment client kit<br>
 *
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.13  2019/01/24 03:54:28  marcus
 * <br/>use proximity file and not use the table pa_pos_site_map anymore
 * <br/>
 * <br/>Revision 1.12  2018/03/28 07:54:35  roger
 * <br/>void initial checkin
 * <br/>
 * <br/>Revision 1.11  2017/06/16 06:21:48  shing
 * <br/>fixed javadoc
 * <br/>
 * <br/>Revision 1.10  2017/05/08 09:18:28  marcus
 * <br/>For mobile payment
 * <br/>
 * <br/>Revision 1.9.2.1  2017/04/13 08:56:33  marcus
 * <br/>for mobile payment
 * <br/>
 * <br/>Revision 1.9  2014/10/10 08:42:13  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.8  2014/09/12 07:00:47  kai
 * <br/>Exclude AXIS2 from EAR due to classloading problem of JBoss.
 * <br/>
 * <br/>Revision 1.7  2014/08/26 05:17:46  lawman
 * <br/>to castor 1.3.3
 * <br/>
 * <br/>Revision 1.6  2014/08/01 10:58:54  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.5  2014/03/20 08:22:09  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.4  2014/03/20 08:12:46  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.3  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.2  2011/08/18 03:08:20  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.1.2.2  2007/08/13 04:24:19  stanley
 * <br/>change debug message
 * <br/>
 * <br/>Revision 1.1.2.1  2007/05/21 07:59:09  alexis
 * <br/>EGIS CS
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentClientKitImpl extends PaymentClientKitBase {

  /**
   * Default value of web service timeout.
   */
  protected static final String DEFAULT_WS_TIMEOUT = "60";

  /**
   * Default value of web service maximum retry count.
   */
  protected static final String DEFAULT_WS_MAX_RETRY_COUNT = "1";

  /**
   * Receive payment result application name.
   */
  protected static final String RECEIVE_PAYMENT_RESULT_APPLICATION = "RECEIVE_PAYMENT_RESULT_APPLICATION";

  /**
   * WSS authentication type.
   */
  protected String wssAuthType;

  /**
   * WSS user.
   */
  protected String wssUser;

  /**
   * Portal friendly alias.
   */
  protected String portalFriendKeyAlias;

  /**
   * Portal trust key alias.
   */
  protected String portalTrustKeyAlias;

  /**
   * Remote interface of key operations EJB.
   */
  @EJB(lookup=GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "KeyOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IKeyOperations")
  protected IKeyOperations keyOperations;

  /**
   * Remote interface of password operations EJB.
   */
  @EJB(lookup=GLOBAL_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + CONTEXT_NAME_SEPARATOR + GCIS_RM_KEYSERVICE_MODULE_NAME + DEFAULT_EJB_MODULE_NAME_SUFFIX + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperations")
  protected IPasswordOperations passwordOperations;

  /**
   * PKI utilities.
   */
  protected PKIUtil pkiUtil;

  /**
   * WSS time out value.
   */
  protected int wsTimeout;

  /**
   * WSS maximum retry count.
   */
  protected int wsMaxRetryCount;

  /**
   * WSS retry count.
   */
  protected int wsRetryCount = 0;

  /**
   * Verify PSDO's signature indicator.
   */
  protected boolean verifyPSDOSignatureInd = false;

  /**
   * Verify PSDR's signature indicator.
   */
  protected boolean verifyPSDRSignatureInd = false;
  
  /**
   * Verify void payment's signature indicator.
   */
  protected boolean verifyVoidSignatureInd = false;
  
  /**
   * Verify FPS order's signature indicator.
   */
  protected boolean verifyFPSORSignatureInd = false;
  
  /**
   * Verify payment notification's signature indicator.
   */
  protected boolean verifyNotiPSDRSignatureInd = false;
  
  /**
   * Verify LDW order's signature indicator.
   */
  protected boolean verifyLDWORSignatureInd = false;
  
  /**
   * Verify certificates between the one found from PSDO/PSDR's signature and the
   * trusted certificate stored in Key Management Module indicator.
   */
  protected boolean verifyTrustedCertificateInd = false;
  
  /**
   * Verify cancel payment's signature indicator.
   */
  protected boolean verifyCancelSignatureInd = false;
  
  /**
   * PaymentLogger object
   */
  protected static PaymentLogger logger = PaymentLogger.getLogger(PaymentClientKitImpl.class);

  /**
   * Initialization of payment client kit.
   *
   * @param props  Runtime properties
   * @throws PaymentException Occurs when any error found in initialization process
   */
  public void init(Properties props)
    throws PaymentException {
    try {
      Properties properties = new Properties();
      if (props != null) properties.putAll(props);

      super.init(properties);

      wssAuthType = getProperty(AppPropertyNames.WS_AUTH_TYPE_PROPERTY);
      wssUser = getProperty(AppPropertyNames.WS_WSS_USER_PROPERTY);
      portalFriendKeyAlias = getProperty(AppPropertyNames.PORTAL_SYSTEM_FRIENDLY_KEY_ALIAS_PROPERTY);
      portalTrustKeyAlias = getProperty(AppPropertyNames.PORTAL_SYSTEM_TRUST_KEY_ALIAS_PROPERTY);
      wsTimeout = Integer.parseInt(getProperty(AppPropertyNames.WS_TIMEOUT_PROPERTY, DEFAULT_WS_TIMEOUT));
      wsMaxRetryCount = Integer.parseInt(getProperty(AppPropertyNames.WS_MAX_RETRY_COUNT_PROPERTY, DEFAULT_WS_MAX_RETRY_COUNT));
      verifyPSDOSignatureInd = getProperty(AppPropertyNames.VERIFY_PSDO_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
        "true");
      verifyPSDRSignatureInd = getProperty(AppPropertyNames.VERIFY_PSDR_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
        "true");
      verifyVoidSignatureInd = getProperty(AppPropertyNames.VERIFY_VOID_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
    	        "true");
      verifyFPSORSignatureInd = getProperty(AppPropertyNames.VERIFY_FPSOR_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
  	        "true");
      verifyNotiPSDRSignatureInd = getProperty(AppPropertyNames.VERIFY_NOTI_PSDR_SIGNATURE_INDICATOR_PROPERTY, getProperty(AppPropertyNames.VERIFY_FPSPSDR_SIGNATURE_INDICATOR_PROPERTY, "false")).equalsIgnoreCase(
  	        "true");//VERIFY_FPSPSDR_SIGNATURE_INDICATOR_PROPERTY is obsolete but leave it for backward compatibility
      verifyLDWORSignatureInd = getProperty(AppPropertyNames.VERIFY_LDWOR_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
    	        "true");
      verifyTrustedCertificateInd = getProperty(AppPropertyNames.VERIFY_TRUSTED_CERTIFICATE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
        "true");
      verifyCancelSignatureInd = getProperty(AppPropertyNames.VERIFY_CANCEL_SIGNATURE_INDICATOR_PROPERTY, "false").equalsIgnoreCase(
  	        "true");

      pkiUtil = new PKIUtil(runtimeProperties);

      m_onlinePaymentDAO.setRuntimeProperties(runtimeProperties);

    } catch (Exception ex) {
      PaymentException pe = new PaymentException(IErrorCodes.LOAD_CFG_FAILED_PORTAL_SYSTEM, IErrorDesc.LOAD_CFG_FAILED_PORTAL_SYSTEM,
        ex);
      throw pe;
    }
  }

  /**
	 * Create and return the Messaging Client Kit object.
	 *
   * @param aRuntimeProperties  Runtime properties
	 * @return Messaging Client Kit object
   * @throws Exception Occurs when unexpected exception occur.
	 *
	 */
  public MessagingClient getMessagingClient(Properties aRuntimeProperties)
    throws Exception {

    MessagingClient mc = null;

    aRuntimeProperties.put(PropertyNames.TIMEOUT_PROPERTY, "" + ( wsTimeout * 1000 ));

    //WS-Security User Name Token
    if (PropertyNames.AUTH_WSS_USERNAME_PASSWORD.equals(wssAuthType)) {
      mc = passwordOperations.getMessagingClientWithIDUsage(wssUser, IKeyServiceConstants.PASSWORD_USAGE_TYPE, aRuntimeProperties);
    } //WS-Security X.509 Certificate Binary Token
    else if (PropertyNames.AUTH_WSS_X509_CERTIFICATE.equals(wssAuthType)) {
      aRuntimeProperties.put(IWssPropertyNames.XML_SIGNATURE_VERIFICATION_ACTOR_LIST_PROPERTY,
        IKeyServiceConstants.XML_SIGNATURE_VERIFICATION_NEXT_ACTOR);
      aRuntimeProperties.put(IWssPropertyNames.WSS_SIGN_BODY_FLAG_PROPERTY, "Y");
      mc = keyOperations.getMessagingClientWithFriendlyAlias(portalFriendKeyAlias, portalTrustKeyAlias, aRuntimeProperties);
    } //SSL Client X.509 Certificate
    else if (PropertyNames.AUTH_SSL_CLIENT_X509_CERTIFICATE.equals(wssAuthType)) {
      mc = keyOperations.getSSLClientAuthMessagingClientWithFriendlyAlias(portalFriendKeyAlias, portalTrustKeyAlias,
        aRuntimeProperties);
    } else {
      throw new PaymentException(IErrorCodes.WRONG_WSS_AUTH_TYPE_SPECIFIED, IErrorDesc.WRONG_WSS_AUTH_TYPE_SPECIFIED);
    }

    return mc;
  }
  
  /**
	 * Get properties for SSL Client Auth
	 *
	 * @return Properties
     * @throws Exception Occurs when unexpected exception occur.
	 *
	 */
  public Properties getSSLClientAuthProp(Properties aRuntimeProperties)
    throws Exception {

    return keyOperations.getSSLClientAuthPropWithFriendlyAlias(portalFriendKeyAlias, portalTrustKeyAlias,
    		aRuntimeProperties);
  }

  /**
   * Verify PSDO to ensure that the payment details is not modified by another.
   * <p>
   * <ol>
   * <li>Extract PSDO digital signature from the document.</li>
   * <li>Verify PSDO digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedPSDO Signed PSDO
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when unexpected exception occur.
   *
   */
  public boolean verifyPSDO(Object signedPSDO)
    throws PaymentException {
    logger.logDebug("Call verifyPSDO()");

    try {
      //Verify PSDO's Signature (if the checking is enabled)
      if (verifyPSDOSignatureInd) {
        if (!verifySignature(signedPSDO, IKeyServiceConstants.PSDO_SIGNATURE_ID)) {
          logger.logPaymentError("", "", "", "", IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
            //IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument));
        	IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED, getContent(signedPSDO));

          throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED);
        }
      }
    } catch (Exception ex) {
      try {
		logger.logPaymentError("", "", "", "", IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
		    //IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument), ex);
			IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED, getContent(signedPSDO), ex);
		} catch (Exception e) {
			e.printStackTrace();
		}

      throw new PaymentException(IErrorCodes.PSDO_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDO_SIGNATURE_VERIFY_FAILED, ex);
    }
    return true;
  }

	/**
	 * Verify PA Response to ensure that the payment details is not modified by another.
	 * <p>
	 * <ol>
	 * <li>Extract PA Response digital signature from the document.</li>
	 * <li>Verify PA Response digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedPAR Signed PA Response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyPAR(Object signedPAR) throws PaymentException {
		logger.logDebug("Call verifyPAR()");
		
		try {
			//Verify PSDO's Signature (if the checking is enabled)
			if ( verifyPSDOSignatureInd ) {
				if (!verifySignature(signedPAR, IKeyServiceConstants.PAR_SIGNATURE_ID)) {
					logger.logPaymentError ( "",
							"",
							"",
							"",
							IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED,
							PaymentLogger.NORMAL_PAYMENT,
							IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED,
							""
//							XMLUtils.DocumentToString(signedDocument)
//							XMLUtils.docu
							
						
					);
					
					throw new PaymentException(IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED, 
							IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED);
				}
			}
		} catch (Exception ex) {
			logger.logPaymentError ( "",
					"",
					"",
					"",
					IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED,
					PaymentLogger.NORMAL_PAYMENT,
					IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED,
//					XMLUtils.DocumentToString(signedDocument),
					"",
					ex
			);
			
			throw new PaymentException(IErrorCodes.PAR_SIGNATURE_VERIFY_FAILED, 
					IErrorDesc.PAR_SIGNATURE_VERIFY_FAILED, ex);
		}
		return true;
	}
  /**
   * Verify PSDR to ensure that the payment receipt is not modified by another.
   * <p>
   * <ol>
   * <li>Extract PSDR digital signature from the document.</li>
   * <li>Verify PSDR digital signature.</li>
   * </ol>
   * <p>
   *
   * @param signedPSDR Signed PSDR
   * @return A boolean value showing whether the signature is valid or not
   * @throws PaymentException Occurs when the payment details are modified by another.
   *
   */
  public boolean verifyPSDR(Object signedPSDR)
    throws PaymentException {
    logger.logDebug("Call verifyPSDR()");

    //Verify PSDR's Signature (if the checking is enabled)
    try {
      if (verifyPSDRSignatureInd) {
        if (!verifySignature(signedPSDR, IKeyServiceConstants.PSDR_SIGNATURE_ID)) {
          logger.logPaymentError("", "", "", "", IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
            //IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument));
        	IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, getContent(signedPSDR));

          throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED);
        }
      }
    } catch (Exception ex) {
      try {
		logger.logPaymentError("", "", "", "", IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
		    //IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument), ex);
			IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, getContent(signedPSDR), ex);
		} catch (Exception e) {
			e.printStackTrace();
		}

      throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, ex);
    }
    return true;
  }

//  /**
//   * Receive payment result from EGIS Payment Server (Enhanced to use preferred endpoint returned from EGIS payment server).
//   * <p>
//   * <ol>
//   * <li>Create receive payment result request</li>
//   * <li>Submit receive payment result to EGIS Payment Server</li>
//   * <li>Verify returned PSDR signature</li>
//   * </ol>
//   * <p>
//   *
//   * @param transactionID          Transaction ID
//   * @param receiptToken           Receipt token
//   * @return Payment Receipt Response in a form of hk.gov.gcis.rm.payment.datastructure.PSDRStatusInfo
//   * @throws PaymentException Occurs when receive payment result request cannot be sent to EGIS Payment Server.
//   */
//  public PSDRStatusInfo receivePaymentResult(String transactionID, String receiptToken)
//    throws PaymentException {
//
//    try {
//
//      //skip to query database and use proximity file to query the payment result
////      String getStatusUseProximity  = getProperty( AppPropertyNames.PAYMENT_STATUS_ENQUIRY_USE_PROXIMITY_FILE  );
////      if(getStatusUseProximity!=null){
////        if(getStatusUseProximity.equalsIgnoreCase("TRUE")||getStatusUseProximity.equalsIgnoreCase("1")){
//          return super.receivePaymentResult( transactionID, receiptToken );
////        }
////      }
//
//      //Update receive payment result application url list mapping
////      updateReceivePaymentResultApplicationUrlList(m_onlinePaymentDAO.getPrefReceivePaymentResultApplicationUrlList(transactionID));
//
////      return super.receivePaymentResult(transactionID, receiptToken);
//
//    } catch (Exception ex) {
//      if (ex instanceof PaymentException) {
//        throw (PaymentException) ex;
//      } else {
//        //For other exception, treat it as system exception
//        PaymentException pe = new PaymentException(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ex);
//        throw pe;
//      }
//    }
//  }
//  
    /**
	 * Verify Void Response to ensure that the response details are not modified by someone else.
	 * <p>
	 * <ol>
	 * <li>Extract Void Response digital signature from the document.</li>
	 * <li>Verify Void Response digital signature.</li>
	 * </ol>
	 * <p>
	 *
	 * @param signedVoid Signed Void Response
	 * @return A boolean value showing whether the signature is valid or not
	 * @throws PaymentException Occurs when unexpected exception occur.
	 *
	 */
	public boolean verifyVoid(Object signedVoid) throws PaymentException {
		logger.logDebug("Call verifyVoid()");
		
		try {
			//Verify void response Signature (if the checking is enabled)
			if ( verifyVoidSignatureInd ) {
				if (!verifySignature(signedVoid, IKeyServiceConstants.VOID_SIGNATURE_ID)) {
					logger.logPaymentError ( "",
							"",
							"",
							"",
							IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED,
							PaymentLogger.VOID_PAYMENT,
							IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED,
							""
					);
					
					throw new PaymentException(IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED, 
							IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED);
				}
			}
		} catch (Exception ex) {
			logger.logPaymentError ( "",
					"",
					"",
					"",
					IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED,
					PaymentLogger.VOID_PAYMENT,
					IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED,
					"",
					ex
			);
			
			throw new PaymentException(IErrorCodes.VOID_SIGNATURE_VERIFY_FAILED, 
					IErrorDesc.VOID_SIGNATURE_VERIFY_FAILED, ex);
		}
		return true;
	}
	
	 /**
	   * Verify FPS Order to ensure that the payment details were not modified.
	   * <p>
	   * <ol>
	   * <li>Extract FPS Order digital signature from the document.</li>
	   * <li>Verify FPS Order digital signature.</li>
	   * </ol>
	   * <p>
	   *
	   * @param signedFPSOrder Signed FPS Order
	   * @return A boolean value showing whether the signature is valid or not
	   * @throws PaymentException Occurs when unexpected exception occur.
	   *
	   */
	  public boolean verifyFPSOR(Object signedFPSOrder)
	    throws PaymentException {
	    logger.logDebug("Call verifyFPSOR()");

	    try {
	      //Verify FPS Order's Signature (if the checking is enabled)
	      if (verifyFPSORSignatureInd) {
	        if (!verifySignature(signedFPSOrder, IKeyServiceConstants.FPSOR_SIGNATURE_ID)) {
	          logger.logPaymentError("", "", "", "", IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
	        	IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED, getContent(signedFPSOrder));

	          throw new PaymentException(IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED, IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED);
	        }
	      }
	    } catch (Exception ex) {
	      try {
			logger.logPaymentError("", "", "", "", IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
				IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED, getContent(signedFPSOrder), ex);
			} catch (Exception e) {
				e.printStackTrace();
			}

	      throw new PaymentException(IErrorCodes.FPSOR_SIGNATURE_VERIFY_FAILED, IErrorDesc.FPSOR_SIGNATURE_VERIFY_FAILED, ex);
	    }
	    return true;
	  }
	  
	  /**
	   * Verify PSDR from payment notification request to ensure that it was not modified.
	   * <p>
	   * <ol>
	   * <li>Extract PSDR digital signature from the document.</li>
	   * <li>Verify PSDR digital signature.</li>
	   * </ol>
	   * <p>
	   *
	   * @param signedFPSPSDR Signed PSDR
	   * @return A boolean value showing whether the signature is valid or not
	   * @throws PaymentException Occurs when the payment details are modified by another.
	   *
	   */
	  public boolean verifyNotiPSDR(Object signedFPSPSDR)
	    throws PaymentException {
	    logger.logDebug("Call verifyNotiPSDR()");

	    //Verify PSDR's Signature (if the checking is enabled)
	    try {
	      if (verifyNotiPSDRSignatureInd) {
	        if (!verifySignature(signedFPSPSDR, IKeyServiceConstants.PSDR_SIGNATURE_ID)) {
	          logger.logPaymentError("", "", "", "", IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
	            //IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument));
	        	IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, getContent(signedFPSPSDR));

	          throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED);
	        }
	      }
	    } catch (Exception ex) {
	      try {
			logger.logPaymentError("", "", "", "", IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
			    //IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, XMLUtils.DocumentToString(signedDocument), ex);
				IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, getContent(signedFPSPSDR), ex);
			} catch (Exception e) {
				e.printStackTrace();
			}

	      throw new PaymentException(IErrorCodes.PSDR_SIGNATURE_VERIFY_FAILED, IErrorDesc.PSDR_SIGNATURE_VERIFY_FAILED, ex);
	    }
	    return true;
	  }
	  
	  /**
	   * Verify LDW Order to ensure that the payment details were not modified.
	   * <p>
	   * <ol>
	   * <li>Extract LDW Order digital signature from the document.</li>
	   * <li>Verify LDW Order digital signature.</li>
	   * </ol>
	   * <p>
	   *
	   * @param signedLDWOrder Signed LDW Order
	   * @return A boolean value showing whether the signature is valid or not
	   * @throws PaymentException Occurs when unexpected exception occur.
	   *
	   */
	  public boolean verifyLDWOR(Object signedLDWOrder)
	    throws PaymentException {
	    logger.logDebug("Call verifyLDWOR()");

	    try {
	      //Verify LDW Order's Signature (if the checking is enabled)
	      if (verifyLDWORSignatureInd) {
	        if (!verifySignature(signedLDWOrder, IKeyServiceConstants.LDWOR_SIGNATURE_ID)) {
	          logger.logPaymentError("", "", "", "", IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
	        	IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED, getContent(signedLDWOrder));

	          throw new PaymentException(IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED, IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED);
	        }
	      }
	    } catch (Exception ex) {
	      try {
			logger.logPaymentError("", "", "", "", IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED, PaymentLogger.NORMAL_PAYMENT,
				IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED, getContent(signedLDWOrder), ex);
			} catch (Exception e) {
				e.printStackTrace();
			}

	      throw new PaymentException(IErrorCodes.LDWOR_SIGNATURE_VERIFY_FAILED, IErrorDesc.LDWOR_SIGNATURE_VERIFY_FAILED, ex);
	    }
	    return true;
	  }
	  
	  /**
		 * Verify Cancellation Response to ensure that the response details are not modified by someone else.
		 * <p>
		 * <ol>
		 * <li>Extract Cancellation Response digital signature from the document.</li>
		 * <li>Verify Cancellation Response digital signature.</li>
		 * </ol>
		 * <p>
		 *
		 * @param signedCancel Signed Cancellation Response
		 * @return A boolean value showing whether the signature is valid or not
		 * @throws PaymentException Occurs when unexpected exception occur.
		 *
		 */
		public boolean verifyCancel(Object signedCancel) throws PaymentException {
			logger.logDebug("Call verifyCancel()");
			
			try {
				//Verify cancel response Signature (if the checking is enabled)
				if ( verifyCancelSignatureInd ) {
					if (!verifySignature(signedCancel, IKeyServiceConstants.CANCEL_SIGNATURE_ID)) {
						logger.logPaymentError ( "",
								"",
								"",
								"",
								IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED,
								PaymentLogger.CANCEL_PAYMENT,
								IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED,
								""
						);
						
						throw new PaymentException(IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED, 
								IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED);
					}
				}
			} catch (Exception ex) {
				logger.logPaymentError ( "",
						"",
						"",
						"",
						IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED,
						PaymentLogger.CANCEL_PAYMENT,
						IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED,
						"",
						ex
				);
				
				throw new PaymentException(IErrorCodes.CANCEL_SIGNATURE_VERIFY_FAILED, 
						IErrorDesc.CANCEL_SIGNATURE_VERIFY_FAILED, ex);
			}
			return true;
		}

  /**
   * Verify XML Signature which bases on W3C XML Signature Specification.
   *
   * @param signedDocument Signed Document to be verified
   * @param signatureID Signature ID appended in XML Signature (To identify the signature block )
   * @return A boolean showing whether the signature can be verified
   * @throws Exception Occurs when there is error during XML Signature verification in Key Services Module
   */
  @Override
  protected boolean verifyXML(Document signedDocument, String signatureID)
    throws Exception {
    return pkiUtil.verifySignatureXML(signedDocument, signatureID, verifyTrustedCertificateInd);
  }
  
   /**
	 * Verify a JWS.
	 * @param jws The JWS to be verified
	 * @param signatureID   A string to identify which signature ID is to be verified.
	 *                      Multiple signatures can exist in a single XML document, the signatureID
	 *                      identifies which signature block is to be verified.
	 *                      If null value is given, all signatures within the XML will be verified.
	 *
	 * @return A boolean showing whether the signature can be verified
	 * @throws Exception Occurs when there is error during Signature verification
	 */
	@Override
	public boolean verifyJWS(String jws, String signatureID) throws Exception {
		 return pkiUtil.verifySignatureJWS(jws, signatureID, verifyTrustedCertificateInd);
	}

  /**
   * Utility to get property value.
   * <p>
   * <ol>
   * <li>Load properties from configuration file.
   * Searches for the property with the specified key in this property list.
   * If the key is not found in this property list, the default property list, and its defaults, recursively, are then checked.
   * The method returns the default value argument if the property is not found.</li>
   * </ol>
   * <p>
   *
   * @param propKey Property key
   * @param defaultValue a default value
   * @return Property value is returned
   * @throws Exception Occurs when fail to load properties from configuration file
   */
  protected String getProperty(String propKey, String defaultValue)
    throws Exception {
    return runtimeProperties.getProperty(propKey, defaultValue);
  }

  /**
   * Utility to get property value.
   * <p>
   * <ol>
   * <li>Load properties from configuration file.</li>
   * <li>Retrieve property value from key.</li>
   * </ol>
   * <p>
   *
   * @param propKey Property key
   * @return Property value is returned
   * @throws Exception Occurs when fail to load properties from configuration file
   */
  protected String getProperty(String propKey)
    throws Exception {
    return runtimeProperties.getProperty(propKey);
  }

  /**
   * Utility to set property value.
   *
   * @param propKey Property key
   * @param propValue Property value
   * @throws Exception Occurs when fail to set properties value
   */
  protected void setProperty(String propKey, String propValue)
    throws Exception {
    runtimeProperties.setProperty(propKey, propValue);
    if (logger.isDebugEnabled()) {
      logger.logDebug("setProperty() runtimeProperties key : [" + propKey + "] value : [" + propValue + "]");
    }
  }

//  private synchronized void updateReceivePaymentResultApplicationUrlList(List prefReceivePaymentResultApplicationUrlList)
//    throws Exception {
//
//    logger.logInfo("updateReceivePaymentResultApplicationUrlList (" + prefReceivePaymentResultApplicationUrlList + ")");
//
//    if (prefReceivePaymentResultApplicationUrlList != null && !prefReceivePaymentResultApplicationUrlList.isEmpty()) {
//
//      if (retryOnExceptionFlag) {
//
//        //define new application url
//        for (int i = 0; i < prefReceivePaymentResultApplicationUrlList.size(); i++) {
//          setProperty(RECEIVE_PAYMENT_RESULT_APPLICATION + "." + ( i + 1 ), (String) prefReceivePaymentResultApplicationUrlList.get(
//            i));
//        }
//
//        //define new application name and auth type
//        String receivePaymentResultSoapEndpointKey = AppPropertyNames.RECEIVE_PAYMENT_RESULT_SOAP_END_POINT_PROPERTY;
//        setProperty(receivePaymentResultSoapEndpointKey + "." + PropertyNames.APPLICATION_PROPERTY,
//          RECEIVE_PAYMENT_RESULT_APPLICATION);
//        setProperty(receivePaymentResultSoapEndpointKey + "." + PropertyNames.AUTH_TYPE_PROPERTY, wssAuthType);
//      }
//    }
//
//    /*
//     * if (logger.isDebugEnabled()) {
//     Enumeration en = runtimeProperties.keys();
//     while ( en.hasMoreElements() ) {
//     String key = (String)en.nextElement();
//     logger.logDebug("runtimeProperties key : [" + key + "] value : [" + runtimeProperties.getProperty(key) + "]");
//     }
//     }
//     */
//  }

  @Inject
  private IOnlinePaymentDAO m_onlinePaymentDAO;
}
