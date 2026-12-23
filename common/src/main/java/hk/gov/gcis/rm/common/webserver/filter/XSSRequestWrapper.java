package hk.gov.gcis.rm.common.webserver.filter;

import static java.util.regex.Pattern.CASE_INSENSITIVE;
import static java.util.regex.Pattern.DOTALL;
import static java.util.regex.Pattern.MULTILINE;
import static java.util.regex.Pattern.compile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Pattern;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

/**
 * XSSRequestWrapper for XSSFilter to protect against XSS, HOST injection
 *
 * @author Shing
 *
 */
public class XSSRequestWrapper extends HttpServletRequestWrapper {

	private final static Pattern[] PATTERNS = new Pattern[] {
			//Script fragments
			compile("<script>(.*?)</script>", CASE_INSENSITIVE),
			// src='...'
			compile("src[\r\n]*=[\r\n]*\\\'(.*?)\\\'", CASE_INSENSITIVE | MULTILINE | DOTALL),
			compile("src[\r\n]*=[\r\n]*\\\"(.*?)\\\"", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// lonely script tags
			compile("</script>", CASE_INSENSITIVE),
			compile("<script(.*?)>", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// eval(...)
			compile("eval\\((.*?)\\)", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// expression(...)
			compile("expression\\((.*?)\\)", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// javascript:...
			compile("javascript:", CASE_INSENSITIVE),
			// vbscript:...
			compile("vbscript:", CASE_INSENSITIVE),
			// onload(...)=...
			//compile("onload(.*?)=", CASE_INSENSITIVE | MULTILINE | DOTALL) };
			compile("FSCommand|onAbort|onActivate|onAfterPrint|onAfterUpdate|onBeforeActivate|onBeforeCopy|onBeforeCut|onBeforeDeactivate|onBeforeEditFocus|onBeforePaste|onBeforePrint|onBeforeUnload|onBeforeUpdate|onBegin|onBlur|onBounce|onCellChange|onChange|onClick|onContextMenu|onControlSelect|onCopy|onCut|onDataAvailable|onDataSetChanged|onDataSetComplete|onDblClick|onDeactivate|onDrag|onDragEnd|onDragLeave|onDragEnter|onDragOver|onDragDrop|onDragStart|onDrop|onEnd|onError|onErrorUpdate|onFilterChange|onFinish|onFocus|onFocusIn|onFocusOut|onHashChange|onHelp|onInput|onKeyDown|onKeyPress|onKeyUp|onLayoutComplete|onLoad|onLoseCapture|onMediaComplete|onMediaError|onMessage|onMouseDown|onMouseEnter|onMouseLeave|onMouseMove|onMouseOut|onMouseOver|onMouseUp|onMouseWheel|onMove|onMoveEnd|onMoveStart|onOffline|onOnline|onOutOfSync|onPaste|onPause|onPopState|onProgress|onPropertyChange|onReadyStateChange|onRedo|onRepeat|onReset|onResize|onResizeEnd|onResizeStart|onResume|onReverse|onRowsEnter|onRowExit|onRowDelete|onRowInserted|onScroll|onSeek|onSelect|onSelectionChange|onSelectStart|onStart|onStop|onStorage|onSyncRestored|onSubmit|onTimeError|onTrackChange|onUndo|onUnload|onURLFlip|seekSegmentTime(.*?)=", Pattern.CASE_INSENSITIVE
			| Pattern.MULTILINE | Pattern.DOTALL) }; //by anson SRAA Cross site scripting

	private final static Pattern[] PATTERNS_WITH_SRC = new Pattern[] {
			// Script fragments
			compile("<script>(.*?)</script>", CASE_INSENSITIVE),
			// lonely script tags
			compile("</script>", CASE_INSENSITIVE),
			compile("<script(.*?)>", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// eval(...)
			compile("eval\\((.*?)\\)", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// expression(...)
			compile("expression\\((.*?)\\)", CASE_INSENSITIVE | MULTILINE | DOTALL),
			// javascript:...
			compile("javascript:", CASE_INSENSITIVE),
			// vbscript:...
			compile("vbscript:", CASE_INSENSITIVE),
			// onload(...)=...
			//compile("onload(.*?)=", CASE_INSENSITIVE | MULTILINE | DOTALL)
			compile("FSCommand|onAbort|onActivate|onAfterPrint|onAfterUpdate|onBeforeActivate|onBeforeCopy|onBeforeCut|onBeforeDeactivate|onBeforeEditFocus|onBeforePaste|onBeforePrint|onBeforeUnload|onBeforeUpdate|onBegin|onBlur|onBounce|onCellChange|onChange|onClick|onContextMenu|onControlSelect|onCopy|onCut|onDataAvailable|onDataSetChanged|onDataSetComplete|onDblClick|onDeactivate|onDrag|onDragEnd|onDragLeave|onDragEnter|onDragOver|onDragDrop|onDragStart|onDrop|onEnd|onError|onErrorUpdate|onFilterChange|onFinish|onFocus|onFocusIn|onFocusOut|onHashChange|onHelp|onInput|onKeyDown|onKeyPress|onKeyUp|onLayoutComplete|onLoad|onLoseCapture|onMediaComplete|onMediaError|onMessage|onMouseDown|onMouseEnter|onMouseLeave|onMouseMove|onMouseOut|onMouseOver|onMouseUp|onMouseWheel|onMove|onMoveEnd|onMoveStart|onOffline|onOnline|onOutOfSync|onPaste|onPause|onPopState|onProgress|onPropertyChange|onReadyStateChange|onRedo|onRepeat|onReset|onResize|onResizeEnd|onResizeStart|onResume|onReverse|onRowsEnter|onRowExit|onRowDelete|onRowInserted|onScroll|onSeek|onSelect|onSelectionChange|onSelectStart|onStart|onStop|onStorage|onSyncRestored|onSubmit|onTimeError|onTrackChange|onUndo|onUnload|onURLFlip|seekSegmentTime(.*?)=", Pattern.CASE_INSENSITIVE
					| Pattern.MULTILINE | Pattern.DOTALL) //by anson SRAA Cross site scripting
	};

  private static Pattern excludeNamePattern = compile("(.*\\.|^|.*|\\[('|\"))(c|C)lass(\\.|('|\")]|\\[).*");

	private String m_excludeParamPattern = null;

	private String m_allowedHosts = null;

	private String m_defaultHost = null;

	/**
	 * constructor without checking on servername and excludeParamPattern
	 * @param servletRequest http servlet request
	 */
	public XSSRequestWrapper(HttpServletRequest servletRequest) {
		super(servletRequest);
	}

	/**
	 * constructor checking on servername
	 * @param servletRequest
	 * @param allowedHosts - allowed hosts in regular expression
	 * @param defaultHost - default host if the ServerName does not match allowedHosts
	 */
	public XSSRequestWrapper(HttpServletRequest servletRequest, String allowedHosts, String defaultHost) {
		super(servletRequest);
		m_allowedHosts = allowedHosts;
		m_defaultHost = defaultHost;
	}

	/**
	 * use this to set up excludeParamPattern on parameters to skip
	 *
	 * @param servletRequest
	 * @param excludeParamPattern
	 */
	public XSSRequestWrapper(HttpServletRequest servletRequest, String excludeParamPattern) {
		super(servletRequest);
		m_excludeParamPattern = excludeParamPattern;
	}

	/**
	 * Constructor with allowedHosts, defaultHost, and excludeParamPattern
	 * @param servletRequest
	 * @param allowedHosts
	 * @param defaultHost
	 * @param excludeParamPattern
	 */
	public XSSRequestWrapper(HttpServletRequest servletRequest, String allowedHosts, String defaultHost,
	    String excludeParamPattern) {
		super(servletRequest);
		m_allowedHosts = allowedHosts;
		m_defaultHost = defaultHost;
		m_excludeParamPattern = excludeParamPattern;
	}

	public String[] getParameterValues(String parameter) {
		String[] values = super.getParameterValues(parameter);

		if (values == null) {
			return null;
		}

		int count = values.length;
		String[] encodedValues = new String[count];
		for (int i = 0; i < count; i++) {
			if (m_excludeParamPattern != null && parameter.matches(m_excludeParamPattern)) {
				encodedValues[i] = stripXSS(values[i], PATTERNS_WITH_SRC);
			} else {
			  encodedValues[i] = stripXSS(values[i]);
			}
		}
		return encodedValues;
	}

		public String getParameter(String parameter) {
			String value = super.getParameter(parameter);
			if (m_excludeParamPattern!=null && parameter.matches(m_excludeParamPattern)) {
				// allow src=... if m_excludeParamPattern is set and matches the parameter name
				return stripXSS(value, PATTERNS_WITH_SRC);
			} else {
				return stripXSS(value);
			}
		}


	public String getHeader(String name) {
		String value = super.getHeader(name);
		return stripXSS(value);
	}

	public Enumeration<String> getParameterNames() {
		List<String> requestParameterNames = Collections.list(super.getParameterNames());
		List<String> finalParameterNames = new ArrayList<String>();

		if (requestParameterNames != null) {
			for (String parameterName : requestParameterNames) {
				if (m_excludeParamPattern != null || !excludeNamePattern.matcher(parameterName).matches()) {
					finalParameterNames.add(parameterName);
				}
			}
		}
		return Collections.enumeration(finalParameterNames);
	}

	public Object getAttribute(String name) {
		Object attribute = super.getAttribute(name);
		if (attribute == null) {
			return null;
		} else if (attribute instanceof String string) {
			return stripXSS(string);
		} else {
			return attribute;
		}
	}

	public String getContextPath() {
		String contextPath = super.getContextPath();
		if (contextPath == null) {
			return null;
		}
		return stripXSS(contextPath);
	}

	public String getRequestURI() {
		String requestURI = super.getRequestURI();
		if (requestURI == null) {
			return null;
		}
		return escapeHtml(stripXSS(requestURI));
	}

	public StringBuffer getRequestURL() {
		StringBuffer requestURL = super.getRequestURL();
		if (requestURL == null) {
			return null;
		}
		return new StringBuffer(escapeHtml(stripXSS(requestURL.toString())));
	}

	public String getQueryString() {
		String queryString = super.getQueryString();
		if (queryString == null) {
			return null;
		}
		return stripXSS(queryString);
	}

	private String stripXSS(String value) {
		return stripXSS(value, PATTERNS);
	}

	private String stripXSS(String value, Pattern[] patterns) {
				if (value != null) {
			// NOTE: It's highly recommended to use the ESAPI library and
			// uncomment the following line to
			// avoid encoded attacks.
			// value = ESAPI.encoder().canonicalize(value);

			// Avoid null characters
			value = value.replaceAll("\0", "");

			// Remove all sections that match a pattern
			for (Pattern scriptPattern : patterns) {
				value = scriptPattern.matcher(value).replaceAll("");
			}
		}
		return value;
	}

	/**
	 * escape html code
	 * @param in a string containing html code
	 * @return escaped string
	 */
	public static String escapeHtml(String in) {
		if (in == null) {
			return null;
		}
		StringBuilder out = new StringBuilder(Math.max(16, in.length()));
		for (int i = 0; i < in.length(); i++) {
			char c = in.charAt(i);
			if (c > 127 || c == '"' || c == '<' || c == '>' || c == '&' || c == '(' || c == ')' || c == '#' || c == ';') {
				out.append("&#");
				out.append((int) c);
				out.append(';');
			} else {
				out.append(c);
			}
		}
		return out.toString();
	}

	/**
	 * to override the {@link HttpServletRequestWrapper#getServerName()} method to provide sanity check on the ServerName
	 * if allowedHosts is not null, the result to super.getServerName() is matched with allowedHosts, if matched, it is returned, otherwise, the defaultHost is returned.
	 * if allowedHost is null, no checking is done.
	 */
	public String getServerName() {
		String host = super.getServerName();
		if (m_allowedHosts!=null) {
			if (host.matches(m_allowedHosts)) {
				return host;
			} else if (m_defaultHost!=null){
				return m_defaultHost;
			} else {
				return host;
			}
		}
		return host;
	}

	/**
	 *
	 * @return excludeParamPattern
	 */
	protected String getExcludeParamPattern() {
		return m_excludeParamPattern;
	}
}
