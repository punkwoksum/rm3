package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.rest.provider;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import hk.gov.gcis.rm.payment.constant.RestfulBatchJobConstant;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import hk.gov.gcis.rm.payment.rest.RestUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.PaymentReconciliatorBatchJobDelegate;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.BatchFIImportRequest;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/reconciliation")
@RolesAllowed("pradmin")
@RunAs("keyservice_readonly")
public class ReconDeptBackgroundJobFIProvider extends PaymentRestBase {
    
    private final String ENTERING_CLASS_MSG = getClass().getSimpleName() + " -- BEGIN";
    private final String EXITING_CLASS_MSG = getClass().getSimpleName() + " -- END";

    @POST
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })
    public Response importFI(@Valid
                                 BatchFIImportRequest fiImportReq) throws Exception {
        try {
            logInfo(ENTERING_CLASS_MSG);

            PaymentReconciliatorBatchJobDelegate delegate = new PaymentReconciliatorBatchJobDelegate();

            logInfo("Start importing FI records");
            delegate.importFIReconFile(fiImportReq.getPaymentMethodCode(), fiImportReq.getFiCode());
            logInfo("Import FI records successfully ");

            logInfo("Start perform payment reconciliation");
            delegate.performPaymentReconciliation(fiImportReq.getPaymentMethodCode(), fiImportReq.getFiCode());
            logInfo("Perform payment reconciliation successfully ");
            
        } catch (Exception ex) {
            logError("Exception caught at ReconDeptFIBackgroundJobProvider.importFI()", ex);
            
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
