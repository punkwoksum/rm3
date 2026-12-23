package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

public class FPSOrderResponse implements Serializable {

	@Serial
	private static final long serialVersionUID = 5529916345800889574L;
	FPSOrder fpsOrder;
	PSDR psdr;
	String paymentId;
	String paymentStatus;
	String paymentToken;
	String fpsQRCode;
	Date fpsMerchantTimeoutDateTime;
	String rawUnsignedFPSOrderResponse;
	String fpsOrderResponseSignature;
	Date fpsOrderResponseSignGenDateTime;
	Date createDateTime;

	public FPSOrder getFPSOrder() {
		return fpsOrder;
	}

	public void setFPSOrder(FPSOrder fpsOrder) {
		this.fpsOrder = fpsOrder;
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

	public String getFPSQRCode() {
		return fpsQRCode;
	}

	public void setFPSQRCode(String fpsQRCode) {
		this.fpsQRCode = fpsQRCode;
	}

	public Date getFPSMerchantTimeoutDateTime() {
		return fpsMerchantTimeoutDateTime;
	}

	public void setFPSMerchantTimeoutDateTime(Date fpsMerchantTimeoutDateTime) {
		this.fpsMerchantTimeoutDateTime = fpsMerchantTimeoutDateTime;
	}

	public String getRawUnsignedFPSOrderResponse() {
		return rawUnsignedFPSOrderResponse;
	}

	public void setRawUnsignedFPSOrderResponse(String rawUnsignedFPSOrderResponse) {
		this.rawUnsignedFPSOrderResponse = rawUnsignedFPSOrderResponse;
	}

	public String getFPSOrderResponseSignature() {
		return fpsOrderResponseSignature;
	}

	public void setFPSOrderResponseSignature(String fpsOrderResponseSignature) {
		this.fpsOrderResponseSignature = fpsOrderResponseSignature;
	}

	public Date getFPSOrderResponseSignGenDateTime() {
		return fpsOrderResponseSignGenDateTime;
	}

	public void setFPSOrderResponseSignGenDateTime(Date fpsOrderResponseSignGenDateTime) {
		this.fpsOrderResponseSignGenDateTime = fpsOrderResponseSignGenDateTime;
	}

	public Date getCreateDateTime() {
		return createDateTime;
	}

	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}
}
