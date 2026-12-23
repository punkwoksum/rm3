package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

public class LDWOrderResponse implements Serializable {

	@Serial
	private static final long serialVersionUID = 5529916345800889574L;
	LDWOrder ldwOrder;
	PSDR psdr;
	String paymentId;
	String paymentStatus;
	String paymentToken;
	String ldwPaymentData;
	Date ldwMerchantTimeoutDateTime;
	String rawUnsignedLDWOrderResponse;
	String ldwOrderResponseSignature;
	Date ldwOrderResponseSignGenDateTime;
	Date createDateTime;

	public LDWOrder getLDWOrder() {
		return ldwOrder;
	}

	public void setLDWOrder(LDWOrder ldwOrder) {
		this.ldwOrder = ldwOrder;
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

	public String getPaymentToken() {
		return paymentToken;
	}

	public void setPaymentToken(String paymentToken) {
		this.paymentToken = paymentToken;
	}

	public String getLDWPaymentData() {
		return ldwPaymentData;
	}

	public void setLDWPaymentData(String ldwPaymentData) {
		this.ldwPaymentData = ldwPaymentData;
	}

	public Date getLDWMerchantTimeoutDateTime() {
		return ldwMerchantTimeoutDateTime;
	}

	public void setLDWMerchantTimeoutDateTime(Date ldwMerchantTimeoutDateTime) {
		this.ldwMerchantTimeoutDateTime = ldwMerchantTimeoutDateTime;
	}

	public String getRawUnsignedLDWOrderResponse() {
		return rawUnsignedLDWOrderResponse;
	}

	public void setRawUnsignedLDWOrderResponse(String rawUnsignedLDWOrderResponse) {
		this.rawUnsignedLDWOrderResponse = rawUnsignedLDWOrderResponse;
	}

	public String getLDWOrderResponseSignature() {
		return ldwOrderResponseSignature;
	}

	public void setLDWOrderResponseSignature(String ldwOrderResponseSignature) {
		this.ldwOrderResponseSignature = ldwOrderResponseSignature;
	}

	public Date getLDWOrderResponseSignGenDateTime() {
		return ldwOrderResponseSignGenDateTime;
	}

	public void setLDWOrderResponseSignGenDateTime(Date ldwOrderResponseSignGenDateTime) {
		this.ldwOrderResponseSignGenDateTime = ldwOrderResponseSignGenDateTime;
	}

	public Date getCreateDateTime() {
		return createDateTime;
	}

	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}
}
