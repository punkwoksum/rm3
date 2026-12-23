package hk.gov.gcis.rm.common.utils.encrypt;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.security.GeneralSecurityException;
import java.security.spec.KeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.common.utils.RandomString;

import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.ENC_PREFIX;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_AUDITINFO_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_ENC_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_IV_KEY;
import static hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyAbstractHandler.PARAM_SALT_KEY;

/**
 * According to SRAA report suggested, this handler makes use of AES-GCM (Advanced Encryption Standard-Galois/Counter Mode).
 * </br></br>
 * Using the encryption info (IV, Salt, Encoded Password, Audit Info) stored in the Encryption Key file to encrypt the properties file.
 */
final class PBEWithHmacSHA512AndAES_GCM_Handler extends PBEAbstractHandler {

    private static final Logger logger = Logger.getLogger(PBEWithHmacSHA512AndAES_GCM_Handler.class);

    private static final String CIPHER = "AES/GCM/NoPadding";
    private static final String ALGORITHM = "PBEWithHmacSHA512AndAES_256";

    private static final int ITERATION_COUNT = 10000;
    private static final int PBE_KEY_LENGTH = 256;
    private static final String PBE_KEY_ALGORITHM = "AES";
    
    private static final int TAG_LENGTH_BIT = 128;
    
    private final Properties prop;
    private final String[] encPropNames;
    private final HashMap<String, Object> encInfoMap;
    private final EncryptionInfoKeyHandler infoKeyHandler;

    public PBEWithHmacSHA512AndAES_GCM_Handler(Properties prop, String[] encPropNames, HashMap<String, Object> encInfoMap,
                                               EncryptionInfoKeyHandler infoKeyHandler) {
        this.prop = prop;
        this.encPropNames = encPropNames;
        this.encInfoMap = encInfoMap;
        this.infoKeyHandler = infoKeyHandler;
    }

