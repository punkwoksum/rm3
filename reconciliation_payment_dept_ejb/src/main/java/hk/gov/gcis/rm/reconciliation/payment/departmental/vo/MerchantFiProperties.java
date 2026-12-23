package hk.gov.gcis.rm.reconciliation.payment.departmental.vo;

import hk.gov.gcis.rm.common.utils.StringUtils;
import hk.gov.gcis.rm.reconciliation.payment.departmental.appserver.AppPropertyNames;

import java.io.Serial;
import java.io.Serializable;
import java.text.MessageFormat;
import java.util.Properties;

/**
 * The Class MerchantFiProperties.
 */
public class MerchantFiProperties implements Serializable {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = 8403435600959621012L;

	/** The payment method code. */
	private String paymentMethodCode;

	/** The FI code. */
	private String fiCode;

	/** The file root path. */
	private String fileRootPath;

	/** The working directory. */
	private String workingDir;

	/** The import directory. */
	private String importDir;

	/** The error directory. */
	private String errorDir;

	/** The temporary directory. */
	private String tempDir;

	/** The encrypted FI file format. */
	private String encFiFileFormat;

	/** The decrypted FI file format. */
	private String decFiFileFormat;

	/** The additional file format array. */
	private String[] additionalFileFormatArray;

	/** The FI file handler. */
	private String fiFileHandler;

	/** The FI file download. */
	private boolean fiFileDownload = true;

	/** The FI file import. */
	private boolean fiFileImport = true;

	/**
	 * Instantiates a new merchant FI properties.
	 *
	 * @param runtimeProperties the runtime properties
	 * @param paymentMethodCode the payment method code
	 * @param fiCode the FI code
	 */
	public MerchantFiProperties(Properties runtimeProperties,
			String paymentMethodCode, String fiCode) {
		this.paymentMethodCode = paymentMethodCode;
		this.fiCode = fiCode;

		this.fiFileHandler = getProperty(runtimeProperties,
				AppPropertyNames.FI_FILE_HANDLER_PROPERTY, paymentMethodCode,
				fiCode);

		this.fileRootPath = getProperty(runtimeProperties,
				AppPropertyNames.FI_FILE_ROOT_PATH_PROPERTY, paymentMethodCode,
				fiCode);

		this.workingDir = getProperty(runtimeProperties,
				AppPropertyNames.FI_WORKING_DIR_PROPERTY, paymentMethodCode,
				fiCode);

		this.importDir = getProperty(runtimeProperties,
				AppPropertyNames.FI_IMPORTED_DIR_PROPERTY, paymentMethodCode,
				fiCode);

		this.errorDir = getProperty(runtimeProperties,
				AppPropertyNames.FI_ERROR_DIR_PROPERTY, paymentMethodCode,
				fiCode);

		this.tempDir = getProperty(runtimeProperties,
				AppPropertyNames.FI_TEMP_DIR_PROPERTY, paymentMethodCode,
				fiCode);

		this.encFiFileFormat = getProperty(runtimeProperties,
				AppPropertyNames.FI_ENCRYPTED_FI_FILE_FORMAT_PROPERTY,
				paymentMethodCode, fiCode);

		this.decFiFileFormat = getProperty(runtimeProperties,
				AppPropertyNames.FI_DECRYPTED_FI_FILE_FORMAT_PROPERTY,
				paymentMethodCode, fiCode);

		String additionalFileFormatList = getProperty(runtimeProperties,
				AppPropertyNames.FI_ADDITIONAL_FILE_FORMAT_LIST_PROPERTY,
				paymentMethodCode, fiCode);
		this.additionalFileFormatArray = StringUtils
				.tokenizedStringToStringArray(additionalFileFormatList, ",");

		this.fiFileDownload = getBooleanProperty(runtimeProperties,
				AppPropertyNames.FI_FILE_DOWNLOAD_FLAG_PROPERTY,
				paymentMethodCode, fiCode);

		this.fiFileImport = getBooleanProperty(runtimeProperties,
				AppPropertyNames.FI_FILE_IMPORT_FLAG_PROPERTY,
				paymentMethodCode, fiCode);

	}

