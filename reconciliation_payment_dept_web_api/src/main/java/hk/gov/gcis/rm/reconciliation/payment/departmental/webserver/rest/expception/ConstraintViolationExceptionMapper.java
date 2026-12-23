package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.rest.expception;

import java.util.Set;

import hk.gov.gcis.rm.payment.jaxb.common.RestfulBatchJobResponse;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Context
    private UriInfo uriInfo;

    @Override
    public Response toResponse(final ConstraintViolationException exception) {

        Set<ConstraintViolation<?>> constraintViolations = exception.getConstraintViolations();

        final var errJsonObj = Json.createObjectBuilder()
                                   .add("resource", uriInfo.getAbsolutePath().getPath())
                                   .add("title", "Validation Errors");


        final var nestedErrJsonObjAry = Json.createArrayBuilder();

        constraintViolations.forEach(constraint -> {
            String className = constraint.getLeafBean().toString().split("@")[0];
            String message = constraint.getMessage();
            String propertyPath = constraint.getPropertyPath().toString().split("\\.")[2];
            JsonObject nestedErrJsonObj = Json.createObjectBuilder().add("class", className)
                                              .add("field", propertyPath)
                                              .add("violation", message)
                                              .build();
            nestedErrJsonObjAry.add(nestedErrJsonObj);
        });

        JsonObject finalErrJsonObj = errJsonObj.add("errors", nestedErrJsonObjAry.build())
                                               .build();
        
        return Response.status(Response.Status.BAD_REQUEST)
                       .entity(RestfulBatchJobResponse.failed(finalErrJsonObj))
                       .build();
    }
}