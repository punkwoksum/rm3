package hk.gov.gcis.rm.common.webserver.filter;


import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.reset;
import static org.easymock.EasyMock.verify;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.easymock.EasyMockRunner;
import org.easymock.Mock;
import org.easymock.TestSubject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * @author Shing
 *
 */
@RunWith(EasyMockRunner.class)
public class XFSFilterTest {

	private static Log log = LogFactory.getLog(XFSFilterTest.class);

	@TestSubject
	private XFSFilter m_xfsFilter = new XFSFilter();

	@Mock
	FilterConfig mockConfig;

	@Mock
	ServletContext mockServletContext;

	@Mock
	HttpServletRequest mockReq;

	@Mock
	HttpServletResponse mockResp;

	@Mock
	FilterChain mockChain;

	@Mock
	HttpSession mockSession;

	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
	}

	/**
	 * Test method for
	 * {@link hk.gov.gcis.ss.common.webserver.filter.XFSFilter#getHost(java.lang.String)}.
	 */
	@Test
	public void testGetHost() {
		assertEquals("https", "server1.imm.gov.hk", XFSFilter.getHost("https://server1.imm.gov.hk/pay"));
		assertEquals("http", "server1.imm.gov.hk", XFSFilter.getHost("http://server1.imm.gov.hk/pay"));
		assertEquals("with request parameters", "server1.imm.gov.hk",
				XFSFilter.getHost("http://server1.imm.gov.hk/pay/asd/sadsda/dasdsas.jsp?sadsadsad=sad"));
		assertEquals("trailing slash", "server1.imm.gov.hk", XFSFilter.getHost("https://server1.imm.gov.hk/"));
		assertEquals("no trailing slash", "server1.imm.gov.hk", XFSFilter.getHost("https://server1.imm.gov.hk"));
		assertEquals("with port", "server1.imm.gov.hk", XFSFilter.getHost("https://server1.imm.gov.hk:443/pay"));
	}

	/**
	 * Test method for
	 * {@link hk.gov.gcis.ss.common.webserver.filter.XFSFilter#getPath(java.lang.String)}.
	 */
	@Test
	public void testGetPath() {
		assertEquals("https", "/pay", XFSFilter.getPath("https://server1.imm.gov.hk/pay"));
		assertEquals("http", "/pay", XFSFilter.getPath("http://server1.imm.gov.hk/pay"));
		assertEquals("with request parameters", "/pay/asd/sadsda/dasdsas.jsp?sadsadsad=sad",
				XFSFilter.getPath("http://server1.imm.gov.hk/pay/asd/sadsda/dasdsas.jsp?sadsadsad=sad"));
		assertEquals("trailing slash", "/", XFSFilter.getPath("https://server1.imm.gov.hk/"));
		assertEquals("no trailing slash", "", XFSFilter.getPath("https://server1.imm.gov.hk"));
		assertEquals("https", "/pay", XFSFilter.getPath("https://server1.imm.gov.hk:443/pay"));
	}

	@Test
	public void testParseUrl() {
		// no port
		List<String> expected = Arrays.asList("https://epayment.egisdctr.gov.hk",
				"epayment.egisdctr.gov.hk", null, "/allowed.html?PAYMENT_TOKEN=sadkasdsad");
		List<String> result = XFSFilter
				.parseUrl("https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad");
		log.info("result=" + result);
		assertThat(result, is(expected));

		// port
		expected = Arrays.asList("https://epayment.egisdctr.gov.hk:443", "epayment.egisdctr.gov.hk", ":443", "/allowed.html?PAYMENT_TOKEN=sadkasdsad;jsessionid=asdkasdasd");
		result = XFSFilter
				.parseUrl("https://epayment.egisdctr.gov.hk:443/allowed.html?PAYMENT_TOKEN=sadkasdsad;jsessionid=asdkasdasd");
		assertThat(result, is(expected));
	}

	/**
	 * Testing the {@link XFSFilter#init(FilterConfig)} with all initial parameters
	 * @throws ServletException
	 */
	@Test
	public void testInit() throws ServletException {
		String frameOption = "DENY";
		log.info("testInit()");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_URL_PATTERN)).andReturn("/allowed\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.SAME_ORIGIN_URL_PATTERN)).andReturn("/same-origin\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_REFERER_PATTERN)).andReturn("server1\\.immd\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.LOCAL_HOST_PATTERN)).andReturn("epayment\\.egisdctr\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.DEFAULT_FRAME_OPTION)).andReturn(frameOption);
		if (m_xfsFilter.isInfoEnabled()) {
			expect(mockConfig.getFilterName()).andReturn("XFSFilter");
			expect(mockConfig.getServletContext()).andReturn(mockServletContext);
			expect(mockServletContext.getContextPath()).andReturn("/*.do");
		}
		replay(new Object[] { mockConfig, mockServletContext });

		m_xfsFilter.init(mockConfig);
		verify(new Object[] { mockConfig, mockServletContext });
		assertEquals("default should be the same as init param 'defaultFrameOption'", XFSFilter.FrameOption.valueOf(frameOption), m_xfsFilter.getDefaultFrameOption());
	}

	/**
	 * Testing the {@link XFSFilter#init(FilterConfig)} with defaultFrameOption set to a invalid value
	 * @throws ServletException
	 */
	@Test
	public void testInitInvalidDefaultFrameOption() throws ServletException {
		log.info("testInitInvalidDefaultFrameOption()");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_URL_PATTERN)).andReturn("/allowed\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.SAME_ORIGIN_URL_PATTERN)).andReturn("/same-origin\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_REFERER_PATTERN)).andReturn("server1\\.immd\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.LOCAL_HOST_PATTERN)).andReturn("epayment\\.egisdctr\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.DEFAULT_FRAME_OPTION)).andReturn("SOMETHING");
		if (m_xfsFilter.isWarnEnabled()) {
			expect(mockConfig.getInitParameter(XFSFilter.DEFAULT_FRAME_OPTION)).andReturn("SOMETHING");
		}
		if (m_xfsFilter.isInfoEnabled()) {
			expect(mockConfig.getFilterName()).andReturn("XFSFilter");
			expect(mockConfig.getServletContext()).andReturn(mockServletContext);
			expect(mockServletContext.getContextPath()).andReturn("/*.do");
		}
		replay(new Object[] { mockConfig, mockServletContext });

		m_xfsFilter.init(mockConfig);
		verify(new Object[] { mockConfig, mockServletContext });
		assertEquals("default should be deny", XFSFilter.FrameOption.DENY, m_xfsFilter.getDefaultFrameOption());
	}

	@Test
	public void testInitNone() throws ServletException {
		log.info("testInitNone()");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_URL_PATTERN)).andReturn("/allowed\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.SAME_ORIGIN_URL_PATTERN)).andReturn("/same-origin\\.html.*");
		expect(mockConfig.getInitParameter(XFSFilter.ALLOW_FROM_REFERER_PATTERN)).andReturn("server1\\.immd\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.LOCAL_HOST_PATTERN)).andReturn("epayment\\.egisdctr\\.gov\\.hk");
		expect(mockConfig.getInitParameter(XFSFilter.DEFAULT_FRAME_OPTION)).andReturn("NONE");
		if (m_xfsFilter.isInfoEnabled()) {
			expect(mockConfig.getFilterName()).andReturn("XFSFilter");
			expect(mockConfig.getServletContext()).andReturn(mockServletContext);
			expect(mockServletContext.getContextPath()).andReturn("/*.do");
		}
		replay(new Object[] { mockConfig, mockServletContext });

		m_xfsFilter.init(mockConfig);
		verify(new Object[] { mockConfig, mockServletContext });
		assertEquals("default should be the same as init param 'defaultFrameOption'", XFSFilter.FrameOption.NONE, m_xfsFilter.getDefaultFrameOption());
	}

	@Test
	public void testDoFilter() throws ServletException, IOException {
		log.info("testDoFilter()");
		testInit();

		log.info("allow url matched - referer matched => allow-from ...");
		StringBuffer buffer = new StringBuffer(
				"https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad");
		String referer = "http://server1.immd.gov.hk/paymentReq?TOKEN=assaas";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		expect(mockReq.getSession()).andReturn(mockSession);
		List<String> urlParts = Arrays.asList("http://server1.immd.gov.hk","server1.immd.gov.hk", null, "/paymentReq?TOKEN=assaas");
		mockSession.setAttribute(XFSFilter.FRAME_URL, urlParts);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_ALLOW_FROM + "http://server1.immd.gov.hk");
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS + "server1.immd.gov.hk");
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });


		log.info("allow url matched - referer match localhost - session attribute exists - allow-from session ");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/allowed.html");
		referer = "https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		expect(mockReq.getSession(false)).andReturn(mockSession);
		expect(mockSession.getAttribute(XFSFilter.FRAME_URL)).andReturn(urlParts);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_ALLOW_FROM + "http://server1.immd.gov.hk");
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS + "server1.immd.gov.hk");
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// allow url matched -referer localhost - session attribute not exists
		log.info("allow url matched -referer localhost - session attribute not exists - allow-from localhost, expected deny");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/allowed.html");
		referer = "https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		expect(mockReq.getSession(false)).andReturn(mockSession);
		expect(mockSession.getAttribute(XFSFilter.FRAME_URL)).andReturn(null);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_DENY);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_NONE);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// allow url matched -referer not match - deny
		log.info("allow url matched, referer not match => deny");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/allowed.html");
		referer = "https://epayment1.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_DENY);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_NONE);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// allow url matched -referer null - deny
		log.info("allow url matched -referer null => deny");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/allowed.html");
		referer = null;
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_DENY);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_NONE);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// allow url matched -referer "something wrong" - deny
		log.info("allow url matched -referer 'something wrong' - deny");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/allowed.html");
		referer = "somthing_wrong";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		expect(mockReq.getHeader("referer")).andReturn(referer);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_DENY);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_NONE);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// same-origin url matched
		log.info("same-origin url matched => same-origin");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/same-origin.html?TOKEN=dsadasdas");
		referer = "https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_SAME_ORIGIN);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_SELF);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

		// not match => deny
		log.info("not match => deny");
		reset(new Object[] { mockReq, mockResp, mockChain, mockSession });
		buffer = new StringBuffer("https://epayment.egisdctr.gov.hk/some-url.html?TOKEN=dsadasdas");
		referer = "https://epayment.egisdctr.gov.hk/allowed.html?PAYMENT_TOKEN=sadkasdsad";
		expect(mockReq.getRequestURL()).andReturn(buffer);
		mockResp.setHeader(XFSFilter.X_FRAME_OPTIONS, XFSFilter.XFS_DENY);
		mockResp.setHeader(XFSFilter.CONTENT_SECURITY_POLICY, XFSFilter.CSP_FRAME_ANCESTORS_NONE);
		mockChain.doFilter(mockReq, mockResp);
		replay(new Object[] { mockReq, mockResp, mockChain, mockSession });
		// execute test
		m_xfsFilter.doFilter(mockReq, mockResp, mockChain);
		// verify
		verify(new Object[] { mockReq, mockResp, mockChain, mockSession });

	}
}
