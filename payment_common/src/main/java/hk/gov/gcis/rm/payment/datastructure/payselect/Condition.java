package hk.gov.gcis.rm.payment.datastructure.payselect;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import hk.gov.gcis.rm.payment.types.IChannelType;
import hk.gov.gcis.rm.payment.types.ISubType;

public class Condition implements Serializable, Cloneable {

	@Serial
	private static final long serialVersionUID = -8549792226747312710L;

	public enum Type {
		AND, OR
	}

 

	Map<Field, String> rule;
	Type type = Type.AND;

	public Condition() {
		this.rule = new HashMap<Field, String>();
		this.type = Type.AND;
	}

	public Condition(Type type) {
		this.rule = new HashMap<Field, String>();
		if (type != null) {
			this.type = type;
		} else {
			this.type = Type.AND;
		}
	}

	public void addCondition(Field field, String rule) {
		this.rule.put(field, rule);
	}

	public boolean isMatch(String fiCode, String paymentMethodCode, IChannelType channelType, ISubType subType) {
		boolean returnValue = false;
		boolean isFiCodeMatch = isFieldMatch(Field.FI_CODE, fiCode);
		boolean isPaymentMethodCodeMatrch = isFieldMatch(Field.PAYMENT_METHOD_CODE, paymentMethodCode);
		boolean isChannelTypeMatch = false;
		if(channelType==null){
			isChannelTypeMatch=isFieldMatch(Field.CHANNEL_TYPE, null);
		}else{
			isChannelTypeMatch=isFieldMatch(Field.CHANNEL_TYPE, channelType.toString());
		}
		boolean isSubTypeMatch = false;
		if(subType==null){
			isSubTypeMatch = isFieldMatch(Field.SUB_TYPE, null);
		}else{
			isSubTypeMatch = isFieldMatch(Field.SUB_TYPE, subType.toString());
			
		}

		if (this.type == Type.AND) {
			returnValue = isFiCodeMatch && isPaymentMethodCodeMatrch && isChannelTypeMatch && isSubTypeMatch;
		} else {
			returnValue = isFiCodeMatch || isPaymentMethodCodeMatrch || isChannelTypeMatch || isSubTypeMatch;
		}
		return returnValue;
	}

	private String getRuleValue(Field field) {
		return this.rule.get(field);
	}

	private boolean isFieldMatch(Field field, String value) {
		boolean returnValue = false;
		String t = getRuleValue(field);
		if (t == null) {
			returnValue = true;
		} else if (t != null && t.equalsIgnoreCase(value)) {
			returnValue = true;
		}
		return returnValue;
	}

	public String toString() {
		String returnValue = "";
		if (this.rule != null) {
			for (Field field : this.rule.keySet()) {
				if (returnValue.trim().length() == 0) {
					returnValue = field + "== '" + this.rule.get(field) + "'";
				} else {
					returnValue = returnValue + " " + type + " " + field + "== '" + this.rule.get(field) + "'";
				}
			}
		}
		return returnValue;
	}
	@Override
	public Object clone() throws CloneNotSupportedException {
		Condition returnValue = new Condition();
		returnValue.type = this.type;
		if (this.rule != null) {
			returnValue.rule = new HashMap<Field, String>();
			for(Field key:this.rule.keySet()){
				returnValue.rule.put(key, this.rule.get(key));
			}
		}

		return returnValue;
	}
}
