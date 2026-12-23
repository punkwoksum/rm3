/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 * 
 ********************************************/
package hk.gov.gcis.rm.common.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import hk.gov.gcis.rm.common.utils.encrypt.Algorithms;
import hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyHandler;
import hk.gov.gcis.rm.common.utils.encrypt.EncryptionInfoKeyHandlerFactory;
import hk.gov.gcis.rm.common.utils.encrypt.PBEAbstractHandler;
import hk.gov.gcis.rm.common.utils.encrypt.PBEHandler;
import hk.gov.gcis.rm.common.utils.encrypt.PBEHandlerFactory;
import hk.gov.gcis.rm.common.logging.Logger;
import org.apache.commons.lang3.StringUtils;

/**
 * Utility class for handling encrypted properties file using Password Based Encryption.<br/>
 * This program will encrypt the properties specified by the property <code>ENCRYPT_KEY_VALUE</code>(multiple value are accepted by separating a character |).<br/>
 * The encryption info (salt, IV, and encryption key) will be by default stored in a key file "<property file name>.key" in the same directory as the properties file.<br/>
 * The encryption key file name and path can also be specified by the property <code>PROPERTIES_ENC_KEY_FILE_PATH</code>.<br/>
 * For existing application using the older version of Utility class, no extra steps need to be done other than ensure the encryption key file is readable only by the application user (not group readable).<br/>
 * <br/>
 * The following properties will be removed in the properties file:<br/>
 * - PASSWORD_SALT<br/>
 * - ENCRYPT_PASSWORD<br/>
 * <br/>
 * Encrypted key file structure:<br/>
 * 1st 16 bytes: IV<br/>
 * 2nd 8 bytes: salt<br/>
 * 3rd 32 bytes: encoded 128-bit key (before encoded is 16 bytes, after encoded is 32 bytes)<br/>
 * 4th audit info: audit info of the encrypted content to prevent user from using a wrong key file by mistake<br/>
 */
public class EncryptedPropertiesUtils {

    private static final Logger logger = Logger.getLogger(EncryptedPropertiesUtils.class);

    /**
     * The Constant SEPARATOR_REGX.
     */
    private static final String SEPARATOR_REGX = "\\|";

    /**
     * The Constant KEY_ENCRYPT_KEY_VALUE.
     */
    public static final String KEY_ENCRYPT_KEY_VALUE = "ENCRYPT_KEY_VALUE";

    /**
     * The Constant PROP_ENC_KEY_FILE_PATH.
     */
    public static final String PROP_ENC_KEY_FILE_PATH = "PROP_ENC_KEY_FILE_PATH";
    
    /**
     * Load properties from a properties file.
     *
     * @param propertiesFile filename of the properties file.
     * @return A new java.util.Properties instance loaded from given properties file.
     * @throws Exception the exception
     */
    public static Properties loadPropertiesFile(String propertiesFile) throws Exception {
        return loadPropertiesFile(new File(propertiesFile));
    }

