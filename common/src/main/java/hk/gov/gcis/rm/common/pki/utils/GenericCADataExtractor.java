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
 * Generic implementation of X509Certificate data extractor.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2006/11/06 11:07:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/09/13 04:13:58  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/05/29 11:23:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class GenericCADataExtractor implements ICASpecificDataExtractable {

  private final X509CertificateInfoExtractor ex; //$IGN_Avoid_unread_fields$<working as intended>
	
  /**
   * Constructor.
   * @param ex X509CertificateInfoExtractor
   */
  public GenericCADataExtractor(X509CertificateInfoExtractor ex) {
    this.ex = ex;
  }
	
  /**
   * Not implemented.
   */
  public int getCertificateType() {
    return CERTIFICATE_TYPE_UNKNOWN;
  }

  /**
   * Not implemented.
   */
  public String getBRN() {
    return null;
  }

  /**
   * Not implemented.
   */
  public String getCOICOR() {
    return null;
  }

  /**
   * Not implemented.
   */
  public int getCOICORType() {
    return COICOR_TYPE_UNKNOWN;
  }

  /**
   * Not implemented.
   */
  public int getOrganizationType() {
    return ORGANIZATION_TYPE_UNKNOWN;
  }

}
