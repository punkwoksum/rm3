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

import hk.gov.gcis.rm.common.exception.InvalidDateException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Date and time utilities.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.14  2006/11/06 10:27:38  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.13  2006/09/13 08:05:49  gary
 * <br/>App perfect recommendations.
 * <br/>
 * <br/>Revision 1.12  2006/08/30 07:28:00  gary
 * <br/>Add constant
 * <br/>
 * <br/>Revision 1.11  2006/08/30 03:54:11  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.10  2006/07/11 12:36:09  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.9  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.8  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.7  2006/06/28 05:59:24  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.6  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.5  2006/06/13 07:14:45  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/06/05 11:33:23  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.3  2006/05/29 12:36:52  gary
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
public final class DatetimeUtils {
	
  private DatetimeUtils() {}
	
  /**
   * Default yyyy size.
   */
  public static final int DEFAULT_YYYY_SIZE = 4;

  /**
   * Default mm size.
   */
  public static final int DEFAULT_MM_SIZE = 2;

  /**
   * Default dd size.
   */
  public static final int DEFAULT_DD_SIZE = 2;

  /**
   * Default hh size.
   */
  public static final int DEFAULT_HH_SIZE = 2;

  /**
   * Default mi size.
   */
  public static final int DEFAULT_MI_SIZE = 2;

  /**
   * Default ss size.
   */
  public static final int DEFAULT_SS_SIZE = 2;

  //DEFAULT cosnt finalANTS
  /**
   * Default date string length.
   */
  public static final int DEFAULT_DATE_STRING_LENGTH = 8;

  /**
   * Default time string length.
   */
  public static final int DEFAULT_TIME_STRING_LENGTH = 6;

  /**
   * Default date-time string length.
   */
  public static final int DEFAULT_DATETIME_STRING_LENGTH = 14;

  //DATE FORMAT
  /**
   * Standard date format YYYY/MM/DD. 
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String STANDARD_DATE_FORMAT = "YYYY/MM/DD";

  /**
   * Display date format DD/MM/YYYY.
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String DISPLAY_DATE_FORMAT = "DD/MM/YYYY";
	
  /**
   * Display date format dd/MM/yyyy.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String JAVA_DISPLAY_DATE_FORMAT = "dd/MM/yyyy";
	
  //TIME FORMAT
  /**
   * Standard time format HH24:MI:SS.
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String STANDARD_TIME_FORMAT = "HH24:MI:SS";

  /**
   * Display time format HH24:MI.
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String DISPLAY_TIME_FORMAT_HH24 = "HH24:MI";

  /**
   * Display time format HH12:MI.
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String DISPLAY_TIME_FORMAT_HH12 = "HH12:MI";

  /**
   * Display time format with AM/PM  HH12:MI AM
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String DISPLAY_TIME_FROMAT_WITH_PERIOD = "HH12:MI AM";
	
  /**
   * Display time format with AM/PM  HH12:MI AM
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String DISPLAY_TIME_FORMAT_WITH_PERIOD = "HH12:MI AM";

  //APPLICATION DATE TIME FORMAT
  /**
   * Transaction date-time format DD/MM/YYYY HH24:MI. 
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String TRANSACTION_DATETIME_FORMAT = "DD/MM/YYYY HH24:MI";

  /**
   * Standard datetime format YYYY/MM/DD HH24:MI. 
   * Note: This pattern cannot be used for SimpleDateFormat in java.
   */
  public static final String STANDARD_DATETIME_FORMAT = "YYYY/MM/DD HH24:MI";

