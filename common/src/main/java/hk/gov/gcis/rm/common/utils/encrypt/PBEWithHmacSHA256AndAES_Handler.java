package hk.gov.gcis.rm.common.utils.encrypt;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

import hk.gov.gcis.rm.common.logging.Logger;

import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.ENC_PREFIX;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_AUDITINFO_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_ENC_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_IV_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_SALT_KEY;

/**
 * This handler only provides a decryption function.
 * Using the encryption info (IV , Salt, Encoded Password, Audit Info) stored in the Encryption Key file to encrypt the properties file.
 * </br></br>
 * Please note that this handler no longer provides the encryption function.
 */
final class PBEWithHmacSHA256AndAES_Handler extends PBEAbstractHandler {

    private static final Logger logger = Logger.getLogger(PBEWithHmacSHA256AndAES_Handler.class);

    private static final String CIPHER = "PBEWithHmacSHA256AndAES_128";
    private static final String ALGORITHM = "PBEWithHmacSHA256AndAES_128";
     
    static final int ITERATION_COUNT = 20;
    
    private final Properties prop;
    private final String[] encPropNames;
    private final HashMap<String, Object> encInfoMap;

    public PBEWithHmacSHA256AndAES_Handler(Properties prop, String[] encPropNames, HashMap<String, Object> encInfoMap) {
        this.prop = prop;
        this.encPropNames = encPropNames;
        this.encInfoMap = encInfoMap;
    }

    /**
     * Decrypt the properties file using the given encryption info. (PARAM_IV_KEY, PARAM_SALT_KEY, PARAM_ENC_KEY, PARAM_AUDITINFO_KEY)
     *
     * @return A Map contains decrypted properties
     */
    @Override
    public HashMap<String, String> decrypt() {
        HashMap<String, String> decryptedMap = new HashMap<>();
        
        try {
            byte[] iv = (byte[]) encInfoMap.get(PARAM_IV_KEY);
            byte[] saltByte = (byte[]) encInfoMap.get(PARAM_SALT_KEY);
            String encKey = (String) encInfoMap.get(PARAM_ENC_KEY);
            String auditInfoStr = (String) encInfoMap.get(PARAM_AUDITINFO_KEY);
            String[] auditInfoEntries = auditInfoStr.split("\n");

            Set<String> auditInfoEntriesSet = new HashSet<>();
            Collections.addAll(auditInfoEntriesSet, auditInfoEntries);

            Cipher decrypter = getCipher(iv, saltByte, encKey, Cipher.DECRYPT_MODE);

            final int encPrefixLen = ENC_PREFIX.length();
            for (String encPropName : encPropNames) {
                String encPropValue = prop.getProperty(encPropName);
                if (encPropValue.startsWith(ENC_PREFIX)) {
                    encPropValue = encPropValue.substring(encPrefixLen);
                    if (!auditInfoEntriesSet.contains(encPropName + "=" + encPropValue)) {
                        logger.logError("Use the wrong key file to decrypt the property [" + encPropName + "]");
                        throw new RuntimeException("Use the wrong key file to decrypt the property [" + encPropName + "]");
                    }

                    String decryptValue = decrypt(encPropValue, decrypter);
                    decryptedMap.put(encPropName, decryptValue);

                } else {
                    //need to encrypt the property file again because at least one of properties is not encrypted
                    decryptedMap.put(NEED_TO_ENCRYPT_AGAIN, "true");
                }
            }

        } catch (GeneralSecurityException pbeEx) {
            return new HashMap<>();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return decryptedMap;
    }

    /**
     * Create a new instance of Cipher by using given IV, Salt, Password
     *
     * @param iv Initialisation Vector (IV) value used for PBE decryption 
     * @param saltByte byte[] for salt value, used in PBE decryption
     * @param pwd password value used for PBE decryption 
     * @param decryptMode operation mode of Cipher (decryption only in the handler)
     *
     * @return Cipher, a decrypter for hk.gov.ogcio.gcis.rm.payment.common.utils.encrypt.PBEWithHmacSHA256AndAES_Handler#decrypt()
     *
     * @throws GeneralSecurityException when decryption error occurs
     */
    @Override
    Cipher getCipher(byte[] iv, byte[] saltByte, String pwd, int decryptMode) throws GeneralSecurityException {
        PBEParameterSpec pbeParameterSpec = new PBEParameterSpec(saltByte, ITERATION_COUNT, new IvParameterSpec(iv));

        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(ALGORITHM);
        SecretKey secretKey = secretKeyFactory.generateSecret(new PBEKeySpec(pwd.toCharArray()));

        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(decryptMode, secretKey, pbeParameterSpec);

        return cipher;
    }

    /**
     * Encryption function is no longer provided in the handler
     */
    @Override
    public void encrypt(File propFile, HashMap<String, String> decryptedMap) {
        /* do-nothing */
    }
}
