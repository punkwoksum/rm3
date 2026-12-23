package hk.gov.gcis.rm.payment.utils.fps;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;

import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.rm.payment.utils.QRCodeImageUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class FPSCodeDecoder {
    private static PaymentLogger logger = PaymentLogger.getLogger(FPSCodeDecoder.class);

    public enum FpsProxyIdType {
        FPS_ID,
        MOBILE_NUMBER,
        EMAIL_ADDR
    }

    public static Map<String, String> fpsQRTagDefMap;
    static {
        fpsQRTagDefMap = new HashMap<String, String>();
        fpsQRTagDefMap.put("00", "Payload Format Indicator");
        fpsQRTagDefMap.put("01", "Point of Initiation Method");
        fpsQRTagDefMap.put("2600", "Globally Unique Identifier");
        fpsQRTagDefMap.put("2601", "Clearing Code");
        fpsQRTagDefMap.put("2602", "FPS Identifier");
        fpsQRTagDefMap.put("2603", "Phone Number");
        fpsQRTagDefMap.put("2604", "Email Address");
        fpsQRTagDefMap.put("2605", "Merchant time-out time");
        fpsQRTagDefMap.put("2606", "Editable Transaction Amount Indicator");
        fpsQRTagDefMap.put("52", "Merchant Category Code");
        fpsQRTagDefMap.put("53", "Transaction Currency");
        fpsQRTagDefMap.put("54", "Transaction Amount");
        fpsQRTagDefMap.put("55", "Tip or Convenience Indicator");
        fpsQRTagDefMap.put("56", "Value of Convenience Fee Fixed");
        fpsQRTagDefMap.put("57", "Value of Convenience Fee Percentage");
        fpsQRTagDefMap.put("58", "Country Code");
        fpsQRTagDefMap.put("59", "Merchant Name");
        fpsQRTagDefMap.put("60", "Merchant City");
        fpsQRTagDefMap.put("61", "Postal Code");
        fpsQRTagDefMap.put("6201", "Bill Number-payment ID");
        fpsQRTagDefMap.put("6202", "Mobile Number");
        fpsQRTagDefMap.put("6203", "Store Label-egis app_id");
        fpsQRTagDefMap.put("6204", "Loyalty Number");
        fpsQRTagDefMap.put("6205", "Reference Label");
        fpsQRTagDefMap.put("6206", "Customer Label");
        fpsQRTagDefMap.put("6207", "Terminal Label-egis branch_code");
        fpsQRTagDefMap.put("6208", "Purpose of Transaction");
        fpsQRTagDefMap.put("6209", "Additional Consumer Data Request");
        fpsQRTagDefMap.put("63", "Cyclic Redundancy Check (CRC)");
        fpsQRTagDefMap.put("8001", "EGIS simulator payment URL");
        fpsQRTagDefMap.put("8101", "EGIS simulator payment URL");
        fpsQRTagDefMap.put("8201", "EGIS simulator payment URL");
    }

    /**
     * Generate FPS code payload for QR code generation
     * @param fpsCode FPS QR Code
     * @return payload string FPS code payload ready for QR code generation
     * @throws IllegalArgumentException When failed input validation
     */
    public Map<String, Object> decodeFpsQRCode(String fpsCode) throws IllegalArgumentException, Exception {
        if (fpsCode.length() < 1)
            throw new IllegalArgumentException("fpsCode cannot be empty ["+fpsCode+"]");

        String tmpFpsCode = fpsCode;
        String curTag;
        int curLen=0;
        String curTagVal;
        Map<String, Object> decodeMap = new HashMap<String, Object>();
        String subTag;
        String curSubTag;
        int curSubLen=0;
        String curSubTagVal;
        int curTagNumber;

        // Tag (26-51, 62, 80-99) will have sub TLV
        while (tmpFpsCode.length() > 0) {
            curTag = tmpFpsCode.substring(0,2);
            try {
                curLen = Integer.parseInt(tmpFpsCode.substring(2,4));
                curTagNumber = Integer.parseInt(curTag);
            } catch (Exception ex) {
                logger.logDebug("FPSCodeDecoder - decodeFpsQRCode Length is not valid: "+ex.toString());
                throw ex;
            }
            curTagVal = tmpFpsCode.substring(4,4+curLen);
            tmpFpsCode = tmpFpsCode.substring(4+curLen);

            switch(curTagNumber) {
                case 26: case 27: case 28: case 29:
                case 30: case 31: case 32: case 33: case 34: case 35: case 36: case 37: case 38: case 39:
                case 40: case 41: case 42: case 43: case 44: case 45: case 46: case 47: case 48: case 49:
                case 50: case 51:
                case 62:
                case 80: case 81: case 82: case 83: case 84: case 85: case 86: case 87: case 88: case 89:
                case 90: case 91: case 92: case 93: case 94: case 95: case 96: case 97: case 98: case 99:
                    subTag = curTagVal;
                    //System.out.println("[T,L,V]=["+curTag+","+curLen+","+curTagVal+"]");
                    while (subTag.length() > 0) {
                        curSubTag = subTag.substring(0,2);
                        try {
                            curSubLen = Integer.parseInt(subTag.substring(2,4));
                        } catch (Exception ex) {
                            logger.logDebug("FPSCodeDecoder - decodeFpsQRCode Length is not valid: "+ex.toString());
                            throw ex;
                        }
                        curSubTagVal = subTag.substring(4,4+curSubLen);
                        subTag = subTag.substring(4+curSubLen);
                        logger.logDebug("sub-tag[T,L,V]=["+curSubTag+"("+fpsQRTagDefMap.getOrDefault(curTag+curSubTag,curTag+curSubTag)+"),"+curSubLen+","+curSubTagVal+"]");
                        decodeMap.put(curTag+curSubTag,curSubTagVal);
                    };
                    break;
                default:
                    logger.logDebug("[T,L,V]=["+curTag+"("+fpsQRTagDefMap.getOrDefault(curTag,curTag)+"),"+curLen+","+curTagVal+"]");
                    decodeMap.put(curTag,curTagVal);
            }
        }
        //System.out.println("decodeMap:"+decodeMap);
        return decodeMap;
    }
}
