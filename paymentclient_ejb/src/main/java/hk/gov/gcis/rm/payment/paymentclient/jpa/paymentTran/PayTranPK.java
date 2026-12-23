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

//import Java standard package(s) -- BEGIN
import java.io.Serial;
import java.io.Serializable;

//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA primary key calss for payment transaction entities.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class PayTranPK implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PayTranPK() {
  }

  public PayTranPK(String tranId, int attemptNo) {
    m_tranId = tranId;
    m_attemptNo = attemptNo;
  }

  public String getTransactionID() {
    return m_tranId;
  }

  public void setTransactionID(String tranId) {
    m_tranId = tranId;
  }

  public int getAttemptNo() {
    return m_attemptNo;
  }

  public void setAttemptNo(int attemptNo) {
    m_attemptNo = attemptNo;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (object == null) return false;

    if (!(object instanceof PayTranPK)) return false;

    PayTranPK payTranPK = (PayTranPK) object;

    if ((payTranPK.getTransactionID() == null)?m_tranId != null:(!payTranPK.getTransactionID().equals(m_tranId))) return false;

    if (payTranPK.getAttemptNo() != m_attemptNo) return false;

    return true;
  }

  @Override
  public int hashCode() {
    StringBuffer buffer = new StringBuffer();

    if (m_tranId != null) buffer.append(m_tranId);
    buffer.append(m_attemptNo);

    return buffer.toString().hashCode();
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_tranId;
  private int m_attemptNo;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
