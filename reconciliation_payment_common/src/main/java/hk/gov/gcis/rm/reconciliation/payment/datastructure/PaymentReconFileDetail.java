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
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Data structure to hold payment recon file details.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * 
 * <br/>Revision 1.8  2022/06/23 07:35:30  alvis ching
 * <br/>Add fields for BCSP parser
 * <br/>
 * <br/>Revision 1.7  2022/01/07 07:35:30  alvis ching
 * <br/>Add proxy id, govt service name,fps participant code fields for BCFP parser
 * <br/>
 * <br/>Revision 1.7  2006/11/07 07:35:30  alexis
 * <br/>Add card category, BIN, ECI fields for SCB parser
 * <br/>
 * <br/>Revision 1.6  2006/10/19 07:38:13  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/10/13 06:49:34  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/11 11:33:39  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/08 05:44:26  alexis
 * <br/>Revise Payment Recon Source
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class PaymentReconFileDetail implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long   serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
	//	Generic file details - BEGIN
	private String   fiLinkKey;
	
	private String   fiTraceKey;
	
	private String   txStatus;
	
	private int      txAmount;
	
	private Date     fiTranDt;
	//	Generic file details - END
	
	//	Credit card file details - BEGIN
	private String   cardCategory;
	
	private String   bin;
	
	private String   eci;
	//	Credit card file details - END
	
	//	PPS file details - BEGIN
	//	PPS file details - END
	
	//	BCFP file details - BEGIN
	private String proxyID;
	private String govServiceName;
	private String fpsPartCode;
	//	BCFP file details - END
	
	//	BCSP file details - BEGIN
	private String ldwOperatorCode;
	private String ldwGatewayMerchantId;
	private String ldwOperatorTranId;
	private String ldwTransationType;
	//	BCSP file details - BEGIN	
	/**
	 * Retrieve the financial institution link key.
	 * @return Financial institution link key is returned.
	 */
	public String getFiLinkKey() {
		return fiLinkKey;
	}

	/**
	 * Set the financial institution link key.
	 * @param fiLinkKey Financial institution link key to set.
	 */
	public void setFiLinkKey(String fiLinkKey) {
		this.fiLinkKey = fiLinkKey;
	}

	/**
	 * Retrieve the financial institution trace key.
	 * @return Financial institution trace key is returned.
	 */
	public String getFiTraceKey() {
		return fiTraceKey;
	}

	/**
	 * Set the financial institution trace key.
	 * @param fiTraceKey Financial institution trace key to set.
	 */
	public void setFiTraceKey(String fiTraceKey) {
		this.fiTraceKey = fiTraceKey;
	}

	/**
	 * Retrieve the financial institution transaction date time.
	 * @return Financial institution transaction date time is returned.
	 */
	public Date getFiTranDt() {
		return fiTranDt;
	}

	/**
	 * Set the financial institution transaction date time.
	 * @param fiTranDt Financial institution transaction date time to set.
	 */
	public void setFiTranDt(Date fiTranDt) {
		this.fiTranDt = fiTranDt;
	}

	/**
	 * Retrieve the transaction payment amount.
	 * @return Transaction payment amount is returned.
	 */
	public int getTxAmount() {
		return txAmount;
	}

	/**
	 * Set the transaction payment amount.
	 * @param txAmount Transaction payment amount to set.
	 */
	public void setTxAmount(int txAmount) {
		this.txAmount = txAmount;
	}

	/**
	 * Retrieve the transaction status.
	 * @return Transaction status is returned.
	 */
	public String getTxStatus() {
		return txStatus;
	}

	/**
	 * Set the transaction status.
	 * @param txStatus Transaction status to set.
	 */
	public void setTxStatus(String txStatus) {
		this.txStatus = txStatus;
	}

	
	/**
	 * Retrieve the card category.
	 * @return Card category is returned.
	 */
	public String getCardCategory() {
		return cardCategory;
	}

	/**
	 * Set the card category.
	 * @param cardCategory Card category to set.
	 */
	public void setCardCategory(String cardCategory) {
		this.cardCategory = cardCategory;
	}

	/**
	 * Retrieve the BIN.
	 * @return BIN is returned.
	 */
	public String getBin() {
		return bin;
	}

	/**
	 * Set the BIN.
	 * @param bin BIN to set.
	 */
	public void setBin(String bin) {
		this.bin = bin;
	}
	
	
	/**
	 * Retrieve the ECI.
	 * @return ECI is returned.
	 */
	public String getEci() {
		return eci;
	}

	/**
	 * Set the ECI.
	 * @param eci ECI to set.
	 */
	public void setEci(String eci) {
		this.eci = eci;
	}

	public String getProxyID() {
		return proxyID;
	}

	public void setProxyID(String proxyID) {
		this.proxyID = proxyID;
	}

	public String getGovServiceName() {
		return govServiceName;
	}

	public void setGovServiceName(String govServiceName) {
		this.govServiceName = govServiceName;
	}

	public String getFpsPartCode() {
		return fpsPartCode;
	}

	public void setFpsPartCode(String fpsPartCode) {
		this.fpsPartCode = fpsPartCode;
	}

	public String getLdwOperatorCode() {
		return ldwOperatorCode;
	}

	public void setLdwOperatorCode(String ldwOperatorCode) {
		this.ldwOperatorCode = ldwOperatorCode;
	}

	public String getLdwGatewayMerchantId() {
		return ldwGatewayMerchantId;
	}

	public void setLdwGatewayMerchantId(String ldwGatewayMerchantId) {
		this.ldwGatewayMerchantId = ldwGatewayMerchantId;
	}

	public String getLdwOperatorTranId() {
		return ldwOperatorTranId;
	}

	public void setLdwOperatorTranId(String ldwOperatorTranId) {
		this.ldwOperatorTranId = ldwOperatorTranId;
	}

	public String getLdwTransationType() {
		return ldwTransationType;
	}

	public void setLdwTransationType(String ldwTransationType) {
		this.ldwTransationType = ldwTransationType;
	}
	
}
