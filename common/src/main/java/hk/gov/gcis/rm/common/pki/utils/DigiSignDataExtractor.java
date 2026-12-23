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

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Digi-Sign specific implementation of X509Certificate data extractor.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.10  2006/12/19 10:44:38  gary
 * <br/>Bug fix wrong certificate type reported.
 * <br/>
 * <br/>Revision 1.9  2006/11/06 10:36:00  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/09/13 04:12:39  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.7  2006/07/11 11:47:53  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/13 07:45:53  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/05 10:47:41  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.3  2006/05/29 11:23:42  gary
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
public class DigiSignDataExtractor implements ICASpecificDataExtractable {

  private final X509CertificateInfoExtractor ex;

  private int coicorType = -1;

  /**
   * Constructor.
   * @param ex X509CertificateInfoExtractor
   */
  public DigiSignDataExtractor(X509CertificateInfoExtractor ex) {
    this.ex = ex;
  }

  public int getCertificateType() {
    String o = ex.getOrganizationName();
    if (o != null) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
      if (o.startsWith("DS ID-CERT CLASS 1")) {
        return CERTIFICATE_TYPE_PERSONAL;
      }
      if (o.startsWith("DS ID-CERT CLASS 2")) {
        return CERTIFICATE_TYPE_ORGANISATIONAL;
      }
      if (o.startsWith("DS ID-CERT CLASS 3")) {
        return CERTIFICATE_TYPE_ENCIPHERMENT;
      }
      if (o.startsWith("DS ID-CERT CLASS 5")) {
        return CERTIFICATE_TYPE_ORGANISATIONAL;
      }
    }
    return CERTIFICATE_TYPE_UNKNOWN;
  }

  public String getBRN() {
    //hkbrn  eg. BRN 00833281-000
    Pattern hkbrnpattern = Pattern.compile("BRN [0-9]{8}-[0-9]{3}");
    String ou = ex.getOrganizationUnit();
    Matcher matcher = hkbrnpattern.matcher(ou);

    if (matcher.find()) {
      //BRN exists
      int foundIndex = matcher.start();
      return ou.substring(foundIndex + 4, foundIndex + 12 + 4);
    }
    return null;
  }

  public String getCOICOR() {
    int certType = this.getCertificateType();
    if (certType != CERTIFICATE_TYPE_SERVER
      && certType != CERTIFICATE_TYPE_ORGANISATIONAL) {

      this.coicorType = COICOR_TYPE_UNKNOWN;
      return null;
    }

    String ou = ex.getOrganizationUnit();

    //Check for COI
    Pattern coipattern = Pattern.compile("CI \\w{8}");
    Matcher coimatcher = coipattern.matcher(ou);
    if (coimatcher.find()) {
      int foundIndex = coimatcher.start();
      String coi = ou.substring(foundIndex + 3, foundIndex + 11);
      if ("00000000".equals(coi)) {
        coicorType = COICOR_TYPE_UNKNOWN;
        return null;
      } 
      coicorType = COICOR_TYPE_COI;
      return coi;
    }

    Pattern corpattern = Pattern.compile("CR \\w{8}");
    Matcher cormatcher = corpattern.matcher(ou);
    if (cormatcher.find()) {
      int foundIndex = cormatcher.start();
      String cor = ou.substring(foundIndex + 3, foundIndex + 11);
      if ("00000000".equals(cor)) {
        this.coicorType = COICOR_TYPE_UNKNOWN;
        return null;
      }
      this.coicorType = COICOR_TYPE_COR;
      return cor;
    }

    this.coicorType = COICOR_TYPE_UNKNOWN;
    return null;
  }

  public int getCOICORType() {
    if (coicorType == -1) {
      getCOICOR();
    }
    return coicorType;
  }

  public int getOrganizationType() {

    if (ex.getOrganizationUnit() == null) {
      return ORGANIZATION_TYPE_INVALID;
    }

    String brn = getBRN();
    boolean withBRN = false;
    if (brn != null && !"00000000-000".equals(brn)) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
      withBRN = true;
    }

    boolean withOTH = false;
    Pattern othpattern = Pattern.compile("OTH \\w{1,30}");
    Matcher othmatcher = othpattern.matcher(ex.getOrganizationUnit());
    withOTH = othmatcher.find();

    if (withOTH) {
      return ORGANIZATION_TYPE_GOVERNMENT;
    }
    if (withBRN) {
      return ORGANIZATION_TYPE_UNKNOWN;
    }
    if (coicorType == COICOR_TYPE_COI) {
      return ORGANIZATION_TYPE_LIMITED_COMPANY;
    }
		
    if (coicorType == COICOR_TYPE_COR) {
      if (getCOICOR().indexOf("F") != -1) {
        return ORGANIZATION_TYPE_LIMITED_COMPANY;
      }
      return ORGANIZATION_TYPE_ORGANIZATION;
    }
    return ORGANIZATION_TYPE_INVALID;
  }

}
