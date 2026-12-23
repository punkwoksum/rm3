/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai 
 * Tester: Guang Li 
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/ 
package hk.gov.gcis.rm.keyservice.vo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import org.w3c.dom.Document;

/**
 * Value object for storing signed XML data after a server &quot;fake&quot; signature
 * object has been generated.  This information need to be sent to client side separately
 * so that the client can base on this data to re-generate the signature.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/10/20 11:03:26  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/09/15 07:36:05  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 13:04:18  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/06 02:54:56  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 11:30:16  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/16 08:31:47  gary
 * <br/>Added comments
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class XMLSignatureDocumentVO implements Serializable {

	/**
	* long serialVersionUID
	*/
	@Serial
	private static final long serialVersionUID = 1L;
	
  private Document xmlDocument = null;
  private String canonicalizedSignedInfo = null;
  private String canonicalizedTimestamp = null;
  private Date signatureTimestamp = null;
	
  /**
   * Get the canonicalizedSignedInfo.
   * @return Returns the canonicalizedSignedInfo.
   */
  public String getCanonicalizedSignedInfo() {
    return canonicalizedSignedInfo;
  }

  /**
   * Set the canonicalizedSignedInfo.
   * @param canonicalizedSignedInfo The canonicalizedSignedInfo to set.
   */
  public void setCanonicalizedSignedInfo(String canonicalizedSignedInfo) {
    this.canonicalizedSignedInfo = canonicalizedSignedInfo;
  }

  /**
   * Get the canonicalizedTimestamp.
   * @return Returns the canonicalizedTimestamp.
   */
  public String getCanonicalizedTimestamp() {
    return canonicalizedTimestamp;
  }

  /**
   * Set the canonicalizedTimestamp.
   * @param canonicalizedTimestamp The canonicalizedTimestamp to set.
   */
  public void setCanonicalizedTimestamp(String canonicalizedTimestamp) {
    this.canonicalizedTimestamp = canonicalizedTimestamp;
  }

  /**
   * Get the xmlDocument.
   * @return Returns the xmlDocument.
   */
  public Document getXmlDocument() {
    return xmlDocument;
  }

  /**
   * Set the xmlDocument.
   * @param xmlDocument The xmlDocument to set.
   */
  public void setXmlDocument(Document xmlDocument) {
    this.xmlDocument = xmlDocument;
  }

  /**
   * The smallest unit of time with this object is minutes as it
   * is parsed from DatetimeUtils.CLIENT_DATE_FORMAT   = "yyyy/MM/dd HH:mm:ss".
   * @return Returns the signatureTimestamp.
   */
  public Date getSignatureTimestamp() {
    return signatureTimestamp;
  }

  /**
   * The smallest unit of time with this object is minutes as it
   * is parsed from DatetimeUtils.CLIENT_DATE_FORMAT   = "yyyy/MM/dd HH:mm:ss".
   * @param signatureTimestamp The signatureTimestamp to set.
   */
  public void setSignatureTimestamp(Date signatureTimestamp) {
    this.signatureTimestamp = signatureTimestamp;
  }
	
}
