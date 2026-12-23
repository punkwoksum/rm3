package hk.gov.gcis.rm.common.utils.encrypt;

import java.util.HashMap;
import java.util.Properties;

/**
 * A PBE handler creation factory 
 */
public class PBEHandlerFactory {

    /**
     * Create a PBE handler instance based on the given Algorithm type 
     * 
     * @param algorithms {@link Algorithms} type
     * @param prop target properties file to read
     * @param encPropNames the value of ENCRYPT_KEY_VALUE in array format
     * @param encInfoMap map of decrypted Encryption Info
     * @param infoKeyHandler an Encryption Key file handler which used to extract/save the Key file
     * 
     * @return PBEHandler
     */
    public static PBEAbstractHandler newHandler(Algorithms algorithms,
                                                Properties prop, String[] encPropNames, HashMap<String, Object> encInfoMap,
                                                EncryptionInfoKeyHandler infoKeyHandler) {
        switch (algorithms) {
            case ALGO_2014:
                return new PBEWithMD5AndDES_Handler(prop, encPropNames);
                
            case ALGO_2016:
                return new PBEWithHmacSHA256AndAES_Handler(prop, encPropNames, encInfoMap);

            default:
                return new PBEWithHmacSHA512AndAES_GCM_Handler(prop, encPropNames, encInfoMap, infoKeyHandler);
        }
    }
}
