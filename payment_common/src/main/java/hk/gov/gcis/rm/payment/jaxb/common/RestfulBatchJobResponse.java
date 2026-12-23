package hk.gov.gcis.rm.payment.jaxb.common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import hk.gov.gcis.rm.common.utils.DatetimeUtils;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "success",
        "data",
        "timestamp"
})
@XmlRootElement(name = "RestfulBatchJobResponse")
public class RestfulBatchJobResponse<T> {

    /**
     * The Success.
     */
    private boolean success;
    
    /**
     * The Data.
     */
    private T data;
    
    /**
     * The Error Timestamp.
     */
    private String timestamp;

    public RestfulBatchJobResponse() {}

    protected RestfulBatchJobResponse(boolean success, T data) {
        this.success = success;
        this.data = data;
        this.timestamp = DateTimeFormatter.ofPattern(DatetimeUtils.CLIENT_DATE_FORMAT_WITH_SECOND).format(LocalDateTime.now());
    }

    public static <T> RestfulBatchJobResponse<T> ok(T data) {
        return new RestfulBatchJobResponse<>(true, data);
    }

    public static <T> RestfulBatchJobResponse<T> failed(T data) {
        return new RestfulBatchJobResponse<>(false, data);
    }

    public T getData() {
        return data;
    }

    public boolean isSuccess() {
        return success;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
}
