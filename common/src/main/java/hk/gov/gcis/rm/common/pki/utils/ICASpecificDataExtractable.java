/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang 
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.pki.utils;

/**
 * Interface for RCA data extractors.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/11/06 11:03:49  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/07/11 12:22:39  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/07 11:14:20  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/13 08:05:40  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 11:37:17  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public interface ICASpecificDataExtractable {

  /**
   * CA unknown.
   */
  public static final int CA_UNKNOWN = 0; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Hongkong post.
   */
  public static final int CA_HONGKONG_POST = 1; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Hongkong post trial.
   */
  public static final int CA_HONGKONG_POST_TRIAL = 10; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Digi-sign.
   */
  public static final int CA_DIGISIGN = 2; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Digi-sign trial.
   */
  public static final int CA_DIGISIGN_TRIAL = 20; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Hi-TRUST.
   */
  public static final int CA_HITRUST = 3; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * CA Hi-TRUST trial.
   */
  public static final int CA_HITRUST_TRIAL = 30; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * COICOR unknown.
   */
  public static final int COICOR_TYPE_UNKNOWN = 0; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * COI.
   */
  public static final int COICOR_TYPE_COI = 1; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * COR.
   */
  public static final int COICOR_TYPE_COR = 2; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type unknown.
   */
  public static final int CERTIFICATE_TYPE_UNKNOWN = 0; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type minor.
   */
  public static final int CERTIFICATE_TYPE_MINOR = 1; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type personal.
   */
  public static final int CERTIFICATE_TYPE_PERSONAL = 2; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type organisational.
   */
  public static final int CERTIFICATE_TYPE_ORGANISATIONAL = 3; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type server.
   */
  public static final int CERTIFICATE_TYPE_SERVER = 4; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type encipherment.
   */
  public static final int CERTIFICATE_TYPE_ENCIPHERMENT = 5; //$IGN_Avoid_unnecessary_modifiers$<readable>

  /**
   * Certificate type invalid.
   */
  public static final int ORGANIZATION_TYPE_INVALID = -1; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Certificate type unknown.
   */
  public static final int ORGANIZATION_TYPE_UNKNOWN = 0; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Organization type government.
   */
  public static final int ORGANIZATION_TYPE_GOVERNMENT = 1; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Organization type unlimited company.
   */
  public static final int ORGANIZATION_TYPE_UNLIMITED_COMPANY = 2; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Organization type limited company.
   */
  public static final int ORGANIZATION_TYPE_LIMITED_COMPANY = 3; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Organization type organization.
   */
  public static final int ORGANIZATION_TYPE_ORGANIZATION = 4; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Get certificate type of the X509 certificate.
   * @return Certificate type. 
   * @see ICASpecificDataExtractable ICASpecificDataExtractable.CERTIFICATE_TYPE_* for the list of possible return values.
   */
  public int getCertificateType(); //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Get Hong Kong Business Registration Number.
   * @return Hong Kong Business Registration Number.
   */
  public String getBRN(); //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Get Certificate of Incorporation/Registration number.
   * @return Certificate of Incorporation/Registration number.
   */
  public String getCOICOR(); //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Get the Certificate of Incorporation/Registration type.
   * @return COI/COR type
   * @see ICASpecificDataExtractable ICASpecificDataExtractable.COICOR_TYPE_* for the list of possible return values.
   */
  public int getCOICORType(); //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Get organization type.
   * @return organization type.
   * @see ICASpecificDataExtractable ICASpecificDataExtractable.ORGANIZATION_TYPE_* for the list of possible return values.
   */
  public int getOrganizationType(); //$IGN_Avoid_unnecessary_modifiers$<readable>
}
