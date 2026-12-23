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

import java.util.List;

/**
 * Hongkong Post specific implementation of X509Certificate data extractor.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2009/10/19 09:27:09  marcus
 * <br/>support multiple OU value in new HKPOST trail cert
 * <br/>
 * <br/>Revision 1.8  2009/09/17 03:51:31  marcus
 * <br/>support multiple OU value in new HKPOST trail cert
 * <br/>
 * <br/>Revision 1.7  2006/11/06 11:07:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/09/13 04:29:22  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/13 08:04:44  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 11:28:04  gary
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
public class HongkongPostDataExtractor implements ICASpecificDataExtractable {

  private final X509CertificateInfoExtractor ex;
	
  private int coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
	
  private static final String HKSARG_OU = "0000000000000000";
	
  /**
   * Constructor.
   * @param ex X509CertificateInfoExtractor
   */
  public HongkongPostDataExtractor(X509CertificateInfoExtractor ex) {
    this.ex = ex;
  }
	
  public int getCertificateType() {
    String o = ex.getOrganizationName();
    if (o == null) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN;
    }
    if (o.startsWith("Hongkong Post e-Cert (Personal)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL;
    } 
    if (o.startsWith("Hongkong Post Trial e-Cert (Personal)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL;
    } 
    if (o.startsWith("Hongkong Post e-Cert (Personal/Minor)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR;
    } 
    if (o.startsWith("Hongkong Post Trial e-Cert (Personal/Minor)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR;
    } 
		
    if (o.startsWith("Hongkong Post e-Cert (Organisational)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_ORGANISATIONAL;
    } 
    if (o.startsWith("Hongkong Post Trial e-Cert (Organisational)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_ORGANISATIONAL;
    } 

    if (o.startsWith("Hongkong Post e-Cert (Server)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_SERVER;	
    } 
    if (o.startsWith("Hongkong Post Trial e-Cert (Server)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_SERVER;	
    } 
		
    if (o.startsWith("Hongkong Post e-Cert (Encipherment)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_ENCIPHERMENT;
    }
    if (o.startsWith("Hongkong Post Trial e-Cert (Encipherment)")) {
      return ICASpecificDataExtractable.CERTIFICATE_TYPE_ENCIPHERMENT;
    }
    return ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN;
  }

  public String getBRN() {
    switch (getCertificateType()) {
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR:
        return null;
      default:
        break;
    }
    //brn is stored in the second ou
    List ouList = ex.getOrganizationUnitList();
    if (ouList != null && ouList.size() > 2) {
      String ou = (String) ouList.get(1);
      if (ou.length() >= 24 && ou.length() <= 54) {
        String brn = ou.substring(0, 16);
        if (HKSARG_OU.equals(brn)) { //HKSARG
          return null;
        }
        return brn;
      }
    }
    return null;
  }

  public String getCOICOR() {
    switch (getCertificateType()) {
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR:
        coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
        return null;
      default:
        break;
    }

    List ouList = ex.getOrganizationUnitList();
    if (ouList != null && ouList.size() > 2) {
      String ou = (String) ouList.get(1);
		
      //String ou = ex.getOrganizationUnit();
		
      if (ou.length() >= 24 && ou.length() <= 54) {
        String coicor = ou.substring(16, 16 + 8);
        if ("00000000".equals(coicor)) { //this is HKSARG
          coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
          return null;
        }
			
        if (coicor.indexOf('F') != -1) { //$IGN_Use_constants_for_char_literals$<readable>
          coicorType = ICASpecificDataExtractable.COICOR_TYPE_COR;
        } else {
          coicorType = ICASpecificDataExtractable.COICOR_TYPE_COI;
        }
        return coicor;
      }
    }

    coicorType = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
    return null;
  }

  public int getCOICORType() {
    getCOICOR();
    return coicorType;
  }

  public int getOrganizationType() {	
    switch (getCertificateType()) {
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_PERSONAL:
      case ICASpecificDataExtractable.CERTIFICATE_TYPE_MINOR:
        return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
      default:
        break;
    }
		
    List ouList = ex.getOrganizationUnitList();
    if (ouList != null && ouList.size() > 2) {
      String ou = (String) ouList.get(1);
      //String ou = ex.getOrganizationUnit();
		
      if (ou.length() > 24) {
        return ICASpecificDataExtractable.ORGANIZATION_TYPE_GOVERNMENT;
      } 

      if (ou.length() == 24) {
        if ("00000000".equals(ou.substring(16, 24))) {
          if (HKSARG_OU.equals(ou.substring(0, 16))) {
            //[0]{16}[0]{8}
            return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
          }
          //[0-9]{16}[0]{8}  //has brn, no coi/cor
          return ICASpecificDataExtractable.ORGANIZATION_TYPE_UNLIMITED_COMPANY;
        }
			
        if (HKSARG_OU.equals(ou.substring(0, 16))) {
          //[0]{16}[0-9]{8}  //no brn, has coi/cor
          return ICASpecificDataExtractable.ORGANIZATION_TYPE_ORGANIZATION;
        }
        //[0-9]{16}[0-9]{8}  //has brn, has coi/cor
        return ICASpecificDataExtractable.ORGANIZATION_TYPE_LIMITED_COMPANY;
      }

      if (ou.length() == 16) {
        if (HKSARG_OU.equals(ou.substring(0, 16))) {
          //[0]{16}   //no brn, no coi/cor
          return ICASpecificDataExtractable.ORGANIZATION_TYPE_ORGANIZATION;
        }
        //[0-9]{16}  //has brn, no coi/cor
        return ICASpecificDataExtractable.ORGANIZATION_TYPE_UNLIMITED_COMPANY;
      }
    }
    return ICASpecificDataExtractable.ORGANIZATION_TYPE_INVALID;
  }
}
