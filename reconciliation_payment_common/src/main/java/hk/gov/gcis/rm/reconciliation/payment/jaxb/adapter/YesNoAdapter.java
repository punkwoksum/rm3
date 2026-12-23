package hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter;


import jakarta.xml.bind.annotation.adapters.XmlAdapter;

/**
 * The type Empty string adapter.
 */
public class YesNoAdapter extends XmlAdapter<String, Boolean> {

    /**
     * The constant CONSTANT_YES.
     */
    private static final String CONSTANT_YES = "Yes";
    
    /**
     * The constant CONSTANT_NO.
     */
    private static final String CONSTANT_NO = "No";

    @Override
    public Boolean unmarshal(String input) {
        return Boolean.parseBoolean(input);
    }
    
    @Override
    public String marshal(Boolean input) {
        return Boolean.TRUE.equals(input) ? CONSTANT_YES : CONSTANT_NO;
    }
}
