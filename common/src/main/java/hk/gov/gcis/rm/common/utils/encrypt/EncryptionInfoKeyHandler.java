package hk.gov.gcis.rm.common.utils.encrypt;

import java.io.File;
import java.util.HashMap;
import java.util.Properties;

public interface EncryptionInfoKeyHandler {

    HashMap<String, Object> extract();

    void saveKeyFile(byte[] iv, byte[] salt, String pwd, String auditInfo, File propFile, Properties prop) throws Exception;
}
