package hk.gov.gcis.rm.reconciliation.payment.departmental.vo;

import java.io.Serial;
import java.io.Serializable;

/**
 * The Class MerchantProperties.
 */
public class MerchantProperties implements Serializable {

	/** The Constant serialVersionUID. */
	@Serial
	private static final long serialVersionUID = 1L;

	/** The wss auth type. */
	private String wssAuthType;

	/** The wss user. */
	private String wssUser;

	/** The friendly key alias. */
	private String friendlyKeyAlias;

	/** The trust key alias. */
	private String trustKeyAlias;

	/** The sender application identity. */
	private String senderAppID;

	/** The sender application type. */
	private String senderAppType;

	/** The recipient application identity. */
	private String recipientAppID;

	/** The recipient application type. */
	private String recipientAppType;

	/** The private key path. */
	private String privateKeyPath;

	/** The private key pass phase identity. */
	private String privateKeyPassphraseId;

	/** The private key password in database. */
	private String privateKeyPasswordInDB;

	/** The public key certificate path. */
	private String publicKeyCertPath;

	/**
	 * Gets the wss auth type.
	 *
	 * @return the wss auth type
	 */
	public String getWssAuthType() {
		return wssAuthType;
	}

	/**
	 * Gets the wss user.
	 *
	 * @return the wss user
	 */
	public String getWssUser() {
		return wssUser;
	}

	/**
	 * Gets the friendly key alias.
	 *
	 * @return the friendly key alias
	 */
	public String getFriendlyKeyAlias() {
		return friendlyKeyAlias;
	}

	/**
	 * Gets the trust key alias.
	 *
	 * @return the trust key alias
	 */
	public String getTrustKeyAlias() {
		return trustKeyAlias;
	}

	/**
	 * Gets the sender application identity.
	 *
	 * @return the sender application identity
	 */
	public String getSenderAppID() {
		return senderAppID;
	}

	/**
	 * Gets the sender application type.
	 *
	 * @return the sender application type
	 */
	public String getSenderAppType() {
		return senderAppType;
	}

	/**
	 * Gets the recipient application identity.
	 *
	 * @return the recipient application identity
	 */
	public String getRecipientAppID() {
		return recipientAppID;
	}

	/**
	 * Gets the recipient application type.
	 *
	 * @return the recipient application type
	 */
	public String getRecipientAppType() {
		return recipientAppType;
	}

	/**
	 * Sets the wss auth type.
	 *
	 * @param wssAuthType the new wss auth type
	 */
	public void setWssAuthType(String wssAuthType) {
		this.wssAuthType = wssAuthType;
	}

	/**
	 * Sets the wss user.
	 *
	 * @param wssUser the new wss user
	 */
	public void setWssUser(String wssUser) {
		this.wssUser = wssUser;
	}

	/**
	 * Sets the friendly key alias.
	 *
	 * @param friendlyKeyAlias the new friendly key alias
	 */
	public void setFriendlyKeyAlias(String friendlyKeyAlias) {
		this.friendlyKeyAlias = friendlyKeyAlias;
	}

	/**
	 * Sets the trust key alias.
	 *
	 * @param trustKeyAlias the new trust key alias
	 */
	public void setTrustKeyAlias(String trustKeyAlias) {
		this.trustKeyAlias = trustKeyAlias;
	}

	/**
	 * Sets the sender app identity.
	 *
	 * @param senderAppID the new sender app identity
	 */
	public void setSenderAppID(String senderAppID) {
		this.senderAppID = senderAppID;
	}

	/**
	 * Sets the sender application type.
	 *
	 * @param senderAppType the new sender application type
	 */
	public void setSenderAppType(String senderAppType) {
		this.senderAppType = senderAppType;
	}

	/**
	 * Sets the recipient application identity.
	 *
	 * @param recipientAppID the new recipient application identity
	 */
	public void setRecipientAppID(String recipientAppID) {
		this.recipientAppID = recipientAppID;
	}

	/**
	 * Sets the recipient application type.
	 *
	 * @param recipientAppType the new recipient application type
	 */
	public void setRecipientAppType(String recipientAppType) {
		this.recipientAppType = recipientAppType;
	}

	/**
	 * Gets the private key path.
	 *
	 * @return the private key path
	 */
	public String getPrivateKeyPath() {
		return privateKeyPath;
	}

	/**
	 * Gets the private key pass phase identity.
	 *
	 * @return the private key pass phase identity
	 */
	public String getPrivateKeyPassphraseId() {
		return privateKeyPassphraseId;
	}

	/**
	 * Sets the private key path.
	 *
	 * @param privateKeyPath the new private key path
	 */
	public void setPrivateKeyPath(String privateKeyPath) {
		this.privateKeyPath = privateKeyPath;
	}

	/**
	 * Sets the private key pass phase identity.
	 *
	 * @param privateKeyPassphraseId the new private key pass phase identity
	 */
	public void setPrivateKeyPassphraseId(String privateKeyPassphraseId) {
		this.privateKeyPassphraseId = privateKeyPassphraseId;
	}

	/**
	 * Gets the private key password in database.
	 *
	 * @return the private key password in database
	 */
	public String getPrivateKeyPasswordInDB() {
		return privateKeyPasswordInDB;
	}

	/**
	 * Sets the private key password in database.
	 *
	 * @param privateKeyPasswordInDB the new private key password in database
	 */
	public void setPrivateKeyPasswordInDB(String privateKeyPasswordInDB) {
		this.privateKeyPasswordInDB = privateKeyPasswordInDB;
	}

	/**
	 * Gets the public key certificate path.
	 *
	 * @return the public key certificate path
	 */
	public String getPublicKeyCertPath() {
		return publicKeyCertPath;
	}

	/**
	 * Sets the public key certificate path.
	 *
	 * @param publicKeyCertPath the new public key certificate path
	 */
	public void setPublicKeyCertPath(String publicKeyCertPath) {
		this.publicKeyCertPath = publicKeyCertPath;
	}

}
