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
package hk.gov.gcis.rm.reconciliation.payment.portal.appserver;

/**
 * Payment reconciliation property keys used in application layer.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2011/08/29 06:06:17  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.7.2.1  2007/09/13 08:29:13  stanley
 * <br/>add PSDR_EXPORT_FLAG and PSDR_SENT_FLAG
 * <br/>
 * <br/>Revision 1.7  2006/10/13 06:53:22  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/05 02:42:01  alexis
 * <br/>Use merchant ID rather than application ID and branch code
 * <br/>
 * <br/>Revision 1.5  2006/08/01 08:19:08  alexis
 * <br/>support SSL client authentication
 * <br/>
 * <br/>Revision 1.4  2006/07/11 12:32:06  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/09 08:02:12  alexis
 * <br/>Revise payment recon source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class AppPropertyNames {

	/**
	 * Active reconciliation indicator property.
	 */
	public final static String RECON_ACTIVE_IND_PROPERTY          		    = "RECON_ACTIVE_IND"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * WSS authentication type property.
	 */
	public final static String WS_AUTH_TYPE_PROPERTY                        = "WS_AUTH_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * WSS user property.
	 */
	public final static String WS_WSS_USER_PROPERTY                         = "WS_WSS_USER"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Friendly key alias property.
	 */
	public final static String FRIENDLY_KEY_ALIAS_PROPERTY                  = "FRIENDLY_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * Trust key alias property.
	 */
	public final static String TRUST_KEY_ALIAS_PROPERTY                     = "TRUST_KEY_ALIAS"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes sender application ID property.
	 */
	public final static String PSDR_SCOPES_SENDER_APP_ID_PROPERTY           = "PSDR_SCOPES_SENDER_APP_ID";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes sender application type property.
	 */
	public final static String PSDR_SCOPES_SENDER_APP_TYPE_PROPERTY         = "PSDR_SCOPES_SENDER_APP_TYPE";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes recipient application ID property.
	 */
	public final static String PSDR_SCOPES_RECIPIENT_APP_ID_PROPERTY        = "PSDR_SCOPES_RECIPIENT_APP_ID";  //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR scopes recipient application type property.
	 */
	public final static String PSDR_SCOPES_RECIPIENT_APP_TYPE_PROPERTY      = "PSDR_SCOPES_RECIPIENT_APP_TYPE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR file root path property.
	 */
	public final static String PSDR_FILE_ROOT_PATH_PROPERTY                 = "PSDR_FILE_ROOT_PATH"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR working directory property.
	 */
	public final static String PSDR_WORKING_DIR_PROPERTY                    = "PSDR_WORKING_DIR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR sent directory property.
	 */
	public final static String PSDR_SENT_DIR_PROPERTY                       = "PSDR_SENT_DIR"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR record batch size property.
	 */
	public final static String BATCH_SIZE_PROPERTY                          = "BATCH_SIZE"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the export task of PSDR record property.
	 */
	public final static String PSDR_EXPORT_FLAG_PROPERTY                        = "PSDR_EXPORT_FLAG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * A flag to control the sent task of PSDR record property.
	 */
	public final static String PSDR_SENT_FLAG_PROPERTY                          = "PSDR_SENT_FLAG"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR exporter schedule job JMS queue name property.
	 */
	public final static String PSDR_EXPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME_PROPERTY    = "PSDR_EXPORTER_SCHEDULE_JOB_JMS_QUEUE_JNDI_NAME"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR exporter schedule job JMS connection factory property.
	 */
	public final static String PSDR_EXPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY_PROPERTY = "PSDR_EXPORTER_SCHEDULE_JOB_JMS_CONNECTION_FACTORY"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * PSDR exporter schedule job interval property.
	 */
	public final static String PSDR_EXPORTER_SCHEDULE_JOB_INTERVAL_PROPERTY               = "PSDR_EXPORTER_SCHEDULE_JOB_INTERVAL"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

  /**
   * PSDR exporter schedule job EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PSDR_EXPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME = "PSDR_EXPORTER_SCHEDULE_JOB_EJB_REMOTE_JNDI_NAME";

  /**
   * PSDR exporter EJB remote JNDI name property.
   */
  public final static String PROPERTY_NAME_PSDR_EXPORTER_EJB_REMOTE_JNDI_NAME = "PSDR_EXPORTER_EJB_REMOTE_JNDI_NAME";
  
  /**
   * Payment webservice type
   */
  public final static String PAYMENT_WS_TYPE = "PAYMENT_WS_TYPE";

	private AppPropertyNames() {

	}
}
