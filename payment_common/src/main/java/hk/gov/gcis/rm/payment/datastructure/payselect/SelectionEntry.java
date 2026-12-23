package hk.gov.gcis.rm.payment.datastructure.payselect;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.ISubType;

public class SelectionEntry implements Serializable, Cloneable {

	@Serial
	private static final long serialVersionUID = -5605448778382904666L;

	String fiCode;
	String paymentMethodCode;
	ISubType subType;
	IChannelType channelType;
	String supportedCardList;
	String activeInd;
	Date downEndDt;
	Date statusUpdateDateTime;
	String payOption;

	public String getFiCode() {
		return fiCode;
	}

	public void setFiCode(String fiCode) {
		this.fiCode = fiCode;
	}

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public String getActiveInd() {
		return activeInd;
	}

	public void setActiveInd(String activeInd) {
		this.activeInd = activeInd;
	}

	public Date getDownEndDt() {
		return downEndDt;
	}

	public void setDownEndDt(Date downEndDt) {
		this.downEndDt = downEndDt;
	}

	public Date getStatusUpdateDateTime() {
		return statusUpdateDateTime;
	}

	public void setStatusUpdateDateTime(Date statusUpdateDateTime) {
		this.statusUpdateDateTime = statusUpdateDateTime;
	}

	public ISubType getSubType() {
		return subType;
	}

	public void setSubType(ISubType subType) {
		this.subType = subType;
	}

	public IChannelType getChannelType() {
		return channelType;
	}

	public void setChannelType(IChannelType channelType) {
		this.channelType = channelType;
	}

	public String getPayOption() {
		return payOption;
	}

	public void setPayOption(String payOption) {
		this.payOption = payOption;
	}

	public String getSupportedCardList() {
		return supportedCardList;
	}

	public void setSupportedCardList(String supportCardList) {
		this.supportedCardList = supportCardList;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public static class Builder {

		SelectionEntry entry = new SelectionEntry();

		public Builder setFiCode(String fiCode) {
			entry.setFiCode(fiCode);
			return this;
		}

		public Builder setPaymentMethodCode(String paymentMethodCode) {
			entry.setPaymentMethodCode(paymentMethodCode);
			return this;
		}

		public Builder setSubType(ISubType subType) {
			entry.setSubType(subType);
			return this;
		}

		public Builder setChannelType(IChannelType channelType) {
			entry.setChannelType(channelType);
			return this;
		}

		public Builder setSupportedCardList(String supportedCardList) {
			entry.setSupportedCardList(supportedCardList);
			return this;
		}

		public Builder setActiveInd(String activeInd) {
			entry.setActiveInd(activeInd);
			return this;
		}

		public Builder setDownEndDt(Date downEndDt) {
			entry.setDownEndDt(downEndDt);
			return this;
		}

		public Builder setStatusUpdateDateTime(Date statusUpdateDateTime) {
			entry.setStatusUpdateDateTime(statusUpdateDateTime);
			return this;
		}

		public Builder setPayOption(String payOption) {
			entry.setPayOption(payOption);
			return this;
		}

		public SelectionEntry build() {
			return entry;
		}

	}
}
