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
package hk.gov.gcis.rm.common.utils.xml.impl;

import java.util.Map;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.utils.XmlUtilsExtended;
import hk.gov.gcis.rm.common.utils.xml.IXMLConversionManager;

/**
 * An XPath map implementation of IXMLConversionManager.  <br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2006/07/11 11:50:14  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.4  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.3  2006/06/13 07:29:54  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:13:01  gary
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
public class XMLConversionManagerImpl implements IXMLConversionManager {

  /**
   * Converts a DOM XML Document to a Map of key-value pairs.
   * The key is an actual XPath format and value is the value denoted by the XPath.
   *   
   * @see IXMLConversionManager#xml2Map(org.w3c.dom.Document)
   * @param document XML Document
   * @return Map converted from XML.
   * @throws Exception exception in operation.
   */
  public Map xml2Map(Document document)
    throws Exception {
		
    return XmlUtilsExtended.xml2Map(document);
	
  }
	
  /**
   * Converts a Map to DOM XML Document.
   * @param map The key is an actual XPath format and value is the value denoted by the XPath.
   * @return DOM XML Document 
   * @see IXMLConversionManager#map2XML(java.util.Map)
   * @throws Exception exception in operation.
   */
  // public Document map2XML(Map map)
  //   throws Exception {
		
  //   return XmlUtilsExtended.map2XML(map);
	
  // }

}
