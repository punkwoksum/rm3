package hk.gov.gcis.rm.payment.rest;

import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.xml.bind.JAXBContext;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.common.utils.encoder.BASE64Coder;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.common.PaymentFaultResponse;
import hk.gov.gcis.ss.common.utils.RestfulUtils;

/**
 * Utility to perform REST message related manipulation.
 */
public class RestUtils extends RestfulUtils {

	/**
	 * Convert JAXB object to Document.
	 * <p>
	 * 
	 * @param jaxbObject Jaxb Object
	 * @throws Exception Occurs when soap body cannot be extracted from the message
	 */
	public static Document jaxbToDocument(Object jaxbObject) throws Exception {

		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		Document doc = dbf.newDocumentBuilder().newDocument();

		JAXBContext context = JAXBContext.newInstance(jaxbObject.getClass());
		context.createMarshaller().marshal(jaxbObject, doc);

		return doc;
	}

	/**
	 * Convert Document to JAXB object.
	 * <p>
	 * 
	 * @param jaxbClass Jaxb message
	 * @throws Exception Occurs when soap body cannot be extracted from the message
	 */
	public static Object documentToJAXB(Document doc, Class<? extends Object> jaxbClass) throws Exception {

		JAXBContext context = JAXBContext.newInstance(jaxbClass);
		return context.createUnmarshaller().unmarshal(doc);
	}

	public static Response buildFaultResponse(Throwable ex, String acceptHeader) {
		if (ex == null) {
			throw new InternalServerErrorException("Throwable cannot be NULL");
		}

		if (!(ex instanceof PaymentException)) {
			throw new InternalServerErrorException(ex.getClass() + " is not of type PaymentException");

		}
		PaymentException pe = (PaymentException) ex;
		PaymentFaultResponse paymentFaultResponse = new PaymentFaultResponse();

		paymentFaultResponse.setErrorCode(StringUtils.nullToEmpty(pe.getErrorCode()));
		paymentFaultResponse.setErrorMessage(StringUtils.nullToEmpty(pe.getMessage()));
		paymentFaultResponse.setCanRetry(String.valueOf(pe.getCanRetry()));
		paymentFaultResponse.setActualCause(pe.getCause() != null ? pe.getCause().toString() : "");
		paymentFaultResponse
				.setTimestamp(DatetimeUtils.formatDate(pe.getTimestamp(), DatetimeUtils.RM_DATE_FORMAT_WITH_SECOND));

		return buildResponse(paymentFaultResponse, acceptHeader, Status.INTERNAL_SERVER_ERROR);
	}

	public static X509Certificate getX509Certificate(String b64_cert) throws CertificateException {
		CertificateFactory cf = CertificateFactory.getInstance("X509");
		byte[] cert = BASE64Coder.decode(b64_cert.getBytes());
		return (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(cert));
	}
}