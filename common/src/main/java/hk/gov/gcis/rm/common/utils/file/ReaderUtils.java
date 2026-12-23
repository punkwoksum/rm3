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
package hk.gov.gcis.rm.common.utils.file;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * A utility class to handle reading of files.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2011/06/23 05:47:28  marcus
 * <br/>remove unused code
 * <br/>
 * <br/>Revision 1.7  2006/11/06 11:07:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/09/14 03:32:36  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/13 07:19:49  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:43:23  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:55:44  gary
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
public class ReaderUtils {

	private ReaderUtils() {}

	/**
	 * default buffer size to read files.
	 */
	public static final int DEFAULT_FILE_BUFFER_SIZE = 10240;

	/**
	 * Reads the whole file into a byte array using default buffer size.
	 *
	 * @param file  The file to read.
	 *
	 * @return  Content of file. If file size is zero, the return value is byte[0].
	 * @throws IOException  Exception thrown when reading the file.
	 */
	public static byte[] readFileToByteArray(File file) throws IOException {
		return loadFileToByteArray(file.getAbsolutePath());
	}
	
	/**
	 * Reads the whole file into a byte array using default buffer size.
	 *
	 * @param fileName  The file to read.
	 *
	 * @return  Content of file. If file size is zero, the return value is byte[0].
	 * @throws IOException  Exception thrown when reading the file.
	 */
	public static byte[] loadFileToByteArray(String fileName) throws IOException {
		return loadFileToByteArray(fileName, DEFAULT_FILE_BUFFER_SIZE);
	}

	/**
	 * Reads the whole file into a byte array using application specified buffer size.
	 *
	 * @param fileName  The file to read.
	 * @param bufferSize  A non-default buffer size to read file.
	 *
	 * @return  Content of file. If file size is zero, the return value is byte[0].
	 * @throws IOException  Exception thrown when reading the file.
	 */
	public static byte[] loadFileToByteArray(String fileName, int bufferSize)
			throws IOException {
		int readSize;
		byte[] readBuf = new byte[bufferSize];
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		BufferedInputStream fileInputStream = new BufferedInputStream(new FileInputStream(fileName));
		try {
			while ( ( readSize = fileInputStream.read(readBuf) ) > 0) {
				byteArrayOutputStream.write(readBuf, 0, readSize);
			}
		} finally {
			fileInputStream.close();
		}
		byte[] fileBytes = byteArrayOutputStream.toByteArray();
		byteArrayOutputStream.close();
		readBuf = null;
		return fileBytes;
	}
	
	public static List<String> readLines(File file) throws IOException {
		
		List<String> list = new ArrayList<String>();
		String line = null;
		BufferedReader br = new BufferedReader(new FileReader(file));
		while ((line = br.readLine()) != null) {
			list.add(line);
		}
		
		return list;
	}

	///**
	//* Checks the XML file encoded with UTF-8.
	//* @deprecated This implementation is error prone.  
	//*             Should use proper XML parsers as replacement. 
	//* 
	//* @param inputStream The input stream to read from.
	//* @return true or false. If XML file is encoded in UTF-8, return true, Otherwise, false.
	//* @throws IOException  Exception thrown when reading the file.
	//*/
	//public static boolean checkUTF8XMLFile(InputStream inputStream) //$IGN_Do_not_use_deprecated_APIs$<fixed> //$IGN_Use_buffered_IO$<deprecated, non io heavy anyway>
	//throws IOException {
	////FileInputStream fileInputStream = new FileInputStream(fileName);
	//
	//byte[] buf = new byte[128];
	//
	//int count = inputStream.read(buf);
	//
	///* check at least <?xml version="1.0"?> (22 chars */
	//if (count < 20) {
	//return false;
	//}
	//
	///* look for standard UTF-8 header */
	//if ((buf[0] == 0xEF) && (buf[1] == 0xBB) && (buf[2] == 0xBF)) {
	//return true;
	//}
	//
	///* check for just < */
	//if (buf[0] != 0x3C) {
	//return false;
	//}
	//
	//String s = new String(buf);
	//s = s.toLowerCase();
	//
	///* ensure starts with <?xml_ */
	//if (!s.startsWith("<?xml ")) {
	//return false;
	//}
	//
	///* get the ending ?> */
	//int endIdx = s.indexOf("?>");
	//if (endIdx == -1) {
	//return false;
	//}
	//
	///* look for encoding */
	//int encodingIdx = s.substring(5, endIdx - 1).indexOf("encoding");
	//
	///* return true if not exist (default encoding UTF-8) */
	//if (encodingIdx == -1) {
	//return true;
	//}
	//
	//if (!s.substring(encodingIdx + 8, endIdx - 1).regionMatches(true, 0,
	//"utf-8", 0, 5)) {
	//return true;
	//}
	//
	//return false;
	//}
}