  /**
   * RM date format dd/MM/yyyy HH:mm.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String RM_DATE_FORMAT = "dd/MM/yyyy HH:mm";

  /**
   * RM date format with seconds dd/MM/yyyy HH:mm:ss.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String RM_DATE_FORMAT_WITH_SECOND = "dd/MM/yyyy HH:mm:ss";

  /**
   * Client date format yyyy/MM/dd HH:mm.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String CLIENT_DATE_FORMAT = "yyyy/MM/dd HH:mm";

  /**
   * Client date format with seconds yyyy/MM/dd HH:mm:ss.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String CLIENT_DATE_FORMAT_WITH_SECOND = "yyyy/MM/dd HH:mm:ss";

  /**
   * Common date format yyyyMMddHHmmss.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String COMMON_DATE_FORMAT = "yyyyMMddHHmmss"; //$IGN_Avoid_duplicate_string_literals$<working as intended>

  /**
   * SCOPES date format yyyyMMddHHmmss.
   * This pattern can be used for SimpleDateFormat in java.
   */
  public static final String SCOPES_DATE_FORMAT = "yyyyMMddHHmmss";

  /**
   * Error invalid date class message.
   */
  public static final String ERR_INVALID_DATE_CLASS = "Invalid input argument: Object is not java.util.Date nor java.lang.String";

  /**
   * Error invalid date format message.
   */
  public static final String ERR_INVALID_STRING_FORMAT = "Invalid input string format: The length is not 14-character long";

//  /**
//   * SimpleDateFormat with format yyyyMMddHHmmss.
//   */
//  public final SimpleDateFormat yyyyMMddHHmmss = new SimpleDateFormat(//$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>
//    "yyyyMMddHHmmss");

  //public constants -- END

  //public methods -- BEGIN

  /**
   * Get current time stamp as string.
   * @return current date time as string in "yyyyMMddHHmmss" format.
   */
  public static String getCurrentTimestampStr() {
    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
    Calendar currTime = Calendar.getInstance();
    return formatter.format(currTime.getTime());
  }

  /**
   * Get current time stamp as string in given format.
   * @param inFormat the input format.
   * @return current date time as string with input format.
   * @throws NullPointerException If the inFormat is null.
   * @throws IllegalArgumentException If the inFormat is incompatible with SimpleDateFormat. 
   */
  public static String getCurrentTimestampStr(String inFormat)
    throws NullPointerException, IllegalArgumentException {
    SimpleDateFormat formatter = new SimpleDateFormat(inFormat);
    Calendar currTime = Calendar.getInstance();
    return formatter.format(currTime.getTime());
  }

  /**
   * Get timestamp as string in "yyyyMMddHHmmss" format.
   * @param calendar in parameter.
   * @return date time as string in "yyyyMMddHHmmss" format.
   */
  public static String getTimestampStr(Calendar calendar) {
    return getCompactDateTimeStr(calendar);
  }

  /**
   * Get date as string in "yyyyMMdd" format.
   * @param calendar in parameter.
   * @return date as string in "yyyyMMdd" format.
   */
  public static String getCompactDateStr(Calendar calendar) {
    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
    return formatter.format(calendar.getTime());
  }

  /**
   * Get time as string in "HHmmss" format.
   * @param calendar the input calendar.
   * @return time as string in "HHmmss" format.
   */
  public static String getCompactTimeStr(Calendar calendar) {
    SimpleDateFormat formatter = new SimpleDateFormat("HHmmss");
    return formatter.format(calendar.getTime());
  }

  /**
   * Get timestamp as string in "yyyyMMddHHmmss" format.
   * @param calendar the input calendar.
   * @return timestamp as string in "yyyyMMddHHmmss" format.
   */
  public static String getCompactDateTimeStr(Calendar calendar) {
    return ( getCompactDateStr(calendar) + getCompactTimeStr(calendar) );
  }

