package hk.gov.gcis.rm.payment.datastructure.payselect;

import java.io.Serial;
import java.io.Serializable;

import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.ISubType;

public class Message implements Serializable, Cloneable {

	@Serial
	private static final long serialVersionUID = -281088614621144945L;

	public enum Type {
		ERROR, WARN, INFO
	}

	Type messageType;
	String messageContent;
	Condition condition;
	long order;

	public Type getMessageType() {
		return messageType;
	}

	public void setMessageType(Type messageType) {
		this.messageType = messageType;
	}

	public String getMessageContent() {
		return messageContent;
	}

	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}

	public Condition getCondition() {
		return condition;
	}

	public void setCondition(Condition condition) {
		this.condition = condition;
	}

	public long getOrder() {
		return order;
	}

	public void setOrder(long order) {
		this.order = order;
	}

	public boolean isMatchCondition(String fiCode, String paymentMethodCode, IChannelType channelType,
			ISubType subType) {
		boolean returnValue = false;
		if (this.condition == null) {
			returnValue = true;
		} else {
			if (this.condition.isMatch(fiCode, paymentMethodCode, channelType, subType)) {
				returnValue = true;
			}
		}
		return returnValue;
	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		Message returnValue = new Message();
		if (this.condition != null) {
			returnValue.condition = (Condition) this.condition.clone();
		}
		returnValue.messageContent = this.messageContent;
		returnValue.messageType = this.messageType;
		returnValue.order = this.order;
		return returnValue;
	}

	public static class Builder {
		Message message = new Message();
 
		public Builder setOrder(int order) {
			message.setOrder(order);
			return this;
		}

		public Builder setMessageType(Type messageType) {
			message.setMessageType(messageType);
			return this;
		}

		public Builder setMessageContent(String messageContent) {
			message.setMessageContent(messageContent);
			return this;
		}

		public Builder setCondition(Condition condition) {
			message.setCondition(condition);
			return this;
		}

		public Message build() {
			return message;
		}

	}
}
