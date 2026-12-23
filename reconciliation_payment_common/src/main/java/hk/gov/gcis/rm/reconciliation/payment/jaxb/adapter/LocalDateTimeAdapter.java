package hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class LocalDateTimeAdapter extends XmlAdapter<String, Temporal> {

    private static final String ISO8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
    private static final String LONG_DATE_TIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
    private static final String SHORT_DATE_FORMAT = "dd/MM/yyyy";

    private final DateTimeFormatter formatter;

    public LocalDateTimeAdapter(DateTimeFormatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public Temporal unmarshal(String date) {
        return Instant.from(formatter.parse(date));
    }
    
    @Override
    public String marshal(Temporal date) {
        return formatter.format(date);
    }

    public static final class ISO8601 extends LocalDateTimeAdapter {

        public ISO8601() {
            super(DateTimeFormatter.ISO_INSTANT);
        }
    }

    public static final class LongDateTimeFormat extends LocalDateTimeAdapter {

        public LongDateTimeFormat() {
            super(DateTimeFormatter.ofPattern(LONG_DATE_TIME_FORMAT));
        }
    }

    public static final class ShortDateFormat extends LocalDateTimeAdapter {

        public ShortDateFormat() {
            super(DateTimeFormatter.ofPattern(SHORT_DATE_FORMAT));
        }
    }
}
