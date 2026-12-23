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

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * String Utility.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.20  2016/11/16 03:31:12  shing
 * <br/>added checkPath(String, String) to help handle absolute path traversal
 * <br/>
 * <br/>Revision 1.19  2016/09/21 04:50:45  shing
 * <br/>removed unnecessary null check on oldStr
 * <br/>
 * <br/>Revision 1.18  2014/07/31 07:10:42  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.18  2014/03/06 01:53:54  anson
 * <br/>revise for XSS Filter
 * <br/>
 * <br/>Revision 1.17  2012/02/10 05:47:11  marcus
 * <br/>fixed null pointer exception in replaceString if inStr==null
 * <br/>
 * <br/>Revision 1.16  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.15  2011/04/06 08:01:22  anson
 * <br/>fix for SRAA
 * <br/>
 * <br/>Revision 1.14  2006/11/06 10:29:00  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.13  2006/09/14 08:17:20  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.12  2006/09/14 03:15:38  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.11  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.10  2006/07/11 07:20:59  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/06 09:09:58  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.8  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.7  2006/06/30 02:48:26  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.6  2006/06/28 05:59:24  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.5  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 08:46:21  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:39:32  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:45:38  gary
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
public class StringUtils {

	/**
	 * UUID string length.
	 */
	public static final int UUID_LENGTH = 26;
	public static final String INVALID_FILENAME_CHARACTERS = "/\\?%*:|\"<>";

	private StringUtils() {
	}

