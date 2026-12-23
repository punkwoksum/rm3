/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.webserver.servlet;

//import Java standard package(s) -- BEGIN
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * This Servlet Filter sets the character encoding of the request.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2011/08/29 03:24:59  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.4  2006/06/30 04:23:09  alexis
 * <br/>Revise javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/28 04:16:00  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 10:20:16  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>Revision 1.4  2006/05/17 12:57:57  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
@WebFilter(value={"/*"}, initParams={@WebInitParam(name="encoding", value="UTF-8")})
public class RequestEncodingFilter extends EnvPropertiesBase implements Filter {
	// public constant(s) -- BEGIN
	// public constant(s) -- END

	// public data member(s) -- BEGIN
	// public data member(s) -- END

	// public method(s) -- BEGIN

	/**
	 * This method is to filter request encoding
	 *
	 * @param servletRequest
	 *            HTTP request we are processing
	 * @param servletResponse
	 *            HTTP response we are processing
	 * @param filterChain
	 *            filter chain
	 * @exception IOException
	 *                throws if IO exception occurred
	 * @exception ServletException
	 *                throws if servlet exception
	 */
	public void doFilter(ServletRequest servletRequest,
			ServletResponse servletResponse, FilterChain filterChain)
			throws IOException, ServletException {
		try {
			if (servletRequest.getCharacterEncoding() == null) {
				servletRequest.setCharacterEncoding(encoding);
			}
			servletRequest.setCharacterEncoding("UTF-8");
		} catch (UnsupportedEncodingException usEx) {
			logError("Error in doFilter :", usEx);
			throw new ServletException(usEx);
		}
		filterChain.doFilter(servletRequest, servletResponse);
	}

	/**
	 * This method is to perform initialization.
	 *
	 * @param filterConfig
	 *            filter configuration
	 * @exception ServletException
	 *                throws if servlet exception
	 */
	public void init(FilterConfig filterConfig) throws ServletException {

		config = filterConfig;
		encoding = config.getInitParameter("encoding");
		if (encoding == null)
			encoding = "UTF-8";
	}

	/**
	 * This method is to destroy filter
	 */
	public void destroy() {
	}

	// public method(s) -- END

	// protected constant(s) -- BEGIN
	// protected constant(s) -- END

	// protected method(s) -- BEGIN
	// protected method(s) -- END

	// private method(s) -- BEGIN
	// private method(s) -- END

	// private data member(s) -- BEGIN
	/**
	 * Filter configuration
	 */
	private FilterConfig config;

	/**
	 * Encoding
	 */
	private String encoding;

	// private data member(s) -- END

	// private constant(s) -- BEGIN
	// private constant(s) -- END

}