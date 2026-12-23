/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.jpa.paymentTran;

import java.io.Serial;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import static jakarta.persistence.TemporalType.TIMESTAMP;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;

//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA entity class for payment service digital receipt.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.4  2014/10/09 09:37:56  kai
 * Align JPA beans property names to that of old RM entity beans
 *
 * Revision 1.3  2014/02/07 06:00:54  kai
 * Database schema is a one to one mapping, however, the original Hibernate implementation specified one to many mapping.  Align with the original implementation.
 *
 * Revision 1.2  2014/02/06 10:24:31  kai
 * Modeling of derived identities changed to adhere to the JPA specification.
 *
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@IdClass(PayTranPK.class)
@Entity(name="hk_gov_gcis_rm_payment_paymentclient_jpa_paymentTran_Psdr")
@Table(name="PA_POS_PSDR")
public class Psdr extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public Psdr() {
  }

  public Psdr(PayTran payTran) {
    m_payTran = payTran;
  }

  public Psdr(PayTran payTran, String receiptToken, byte[] signature, Date signGenDt, Date createDt) {
    m_payTran = payTran;
    m_receiptToken = receiptToken;
    m_signature = signature;
    m_signGenDt = signGenDt;
    m_createDt = createDt;
  }

  @Id
  @ManyToOne
  @JoinColumns({@JoinColumn(name="TRAN_ID", referencedColumnName="TRAN_ID"), @JoinColumn(name="ATTEMPT_NO", referencedColumnName="ATTEMPT_NO")})
  public PayTran getPayTran() {
    return m_payTran;
  }

  public void setPayTran(PayTran payTran) {
    m_payTran = payTran;
  }

  @Column(name="RECEIPT_TOKEN", length=1024)
  public String getReceiptToken() {
    return m_receiptToken;
  }

  public void setReceiptToken(String receiptToken) {
    m_receiptToken = receiptToken;
  }

  @Lob
  @Column(name="SIGNATURE")
  public byte[] getSignature() {
    return m_signature;
  }

  public void setSignature(byte[] signature) {
    m_signature = signature;
  }

  @Temporal(TIMESTAMP)
  @Column(name="SIGN_GEN_DT")
  public Date getSignGenDateTime() {
    return m_signGenDt;
  }

  public void setSignGenDateTime(Date signGenDt) {
    m_signGenDt = signGenDt;
  }

  @Temporal(TIMESTAMP)
  @Column(name="CREATE_DT", nullable=false)
  public Date getCreateDateTime() {
    return m_createDt;
  }

  public void setCreateDateTime(Date createDt) {
    m_createDt = createDt;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private PayTran m_payTran;
  private String m_receiptToken;
  private byte[] m_signature;
  private Date m_signGenDt;
  private Date m_createDt;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((m_createDt == null) ? 0 : m_createDt.hashCode());
		result = prime * result + ((m_payTran == null) ? 0 : m_payTran.hashCode());
		result = prime * result + ((m_receiptToken == null) ? 0 : m_receiptToken.hashCode());
		result = prime * result + ((m_signGenDt == null) ? 0 : m_signGenDt.hashCode());
		result = prime * result + Arrays.hashCode(m_signature);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Psdr other = (Psdr) obj;
		if (m_createDt == null) {
			if (other.m_createDt != null)
				return false;
		} else if (!m_createDt.equals(other.m_createDt))
			return false;
		if (m_payTran == null) {
			if (other.m_payTran != null)
				return false;
		} else if (!m_payTran.equals(other.m_payTran))
			return false;
		if (m_receiptToken == null) {
			if (other.m_receiptToken != null)
				return false;
		} else if (!m_receiptToken.equals(other.m_receiptToken))
			return false;
		if (m_signGenDt == null) {
			if (other.m_signGenDt != null)
				return false;
		} else if (!m_signGenDt.equals(other.m_signGenDt))
			return false;
		if (!Arrays.equals(m_signature, other.m_signature))
			return false;
		return true;
	}
}
