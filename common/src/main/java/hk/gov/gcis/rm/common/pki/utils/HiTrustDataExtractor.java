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
 * Hi-Trust specific implementation of X509Certificate data extractor.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/11/06 10:38:31  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/09/13 10:22:17  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.7  2006/09/13 04:15:52  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 11:47:53  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/13 08:03:35  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/29 11:26:35  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 11:25:00  gary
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
public class HiTrustDataExtractor implements ICASpecificDataExtractable {

  private final X509CertificateInfoExtractor ex;
	
  private int coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN; 
	
  /**
   * Constructor.
   * @param ex X509CertificateInfoExtractor
   */
  public HiTrustDataExtractor(X509CertificateInfoExtractor ex) {
    this.ex = ex;
  }
	
  public int getCertificateType() {
    String issuerCommonName = ex.getIssuerCACommonName();
    if (issuerCommonName == null) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN;
    }
		
    if (issuerCommonName.startsWith("HiCert-L3 CA")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL;
    }
			
    if (issuerCommonName.startsWith("HiCert-Organization CA")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_ORGANISATIONAL;
    }
		
    return ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN;
  }

  public String getBRN() {
    int certType = this.getCertificateType();
    if (certType != ICASpecificDataExtractable.CERTIFICATE_TYPE_ORGANISATIONAL) {
      coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
      return null;
    }

    String ou = ex.getOrganizationUnit();
    if (ou.length() >= 24 && ou.length() <= 54) {
      String brn = ou.substring(0, 16);
      if ("0000000000000000".equals(brn)) { //HKSARG
        return null;
      }
      return brn;
    }
    return null;
  }

  public String getCOICOR() {
    int certType = this.getCertificateType();
    if (certType != ICASpecificDataExtractable.CERTIFICATE_TYPE_ORGANISATIONAL) {
      coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
      return null;
    }

    String ou = ex.getOrganizationUnit();
    if (ou.length() >= 24 && ou.length() <= 54) {
      String coicor = ou.substring(16, 16 + 8);
      if ("00000000".equals(coicor)) { //this is HKSARG
        coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
        return null;
      }
			
      if (coicor.indexOf("F") != -1) {
        coicorType = ICASpecificDataExtractable.COICOR_TYPE_COR;
      } else {
        coicorType = ICASpecificDataExtractable.COICOR_TYPE_COI;
      }
      return coicor;
    }

    coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
    return null;
  }

  public int getCOICORType() {
    getCOICOR();
    return coicorType;
  }

  /**
   * Hi-Trust is not known to store organization type in their certs.
   * @return ICASpecificDataExtractable#ORGANIZATION_TYPE_UNKNOWN
   */
  public int getOrganizationType() {	 
    return ICASpecificDataExtractable.ORGANIZATION_TYPE_UNKNOWN;

    /*
     * //copy from HKPOST
     switch (getCertificateType()) {
     case ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN:
     case ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL:
     case ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR:
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
     }
     
     String ou = ex.getOrganizationUnit();
     
     if (ou.length() > 24)
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_GOVERNMENT;
     else if (ou.length() == 24) {
     if (ou.substring(16, 24).equals("00000000")) {
     if (ou.substring(0, 16) == "0000000000000000")
     //[0]{16}[0]{8}
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
     else
     //[0-9]{16}[0]{8}  //has brn, no coi/cor
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_UNLIMITED_COMPANY;
     } else {
     if (ou.substring(0, 16) == "0000000000000000")
     //[0]{16}[0-9]{8}  //no brn, has coi/cor
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_ORGANIZATION;
     else
     //[0-9]{16}[0-9]{8}  //has brn, has coi/cor
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_LIMITED_COMPANY;
     }
     } else if (ou.length() == 16) {
     if (ou.substring(0, 16) == "0000000000000000")
     //[0]{16}   //no brn, no coi/cor
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_ORGANIZATION;
     else
     //[0-9]{16}  //has brn, no coi/cor
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_UNLIMITED_COMPANY;
     }
     
     return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
     */
  }

}
