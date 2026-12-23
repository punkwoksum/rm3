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

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;

import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.w3c.dom.Document;

/**
 * Utility to perform XSLT transformation.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2006/10/24 03:15:40  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/09/11 02:32:57  gary
 * <br/>Add batch report
 * <br/>
 * <br/>Revision 1.2  2006/07/21 03:19:44  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.1  2006/07/18 10:14:25  stanley
 * <br/>migrate from reconciliation/payment/common, objective is to share with transaction reconciliation
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * @deprecated This class has been refactored into Common module: hk.gov.gcis.rm.common.utils.xml.XsltTransformer
 * <br>
 * <br>
 */
public class XsltTransformer {
	
	private XsltTransformer() {
		
	}
	
	/**
	 * Perform XSLT transformation. 
	 * 
	 * @param outStream Output stream after transformation
	 * @param xmlDocument XML document 
	 * @param xslFilePath XSL style-sheet location path 
	 * @throws TransformerException Occurs when fails to perform XSLT transformation
	 * @throws FileNotFoundException Occurs when fail to find XML or XSL style-sheet.
	 */
	public static void transform(
			OutputStream outStream, 
			Document xmlDocument,
			String xslFilePath) throws TransformerException, FileNotFoundException {
		
		TransformerFactory tFactory = TransformerFactory.newInstance();
		Source xmlSource = new DOMSource(xmlDocument);
		Source xslSource = new StreamSource(new FileInputStream(xslFilePath));
		Transformer t = tFactory.newTransformer(xslSource);
		t.transform(xmlSource, new StreamResult(outStream));
	}
}
