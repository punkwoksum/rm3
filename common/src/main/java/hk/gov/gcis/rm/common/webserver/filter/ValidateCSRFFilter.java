package hk.gov.gcis.rm.common.webserver.filter;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import hk.gov.gcis.rm.common.webserver.WebPropertyNames;

/**
 * Validate random salt in session, to prevent CSRF attack
 *
 * It is customized to protect those POST requests.
 *
 * Reference: http://ricardozuasti.com/2012/preventing-csrf-in-java-web-apps/ (404)
 * Copy: http://www.cnblogs.com/davidwang456/p/3579339.html
 * Alternatively, can use the OWASP csrfguard (https://www.owasp.org/index.php/Category:OWASP_CSRFGuard_Project)
 * to prevent CSRF attack
 *
 * web.xml
 * <pre>
 *
 *   &lt;filter&gt;
 *       &lt;filter-name&gt;loadCSRFFilter&lt;/filter-name&gt;
 *       &lt;filter-class&gt;hk.gov.gcis.rm.common.webserver.filter,LoadCSRFFilter&lt;/filter-class&gt;
 *   &lt;/filter&gt;
 *   ...
 *   &lt;filter-mapping&gt;
 *       &lt;filter-name&gt;loadCSRFFilter&lt;/filter-name&gt;
 *       &lt;url-pattern&gt;*&lt;/url-pattern&gt;
 *   &lt;/filter-mapping&gt;
 *   ...
 *   &lt;filter&gt;
 *       &lt;filter-name&gt;validateCSRFFilter&lt;/filter-name&gt;
 *       &lt;filter-class&gt;hk.gov.gcis.rm.common.webserver.filter,ValidateCSRFFilter&lt;/filter-class&gt;
 *   &lt;/filter&gt;
 *   ...
 *   &lt;filter-mapping&gt;
 *       &lt;filter-name&gt;validateCSRFFilter&lt;/filter-name&gt;
 *       &lt;url-pattern&gt;[your url to be protected]&lt;/url-pattern&gt;
 *   &lt;/filter-mapping&gt;
 *   ...
 *
 *  </pre>
 *
 *  in jsp
 *  <pre>
 *  ...
 * &lt;form action="/transferMoneyServlet" method="get"&gt;
 *   &lt;input type="hidden" name="csrfPreventionSalt" value="&lt;c:out value='${csrfPreventionSalt}'/&gt;"/&gt;
 *   ...
 * &lt;/form&gt;
 *  ...
 *  </pre>
 */
public class ValidateCSRFFilter extends FilterBase  {

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		// Assume it is HTTP
		HttpServletRequest httpReq = (HttpServletRequest) request;
		logDebug ("ValidateCSRFFilter for URI: " + httpReq.getRequestURI() + ", method: " + httpReq.getMethod());

		// Assume it is POST
		if ("POST".equals(httpReq.getMethod())) {

			// Get the salt sent with the request
			String salt = httpReq.getParameter(WebPropertyNames.CSRF_SALT_PROPERTY);

			// Validate that the salt is in the cache
			Map<String, Boolean> csrfPreventionSaltCache = (Map<String, Boolean>) httpReq.getSession()
					.getAttribute(WebPropertyNames.CSRF_SALT_CACHE_PROPERTY);

			if (csrfPreventionSaltCache != null && salt != null && csrfPreventionSaltCache.containsKey(salt)) {

				// If the salt is in the cache, we move on
				chain.doFilter(request, response);
			} else {
				// Otherwise we throw an exception aborting the request flow
				throw new ServletException("Potential CSRF detected!");
			}
		} else {
			chain.doFilter(request, response);
		}
	}

	public void init(FilterConfig filterConfig) throws ServletException {
	}

	public void destroy() {
	}
}