package hk.gov.gcis.rm.common.webserver.filter;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.Map;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.RandomStringUtils;

import hk.gov.gcis.rm.common.utils.LimitedSizeCache;
import hk.gov.gcis.rm.common.webserver.WebPropertyNames;

/**
 * Generate random salt in session, to prevent CSRF attack
 * Need to add a hidden field, csrfPreventionSalt, to every form requires protection
 *
 * Reference: http://ricardozuasti.com/2012/preventing-csrf-in-java-web-apps/ (404)
 * copy: http://www.cnblogs.com/davidwang456/p/3579339.html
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
public class LoadCSRFFilter extends FilterBase {

	public static final String CSRF_FILTER_CACHE_SIZE_PROPERTY = "CSRF_FILTER_CACHE_SIZE";

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		// Assume its HTTP
		HttpServletRequest httpReq = (HttpServletRequest) request;
		logDebug ("LoadCSRFFilter for URI: " + httpReq.getRequestURI() + ", method: " + httpReq.getMethod());

		// Check the user session for the salt cache, if none is present we create one
		Map<String, Boolean> csrfPreventionSaltCache = (Map<String, Boolean>) httpReq.getSession().getAttribute(WebPropertyNames.CSRF_SALT_CACHE_PROPERTY);

		if (csrfPreventionSaltCache == null){
			csrfPreventionSaltCache = Collections.synchronizedMap(new LimitedSizeCache<String, Boolean>(m_cacheSize, 0.75f, true));

			httpReq.getSession().setAttribute(WebPropertyNames.CSRF_SALT_CACHE_PROPERTY, csrfPreventionSaltCache);
		}

		// Generate the salt and store it in the users cache
		String salt = RandomStringUtils.random(20, 0, 0, true, true, null, new SecureRandom());
		csrfPreventionSaltCache.put(salt, Boolean.TRUE);

		// Add the salt to the current request so it can be used
		// by the page rendered in this request
		httpReq.setAttribute(WebPropertyNames.CSRF_SALT_PROPERTY, salt);

		chain.doFilter(request, response);
	}

	public void init(FilterConfig filterConfig) throws ServletException  {
		super.init(filterConfig);

		try {
			String str = filterConfig.getInitParameter(CSRF_FILTER_CACHE_SIZE_PROPERTY);
			if (str != null) {
				m_cacheSize = Integer.parseInt(str);
			}
		} catch (NumberFormatException ex) {
			logWarn("NumberFormatException: " + ex);
		}
		logInfo(CSRF_FILTER_CACHE_SIZE_PROPERTY + ": " + m_cacheSize);
	}


	public void destroy() {
	}

	private int m_cacheSize = 5000;
}