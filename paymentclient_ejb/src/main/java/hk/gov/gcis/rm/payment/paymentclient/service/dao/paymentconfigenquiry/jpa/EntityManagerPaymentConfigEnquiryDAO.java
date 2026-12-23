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
package hk.gov.gcis.rm.payment.paymentclient.service.dao.paymentconfigenquiry.jpa;

//import Java standard package(s) -- BEGIN
import java.util.List;

import hk.gov.gcis.rm.payment.paymentclient.service.dao.paymentconfigenquiry.IPaymentConfigEnquiryDAO;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;
//import module package(s) -- END

/**
 * Implementation of payment config enquiry data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1.2.1  2017/03/21 02:56:57  marcus
 * Support mobile payment
 *
 * Revision 1.1  2014/01/29 08:47:11  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerPaymentConfigEnquiryDAO extends DAOBase implements IPaymentConfigEnquiryDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor of payment config enquiry data access object
   */
  public EntityManagerPaymentConfigEnquiryDAO() {}

  /**
   * Retrieve payment methods used in Portal System.
   *
   * @return List of payment method details is returned
   */
  public List<PayMtd> getPaymentMethods() {
	    try {
	      TypedQuery<PayMtd> query = m_entityManager.createQuery(SELECT_PAYMENT_METHODS_JPQL, PayMtd.class);
	      return query.getResultList();
	    } catch (RuntimeException e) {
	      logError("Runtime exception raised in getPaymentMethods", e);
	      throw e;
	    }
	  }
  

  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  /**
   * Select payment methods hibernate query
   */
  private final static String SELECT_PAYMENT_METHODS_JPQL = "SELECT p FROM hk_gov_gcis_rm_payment_paymentclient_jpa_paymentMethod_PaymentMethod p";
  //private constant(s) -- END
}
