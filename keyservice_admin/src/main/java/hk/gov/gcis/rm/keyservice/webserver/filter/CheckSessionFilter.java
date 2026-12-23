/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.webserver.filter;

//import Java standard package(s) -- BEGIN
import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * This filter checks whether the session had timeout.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/02/27 08:58:36  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/01/28 12:35:13  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@WebFilter(value={"*.jsf"}, initParams={@WebInitParam(name="errorPage", value="/index.jsp")})
public class CheckSessionFilter extends EnvPropertiesBase implements Filter {
  //public constant(s) -- BEGIN
  public final static String INIT_PARM_URL_ERROR_PAGE = "errorPage";
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Initialize the instance variables.
   *
   * @param filterConfig FilterConfig containing initialization parameters.
   *
   * @throws ServletException
   */
  public void init(FilterConfig filterConfig) throws ServletException {
    m_config = filterConfig;

    m_errorPageURL = m_config.getInitParameter(INIT_PARM_URL_ERROR_PAGE);
  }

  /**
   * This method is to perform filtering.
   *
   * @param servletRequest Servlet request
   * @param servletResponse Servlet response
   * @param filterChain Filter chain
   *
   * @throws IOException
   * @throws ServletException
   */
  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) servletRequest;
    HttpServletResponse response = (HttpServletResponse) servletResponse;

    HttpSession session = request.getSession(false);

    if (session == null) {
      String url = response.encodeRedirectURL(request.getContextPath() + m_errorPageURL);
      response.sendRedirect(url);
    } else
      filterChain.doFilter(servletRequest, servletResponse);
  }

  /**
   * This method is to destroy filter
   */
  public void destroy() {}
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private FilterConfig m_config;

  private String m_errorPageURL = "";
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
