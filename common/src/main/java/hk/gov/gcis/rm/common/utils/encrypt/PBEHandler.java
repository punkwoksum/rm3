package hk.gov.gcis.rm.common.utils.encrypt;

import java.io.File;
import java.util.HashMap;

public interface PBEHandler {

    HashMap<String, String> decrypt() throws Exception;

    void encrypt(File propFile, HashMap<String, String> decryptedMap) throws Exception;
}
