/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.utils;

import hk.gov.gcis.rm.common.utils.DatetimeUtils;

import java.io.File;
import java.util.Calendar;
import java.nio.channels.FileChannel;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * Utility to perform file operations such as move file, retrieve file full path.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2017/06/26 03:36:45  marcus
 * <br/>fix resource leak
 * <br/>
 * <br/>Revision 1.8  2014/01/21 05:09:33  marcus
 * <br/>remove parameter space
 * <br/>
 * <br/>Revision 1.7  2011/08/26 05:34:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.5  2007/01/22 10:58:05  stanley
 * <br/>add copyFile()
 * <br/>
 * <br/>Revision 1.4  2006/10/16 08:13:10  stanley
 * <br/>enhance getFileFullPath() API
 * <br/>
 * <br/>Revision 1.3  2006/09/08 04:24:13  gary
 * <br/>Updated to use StringBuffer for performance.
 * <br/>
 * <br/>Revision 1.2  2006/07/19 10:18:32  stanley
 * <br/>bug-fix
 * <br/>
 * <br/>Revision 1.1  2006/07/18 10:14:25  stanley
 * <br/>migrate from reconciliation/payment/common, objective is to share with transaction reconciliation
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:13:42  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/08 05:44:22  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class FileUtils {

	/**
	 * Retrieve file full path. If the folder does not exists, create the directory.  
	 * 
	 * @param fileRootPath File root path
	 * @param folder Default Folder name
	 * @param fileName Default File name
	 * @param addDateFolder Flag to indicate a date folder (current date) is appended to the full path
	 *
	 * @return The full file path is returned.
	 */
	public static String getFileFullPath(String fileRootPath, String folder, String fileName, boolean addDateFolder) {
		fileRootPath=fileRootPath.trim();
		folder=folder.trim();
		fileName=fileName.trim();
		StringBuffer fileFullPath = new StringBuffer(new File(fileRootPath, folder).getAbsolutePath() + File.separator);
		/*
		StringBuffer fileFullPath = new StringBuffer(fileRootPath);
		
		if ( !fileRootPath.endsWith(File.separator) ) {
			fileFullPath.append(File.separator);
		}
		fileFullPath.append(folder).append(File.separator); 
		*/
		if (addDateFolder) {
			Calendar now = Calendar.getInstance();
			fileFullPath.append(DatetimeUtils.getCompactDateStr(now))
					    .append(File.separator); 
		}
		//Create folders if not exists
		File fileFullPathObj = new File(fileFullPath.toString());
		
		if ( !fileFullPathObj.exists() ) {
			fileFullPathObj.mkdirs();
		}
		fileFullPath.append(fileName);
		
		return fileFullPath.toString();
	}
	
	/**
	 * Retrieve file full path. If the folder does not exists, create the directory. No extra date folder would be added. 
	 * 
	 * @param fileRootPath File root path
	 * @param folder Default Folder name
	 * @param fileName Default File name
	 *
	 * @return The full file path is returned.
	 */
	public static String getFileFullPath(String fileRootPath, String folder, String fileName) {
		return getFileFullPath(fileRootPath, folder, fileName, false);
	}
	
	/**
	 * Move file from one path to another path.
	 * 
	 * @param origFullPath Original file full path
	 * @param destFullPath Destination file full path
	 *
	 * @return A flag indicates whether the file is moved successfully.
	 */
	public static boolean moveFile(String origFullPath, String destFullPath) {
		
		File orig = new File(origFullPath);
		File dest = new File(destFullPath);
		
		if (dest.exists())  dest.delete();
		
		return orig.renameTo(dest);
	
	}

	/**
	 * Copy file
	 * 
	 * @param origFullPath Original file full path
	 * @param destFullPath Destination file full path
	 *
	 */
  public static void copyFile(String origFullPath, String destFullPath) throws Exception {
		origFullPath = origFullPath.trim();
		destFullPath = destFullPath.trim();
		FileInputStream fis =  new FileInputStream(new File(origFullPath));
	  	FileChannel sourceChannel = fis.getChannel();
	  	FileOutputStream fos =  new FileOutputStream(new File(destFullPath));
	    FileChannel destinationChannel =fos.getChannel();
	    sourceChannel.transferTo(0, sourceChannel.size(), destinationChannel);
	    sourceChannel.close();
	    destinationChannel.close();
	    fos.close();
	    fis.close();
 	}

}
