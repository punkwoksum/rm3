/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.utils;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.Certificate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

import javax.crypto.Cipher;

/**
 * Key management utilities - MASTER_PASSWORD generation program.<br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2016/11/16 03:50:18  shing
 * <br/>SRAA 2016 1661 Absolute Path Traversal
 * <br/>
 * <br/>Revision 1.11  2015/04/08 12:18:42  kai
 * <br/>Encryption algorithm of master key is changed to configurable
 * <br/>
 * <br/>Revision 1.10  2012/02/07 05:50:27  marcus
 * <br/>let user to set oaepadding and hash method in the replace master key ui
 * <br/>
 * <br/>Revision 1.9  2011/08/18 03:01:02  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2007/09/11 07:07:33  stanley
 * <br/>fix java.security.NoSuchAlgorithmException: Cannot find any provider supporting RSA/NONE/PKCS1PADDING
 * <br/>on JDK 1.5
 * <br/>
 * <br/>Revision 1.7  2007/02/21 10:15:42  stanley
 * <br/>fix javadoc
 * <br/>
 * <br/>Revision 1.6  2006/10/24 03:11:01  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/09/15 09:05:02  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.4  2006/09/07 10:45:16  gary
 * <br/>Updated algorithm for improved compatibility with JDK14 + BouncyCastle.
 * <br/>
 * <br/>Revision 1.3  2006/07/06 09:46:52  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/06/29 03:03:17  edmond
 * <br/>add inline comment
 * <br/>
 * <br/>Revision 1.1  2006/06/16 12:16:05  stanley
 * <br/>migrate from ejb/test/*
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class KeystoreInstallSuite {

	private KeystoreInstallSuite() {}

	private static final String FILE_PATTERN= System.getProperty("FILE_PATTERN", "^/.*"); // TODO SRAA 2016 1493: Absolute Path Traversal destination

    private static final Pattern PATTERN_ABSOLUTE_PATH = Pattern.compile(FILE_PATTERN);
    private static final Pattern PATTERN_UPPER_LV_PATH = Pattern.compile(".*\\.\\..*");

	/**
	 * Main entry of the program.
	 *
	 * @param args Program parameters
	 */
	public static void main(String[] args)
			throws Exception { //$IGN_Always_comment_main_method$<working as intended>

		if (args.length != 7) {
			System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
			.println(
					"Usage: java " + KeystoreInstallSuite.class.getName()
					+ " <keystore location> <store type> <keystore passphrase> <master key alias> <key passphrase> <digest method> <encrypt method>");
			System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
			System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
			.println(
					"e.g. java " + KeystoreInstallSuite.class.getName()
					+ " masterkey.p12 pkcs12 keystorepassword master_key_alias keypassword SHA256 RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
			System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
			System.exit(-1); //$IGN_Use_System_dot_exit_with_care$<working as intended>
		}
        if (!PATTERN_ABSOLUTE_PATH.matcher(args[0]).matches() && PATTERN_UPPER_LV_PATH.matcher(args[0]).matches()) {
			System.out.println("path of <store location> is not permitted");
			System.exit(-1);
		}
		KeystoreInstallSuite.testEncryptMasterPassword(args[0] /* storeLoc */, args[1], args[2], args[3], args[4], args[5], args[6]);
	}

	/**
	 * Method to test the encrypted master password.
	 *
	 * @param storeLoc Key store location
	 * @param storeType Key store type
	 * @param keystorePwd Key store password
	 * @param masterCertAlias Alias name of the master certification
	 * @param keyPwd Key password
	 * @param digestMethod digest method
	 * @param encryptMethod encrypt method
	 */
	public static void testEncryptMasterPassword(String storeLoc, String storeType, String keystorePwd, String masterCertAlias, String keyPwd, String digestMethod, String encryptMethod)
			throws Exception {

		KeyStore ks = KeyStore.getInstance(storeType);
		FileInputStream fis = new FileInputStream(storeLoc);
		try {
			ks.load(fis, keystorePwd.toCharArray());
		} finally {
			fis.close();
		}
		Certificate cert = ks.getCertificate(masterCertAlias);
		PublicKey publicKey = cert.getPublicKey();

		//gen pwd
		Cipher cipher = Cipher.getInstance(encryptMethod);
		cipher.init(Cipher.ENCRYPT_MODE, publicKey);

		SecureRandom rand = SecureRandom.getInstance("SHA1PRNG");

		byte[] randomBytes = new byte[69];
		rand.nextBytes(randomBytes);

		byte[] randomBase64Bytes = encode(randomBytes);
		byte[] encrypted = cipher.doFinal(randomBase64Bytes);
		byte[] pwdEncoded = encode(encrypted);

		//generate signature
		StringBuffer data = new StringBuffer();
		data.append("MASTER_PASSWORD").append("INTERNAL");
		String passwordBase64 = new String(pwdEncoded, "UTF8"); //$IGN_Avoid_duplicate_string_literals$<working as intended>
		data.append(passwordBase64);

		byte[] dataBytes = data.toString().getBytes("UTF-8");
		Signature sig = Signature.getInstance(digestMethod+"With" + cert.getPublicKey().getAlgorithm());
		System.out.println("public key algorithm:"+ cert.getPublicKey().getAlgorithm());
		sig.initSign( (PrivateKey) ks.getKey(masterCertAlias, keyPwd.toCharArray()));
		sig.update(dataBytes);
		byte[] signatureBytes = sig.sign();
		byte[] sigEncoded = encode(signatureBytes);

		System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		.println("Please create the database entry in table PASSWORD_SOTRE:");
		System.out.println("PASSWORD_STORE_ID: 0"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println("USER_ID: MASTER_PASSWORD"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println("USAGE_TYPE: INTERNAL"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println("PASSWORD: " + passwordBase64); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println("SIGNATURE: " + new String(sigEncoded, "UTF8")); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println("LAST_UPDATE_DT: <as at entry time>"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

		System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		.println("A sample SQL statement for Oracle database is generated as follow:");
		System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		.println(
				"INSERT INTO PASSWORD_STORE(PASSWORD_STORE_ID, USER_ID, USAGE_TYPE, "
						+ "PASSWORD, SIGNATURE, LAST_UPDATE_DT) VALUES ('0', 'MASTER_PASSWORD', 'INTERNAL', " + "'" + passwordBase64 + "', '"
						+ new String(sigEncoded, "UTF8") + "', " + "TO_DATE('" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())
						+ "','yyyy-mm-dd hh24:mi:ss'));");
		System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>

		System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		.println("A sample SQL statement for MySQL database is generated as follow:");
		System.out//$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		.println(
				"INSERT INTO PASSWORD_STORE(PASSWORD_STORE_ID, USER_ID, USAGE_TYPE, "
						+ "PASSWORD, SIGNATURE, LAST_UPDATE_DT) VALUES ('0', 'MASTER_PASSWORD', 'INTERNAL', " + "'" + passwordBase64 + "', '"
						+ new String(sigEncoded, "UTF8") + "', " + "now());");
		System.out.println(""); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
		//    System.exit(0); //$IGN_Use_System_dot_exit_with_care$<working as intended>
	}


	/**
	 * Method to perform encoding of byte array.
	 *
	 * @param data byte array to be encoded
	 * @return encoded byte array
	 */
	public static byte[] encode(byte[] data) {
		int remainderBy3 = data.length % 3;
		int outLength = ( ( data.length / 3 ) + ( ( remainderBy3 != 0 ) ? 1 : 0 ) ) * 4; //$IGN_Use_shift_operators$<working as intended>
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
		default:
			break;
		}

		while (outIndex < outBytes.length) {
			outBytes[outIndex++] = (byte) '='; //$IGN_Use_constants_for_char_literals$<readable>
		}
		return outBytes;
	}

	/**
	 * Method to perform decoding of byte array.
	 *
	 * @param inData byte array to be decoded
	 * @return decoded byte array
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
				( byteCount / 4 ) * 3); //$IGN_Use_shift_operators$<working as intended>

		byte[] byteBuf = new byte[4];
		int bufFilledSize;
		byte byteValue;
		for (i = 0, bufFilledSize = 0; i < inData.length; i++) {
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

	private static byte[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".getBytes();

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
