/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.client;

//import Java standard package(s) -- BEGIN
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;
//import Java standard package(s) -- END

//import third-party package(s) -- END
import hk.gov.gcis.rm.payment.datastructure.payselect.Condition;
import hk.gov.gcis.rm.payment.datastructure.payselect.Field;
import hk.gov.gcis.rm.payment.datastructure.payselect.Message;
import hk.gov.gcis.rm.payment.utils.PaymentLogger;
import hk.gov.gcis.rm.common.utils.PropertiesUtils;

//import module package(s) -- END

/**
 * Internal helper class.<br>
 */

class Helper {

	/**
	 * PamentLogger object
	 */
	protected final static PaymentLogger logger = PaymentLogger.getLogger(Helper.class);
	/**
	 * Signature property timestamp prefix.
	 */
	protected final static String SIGNATURE_PROPERTY_TIMESTAMP_PREFIX = "timestamp_";

	private final static String LOCALE_SEPARTOR = "_";
	private final static String RULE_SEPARTOR = "-";
	
	/**
	 * Retrieve the original payment amount.
	 * <p>
	 *
	 * @param amount Multiplied payment amount in integer (note that the amount is multiplied by 100)
	 * @return Original payment amount is returned
	 */
	protected static double getOriginalPaymentAmount(int amount) {
		BigDecimal bd1 = new BigDecimal(String.valueOf(amount));
		bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
		BigDecimal bd2 = new BigDecimal("100");
		bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
		bd1 = bd1.divide(bd2, 2, RoundingMode.HALF_UP);

		return bd1.doubleValue();
	}

	/**
	 * Retrieve the multiplied payment amount.
	 * <p>
	 *
	 * @param amount Original payment amount in double
	 * @return Multiplied (x100) payment amount is returned
	 */
	//need to return long for castor1.3.3
	protected static long getMultipliedPaymentAmount(double amount) {
		BigDecimal bd1 = new BigDecimal(amount);
		bd1 = bd1.setScale(2, RoundingMode.HALF_UP);
		BigDecimal bd2 = new BigDecimal("100");
		bd2 = bd2.setScale(0, RoundingMode.HALF_UP);
		bd1 = bd1.multiply(bd2);

		return bd1.longValue();
	}

	/**
	 *  Get value from query string
	 *
	 *  @param queryString query string
	 *  @param searchString target query string element name
	 *  @return string element value
	 */
	protected static String getQueryStringValue(String queryString, String searchString) {
		// separate by "&" first
		StringTokenizer queryStrToken = new StringTokenizer(queryString, "&");
		String tokenString = "";
		StringTokenizer tokenizer;
		String element = "";

		while (queryStrToken.hasMoreTokens()) {
			tokenString = queryStrToken.nextToken();
			if (tokenString.indexOf(searchString) > -1) {
				// separate by "="
				tokenizer = new StringTokenizer(tokenString, "=");
				element = tokenizer.hasMoreTokens() ? tokenizer.nextToken() : "";
				return tokenizer.hasMoreTokens() ? tokenizer.nextToken() : "";
			}
		}
		return "";
	}

	/**
	 *  Combine and override proximity properties
	 *
	 *  @param proximityConfigFile Proximity config file path
	 *  @param runtimeProperties  Runtime properties
	 *  @return proximity properties
	 */
  protected static Properties combineProximityProperties(String proximityConfigFile, Properties runtimeProperties) throws Exception {
		Properties proximityProperties = new Properties();

		//load proximity properties
		proximityProperties = PropertiesUtils.loadPropertiesFile(proximityConfigFile);
		//override proximity properties (if any)
		if (runtimeProperties != null) {
			proximityProperties = PropertiesUtils.combineProperties(proximityProperties, runtimeProperties);
		}
		return proximityProperties;
	}

	//	EN
	//	ZH_TW
	//	ZH_CN
	//PAYMSG-[order]-[ msg type ]-[ condition type]-[ fi code ]-[ payment method code ]-[ card type] -[channel type]_[locale]_[locale country]
	protected static Message[] getLocalMsg(String localeString, Properties paymentMethodMsgProperties) {

		if (localeString == null) {
			localeString = "EN";
		} else if (localeString.equalsIgnoreCase("ZH_TW")) {
			localeString = localeString.toUpperCase();
		} else if (localeString.equalsIgnoreCase("ZH_HK")) {
			localeString = "ZH_TW";
		} else if (localeString.equalsIgnoreCase("ZH")) {
			localeString = "ZH_TW";
		} else if (localeString.equalsIgnoreCase("ZH_CN")) {
			localeString = localeString.toUpperCase();
		} else {
			localeString = "EN";
		}

		List<Message> returnValue = new ArrayList<Message>();
		if (paymentMethodMsgProperties != null) {
			Enumeration<?> keyEnum = paymentMethodMsgProperties.keys();
			while (keyEnum.hasMoreElements()) {
				String key = ((String) keyEnum.nextElement()).trim().toUpperCase();
				if (key.endsWith(localeString)) {
					Message message = new Message();
					message.setMessageContent(paymentMethodMsgProperties.getProperty(key));
					Condition condition = new Condition();
					StringTokenizer st = new StringTokenizer(key, LOCALE_SEPARTOR);
					String firstSeg = st.nextToken();
					String rules[] = firstSeg.split(RULE_SEPARTOR);

					int i = 0;
					for (String rule : rules) {
						String value = rule.toUpperCase();
						switch (i) {
						case 0:
							//order
							try {
								Long orderValue = Long.parseLong(value);
								message.setOrder(orderValue);
							} catch (Exception e) {
								message.setOrder(99);
							}
							break;
						case 1:
							for (Message.Type type : Message.Type.values()) {
								if (type.toString().equalsIgnoreCase(value)) {
									// msgType = type;
									message.setMessageType(type);
									break;
								}
							}
							break;
						case 2:
							for (Condition.Type type : Condition.Type.values()) {
								if (type.toString().equalsIgnoreCase(value)) {
									condition = new Condition(type);
									break;
								}
							}
							break;
						case 3:
							if (value != null && value.trim().length() > 0) {
								condition.addCondition(Field.FI_CODE, value);
							}
							break;
						case 4:
							if (value != null && value.trim().length() > 0) {
								condition.addCondition(Field.PAYMENT_METHOD_CODE, value);
							}
							break;
						case 5:
							if (value != null && value.trim().length() > 0) {
								condition.addCondition(Field.CHANNEL_TYPE, value);
							}
							break;
						case 6:
							if (value != null && value.trim().length() > 0) {
								condition.addCondition(Field.SUB_TYPE, value);
							}
							break;
						default:
							break;
						}
						i++;
					}
					message.setCondition(condition);

					returnValue.add(message);
				}
			}
		}

		return returnValue.toArray(new Message[0]);
	}
}
