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
package hk.gov.gcis.rm.common.utils.encoder;

import java.io.ByteArrayOutputStream;

/**
 * Base 64 coder.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2006/11/06 10:55:12  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:41:33  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:55:00  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class BASE64Coder {

  private BASE64Coder() {}
	
  /**
   * Base 64 encode a byte array.
   *
   *	@param data byte array to be base 64 encoded.
   *
   *	@return byte array in base 64 encoded form.
   */
  public static byte[] encode(byte[] data) {
    int remainderBy3 = data.length % 3;
    int outLength = ( ( data.length / 3 ) + ( ( remainderBy3 != 0 ) ? 1 : 0 ) ) * 4; //$IGN_Use_shift_operators$
    byte[] outBytes = new byte[outLength];
    int outIndex;
    int i;

    for (i = 0, outIndex = 0; i < ( data.length - remainderBy3 ); i += 3) {
      outBytes[outIndex++] = alphabet[ ( data[i] >>> 2 ) & LAST_6_BITS_MASK]; //$IGN_Avoid_shift_operators$<working as intended>
      outBytes[outIndex++] = alphabet[ ( ( data[i] << 4 ) & THIRD_TO_FOURTH_BITS_MASK ) //$IGN_Avoid_shift_operators$<working as intended>
        | ( ( data[i + 1] >>> 4 ) & LAST_4_BITS_MASK ) ]; //$IGN_Avoid_shift_operators$<working as intended>
      outBytes[outIndex++] = alphabet[ ( ( data[i + 1] << 2 ) & THIRD_TO_SIXTH_BITS_MASK ) //$IGN_Avoid_shift_operators$<working as intended>
        | ( ( data[i + 2] >>> 6 ) & LAST_2_BITS_MASK ) ]; //$IGN_Avoid_shift_operators$<working as intended>
      outBytes[outIndex++] = alphabet[data[i + 2] & LAST_6_BITS_MASK];
    }

    switch (remainderBy3) {
      case 1:
        outBytes[outIndex++] = alphabet[ ( data[i] >>> 2 ) //$IGN_Avoid_shift_operators$<working as intended>
          & LAST_6_BITS_MASK];
        outBytes[outIndex++] = alphabet[ ( ( data[i] << 4 ) & THIRD_TO_FOURTH_BITS_MASK ) ]; //$IGN_Avoid_shift_operators$<working as intended>
        break;

      case 2:
        outBytes[outIndex++] = alphabet[ ( data[i] >>> 2 ) //$IGN_Avoid_shift_operators$<working as intended>
          & LAST_6_BITS_MASK];
        outBytes[outIndex++] = alphabet[ ( ( data[i] << 4 ) & THIRD_TO_FOURTH_BITS_MASK ) //$IGN_Avoid_shift_operators$<working as intended>
          | ( ( data[i + 1] >>> 4 ) & LAST_4_BITS_MASK ) ]; //$IGN_Avoid_shift_operators$<working as intended>
        outBytes[outIndex++] = alphabet[ ( ( data[i + 1] << 2 ) & THIRD_TO_SIXTH_BITS_MASK ) ]; //$IGN_Avoid_shift_operators$<working as intended>
        break;
      default: //same as case 0:
        break;
    }

    while (outIndex < outBytes.length) {
      outBytes[outIndex++] = (byte) '='; //$IGN_Use_constants_for_char_literals$<working as intended>
    }
    return outBytes;
  }

  /**
   * Base 64 decode a byte array.
   *
   *	@param inData byte array to be base 64 decoded.
   *
   *	@return byte array in base 64 decoded form.
   */
  public static byte[] decode(byte[] inData) {
    int byteCount;
    int i;

    for (i = 0, byteCount = 0; i < inData.length; i++) {
      if (codes[inData[i]] >= 0) {
        byteCount++;
      }
    }

    if ( ( byteCount % 4 ) != 0) { //should throw exception here
      return null;
    }

    ByteArrayOutputStream byteOutStream = new ByteArrayOutputStream( //$IGN_Stream_not_closed$<working as intended>
      ( byteCount / 4 ) * 3); //$IGN_Use_shift_operators$<readable>

    byte[] byteBuf = new byte[4];
    int bufFilledSize;
    int outIndex;
    byte byteValue;
    for (i = 0, bufFilledSize = 0, outIndex = 0; i < inData.length; i++) {
      byteValue = codes[inData[i]];
      if (byteValue >= 0) {
        //if a valid byte, including '='
        byteBuf[bufFilledSize++] = ( byteValue == 64 ) ? -1 : byteValue;
        if (bufFilledSize == 4) {
          byteValue = (byte) ( ( ( byteBuf[0] << 2 ) & FIRST_6_BITS_MASK ) | ( ( byteBuf[1] >>> 4 ) & LAST_2_BITS_MASK ) ); //$IGN_Avoid_shift_operators$<working as intended>
          byteOutStream.write(byteValue);
          if (byteBuf[2] >= 0) {
            byteValue = (byte) ( ( ( byteBuf[1] << 4 ) & FIRST_4_BITS_MASK ) | ( ( byteBuf[2] >>> 2 ) & LAST_4_BITS_MASK ) ); //$IGN_Avoid_shift_operators$<working as intended>
            byteOutStream.write(byteValue);
          }
          if (byteBuf[3] >= 0) {
            byteValue = (byte) ( ( ( byteBuf[2] << 6 ) & FIRST_2_BITS_MASK ) | ( byteBuf[3] & LAST_6_BITS_MASK ) ); //$IGN_Avoid_shift_operators$<working as intended>
            byteOutStream.write(byteValue);
          }
          bufFilledSize = 0;
        }
      }
    }

    return byteOutStream.toByteArray();
  }

  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected methods -- END

  //private methods -- BEGIN
  //private methods -- END

  //private data members -- BEGIN
  //code characters for values 0..63
  static private byte[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".getBytes();

  //lookup table for converting base64 characters to value in range 0..63
  static private final int THIRD_TO_FOURTH_BITS_MASK = 0x30;

  static private final int THIRD_TO_SIXTH_BITS_MASK = 0x3C;

  static private final int FIRST_2_BITS_MASK = 0xC0;

  static private final int FIRST_4_BITS_MASK = 0xF0;

  static private final int FIRST_6_BITS_MASK = 0xFC;

  static private final int LAST_2_BITS_MASK = 0x3;

  static private final int LAST_4_BITS_MASK = 0xF;

  static private final int LAST_6_BITS_MASK = 0x3F;

  static private byte[] codes = new byte[256];
  //private data members -- END

  //private constants -- BEGIN
  //private constants -- END

  static {
    //static initialization code block
    for (int i = 0; i < 256; i++) {
      codes[i] = -1;
    }

    for (int i = 0; i < alphabet.length; i++) {
      //the last alphabet '=' is not valid
      codes[alphabet[i]] = ( (byte) i ); //$IGN_Do_not_cast_to_lower_precision$<working as intended>
    }
  }
}
