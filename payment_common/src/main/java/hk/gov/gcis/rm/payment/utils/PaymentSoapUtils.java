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

import hk.gov.gcis.rm.common.logging.Logger;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.ss.common.utils.SoapUtils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import jakarta.xml.soap.Detail;
import jakarta.xml.soap.DetailEntry;
import jakarta.xml.soap.Name;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPFault;
import jakarta.xml.soap.SOAPMessage;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

//import org.apache.axis.message.MessageElement;
//import org.apache.axis.message.SOAPBodyElement;
//import org.apache.axis.message.SOAPEnvelope;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * Utility to perform SOAP message related manipulation.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.12  2014/08/01 10:58:53  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.11  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.10  2007/01/26 02:52:57  stanley
 * <br/>Remove dependences on RM Common
 * <br/>
 * <br/>Revision 1.9  2006/12/21 02:36:53  stanley
 * <br/>backward compatabile with jdk1.4
 * <br/>
 * <br/>Revision 1.8  2006/07/17 09:04:58  alexis
 * <br/>Code revised
 * <br/>
 * <br/>Revision 1.7  2006/06/28 04:09:52  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.6  2006/06/17 04:32:21  stanley
 * <br/>add utils method to convert SOAP message to DOM
 * <br/>
 * <br/>Revision 1.5  2006/06/08 04:09:33  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:53  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:35  alexis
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
public final class PaymentSoapUtils extends SoapUtils {

  /**
   * Long date format
   */
  public static final String DATE_FORMAT = "yyyy/MM/dd HH:mm:ss";

  /**
   * Long Date format parser
   */
  public final DateFormat DATE_FORMAT_PARSER = new SimpleDateFormat(DATE_FORMAT);

  /**
   * SOAP fault namespace
   */
  public static final String FAULT_NS = "http://egis.ogcio.gov.hk/rm/payment/";

  /**
   * SOAP fault namespace prefix
   */
  public static final String FAULT_PREFIX = "Payment";

  /**
   * SOAP fault tag element name
   */
  public static final String FAULT_TAG = "PaymentFault";

  /**
   * SOAP fault detail timestamp
   */
  public static final String FAULT_DETAIL_TIMESTAMP = "timestamp";

  /**
   * SOAP fault detail error code
   */
  public static final String FAULT_DETAIL_ERROR_CODE = "errorcode";

  /**
   * SOAP fault detail error message
   */
  public static final String FAULT_DETAIL_ERROR_MSG = "errormessage";

  /**
   * SOAP fault detail retry indicator
   */
  public static final String FAULT_DETAIL_RETRY_INDICATOR = "canretry";

  /**
   * SOAP fault detail actual cause
   */
  public static final String FAULT_DETAIL_ACTUAL_CAUSE = "actualcause";