    /**
     * Decrypt the properties file using the given encryption info. (PARAM_IV_KEY, PARAM_SALT_KEY, PARAM_ENC_KEY, PARAM_AUDITINFO_KEY)
     *
     * @return A Map contains decrypted properties
     */
    @Override
    public HashMap<String, String> decrypt() throws Exception {
        HashMap<String, String> decryptedMap = new HashMap<>();
        try {
            final byte[] iv = (byte[]) encInfoMap.get(PARAM_IV_KEY);
            final byte[] saltByte = (byte[]) encInfoMap.get(PARAM_SALT_KEY);
            final String encKey = (String) encInfoMap.get(PARAM_ENC_KEY);
            final String auditInfoStr = (String) encInfoMap.get(PARAM_AUDITINFO_KEY);
            final String[] auditInfoEntries = auditInfoStr.split("\n");
            Set<String> auditInfoEntriesSet = new LinkedHashSet<>();
            Collections.addAll(auditInfoEntriesSet, auditInfoEntries);

            Cipher decrypter;

            int offset = auditInfoEntriesSet.size() - 1;
            byte[] offsetIv = Arrays.copyOfRange(iv, 0, iv.length - offset);

            final int encPrefixLen = ENC_PREFIX.length();
            for (String encPropName : encPropNames) {
                String encPropValue = prop.getProperty(encPropName);
                if (encPropValue.startsWith(ENC_PREFIX)) {
                    encPropValue = encPropValue.substring(encPrefixLen);
                    if (!auditInfoEntriesSet.contains(encPropName + "=" + encPropValue)) {
                        logger.logError("Use the wrong key file to decrypt the property [" + encPropName + "]");
                        throw new RuntimeException("Use the wrong key file to decrypt the property [" + encPropName + "]");
                    }
                    
                    decrypter = getCipher(offsetIv, saltByte, encKey, Cipher.DECRYPT_MODE);

                    String decryptValue = decrypt(encPropValue, decrypter);
                    decryptedMap.put(encPropName, decryptValue);

                } else {
                    // need to encrypt the property file again because at least one of properties is not encrypted
                    decryptedMap.put(NEED_TO_ENCRYPT_AGAIN, "true");
                }

                offset--;
                offsetIv = Arrays.copyOfRange(iv, 0, iv.length - offset);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return decryptedMap;
    }

    /**
     * Create a new instance of Cipher by using given IV, Salt, Password
     *
     * @param iv Initialisation Vector (IV) value used for PBE decryption/encryption  
     * @param saltByte byte[] for salt value, used in PBE decryption/encryption 
     * @param pwd password value used for PBE decryption/encryption 
     * @param decryptMode operation mode of Cipher
     *
     * @return Cipher, a decrypter for hk.gov.ogcio.gcis.rm.payment.common.utils.encrypt.PBEWithMD5AndDES_Handler#decrypt()
     *
     * @throws GeneralSecurityException when decryption/encryption error occurs
     */
    @Override
    Cipher getCipher(byte[] iv, byte[] saltByte, String pwd, int decryptMode) throws GeneralSecurityException {
        SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
        KeySpec spec = new PBEKeySpec(pwd.toCharArray(), saltByte, ITERATION_COUNT, PBE_KEY_LENGTH);
        SecretKey secretKey = new SecretKeySpec(factory.generateSecret(spec).getEncoded(), PBE_KEY_ALGORITHM);

        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(TAG_LENGTH_BIT, iv);

        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(decryptMode, secretKey, gcmParameterSpec);

        return cipher;
    }

    /**
     * Encrypt the properties file and generate Encryption Key file.  
     * 
     * @param propFile target properties file to be written
     * @param decryptedMap a decrypted properties (in HashMap formart) by using previous algorithm. 
     *                     When this param is <code>NULL</code>, that means the input properties file is in plain text formart.
     * 
     * @throws Exception when unknown situation occurs
     */
    @Override
    public void encrypt(File propFile, HashMap<String, String> decryptedMap) throws Exception {
        final HashMap<String, String> encryptedMap = new HashMap<>();

        final RandomString randomString = new RandomString(8);
        final RandomString random128bitString = new RandomString(16);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            StringBuilder auditInfoBuilder = new StringBuilder();
            
            final byte[] saltByte = randomString.nextString().getBytes(StandardCharsets.UTF_8);
            final byte[] iv = random128bitString.nextString().getBytes(StandardCharsets.UTF_8);
            String pwd = random128bitString.nextString();

            Cipher encrypter = null;

            baos.write(iv);
            
            for (String encPropName : encPropNames) {
                encrypter = getCipher(baos.toByteArray(), saltByte, pwd, Cipher.ENCRYPT_MODE);
                
                String propValue = prop.getProperty(encPropName);
                if (propValue.startsWith(ENC_PREFIX)) {
                    if (decryptedMap != null && decryptedMap.containsKey(encPropName)) {
                        propValue = decryptedMap.get(encPropName);

                    } else {
                        throw new RuntimeException("Fail to locate key file to decrypt the property [" + encPropName + "]");
                    }

                } else {
                    if (decryptedMap != null && decryptedMap.containsKey(encPropName)) {
                        propValue = decryptedMap.get(encPropName);
                    }
                }

                String encValue = encrypt(propValue, encrypter);
                encryptedMap.put(encPropName, encValue);
                auditInfoBuilder.append(encPropName)
                                .append("=")
                                .append(encValue)
                                .append("\n");

                byte[] newIv = new RandomString(1).nextString().getBytes(StandardCharsets.UTF_8);
                baos.write(newIv);
            }

            if (auditInfoBuilder.length() > 0) {
                auditInfoBuilder.deleteCharAt(auditInfoBuilder.length() - 1);
            }

            assert encrypter != null;
            infoKeyHandler.saveKeyFile(encrypter.getIV(), saltByte, pwd, auditInfoBuilder.toString(), propFile, prop);
            writeEncryptPropToPropFile(propFile, encryptedMap);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
    
    /**
     * Write the encrypted map to the file system
     * 
     * @param propFile target properties file to be written
     * @param encryptedMap encrypted map to be written
     *
     * @throws Exception when unknown situation occurs
     */
    private static void writeEncryptPropToPropFile(final File propFile, final HashMap<String, String> encryptedMap) throws Exception {
        List<String> srcFileLines = Files.readAllLines(propFile.toPath());
        List<String> outFileLines = new ArrayList<>();
        Set<String> encSet = encryptedMap.keySet();

        for (String line : srcFileLines) {
            int tokenIdx = line.indexOf("=");
            if (tokenIdx > 0) {
                String key = line.substring(0, tokenIdx).trim();
                if (PBEWithMD5AndDES_Handler.KEY_PASSWORD_SALT.equals(key) || PBEWithMD5AndDES_Handler.KEY_ENCRYPT_PASSWORD.equals(key)) {
                    continue;
                }

                if ("#".startsWith(key)) {
                    //the line is comment
                    outFileLines.add(line);

                } else if (encSet.contains(key)) {
                    //the value should be replaced encrypted value
                    outFileLines.add(key + "=" + ENC_PREFIX + encryptedMap.get(key));
                } else {
                    outFileLines.add(line);
                }

            } else {
                outFileLines.add(line);
            }
        }

        Files.write(propFile.toPath(), outFileLines, StandardCharsets.UTF_8, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