  /**
   * Convert a string in YYYYMMDDHH24MMSS format to Calendar.
   * @param strInYYYYMMDDHH24MMSS the string in the format "YYYYMMDDHH24MMSS".
   * @return Calendar the calendar with date time specified by the input string.
   */
  public static Calendar convertStrToCalendar(String strInYYYYMMDDHH24MMSS) {
    int year = 0, month = 0, date = 0;
    int hour = 0, min = 0, sec = 0;

    year = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(0, 4), 10);
    month = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(4, 6), 10);
    date = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(6, 8), 10);
    hour = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(8, 10), 10);
    min = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(10, 12), 10);
    sec = Integer.parseInt(strInYYYYMMDDHH24MMSS.substring(12, 14), 10);

    Calendar convertedCalendar = Calendar.getInstance();
    convertedCalendar.set(year, month - 1, date, hour, min, sec);
    convertedCalendar.set(Calendar.MILLISECOND, 0);
    return convertedCalendar;
  }

  /**
   * Convert HH24 to HH 12 format.
   * @param strHour the hour in day.
   * @return HH12 string.
   */
  public static String convertHH24ToHH12(String strHour) {
    String convertHH24ToHH12 = "";
    int integerHour = Integer.parseInt(strHour, 10);

    if (integerHour == 0) {
      convertHH24ToHH12 = String.valueOf(12); //$IGN_Avoid_using_valueOf_on_java_lang_String$<working as intended>
    } else if (integerHour > 12) {
      convertHH24ToHH12 = String.valueOf(integerHour - 12); //$IGN_Avoid_using_valueOf_on_java_lang_String$<working as intended>
    } else {
      convertHH24ToHH12 = String.valueOf(integerHour); //$IGN_Avoid_using_valueOf_on_java_lang_String$<working as intended>
    }
    if (convertHH24ToHH12.length() == 1) {
      convertHH24ToHH12 = "0" + convertHH24ToHH12;
    }
    return convertHH24ToHH12;
  }

  /**
   * Format a date string in given format.
   * @param strDate Input date string, must be YYYYMMDD format.
   * @param constFormat Date string format. Must be STANDARD_DATE_FORMAT or DISPLAY_DATE_FORMAT only.
   * @return Formatted date string in given format. 
   */
  public static String formatDateString(String strDate, String constFormat) {
		
    if (strDate.length() == DEFAULT_DATE_STRING_LENGTH && isValidDate(strDate)) {
      StringBuffer formattedDateStr = new StringBuffer(20);
      String strYear = strDate.substring(0, DEFAULT_YYYY_SIZE);
      String strMonth = strDate.substring(DEFAULT_YYYY_SIZE, DEFAULT_YYYY_SIZE + DEFAULT_MM_SIZE);
      String strDay = strDate.substring(DEFAULT_YYYY_SIZE + DEFAULT_MM_SIZE, DEFAULT_YYYY_SIZE + DEFAULT_MM_SIZE + DEFAULT_DD_SIZE);

      if (constFormat.equals(STANDARD_DATE_FORMAT)) {
        formattedDateStr.append(strYear).append('/').append(strMonth).append('/').append(strDay); //$IGN_Avoid_long_method_chain$<working as intended> //$IGN_Use_constants_for_char_literals$<readable>
      } else if (constFormat.equals(DISPLAY_DATE_FORMAT)) {
        formattedDateStr.append(strDay).append('/').append(strMonth).append('/').append(strYear); //$IGN_Avoid_long_method_chain$<working as intended> //$IGN_Use_constants_for_char_literals$<readable>
      }
			
      return formattedDateStr.toString();
    }
    return strDate;		
  }

  /**
   * Format a time string.
   * @param strTime Time String in (HH24MISS) format  e.g. 134815.
   * @param constFormat STANDARD_TIME_FORMAT or DISPLAY_TIME_FORMAT_HH24 or DISPLAY_TIME_FORMAT_HH12.
   * @return Time string.
   * @see DatetimeUtils#STANDARD_DATE_FORMAT
   * @see DatetimeUtils#DISPLAY_TIME_FORMAT_HH24
   * @see DatetimeUtils#DISPLAY_TIME_FORMAT_HH12
   */
  public static String formatTimeString(String strTime, String constFormat) {
		
    if (strTime.length() == DEFAULT_TIME_STRING_LENGTH && isValidTime(strTime)) {
      StringBuffer formattedTimeStr = new StringBuffer(20);
      String strHour = strTime.substring(0, DEFAULT_HH_SIZE);
      String strMinute = strTime.substring(DEFAULT_HH_SIZE, DEFAULT_HH_SIZE + DEFAULT_MI_SIZE);
      String strSec = strTime.substring(DEFAULT_HH_SIZE + DEFAULT_MI_SIZE, DEFAULT_HH_SIZE + DEFAULT_MI_SIZE + DEFAULT_SS_SIZE);

      if (constFormat.equals(STANDARD_TIME_FORMAT)) {
        formattedTimeStr.append(strHour).append(':').append(strMinute).append(':').append(strSec); //$IGN_Avoid_long_method_chain$<working as intended> //$IGN_Use_constants_for_char_literals$<readable>
      } else if (constFormat.equals(DISPLAY_TIME_FORMAT_HH24)) {
        formattedTimeStr.append(strHour).append(':').append(strMinute); //$IGN_Use_constants_for_char_literals$<readable>
      } else if (constFormat.equals(DISPLAY_TIME_FORMAT_HH12)) {
        formattedTimeStr.append(convertHH24ToHH12(strHour)).append(':').append(strMinute); //$IGN_Use_constants_for_char_literals$<readable>
      }
			
      return formattedTimeStr.toString();
    }
    return strTime;		
  }

  /**
   * Format a date time string to given format.
   * @param strDateTime  DateTime string in "YYYYMMDDHHmmSS"  e.g. 20011221134815.
   * @param constFormat TRANSACTION_DATETIME_FORMAT or STANDARD_DATETIME_FORMAT or STANDARD_DATE_FORMAT or  STANDARD_TIME_FORMAT or DISPLAY_TIME_FORMAT_HH24.
   * @return a Formatted Date Time String e.g. 21/12/2001 13:48".
   */
  public static String formatDateTimeString(String strDateTime, String constFormat) {

    if (strDateTime.length() == DEFAULT_DATETIME_STRING_LENGTH && isValidDateTime(strDateTime)) {
      String formattedDateTimeStr = null;
			
      String strDate = strDateTime.substring(0, DEFAULT_DATE_STRING_LENGTH);
      String strTime = strDateTime.substring(DEFAULT_DATE_STRING_LENGTH, DEFAULT_DATE_STRING_LENGTH + DEFAULT_TIME_STRING_LENGTH);

      if (constFormat.equals(TRANSACTION_DATETIME_FORMAT)) {
        formattedDateTimeStr = formatDateString(strDate, DISPLAY_DATE_FORMAT) + ' ' //$IGN_Use_constants_for_char_literals$<readable>
          + formatTimeString(strTime, DISPLAY_TIME_FORMAT_HH24);
      } else if (constFormat.equals(STANDARD_DATETIME_FORMAT)) {
        formattedDateTimeStr = formatDateString(strDate, STANDARD_DATE_FORMAT) + ' ' //$IGN_Use_constants_for_char_literals$<readable>
          + formatTimeString(strTime, DISPLAY_TIME_FORMAT_HH24);
      } else if (constFormat.equals(STANDARD_DATE_FORMAT) || constFormat.equals(DISPLAY_DATE_FORMAT)) {
        formattedDateTimeStr = formatDateString(strDate, constFormat);
      } else if (constFormat.equals(STANDARD_TIME_FORMAT) || constFormat.equals(DISPLAY_TIME_FORMAT_HH24)
        || constFormat.equals(DISPLAY_TIME_FORMAT_HH12) || constFormat.equals(DISPLAY_TIME_FORMAT_WITH_PERIOD)) {
        formattedDateTimeStr = formatTimeString(strTime, constFormat);
      }
			
      return formattedDateTimeStr;
    }

    return strDateTime;
  }

  /**
   * Check if an integer string is within the given interval (inclusive at both ends).
   * @param strInteger Value to be tested.
   * @param minRange Minimum value, inclusive.
   * @param maxRange Maximum value, inclusive.
   * @return a Boolean value that indicates whether strInteger is in the range of minRange and maxRange.
   */
  public static boolean isIntegerInRange(String strInteger, int minRange, int maxRange) {
    if (strInteger == null) {
      return false;
    }
    try {
      if ( ( Integer.parseInt(strInteger, 10) < minRange ) || ( Integer.parseInt(strInteger, 10) > maxRange )) {
        return false;
      }
      return true;
    } catch (NumberFormatException e) { //$IGN_Always_use_caught_exception$<working as intended>
      return false;
    }
  }

  /**
   * Test if given string is a valid year (YYYY).
   * @param strYear the string of year.
   * @return true if valid, false otherwise.
   */
  public static boolean isYear(String strYear) {
    return isIntegerInRange(strYear, 0, 9999);
  }

  /**
   * Test if given string is a valid month (MM).
   * @param strMonth the string of month.
   * @return true if valid, false otherwise.
   */
  public static boolean isMonth(String strMonth) {
    return isIntegerInRange(strMonth, 1, 12);
  }

  /**
   * Test if given string is a valid day (dd).
   * @param strDay the string of day.
   * @return true if valid, false otherwise.
   */
  public static boolean isDay(String strDay) {
    return isIntegerInRange(strDay, 1, 31);
  }

  /**
   * Test if given string is a valid hour (HH24).
   * @param strHour the string of hour.
   * @return true if valid, false otherwise.
   */
  public static boolean isHour(String strHour) {
    return isIntegerInRange(strHour, 0, 23);
  }

  /**
   * Test if given string is a valid minute (MM).
   * @param strMinute the string of minute.
   * @return true if valid, false otherwise.
   */
  public static boolean isMinute(String strMinute) {
    return isIntegerInRange(strMinute, 0, 59);
  }

  /**
   * Test if given string is a valid second (SS).
   * @param strSecond the string of second.
   * @return true if valid, false otherwise.
   */
  public static boolean isSecond(String strSecond) {
    return isIntegerInRange(strSecond, 0, 59);
  }

  /**
   * Test if given year is a leap year.
   * @param intYear the integer of year.
   * @return true if it is a leap year, false otherwise.
   */
  public static boolean isLeapYear(int intYear) {
    if ( ( intYear % 400 ) == 0) {
      return true;
    } 
		
    if ( ( intYear % 4 ) == 0 && ( intYear % 100 ) != 0) {
      return true;
    }
    return false;
  }

  /**
   * Test if a given date string is a valid date.
   * @param strDate Date in format YYYYMMDD.
   * @return true if the given string is a valid date in format YYYYMMDD, false otherwise.
   */
  public static boolean isValidDate(String strDate) {
    if (strDate.length() != DEFAULT_DATE_STRING_LENGTH) {
      return false;
    }

    String strYear = strDate.substring(0, 4);
    String strMonth = strDate.substring(4, 6);
    String strDay = strDate.substring(6, 8);

    if (!isYear(strYear)) {
      return false;
    }
    if (!isMonth(strMonth)) {
      return false;
    }
    if (!isDay(strDay)) {
      return false;
    }

    //First element is dummy for the simplicity of using DaysInMonthArray(month)
    int[] daysInMonthArray;
    int[] arrayLeap = {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    int[] arrayNonLeap = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    if (isLeapYear(Integer.parseInt(strYear, 10))) {
      daysInMonthArray = arrayLeap;
    } else {
      daysInMonthArray = arrayNonLeap;
    }

    if (Integer.parseInt(strDay, 10) > daysInMonthArray[Integer.parseInt(strMonth, 10)]) {
      return false;
    }

    return true;
  }

  /**
   * Test if a given time string is valid. 
   * @param strTime HH24MISS format. eg 161105  for 4:11:05 PM.
   * @return  true if the given string is a valid time in format HH24MISS, false otherwise.
   */
  public static boolean isValidTime(String strTime) {
    if (strTime.length() != DEFAULT_TIME_STRING_LENGTH) {
      return false;
    }

    String strHour = strTime.substring(0, 2);
    String strMinute = strTime.substring(2, 4);
    String strSec = strTime.substring(4, 6);

    if (!isHour(strHour)) {
      return false;
    }
    if (!isMinute(strMinute)) {
      return false;
    }
    if (!isSecond(strSec)) {
      return false;
    }

    return true;
  }

  /**
   * Test if a given date time string is valid.
   * @param strDateTime the string of date time.
   * @return true if valid, false otherwise.
   */
  public static boolean isValidDateTime(String strDateTime) {
    if (strDateTime.length() != DEFAULT_DATETIME_STRING_LENGTH) {
      return false;
    }
    if (!isValidDate(strDateTime.substring(0, DEFAULT_DATE_STRING_LENGTH))) {
      return false;
    }
    if (!isValidTime(strDateTime.substring(DEFAULT_DATE_STRING_LENGTH, DEFAULT_DATE_STRING_LENGTH + DEFAULT_TIME_STRING_LENGTH))) {
      return false;
    }

    return true;
  }

  /**
   * Format a date in dd/MM/yyyy HH:mm.
   * @param dateTime the string of date time.
   * @return A date in dd/MM/yyyy HH:mm.
   */
  public static String formatDate(Date dateTime) {
    if (dateTime == null) {
      return "";
    }
    SimpleDateFormat formatter = new SimpleDateFormat(RM_DATE_FORMAT);
    return formatter.format(dateTime);
  }

  /**
   * Get the year from given calendar.
   * @param cal the input calendar.
   * @return year string.
   */
  public static String getYear(Calendar cal) {
    return "" + cal.get(Calendar.YEAR);
  }

  /**
   * Get the month from given calendar.
   * @param cal the input calendar.
   * @return month string.
   */
  public static String getMonth(Calendar cal) {
    String monthStr = "";
    if (cal.get(Calendar.MONTH) + 1 < 10) {
      monthStr = "0" + ( cal.get(Calendar.MONTH) + 1 );
    } else {
      monthStr = "" + ( cal.get(Calendar.MONTH) + 1 );
    }
    return monthStr;
  }

  /**
   * Get the date from given calendar.
   * @param cal the input calendar.
   * @return date string.
   */
  public static String getDate(Calendar cal) {
    String dayStr = "";
    if (cal.get(Calendar.DATE) < 10) {
      dayStr = "0" + cal.get(Calendar.DATE);
    } else {
      dayStr = "" + cal.get(Calendar.DATE);
    }
    return dayStr;
  }

  /**
   * Format a date in given string format.
   * @see java.text.SimpleDateFormat
   * @param date the input date.
   * @param formatStr the format string.
   * @return Formatted date string.
   */
  public static String formatDate(Date date, String formatStr) {
    if (date == null) {
      return "";
    }
    if (formatStr == null) {
      formatStr = SCOPES_DATE_FORMAT; //$IGN_Avoid_changing_method_arguments$<working as intended>
    }
    SimpleDateFormat smf = new SimpleDateFormat(formatStr);
    return smf.format(date);
  }

  /**
   * Convert a date object or date string into a date object.
   * @param o Object of type java.util.Date or java.lang.String.
   * @return date object.
   * @throws InvalidDateException Object contains an invalid date.
   */
  public static Date convertToDate(Object o)
    throws InvalidDateException {
	 SimpleDateFormat yyyyMMddHHmmss = new SimpleDateFormat(//$IGN_Use_proper_naming_convention_for_constant_fields$<working as intended>
			    "yyyyMMddHHmmss");
    if (o instanceof java.util.Date date) {
      return date;
    }

    if (! ( o instanceof java.lang.String )) {
      throw new InvalidDateException(ERR_INVALID_DATE_CLASS);
    }

    String longFormat = (String) o; //$IGN_Avoid_casting_without_check$<working as intended>
    try {
      return yyyyMMddHHmmss.parse(longFormat);
    } catch (ParseException e) { //$IGN_Always_use_caught_exception$<working as intended>
      throw new InvalidDateException(ERR_INVALID_STRING_FORMAT);
    }
  }

  /**
   * Today.
   * @return today.
   */
  public static Date getCurrentDate() {
    return Calendar.getInstance().getTime();
  }

  /**
   * Get the date after given milliseconds.
   * @param timeout timeout in milliseconds.
   * @return future date after given milliseconds.
   */
  public static Date getDateAfterMilli(int timeout) {
    Calendar cal = Calendar.getInstance();
    cal.add(Calendar.MILLISECOND, timeout);
    return cal.getTime();
  }
  //public methods -- END

}