	/**
	 * Gets the boolean property.
	 *
	 * @param properties the properties
	 * @param key the key
	 * @param paymentMtdCode the payment method code
	 * @param fiCode the FI code
	 * @return the boolean property
	 */
	protected boolean getBooleanProperty(Properties properties, String key,
			String paymentMtdCode, String fiCode) {
		boolean returnValue = false;
		String realKey = replaceFiPropertyKey(key, paymentMtdCode, fiCode);
		String value = properties.getProperty(realKey, "true");
		if (value != null) {
			if (value.trim().equalsIgnoreCase("true")) {
				returnValue = true;
			}
		}

		return returnValue;
	}

	/**
	 * Gets the property.
	 *
	 * @param properties the properties
	 * @param key the key
	 * @param paymentMtdCode the payment method code
	 * @param fiCode the FI code
	 * @return the property
	 */
	protected String getProperty(Properties properties, String key,
			String paymentMtdCode, String fiCode) {
		String realKey = replaceFiPropertyKey(key, paymentMtdCode, fiCode);
		String returnValue = properties.getProperty(realKey);
		if (returnValue != null) {
			returnValue = returnValue.trim();
		}

		return returnValue;
	}

	/**
	 * Replace FI property key.
	 *
	 * @param propertyKey the property key
	 * @param paymentMtdCode the payment method code
	 * @param fiCode the FI code
	 * @return the string
	 */
	private String replaceFiPropertyKey(String propertyKey,
			String paymentMtdCode, String fiCode) {

		return (new MessageFormat(propertyKey)).format(
				new String[] { fiCode, paymentMtdCode }, new StringBuffer(),
				null).toString();

	}

	/**
	 * Gets the file root path.
	 *
	 * @return the file root path
	 */
	public String getFileRootPath() {
		return fileRootPath;
	}

	/**
	 * Gets the working directory.
	 *
	 * @return the working directory
	 */
	public String getWorkingDir() {
		return workingDir;
	}

	/**
	 * Gets the import directory.
	 *
	 * @return the import directory
	 */
	public String getImportDir() {
		return importDir;
	}

	/**
	 * Gets the error directory.
	 *
	 * @return the error directory
	 */
	public String getErrorDir() {
		return errorDir;
	}

	/**
	 * Gets the temporary directory.
	 *
	 * @return the temporary directory
	 */
	public String getTempDir() {
		if(tempDir ==null|| tempDir.trim().length()==0){
			tempDir = "temp";
		}
		return tempDir;
	}

	/**
	 * Gets the encrypted FI file format.
	 *
	 * @return the encrypted FI file format
	 */
	public String getEncFiFileFormat() {
		return encFiFileFormat;
	}

	/**
	 * Gets the decrypted FI file format.
	 *
	 * @return the decrypted FI file format
	 */
	public String getDecFiFileFormat() {
		return decFiFileFormat;
	}

	/**
	 * Gets the additional file format array.
	 *
	 * @return the additional file format array
	 */
	public String[] getAdditionalFileFormatArray() {
		return additionalFileFormatArray;
	}

	/**
	 * Gets the payment method code.
	 *
	 * @return the payment method code
	 */
	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	/**
	 * Gets the FI code.
	 *
	 * @return the FI code
	 */
	public String getFiCode() {
		return fiCode;
	}

	/**
	 * Checks if is FI file download.
	 *
	 * @return true, if is FI file download
	 */
	public boolean isFiFileDownload() {
		return fiFileDownload;
	}

	/**
	 * Checks if is FI file import.
	 *
	 * @return true, if is FI file import
	 */
	public boolean isFiFileImport() {
		return fiFileImport;
	}

	/**
	 * Gets the FI file handler.
	 *
	 * @return the FI file handler
	 */
	public String getFiFileHandler() {
		return fiFileHandler;
	}

}
