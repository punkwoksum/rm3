/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Online Payment Interface Module
 *
 * Author Alexis Li
 * Reviewer: Stanley Chong
 * Tester: Jing Li
 *
 * Creation Date:  2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.paymentclient.service.dao.paymentconfigenquiry;

import java.util.List;

import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
import hk.gov.gcis.rm.payment.paymentclient.jpa.paymentMethod.PayMtd;

/**
 * Interface of payment config enquiry data access object.<br>
 * <br>
 * Operation mode: Online/Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4.2.1  2017/03/21 02:56:57  marcus
 * <br/>Support mobile payment
 * <br/>
 * <br/>Revision 1.4  2014/01/29 08:47:11  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.3  2011/08/18 03:08:22  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:17:06  alexis
 * <br/>Revise Payment Source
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
public interface IPaymentConfigEnquiryDAO extends IDAO {

  /**
   * Retrieve payment methods used in Portal System.
   *
   * @return List of payment method code and fi code is returned
   * @throws Exception Occurs when there is database related error.
   */
  public List<PayMtd> getPaymentMethods()
    throws Exception;

}
