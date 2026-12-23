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

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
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
 * Operation mode: Batch/Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2  2006/11/06 10:53:39  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/09/08 04:59:04  gary
 * <br/>Refactored from reconciliation common.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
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
	public static void transform(OutputStream outStream, Document xmlDocument, String xslFilePath)
			throws TransformerException, FileNotFoundException {

		TransformerFactory tFactory = TransformerFactory.newInstance();
		Source xmlSource = new DOMSource(xmlDocument);

		FileInputStream fis = new FileInputStream(xslFilePath);
		try {
			Source xslSource = new StreamSource(fis);
			Transformer t = tFactory.newTransformer(xslSource);
			t.transform(xmlSource, new StreamResult(outStream));
		} finally {
			if (fis != null) {
				try {
					fis.close();
				} catch (IOException ignore) {
				}
			}
		}
	}
}
