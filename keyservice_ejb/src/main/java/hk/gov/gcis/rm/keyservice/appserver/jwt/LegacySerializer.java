package hk.gov.gcis.rm.keyservice.appserver.jwt;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.jsonwebtoken.io.SerializationException;
import io.jsonwebtoken.io.Serializer;
import io.jsonwebtoken.jackson.io.JacksonSerializer;
import jakarta.ws.rs.core.MediaType;

/**
 * This legacy serializer is used to adapt to the changes introduced in JJWT 0.12.x and later, which strictly follow the RFC 7519 specification.
 * However, this also means that using this serializer will break RFC 7519 compliance.
 * <br/>
 * <ul>
 *     <li>The `x5c` field in the JWS header will be replaced with a single string rather than a string array</li>
 *     <li>The `cty` field in the JWS header will have the "application/" prefix re-applied</li>
 * </ul>
 */
final class LegacySerializer implements Serializer<Map<String, ?>> {

    private final JacksonSerializer<Map<String, ?>> delegate = new JacksonSerializer<>();

    @Override
    public byte[] serialize(Map<String, ?> map) throws SerializationException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        serialize(map, out);
        return out.toByteArray();
    }

    @Override
    public void serialize(Map<String, ?> map, OutputStream out) throws SerializationException {
        Map<String, Object> newMap = new HashMap<>(map);
        replaceX5C(newMap);
        replaceCty(newMap);
        delegate.serialize(newMap, out);
    }

    private static void replaceX5C(Map<String, Object> newMap) {
        Object x5c = newMap.get("x5c");
        if (x5c instanceof List<?> list && list.size() == 1) {
            // Replace the single-element list with its String element
            newMap.put("x5c", list.get(0));
        }
    }
    
    private static void replaceCty(Map<String, Object> newMap) {
        Object cty = newMap.get("cty");
        if (cty instanceof String ctyStr && MediaType.APPLICATION_JSON.contains(ctyStr)) {
            // Replace the cty element with the legacy one "application/json"
            newMap.put("cty", MediaType.APPLICATION_JSON);
        }
    }
}
