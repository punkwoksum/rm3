package hk.gov.gcis.rm.common.webserver.filter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;

import hk.gov.gcis.rm.common.utils.StringUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

/**
 * Remove those unwanted characters to prevent XSS attack.
 *  
 */

public final class RequestWrapperXSS extends HttpServletRequestWrapper {
	public RequestWrapperXSS(HttpServletRequest servletRequest) {
		super(servletRequest);
	}

	public Object getAttribute(String name) {
		Object attribute = super.getAttribute(name);
		if (attribute == null) {
			return null;
		}
		else if (attribute instanceof java.lang.String string) {
			return StringUtils.stringToHTMLString(string);	
		}
		else {
			return attribute;
		}		
	}
	
	public String getContextPath() {
		String contextPath = super.getContextPath();
		if (contextPath == null) {
			return null;
		}
		return StringUtils.stringToHTMLString(contextPath);
	}
	
	public String getHeader(String name) {
		String value = super.getHeader(name);
		if (value == null)
			return null;
		return StringUtils.stringToHTMLString(value);
	}
	
	public String[] getParameterValues(String parameter) {
		String[] values = super.getParameterValues(parameter);
		if (values == null) {
			return null;
		}
		int count = values.length;
		String[] encodedValues = new String[count];
		for (int i = 0; i < count; i++) {
			encodedValues[i] = StringUtils.stringToHTMLString(values[i]);
		}
		return encodedValues;
	}

	public Enumeration getParameterNames() {
		Enumeration e = super.getParameterNames();
        ArrayList l = new ArrayList();
        while (e.hasMoreElements()) {
            l.add(StringUtils.stringToHTMLString((String)e.nextElement()));
        }
		return Collections.enumeration(l);
	}
	
	public String getParameter(String parameter) {
		
		String value = super.getParameter(parameter);
		if (value == null) {
			return null;
		}
		return StringUtils.stringToHTMLString(value);
	}

	public String getRequestURI() {
		String requestURI = super.getRequestURI();
		if (requestURI == null) {
			return null;
		}
		return StringUtils.stringToHTMLString(requestURI);
	}
	
	public StringBuffer getRequestURL() {
		StringBuffer requestURL = super.getRequestURL();
		if (requestURL == null) {
			return null;
		}
		return new StringBuffer(StringUtils.stringToHTMLString(requestURL.toString()));
	}
	
	public String getQueryString() {
		String queryString = super.getQueryString();
		if (queryString == null) {
			return null;
		}
		return StringUtils.stringToHTMLString(queryString);
	}
}