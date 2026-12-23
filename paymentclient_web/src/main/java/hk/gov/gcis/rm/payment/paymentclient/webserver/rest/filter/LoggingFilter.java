package hk.gov.gcis.rm.payment.paymentclient.webserver.rest.filter;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import hk.gov.gcis.rm.payment.rest.PaymentRestBase;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.WriterInterceptor;
import jakarta.ws.rs.ext.WriterInterceptorContext;

@Provider
public class LoggingFilter extends PaymentRestBase
		implements ContainerResponseFilter, ContainerRequestFilter, WriterInterceptor {

	private final static int MAX_ENTITY_SIZE = 20 * 1024;

	private final static String ENTITY_LOGGER_PROPERTY = LoggingFilter.class.getName() + ".entityLogger";

	@Override
	public void filter(ContainerRequestContext requestContext) throws IOException {
		if (isDebugEnabled()) {
			final StringBuilder stringBuilder = new StringBuilder();

            if (requestContext.hasEntity()) {
                final InputStream originalInputStream = requestContext.getEntityStream();
                final BufferedInputStream bufferedInputStream = new BufferedInputStream(originalInputStream);
                bufferedInputStream.mark(MAX_ENTITY_SIZE + 1);

                final byte[] entity = new byte[MAX_ENTITY_SIZE + 1];
                final int entitySize = bufferedInputStream.read(entity);

                if (entitySize > -1) {
                    stringBuilder.append(new String(entity, 0, Math.min(entitySize, MAX_ENTITY_SIZE), StandardCharsets.UTF_8));
                    if (entitySize > MAX_ENTITY_SIZE) {
                        stringBuilder.append("...more...");
                    }
                    
                    stringBuilder.append('\n');
                    bufferedInputStream.reset();
                    requestContext.setEntityStream(bufferedInputStream);
                    
                } else {
                    stringBuilder.append("Received REST request without entity");
                }
                
            } else {
                stringBuilder.append("Received REST request without entity");
            }
            
            logDebug("Received JSON to target[" + requestContext.getUriInfo().getRequestUri() + "]: \n" + stringBuilder);
		}
	}

	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
		if (isDebugEnabled()) {
			if (responseContext.hasEntity()) {
				final StringBuilder b = new StringBuilder();
				b.append("Sending JSON: \n");
				final OutputStream stream = new LoggingStream(b, responseContext.getEntityStream());
                responseContext.setEntityStream(stream);
                requestContext.setProperty(ENTITY_LOGGER_PROPERTY, stream);
                
			} else {
				logDebug("Sending JSON without entity, status: \n" + responseContext.getStatus());
			}
		}

	}

	static class LoggingStream extends FilterOutputStream {

		private final StringBuilder b;
		private final ByteArrayOutputStream baos = new ByteArrayOutputStream();

		/**
		 * Creates {@code LoggingStream} with the entity and the underlying out`put
		 * stream as parameters.
		 *
		 * @param b     contains the entity to log.
		 * @param inner the underlying output stream.
		 */
		LoggingStream(final StringBuilder b, final OutputStream inner) {
			super(inner);
			this.b = b;
		}

		StringBuilder getStringBuilder() {
			// write entity to the builder
			final byte[] entity = baos.toByteArray();

			b.append(new String(entity, 0, Math.min(entity.length, MAX_ENTITY_SIZE), StandardCharsets.UTF_8));
			if (entity.length > MAX_ENTITY_SIZE) {
				b.append("...more...");
			}
			b.append('\n');

			return b;
		}

		@Override
		public void write(final int i) throws IOException {
			if (baos.size() <= MAX_ENTITY_SIZE) {
				baos.write(i);
			}
			out.write(i);
		}
	}

	@Override
	public void aroundWriteTo(final WriterInterceptorContext writerInterceptorContext)
			throws IOException, WebApplicationException {
		final LoggingStream stream = (LoggingStream) writerInterceptorContext.getProperty(ENTITY_LOGGER_PROPERTY);
		writerInterceptorContext.proceed();
		if (stream != null) {
			logDebug(stream.getStringBuilder().toString());
		}
	}

}
