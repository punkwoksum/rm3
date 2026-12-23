package hk.gov.gcis.rm.common.utils.encrypt;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.StringUtils;

/**
 * This handler only provides a decryption function.
 * Using Salt and Password in the properties file to decrypt those encrypted value.
 * </br></br>
 * Please note that this handler no longer provides the encryption function.
 */
final class PBEWithMD5AndDES_Handler extends PBEAbstractHandler {

    public static final String KEY_PASSWORD_SALT = "PASSWORD_SALT"; //8 character
    public static final String KEY_ENCRYPT_PASSWORD = "ENCRYPT_PASSWORD";
    
    private static final String CIPHER = "PBEWithMD5AndDES/CBC/PKCS5Padding";
    private static final String ALGORITHM = "PBEWithMD5AndDES";

    private static final int ITERATION_COUNT = 20;

    private final Properties prop;
    private final String[] encPropNames;

    public PBEWithMD5AndDES_Handler(Properties prop, String[] encPropNames) {
        this.prop = prop;
        this.encPropNames = encPropNames;
    }

    /**
     * Decrypt the properties file using the Salt and Password in the properties file
     * 
     * @return A Map contains decrypted properties
     */
    @Override
    public HashMap<String, String> decrypt() {
        HashMap<String, String> decryptedMap = new HashMap<>();

        try {
            String oldSalt = prop.getProperty(KEY_PASSWORD_SALT);
            String oldPwd = prop.getProperty(KEY_ENCRYPT_PASSWORD);

            if (!StringUtils.isEmpty(oldPwd) && !StringUtils.isEmpty(oldSalt)) {
                for (String encPropName : encPropNames) {
                    Cipher decrypter = getCipher(null, oldSalt.getBytes(StandardCharsets.UTF_8), oldPwd, Cipher.DECRYPT_MODE);
                    String valueToDecrypt = prop.getProperty(encPropName);
                    String decryptedText = decrypt(valueToDecrypt, decrypter);
                    decryptedMap.put(encPropName, decryptedText);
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
     * @param iv Initialisation Vector (IV) will be ignored in this handler 
     * @param saltByte byte[] for salt value, used in PBE decryption
     * @param pwd password value used for PBE decryption 
     * @param decryptMode operation mode of Cipher (decryption only in the handler)
     * 
     * @return Cipher, a decrypter for hk.gov.ogcio.gcis.rm.payment.common.utils.encrypt.PBEWithMD5AndDES_Handler#decrypt()
     * 
     * @throws GeneralSecurityException when decryption error occurs
     */
    @Override
    Cipher getCipher(byte[] iv, byte[] saltByte, String pwd, int decryptMode) throws GeneralSecurityException {
        PBEParameterSpec pbeParameterSpec = new PBEParameterSpec(saltByte, ITERATION_COUNT);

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
