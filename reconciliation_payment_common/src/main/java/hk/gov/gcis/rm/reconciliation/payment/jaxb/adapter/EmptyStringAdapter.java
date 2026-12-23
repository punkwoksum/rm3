package hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter;

import java.util.Objects;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

/**
 * The type Empty string adapter.
 */
public class EmptyStringAdapter extends XmlAdapter<String, String> {
    
    @Override
    public String unmarshal(String input) {
        return Objects.toString(input, "");
    }

    @Override
    public String marshal(String input) {
        return Objects.toString(input, "");
    }
}
