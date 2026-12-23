package hk.gov.gcis.rm.keyservice.appserver.jwt;

import hk.gov.gcis.ss.common.utils.RestfulUtils;
import io.jsonwebtoken.LocatorAdapter;
import io.jsonwebtoken.ProtectedHeader;

import java.security.Key;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

/**
 * This key locator is used to adapt to the changes introduced in JJWT 0.12.x and later, which strictly follow the RFC 7515 specification.
 * According to the specification, the `x5c` field in the JWS header should be a JSON array of certificate value strings.
 * Using this key locator allows it to handle both a single string value and a JSON array of certificate value strings.
 */
final class JwsKeyLocator extends LocatorAdapter<Key> {

    @Override
    @SuppressWarnings("unchecked")
    public Key locate(ProtectedHeader header) {
        try {
            Object x5cObj = header.get("x5c");
            List<String> x5cList = x5cObj instanceof String x5cObjStr ? Collections.singletonList(x5cObjStr) : (List<String>) x5cObj;

            String certBase64 = x5cList.get(0);
            byte[] decoded = Base64.getDecoder().decode(certBase64);
            X509Certificate cert = RestfulUtils.getX509Certificate(decoded);

            return cert.getPublicKey();

        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
}