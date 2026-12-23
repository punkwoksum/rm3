package hk.gov.gcis.rm.common.webserver.filter;

import static org.easymock.EasyMock.expect;
import static org.powermock.api.easymock.PowerMock.expectNew;
import static org.powermock.api.easymock.PowerMock.replay;
import static org.powermock.api.easymock.PowerMock.verify;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.easymock.Mock;
import org.easymock.TestSubject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.modules.junit4.PowerMockRunner;

/**
 * @author Shing
 *
 */
@RunWith(PowerMockRunner.class)
public class XSSFilterTest {

	private static final String EXCLUDE_URL = "/allowed\\.html.*";
	private static final String EXCLUDE_PARAM = "aaaa";

	private static Log log = LogFactory.getLog(XSSFilterTest.class);

	@TestSubject
	private XSSFilter filter = new XSSFilter();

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

	@Mock
	XSSRequestWrapper mockWrapper;

	@Before
	public void setUp() throws Exception {
	}

	/**
	 * test on {@link XSSFilter#init()} when init parameters are set
	 * @throws ServletException
	 */
	@Test
	public void testInit() throws ServletException {
		//		expect(mockConfig.getInitParameter(EXCLUDE_URL_PATTERN)).andReturn(EXCLUDE_URL);
		//		expect(mockConfig.getInitParameter(EXCLUDE_PARAM_PATTERN)).andReturn(EXCLUDE_PARAM);
		if (filter.isInfoEnabled()) {
			expect(mockConfig.getFilterName()).andReturn("XSSFilter");
			expect(mockConfig.getServletContext()).andReturn(mockServletContext);
			expect(mockServletContext.getContextPath()).andReturn("/*.do");
		}
		replay(new Object[] { mockConfig, mockServletContext });

		filter.init(mockConfig);

		verify(new Object[] { mockConfig, mockServletContext });
		//		assertEquals(EXCLUDE_URL, filter.getExcludeUrlPattern());
		//		assertEquals(EXCLUDE_PARAM, filter.getExcludeParamPattern());
	}

	/**
	 * test on {@link XSSFilter#init()} when both init parameters are not set
	 * @throws ServletException
	 */
	@Test
	public void testInitDefault() throws ServletException {
		//		expect(mockConfig.getInitParameter(EXCLUDE_URL_PATTERN)).andReturn(null);
		//		expect(mockConfig.getInitParameter(EXCLUDE_PARAM_PATTERN)).andReturn(null);
		if (filter.isInfoEnabled()) {
			expect(mockConfig.getFilterName()).andReturn("XSSFilter");
			expect(mockConfig.getServletContext()).andReturn(mockServletContext);
			expect(mockServletContext.getContextPath()).andReturn("/*.do");
		}
		replay(new Object[] { mockConfig, mockServletContext });

		filter.init(mockConfig);

		verify(new Object[] { mockConfig, mockServletContext });
		//		assertNull(filter.getExcludeUrlPattern());
		//		assertNull(filter.getExcludeParamPattern());
	}

	/**
	 * test on {@link XSSFilter#doFilter(HttpServletRequest,HttpServletResponse)} when the requestURI does not match the EXCLUDE_URL_PATTERN
	 * @throws Exception
	 */
	@Test
	public void testDoFilterExcludeUrlNotMatched() throws Exception {
		log.info("testDoFilter()");
		testInit();

		expect(mockReq.getRequestURI()).andReturn("aaa");
		expectNew(XSSRequestWrapper.class, new Class[] {HttpServletRequest.class}, mockReq).andReturn(mockWrapper);
		mockChain.doFilter( mockWrapper, mockResp);

		replay(mockWrapper, XSSRequestWrapper.class);
		filter.doFilter(mockReq, mockResp, mockChain);
	}

	/**
	 * test on {@link XSSFilter#doFilter(HttpServletRequest,HttpServletResponse)} when the requestURI matchs the EXCLUDE_URL_PATTERN
	 * @throws Exception
	 */
	@Test
	public void testDoFilterExcludeUrlMatched() throws Exception {
		log.info("testDoFilter()");
		testInit();

		expect(mockReq.getRequestURI()).andReturn(EXCLUDE_URL);
		// expectNew(XSSRequestWrapper.class, new Class[] {HttpServletRequest.class, String.class}, mockReq, EXCLUDE_PARAM).andReturn(mockWrapper);
		mockChain.doFilter( mockWrapper, mockResp);

		replay(mockWrapper, XSSRequestWrapper.class);
		filter.doFilter(mockReq, mockResp, mockChain);
	}

	/**
	 * test on {@link XSSFilter#doFilter(HttpServletRequest,HttpServletResponse)} when the requestURI is null
	 * @throws Exception
	 */
	@Test
	public void testDoFilterNullRequestUri() throws Exception {
		log.info("testDoFilter()");
		testInit();

		expect(mockReq.getRequestURI()).andReturn(null);
		expectNew(XSSRequestWrapper.class, new Class[] {HttpServletRequest.class}, mockReq).andReturn(mockWrapper);
		mockChain.doFilter( mockWrapper, mockResp);

		replay(mockWrapper, XSSRequestWrapper.class);
		filter.doFilter(mockReq, mockResp, mockChain);
	}

}
