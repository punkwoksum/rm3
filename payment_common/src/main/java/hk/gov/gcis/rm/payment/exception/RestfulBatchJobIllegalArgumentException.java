package hk.gov.gcis.rm.payment.exception;

public class RestfulBatchJobIllegalArgumentException extends Exception {

    public RestfulBatchJobIllegalArgumentException() {
        this(null);
    }

    public RestfulBatchJobIllegalArgumentException(String message) {
        this(message, null);
    }

    public RestfulBatchJobIllegalArgumentException(String message, Throwable cause) {
        super(message, cause);
    }
}
