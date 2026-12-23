package hk.gov.gcis.rm.common.webserver.filter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * A filter to add headers to response
 *
 * Filter initial parameters: <br>
 * <ul>
 * <li><strong>allowedFromUrlPattern</strong> - the regex pattern of the path in
 * the server that is allowed to be framed by pages from other hosts</li>
 * <li><strong>sameOriginUrlPattern</strong> - the regex pattern of the paths in
 * this server that is allowed to be framed by pages from the same host</li>
 * <li><strong>allowFromRefererPattern</strong> - the regexp pattern for the
 * hosts which are allowed to frame urls from this server. Note: there</li>
 * <li><strong>localHostPattern</strong> - the regexp pattern for the host names
 * of this server.</li>
 * <li><strong>defaultFrameHeader</strong> - the default X-Frame-Options -
 * (allowed values: NONE, DENY, SAME_ORIGIN, ALLOW_FROM. default "DENY". "NONE"
 * => no header is sent.
 * </ul>
 *
 * For responses that allow framing in Same-Origin requests header:
 * X-Frame-Options: SAMEORIGIN Content-Security-Policy: frame-ancestors 'self'
 * <p/>
 * For responses that allow framing in pages from specific origin pages
 * https://www.owasp.org/index.php/Clickjacking_Defense_Cheat_Sheet#X-Frame-Options_Header_Types
 * https://www.owasp.org/index.php/Content_Security_Policy_Cheat_Sheet#Preventing_Clickjacking
 * <p/>
 *
 * @author shing
 *
 */
public class XFSFilter extends FilterBase {

	/**
	 * Regular Expression for url $2
	 */
	public static final String URL_REGEXP = "^(.*://([A-Za-z0-9\\-\\.]+)(:[0-9]+)?)(.*)$";
	/**
	 * The regexp pattern for the path urls which are allowed to be framed from
	 * other hosts
	 */
	public static final String ALLOW_FROM_URL_PATTERN = "allowFromUrlPattern";
	/**
	 * The regexp pattern for the path urls which are allowed to be framed from
	 * the same hosts
	 */
	public static final String SAME_ORIGIN_URL_PATTERN = "sameOriginUrlPattern";
	/**
	 * The regexp pattern for the hosts which are allowed to frame urls from
	 * this host
	 */
	public static final String ALLOW_FROM_REFERER_PATTERN = "allowFromRefererPattern";
	/**
	 * Thr regexp pattern for the host name of this host
	 */
	public static final String LOCAL_HOST_PATTERN = "localHostPattern";
	/**
	 * The default frame otion
	 */
	public static final String DEFAULT_FRAME_OPTION = "defaultFrameHeader";
	/**
	 * Name of the session attribute for the framing url
	 */
	public static final String FRAME_URL = "__FRAME_URL";

	protected static final String X_FRAME_OPTIONS = "X-Frame-Options";
	protected static final String XFS_SAME_ORIGIN = "SAMEORIGIN";
	protected static final String XFS_DENY = "DENY";
	protected static final String XFS_ALLOW_FROM = "ALLOW-FROM ";
	protected static final String CONTENT_SECURITY_POLICY = "Content-Security-Policy";
	protected static final String CSP_FRAME_ANCESTORS = "frame-ancestors ";
	protected static final String CSP_FRAME_ANCESTORS_NONE = "frame-ancestors 'none'";
	protected static final String CSP_FRAME_ANCESTORS_SELF = "frame-ancestors 'self'";

	/**
	 * The regexp pattern for the path urls which are allowed to be framed from
	 * other hosts
	 */
	private String m_allowFromUrlPattern;
	/**
	 * The regexp pattern for the path urls which are allowed to be framed from
	 * the same hosts
	 */
	private String m_sameOriginUrlPattern;
	/**
	 * The regexp pattern for the hosts which are allowed to frame urls from
	 * this host
	 */
	private String m_allowFromRefererPattern;
	/**
	 * Thr regexp pattern for the host name of this host
	 */
	private String m_localHostPattern;
	/**
	 * The default frame option
	 */
	private FrameOption m_defaultFrameOption;

	private static Pattern urlPattern = Pattern.compile(URL_REGEXP);

	/**
	 * enum for frame options
	 *
	 * @author Shing
	 *
	 */
	public enum FrameOption {
		/**
		 * No headers
		 */
		NONE,
		/**
		 * not to be framed<br>
		 * X-Frame-Options: DENY<br>
		 * Content-Security-Policy: frame-ancestors 'none'
		 */
		DENY,
		/**
		 * only to be framed from urls from the same host<br>
		 * X-Frame-Options: SAMEORIGIN<br>
		 * Content-Security-Policy: frame-ancestors 'self'
		 */
		SAME_ORIGIN,
		/**
		 * only to be framed from urls from specific host<br>
		 * X-Frame-Options: ALLOW-FROM &lt;protocol://host[:port]/path&gt;<br>
		 * Content-Security-Policy: frame-ancestors &lt;hosts&gt;
		 */
		ALLOW_FROM;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see jakarta.servlet.Filter#doFilter(jakarta.servlet.ServletRequest,
	 * jakarta.servlet.ServletResponse, jakarta.servlet.FilterChain)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) resp;
		FrameOption frameOption = m_defaultFrameOption;
		String url = request.getRequestURL().toString();
		String referer = null;
		String host = null;
		List<String> urlParts = null;
		if (null != url) {
			String path = getPath(url);
			if (m_sameOriginUrlPattern != null && path.matches(m_sameOriginUrlPattern)) {
				logDebug("path matches " + SAME_ORIGIN_URL_PATTERN + " : " + path);
				frameOption = FrameOption.SAME_ORIGIN;
			}
			if (m_allowFromUrlPattern != null && path.matches(m_allowFromUrlPattern)) {
				logDebug("path matches " + ALLOW_FROM_URL_PATTERN + " : " + path);
				referer = request.getHeader("referer");
				urlParts = (referer == null) ? null : parseUrl(referer);
				if (urlParts != null && urlParts.size() > 1) {
					host = urlParts.get(1);
				}
				if (host != null && m_allowFromRefererPattern != null && host.matches(m_allowFromRefererPattern)) {
					logDebug("Referer matches " + ALLOW_FROM_REFERER_PATTERN + ". host store in session attribute "
							+ FRAME_URL + " : " + host);
					// create session if current request does not have a session
					request.getSession().setAttribute(FRAME_URL, urlParts);
					frameOption = FrameOption.ALLOW_FROM;
				} else if (host != null && m_localHostPattern != null && host.matches(m_localHostPattern)) {
					logDebug("localhost matched! Referer matches " + LOCAL_HOST_PATTERN + " : " + host);
					HttpSession session = request.getSession(false);
					if (session != null) { // already a session
						List<String> urlPartsFromSession = (List<String>) session.getAttribute(FRAME_URL);
						if (urlPartsFromSession != null && urlPartsFromSession.size() > 1) {
							logDebug("session attribute " + FRAME_URL + " found : " + urlPartsFromSession);
							urlParts = urlPartsFromSession;
							frameOption = FrameOption.ALLOW_FROM;
						} else {
							logDebug("session attribute " + FRAME_URL + " not found, => default");
						}
					} else {
						logDebug("no session associated with current request => default");
					}
				} else {
					logDebug("default for path: " + path);
				}
			} else {
				logDebug("referer not matched :" + referer);
			}
		}

		switch (frameOption) {
		case ALLOW_FROM:
			response.setHeader(X_FRAME_OPTIONS, XFS_ALLOW_FROM + urlParts.get(0));
			response.setHeader(CONTENT_SECURITY_POLICY, CSP_FRAME_ANCESTORS + urlParts.get(1));
			break;
		case DENY:
			response.setHeader(X_FRAME_OPTIONS, XFS_DENY);
			response.setHeader(CONTENT_SECURITY_POLICY, CSP_FRAME_ANCESTORS_NONE);
			break;
		case NONE:
			break;
		case SAME_ORIGIN:
			response.setHeader(X_FRAME_OPTIONS, XFS_SAME_ORIGIN);
			response.setHeader(CONTENT_SECURITY_POLICY, CSP_FRAME_ANCESTORS_SELF);
			break;
		default:
			break;
		}
		logDebug("url: " + url + " ; frameOption: " + frameOption);
		chain.doFilter(req, resp);
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see jakarta.servlet.Filter#destroy()
	 */
	@Override
	public void destroy() {
	}

	@Override
	public void init(FilterConfig config) throws ServletException {
		m_allowFromUrlPattern = config.getInitParameter(ALLOW_FROM_URL_PATTERN);
		m_sameOriginUrlPattern = config.getInitParameter(SAME_ORIGIN_URL_PATTERN);
		m_allowFromRefererPattern = config.getInitParameter(ALLOW_FROM_REFERER_PATTERN);
		m_localHostPattern = config.getInitParameter(LOCAL_HOST_PATTERN);
		try {
			m_defaultFrameOption = FrameOption.valueOf(config.getInitParameter(DEFAULT_FRAME_OPTION));
		} catch (Exception e) {
			if (isWarnEnabled()) {
				logWarn(this.getClass().getName() + ": The parameter :" + DEFAULT_FRAME_OPTION + " - value '"
						+ config.getInitParameter(DEFAULT_FRAME_OPTION)
						+ "' cannot be resolved to a valid FrameOption - default to DENY");
			}
			m_defaultFrameOption = FrameOption.DENY;
		}
		if (isInfoEnabled()) {
			logInfo(this.getClass().getName() + "[" + config.getFilterName() + "] initialized with "
					+ ALLOW_FROM_URL_PATTERN + "='" + m_allowFromUrlPattern + "' ; " + SAME_ORIGIN_URL_PATTERN + "='"
					+ m_sameOriginUrlPattern + "' ; " + ALLOW_FROM_REFERER_PATTERN + "='" + m_allowFromRefererPattern
					+ "' ; " + LOCAL_HOST_PATTERN + "='" + m_localHostPattern + "' ; " + DEFAULT_FRAME_OPTION + "='"
					+ m_defaultFrameOption + "' on context-path=" + config.getServletContext().getContextPath());
		}
	}

	/**
	 * To return the default frame option
	 * @return the default frame option DEFAULT_FRAME_OPTION
	 */
	protected FrameOption getDefaultFrameOption() {
		return m_defaultFrameOption;
	}

	/**
	 * to get the host part from url taken from
	 * https://stackoverflow.com/questions/27745/getting-parts-of-a-url-regex#answer-27755
	 * modified to fit the usage
	 *
	 * @param url
	 * @return the host part of the url
	 */
	public static String getHost(String url) {
		return urlPattern.matcher(url).replaceFirst("$2");
	}

	/**
	 * to get the path part from url: (protocol + host + port ) $1, host $2, port $3, path $4
	 *
	 * @param url
	 * @return the path part of url
	 */
	public static String getPath(String url) {
		return urlPattern.matcher(url).replaceFirst("$4");
	}

	/**
	 * to parse the url and output the matched part in a list 0 - protocol +
	 * host + port (optional) - for X-Frame-Options: ALLOW-FROM 1 - host - for
	 * Content-Security-Policy: frame-ancestors 2 - port (optional) 3 - path
	 *
	 * @param url
	 * @return the list of components from the url
	 */
	public static List<String> parseUrl(String url) {
		List<String> result = new ArrayList<String>();
		Matcher matcher = urlPattern.matcher(url);
		if (matcher.find()) {
			for (int i = 1; i <= matcher.groupCount(); i++) {
				result.add(matcher.group(i));
			}

		}
		return result;
	}
}
