package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;

public class PaymentNotiResultInfo implements Serializable {

	@Serial
	private static final long serialVersionUID = -2109068021954845603L;

	private String resultCode;

	public PaymentNotiResultInfo(String resultCode) {
		this.resultCode = resultCode;
	}

	/**
	 * @return the resultCode
	 */
	public String getResultCode() {
		return resultCode;
	}

	/**
	 * @param resultCode the resultCode to set
	 */
	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}

}
