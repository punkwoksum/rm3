package hk.gov.gcis.rm.keyservice.common;

import java.io.Serial;
import java.io.Serializable;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

import javax.crypto.SecretKey;

public class SerializableKeyEntry implements Serializable, KeyStore.Entry {

    /**
     * long serialVersionUID
     */
    @Serial
	private static final long serialVersionUID = 1L;

  private boolean privateKeyEntry = false;
  private boolean secretKeyEntry = false;   
  private X509Certificate certificate = null;
    
  private X509Certificate[] certificateChain = null;
    
  private PrivateKey privateKey = null;
    
  private SecretKey secretKey = null;

  public SerializableKeyEntry() {}

  public boolean isPrivateKeyEntry() {
    return privateKeyEntry;
  }

  public void setPrivateKeyEntry(boolean privateKeyEntry) {
    this.privateKeyEntry = privateKeyEntry;
  }

  public X509Certificate getCertificate() {
    return certificate;
  }

  public void setCertificate(X509Certificate certificate) {
    this.certificate = certificate;
  }

  public X509Certificate[] getCertificateChain() {
    return certificateChain;
  }

  public void setCertificateChain(X509Certificate[] certificateChain) {
    this.certificateChain = certificateChain;
  }

  public PrivateKey getPrivateKey() {
    return privateKey;
  }

  public void setPrivateKey(PrivateKey privateKey) {
    this.privateKey = privateKey;
    if (privateKey == null) { 
      this.privateKeyEntry = false;
    } else { 
      this.privateKeyEntry = true;
    }
  }

  public SecretKey getSecretKey() {
    return secretKey;
  }

  public void setSecretKey(SecretKey secretKey) {
    this.secretKey = secretKey;
    if (secretKey == null) { 
      this.secretKeyEntry = false;
    } else { 
      this.secretKeyEntry = true;
    }
            
  }

  public boolean isSecretKeyEntry() {
    return secretKeyEntry;
  }

  public void setSecretKeyEntry(boolean secretKeyEntry) {
    this.secretKeyEntry = secretKeyEntry;
  }
}

