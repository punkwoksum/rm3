package hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter;

import hk.gov.gcis.rm.payment.utils.PaymentAmountFormatter;
import jakarta.xml.bind.annotation.adapters.XmlAdapter;

/**
 * Instantiates a new Cent to dollar adapter.
 */
public class CentToDollarAdapter extends XmlAdapter<String, Number> {
    
    @Override
    public Number unmarshal(String input) {
        return Long.valueOf(input);
    }

    @Override
    public String marshal(Number input) {
        return PaymentAmountFormatter.displayCentsInDollars(input.longValue());
    }
}