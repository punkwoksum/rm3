/**
 *
 */
package hk.gov.gcis.rm.common.webserver.filter;

import java.io.IOException;
import java.util.Properties;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;

/**
 * a filter to add header to response
 * adapted from How to set HTTP Header-X-Frame in EAP 6 ?
 * https://access.redhat.com/solutions/720743
 *
 * e.g.
 * 
 * 1. Fixed header value set in web.xml - e.g. for Cross Frame Scripting Filter: headerName="X-Frame-Options", headerValue="SAMEORIGIN"
 * 
 * <pre>
 *	&lt;filter&gt;
 *		&lt;filter-name&gt;XFSFilter&lt;/filter-name&gt;
 *		&lt;filter-class&gt;hk.gov.gcis.rm.common.webserver.filter.CustomHeaderFilter&lt;/filter-class&gt;
 *		&lt;init-param&gt;
 *			&lt;param-name&gt;headerName&lt;/param-name&gt;
 *			&lt;param-value&gt;X-Frame-Options&lt;/param-value&gt;
 *		&lt;/init-param&gt;
 *		&lt;init-param&gt;
 *			&lt;param-name&gt;headerValue&lt;/param-name&gt;
 *			&lt;param-value&gt;SAMEORIGIN&lt;/param-value&gt;
 *		&lt;/init-param&gt;
 *	&lt;/filter&gt;
 * </pre>
 *
 * 2. header value from config using headerProperty, e.g.
 * 
 * <pre>
 *	&lt;filter&gt;
 *		&lt;filter-name&gt;XFSFilter&lt;/filter-name&gt;
 *		&lt;filter-class&gt;hk.gov.gcis.rm.common.webserver.filter.CustomHeaderFilter&lt;/filter-class&gt;
 *		&lt;init-param&gt;
 *			&lt;param-name&gt;headerName&lt;/param-name&gt;
 *			&lt;param-value&gt;X-Frame-Options&lt;/param-value&gt;
 *		&lt;/init-param&gt;
 *		&lt;init-param&gt;
 *			&lt;param-name&gt;headerProperty&lt;/param-name&gt;
 *			&lt;param-value&gt;X-FRAME-OPTIONS&lt;/param-value&gt;
 *		&lt;/init-param&gt;
 *	&lt;/filter&gt;
 * </pre>

 * @author shing
 *
 */
public class CustomHeaderFilter extends FilterBase {

	private static final String HEADER_NAME="headerName";
	private static final String HEADER_VALUE="headerValue";
	private static final String HEADER_PROPERTY = "headerProperty";

	private String m_headerName;
	private String m_headerValue;
	private String m_headerProperty;


	/* (non-Javadoc)
	 * @see jakarta.servlet.Filter#doFilter(jakarta.servlet.ServletRequest, jakarta.servlet.ServletResponse, jakarta.servlet.FilterChain)
	 */
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		((HttpServletResponse)response).setHeader( m_headerName , m_headerValue);
		chain.doFilter(request, response);
	}

	/* (non-Javadoc)
	 * @see jakarta.servlet.Filter#destroy()
	 */
	@Override
	public void destroy() {

	}

	@Override
	public void init(FilterConfig config) throws ServletException {
		m_headerName = config.getInitParameter(HEADER_NAME);
		m_headerValue = config.getInitParameter(HEADER_VALUE);
		// if headerProperty is not black, take the value of the property in the config as the header value
		if (StringUtils.isNotBlank(m_headerProperty)) { 
			m_headerProperty = config.getInitParameter(HEADER_PROPERTY);
			logInfo(HEADER_VALUE + " in filter config is blank, need to look up the value from property ;[ "
			    + m_headerProperty + "]");
			try {
				Properties runtimeProperties = getRuntimeProperties();
				m_headerValue = runtimeProperties.getProperty(m_headerProperty);
				logInfo("property name: [" + m_headerProperty + "]; value: [" + m_headerValue + "]");
			} catch (Exception e) {
				throw new ServletException("cannot read runtime properties", e);
			}
		}
		if (isInfoEnabled()) {
			logInfo("CustomHeaderFilter [" + config.getFilterName() + "] initialized with " + m_headerName + "=" + m_headerValue + " on context-path=" + config.getServletContext().getContextPath() );
		}
	}

}
