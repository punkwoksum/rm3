package hk.gov.gcis.rm.common.utils.encrypt;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * An EncryptionInfoKey handler creation factory 
 */
public class EncryptionInfoKeyHandlerFactory {

    public static EncryptionInfoKeyHandler newHandler(Path targetPropKeyPath) throws IOException {
        if (Files.exists(targetPropKeyPath)) {
            byte[] encInfoBytes = Files.readAllBytes(targetPropKeyPath);
            return isNewEncryptionInfoSet(encInfoBytes) ? new EncryptionInfoKeyAES_GCM_Handler(encInfoBytes)
                                                        : new EncryptionInfoKeyAES_Handler(encInfoBytes);
        }

        return new EncryptionInfoKeyAES_GCM_Handler(null);
    }

    /**
     * Determine the format of the Encryption Key file by reading every byte and finding the delimiters.
     * 
     * @param inEncryptInfoBytes byte array format of the Encryption Key file
     *                           
     * @return Boolean
     */
    private static boolean isNewEncryptionInfoSet(byte[] inEncryptInfoBytes) {
        if (inEncryptInfoBytes ==  null) return true;

        final int tgtDelimCnt = 3;
        int delimCnt = 0;

        try (ByteArrayInputStream bais = new ByteArrayInputStream(inEncryptInfoBytes)) {
            int b;
            System.out.println("Reading EncryptInfoBytes:");
            while ((b = bais.read()) != -1) {
                if (EncryptionInfoKeyAbstractHandler.ENCRYPT_INFO_DELIMITER == (char) b) {
                    delimCnt++;
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return tgtDelimCnt == delimCnt;
    }
}
