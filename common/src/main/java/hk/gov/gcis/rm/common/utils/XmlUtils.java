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

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import hk.gov.gcis.rm.common.logging.Logger;
import jakarta.xml.soap.Name;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * XML Utility.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.22  2014/10/17 08:53:19  lawman
 * <br/>check if (nodeList.item(i).getNodeType() == Node.ELEMENT_NODE) {
 * <br/>before newDoc.appendChild(n);
 * <br/>
 * <br/>Revision 1.21  2014/09/11 04:14:02  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.20  2014/09/02 06:32:57  kai
 * <br/>Add function to convert SOAP message to Document.
 * <br/>
 * <br/>Revision 1.19  2014/08/28 05:44:19  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.18  2014/08/27 10:19:48  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.17  2014/08/25 06:30:01  kai
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.16  2014/08/25 04:50:54  lawman
 * <br/>*** empty log message ***
 * <br/>
 * <br/>Revision 1.15  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.14  2011/06/10 05:50:11  marcus
 * <br/>security audit comment (1.3.3), Mechanism in Logging Detailed and Error Messages (System.err/ System.out/ PrintStackTrace)
 * <br/>
 * <br/>Revision 1.13  2007/06/21 08:11:38  gary
 * <br/>Bug fix concurrency issue.
 * <br/>
 * <br/>Revision 1.12  2006/10/23 11:25:41  alexis
 * <br/>Add method printXMLToStream
 * <br/>
 * <br/>Revision 1.11  2006/08/25 04:35:19  alexis
 * <br/>Add comments
 * <br/>
 * <br/>Revision 1.10  2006/08/25 04:34:09  alexis
 * <br/>Add overloaded method createDomDocument(s, encoding), to allow document be created using the specified encoding
 * <br/>
 * <br/>Revision 1.9  2006/08/03 08:48:28  gary
 * <br/>Default builder factory to be namespace aware.  Under testing.
 * <br/>
 * <br/>Revision 1.8  2006/07/11 11:49:41  gary
 * <br/>Added comments.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:11  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/30 02:49:54  gary
 * <br/>Spell check.
 * <br/>
 * <br/>Revision 1.4  2006/06/28 05:59:24  gary
 * <br/>Typo.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 11:40:08  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 12:46:51  gary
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
public class XmlUtils {

  static DocumentBuilderFactory dbf = null;

  static void init() {
    try {
      dbf = DocumentBuilderFactory.newInstance();
      dbf.setNamespaceAware(true);
    } catch (Exception e) {
      m_logger.logError("General exception raised in SoapUtils init", e);
    }
  }

  static {
    init();
  }

  //public constant(s) -- BEGIN
  /**
   * Constant used in getElementDetails, to store the element values.
   */
  public static final String VALUE_PROP = "value";

  /**
   * Constant used in getElementDetails, to store the element counts.
   */
  public static final String COUNT_PROP = "count";

  /**
   * Constant used in createDomDocument, to define a default encoding.
   */
  public static final String DEFAULT_ENCODING = "UTF-8";

  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Convenient method to create a new XML Document.
   * @return a new Document.
   */
  public static Document createDomDocument() {
    try {
      DocumentBuilder docBuilder = dbf.newDocumentBuilder();
      Document doc = docBuilder.newDocument();
      return doc;
    } catch (Exception e) {
      m_logger.logError(e.toString(), e);
    }
    return null;
  }

  /**
   * Convenient method to create a new XML Document from string.
   * @param s the XML string.
   * @return a new Document.
   */
  public static Document createDomDocument(String s) {
    return createDomDocument(s, DEFAULT_ENCODING);
  }

  /**
   * Convenient method to create a new XML Document from string, with encoding specified.
   * @param s the XML string.
   * @param encoding Specified encoding.
   * @return a new Document.
   */
  public static Document createDomDocument(String s, String encoding) {
    try {
      ByteArrayInputStream bais = new ByteArrayInputStream(s.getBytes(encoding));
      DocumentBuilder docBuilder = dbf.newDocumentBuilder();
      Document doc = docBuilder.parse(bais);
      return doc;
    } catch (Exception e) {
      m_logger.logError(e.toString(), e);
    }
    return null;
  }

  /**
   * Get the element counts, element values in an XML node.
   * @param nl the XML node list.
   * @param names the names of elements to be checked.
   * @param namespace the namespace of the elements to be checked.
   * @return the map containing the element counts and element values.
   */
  public static Map getElementDetails(NodeList nl, String[] names, String namespace) {
    Map resultMap = new HashMap();
    int size = ( names == null ) ? 0 : names.length;
    if (size == 0) {
      return resultMap;
    }
    String[] values = new String[size];
    int[] count = new int[size];

    int nlsize = nl.getLength();
    int i = 0, j = 0;
    Node node = null;
    String name = null, uri = null;

    for (i = 0; i < nlsize; i++) {
      node = nl.item(i);
      name = node.getLocalName();
      uri = node.getNamespaceURI();
      for (j = 0; j < size; j++) {
        if (names[j].equals(name) && ( namespace == null || namespace.equals(uri) )) {
          if (node.getFirstChild() != null) {
            values[j] = node.getFirstChild().getNodeValue();
          }
          count[j] = count[j] + 1;
        }
      }
    }

    resultMap.put(VALUE_PROP, values);
    resultMap.put(COUNT_PROP, count);
    return resultMap;
  }

  /**
   * Get the element element values in an XML node.
   * @param nl the node list.
   * @param names the names of the elements.
   * @return the element values.
   */
  public static String[] retrieveElements(NodeList nl, String[] names) {
    int size = names.length;
    String[] values = new String[size];

    int nlsize = nl.getLength();
    int i = 0, j = 0;
    org.w3c.dom.Node node = null;

    for (i = 0; i < nlsize; i++) {
      node = nl.item(i);
      for (j = 0; j < size; j++) {
        if (names[j].equals(node.getLocalName()) && node.getFirstChild() != null) {
          values[j] = node.getFirstChild().getNodeValue();
        }
      }
    }
    return values;
  }

  /**
   * Get element values in an Iterator.
   * @param it the iterator.
   * @param tags the localnames to of the elements should match.
   * @param namespaces the namespaces to of the elements should match.
   * @return the element values.
   */
  public static String[] retrieveElements(Iterator it, String[] tags, String[] namespaces) {
    int size = tags.length;
    String[] values = new String[size];

    SOAPElement soapElement = null;
    Name elementName = null;
    String elementValue = null;
    String localName = null, uri = null;

    while (it.hasNext()) {
      soapElement = (SOAPElement) it.next();
      elementName = soapElement.getElementName();
      elementValue = soapElement.getValue();
      localName = elementName.getLocalName();
      uri = elementName.getURI();
      int i = 0;

      for (i = 0; i < size; i++) {
        if (tags[i].equals(localName) && ( namespaces == null || namespaces[i].equals(uri) )) {
          values[i] = elementValue;
        }
      }
    }
    return values;
  }

  /**
   * Get the element values from the iterator.
   * @param it the iterator.
   * @param tags the localnames to of the elements should match.
   * @return the element values.
   */
  public static String[] retrieveElements(Iterator it, String[] tags) {
    return retrieveElements(it, tags, (String[]) null);
  }

  /**
   * Get the element values from the iterator.
   * @param it the iterator.
   * @param tags the localnames to of the elements should match.
   * @param namespace the namespace of the elements should match.
   * @return the element values.
   */
  public static String[] retrieveElements(Iterator it, String[] tags, String namespace) {
    int size = tags.length;
    String[] namespaces = new String[size];
    int i = 0;
    for (i = 0; i < size; i++) {
      namespaces[i] = namespace;
    }
    return retrieveElements(it, tags, namespaces);
  }

  /**
   * Get the number of appearance of an element in a parent node.
   * @param parent the parent node.
   * @param localname the localname of the element.
   * @param namespace the namespace of the element.
   * @return the number of appearance.
   */
  public static int getElementCount(org.w3c.dom.Node parent, String localname, String namespace) {
    m_logger.logDebug("[getElementCount]\t localname: " + localname + " namespace: " + namespace);
    int count = 0;
    int i = 0;

    NodeList nodelist = parent.getChildNodes();
    int nodelen = nodelist.getLength();

    org.w3c.dom.Node dummy = null;
    String name = null, uri = null;

    for (i = 0; i < nodelen; i++) {
      dummy = nodelist.item(i);
      name = dummy.getLocalName();
      uri = dummy.getNamespaceURI();
      m_logger.logDebug("[getElementCount]\t name: " + name + " uri: " + uri);
      if (namespace != null) {
        if (localname.equals(name) && namespace.equals(uri)) {
          count++;
        }
      } else {
        if (localname.equals(name) && uri == null) {
          count++;
        }
      }
    }
    return count;
  }

  /**
   * Get the number of appearance of an element in a parent node.
   * @param parent the parent node.
   * @param localname the localnames of the element.
   * @param namespace the namespaces of the element.
   * @return the number of appearance.
   */
  public static int[] getElementCount(org.w3c.dom.Node parent, String[] localname, String namespace) {
    int i = 0, j = 0;

    int[] result = new int[localname.length];

    NodeList nodelist = parent.getChildNodes();
    int nodelen = nodelist.getLength();

    org.w3c.dom.Node dummy = null;
    String name = null, uri = null;

    for (i = 0; i < nodelen; i++) {
      dummy = nodelist.item(i);
      name = dummy.getLocalName();
      uri = dummy.getNamespaceURI();
      for (j = 0; j < localname.length; j++) {
        if (localname[j].equals(name) && namespace.equals(uri)) {
          result[j]++;
        }
      }
    }
    return result;
  }

  /**
   * Get the first element node from the parent node.
   * @param node the parent node.
   * @param localname the localname of the element should match.
   * @param namespace the namespace of the element should match.
   * @return the first matched element.
   */
  public static org.w3c.dom.Node getFirstElement(org.w3c.dom.Node node, String localname, String namespace) {
    int i = 0;

    NodeList nodelist = node.getChildNodes();
    int nodelen = nodelist.getLength();

    org.w3c.dom.Node dummy = null;
    String name = null, uri = null;

    for (i = 0; i < nodelen; i++) {
      dummy = nodelist.item(i);
      name = dummy.getLocalName();
      uri = dummy.getNamespaceURI();

      if (namespace != null) {
        if (localname.equals(name) && namespace.equals(uri)) {
          return dummy;
        }
      } else {
        if (localname.equals(name) && uri == null) {
          return dummy;
        }
      }
    }
    return null;
  }

  /**
   * Print a XML node to output stream without pretty print formatting, using Xerces library.
   *
   * @param node XML document node
   * @param os Output stream
   * @throws TransformerException when transform fails.
   */
  public static void printXMLToStream(org.w3c.dom.Node node, OutputStream os)
    throws TransformerException {

    printXMLToStream(node, os, false);
  }

  /**
   * Print a XML node to output stream, using Xerces library.
   *
   * @param node XML document node
   * @param os Output stream
   * @param isPrettyPrint Pretty print indicator
   * @throws TransformerException when transform fails.
   */
  public static void printXMLToStream(org.w3c.dom.Node node, OutputStream os, boolean isPrettyPrint)
    throws TransformerException {

    TransformerFactory tfactory = TransformerFactory.newInstance();
    Transformer serializer;
    serializer = tfactory.newTransformer();

    if (isPrettyPrint) {
      //Setup indenting to "pretty print"
      serializer.setOutputProperty(OutputKeys.INDENT, "yes");
      serializer.setOutputProperty("{ http://xml.apache.org/xslt }indent-amount", "4");
    }
    serializer.transform(new DOMSource(node), new StreamResult(os));
  }

  public static String DOMtoString(Node node) throws TransformerException {
    TransformerFactory tf = TransformerFactory.newInstance();
    Transformer transformer = tf.newTransformer();
    transformer.setOutputProperty("omit-xml-declaration", "yes");
    StringWriter writer = null;
    try {
      writer = new StringWriter();
      transformer.transform(new DOMSource(node), new StreamResult(writer));
      return writer.toString();
    } finally {
      try {
        if (writer != null) {
          writer.close();
        }
      } catch (IOException ignore) {}
    }
  }

  public static Document copyDOM(final Document doc) throws Exception {
    //Cannot use the commented implementation because axis2 lib include xalan.jar
    //TransformerFactory tfactory = TransformerFactory.newInstance();
    //Transformer tx   = tfactory.newTransformer();
    //DOMSource source = new DOMSource(doc);
    //DOMResult result = new DOMResult();
    //tx.transform(source,result);
    //return (Document) result.getNode();

    String docStr = DOMtoString(doc);
    DocumentBuilder builder = dbf.newDocumentBuilder();
    StringReader sr = null;
    Document docCopy = null;
    try {
      sr = new StringReader(docStr);
      docCopy = builder.parse(new InputSource(sr));
    } finally {
      if (sr != null) {
        sr.close();
      }
    }

    return docCopy;
  }

	public static Document nodeToDOM(Node node) throws Exception {
    TransformerFactory tfactory = TransformerFactory.newInstance();
    Transformer tx = tfactory.newTransformer();
    DOMSource source = new DOMSource();
    source.setNode(node);
    DOMResult result = new DOMResult();
    tx.transform(source, result);
    return (Document) result.getNode();
  }

	public static Document extractSoapBodyContent(SOAPBody soapBody) throws Exception {
    DocumentBuilder builder = dbf.newDocumentBuilder();
    Document newDoc = builder.newDocument();

    NodeList nodeList = soapBody.getChildNodes();
    for (int i = 0; i < nodeList.getLength(); i++) {
      if (nodeList.item(i).getNodeType() == Node.ELEMENT_NODE) {
        Node n = newDoc.importNode(nodeList.item(i), true);
        newDoc.appendChild(n);
      }
    }

    return newDoc;
  }

	public static Document soapMessageToDocument(SOAPMessage soapMessage) throws Exception {
    DocumentBuilder builder = dbf.newDocumentBuilder();
    Document newDoc = builder.newDocument();

    NodeList nodeList = soapMessage.getSOAPPart().getChildNodes();
    for (int i = 0; i < nodeList.getLength(); i++) {
      if (nodeList.item(i).getNodeType() == Node.ELEMENT_NODE) {
        Node n = newDoc.importNode(nodeList.item(i), true);
        newDoc.appendChild(n);
      }
    }

    return newDoc;
  }

  //replace org.apache.axis.utils.XMLUtils.DocumentToWriter
	public static void DocumentToWriter(Document doc, Writer writer) throws Exception {
    PrintWriter out = null;
    try {
			out = new PrintWriter(writer);
			out.write(DOMtoString(doc));
			out.flush();
		} finally {
			if (out!=null) {
				try {
					out.close();
				} catch (Exception ignore) {};
			}
		}
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected data member(s) -- BEGIN
  //protected data member(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private static Logger m_logger = Logger.getLogger(XmlUtils.class);
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
