package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;

/**
 * 
 * @author shing
 *
 */
public class CancelResultInfo implements Serializable {

	@Serial
	private static final long serialVersionUID = -5988620165579796764L;

	private String resultCode;

	private String reason;
	
	private PSDRStatusInfo psdrStatusInfo;

	public CancelResultInfo(String resultCode, String reason) {
		this.resultCode = resultCode;
		this.reason = reason;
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

	/**
	 * @return the reason
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * @param reason the reason to set
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}

	public PSDRStatusInfo getPsdrStatusInfo() {
		return psdrStatusInfo;
	}

	public void setPsdrStatusInfo(PSDRStatusInfo psdrStatusInfo) {
		this.psdrStatusInfo = psdrStatusInfo;
	}
	

}
