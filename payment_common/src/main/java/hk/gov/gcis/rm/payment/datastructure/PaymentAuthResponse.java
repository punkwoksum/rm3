package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;

public class PaymentAuthResponse implements Serializable {

	@Serial
	private static final long serialVersionUID = 5529916345800889574L;
	PSDO psdo;
	PSDR psdr;
	String paymentId;
	String paymentStatus;
	String responseXml;

	public PSDO getPsdo() {
		return psdo;
	}

	public void setPsdo(PSDO psdo) {
		this.psdo = psdo;
	}

	public PSDR getPsdr() {
		return psdr;
	}

	public void setPsdr(PSDR psdr) {
		this.psdr = psdr;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getResponseXml() {
		return responseXml;
	}

	public void setResponseXml(String responseXml) {
		this.responseXml = responseXml;
	}

}
