package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.rest.provider;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.exception.RestfulBatchJobIllegalArgumentException;
import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import hk.gov.gcis.rm.payment.rest.RestUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.BatchReportGenerationRequest;
import hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.jaxb.BatchReportResult;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.RunAs;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_01;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_02;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_03;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_04;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_05;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_06;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_07;
import static hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.delegate.RestfulReportGenerateDelegate.RPT_ID_08;

@Path("/report/gen")
@RolesAllowed("pradmin")
@RunAs("keyservice_readonly")
public class ReconDeptBackgroundJobReportProvider extends PaymentRestBase {
    
    private final String START_INVOKING_CLASS_MSG = getClass().getSimpleName() + " -- BEGIN";
    private final String END_INVOKING_CLASS_MSG = getClass().getSimpleName() + " -- END";

    static final List<String> VALID_REPORT_ID_LIST = Arrays.asList(RPT_ID_01, RPT_ID_02, RPT_ID_03, RPT_ID_04,
                                                                   RPT_ID_05, RPT_ID_06, RPT_ID_07, RPT_ID_08);

    @Inject
    private RestfulReportGenerateDelegate reportGeneratorDelegate;
    
    @POST
    @Path("/{reportId}")
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })
    public Response generate(@PathParam("reportId")
                                 String reportId,
                             @Valid
                                 BatchReportGenerationRequest rptGenReq) throws Exception {
        try {
            logInfo(START_INVOKING_CLASS_MSG);

            if (StringUtils.isEmpty(reportId)) {
                throw new RestfulBatchJobIllegalArgumentException("ReportId is required");
                
            } else if (VALID_REPORT_ID_LIST.stream().noneMatch(reportId::equalsIgnoreCase)) {
                throw new RestfulBatchJobIllegalArgumentException("Invalid ReportId");
            }

            BatchReportResult reportResult = reportGeneratorDelegate.doGenerate(reportId, rptGenReq);
            return RestUtils.buildOkResponse(RestfulBatchJobResponse.ok(reportResult), MediaType.APPLICATION_JSON);
            
        } catch (Exception ex) {
            logError("Exception caught at ReconDeptReportBackgroundJobProvider.generate()", ex);
            
            if (ex instanceof PaymentException) {
                return RestUtils.buildFaultResponse(ex, MediaType.APPLICATION_JSON);
                
            } else if (ex instanceof RestfulBatchJobIllegalArgumentException) {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity(RestfulBatchJobResponse.failed(ex.getMessage()))
                               .type(MediaType.APPLICATION_JSON)
                               .build();
                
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
            logInfo(END_INVOKING_CLASS_MSG);
        }
    }
}
