package hk.gov.gcis.rm.reconciliation.payment.departmental.vo;

import java.io.Serial;
import java.util.Properties;

/**
 * PGP_ENC_FILE_FORMAT_{0}_{1}  
 * PGP_DEC_FILE_FORMAT_{0}_{1}.
 */
public class MerchantFiPgpProperties extends MerchantFiProperties {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = 5824406770703147355L;

	/** The Constant FI_FILE_PGP_ENC_FILE_FORMAT_PROPERTY. */
	private final static String FI_FILE_PGP_ENC_FILE_FORMAT_PROPERTY = "PGP_ENC_FILE_FORMAT_{0}_{1}";

	/** The Constant FI_FILE_PGP_DEC_FILE_FORMAT_PROPERTY. */
	private final static String FI_FILE_PGP_DEC_FILE_FORMAT_PROPERTY = "PGP_DEC_FILE_FORMAT_{0}_{1}";

	/** The PGP encrypted file format. */
	private final String pgpEncFileFormat;

	/** The PGP decrypted file format. */
	private final String pgpDecFileFormat;

	/**
	 * Instantiates a new merchant FI PGP properties.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 */
	public MerchantFiPgpProperties(Properties runtimeProperties,
			String paymentMethodCode, String fiCode) {
		super(runtimeProperties, paymentMethodCode, fiCode);

		pgpEncFileFormat = getProperty(runtimeProperties,
				FI_FILE_PGP_ENC_FILE_FORMAT_PROPERTY, paymentMethodCode, fiCode);
		pgpDecFileFormat = getProperty(runtimeProperties,
				FI_FILE_PGP_DEC_FILE_FORMAT_PROPERTY, paymentMethodCode, fiCode);

	}

	/**
	 * Gets the PGP encrypted file format.
	 *
	 * @return the PGP encrypted file format
	 */
	public String getPgpEncFileFormat() {
		return pgpEncFileFormat;
	}

	/**
	 * Gets the PGP decrypted file format.
	 *
	 * @return the PGP decrypted file format
	 */
	public String getPgpDecFileFormat() {
		return pgpDecFileFormat;
	}

}