	/**
	 * Checks if a String object contains only letter(s) or digit(s).
	 * Definition of letter or digit is given by java.lang.Character.isLetterOrDigit().
	 *
	 * @param inStr String value to check.
	 * @return  true if all characters in inStr are either digit or letter. Otherwise, returns false.
	 *
	 */
	public static boolean isAllLetterOrDigit(String inStr) {
		if (isNullOrEmpty(inStr)) {
			return false;
		} //$IGN_Always_use_braces_with_if_or_else$

		char[] chars = inStr.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (!Character.isLetterOrDigit(chars[i])) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Checks if a String object contains only digit(s).
	 * Definition of digit is given by java.lang.Character.isDigit().
	 *
	 * @param inStr String value to check.
	 * @return  true if all characters in inStr are digits. Otherwise, returns false.
	 *
	 */
	public static boolean isAllDigit(String inStr) {
		if (isNullOrEmpty(inStr)) {
			return false;
		} //$IGN_Always_use_braces_with_if_or_else$

		char[] chars = inStr.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (!Character.isDigit(chars[i])) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Checks if a String object is equal to null.
	 * @deprecated There is no point to call this method for null checking.
	 *             A simple string==null is faster.
	 * @param inStr String value to check.
	 * @return  true if (inStr == null). Otherwise, returns false.
	 *
	 */
	public static boolean isNull(String inStr) { //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		return (inStr == null);
	}

	/**
	 * Checks if a String object is equal to null or empty string.
	 *
	 * @param inStr String value to check.
	 * @return  true if (inStr==null or &quot;&quot;.equals(inStr)). Otherwise, returns false.
	 *
	 */
	public static boolean isEmpty(String inStr) {
		if (isNull(inStr)) {
			return true;
		} //$IGN_Always_use_braces_with_if_or_else$ //$IGN_Do_not_use_deprecated_APIs$<working as intended>

		return inStr.length() == 0;
	}

	/**
	 * Checks if a String object is equal to null or empty string.
	 *
	 *
	 * @param inStr String value to check.
	 * @return  true if (inStr==null or &quot;&quot;.equals(inStr)). Otherwise, returns false.
	 *
	 */
	public static boolean isNullOrEmpty(String inStr) {
		return (isNull(inStr) || isEmpty(inStr)); //$IGN_Do_not_use_deprecated_APIs$<working as intended>
	}

	/**
	 * Change Null String to Empty String.
	 *
	 * @param inStr String value to change.
	 * @return  NOT Null String
	 *
	 */
	public static String nullToEmpty(String inStr) {
		return isNull(inStr) ? "" : inStr; //$IGN_Do_not_use_deprecated_APIs$<working as intended>
	}

	/**
	 * Change Null String to Empty String.
	 * @deprecated Replaced by nullToEmpty(String).
	 * @param inStr String value to change.
	 * @return  NOT Null String
	 *
	 */
	public static String NullToEmpty(String inStr) { //$IGN_Avoid_methods_with_closely_similar_names$<working as intended> //$IGN_Do_not_use_deprecated_APIs$<working as intended> //$IGN_Use_proper_naming_convention_for_static_methods$<fixed>
		return isNull(inStr) ? "" : inStr; //$IGN_Do_not_use_deprecated_APIs$<working as intended>
	}

	/**
	 * Replace each occurrence of oldStr by newStr within the given inStr.
	 *
	 * @param inStr The given input string
	 * @param oldStr The original sub-string to be replaced
	 * @param newStr The new sub-string to replace
	 * @return The new string with all oldStr being replaced by newStr
	 */
	public static String replaceString(String inStr, String oldStr, String newStr) {
		if (inStr == null) {
			return null;
		} //$IGN_Always_use_braces_with_if_or_else$

		String tmpStr = inStr;

		StringBuffer outStr = new StringBuffer(inStr.length());
		int oldStrLen = oldStr.length();
		int idx = -1;

		if (oldStr.length() == 0 || newStr == null) {
			return inStr;
		} //$IGN_Always_use_braces_with_if_or_else$

		while ((idx = tmpStr.indexOf(oldStr)) >= 0) { //$IGN_Use_StringTokenizer_for_string_parsing$<working as intended>
			outStr.append(tmpStr.substring(0, idx)).append(newStr);
			tmpStr = tmpStr.substring(idx + oldStrLen);
		}
		outStr.append(tmpStr);

		return outStr.toString();
	}

	/**
	 * Replace specific strings for html display
	 *	&lt;, &gt;, &amp;, &quot;.
	 *
	 * @param inStr The given input string
	 * @return The new string with all &lt;, &gt;, &amp;, &quot; characters
	 *         replaced by html codes.
	 */
	public static String replaceSpecificString(String inStr) {
		if (inStr == null) { //$IGN_Always_use_braces_with_if_or_else$
			return null;
		}

		inStr = replaceString(inStr, "&", "&amp;"); //$IGN_Avoid_changing_method_arguments$<working as intended>
		inStr = replaceString(inStr, "<", "&lt;"); //$IGN_Avoid_changing_method_arguments$<working as intended>
		inStr = replaceString(inStr, ">", "&gt;"); //$IGN_Avoid_changing_method_arguments$<working as intended>
		inStr = replaceString(inStr, "\"", "&quot;"); //$IGN_Avoid_changing_method_arguments$<working as intended>

		return inStr;

	}

	/**
	 * Checks if a String object contains Chinese characters.
	 *
	 * @param inStr String value to check.
	 * @return  true if inStr contains Chinese character. Otherwise, returns false.
	 *
	 */
	public static boolean hasChineseCharacter(String inStr) {
		if (isNullOrEmpty(inStr)) {
			return false;
		} //$IGN_Always_use_braces_with_if_or_else$

		char[] chars = inStr.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (chars[i] > 128) {
				return true;
			}
		}
		return false;
	}

	//added by Anson, 2004-07-26 - BEGIN
	/**
	 * Checks if the input string is null, or empty after trimming.
	 * @param s String to check
	 * @return true if the input string is null, or empty after trimming.
	 */
	public static boolean isWholeEmpty(String s) {
		return ((s == null) || s.trim().length() == 0);
	}

	/**
	 * Checks if a String is a valid UUID.
	 * Note: this only checks the length of the string, which is 26 characters
	 * for UUID.
	 *
	 * @param uuid String value to be checked
	 * @return true if uuid is a valid UUID. Otherwise, return false
	 */
	public static boolean isValidUuid(String uuid) {
		return uuid.length() == UUID_LENGTH;
	}

	//added by Anson, 2004-07-26 - END

	/**
	 * Checks if a String is a valid e-mail address.
	 *
	 * @param inStr String value to check.
	 * @return  true if inStr is a valid e-mail. Otherwise, returns false.
	 *
	 */
	public static boolean isValidEMail(String inStr) {
		//Pattern p = Pattern.compile("^[a-zA-Z0-9][\\w\\.-]*[a-zA-Z0-9]@(([a-zA-Z0-9])+([-\\w]*[a-zA-Z0-9])*\\.)+[a-zA-Z]{2,3}$");

		Pattern p = Pattern.compile(
				"^(([a-zA-Z0-9][a-zA-Z0-9_\\.\\-]{0,28}[a-zA-Z0-9])|[a-zA-Z0-9])\\@(([a-zA-Z0-9]([a-zA-Z0-9_\\-])*[a-zA-Z0-9]|[a-zA-Z0-9])\\.)(([a-zA-Z0-9]([a-zA-Z0-9_\\-])*[a-zA-Z0-9]|[a-zA-Z0-9])\\.)*([a-zA-Z0-9]{2,4})$");
		Matcher m = p.matcher(inStr);

		return m.find();
	}

	/**
	 * If a string is longer than the given specific value, the
	 * starting portion of the string will be removed and pre-pended with ...
	 * eg.  (&quot;hello world&quot;  , 8) becomes &quot;...world&quot;
	 *
	 * @param inStr the string to be trimmed.
	 * @param length the maximum length of the string.
	 * @return The trimmed string that is not longer than specified.
	 */
	public static String trimFieldStr(String inStr, int length) {
		if (isNullOrEmpty(inStr)) {
			return inStr;
		}
		if (inStr.length() > length) {
			return inStr.substring(0, length - 3) + "...";
		}

		return inStr;
	}

	/**
	 * Left pad the string with a pad string.
	 * @param inStr Input string.
	 * @param padStr Padding string.
	 * @param length length of the input string to be padded to
	 * @return Padded string with a new length up to length + size(padding string).
	 */
	public static String leftPad(String inStr, String padStr, int length) {
		if (inStr == null) {
			return "";
		} //$IGN_Always_use_braces_with_if_or_else$

		//prepare enough capacity for it.
		StringBuffer result = new StringBuffer(length + padStr.length());
		result.append(inStr);

		int len = result.length();
		while (len < length) {
			result.insert(0, padStr);
			len = result.length();
		}
		return result.toString();
	}

	/**
	 * When the input string reaches the given length, it will be
	 * split and wrapText will be inserted.  Useful for splitting a single
	 * line into multiple lines.  In any case, wrapText is added at the end
	 * of the inStr.
	 *
	 * @param inStr the string to be split.
	 * @param wrapText the text to be inserted between the end of a sentence
	 * and the beginning of the next sentence.
	 * @param length the length of each split strings.
	 * @return The string split by the wrapText.
	 */
	public static String wrapStr(String inStr, String wrapText, int length) {
		if (inStr == null) {
			return "";
		} //$IGN_Always_use_braces_with_if_or_else$
		if (wrapText == null || wrapText.length() == 0) {
			return inStr;
		} //$IGN_Always_use_braces_with_if_or_else$

		//assume room for 5 replacements
		StringBuffer result = new StringBuffer(inStr.length() + wrapText.length() * 5);

		for (int i = 0; i < inStr.length(); i += length) {
			if (i + length > inStr.length()) { //$IGN_Always_use_braces_with_if_or_else$
				result.append(inStr.substring(i, inStr.length())).append(wrapText);
			} else {
				result.append(inStr.substring(i, i + length)).append(wrapText);
			} //$IGN_Always_use_braces_with_if_or_else$
		}

		return result.toString();
	}

	/**
	 * Format an ID string.
	 * @deprecated No longer used.
	 * @param inStr the ID string.
	 * @return formatted string.
	 */
	public static String formatId(String inStr) { //$IGN_Do_not_use_deprecated_APIs$<working as intended>
		if (isNullOrEmpty(inStr)) {
			return inStr;
		}

		if (inStr.length() >= 17) {
			return inStr.substring(0, 8) + "-\n" + inStr.substring(8, 14) //$IGN_Avoid_hardcoded_line_separator$<working as intended>
			+ "-\n" + inStr.substring(14, inStr.length()); //$IGN_Avoid_hardcoded_line_separator$<working as intended>
		}

		return inStr;
	}

	/**
	 * Converts a delimited string into an array of string tokens. E.g. converts string holding a comma
	 * separated substrings into an array of String's for easier processing. Caller needs to provide a
	 * delimiter string (e.g. ",") for the method to break a string into tokens. The function also
	 * trims the token. If the length of trimmed token is zero, it is not returned.
	 *
	 * @param tokenizedString A string which is supposed to contain delimited value(s).
	 * @param delimiter A string or character which is used to separate token(s) in tokenizedString.
	 * @return Array of string.
	 */
	public static String[] tokenizedStringToStringArray(String tokenizedString, String delimiter) {
		if (tokenizedString == null) { //$IGN_Always_use_braces_with_if_or_else$
			return new String[0];
		}

		StringTokenizer st = new StringTokenizer(tokenizedString, delimiter);
		ArrayList tokenList = new ArrayList(); //$IGN_Define_initial_capacities$<working as intended> //$IGN_Use_interface_references_to_collection$<working as intended>

		while (st.hasMoreTokens()) {
			String token = st.nextToken();
			if (token.length() > 0) {
				tokenList.add(token.trim());
			} //$IGN_Always_use_braces_with_if_or_else$
		}
		return (String[]) tokenList.toArray(new String[tokenList.size()]);
	}

	public static boolean contains(String text, String[] spec) {
		for (int i = 0; i < spec.length; i++) {
			if (spec[i] != null && spec[i].equalsIgnoreCase(text)) {
				return true;
			}
		}
		return false;
	}

	public static boolean contains(String text, String spec) {
		for (int i = 0; i < spec.length(); i++) {
			char c = spec.charAt(i);
			if (text.indexOf(c) != -1) {
				return true;
			}
		}
		return false;
	}

	public static String stringToHTMLString(int i) {
		return stringToHTMLString(Integer.toString(i));
	}

	public static String stringToHTMLString(boolean b) {
		return stringToHTMLString(Boolean.toString(b));
	}

	public static String stringToHTMLString(String string) {
		if (string == null) {
			return "";
		}
		StringBuffer sb = new StringBuffer(string.length());
		//true if last char was blank
		boolean lastWasBlankChar = false;
		int len = string.length();
		char c;

		for (int i = 0; i < len; i++) {
			c = string.charAt(i);
			if (c == ' ') {
				//blank gets extra work,
				//this solves the problem you get if you replace all
				//blanks with &nbsp;, if you do that you loss
				//word breaking
				if (lastWasBlankChar) {
					lastWasBlankChar = false;
					sb.append("&nbsp;");
				} else {
					lastWasBlankChar = true;
					sb.append(' ');
				}
			} else {
				lastWasBlankChar = false;
				//
				//HTML Special Chars
				if (c == '"') {
					sb.append("&quot;");
				} else if (c == '\'') {
					sb.append("&#39;");
				} else if (c == '&') {
					sb.append("&amp;");
				} else if (c == '<') {
					sb.append("&lt;");
				} else if (c == '>') {
					sb.append("&gt;");
				} else if (c == '\n') {
					//Handle Newline
					sb.append("&lt;br/&gt;");
				} else {
					int ci = 0xffff & c;
					if (ci < 160) {
						//nothing special only 7 Bit
						sb.append(c);
					} else {
						//Not 7 Bit use the unicode system
						sb.append("&#");
						sb.append(Integer.valueOf(ci).toString());
						sb.append(';');
					}
				}
			}
		}
		return sb.toString();
	}

	/**
	 * To check if the path is allowed, using regular expression matching on pattern
	 * @param path
	 * @param pattern
	 * @return true if both path and pattern are not false and path matches pattern and path does not contains ".."
	 */
	public static boolean checkPath(String path, String pattern) {
		if (path == null || pattern == null) {
			return false;
		}
		return path.matches(pattern) && !path.matches(".*\\.\\..*");
	}
	
	/**
	 * to escape \r \n to prevent log forgery
	 * @param in
	 * @return
	 */
	public static String escapeLog(String in) {
		return in == null ? null : in.replace('\n', '_').replace('\r', '_');
	}
	
	/**
	 * Check if it is valid db identifier, such as table name, sequence name
	 * @param str
	 * @return true if it is valid db identifier
	 */
	public static boolean isValidDbIdentifier(String str) {

		// remove the character "_" only.
		// #$, can also be removed, but skip here.

		String tmp = str.replaceAll("_", "");
		return isAllLetterOrDigit(tmp);
	}

    public static byte[] convert2ByteArray(char[] charArray) {
        return convert2ByteArray(charArray, StandardCharsets.UTF_8);
    }

    public static byte[] convert2ByteArray(char[] charArray, Charset charset) {
        CharsetEncoder encoder = charset.newEncoder();

        CharBuffer charBuffer = CharBuffer.wrap(charArray);
        ByteBuffer byteBuffer = ByteBuffer.allocate(charArray.length * 4);

        encoder.encode(charBuffer, byteBuffer, true);
        encoder.flush(byteBuffer);

        byte[] byteArray = new byte[byteBuffer.position()];
        byteBuffer.flip();
        byteBuffer.get(byteArray);

        return byteArray;
    }
	
	//public static void main(String[] args) {
	//String[] test = StringUtils.tokenizedStringToStringArray("mickey, groovy , scooby, disney", ",");
	//for (int i=0; i<test.length; i++) {
	//System.out.println(test[i]);
	//}
	//}
}
