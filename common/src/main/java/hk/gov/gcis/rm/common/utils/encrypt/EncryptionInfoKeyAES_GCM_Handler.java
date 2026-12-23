package hk.gov.gcis.rm.common.utils.encrypt;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/**
 * An Encryption Key file handler which used to extract/save the Key file
 * Extract the key file format that was used on or after 2023.
 */
class EncryptionInfoKeyAES_GCM_Handler extends EncryptionInfoKeyAbstractHandler {

    public EncryptionInfoKeyAES_GCM_Handler(byte[] inEncryptInfoBytes) {
        super(inEncryptInfoBytes);
    }

    /**
     * Encryption file structure with delimiter 
     * 1st dynamic bytes: IV (based on the size of Audit Info)
     * 2nd 8 bytes: salt
     * 3rd 32 bytes: encoded 128-bit key (before encoded is 16 bytes, after encoded is 32 bytes)
     * 4th 16 bytes: MD5 checksum of the encrypted content to ensure user can't use a wrong key file by mistake
     *
     * @return the Map contains encryption info. Keys: PARAM_IV_KEY, PARAM_SALT_KEY, PARAM_ENC_KEY, PARAM_AUDITINFO_KEY
     */
    @Override
    public HashMap<String, Object> extract() {
        if (inEncryptInfoBytes == null || inEncryptInfoBytes.length == 0) {
            return new HashMap<>();
        }
        
        HashMap<String, Object> map = new HashMap<>();

        int tgtDelimCnt = 1;
        try (ByteArrayInputStream bais = new ByteArrayInputStream(inEncryptInfoBytes);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] array = new byte[1];
            while (bais.read(array, 0, array.length) != -1) {
                System.out.print((char) array[0]);
                if (ENCRYPT_INFO_DELIMITER == (char) array[0]) {
                    switch (tgtDelimCnt) {
                        case 1:
                            map.put(PARAM_IV_KEY, output.toByteArray());
                            break;
                        case 2:
                            map.put(PARAM_SALT_KEY, output.toByteArray());
                            break;
                        case 3:
                            String decodePwd = decodePwd(new String(output.toByteArray(), StandardCharsets.UTF_8));
                            map.put(PARAM_ENC_KEY, decodePwd);
                            break;
                    }

                    tgtDelimCnt++;
                    output.reset();
                    continue;
                }
                output.write(array, 0, array.length);
            }

            map.put(PARAM_AUDITINFO_KEY, output.toString());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return map;
    }
}
