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
package hk.gov.gcis.rm.payment.types;

/**
 * Fi name constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.7  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.6  2006/10/13 06:45:29  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.5  2006/08/22 10:42:54  stanley
 * <br/>add ESDL and change PPS fi name to EPSCO
 * <br/>
 * <br/>Revision 1.4  2006/06/28 04:09:53  alexis
 * <br/>Update javadoc comment
 * <br/>
 * <br/>Revision 1.3  2006/06/21 09:43:00  alexis
 * <br/>Change javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:09:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:35  alexis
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
public interface IFiNames { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

  /**
   * PPSB Fi name
   */
  public static final String PPSB = "EPSCO"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

//  /**
//     * ESDL Fi name
//     */
//  public static final String ESDL        = "ESDSL";  //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

  /**
   * BCFP Fi name
   */
  public static final String BCFP 			 = "BOCFPS"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

}
