package hk.gov.gcis.rm.reconciliation.payment.departmental.vo;

import java.io.Serial;
import java.util.Properties;

/**
 * Merchant properties for BOCI. 
 * BOCI_EXTRACT_FI_COMMAND_{0}_{1}
 * BOCI_ENC_FI_FILE_FORMAT_{0}_{1}
 * BOCI_DEC_FI_FILE_FORMAT_{0}_{1}
 */
public class MerchantBociProperties extends MerchantFiProperties {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = 8464738838339664505L;

	/** The decrypter command. */
	private String decrypterCommand;

	/** The BOCI encryped FI format. */
	private String bociEncFiFormat;

	/** The BOCI decryped FI format. */
	private String bociDecFiFormat;

	/** The Constant BOCI_EXTRACT_FI_COMMAND_PROPERTY. */
	private final static String BOCI_EXTRACT_FI_COMMAND_PROPERTY = "BOCI_EXTRACT_FI_COMMAND_{0}_{1}";

	/** The Constant BOCI_ENCRYPTED_FI_FILE_FORMAT_PROPERTY. */
	private final static String BOCI_ENCRYPTED_FI_FILE_FORMAT_PROPERTY = "BOCI_ENC_FI_FILE_FORMAT_{0}_{1}";

	/** The Constant BOCI_DECRYPTED_FI_FILE_FORMAT_PROPERTY. */
	private final static String BOCI_DECRYPTED_FI_FILE_FORMAT_PROPERTY = "BOCI_DEC_FI_FILE_FORMAT_{0}_{1}";

	/**
	 * Instantiates a new merchant BOCI properties.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 */
	public MerchantBociProperties(Properties runtimeProperties,
			String paymentMethodCode, String fiCode) {
		super(runtimeProperties, paymentMethodCode, fiCode);
		decrypterCommand = getProperty(runtimeProperties,
				BOCI_EXTRACT_FI_COMMAND_PROPERTY, paymentMethodCode, fiCode);
		bociEncFiFormat = getProperty(runtimeProperties,
				BOCI_ENCRYPTED_FI_FILE_FORMAT_PROPERTY, paymentMethodCode,
				fiCode);
		bociDecFiFormat = getProperty(runtimeProperties,
				BOCI_DECRYPTED_FI_FILE_FORMAT_PROPERTY, paymentMethodCode,
				fiCode);
	}

	/**
	 * Gets the decrypter command.
	 *
	 * @return the decrypter command
	 */
	public String getDecrypterCommand() {
		return decrypterCommand;
	}

	/**
	 * Gets the BOCI encrypted FI format.
	 *
	 * @return the BOCI encrypted FI format
	 */
	public String getBociEncFiFormat() {
		return bociEncFiFormat;
	}

	/**
	 * Gets the BOCI decrypted FI format.
	 *
	 * @return the BOCI decrypted FI format
	 */
	public String getBociDecFiFormat() {
		return bociDecFiFormat;
	}

}
