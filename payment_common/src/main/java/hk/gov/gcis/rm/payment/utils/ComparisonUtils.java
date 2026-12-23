/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module 
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Utility to provide comparison helper methods. Used in payment audit logging. <br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3.2.1  2017/04/13 09:23:18  marcus
 * <br/>remove dead code
 * <br/>
 * <br/>Revision 1.3  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2.2.1  2007/06/22 06:07:20  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2007/01/26 02:52:40  stanley
 * <br/>Remove dependences on RM Common
 * <br/>
 * <br/>Revision 1.1  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/08 04:09:34  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:35  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class ComparisonUtils {

  /**
   * Encoding scheme in UTF8.
   */
  private static final String ENCODING_UTF8 = "utf-8";
  private static final String DATE_TIME_FORMAT = "yyyyMMddHHmmss";
	
  /**
   * Compare if the string fields are equal. 
   *
   * @param string1 String field to be compared
   * @param string2 Another string field to be compared
   * @throws Exception Occurs when both string fields are not equal. 
   */
  public static void compare(String string1, String string2)
    throws Exception {
		if(string1==null && string2 ==null){
			//do nothing
		}else if (string1 == null && string2 != null) {
			throw new Exception("Both string fields are not equal"); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		}else if (string1 != null && string2 == null){ 
			throw new Exception("Both string fields are not equal"); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		}else{
			if ( !string1.equals(string2) ) 
				throw new Exception("Both string fields are not equal"); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		}
		return;
  }
	
  /**
   * Compare if the integer fields are equal. 
   *
   * @param integer1 Integer field to be compared
   * @param integer2 Another integer field to be compared
   * @throws Exception Occurs when both integer fields are not equal. 
   */
  public static void compare(int integer1, int integer2)
    throws Exception {
    if (integer1 != integer2) {
      throw new Exception("Both integer fields are not equal");
    } //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		
    return;
  }

  /**
   * This method compares the two fields (obj1, obj2) and if they are not matched,
   * note them down in the string lists (sb1, sb2).
   * @param sb1  String containing the first field (obj1) if the two fields are not matched
   * @param sb2  String containing the second field (obj2) if the two fields are not matched
   * @param key  Name of these field
   * @param obj1 Field1 to be compared
   * @param obj2 Field2 to be compared
   * @throws Exception Occurs when invalid value (for example, invalid date format)is passed to the method call.
   */
  public static void compare(StringBuffer sb1, StringBuffer sb2, Object key, Object obj1, Object obj2)
    throws Exception {
    if (obj1 == null && obj2 == null) {} else if (obj1 == null && obj2 != null) {
      sb1.append(key).append(" : ").append("<NULL>, "); //$IGN_Avoid_duplicate_string_literals$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			
      if (obj2 instanceof byte[] bytes) {
        sb2.append(key).append(" : ").append(new String( bytes, ENCODING_UTF8)).append(", "); //$IGN_Avoid_duplicate_string_literals$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else if (obj2 instanceof Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
				
        sb2.append(key).append(" : ").append(new SimpleDateFormat(DATE_TIME_FORMAT).format(cal.getTime()))//$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
          .append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else {
        sb2.append(key).append(" : ").append(obj2.toString()).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }	
    } else if (obj1 != null && obj2 == null) {
			
      if (obj1 instanceof byte[] bytes) {
        sb1.append(key).append(" : ").append(new String( bytes, ENCODING_UTF8)).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else if (obj1 instanceof Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
				
        sb1.append(key).append(" : ").append(new SimpleDateFormat(DATE_TIME_FORMAT).format(cal.getTime()))//$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
          .append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else {
        sb1.append(key).append(" : ").append(obj1.toString()).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }	
			
      sb2.append(key).append(" : ").append("<NULL>").append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
			
    } else if (!obj1.toString().equals(obj2.toString())) {
      if (obj1 instanceof byte[] bytes) {
        sb1.append(key).append(" : ").append(new String( bytes, ENCODING_UTF8)).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else if (obj1 instanceof Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
				
        sb1.append(key).append(" : ").append(new SimpleDateFormat(DATE_TIME_FORMAT).format(cal.getTime()))//$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
          .append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else {
        sb1.append(key).append(" : ").append(obj1.toString()).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }	
			
      if (obj2 instanceof byte[] bytes) {
        sb2.append(key).append(" : ").append(new String( bytes, ENCODING_UTF8)).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else if (obj2 instanceof Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
				
        sb2.append(key).append(" : ").append(new SimpleDateFormat(DATE_TIME_FORMAT).format(cal.getTime()))//$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
          .append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      } else {
        sb2.append(key).append(" : ").append(obj2.toString()).append(", "); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }	
    }
		
  }
	
  /**
   * Convert the list to a comma delimited string.
   *
   * @param list A list of value
   * @return a comma delimited string containing the values in the list
   */
  public static String toString(List list) {
    StringBuffer sb = new StringBuffer();
		
    if (list != null) {
      for (int i = 0; i < list.size(); i++) { //$IGN_Avoid_method_calls_in_loop$<Working as intended>
        if (i == list.size() - 1) {
          sb.append(list.get(i).toString());
        } else {
          sb.append(list.get(i).toString()).append(", ");
        } //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
      }
    }
    return sb.toString();
  }

}
