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
package hk.gov.gcis.rm.common.utils.xml;

import java.util.Map;

import org.w3c.dom.Document;

/**
 * Interface for converting between XML and Map.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2006/11/06 11:03:13  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.8  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.7  2006/06/28 06:00:05  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.6  2006/06/27 08:41:31  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.5  2006/06/13 07:29:54  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.4  2006/05/29 13:09:17  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.3  2006/05/29 13:07:25  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:06:15  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 *
 */
public interface IXMLConversionManager {
	
  /**
   * Converts a DOM XML Document to a Map.
   * @param document DOM XML Document
   * @return Map of (key,value) pair.  Implementation can decided what key value pairs to use or format.
   * @throws Exception
   */
  public Map xml2Map(Document document)
    throws Exception; //$IGN_Avoid_unnecessary_modifiers$<readable>
	
  /**
   * Converts a Map to a DOM XML Document.
   * @param map Map of (key,value) pair.  Implementation can decided what key value pairs to use or format.
   * @return DOM XML Document 
   * @throws Exception
   */
  // public Document map2XML(Map map)
  //   throws Exception; //$IGN_Avoid_unnecessary_modifiers$<readable>
}
