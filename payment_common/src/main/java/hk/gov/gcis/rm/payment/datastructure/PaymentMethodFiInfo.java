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
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.payment.datastructure;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Data structure to hold financial institution and its corresponding payment methods.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2017/06/13 09:18:41  marcus
 * <br/>specify the list type
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:28  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/11/07 11:18:11  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/05 02:26:16  alexis
 * <br/>Add merchant ID
 * <br/>
 * <br/>Revision 1.1  2006/09/05 07:15:58  alexis
 * <br/>add new data structures to hold fi and payment method details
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
public class PaymentMethodFiInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String fiCode;
  private String fiName;
  private List<PaymentMethodInfo> paymentMethodInfoList; //$IGN_Avoid_non_Serializable_field_inside_Serializable_Class$<Working as intended> //$IGN_Use_interface_references_to_collection$<Working as intended>
	
  /**
   * Retrieve the financial institution code.
   * @return Financial institution code is returned.
   */
  public String getFiCode() {
    return fiCode;
  }
	
  /**
   * Set the financial institution code.
   * @param fiCode Financial institution code to set.
   */
  public void setFiCode(String fiCode) {
    this.fiCode = fiCode;
  }
	
  /**
   * Retrieve the financial institution name.
   * @return Financial institution name is returned.
   */
  public String getFiName() {
    return fiName;
  }
	
  /**
   * Set the financial institution name.
   * @param fiName Financial institution name to set.
   */
  public void setFiName(String fiName) {
    this.fiName = fiName;
  }
	
  /**
   * Retrieve the payment method detail list.
   * @return Payment method detail list is returned.
   */
  public List<PaymentMethodInfo> getPaymentMethodInfoList() { //$IGN_Use_interface_references_to_collection$<Working as intended>
    return paymentMethodInfoList;
  }
	
  /**
   * Set the payment method detail list.
   * @param paymentMethodInfoList Payment method detail list to set.
   */
  public void setPaymentMethodInfoList(List<PaymentMethodInfo> paymentMethodInfoList) { //$IGN_Use_interface_references_to_collection$<Working as intended>
    this.paymentMethodInfoList = paymentMethodInfoList;
  }
	
}
