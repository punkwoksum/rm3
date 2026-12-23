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

/**
 * Data structure to hold financial institution information.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.4  2006/11/07 11:18:11  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/10/19 07:37:38  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.2  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.1  2006/09/05 07:15:58  alexis
 * <br/>add new data structures to hold fi and payment method details
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class FiInfo implements Serializable { //$IGN_Always_implement_readObject_for_serializable_class$<Working as intended>

	@Serial
	private static final long serialVersionUID = 1L; //$IGN_Avoid_unread_fields$<Working as intended> //$IGN_Use_proper_naming_convention_for_constant_private_fields$<Working as intended>
	
  private String fiCode;
  private String fiName;
	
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
	
}
