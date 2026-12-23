package hk.gov.gcis.rm.reconciliation.payment.departmental.utils;

import java.io.File;
import java.io.IOException;
import java.security.SignatureException;

import junit.framework.TestCase;

import org.bouncycastle.openpgp.PGPException;

public class PgpFileTest extends TestCase {

	protected void setUp() throws Exception {
		super.setUp();
	}

 
	public void test() {
		String pgpFile = "C:/work/pgp_test/test1/20140213_P01PAY030.pgp";
		String pgpFileNameFormat = "{0}_{1}.pgp";
		String outputFolder = "C:/work/pgp_test/test1/out/";
		String outputFileNameFormat = "{0}_{1}.TXT";
		String privateKeyFile = "C:/work/pgp_test/test1/egis_test_1_full.asc";
		String signingKeyFile = "C:/work/pgp_test/test1/CEMailBxHKEPSC2015-05-23.asc";
		String password = "test1234";

		PgpFileHandler handler = new PgpFileHandler();
		try {
			File output = handler.decrypt(//
					new File(pgpFile), //
					pgpFileNameFormat, new File(outputFolder), //
					outputFileNameFormat, new File(privateKeyFile),//
					password,//
					new File(signingKeyFile));
			System.out.println("output path:" + output.getCanonicalPath());
			assertNotNull(output.getCanonicalPath());
		} catch (SignatureException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (PGPException e) {
			e.printStackTrace();
			//			}
		}
	}
 
	public void test2() {

		String pgpFile = "C:/work/pgp_test/test2/20140219_010100001.pgp";
		String pgpFileNameFormat = "{0}_{1}.pgp";
		String outputFolder = "C:/work/pgp_test/test2/out/";
		String outputFileNameFormat = "{0}_{1}.TXT";
		String privateKeyFile = "C:/work/pgp_test/test2/uat_egis_test_1_secretkey.asc";
		String signingKeyFile = "C:/work/pgp_test/test2/CEMailBxHKEPSC2015-05-23.asc";
		String password = "egis2007";

		PgpFileHandler handler = new PgpFileHandler();
		try {
			File output = handler.decrypt(//
					new File(pgpFile), //
					pgpFileNameFormat, new File(outputFolder), //
					outputFileNameFormat, new File(privateKeyFile),//
					password,//
					new File(signingKeyFile));
			System.out.println("output path:" + output.getCanonicalPath());
			assertNotNull(output.getCanonicalPath());
		} catch (SignatureException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (PGPException e) {
			e.printStackTrace();
			//			}
		}
	}
	
 
	public void test3() {

		String pgpFile = "C:/work/pgp_test/test2/20140220_010100001.pgp";
		String pgpFileNameFormat = "{0}_{1}.pgp";
		String outputFolder = "C:/work/pgp_test/test2/out/";
		String outputFileNameFormat = "{0}_{1}.TXT";
		String privateKeyFile = "C:/work/pgp_test/test2/uat_egis_test_1_secretkey.asc";
		String signingKeyFile = "C:/work/pgp_test/test2/CEMailBxHKEPSC2015-05-23.asc";
		String password = "egis2007";

		PgpFileHandler handler = new PgpFileHandler();
		try {
			File output = handler.decrypt(//
					new File(pgpFile), //
					pgpFileNameFormat, new File(outputFolder), //
					outputFileNameFormat, new File(privateKeyFile),//
					password,//
					new File(signingKeyFile));
			System.out.println("output path:" + output.getCanonicalPath());
			assertNotNull(output.getCanonicalPath());
		} catch (SignatureException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (PGPException e) {
			e.printStackTrace();
			//			}
		}
	}
	
	public void testUat(){
		String pgpFile = "C:/work/pgp_test/uat_test_20140314/20140310_P01PAY030.pgp";
		String pgpFileNameFormat = "{0}_{1}.pgp";
		String outputFolder = "C:/work/pgp_test/uat_test_20140314/out/";
		String outputFileNameFormat = "{0}_{1}.TXT";
		String privateKeyFile = "C:/work/pgp_test/uat_test_20140314/keys/pps/egis_pps_uat_test.pri.asc";
		String signingKeyFile = "C:/work/pgp_test/uat_test_20140314/keys/pps/egis_pps_uat_test.pub.asc";
		String password = "egis";

		PgpFileHandler handler = new PgpFileHandler();
		try {
			File output = handler.decrypt(//
					new File(pgpFile), //
					pgpFileNameFormat, new File(outputFolder), //
					outputFileNameFormat, new File(privateKeyFile),//
					password,//
					new File(signingKeyFile));
			System.out.println("output path:" + output.getCanonicalPath());
			assertNotNull(output.getCanonicalPath());
		} catch (SignatureException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (PGPException e) {
			e.printStackTrace();
			//			}
		}
	}
}