  /**
   * Convert throwable exception to SOAP fault.
   * <p>
   *
   * @param soapBody The soap body to add fault details
   * @param ex The throwable exception used to convert into SOAP fault.
   * @throws Exception Occurs when exception cannot convert to soap fault
   */
  public static void makeFault(SOAPBody soapBody, Throwable ex)
    throws Exception {

    if (ex == null) {
      throw new SOAPException("Throwable cannot be NULL");
    }

    if (ex instanceof PaymentException pe) {

      SOAPFault soapFault = soapBody.addFault();

      if (pe.getMessage() != null) {

        soapFault.setFaultString(pe.getMessage());
      }

      Detail detail = soapFault.addDetail();

      DetailEntry detailEntry = null;
      SOAPElement soapElement = null;

      Name faultName = createName(FAULT_TAG, FAULT_PREFIX, FAULT_NS);
      detailEntry = detail.addDetailEntry(faultName);

      soapElement = detailEntry.addChildElement(FAULT_DETAIL_TIMESTAMP, FAULT_PREFIX);

      if (pe.getTimestamp() == null) {
        soapElement.addTextNode(new SimpleDateFormat(DATE_FORMAT).format(new Date()));
      } else {
        soapElement.addTextNode(new SimpleDateFormat(DATE_FORMAT).format(pe.getTimestamp()));
      }

      soapElement = detailEntry.addChildElement(FAULT_DETAIL_ERROR_CODE, FAULT_PREFIX);

      if (pe.getErrorCode() == null) {
        soapElement.addTextNode("");
      } else {
        soapElement.addTextNode(pe.getErrorCode());
      }

      soapElement = detailEntry.addChildElement(FAULT_DETAIL_ERROR_MSG, FAULT_PREFIX);

      if (pe.getMessage() == null) {
        soapElement.addTextNode("");
      } else {
        soapElement.addTextNode(pe.getMessage());
      }

      soapElement = detailEntry.addChildElement(FAULT_DETAIL_RETRY_INDICATOR, FAULT_PREFIX);

      soapElement.addTextNode("" + pe.getCanRetry());

      soapElement = detailEntry.addChildElement(FAULT_DETAIL_ACTUAL_CAUSE, FAULT_PREFIX);

      if (pe.getCause() == null) {
        soapElement.addTextNode("");
      } else {
        soapElement.addTextNode(pe.getCause().toString());
      }

    } else {
      throw new SOAPException(ex.getClass().toString() + " is not type of PaymentException");
    }

  }

  /**
   * Convert SOAP fault back to throwable exception.
   * <p>
   *
   * @param soapFault The soap fault used to convert back to throwable exception
   * @throws Exception Occurs when soap fault cannot convert back to soap fault
   */
  public static Throwable makeThrowable(SOAPFault soapFault)
    throws Exception {

    if (soapFault == null) {
      throw new SOAPException("SOAP Fault cannot be NULL");
    }

    String exceptionTimestampStr = getFaultDetails( (NodeList) soapFault.getElementsByTagNameNS(FAULT_NS, FAULT_DETAIL_TIMESTAMP));

    Date exceptionTimestamp = null;

    if (exceptionTimestampStr != null) {
      exceptionTimestamp = new SimpleDateFormat(DATE_FORMAT).parse(exceptionTimestampStr);
    }

    String errorCode = getFaultDetails( (NodeList) soapFault.getElementsByTagNameNS(FAULT_NS, FAULT_DETAIL_ERROR_CODE));

    String errorMessage = getFaultDetails( (NodeList) soapFault.getElementsByTagNameNS(FAULT_NS, FAULT_DETAIL_ERROR_MSG));

    String canRetry = getFaultDetails( (NodeList) soapFault.getElementsByTagNameNS(FAULT_NS, FAULT_DETAIL_RETRY_INDICATOR));

    String actualCause = getFaultDetails( (NodeList) soapFault.getElementsByTagNameNS(FAULT_NS, FAULT_DETAIL_ACTUAL_CAUSE));

    PaymentException pe = new PaymentException(errorCode, errorMessage, ( ( canRetry != null ) && canRetry.equalsIgnoreCase("true") ),
      new Exception(actualCause), exceptionTimestamp, false);

    return pe;
  }

  /**
   * Extract SOAP body from the SOAP message.
   * <p>
   *
   * @param requestMsg SOAP request message
   * @throws Exception Occurs when soap body cannot be extracted from the message
   */
  public static Document getRequestBodyAsDocument(SOAPMessage requestMsg)
    throws Exception {

    //MessageElement requestBody = (MessageElement) SoapUtils.getFirstBodyElement(requestMsg);
	  SOAPElement requestBody = SoapUtils.getFirstBodyElement(requestMsg);

    //return requestBody.getAsDocument();
	  return requestBody.getOwnerDocument();
  }

  /**
   * Generate SOAP response message.
   * <p>
   *
   * @param responseBody SOAP request body
   * @throws Exception Occurs when soap response message cannot be generated
   */

