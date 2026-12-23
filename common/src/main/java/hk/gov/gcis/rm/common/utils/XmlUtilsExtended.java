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

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import hk.gov.gcis.rm.common.logging.Logger;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.Canonicalizer;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.io.DOMReader;
import org.dom4j.io.DOMWriter;
import org.dom4j.io.SAXReader;

/**
 * XML Utility extended.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.15  2014/01/28 10:21:26  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.14  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.13  2011/06/10 05:48:14  marcus
 * <br/>security audit comment (1.3.3), Mechanism in Logging Detailed and Error Messages (System.err/ System.out/ PrintStackTrace)
 * <br/>
 * <br/>Revision 1.12  2006/09/11 04:44:34  gary
 * <br/>Add output function.
 * <br/>
 * <br/>Revision 1.11  2006/07/06 09:12:22  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.10  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.9  2006/06/30 02:50:23  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.8  2006/06/28 05:59:24  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.7  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.6  2006/06/16 08:28:06  edmond
 * <br/>no message
 * <br/>
 * <br/>Revision 1.5  2006/06/05 11:40:37  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.4  2006/05/29 12:48:45  gary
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
public class XmlUtilsExtended {

	/**
	 * Converts an input stream of XML to a map.
	 * @param in XML input stream
	 * @return Map of XML
	 * @throws Exception
	 */
	public static Map xml2Map(InputStream in)
			throws Exception {
		//long startTime = System.currentTimeMillis();
		SAXReader reader = new SAXReader();
		Map map = xml2Map(reader.read(in));
		//long endTime = System.currentTimeMillis();
		//System.out.println("XML 2 Map finished in "
		//+ ((endTime - startTime) / 1000.0) + " sec");
		return map;
	}

	/**
	 * Converts a map into a XML Document.
	 * @param map Map of XML
	 * @return XML Document
	 * @throws Exception
	 */
	// public static org.w3c.dom.Document map2XML(Map map)
	// 		throws Exception {
	// 	m_log.logInfo("Map to XML conversion start");
	// 	if (map == null) {
	// 		m_log.logInfo("Null map given, returning null");
	// 		return null;
	// 	}
	// 	long startTime = System.currentTimeMillis();
	// 	Document doc = DocumentHelper.createDocument();
	// 	Map namespaceMap = generateNamespaceMap(map);
	// 	TreeMap xmlMap = null;
	// 	if (map instanceof TreeMap<?,?> treeMap) {
	// 		xmlMap = treeMap;
	// 	} else {
	// 		xmlMap = new TreeMap(map);
	// 	}
	// 	Iterator iterator = xmlMap.keySet().iterator();
	// 	while (iterator.hasNext()) {
	// 		String xpath = (String) iterator.next();
	// 		String value = (String) xmlMap.get(xpath);
	// 		StringTokenizer st = new StringTokenizer(xpath, "/");
	// 		if (st.hasMoreTokens()) {
	// 			String elementName = st.nextToken();
	// 			Element element = null;
	// 			if (!doc.hasContent()) {
	// 				element = createElement(elementName, map, namespaceMap);
	// 				doc.setRootElement(element);
	// 			} else {
	// 				element = doc.getRootElement();
	// 			}
	// 			if (st.hasMoreTokens()) {
	// 				addElement(element, st.nextToken(), st, value, xmlMap, namespaceMap);
	// 			}
	// 		}
	// 	}
	// 	DOMWriter domWriter = new DOMWriter(org.apache.xerces.dom.DocumentImpl.class);
	// 	m_log.logInfo("Map to XML conversion end");
	// 	long endTime = System.currentTimeMillis();
	// 	m_log.logInfo("Map to XML conversion finished in " + ( endTime - startTime ) / 1000.0 + " sec");
	// 	//System.out.println("Map to XML conversion finished in "
	// 	//+ (endTime - startTime) / 1000.0 + " sec");
	// 	return domWriter.write(doc);
	// }

	private static Map generateNamespaceMap(Map map) {
		Iterator iterator = map.keySet().iterator();
		Map nsMap = new HashMap();
		while (iterator.hasNext()) {
			String xpath = (String) iterator.next();
			int xmlnsIdx = xpath.indexOf("/@xmlns:");
			if (xmlnsIdx != -1) {
				String elementPath = xpath.substring(0, xmlnsIdx);
				ArrayList prefixList = new ArrayList();
				if (nsMap.containsKey(elementPath)) {
					prefixList = (ArrayList) nsMap.get(elementPath);
				}
				String prefix = "";
				if (xpath.length() > xmlnsIdx + 8) {
					prefix = xpath.substring(xmlnsIdx + 8);
				}
				prefixList.add(prefix);
				nsMap.put(elementPath, prefixList);
			}
		}
		return nsMap;
	}

	private static Element createElement(String elementName, Map xmlMap, Map namespaceMap) {
		return createElement(null, elementName, xmlMap, namespaceMap);
	}

	private static Element createElement(Element parentElement, String elementName, Map xmlMap, Map namespaceMap) {
		int colonIdx = elementName.indexOf(':');
		int openBracketIdx = elementName.indexOf('[');
		Element element = DocumentHelper.createElement(elementName);
		String localName = elementName;
		String prefix = "";
		Namespace namespace = null;
		String xpath = ( parentElement == null ? "" : parentElement.getUniquePath() ) + "/" + elementName;
		if (openBracketIdx != -1) {
			localName = localName.substring(0, openBracketIdx);
		}
		if (colonIdx != -1) {
			localName = localName.substring(colonIdx + 1);
			prefix = elementName.substring(0, colonIdx);
		}
		ArrayList prefixList = (ArrayList) namespaceMap.get(xpath);
		if (prefixList != null) {
			Iterator iterator = prefixList.iterator();
			while (iterator.hasNext()) {
				String tempPrefix = (String) iterator.next();
				String uri = (String) xmlMap.get(xpath + "/@xmlns:" + tempPrefix);
				Namespace tempNamespace = new Namespace(tempPrefix, uri);
				if (prefix.equals(tempPrefix)) {
					namespace = tempNamespace;
				}
				element.add(tempNamespace);
			}
		}
		if (namespace == null && parentElement != null) {
			namespace = parentElement.getNamespaceForPrefix(prefix);
		}
		element.setQName(new QName(localName, namespace));
		return element;
	}

	private static Namespace findNamespace(Element parentElement, String prefix, String localName, Map xmlMap) {
		Namespace namespace = Namespace.NO_NAMESPACE;
		String xpath = ( parentElement == null ? "" : parentElement.getUniquePath() ) + "/" + prefix + ":" + localName;
		String uri = (String) xmlMap.get(xpath + "/@xmlns:" + prefix);
		if (uri != null) {
			namespace = new Namespace(prefix, uri);
		} else {
			namespace = parentElement.getNamespaceForPrefix(prefix);
		}
		return namespace;

	}

	private static Element addElement(Element element, String elementName, StringTokenizer st, String value, Map xmlMap, Map namespaceMap) {
		Element tempElement = element;
		if (elementName != null && !elementName.startsWith("@")) {
			tempElement = findElement(element, elementName, xmlMap);
			if (tempElement == null) {
				tempElement = createElement(element, elementName, xmlMap, namespaceMap);
				element.add(tempElement);
			}
		}
		if (st.hasMoreTokens()) {
			return addElement(tempElement, st.nextToken(), st, value, xmlMap, namespaceMap);
		} else {
			if (!elementName.startsWith("@xmlns:")) {
				if (elementName.startsWith("@")) {
					tempElement.addAttribute(new QName(elementName.substring(1)), value);
				} else {
					tempElement.setText(value);
				}
			}
		}
		return tempElement;
	}

	private static Element findElement(Element element, String xpath, Map xmlMap) {
		int elementNo = 0;
		String tempXpath = xpath;
		int colonIdx = tempXpath.indexOf(':');
		String prefix = "";
		if (colonIdx != -1) {
			prefix = tempXpath.substring(0, colonIdx);
			tempXpath = tempXpath.substring(colonIdx + 1);
		}
		Namespace namespace = findNamespace(element, prefix, tempXpath, xmlMap);

		int openBracketIdx = tempXpath.indexOf('[');
		if (openBracketIdx != -1) {
			int closeBracketIdx = tempXpath.indexOf(']');
			elementNo = Integer.parseInt(tempXpath.substring(openBracketIdx + 1, closeBracketIdx)) - 1;
			tempXpath = tempXpath.substring(0, openBracketIdx);
		}

		List list = element.elements(new QName(tempXpath, namespace));
		if (list.size() > elementNo) {
			return (Element) list.get(elementNo);
		} else {
			return null;
		}
	}

	/**
	 * Converts a map into a XML Document.
	 * @param doc XML Document
	 * @return XML Document
	 * @throws Exception
	 */
	public static Map xml2Map(org.w3c.dom.Document doc)
			throws Exception {
		DOMReader reader = new DOMReader();
		org.dom4j.Document document = reader.read(doc);
		return xml2Map(document);
	}

	private static Map xml2Map(Document document)
			throws Exception {

		TreeMap xmlMap = new TreeMap();
		Map namespaceCache = new HashMap();
		Element rootElement = document.getRootElement();

		resolveElement(rootElement, namespaceCache, xmlMap);

		//Show all namespaces
		Iterator itor = namespaceCache.keySet().iterator();
		while (itor.hasNext()) {
			String xpath = (String) itor.next();
			xmlMap.put(xpath, namespaceCache.get(xpath));
		}
		return xmlMap;

	}

	private static void resolveElement(Element element, Map namespaceCache, TreeMap xmlMap)
			throws Exception {
		//check namespace already declared

		List declaredNS = element.declaredNamespaces();
		Iterator iterator = declaredNS.iterator();
		while (iterator.hasNext()) {
			Namespace ns = (Namespace) iterator.next();
			namespaceCache.put(element.getUniquePath() + "/@xmlns:" + ns.getPrefix(), ns.getURI());
		}
		resolveAttributes(element, xmlMap);
		if ( ( element.getText() != null && !"".equals(element.getTextTrim()) ) || !element.hasContent()) {
			xmlMap.put(element.getUniquePath(), element.getText());
		}

		Iterator itor = element.elementIterator();
		while (itor.hasNext()) {
			Element child = (Element) itor.next();
			resolveElement(child, namespaceCache, xmlMap);
		}
	}

	private static void resolveAttributes(Element element, TreeMap xmlMap)
			throws Exception {
		Iterator itor = element.attributeIterator();
		while (itor.hasNext()) {
			Attribute attr = (Attribute) itor.next();
			if (attr.getText() != null && !"".equals(attr.getText())) {
				//System.out.println(attr.getUniquePath()+"="+attr.getText());
				xmlMap.put(attr.getUniquePath(), attr.getText());
			}
		}
	}

	/**
	 * Print a XML node to output stream, using Xerces library.
	 *
	 * @param node XML document node
	 * @param os Output stream
	 * @throws TransformerException when transform fails.
	 */
	public static void prettyPrintXMLToStream(org.w3c.dom.Node node, OutputStream os)
			throws TransformerException {

		TransformerFactory tfactory = TransformerFactory.newInstance();
		Transformer serializer;
		serializer = tfactory.newTransformer();
		//Setup indenting to "pretty print"
		serializer.setOutputProperty(OutputKeys.INDENT, "yes");
		serializer.setOutputProperty("{ http://xml.apache.org/xslt }indent-amount", "4");

		serializer.transform(new DOMSource(node), new StreamResult(os));
	}

	/**
	 * Print a XML node to output stream, using XML security's Canonicalizer C14N with comments.
	 * Note: all exceptions are caught without throwing, this method is not suitable for production.
	 * (debug purpose only)
	 *
	 * @param node Document Node
	 * @param os Output stream
	 */
	public static void outputDocToStream(org.w3c.dom.Node node, OutputStream os) {
		try {
			org.apache.xml.security.Init.init();
            Canonicalizer.getInstance(Canonicalizer.ALGO_ID_C14N_WITH_COMMENTS).canonicalizeSubtree(node, os);
		} catch (InvalidCanonicalizerException ex) {
			m_log.logError(ex.toString(), ex);
			//throw new RuntimeException(ex.getMessage());
		} catch (CanonicalizationException ex) {
			m_log.logError(ex.toString(), ex);
			//throw new RuntimeException(ex.getMessage());
		}
	}

	private static Logger m_log = Logger.getLogger(XmlUtilsExtended.class);
}
