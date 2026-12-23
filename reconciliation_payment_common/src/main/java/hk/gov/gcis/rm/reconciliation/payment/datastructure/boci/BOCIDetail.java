/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong 
 * Tester: Guang Li
 *
 * Creation Date: 2007/06/01 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure.boci;

import java.util.Date;
import hk.gov.gcis.rm.reconciliation.payment.exception.InvalidFileFormatException;
import hk.gov.gcis.rm.reconciliation.payment.exception.ParseException;
import hk.gov.gcis.rm.reconciliation.payment.utils.parser.FileParserHelper;

/**
 * Data structure to hold BOCI recon file detail.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.3  2011/08/26 05:41:08  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.1.2.1  2007/06/15 11:10:20  stanley
 * <br/>BOC credit card impl.
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class BOCIDetail {

	/**
	 * BOCI detail section code
	 */
	public static final String DETAIL = "01"; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI record ID field length
	 */
	public static final int RECORD_ID_LENGTH = 2; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI organization field length
	 */
	public static final int ORGANIZATION_LENGTH = 3; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI merchant ID field length
	 */
	public static final int MERCHANT_ID_LENGTH = 9; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI batch number field length
	 */
	public static final int BATCH_NO_LENGTH = 5; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI settlement date field length
	 */
	public static final int SETTLEMENT_DATE_LENGTH = 8; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI reference number field length
	 */
	public static final int REF_NO_LENGTH = 12; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI transaction amount field length
	 */
	public static final int TRAN_AMOUNT_LENGTH = 14; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI card category field length
	 */
	public static final int CARD_CATEGORY_LENGTH = 1; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI approval code field length
	 */
	public static final int APPROVAL_CODE_LENGTH = 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI account num prefix field length
	 */
	public static final int ACC_NO_PREFIX_LENGTH = 6; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI XID field length
	 */
	public static final int XID_LENGTH = 34; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI ECI field length
	 */
	public static final int ECI_LENGTH = 3; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI Reserved field length
	 */
	public static final int RESERVED_LENGTH = 3; //$IGN_Always_define_constants_in_an_interface$<Working as intended>

	/**
	 * BOCI detail section length
	 */
	public static final int DETAIL_LENGTH = RECORD_ID_LENGTH + //$IGN_Always_define_constants_in_an_interface$<Working as intended>
			ORGANIZATION_LENGTH + MERCHANT_ID_LENGTH + BATCH_NO_LENGTH
			+ SETTLEMENT_DATE_LENGTH + REF_NO_LENGTH + TRAN_AMOUNT_LENGTH
			+ CARD_CATEGORY_LENGTH + APPROVAL_CODE_LENGTH
			+ ACC_NO_PREFIX_LENGTH + XID_LENGTH + ECI_LENGTH + RESERVED_LENGTH;

	/**
	 * BOCI record ID
	 */
	private String recordID;

	/**
	 * BOCI organization
	 */
	private String organization;

	/**
	 * BOCI merchant Number
	 */
	private String merchantID;

	/**
	 * BOCI batch Number
	 */
	private String batchNumber;

	/**
	 * BOCI settlementDate
	 */
	private Date settlementDate;

	/**
	 * BOCI reference Number
	 */
	private String referenceNumber;

	/**
	 * BOCI transaction amount
	 */
	private int tranAmount;

	/**
	 * BOCI card Category
	 */
	private String cardCategory;

	/**
	 * BOCI approval Code
	 */
	private String approvalCode;

	/**
	 * BOCI accountNumPrefix
	 */
	private String accountNumPrefix;

	/**
	 * BOCI xid
	 */
	private String xid;

	/**
	 * BOCI ECI
	 */
	private String eci;

	/**
	 * BOCI Reserved
	 */
	private String reserved;

	/**
	 * Retrieve BOCI detail. 
	 * 
	 * @param line BOCI detail line
	 *
	 * @return BOCI detail object is returned.
	 * @throws InvalidFileFormatException Occurs when file format is invalid.
	 */
	public static BOCIDetail getBOCIDetail(String line)
			throws InvalidFileFormatException {

		if (line != null && line.length() != DETAIL_LENGTH) {
			throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
					"Detail should be " + DETAIL_LENGTH + " bytes in length");
		} else {
			try {
				FileParserHelper parser = new FileParserHelper();
				parser.initialize(line);

				BOCIDetail d1 = new BOCIDetail();
				d1.setRecordID(parser.parseString(RECORD_ID_LENGTH));
				d1.setOrganization(parser.parseString(ORGANIZATION_LENGTH));
				d1.setMerchantID(parser.parseString(MERCHANT_ID_LENGTH));
				d1.setBatchNumber(parser.parseString(BATCH_NO_LENGTH));
				d1.setSettlementDate(parser.parseDate(SETTLEMENT_DATE_LENGTH));
				d1.setReferenceNumber(parser.parseString(REF_NO_LENGTH));
				d1.setTranAmount(parser.parseInt(TRAN_AMOUNT_LENGTH));
				d1.setCardCategory(parser.parseString(CARD_CATEGORY_LENGTH));
				d1.setApprovalCode(parser.parseString(APPROVAL_CODE_LENGTH));
				d1.setAccountNumPrefix(parser.parseString(ACC_NO_PREFIX_LENGTH));
				d1.setXID(parser.parseString(XID_LENGTH));
				d1.setECI(parser.parseString(ECI_LENGTH));
				d1.setReserved(parser.parseString(RESERVED_LENGTH));
				return d1;

			} catch (ParseException pe) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"Parsing exception in Detail", pe);
			} catch (Exception e) {
				throw new InvalidFileFormatException( //$IGN_Avoid_instantiation_of_class_with_only_static_members$<Working as intended>
						"General exception in Detail", e);
			}
		}
	}
	
	/**
	 * Retrieve the record ID.
	 * @return Record ID is returned.
	 */
	public String getRecordID() {
		return this.recordID;
	}
	
	/**
	 * Set the record ID.
	 * @param recordID Record ID to set.
	 */
	public void setRecordID(String recordID) {
		this.recordID = recordID;
	}
	
	/**
	 * Retrieve the organization.
	 * @return Organization is returned.
	 */
	public String getOrganization() {
		return this.organization;
	}
	
	/**
	 * Set the organization.
	 * @param organization Organization to set.
	 */
	public void setOrganization(String organization) {
		this.organization = organization;
	}
	
	/**
	 * Retrieve the merchant ID.
	 * @return Merchant ID is returned.
	 */
	public String getMerchantID() {
		return this.merchantID;
	}
	
	/**
	 * Set the merchant ID.
	 * @param merchantID Merchant ID to set.
	 */
	public void setMerchantID(String merchantID) {
		this.merchantID = merchantID;
	}
	
	/**
	 * Retrieve the batch number.
	 * @return Batch number is returned.
	 */
	public String getBatchNumber() {
		return this.batchNumber;
	}

	/**
	 * Set the batch number.
	 * @param batchNumber Batch number to set.
	 */
	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}

	/**
	 * Retrieve the settlement date.
	 * @return Settlement date is returned.
	 */
	public Date getSettlementDate() {
		return this.settlementDate;
	}

	/**
	 * Set the settlement date.
	 * @param settlementDate Settlement date to set.
	 */
	public void setSettlementDate(Date settlementDate) {
		this.settlementDate = settlementDate;
	}

	/**
	 * Retrieve the reference number.
	 * @return Reference number is returned.
	 */
	public String getReferenceNumber() {
		return this.referenceNumber;
	}

	/**
	 * Set the reference number.
	 * @param referenceNumber Reference number to set.
	 */
	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	/**
	 * Retrieve the transaction amount.
	 * @return Transaction amount is returned.
	 */
	public int getTranAmount() {
		return this.tranAmount;
	}

	/**
	 * Set the transaction amount.
	 * @param amount Transaction amount to set.
	 */
	public void setTranAmount(int amount) {
		this.tranAmount = amount;
	}

	/**
	 * Retrieve the card category.
	 * @return Card category is returned.
	 */
	public String getCardCategory() {
		return this.cardCategory;
	}

	/**
	 * Set the card category.
	 * @param catergory Card category to set.
	 */
	public void setCardCategory(String catergory) {
		this.cardCategory = catergory;
	}

	/**
	 * Retrieve the approval code.
	 * @return Approval code is returned.
	 */
	public String getApprovalCode() {
		return this.approvalCode;
	}

	/**
	 * Set the approval code.
	 * @param code Approval code to set.
	 */
	public void setApprovalCode(String code) {
		this.approvalCode = code;
	}

	/**
	 * Retrieve the account number prefix.
	 * @return Account number prefix is returned.
	 */
	public String getAccountNumPrefix() {
		return this.accountNumPrefix;
	}

	/**
	 * Set the account number prefix.
	 * @param prefix Account number prefix to set.
	 */
	public void setAccountNumPrefix(String prefix) {
		this.accountNumPrefix = prefix;
	}

	/**
	 * Retrieve the XID.
	 * @return XID is returned.
	 */
	public String getXID() {
		return this.xid;
	}

	/**
	 * Set the XID.
	 * @param xid XID to set.
	 */
	public void setXID(String xid) {
		this.xid = xid;
	}

	/**
	 * Retrieve the ECI.
	 * @return ECI is returned.
	 */
	public String getECI() {
		return this.eci;
	}
	
	/**
	 * Set the ECI.
	 * @param eci ECI to set.
	 */
	public void setECI(String eci) {
		this.eci = eci;
	}

	/**
	 * Retrieve the reserved detail.
	 * @return Reserved detail is returned.
	 */
	public String getReserved() {
		return reserved;
	}

	/**
	 * Set the reserved detail.
	 * @param reserved Reserved detail to set.
	 */
	public void setReserved(String reserved) {
		this.reserved = reserved;
	}
}
