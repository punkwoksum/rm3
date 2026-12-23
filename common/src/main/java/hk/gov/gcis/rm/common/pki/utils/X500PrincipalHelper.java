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
 * Creation Date: 2006/07/24
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.pki.utils;

import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.TreeMap;

import javax.security.auth.x500.X500Principal;

/**
 * This is a helper class to javax.security.auth.x500.X500Principal.
 * <p>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2011/06/23 05:46:43  marcus
 * <br/>remove unused code
 * <br/>
 * <br/>Revision 1.5  2006/11/06 10:54:50  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/09/13 06:47:04  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.3  2006/09/13 06:20:03  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.2  2006/07/26 04:14:36  gary
 * <br/>Updated comments.
 * <br/>
 * <br/>Revision 1.1  2006/07/26 03:04:17  gary
 * <br/>Add X500 principal order helper.
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public final class X500PrincipalHelper {
	
  private X500PrincipalHelper() {}
	
  /**
   * Object identifiers*/
  public static final String OIDS = "OIDS";

  /**
   * Common name. */
  public static final String CN = "CN";

  /**
   * Common name. */
  public static final String cn = "cn"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Locality name. */
  public static final String L = "L";

  /**
   * Locality name. */
  public static final String l = "l"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * State or province name. */
  public static final String ST = "ST";

  /**
   * State or province name. */
  public static final String st = "st"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Organization name. */
  public static final String O = "O";

  /**
   * Organization name. */
  public static final String o = "o"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Organizational unit name. */
  public static final String OU = "OU";

  /**
   * Organizational unit name. */
  public static final String ou = "ou"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Country name. */
  public static final String C = "C";

  /**
   * Country name. */
  public static final String c = "c"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Street address. */
  public static final String STREET = "STREET";

  /**
   * Street address. */
  public static final String street = "street"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * Domain component. */
  public static final String DC = "DC";

  /**
   * Domain component. */
  public static final String dc = "dc"; //$IGN_Avoid_fields_with_closely_similar_names$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>

  /**
   * User ID. */
  public static final String UID = "UID";

  /**
   * Use default ordering: OIDS,UID,DC,CN,OU,O,STREET,L,ST,C */
  public static String[] getDefaultOrder() { 
    return new String[] {OIDS, UID, DC, CN, OU, O, STREET, L, ST, C};
  }
	
  /**
   * Creates an X500Principal from a string representation of an X.500 
   * distinguished name (ex: "CN=Duke, OU=JavaSoft, O=Sun Microsystems, C=US").
   * The distinguished name must be specified using the grammar defined in 
   * RFC 1779 or RFC 2253 (either format is acceptable). 
   * 
   * @param rdn an X.500 distinguished name in RFC 1779 or RFC 2253 format 
   * @param order Order of the attribute types in a string array.  Specify DEFAULT_ORDER for default.
   * @return custom-ordered string of relative distinguished name.
   * @throws NullPointerException if the name is null 
   * @throws IllegalArgumentException if the name is improperly specified
   * 
   * @see X500PrincipalHelper#getOrderedRelativeDistinguishedName(X500Principal,String[])
   */
  public static String getOrderedRelativeDistinguishedName(String rdn, String[] order)//$IGN_Avoid_overloading_methods_on_argument_types$<working as intended>
    throws NullPointerException, IllegalArgumentException {
    X500Principal prin = new X500Principal(rdn);
    return getOrderedRelativeDistinguishedName(prin, order);
  }
	
  /**
   * Construct a custom-ordered relative distinguished name from X500Principal.
   * The problem with X500Principal.getName(RFC2253), is that the string may have
   * different order depending on the implementation.
   * 
   * <br/>RDNSequence ::= SEQUENCE OF RelativeDistinguishedName
   * <br/>
   * <br/>RelativeDistinguishedName ::= SET OF AttributeTypeAndValue
   * <br/>AttributeTypeAndValue ::= SEQUENCE {
   * <br/>               type     AttributeType,
   * <br/>               value    AttributeValue }
   * <br/>
   * <br/>
   * eg. CN=SPICA SCOPES Root CA,OU=ITPSA_F22,O=Hewlett Packard,
   *     L=Cyberport,ST=Hong Kong Island,C=HK
   *     
   * <br/>is equivalent to:
   * <br/>CN=SPICA SCOPES Root CA,O=Hewlett Packard,OU=ITPSA_F22,
   *     L=Cyberport,ST=Hong Kong Island,C=HK
   * <br/>
   * <br/>which has a different order.
   * 
   * The purpose of this method is to create a custom-ordered string such that
   * the order of the is uniquely defined and therefore be compared directly.   
   * 
   * @param prin X500Principal
   * @param order Order of the attribute types in a string array.  Specify DEFAULT_ORDER for default.
   * @return custom-ordered string of relative distinguished name.
   * @throws NullPointerException if either parameters are not given.
   */
  public static String getOrderedRelativeDistinguishedName(X500Principal prin, String[] order) {
    if (prin == null) {
      throw new NullPointerException("Missing X500Principal"); //$IGN_Avoid_throwing_NullPointerException$<working as intended>
    }
    if (order == null || order.length != 10) {
      throw new NullPointerException("Missing order.  Order must be array of size 10 containing all 'AttributeType'."); //$IGN_Avoid_throwing_NullPointerException$<working as intended>
    }
		
    TreeMap prinDNmap = new TreeMap(); //$IGN_Use_interface_references_to_collection$<working as intended>
    String prinDN = prin.getName(X500Principal.RFC2253);
		
    StringBuffer lastEscapedComma = new StringBuffer();
    StringTokenizer stcomma = new StringTokenizer(prinDN, ","); //$IGN_Avoid_duplicate_string_literals$<working as intended>
    while (stcomma.hasMoreTokens()) {
      String attributeTypeAndValue = stcomma.nextToken();
      lastEscapedComma.append(attributeTypeAndValue);
			
      if (attributeTypeAndValue.charAt(attributeTypeAndValue.length() - 1) == '\\') { //$IGN_Avoid_using_String_charAt$<working as intended> //$IGN_Use_constants_for_char_literals$<working as intended>
        lastEscapedComma.append(",");
        continue; //gather the string for next iteration.
      }
			
      int equalSign = lastEscapedComma.indexOf("=");
      prinDNmap.put(lastEscapedComma.substring(0, equalSign), lastEscapedComma.substring(equalSign + 1));
      lastEscapedComma = new StringBuffer(); //reset the string. //$IGN_Avoid_object_instantiation_in_loops$<working as intended>
    }
		
    //Now sort them in the order displayed.
    StringBuffer output = new StringBuffer();
				
    for (int i = 0; i < order.length; i++) {
      String attributeType = order[i];
      if (OIDS.equals(attributeType)) {
        //all oids list here (sorted by treemap).
        Iterator attributeTypeIterator = prinDNmap.keySet().iterator();
        while (attributeTypeIterator.hasNext()) {
          String temp = (String) attributeTypeIterator.next();
          if (temp.charAt(0) == '1') { //this is an OID, include it. //$IGN_Avoid_using_String_charAt$<working as intended> //$IGN_Use_constants_for_char_literals$<working as intended>
            if (output.length() > 0) {
              output.append(",");
            }
						
            output.append(temp).append("=").append( (String) prinDNmap.get(temp));
          }
        }
      } else {
        String attributeValue = (String) prinDNmap.get(attributeType);
        if (attributeValue != null) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
          if (output.length() > 0) {
            output.append(",");
          }
					
          output.append(attributeType).append("=").append(attributeValue);
        }
      }
    }

    return output.toString();
  }
	
  //public static void main(String[] args) {
  //String non2253Format1 = "EMAILADDRESS=spica_scopes_contractor@itsd.gov.hk,CN=SPICA\\,\\, SCOPES Root CA,OU=ITPSA_F22,O=\"Hewlett, Packard\",L=Cyberport,ST=Hong Kong Island,C=HK";
  //System.out.println(
  //X500PrincipalHelper.getOrderedRelativeDistinguishedName(
  //non2253Format1, 
  //X500PrincipalHelper.DEFAULT_ORDER));
  //
  //System.out.println(
  //X500PrincipalHelper.getOrderedRelativeDistinguishedName(
  //non2253Format1, 
  //new String[] {OU,C,L,STREET,ST,UID,OIDS,O,CN,DC} ));
  //}
	 
}
