package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.rest.expception;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {
        final List<List<String>> exceptionDetails = Stream.of(ex)
                                                          .map(exp -> Stream.concat(
                                                                  Stream.of("Unexpected Exception: " + exp.getMessage()),
                                                                  Arrays.stream(exp.getStackTrace())
                                                                        .map(StackTraceElement::toString))
                                                                        .collect(Collectors.toList()))
                                                          .toList();

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                       .entity(RestfulBatchJobResponse.failed(exceptionDetails))
                       .build();
    }
}