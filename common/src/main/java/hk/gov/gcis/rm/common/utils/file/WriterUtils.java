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
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;

/**
 * A utility class to handle writing of files.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.8  2006/11/06 11:07:28  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/09/14 04:28:14  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.6  2006/07/11 07:26:23  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/28 05:59:42  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:44:05  gary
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
public class WriterUtils {

	private WriterUtils() {}

	/**
	 * default buffer size to read from input stream and then write to output file.
	 */
	public static final int DEFAULT_FILE_BUFFER_SIZE = 10240;

	//public constants -- END

	/**
	 * Writes the byte array to the file.
	 *
	 * @param file  The file to write to.
	 * @param bytesToSave bytes to save into the file named by parameter fileName.
	 *
	 * @throws IOException  Exception thrown when writing to the file.
	 */
	public static void writeByteArrayToFile(File file, byte[] bytesToSave) throws IOException {
		saveByteArrayToFile(bytesToSave, file.getAbsolutePath(), false);
	}
	
	/**
	 * Writes the byte array to the file. If append is true, then use append mode.
	 *
	 * @param bytesToSave bytes to save into the file named by parameter fileName.
	 * @param fileName  The file to write to.
	 * @param appendMode  true if append mode is used. Otherwise, overwrite mode is used.
	 *
	 * @throws IOException  Exception thrown when writing to the file.
	 */
	public static void saveByteArrayToFile(byte[] bytesToSave, String fileName, boolean appendMode)
			throws IOException {
		FileOutputStream fileOutputStr = null;
		BufferedOutputStream bOut = null;
		try {
			fileOutputStr = new FileOutputStream(fileName, appendMode);
			bOut = new BufferedOutputStream(fileOutputStr);
			bOut.write(bytesToSave);
		} finally {
			if (bOut != null) {
				try {
					bOut.close();
				} catch (IOException ignored) {}
			} //$IGN_Always_use_caught_exception$<working as intended> //$IGN_Always_use_braces_with_if_or_else$<readable>
			if (fileOutputStr != null) {
				try {
					fileOutputStr.close();
				} catch (IOException ignored) {}
			} //$IGN_Always_use_caught_exception$<working as intended> //$IGN_Always_use_braces_with_if_or_else$<readable>
		}
	}

	/**
	 * Writes all bytes read from an InputStream object to a specified file.
	 *
	 * @param inputStream The source InputStream object for writing into a file.
	 * @param fileName  The file to write to.
	 * @param appendMode  Whether the output file is opened in append mode.
	 *
	 * @throws IOException
	 */
	public static void saveInputStreamToFile(InputStream inputStream, //$IGN_Use_buffered_IO$<working as intended>
			String fileName, boolean appendMode)
					throws IOException {

		byte[] readBuffer = new byte[DEFAULT_FILE_BUFFER_SIZE];
		BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileName, appendMode));

		int readSize = 0;
		try {
			while ( ( readSize = inputStream.read(readBuffer) ) > 0) {
				bufferedOutputStream.write(readBuffer, 0, readSize);
			}
		} finally {
			bufferedOutputStream.flush();
			bufferedOutputStream.close();
			inputStream.close();
		}
	}

	/**
	 * Writes all bytes read from a file to a specified OutputStream.
	 *
	 * @param fileName  The source file name.
	 * @param outputStream The destination OutputStream object.
	 *
	 * @throws IOException
	 */
	public static void saveFileToOutputStream(String fileName, //$IGN_Use_buffered_IO$<working as intended>
			OutputStream outputStream)
					throws IOException {

		byte[] readBuffer = new byte[DEFAULT_FILE_BUFFER_SIZE];
		BufferedInputStream bufferedInputStr = new BufferedInputStream(new FileInputStream(fileName));
		try {
			int readSize = 0;
			while ( ( readSize = bufferedInputStr.read(readBuffer) ) > 0) {
				outputStream.write(readBuffer, 0, readSize);
			}
		} finally {
			outputStream.flush();
			outputStream.close();
			bufferedInputStr.close();
		}
	}
	
	public static void writeLines(File file, Collection<String> lines) throws IOException {

		BufferedWriter bw = null;
		try {
			bw = new BufferedWriter(new FileWriter(file));
			for (String line : lines) {
				if (line != null) {
					bw.write(line);
				}
			}
		}
		finally {
			if (bw != null) {
				bw.flush();
				bw.close();
			}
		}
	}
}
