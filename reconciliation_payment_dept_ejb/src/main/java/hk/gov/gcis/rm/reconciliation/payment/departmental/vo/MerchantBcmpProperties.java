package hk.gov.gcis.rm.reconciliation.payment.departmental.vo;

import java.io.Serial;
import java.util.Properties;

/**
 * Merchant properties for BCMP. 
 * BCMP_EXTRACT_FI_COMMAND_{0}_{1}
 * BCMP_ENC_FI_FILE_FORMAT_{0}_{1}
 * BCMP_DEC_FI_FILE_FORMAT_{0}_{1}
 */
@Deprecated
public class MerchantBcmpProperties extends MerchantFiProperties {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = 8464738838339664505L;

	/** The decrypter command. */
	private String decrypterCommand;

	/** The BCMP encryped FI format. */
	private String bcmpEncFiFormat;

	/** The BCMP decryped FI format. */
	private String bcmpDecFiFormat;

	/** The Constant BCMP_EXTRACT_FI_COMMAND_PROPERTY. */
	private final static String BCMP_EXTRACT_FI_COMMAND_PROPERTY = "BCMP_EXTRACT_FI_COMMAND_{0}_{1}";

	/** The Constant BCMP_ENCRYPTED_FI_FILE_FORMAT_PROPERTY. */
	private final static String BCMP_ENCRYPTED_FI_FILE_FORMAT_PROPERTY = "BCMP_ENC_FI_FILE_FORMAT_{0}_{1}";

	/** The Constant BCMP_DECRYPTED_FI_FILE_FORMAT_PROPERTY. */
	private final static String BCMP_DECRYPTED_FI_FILE_FORMAT_PROPERTY = "BCMP_DEC_FI_FILE_FORMAT_{0}_{1}";

	/**
	 * Instantiates a new merchant BCMP properties.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 */
	public MerchantBcmpProperties(Properties runtimeProperties,
			String paymentMethodCode, String fiCode) {
		super(runtimeProperties, paymentMethodCode, fiCode);
		decrypterCommand = getProperty(runtimeProperties,
				BCMP_EXTRACT_FI_COMMAND_PROPERTY, paymentMethodCode, fiCode);
		bcmpEncFiFormat = getProperty(runtimeProperties,
				BCMP_ENCRYPTED_FI_FILE_FORMAT_PROPERTY, paymentMethodCode,
				fiCode);
		bcmpDecFiFormat = getProperty(runtimeProperties,
				BCMP_DECRYPTED_FI_FILE_FORMAT_PROPERTY, paymentMethodCode,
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
	 * Gets the BCMP encrypted FI format.
	 *
	 * @return the BCMP encrypted FI format
	 */
	public String getBcmpEncFiFormat() {
		return bcmpEncFiFormat;
	}

	/**
	 * Gets the BCMP decrypted FI format.
	 *
	 * @return the BCMP decrypted FI format
	 */
	public String getBcmpDecFiFormat() {
		return bcmpDecFiFormat;
	}

}
