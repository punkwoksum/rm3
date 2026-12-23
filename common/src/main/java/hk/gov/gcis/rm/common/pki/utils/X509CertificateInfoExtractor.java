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

import java.io.FileInputStream;
import java.security.Principal;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.common.utils.StringUtils;

/**
 * X509 certificate information extractor for fast access information
 * stored within certificates.  Since different CAs have their own ways of storing
 * information, the ICASpecificDataExtractable is used to unify access of information
 * by different CAs<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.26  2016/11/16 03:49:17  shing
 * <br/>SRAA 2016 1560-1564 Absolute Path Traversal
 * <br/>
 * <br/>Revision 1.25  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.24  2009/10/19 09:27:09  marcus
 * <br/>support multiple OU value in new HKPOST trail cert
 * <br/>
 * <br/>Revision 1.23  2009/09/17 03:51:31  marcus
 * <br/>support multiple OU value in new HKPOST trail cert
 * <br/>
 * <br/>Revision 1.22  2006/11/06 10:26:27  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.21  2006/09/13 06:46:44  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.20  2006/07/26 03:04:17  gary
 * <br/>Add X500 principal order helper.
 * <br/>
 * <br/>Revision 1.19  2006/07/19 03:21:41  gary
 * <br/>Update issuer name to RFC 2253 format.
 * <br/>
 * <br/>Revision 1.18  2006/07/11 11:47:54  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.17  2006/07/10 09:35:06  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.16  2006/07/06 08:55:09  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.15  2006/07/04 06:34:09  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.14  2006/06/30 02:42:10  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.13  2006/06/27 08:41:31  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.12  2006/06/13 08:59:38  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.11  2006/05/29 06:53:18  gary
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
public class X509CertificateInfoExtractor {

	private static final String FILE_PATTERN = System.getProperty("FILE_PATTERN", "^/.*"); // TODO 1560: Absolute Path Traversal - fix - determine the pattern
	private X509Certificate cert = null;
	private String commonName = null;
	private String organizationName = null;
	private List organizationUnitList = null;
	private String country = null;
	private String hkbrn = null;
	private String coicor = null;
	private int coicorTypeFlag = ICASpecificDataExtractable.COICOR_TYPE_UNKNOWN;
	private String issuerCACommonName = null;
	private String issuerCAOrganizationName = null;
	private String issuerCAOrganizationUnit = null;
	private String issuerCACountry = null;
	private String certificateSerialNumber = null;

	//resolved from subject alternative names
	private String otherName = null;
	private String rfc82Name = null;
	private String dNSName = null;
	private String x400Address = null;
	private String directoryName = null;
	private String ediPartyName = null;
	private String uniformResourceIdentifier = null;
	private String iPAddress = null;
	private String registeredID = null;
	private String issuerDNName = null;

	//Other derived fields
	private int ca = ICASpecificDataExtractable.CA_UNKNOWN; //$IGN_Private_field_is_never_written$<working as intended> //$IGN_Use_local_variable_instead_of_field$<working as intended>
	private int certType = ICASpecificDataExtractable.CERTIFICATE_TYPE_UNKNOWN; //$IGN_Private_field_is_never_written$<working as intended> //$IGN_Use_local_variable_instead_of_field$<working as intended>
	private int organizationType = ICASpecificDataExtractable.ORGANIZATION_TYPE_UNKNOWN;

	/**
	 * Extract the information from the certificate as constructed.
	 * @param cert the X509Certificate instance.
	 */
	public X509CertificateInfoExtractor(X509Certificate cert) {
		this.cert = cert;

		Principal prin = this.cert.getSubjectDN();
		String subjectdn = prin.getName();
		StringTokenizer token = new StringTokenizer(subjectdn, ",");

		while (token.hasMoreElements()) {
			String element = (String) token.nextElement();
			element = element.trim();
			if (element.startsWith(X500PrincipalHelper.CN) || element.startsWith(X500PrincipalHelper.cn)) {
				commonName = extractValue(element);
			} else if (element.startsWith(X500PrincipalHelper.OU) || element.startsWith(X500PrincipalHelper.ou)) {
				if (this.organizationUnitList == null) {
					this.organizationUnitList = new ArrayList();
				}
				this.organizationUnitList.add(extractValue(element));
			} else if (element.startsWith(X500PrincipalHelper.O) || element.startsWith(X500PrincipalHelper.o)) {
				this.organizationName = extractValue(element);
			} else if (element.startsWith(X500PrincipalHelper.C) || element.startsWith(X500PrincipalHelper.c)) {
				this.country = extractValue(element);
			}
		}

		try {
			Collection subjectAN = cert.getSubjectAlternativeNames();
			if (subjectAN != null) { //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
				Iterator itor = subjectAN.iterator();
				while (itor.hasNext()) {
					List list = (List) itor.next(); //$IGN_Use_interface_references_to_collection$<working as intended>

					switch ( ( (Integer) list.get(0) ).intValue()) {
					case 0:
						otherName = obtainString(list.get(1));
						break;
					case 1:
						this.rfc82Name = obtainString(list.get(1));
						break;
					case 2:
						this.dNSName = obtainString(list.get(1));
						break;
					case 3:
						this.x400Address = obtainString(list.get(1));
						break;
					case 4:
						this.directoryName = obtainString(list.get(1));
						break;
					case 5:
						this.ediPartyName = obtainString(list.get(1));
						break;
					case 6:
						this.uniformResourceIdentifier = obtainString(list.get(1));
						break;
					case 7:
						this.iPAddress = obtainString(list.get(1));
						break;
					case 8:
						this.registeredID = obtainString(list.get(1));
						break;
					default:
						break;
					}
				}
			}
		} catch (CertificateParsingException e) {
			e.printStackTrace(); //$IGN_Avoid_calling_printStackTrace_method_of_Throwable_objects$<main method>
		}

		Principal issuerCAPrin = this.cert.getIssuerDN();
		String issuerSubjectDN = issuerCAPrin.getName();
		token = new StringTokenizer(issuerSubjectDN, ",");

		while (token.hasMoreElements()) {
			String element = (String) token.nextElement();
			element = element.trim();
			if (element.startsWith(X500PrincipalHelper.CN) || element.startsWith(X500PrincipalHelper.cn)) {
				this.issuerCACommonName = extractValue(element);
			} else if (element.startsWith(X500PrincipalHelper.OU) || element.startsWith(X500PrincipalHelper.ou)) {
				this.issuerCAOrganizationUnit = extractValue(element);
			} else if (element.startsWith(X500PrincipalHelper.O) || element.startsWith(X500PrincipalHelper.o)) {
				this.issuerCAOrganizationName = extractValue(element);
			} else if (element.startsWith(X500PrincipalHelper.C) || element.startsWith(X500PrincipalHelper.c)) {
				this.issuerCACountry = extractValue(element);
			}
		}

		//certificateSerialNumber
		this.certificateSerialNumber = cert.getSerialNumber().toString(); //$IGN_Avoid_Using_toString_to_convert_BigInteger_to_String$<working as intended>

		//issuer dn name
		String temp = X500PrincipalHelper.getOrderedRelativeDistinguishedName(cert.getIssuerX500Principal(),
				X500PrincipalHelper.getDefaultOrder());
		this.issuerDNName = temp;

		ICASpecificDataExtractable caEx = null;
		//Check RCA
		switch (this.checkRCA()) {
		case ICASpecificDataExtractable.CA_HONGKONG_POST:
		case ICASpecificDataExtractable.CA_HONGKONG_POST_TRIAL:
			caEx = new HongkongPostDataExtractor(this);
			break;
		case ICASpecificDataExtractable.CA_DIGISIGN:
		case ICASpecificDataExtractable.CA_DIGISIGN_TRIAL:
			caEx = new DigiSignDataExtractor(this);
			break;
		case ICASpecificDataExtractable.CA_HITRUST:
		case ICASpecificDataExtractable.CA_HITRUST_TRIAL:
			caEx = new HiTrustDataExtractor(this);
			break;
		default:
			caEx = new GenericCADataExtractor(this);
			break;
		}

		this.hkbrn = caEx.getBRN();
		this.coicor = caEx.getCOICOR();
		this.coicorTypeFlag = caEx.getCOICORType();
		this.organizationType = caEx.getOrganizationType();
	}

	/**
	 * Get the certificate serial number.
	 * @return the certificate serial number.
	 */
	public String getCertificateSerialNumber() {
		return certificateSerialNumber;
	}

	/**
	 * Get the Certificate of Incorporation/Registration number.
	 * @return the Certificate of Incorporation/Registration number.
	 */
	public String getCoicor() {
		return coicor;
	}

	/**
	 * Get the common name (CN).
	 * @return the common name.
	 */
	public String getCommonName() {
		return commonName;
	}

	/**
	 * Get the email address.
	 * @return the email address.
	 */
	public String getEmailAddress() {
		return rfc82Name;
	}

	/**
	 * Get the Hong Kong Business Registration Number.
	 * @return the Hong Kong Business Registration Number.
	 */
	public String getHkbrn() {
		return hkbrn;
	}

	/**
	 * Get the Issuer CA Common Name (Issuer CN).
	 * @return the issuer CA Common Name.
	 */
	public String getIssuerCACommonName() {
		return issuerCACommonName;
	}

	/**
	 * Get the X509Certificate.
	 * @return the X509Certificate.
	 */
	public X509Certificate getCertificate() {
		return cert;
	}

	/**
	 * Get the organizationUnit (OU).
	 * @return the organization unit.
	 */
	public List getOrganizationUnitList() {
		return organizationUnitList;
	}

	/**
	 * Get the last element of the organizationUnit(OU)
	 * @deprecated
	 * @return the last element of organization unit
	 */
	public String getOrganizationUnit() {
		String returnValue = null;
		if (organizationUnitList != null) {
			returnValue = (String) organizationUnitList.get(organizationUnitList.size() - 1);
		}
		return returnValue;
	}

	/**
	 * Get the organizationName (ON).
	 * @return the organization name.
	 */
	public String getOrganizationName() {
		return organizationName;
	}

	/**
	 * Get the country (C).
	 * @return the country.
	 */
	public String getCountry() {
		return country;
	}

	/**
	 * Get the directory name (DN).
	 * @return the directory name.
	 */
	public String getDirectoryName() {
		return directoryName;
	}

	/**
	 * Get the DNS name.
	 * @return the DNS name.
	 */
	public String getDNSName() {
		return dNSName;
	}

	/**
	 * Get the edi party name. (Electronic Data Interchange)
	 * @return the ediPartyName.
	 */
	public String getEdiPartyName() {
		return ediPartyName;
	}

	/**
	 * Get the IP address.
	 * @return the iPAddress.
	 */
	public String getIPAddress() {
		return iPAddress;
	}

	/**
	 * Get the other name.
	 * @return the otherName.
	 */
	public String getOtherName() {
		return otherName;
	}

	/**
	 * Get the registered ID.
	 * @return the registered ID.
	 */
	public String getRegisteredID() {
		return registeredID;
	}

	/**
	 * Get the RFC82 name.
	 * @return the rfc82Name.
	 */
	public String getRfc82Name() {
		return rfc82Name;
	}

	/**
	 * Get the uniform resource identifier.
	 * @return the uniform resource identifier.
	 */
	public String getUniformResourceIdentifier() {
		return uniformResourceIdentifier;
	}

	/**
	 * Get the X400 address.
	 * @return the x400Address.
	 */
	public String getX400Address() {
		return x400Address;
	}

	/**
	 * Get the Issuer CA country.
	 * @return the issuer CA country.
	 */
	public String getIssuerCACountry() {
		return issuerCACountry;
	}

	/**
	 * Get the Issuer CA organization name.
	 * @return the issuer CA organization name.
	 */
	public String getIssuerCAOrganizationName() {
		return issuerCAOrganizationName;
	}

	/**
	 * Get the Issuer CA organization unit.
	 * @return the issuer CA organization unit.
	 */
	public String getIssuerCAOrganizationUnit() {
		return issuerCAOrganizationUnit;
	}

	/**
	 * Get the Issuer DN name. RFC 2253 format.
	 * @return the issuerDNName.
	 */
	public String getIssuerDNName() {
		return issuerDNName;
	}

	/**
	 * Get the base 64 encoded certificate.
	 * @return base 64 encoded certificate.
	 */
	public String getBase64EncodedCert() {
		try {
			byte[] encodedCert = this.cert.getEncoded();
			String b64EncodedCert = new String(BASE64Coder.encode(encodedCert));
			return b64EncodedCert;
		} catch (CertificateEncodingException e) {
			e.printStackTrace(); //should not happen //$IGN_Avoid_calling_printStackTrace_method_of_Throwable_objects$<main method>
			return null;
		}
	}

	/**
	 * Get the Get Certificate of Incorporation/Registration type.
	 * @return the coicorTypeFlag.
	 */
	public int getCoicorTypeFlag() {
		return coicorTypeFlag;
	}

	/**
	 * Get the CA.
	 * @return the Certificate Authority.
	 * @see ICASpecificDataExtractable ICASpecificDataExtractable.CA_* for the list of possible return values.
	 */
	public int getCa() {
		return ca;
	}

	/**
	 * Get the certificate type (personal, minor, server, etc).
	 * @return Returns the certType.
	 * @see ICASpecificDataExtractable ICASpecificDataExtractable.CERTIFICATE_TYPE_	 * for the list of possible return values.
	 */
	public int getCertType() {
		return certType;
	}

	/**
	 * Get the organization type (government, charity etc).
	 * @return Returns the organizationType.
	 * @see ICASpecificDataExtractable ICASpecificDataExtractable.ORGANIZATION_TYPE_* for the list of possible return values.
	 */
	public int getOrganizationType() {
		return organizationType;
	}

	private int checkRCA() {
		if ("HK".equals(this.issuerCACountry) //$IGN_Avoid_duplicate_string_literals$<readable>
				&& "Hongkong Post".equals(this.issuerCAOrganizationName) && this.issuerCACommonName != null
				&& this.issuerCACommonName.startsWith("Hongkong Post e-Cert CA")) {

			return ICASpecificDataExtractable.CA_HONGKONG_POST;

		}
		if ("HK".equals(this.issuerCACountry) && "Hongkong Post".equals(this.issuerCAOrganizationName)
				&& this.issuerCACommonName.startsWith("Hongkong Post Trial e-Cert CA")) {

			return ICASpecificDataExtractable.CA_HONGKONG_POST_TRIAL;

		}
		if ("HK".equals(this.issuerCACountry) && "DIGI-SIGN CERTIFICATION SERVICES LIMITED".equals(this.issuerCAOrganizationName)
				&& "BRN 31346952-000".equals(this.issuerCAOrganizationUnit) && "ID-CERT SIGNING CA CERT".equals(this.issuerCACommonName)) {

			return ICASpecificDataExtractable.CA_DIGISIGN;

		}
		if ("HK".equals(this.issuerCACountry) && "DIGI-SIGN CERTIFICATION SERVICES LIMITED".equals(this.issuerCAOrganizationName)
				&& "BRN 31346952-000".equals(this.issuerCAOrganizationUnit) && "ID-CERT CA (TRIAL)".equals(this.issuerCACommonName)) {

			return ICASpecificDataExtractable.CA_DIGISIGN_TRIAL;

		}
		if ("HK".equals(this.issuerCACountry) && "DIGI-SIGN CERTIFICATION SERVICES LIMITED".equals(this.issuerCAOrganizationName)
				&& "BRN 31346952-000".equals(this.issuerCAOrganizationUnit)
				&& "ID-CERT SIGNING CA CERT 1 (TRIAL)".equals(this.issuerCACommonName)) {

			return ICASpecificDataExtractable.CA_DIGISIGN_TRIAL;

		}

		if ("HiCert-L3 CA".equals(this.issuerCACommonName)
				&& "Terms of use at https://www.hitrust.com.hk/hicert/rpa (c)03".equals(this.issuerCAOrganizationUnit)
				&& "HiTRUST.COM (HK) Incorporated Limited".equals(this.issuerCAOrganizationName)) {

			return ICASpecificDataExtractable.CA_HITRUST;

		}
		if ("HiCERT-2048 Bits CA".equals(this.issuerCACommonName) && "For Test Purpose Only".equals(this.issuerCAOrganizationUnit)
				&& "HiTRUST.COM (HK) Incorporated Limited".equals(this.issuerCAOrganizationName)) {

			return ICASpecificDataExtractable.CA_HITRUST_TRIAL;

		}

		return ICASpecificDataExtractable.CA_UNKNOWN;
	}

	private String obtainString(Object byteArrOrString) {
		if (byteArrOrString instanceof String string) {
			return string;
		}
		if (byteArrOrString instanceof byte[] bytes) {
			return new String( bytes);
		}
		if (byteArrOrString instanceof Byte[] byteArr) {
			byte[] temp = new byte[byteArr.length];

			for (int i = 0; i < byteArr.length; i++) {
				temp[i] = byteArr[i].byteValue();
			}
			return new String(temp);
		}
		return null;
	}

	private String extractValue(String nameValPair) {
		int equalSignIndex = nameValPair.indexOf("=");
		if (equalSignIndex != -1) {
			return nameValPair.substring(equalSignIndex + 1, nameValPair.length()).trim();
		}
		return null;
	}

	/**
	 * Reads a X509certificate file and prints out the information.
	 * @param args &lt;path of certificate&gt;
	 * @throws Exception exception in operation.
	 */
	public static void main(String[] args)
			throws Exception { //$IGN_Always_comment_main_method$<working as intended>
		//FileInputStream fis = new FileInputStream(args[0]);
		FileInputStream fis = null;
		if (args.length >= 1) {
			String fileName = args[0];
			if (!StringUtils.checkPath(fileName, FILE_PATTERN)) {
				System.err.println("Usage: java hk.gov.gcis.rm.common.pki.utils.X509CertificateInfoExtractor <cert file>\nThe path of the cert file is not permitted."); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
				return;
			}
			fis = new FileInputStream(args[0] /* cert file */);
		} else {
			System.err.println("Usage: java hk.gov.gcis.rm.common.pki.utils.X509CertificateInfoExtractor <cert file>"); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
			return;
		}

		CertificateFactory cf = CertificateFactory.getInstance("X.509");
		X509Certificate readcert = (X509Certificate) cf.generateCertificate(fis);
		fis.close();

		X509CertificateInfoExtractor foo = new X509CertificateInfoExtractor(readcert);

		System.out.println("CN:" + foo.getCommonName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("COICOR:" + foo.getCoicor()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("COICOR TYPE:" + foo.getCoicorTypeFlag()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("EMAIL:" + foo.getEmailAddress()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("HKBRN:" + foo.getHkbrn()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("CA CN:" + foo.getIssuerCACommonName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("CA O:" + foo.getIssuerCAOrganizationName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("CA OU:" + foo.getIssuerCAOrganizationUnit()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("CA C:" + foo.getIssuerCACountry()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>

		//System.out.println("OU:"+foo.getOrganizationUnit()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		List ouList = foo.getOrganizationUnitList();
		if (ouList != null) {
			for (int i = 0; i < ouList.size(); i++) {
				System.out.println("OU[" + i + "]" + ouList.get(i));
			}
		}

		System.out.println("O:" + foo.getOrganizationName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("C:" + foo.getCountry()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("DIRECTORY:" + foo.getDirectoryName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("DNS:" + foo.getDNSName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("EDI:" + foo.getEdiPartyName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("IPADDR:" + foo.getIPAddress()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("OTHER NAME:" + foo.getOtherName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("REGISTERED ID:" + foo.getRegisteredID()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("EMAIL:" + foo.getRfc82Name()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("URI:" + foo.getUniformResourceIdentifier()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("X400 ADDR:" + foo.getX400Address()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("Issuer DN:" + foo.getIssuerDNName()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
		System.out.println("SERIAL:" + foo.getCertificateSerialNumber()); //$IGN_Avoid_standard_output_input_error$<main method> //$IGN_Remove_System_print_or_println_statements$<main method>
	}

}
