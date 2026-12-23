package hk.gov.gcis.rm.keyservice.appserver.jwt;

import java.security.Key;
import java.util.Map;

import io.jsonwebtoken.LocatorAdapter;
import io.jsonwebtoken.io.Serializer;
import io.jsonwebtoken.jackson.io.JacksonSerializer;

/**
 * Based on the input serialization mode, return the appropriate Serializer for the JWT content serialization process
 */
public final class JJWTHeaderHelper {

    private JJWTHeaderHelper() {}

    /**
     * A Serializer used for JJWT 0.11.x
     */
    private static final Serializer<Map<String, ?>> LEGACY_JWS_SERIALIZER = new LegacySerializer();

    /**
     * A serializer used for JJWT 0.12.x or later that must strictly follow RFC 7519
     */
    private static final Serializer<Map<String, ?>> JWT_RFC_7519_SERIALIZER = new JacksonSerializer<>();

    /**
     * A key locator used for JJWT 0.12.x or later that must strictly follow RFC 7515
     */
    private static final JwsKeyLocator JWS_KEY_LOCATOR = new JwsKeyLocator();

    public static Serializer<Map<String, ?>> getSerializer(SerializeMode mode) {
        return switch (mode) {
            case LEGACY_JJWT_0_11_5 -> LEGACY_JWS_SERIALIZER;
            case JWT_RFC_7519 -> JWT_RFC_7519_SERIALIZER;
        };
    }

    public static LocatorAdapter<Key> getJwsKeyLocator() {
        return JWS_KEY_LOCATOR;
    }
}