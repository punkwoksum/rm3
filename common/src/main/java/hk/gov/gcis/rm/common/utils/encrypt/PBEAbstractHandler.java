package hk.gov.gcis.rm.common.utils.encrypt;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

/**
 * An abstract PBE handler is used to provide common functions among sub PBE handlers.
 */
abstract public class PBEAbstractHandler implements PBEHandler {

    public static final String NEED_TO_ENCRYPT_AGAIN = "NEED_TO_ENCRYPT_AGAIN";

    abstract Cipher getCipher(byte[] iv, byte[] saltByte, String pwd, int decryptMode) throws GeneralSecurityException;

    /**
     * Decrypt a single property value using given decrypter
     *
     * @param str plain text format of a single property value
     * @param decrypter the decrypter
     * @return decrypted String value
     * @throws GeneralSecurityException when decryption error occurs
     */
    protected static String decrypt(String str, Cipher decrypter) throws GeneralSecurityException {
        byte[] dec = Base64.getDecoder().decode(str);
        byte[] utf8 = decrypter.doFinal(dec);
        return new String(utf8, StandardCharsets.UTF_8);
    }

    /**
     * Encrypt a single property value using given encrypter
     *
     * @param str plain text format of a single property value
     * @param encrypter the encrypter
     * @return encrypted String value
     * @throws GeneralSecurityException when encryption error occurs
     */
    protected static String encrypt(String str, Cipher encrypter) throws GeneralSecurityException {
        byte[] utf8 = str.getBytes(StandardCharsets.UTF_8);
        byte[] enc = encrypter.doFinal(utf8);
        return Base64.getEncoder().encodeToString(enc);
    }
}
