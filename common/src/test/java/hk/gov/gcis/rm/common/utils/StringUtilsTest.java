package hk.gov.gcis.rm.common.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;


public class StringUtilsTest {

	@Before
	public void setUp() throws Exception {
	}

	@Test
	public void testCheckPath() {
		assertFalse("path=null and pattern=null => false", StringUtils.checkPath(null, null));
		assertFalse("path=null and pattern='' => false", StringUtils.checkPath(null, ""));
		assertFalse("path='' and pattern=null => false", StringUtils.checkPath("", null));
		assertFalse("not matched => false", StringUtils.checkPath("/etc/host", "^/var/.*"));
		assertTrue("not matched => false", StringUtils.checkPath("/etc/host", "^/etc/.*"));
		assertFalse("matched but contains .. => false", StringUtils.checkPath("/etc/../var/log/secure", "^/etc/.*"));
	}
}
