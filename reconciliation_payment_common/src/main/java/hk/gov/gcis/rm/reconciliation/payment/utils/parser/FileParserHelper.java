/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.utils.parser;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;


/**
 * Helper class to parse recon file.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6.2.1  2007/06/22 06:27:27  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/19 03:15:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/13 06:49:54  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/07/11 11:33:16  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 05:44:22  alexis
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
public class FileParserHelper {
	
	private static final char           ZERO = '0';
	private static final char           ONE  = '1';
	
	private String           parseStr = ""; //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
	private ParsePosition    parsePos = new ParsePosition(0);
	private ParsePosition    marker   = null; 
	
	
	/**
	 * Perform initialization of recon file.
     *	
     * @param  s The recon file string 
     */
	public void     initialize(String s) {
		parseStr = s;
		parsePos = new ParsePosition(0);
	}
	
	/**
	 * Mark the current parsing position.
     *	
     */
	public void     mark() { //$IGN_Use_proper_naming_convention_for_setters$<Working as intended>
		marker = parsePos;
	}
	
	/**
	 * Reset the parsing position.
     *	
     */
	public void     reset() {
		if (marker == null) {
			return;
		}
		parsePos = marker;
	}
	
	/**
	 * Extract and parse the string field. 
     * @param size Size of the string
	 *
	 * @return The extracted string value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the string value.	
     */
	public String  parseString(int size) throws ParseException {
		try {
			String s = parseStr.substring(parsePos.getIndex(), parsePos.getIndex() + size);
			parsePos.setIndex(parsePos.getIndex() + size);
			return s.trim();
		}
		catch (StringIndexOutOfBoundsException e) {
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the integer field. 
     * @param digits Number of digits
	 *
	 * @return The extracted integer value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the integer value.	
     */
	public int      parseInt(int digits)  throws ParseException {
		try {
			String s = parseString(digits);
			return Integer.parseInt(s);
		}
		catch (NumberFormatException e) {
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the long field. 
     * @param digits Number of digits
	 *
	 * @return The extracted long value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the long value.	
     */
	public long     parseLong(int digits) throws ParseException {
		try {
			String s = parseString(digits);
			return Long.parseLong(s);
		}
		catch (NumberFormatException e) {
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the double field. 
     * @param digits Number of digits
	 *
	 * @return The extracted double value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the double value.	
     */
	public double      parseDouble(int digits)  throws ParseException {
		try {
			String s = parseString(digits);
			return Double.parseDouble(s);
		}
		catch (NumberFormatException e) {
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the character field. 
     *
	 * @return The extracted character value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the character value.	
     */
	public char     parseChar()           throws ParseException {
		try {
			char c = parseStr.charAt(parsePos.getIndex()); //$IGN_Avoid_using_String_charAt$<Working as intended>
			parsePos.setIndex(parsePos.getIndex() + 1);
			return c;
		}
		catch (StringIndexOutOfBoundsException e) {
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the date field. 
     * @param size Either long date format or short date format
     * 
	 * @return The extracted date value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the date value.	
     */
	public Date     parseDate(int size)   throws ParseException {
		String dateStr = parseString(size);
		DateFormat       shortDateTimeFormat = new SimpleDateFormat("yyyyMMdd"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		DateFormat       longDateTimeFormat  = new SimpleDateFormat("yyyyMMddHHmmss"); //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		try {
			
			Date d = longDateTimeFormat.parse(dateStr, new ParsePosition(0));
			if (d == null) {
				d = shortDateTimeFormat.parse(dateStr, new ParsePosition(0));
				if ( d == null ) {
					throw new ParseException("Invalid date"); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
				}
			}
			return d;
		}
		catch (Exception e) { //$IGN_Avoid_exception_as_flow_control$<Working as intended>
			throw new ParseException(e); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
		}
	}
	
	/**
	 * Extract and parse the boolean field. 
     * 
	 * @return The extracted boolean value is returned.
	 * @throws ParseException Occurs when fails to parse and extract the boolean value.	
     */
	public boolean  parseBoolean()        throws ParseException {
		
		char ch = parseChar();
		
		switch (ch) {
		case ZERO:
			return false;
		case ONE:
			return true;
		default:
			throw new ParseException("Unknown boolean: " + ch); //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended> //$IGN_Avoid_string_literals_except_in_constant_declarations$<Working as intended>
		}
	}
}
