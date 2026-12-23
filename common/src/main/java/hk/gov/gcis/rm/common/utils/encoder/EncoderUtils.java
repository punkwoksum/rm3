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

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import hk.gov.gcis.rm.common.utils.StringUtils;

/**
 * A common interface to handle byte encodings.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2016/11/16 03:49:17  shing
 * <br/>SRAA 2016 1560-1564 Absolute Path Traversal
 * <br/>
 * <br/>Revision 1.11  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2006/11/06 10:33:12  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.9  2006/09/14 03:26:14  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.8  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.7  2006/07/11 07:26:53  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 07:46:54  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:42:28  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:55:18  gary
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
public class EncoderUtils {

	private static final String INPUT_FILE_PATTERN = System.getProperty("INPUT_FILE_PATTERN", "^/.*"); // TODO 1563 : Absolute Path Traversal destination !!- fix - determine the pattern
	private static final String OUTPUT_FILE_PATTERN = System.getProperty("OUTPUT_FILE_PATTERN", "^/.*"); // TODO 1564: Absolute Path Traversal destination !!- fix - determine the pattern

	private EncoderUtils() {
	}

	/**
	 * Encodes a byte array into BASE64 encoded byte array.
	 *
	 * @param inBytes the input byte array.
	 * @return encoded byte array.
	 */
	public static byte[] base64Encode(byte[] inBytes) { //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended> //$IGN_Use_proper_naming_convention_for_static_methods$
		return BASE64Coder.encode(inBytes);
	}

	/**
	 * Encodes a byte array into BASE64 encoded byte array.
	 * @deprecated Replaced by base64encode(byte[]) due to naming convention.
	 * @param inBytes the input byte array.
	 * @return encoded byte array.
	 */
	public static byte[] BASE64Encode(byte[] inBytes) { //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended> //$IGN_Use_proper_naming_convention_for_static_methods$ //$IGN_Avoid_methods_with_closely_similar_names$<working as intended> //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		return base64Encode(inBytes);
	}

	/**
	 * Decodes a BASE64 encoded byte array back to the original form. Please be aware that any invalid
	 * BASE64 characters will be skipped in decoding.
	 *
	 * @param inBytes the input BASE64 encoded byte array
	 * @return decoded byte array.
	 */
	public static byte[] base64Decode(byte[] inBytes) { //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended> //$IGN_Use_proper_naming_convention_for_static_methods$
		return BASE64Coder.decode(inBytes);
	}

	/**
	 * Decodes a BASE64 encoded byte array back to the original form. Please be aware that any invalid
	 * BASE64 characters will be skipped in decoding.
	 * @deprecated Replaced by base64Decode(byte[]) due to naming convention.
	 * @param inBytes the input BASE64 encoded byte array
	 * @return decoded byte array.
	 */
	public static byte[] BASE64Decode(byte[] inBytes) { //$IGN_Avoid_overloading_methods_on_argument_types$<working as intended> //$IGN_Use_proper_naming_convention_for_static_methods$ //$IGN_Avoid_methods_with_closely_similar_names$<working as intended> //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		return base64Decode(inBytes);
	}

	/**
	 * Encodes a string into a BASE64 encoded string.
	 *
	 * @param str the input string
	 * @return encoded string.
	 */
	public static String base64Encode(String str) { //$IGN_Use_proper_naming_convention_for_static_methods$
		byte[] outBytes = BASE64Coder.encode(str.getBytes());
		if (outBytes == null) {
			return null;
		}
		return new String(outBytes);
	}

	/**
	 * Encodes a string into a BASE64 encoded string.
	 * @deprecated Replaced by base64Encode(String) due to naming convention.
	 * @param str the input string
	 * @return encoded string.
	 */
	public static String BASE64Encode(String str) { //$IGN_Use_proper_naming_convention_for_static_methods$ //$IGN_Avoid_methods_with_closely_similar_names$<working as intended> //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		return base64Encode(str);
	}

	/**
	 * Decodes a BASE64 encoded string to another string. Please make sure the decoded value is
	 * a valid string. If it is not sure the decoded value can be a good String, please use
	 * BASE64Decode(byte[]).
	 *
	 * @param str the input BASE64 encoded string
	 * @return decoded string.
	 */
	public static String base64Decode(String str) { //$IGN_Use_proper_naming_convention_for_static_methods$
		byte[] outBytes = BASE64Coder.decode(str.getBytes());
		if (outBytes == null) {
			return null;
		}
		return new String(outBytes);
	}

	/**
	 * Decodes a BASE64 encoded string to another string. Please make sure the decoded value is
	 * a valid string. If it is not sure the decoded value can be a good String, please use
	 * BASE64Decode(byte[]).
	 * @deprecated Replaced by base64Decode(String) due to naming convention.
	 * @param str the input BASE64 encoded string
	 * @return decoded string.
	 */
	public static String BASE64Decode(String str) { //$IGN_Use_proper_naming_convention_for_static_methods$ //$IGN_Avoid_methods_with_closely_similar_names$<working as intended> //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		byte[] outBytes = BASE64Coder.decode(str.getBytes());
		if (outBytes == null) {
			return null;
		}
		return new String(outBytes);
	}

	/**
	 * For running as a console app to encode file in base 64 format.
	 * @param args the arguments [0]input file [1]output file.
	 * @throws Exception exception in operation.
	 */
	public static void main(String[] args) throws Exception { //$IGN_Always_comment_main_method$<working as intended>

		if (args.length != 2) {
			printUsage();
			//System.exit(0);
			args = new String[2]; //$IGN_Avoid_changing_method_arguments$<working as intended>
			args[0] = "c:\\temp\\20k.JPG";
			args[1] = "c:\\temp\\20kB64.txt";
		}
		if (!StringUtils.checkPath(args[0], INPUT_FILE_PATTERN)) {
			printUsage();
			System.out.println("path of <input file> is not permitted.");
			return;
		}
		if (!StringUtils.checkPath(args[1], OUTPUT_FILE_PATTERN)) {
			printUsage();
			System.out.println("path of <output file> is not permitted.");
			return;
		}
		FileInputStream fis = new FileInputStream(args[0]);
		BufferedInputStream bufI = new BufferedInputStream(fis);
		FileOutputStream fos = new FileOutputStream(args[1]);
		BufferedOutputStream bufO = new BufferedOutputStream(fos);
		try {
			byte[] buffer = new byte[8192]; //8k
			while (bufI.read(buffer) > 0) {
				bufO.write(base64Encode(buffer)); //$IGN_Do_not_use_deprecated_APIs$<working as intended>
			}
		} finally {
			if (bufO != null) {
				bufO.close();
			} //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
			if (fos != null) {
				fos.close();
			} //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
			if (bufI != null) {
				bufI.close();
			} //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
			if (fis != null) {
				fis.close();
			} //$IGN_Avoid_unnecessary_comparison_with_null$<working as intended>
		}
	}

	private static void printUsage() {
		System.out.print("java ...EncoderUtils <input file> <output file>"); //$IGN_Avoid_standard_output_input_error$<working as intended> //$IGN_Remove_System_print_or_println_statements$<working as intended>
	}
}
