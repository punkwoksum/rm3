package hk.gov.gcis.rm.common.webserver.filter;

import java.io.IOException;
import java.util.Properties;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import hk.gov.gcis.rm.common.webserver.WebPropertyNames;

/**
 * Servlet Filter implementation class XSSFilter
 *
 * @web.filter
 *   name="XSSFilter"
 *
 * @web.filter-mapping
 *    url-pattern="*.do"
 *    servlet-name="XSSFilter"
 *
 * @web.filter-mapping
 *    url-pattern="*.jsp"
 *    servlet-name="XSSFilter"
 */
public class XSSFilter extends FilterBase {

	private String m_allowedHosts = null;
	private String m_defaultHost = null;
	private String m_excludeUrlPattern = null;
	private String m_excludeParamPattern = null;

	/**
	 * Default constructor.
	 */
	public XSSFilter() {

	}

	public void init(FilterConfig filterConfig) throws ServletException {
		super.init(filterConfig);
		try {
			Properties runtimeProperties = getRuntimeProperties();
			m_allowedHosts = runtimeProperties.getProperty(WebPropertyNames.ALLOWED_HOSTS_PROPERTY);
			m_defaultHost = runtimeProperties.getProperty(WebPropertyNames.DEFAULT_HOST_PROPERTY);
			m_excludeUrlPattern = runtimeProperties.getProperty(WebPropertyNames.EXCLUDE_URL_PATTERN_PROPERTY);
			m_excludeParamPattern = runtimeProperties.getProperty(WebPropertyNames.EXCLUDE_PARAM_PATTERN_PROPERTY);
		} catch (Exception e) {
			throw new ServletException("cannot read runtime properties", e);
		}

		logInfo("XSSFilter: [" + filterConfig.getFilterName() + "] initialized on context-path=["
				+ filterConfig.getServletContext().getContextPath() + "] with allowedHosts = ["
				+ m_allowedHosts + "] and defaultHost = [" + m_defaultHost + "] ; excludeUrlPattern=" + m_excludeUrlPattern
				+ "; excludeParamPattern=" + m_excludeParamPattern);
	}

	public void destroy() {
		m_excludeUrlPattern = null;
		m_excludeParamPattern = null;
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = ((HttpServletRequest) request);
		String requestUri = req.getRequestURI();
		if (requestUri != null && m_excludeUrlPattern != null && requestUri.matches(m_excludeUrlPattern)) {
			chain.doFilter(new XSSRequestWrapper((HttpServletRequest) request, m_allowedHosts, m_defaultHost, m_excludeParamPattern), response);
		} else {
			chain.doFilter(new XSSRequestWrapper((HttpServletRequest) request, m_allowedHosts, m_defaultHost), response);
		}
	}

}
