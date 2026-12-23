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

import java.io.FileInputStream;
import java.io.Serial;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Properties;

import javax.crypto.Cipher;

import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.keyservice.PKIUtil;
import hk.gov.gcis.rm.common.javaee.LogBase;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.keyservice.common.Constants;

/**
 * Two phase authentication implementation.<br/>
 * <br/>
 * Operation mode: Online / Batch<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.18  2014/01/28 11:58:35  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.17  2013/09/17 08:04:42  marcus
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.16  2012/02/07 05:49:41  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.15  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.14  2006/10/31 10:25:21  gary
 * <br/>Change the JNDI.
 * <br/>
 * <br/>Revision 1.13  2006/10/20 11:03:03  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.12  2006/09/15 08:57:38  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.11  2006/09/07 10:43:59  gary
 * <br/>Updated algorithm for improved compatibility with JDK14 + BouncyCastle.
 * <br/>
 * <br/>Revision 1.10  2006/08/28 09:33:02  gary
 * <br/>Add change master key function.
 * <br/>
 * <br/>Revision 1.9  2006/07/11 14:14:00  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.8  2006/06/23 13:00:09  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.7  2006/06/15 07:33:59  edmond
 * <br/>Update comment for javadoc
 * <br/>
 * <br/>Revision 1.6  2006/05/17 02:26:06  gary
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
public final class TwoPhaseAuthenticationCallback extends LogBase implements IAuthenticationCallback { //$IGN_Do_not_declare_unnecessary_constructor$<working as intended>

	/**
	 * long serialVersionUID
	 */
	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$

  /**
   * Class name.
   */
  public static final String CLASS_NAME = "hk.gov.gcis.rm.keyservice.authentication.TwoPhaseAuthenticationCallback";

  private char[] masterKeyPassword;
  private char[] masterStorePassword;
  private Properties runtimeProperties;
  private PrivateKey privateKey;
  private PublicKey publicKey;
  private X509Certificate masterCert;
  private String hashAlgo;
  private String cipherAlgo;
  private String pbeKeyFacAlgo;
  private String pbeKeyFacSalt;
  private String pbeKeyFacIterations;
  private String pbeCipherAlgo;

  /**
   * Constructor.
   */
  public TwoPhaseAuthenticationCallback() {//$IGN_Always_explicitly_initialize_all_fields_in_a_constructor$<working as intended>
  }

  /**
   * Set master key password.
   * @param password Master key password.
   * @see IAuthenticationCallback#setMasterKeyPassword(char[])
   */
  public void setMasterKeyPassword(char[] password) {
    //copy across
    if (password != null) {
      masterKeyPassword = new char[password.length];
      System.arraycopy(password, 0, masterKeyPassword, 0, password.length);
    } else {
      masterKeyPassword = password;
    }
  }

  /**
   * Set master keystore password.
   * @param password Master keystore password.
   * @see IAuthenticationCallback#setMasterStorePassword(char[])
   */
  public void setMasterStorePassword(char[] password) {
    //copy across
    if (password != null) {
      masterStorePassword = new char[password.length];
      System.arraycopy(password, 0, masterStorePassword, 0, password.length);
    } else {
      masterStorePassword = null;
    }
  }

  /**
   * Set runtime properties.
   * @param  runtimeProperties runtime properties.
   * @see IAuthenticationCallback#setRuntimeProperties(java.util.Properties)
   */
  public void setRuntimeProperties(Properties runtimeProperties) {
    this.runtimeProperties = runtimeProperties;
  }

  /**
   * Initialization.
   *
   * @see IAuthenticationCallback#init()
   */
  public void init()
    throws Exception {
    //load keystore, read certificate
    String masterStoreType = runtimeProperties.getProperty(MASTER_KEY_STORE_TYPE);
    String masterStoreLocation = runtimeProperties.getProperty(MASTER_KEY_STORE_LOCATION);
    String masterKeyAlias = runtimeProperties.getProperty(MASTER_KEY_REAL_ALIAS);

    KeyStore ks = KeyStore.getInstance(masterStoreType);
    FileInputStream fis = new FileInputStream(masterStoreLocation);
    try {
      ks.load(fis, masterStorePassword);
      masterCert = (X509Certificate) ks.getCertificate(masterKeyAlias);
      privateKey = (PrivateKey) ks.getKey(masterKeyAlias, masterKeyPassword);
      publicKey = masterCert.getPublicKey();

      //test the setting
      String testString = "testing";
      if(testString.equals(new String(decrypt(encrypt(testString.getBytes()))))){
      }else{
    	  throw new SettingException();
      }
    } finally {
      fis.close();
    }
  }

  /**
   * Decrypt a cipher text using the master private key.
   * @param cipherText encrypted text
   * @return decrypted bytes.
   * @see IAuthenticationCallback#decrypt(byte[])
   */
  public byte[] decrypt(byte[] cipherText) {
	  if(cipherAlgo==null || cipherAlgo.trim().length()==0){
		  cipherAlgo = this.runtimeProperties.getProperty(Constants.PROPERTY_DEFAULT_CIPHER_ALGORITHM);
	  }

    try {
      Cipher cipher = Cipher.getInstance(cipherAlgo);
      cipher.init(Cipher.DECRYPT_MODE, privateKey);
      return cipher.doFinal(cipherText);
    } catch (Exception e) { //$IGN_Always_use_caught_exception$<working as intended>
      e.printStackTrace();
      return null;
    }
  }

  /**
   * Encrypt a plain text using the master certificate.
   * @param plainText plain text to be encrypted.
   * @return encrypted bytes.
   * @see IAuthenticationCallback#encrypt(byte[])
   */
  public byte[] encrypt(byte[] plainText) {
	  if(cipherAlgo==null || cipherAlgo.trim().length()==0){
		  cipherAlgo = this.runtimeProperties.getProperty(Constants.PROPERTY_DEFAULT_CIPHER_ALGORITHM);
	  }

    try {
      Cipher cipher = Cipher.getInstance(cipherAlgo);
      cipher.init(Cipher.ENCRYPT_MODE, publicKey);
      return cipher.doFinal(plainText);
    } catch (Exception e) { //$IGN_Always_use_caught_exception$<working as intended>
    	e.printStackTrace();
      return null;
    }
  }

  /**
   * Sign a message.
   * @param  messageToSign Message to sign.
   * @return signature.
   * @see IAuthenticationCallback#sign(byte[])
   */
  public byte[] sign(byte[] messageToSign) {

	  if(hashAlgo==null || hashAlgo.trim().length()==0){
		  hashAlgo = this.runtimeProperties.getProperty(Constants.PROPERTY_DEFAULT_HASH_ALGORITHM);
	  }

    try {

      StringBuffer sigAlgo = new StringBuffer(30);
      sigAlgo.append(hashAlgo);
      sigAlgo.append("with");
      sigAlgo.append(masterCert.getPublicKey().getAlgorithm());

      Signature sig = Signature.getInstance(sigAlgo.toString());
      sig.initSign(privateKey);
      sig.update(messageToSign);
      return sig.sign();
    } catch (Exception e) { //$IGN_Always_use_caught_exception$<working as intended>
      return null;
    }
  }

  /**
   * Get the master certificate.
   * @return  master certificate.
   * @see IAuthenticationCallback#getMasterCertificate()
   */
  public Certificate getMasterCertificate() {
    return masterCert;
  }

  /**
   * Clear all sensitive data.
   * @see IAuthenticationCallback#purge()
   */
  public void purge() {
    if (masterKeyPassword != null) {
      Arrays.fill(masterKeyPassword, ' '); //$IGN_Use_constants_for_char_literals$<readable>
    }
    if (masterStorePassword != null) {
      Arrays.fill(masterStorePassword, ' '); //$IGN_Use_constants_for_char_literals$<readable>
    }
    privateKey = null;
    masterKeyPassword = null;
    masterStorePassword = null;
  }

	public void testPBE() throws Exception {
		String testString = "testing";
		String testPassword = "testpassword";
		PKIUtil pkiUtil = new PKIUtil(this.runtimeProperties);
		if (!testString.equals(new String(pkiUtil.passwordBaseDecrypt(
						pkiUtil.passwordBaseEncrypt(StringUtils.convert2ByteArray(testString.toCharArray()), testPassword.toCharArray(), pbeKeyFacAlgo, 
								BASE64Coder.decode(pbeKeyFacSalt.getBytes(PKIUtil.DEFAULT_ENCODING)), 
								Integer.parseInt(pbeKeyFacIterations), pbeCipherAlgo, true),
						testPassword.toCharArray(), pbeKeyFacAlgo, 
						BASE64Coder.decode(pbeKeyFacSalt.getBytes(PKIUtil.DEFAULT_ENCODING)), 
						Integer.parseInt(pbeKeyFacIterations), pbeCipherAlgo, true)))) {
			throw new SettingException();
		}
	}

	public void setHashAlgo(String hashAlgo) {
		this.hashAlgo =hashAlgo;
	}

	public void setCipherAlgo(String cipherAlgo) {
		this.cipherAlgo =cipherAlgo;
	}
	
	public void setPBEKeyFacAlgo(String pbeKeyFacAlgo) {
		this.pbeKeyFacAlgo = pbeKeyFacAlgo;
	}
	
	public String getPBEKeyFacAlgo() {
		return pbeKeyFacAlgo;
	}
	
	public void setPBEKeyFacSalt(String pbeKeyFacSalt) {
		this.pbeKeyFacSalt = pbeKeyFacSalt;
	}

	public String getPBEKeyFacSalt() {
		return pbeKeyFacSalt;
	}

	public void setPBEKeyFacIterations(String pbeKeyFacIterations) {
		this.pbeKeyFacIterations = pbeKeyFacIterations;
	}

	public String getPBEKeyFacIterations() {
		return pbeKeyFacIterations;
	}
	
	public void setPBECipherAlgo(String pbeCipherAlgo) {
		this.pbeCipherAlgo = pbeCipherAlgo;
	}

	public String getPBECipherAlgo() {
		return pbeCipherAlgo;
	}
}
