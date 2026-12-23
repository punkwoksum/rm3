package hk.gov.gcis.rm.common.webserver.filter;

import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.junit.Assert.assertEquals;

import jakarta.servlet.http.HttpServletRequest;

import org.easymock.EasyMock;
import org.easymock.EasyMockRunner;
import org.easymock.TestSubject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;


@RunWith(EasyMockRunner.class)
public class XSSRequestWrapperTest {

	private static final String ALLOWED_HOSTS="192.168.1.1|ebxml21.egisdctr.gov.hk";
	private static final String DEFAULT_HOST = "ebxml21.egisdctr.gov.hk";

	HttpServletRequest request = EasyMock.createMock(HttpServletRequest.class);

	/**
	 * wrapper with non-null allowedHosts and defaultHost
	 */
	@TestSubject
	XSSRequestWrapper wrapper = new XSSRequestWrapper(request, ALLOWED_HOSTS, DEFAULT_HOST);

	/*
	 * This is the default wrapper with null allowedHosts and defaultHost
	 */
	@TestSubject
	XSSRequestWrapper wrapper0 = new XSSRequestWrapper(request);

	@Before
	public void setUp() throws Exception {
	}

	/**
	 * serverName matchs allowedHosts, expect as is
	 */
	@Test
	public void testGetServerNameAllowed() {
		String hostName = "192.168.1.1";
		expect(request.getServerName()).andReturn(hostName);
		replay(request);
		assertEquals(hostName, wrapper.getServerName());
	}

	/**
	 * when the serverName is not allowed, expect defaultHost
	 */
	@Test
	public void testGetServerNameDenied() {
		String hostName = "someevilhost.com";
		expect(request.getServerName()).andReturn(hostName);
		replay(request);
		assertEquals(DEFAULT_HOST, wrapper.getServerName());
	}

	/**
	 * when allowedHosts is null, expect the result to be the same as the input
	 */
	@Test
	public void testGetSertverNameNull() {
		String hostName = "someevilhost.com";
		expect(request.getServerName()).andReturn(hostName);
		replay(request);
		assertEquals(hostName, wrapper0.getServerName());
	}
}