    /**
     * Load properties from a properties file.
     *
     * @param propFile filename of the properties file.
     * @return A new java.util.Properties instance loaded from given properties file.
     * @throws Exception the exception
     */
    public static Properties loadPropertiesFile(File propFile) throws Exception {
        final Properties decryptedProp = new Properties();
        final Properties encryptedProp = new Properties();

        String[] encPropNames = getPropKeysToBeProcessed(propFile, encryptedProp);
        if (encPropNames == null) {
            //no encryptedProperty
            decryptedProp.load(Files.newInputStream(propFile.toPath()));

        } else {
            printPropKeysToBeProcessed(encPropNames);
            decryptedProp.putAll(encryptedProp);

            String encKeyFilePath = encryptedProp.getProperty(PROP_ENC_KEY_FILE_PATH);
            Path targetPropKeyPath =
                    StringUtils.isEmpty(encKeyFilePath) ? Path.of(propFile.toPath().getParent().toString(), propFile.getName() + ".key")
                                                        : Path.of(encKeyFilePath);
            EncryptionInfoKeyHandler keyHandler = EncryptionInfoKeyHandlerFactory.newHandler(targetPropKeyPath);
            HashMap<String, Object> encInfoMap = keyHandler.extract();
            
            PBEHandler aesGcmHandler = PBEHandlerFactory.newHandler(Algorithms.ALGO_2023, encryptedProp, encPropNames, encInfoMap, keyHandler);
            
            HashMap<String, String> oldAlgoDecryptedMap = tryDecryptUsingOldAlgorithm(encryptedProp, encPropNames, encInfoMap);
            if (!oldAlgoDecryptedMap.isEmpty()) {
                // migrate from old encrypt algorithm to new encrypt algorithm
                aesGcmHandler.encrypt(propFile, oldAlgoDecryptedMap);
                decryptedProp.putAll(oldAlgoDecryptedMap);

            } else if (!encInfoMap.isEmpty()) {
                HashMap<String, String> decryptResultMap = aesGcmHandler.decrypt();
                if (Boolean.parseBoolean(decryptResultMap.get(PBEAbstractHandler.NEED_TO_ENCRYPT_AGAIN))) {
                    aesGcmHandler.encrypt(propFile, decryptResultMap);
                }
                decryptedProp.putAll(decryptResultMap);

            } else {
                aesGcmHandler.encrypt(propFile, null);
            }
        }

        return decryptedProp;
    }

    private static String[] getPropKeysToBeProcessed(File propFile, Properties encryptedProp) throws IOException {
        String[] encPropNames = null;
        try (FileInputStream fis = new FileInputStream(propFile)) {
            encryptedProp.load(fis);
            String encKeyValues = encryptedProp.getProperty(KEY_ENCRYPT_KEY_VALUE);
            if (!StringUtils.isEmpty(encKeyValues)) {
                encPropNames = encKeyValues.split(SEPARATOR_REGX, -1);
            }
        }
        return encPropNames;
    }

    /**
     * Print the value of ENCRYPT_KEY_VALUE
     * 
     * @param encPropNames the value of ENCRYPT_KEY_VALUE in array format (split by SEPARATOR_REGX)
     */
    private static void printPropKeysToBeProcessed(String[] encPropNames) {
        logger.logInfo("Below property keys will be processed:");
        for (String encPropName : encPropNames) {
            logger.logInfo(encPropName);
        }
    }

    /**
     * This reads all keys from parameter inMap, of all property keys which
     * started with &quot;prefixName.&quot;<br/>
     * Then return a vector of all the values with key names satisfying the above condition.
     *
     * @param inMap The map of key value pair to read from.
     * @param prefixName The prefix of key to be matched. Example, if given "hk.gov", it will match all keys that started with &quot;hk.gov.&quot;.
     * 
     * @return List of all values with the given prefix with a full stop.
     */
    public static List<String> getProperties(Map<String, String> inMap, String prefixName) {
        List<String> result = new ArrayList<>();
        for (String key : inMap.keySet()) {
            if (key.startsWith(prefixName + '.')) {
                result.add(inMap.get(key));
            }
        }
        
        return result;
    }
    
    /**
     * As we do not know what algorithm was used to encrypt the properties file.
     * It needs to try the algorithms that were previously supported by this utility.
     * 
     * @param prop Proerties object of Encrypted properties file
     * @param encPropNames encrypted property name (the value of ENCRYPT_KEY_VALUE) 
     * @param encInfoMap map of decrypted Encryption Info
     *                   
     * @return a Map contains decrypted properties. If the previous algorithms cannot be used to decrypt the properties, return an empty map.
     * 
     * @throws Exception when a non-decryption error occurs
     */
    private static HashMap<String, String> tryDecryptUsingOldAlgorithm(Properties prop, String[] encPropNames,
                                                                       HashMap<String, Object> encInfoMap) throws Exception {
        HashMap<String, String> tempMap1 = PBEHandlerFactory.newHandler(Algorithms.ALGO_2014, prop, encPropNames, encInfoMap, null).decrypt();
        if (!tempMap1.isEmpty()) {
            return tempMap1;
        }

        if (!encInfoMap.isEmpty()) {
            return PBEHandlerFactory.newHandler(Algorithms.ALGO_2016, prop, encPropNames, encInfoMap, null).decrypt();
        }

        return new HashMap<>();
    }
}