package hk.gov.gcis.rm.keyservice.appserver.jwt;

/**
 * Serialization mode for JJWT
 */
public enum SerializeMode {
    /**
     * A mode for JJWT 0.11.x
     */
    LEGACY_JJWT_0_11_5,

    /**
     * A mode must strictly follow RFC 7519
     */
    JWT_RFC_7519
}
