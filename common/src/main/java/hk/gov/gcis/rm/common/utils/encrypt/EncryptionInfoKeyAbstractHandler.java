package hk.gov.gcis.rm.common.utils.encrypt;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.StringUtils;

import static hk.gov.gcis.rm.common.utils.EncryptedPropertiesUtils.PROP_ENC_KEY_FILE_PATH;

/**
 * An abstract EncryptionInfoKey handler is used to provide common functions among sub EncryptionInfoKey handlers.
 */
abstract class EncryptionInfoKeyAbstractHandler implements EncryptionInfoKeyHandler {

    public static final char ENCRYPT_INFO_DELIMITER = '~';

    public static final String ENC_PREFIX = "{Enc}";
    public static final String PARAM_IV_KEY = "PARAM_IV_KEY";
    public static final String PARAM_SALT_KEY = "PARAM_SALT_KEY";
    public static final String PARAM_ENC_KEY = "PARAM_ENC_KEY";
    public static final String PARAM_AUDITINFO_KEY = "PARAM_AUDITINFO_KEY";
    
    protected final byte[] inEncryptInfoBytes;

    protected EncryptionInfoKeyAbstractHandler(byte[] inEncryptInfoBytes) {
        this.inEncryptInfoBytes = inEncryptInfoBytes;
    }

    /**
     * Decode the password in the Encrypted Key file
     *
     * @param inStr value of "PARAM_ENC_KEY"
     * @return decoded password string
     */
    protected static String decodePwd(String inStr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0, max = inStr.length(); i < max; i++) {
            int c = inStr.charAt(i);
            int ascii_c = c >> 4;
            char[] asciiChar = Character.toChars(ascii_c);
            sb.append(asciiChar);
        }

        return sb.toString();
    }
    
    /**
     * Save the Encryption Key file to file system  
     * 
     * @param ivBytes IV value used by Encrypter
     * @param saltBytes salt value used by Encrypter
     * @param pwd password value used by Encrypter
     * @param auditInfo audit info value used for checksum purposes.
     * @param propFile target properties file to be encrypted
     * @param prop get the PROP_ENC_KEY_FILE_PATH from the properties object
     * 
     * @throws Exception when I/O error occurs
     */
    @Override
    public void saveKeyFile(byte[] ivBytes, byte[] saltBytes, String pwd, String auditInfo, File propFile, Properties prop) throws Exception {
        Path targetKeyFilePath = Path.of(propFile.toPath().getParent().toString(), propFile.getName() + ".key");

        String encKeyFilePath = prop.getProperty(PROP_ENC_KEY_FILE_PATH);
        if (!StringUtils.isEmpty(encKeyFilePath)) {
            targetKeyFilePath = Path.of(encKeyFilePath);
        }

        final byte[] finalBytes;

        final byte[] encodedPwd = encodeToNonAscii(pwd);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            baos.write(ivBytes);
            baos.write(ENCRYPT_INFO_DELIMITER);
            baos.write(saltBytes);
            baos.write(ENCRYPT_INFO_DELIMITER);
            baos.write(encodedPwd);
            baos.write(ENCRYPT_INFO_DELIMITER);
            baos.write(auditInfo.getBytes(StandardCharsets.UTF_8));
            finalBytes = baos.toByteArray();
        }

        Files.write(targetKeyFilePath, finalBytes, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    /**
     * Avoid directly writing the password used by Encrypter, encode the password by shifting the char value.
     * 
     * @param pwd password value used by Encrypter
     * 
     * @return encoded password value
     * 
     * @throws Exception when I/O error occurs
     */
    protected byte[] encodeToNonAscii(final String pwd) throws Exception {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            for (int i = 0, max = pwd.length(); i < max; i++) {
                int code = pwd.charAt(i);
                int outOfAsciiCode = code << 4;
                char[] outOfAsciiChar = Character.toChars(outOfAsciiCode);
                byte[] resultBytes = new String(outOfAsciiChar).getBytes(StandardCharsets.UTF_8);
                baos.write(resultBytes);
            }

            return baos.toByteArray();
        }
    }
}
