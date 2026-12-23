package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;

import java.io.File;
import java.util.ArrayList;
import java.util.Properties;

import jakarta.transaction.UserTransaction;

/**
 * Default FI file handler.
 */
public class DefaultFiFileHandler extends FiFileHandler {

	/** The prop. */
	MerchantFiProperties prop = null;

	/**
	 * Instantiates a new default FI file handler.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param utx the user transaction object
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 * @throws Exception the exception
	 */
	public DefaultFiFileHandler(Properties runtimeProperties,
			UserTransaction utx, String paymentMethodCode, String fiCode)
			throws Exception {
		super(runtimeProperties, utx, paymentMethodCode, fiCode);
		this.prop = new MerchantFiProperties(runtimeProperties,
				paymentMethodCode, fiCode);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#preprocessWorkingFolder(java.io.File)
	 */
	public boolean preprocessWorkingFolder(File folder) {
		return true;
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getMerchantFiProperties()
	 */
	public MerchantFiProperties getMerchantFiProperties() {
		return prop;
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllDecryptedFileFormatList()
	 */
	public String[] getAllDecryptedFileFormatList() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getDecFiFileFormat());
		return testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileFormatWillBeImportDB()
	 */
	public String[] getAllFiFileFormatWillBeImportDB() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());
		return testFormat.toArray(new String[1]);
	}

	/* (non-Javadoc)
	 * @see fihandler.utils.hk.gov.gcis.rm.reconciliation.payment.departmental.IFiHandler#getAllFiFileRelatedFormat()
	 */
	public String[] getAllFiFileRelatedFormat() {
		ArrayList<String> testFormat = new ArrayList<String>();
		testFormat.add(prop.getEncFiFileFormat());
		testFormat.add(prop.getDecFiFileFormat());

		String[] additionalFileFormatArray = prop
				.getAdditionalFileFormatArray();
		if (additionalFileFormatArray != null) {
			for (int i = 0; i < additionalFileFormatArray.length; i++) {
				testFormat.add(additionalFileFormatArray[i]);
			}
		}
		return testFormat.toArray(new String[1]);
	}
}
