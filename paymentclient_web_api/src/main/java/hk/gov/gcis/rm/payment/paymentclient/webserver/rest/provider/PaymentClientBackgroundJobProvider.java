package hk.gov.gcis.rm.payment.paymentclient.webserver.rest.provider;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import hk.gov.gcis.rm.payment.constant.RestfulBatchJobConstant;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.BackgroundRecoveryDelegate;
import hk.gov.gcis.rm.payment.paymentclient.webserver.delegate.PaymentConfigEnquiryDelegate;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import hk.gov.gcis.rm.payment.rest.RestUtils;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/batch")
@RunAs("keyservice_readonly")
@RolesAllowed({ "pradmin" })
public class PaymentClientBackgroundJobProvider extends PaymentRestBase {

    private final String ENTERING_CLASS_MSG = getClass().getSimpleName() + " -- BEGIN";
    private final String EXITING_CLASS_MSG = getClass().getSimpleName() + " -- END";
    
    private static final String RUNTIME_EXP_MSG_PREFIX = "Exception caught at PaymentClientBackgroundJobProvider.backgroundRecoveryJob()";
    
    @GET
    @Path("/recovery")
    @Produces({ MediaType.APPLICATION_JSON })
    public Response backgroundRecoveryJob() throws Exception {
        try {
            logInfo(ENTERING_CLASS_MSG);
            new BackgroundRecoveryDelegate().enquirePaymentStatusFromPaymentServer();
            
        } catch (Exception ex) {
            logError(RUNTIME_EXP_MSG_PREFIX, ex);
            return prepareExceptionReponse(ex);

        } finally {
            logInfo(EXITING_CLASS_MSG);
        }

        return RestUtils.buildOkResponse(RestfulBatchJobResponse.ok(RestfulBatchJobConstant.SUCCESS), MediaType.APPLICATION_JSON);
    }

    @GET
    @Path("/configenquiry")
    @Produces({ MediaType.APPLICATION_JSON })
    public Response paymentConfigEnquiryJob() throws Exception {
        try {
            logInfo(ENTERING_CLASS_MSG);
            new PaymentConfigEnquiryDelegate().enquirePaymentMethodAvailStatus();

        } catch (Exception ex) {
            logError(RUNTIME_EXP_MSG_PREFIX, ex);
            return prepareExceptionReponse(ex);

        } finally {
            logInfo(EXITING_CLASS_MSG);
        }
        
        return RestUtils.buildOkResponse(RestfulBatchJobResponse.ok(RestfulBatchJobConstant.SUCCESS), MediaType.APPLICATION_JSON);
    }

    private static Response prepareExceptionReponse(Exception ex) {
        if (ex instanceof PaymentException) {
            return RestUtils.buildFaultResponse(ex, MediaType.APPLICATION_JSON);

        } else {
            final List<List<String>> exceptionDetails = Stream.of(ex)
                                                              .map(exp -> Stream.concat(Stream.of(exp.getMessage()),
                                                                                        Arrays.stream(exp.getStackTrace())
                                                                                              .map(StackTraceElement::toString))
                                                                                .collect(Collectors.toList()))
                                                              .toList();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity(RestfulBatchJobResponse.failed(exceptionDetails))
                           .type(MediaType.APPLICATION_JSON)
                           .build();
        }
    }
}
