package hk.gov.gcis.rm.common.utils.encrypt;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/**
 * An Encryption Key file handler which used to extract/save the Key file.
 * Extract the key file format that was used before 2023.
 */
class EncryptionInfoKeyAES_Handler extends EncryptionInfoKeyAbstractHandler {

    public EncryptionInfoKeyAES_Handler(byte[] inEncryptInfoBytes) {
        super(inEncryptInfoBytes);
    }

    /**
     * Encryption file structure
     * 1st 16 bytes: IV
     * 2nd 8 bytes: salt
     * 3rd 32 bytes: encoded 128-bit key (before encoded is 16 bytes, after encoded is 32 bytes)
     * 4th 16 bytes: MD5 checksum of the encrypted content to ensure user can't use a wrong key file by mistake
     *
     * @return the Map contains encryption info. Keys: PARAM_IV_KEY, PARAM_SALT_KEY, PARAM_ENC_KEY, PARAM_AUDITINFO_KEY
     */
    @Override
    public HashMap<String, Object> extract() {
        HashMap<String, Object> map = new HashMap<>();

        byte[] iv = new byte[16];
        System.arraycopy(inEncryptInfoBytes, 0, iv, 0, iv.length);

        byte[] saltByte = new byte[8];
        System.arraycopy(inEncryptInfoBytes, iv.length, saltByte, 0, saltByte.length);

        byte[] pwdByte = new byte[32];
        System.arraycopy(inEncryptInfoBytes, iv.length + saltByte.length, pwdByte, 0, pwdByte.length);

        int auditInfoLength = inEncryptInfoBytes.length - (iv.length + saltByte.length + pwdByte.length);
        byte[] auditInfoByte = new byte[auditInfoLength];
        System.arraycopy(inEncryptInfoBytes, iv.length + saltByte.length + pwdByte.length, auditInfoByte, 0, auditInfoLength);

        String decodePwd = decodePwd(new String(pwdByte, StandardCharsets.UTF_8));

        map.put(PARAM_IV_KEY, iv);
        map.put(PARAM_SALT_KEY, saltByte);
        map.put(PARAM_ENC_KEY, decodePwd);
        map.put(PARAM_AUDITINFO_KEY, new String(auditInfoByte));

        return map;
    }
}
