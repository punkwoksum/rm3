package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.cdi.bean;

import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@ApplicationScoped
@Named("gcis_rm_payment_reconciliation_dept_common")
public class Common extends EnvPropertiesBase {

	public String getPaymentAmountFormatterDisplayFormat(double amount) {
		return PaymentAmountFormatter.getDisplayFormat(amount);
	}
	
	public String getPaymentAmountFormatterDisplayFormat(int amount) {
		return PaymentAmountFormatter.getDisplayFormat(amount);
	}
	
	public String getPaymentAmountFormatterDisplayFormat(String amount) {
		return PaymentAmountFormatter.getDisplayFormat(amount);
	}
	
	public String getPaymentAmountFormatterEditFormat(String amount) {
		return String.valueOf(PaymentAmountFormatter.getOriginalPaymentAmount(Integer.parseInt(amount)));
	}
}
