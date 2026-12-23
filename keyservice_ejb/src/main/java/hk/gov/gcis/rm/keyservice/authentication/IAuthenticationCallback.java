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
package hk.gov.gcis.rm.keyservice.authentication;

import java.io.Serializable;
import java.security.cert.Certificate;
import java.util.Properties;

/**
 * This interface provides an entry point for other authentication implementations.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.14  2012/02/07 05:49:41  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.13  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.12  2006/08/28 09:33:02  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.11  2006/07/11 14:14:00  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.10  2006/07/06 10:43:23  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.9  2006/06/23 12:56:42  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.8  2006/06/16 02:39:52  gary
 * <br/>Fix javadoc comments.
 * <br/>
 * <br/>Revision 1.7  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.6  2006/06/13 11:59:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.5  2006/05/17 02:26:06  gary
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
public interface IAuthenticationCallback extends Serializable {

  /**
   * Master keystore type.
   */
  public static final String MASTER_KEY_STORE_TYPE = "MASTER_KEY_STORE_TYPE";
	
  /**
   * Master keystore location.
   */
  public static final String MASTER_KEY_STORE_LOCATION = "MASTER_KEY_LOCATION";
	
  /**
   * Master key real alias.
   */
  public static final String MASTER_KEY_REAL_ALIAS = "MASTER_KEY_REAL_ALIAS";

  /**
   * Set master key password. Must be implemented.
   * @param masterKeyPassword Mater key password.
   */
  public void setMasterKeyPassword(char[] masterKeyPassword);

  /**
   * Set master key store password. Must be implemented.
   * @param password Master store password
   */
  public void setMasterStorePassword(char[] password);

  /**
   * Set hash algorithm
   */
  public void setHashAlgo(String hashAlgo);
  
  /**
   * Set cipher algorithm
   */
  public void setCipherAlgo(String cipherAlgo);
  
  /**
   * Set PBE KeyFac algorithm
   */
  public void setPBEKeyFacAlgo(String pbeKeyFacAlgo);
  
  /**
   * Get PBE KeyFac algorithm
   */
  public String getPBEKeyFacAlgo();
  
  /**
   * Set PBE KeyFac salt
   */
  public void setPBEKeyFacSalt(String pbeKeyFacSalt);
  
  /**
   * Get PBE KeyFac salt
   */
  public String getPBEKeyFacSalt();
  
  /**
   * Set PBE KeyFac iterations
   */
  public void setPBEKeyFacIterations(String pbeKeyFacIterations);
  
  /**
   * Get PBE KeyFac iterations
   */
  public String getPBEKeyFacIterations();
  
  /**
   * Set PBE Cipher algorithm
   */
  public void setPBECipherAlgo(String pbeCipherAlgo);
  
  /**
   * Get PBE Cipher algorithm
   */
  public String getPBECipherAlgo();

  /**
   * Set runtime properties. Must be implemented
   * @param runtimeProperties Runtime properties.
   */
  public void setRuntimeProperties(Properties runtimeProperties);

  /**
   * Initialization. Must be implemented.
   * @throws Exception exception in operation.
   */
  public void init()
    throws Exception;

  /**
   * Decryption. Must be implemented.
   * Decrypt a cipher text with master key.
   * @param cipherText Encrypted text.
   * @return decrypted bytes.
   */
  public byte[] decrypt(byte[] cipherText);

  /**
   * Encryption. Must be implemented
   * Encrypt a plain text with master key.
   * @param plainText Plain text.
   * @return encrypted bytes.
   */
  public byte[] encrypt(byte[] plainText);

  /**
   * Optional implementation -- return null if feature not supported.
   * @param messageToSign Message to be signed.
   * @return signature.
   */
  public byte[] sign(byte[] messageToSign);
  
 
  /**
   * Optional implementation -- return null if feature not supported.
   * @return Master certificate.
   */
  public Certificate getMasterCertificate();

  /**
   * Clear sensitive information. Must be implemented.
   */
  public void purge();
  
  /**
   * Optional implementation
   * @throws Exception
   */
  public void testPBE() throws Exception;
}