  public static SOAPMessage generateSOAPResponse(Document responseBody)
    throws Exception {

    SOAPMessage responseMsg = SoapUtils.emptyMessage();

    //SOAPEnvelope env = (SOAPEnvelope) responseMsg.getSOAPPart().getEnvelope();
    SOAPEnvelope env = responseMsg.getSOAPPart().getEnvelope();

    //env.addBodyElement(new SOAPBodyElement(responseBody.getDocumentElement()));
    env.getBody().addDocument(responseBody);

    return responseMsg;
  }

  /**
   * Utility method to convert SOAPMessage to <code>org.w3c.dom.Document</code>.
   * <p>
   *
   * @param message SOAP message
   * @return Converted <code>org.w3c.dom.Document</code> is returned
   * @throws Exception Occurs when conversion fails
   */
  public static Document messageToDocument(SOAPMessage message)
    throws Exception {
    try {
      Source content = message.getSOAPPart().getContent();
      DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
      dbf.setNamespaceAware(true);
      DocumentBuilder builder = dbf.newDocumentBuilder();
      return builder.parse(sourceToInputSource(content));
    } catch (Exception ex) {
      throw new Exception("messageToDocument: cannot convert SOAPMessage into Document", ex);
    }
  }

  /**
   * Utility to get the bytes uri.
   *
   * @param source the resource to get
   * @return Input source is returned
   */
  public static InputSource sourceToInputSource(Source source) {
    if (source instanceof SAXSource xSource) {
      return  xSource.getInputSource();
    } else if (source instanceof DOMSource mSource) {
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      Node node =  mSource.getNode();
      if (node instanceof Document document) {
        node =  document.getDocumentElement();
      }
      Element domElement = (Element) node;
      ElementToStream(domElement, baos);
      InputSource isource = new InputSource(source.getSystemId());
      isource.setByteStream(new ByteArrayInputStream(baos.toByteArray()));
      return isource;
    } else if (source instanceof StreamSource ss) {
      InputSource isource = new InputSource(ss.getSystemId());
      isource.setByteStream(ss.getInputStream());
      isource.setCharacterStream(ss.getReader());
      isource.setPublicId(ss.getPublicId());
      return isource;
    } else {
      return getInputSourceFromURI(source.getSystemId());
    }
  }

  /**
   * Utility to get the bytes uri.
   * Does NOT handle authenticated URLs,
   * use getInputSourceFromURI(uri, username, password)
   *
   * @param uri the resource to get
   * @return Input source is returned
   */
  public static InputSource getInputSourceFromURI(String uri) {
    return new InputSource(uri);
  }

  /**
   * Utility to convert <code>org.w3c.dom.Element</code> to <code>java.io.OutputStream</code>.
   *
   * @param element DOM Element
   * @param out OutputStream to flush
   */
  public static void ElementToStream(Element element, OutputStream out) {
    try {
      DOMSource source = new DOMSource(element);
      StreamResult result = new StreamResult(out);
      TransformerFactory transFactory = TransformerFactory.newInstance();
      Transformer transformer = transFactory.newTransformer();
      transformer.transform(source, result);
    } catch (Exception e) {
      Logger.getLogger(PaymentSoapUtils.class).logDebug(e.toString(), e);
    }
  }

  /**
   * Extract the fault details from the node list.
   * <p>
   *
   * @param detailNodeList Detail node list
   * return Fault details are returned
   */
  private static String getFaultDetails(NodeList detailNodeList) {

    String faultDetails = null;

    if (detailNodeList != null && detailNodeList.getLength() > 0) {

      Node parentNode = (Node) detailNodeList.item(0);
      NodeList childNodeList = parentNode.getChildNodes();

      if (childNodeList != null && childNodeList.getLength() > 0) {
        Node childNode = (Node) childNodeList.item(0);

        if (childNode.getNodeType() == Node.TEXT_NODE) {

          faultDetails = childNode.getNodeValue();

        }
      }
    }

    return faultDetails;
  }

}
