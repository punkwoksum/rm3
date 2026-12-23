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
package hk.gov.gcis.rm.payment.utils.idgenerator;

import hk.gov.gcis.rm.common.javaee.IClientPropertiesBase;

/**
 * Interface to generate unique ID.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.6  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/10/19 07:37:48  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/01 08:11:55  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:36  alexis
 * <br/>add inline comment
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public interface IDGenerator extends IClientPropertiesBase {

  /**
   * Perform initialization.
   *
   * @throws Exception Occurs when initialization is failed
   */
  public void initialize()
    throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

  /**
   * Retrieve next unique ID.
   *
   * @return Generated unique ID is returned
   * @throws Exception Occurs when unique ID cannot be generated
   */
  public String getNext()
    throws Exception; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

}
