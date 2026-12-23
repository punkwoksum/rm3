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

/**
 * For programs to tell Keysevice which portion of XML should be encrypted.<br/>
 * Example Code:
 * <code>
 EncryptionPartVO[] parts = new EncryptionPartVO[2];
 parts[0] = new EncryptionPartVO();
 parts[0].setEncryptNodeName("XMLNodeToEncrypt");
 parts[0].setEncryptNodeNS("uri:LogTestService2");
 parts[0].setEncryptMethod(EncryptionPartVO.ENCRYPT_METHOD_ELEMENT);  //encrypt element content.

 parts[1] = new EncryptionPartVO();
 parts[1].setEncryptNodeName("SensitiveDataNode");
 parts[1].setEncryptNodeNS("http://www.ogcio.gov.hk/egis/rm/tp");
 parts[1].setEncryptMethod(EncryptionPartVO.ENCRYPT_METHOD_ELEMENT);  //encrypt element content.

 Message soapMsg = getSOAPMessage();
 Document encryptedMsg =  pkiutil.encryptSOAPMessageWithWssX509( soapMsg.getSOAPEnvelope().getAsDocument(),"myFriendlyAlias", parts );
 FileWriter fwAfter = new FileWriter("AfterEnc.xml");
 XMLUtils.PrettyElementToWriter(encryptedMsg.getDocumentElement(), fwAfter);
 fwAfter.close();
 </code>
 *
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2006/10/20 11:03:26  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/07/11 13:04:18  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/06 10:19:11  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.2  2006/05/16 08:27:30  gary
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
public class EncryptionPartVO implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<working as intended>

  /**
   * Encrypt by element content.
   */
  public static final String ENCRYPT_METHOD_ELEMENT = "element";

  private String encryptNodeName;
  private String encryptNodeNS;
  private String encryptMethod;

  /**
   * Get the encryption method.
   * @return Returns the encryptMethod.
   */
  public String getEncryptMethod() {
    return encryptMethod;
  }

  /**
   * Set the encryption method.
   * @param encryptMethod The encryptMethod to set.
   */
  public void setEncryptMethod(String encryptMethod) {
    this.encryptMethod = encryptMethod;
  }

  /**
   * Get the encryption node name.
   * @return Returns the encryptNodeName.
   */
  public String getEncryptNodeName() {
    return encryptNodeName;
  }

  /**
   * Set the encryption node.
   * @param encryptNodeName The encryptNodeName to set.
   */
  public void setEncryptNodeName(String encryptNodeName) {
    this.encryptNodeName = encryptNodeName;
  }

  /**
   * Get the encryption node namespace.
   * @return Returns the encryptNodeNS.
   */
  public String getEncryptNodeNS() {
    return encryptNodeNS;
  }

  /**
   * Set the encryption node namespace.
   * @param encryptNodeNS The encryptNodeNS to set.
   */
  public void setEncryptNodeNS(String encryptNodeNS) {
    this.encryptNodeNS = encryptNodeNS;
  }

}
