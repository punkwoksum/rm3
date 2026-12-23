package hk.gov.gcis.rm.reconciliation.payment.webserver.rest.provider;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import hk.gov.gcis.rm.payment.constant.RestfulBatchJobConstant;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import hk.gov.gcis.rm.payment.rest.RestUtils;
import hk.gov.gcis.rm.reconciliation.payment.portal.webserver.delegate.PSDRExporterDelegate;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/psdrexport")
@RunAs("keyservice_readonly")
@RolesAllowed({ "pradmin" })
public class ReconPortalBackgroundJobProvider extends PaymentRestBase {
    
    private final String ENTERING_CLASS_MSG = getClass().getSimpleName() + " -- BEGIN";
    private final String EXITING_CLASS_MSG = getClass().getSimpleName() + " -- END";

    @GET
    @Produces({ MediaType.APPLICATION_JSON })
    public Response exportPSDR() throws Exception {
        try {
            logInfo(ENTERING_CLASS_MSG);

            logInfo("Start exporting PSDR records");
            new PSDRExporterDelegate().exportPSDR();
            logInfo("Export PSDR records successfully");
            
            logInfo("Start sending PSDR records");
            new PSDRExporterDelegate().sendPSDR();
            logInfo("Send PSDR records successfully");
            
        } catch (Exception ex) {
            logError("Exception caught at ReconPortalBackgroundJobProvider.exportPSDR()", ex);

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

        } finally {
            logInfo(EXITING_CLASS_MSG);
        }

        return RestUtils.buildOkResponse(RestfulBatchJobResponse.ok(RestfulBatchJobConstant.SUCCESS), MediaType.APPLICATION_JSON);
    }
}
