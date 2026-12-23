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
 * Fi code constants.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8.2.3  2022/05/19 02:18:51 Alvis
 * <br/>Revision 1.8.2.2  2022/01/17 02:18:51 Alvis
 * <br/>Revision 1.8.2.1  2017/03/27 02:18:51  marcus
 * <br/>from eric
 * <br/>
 * <br/>Revision 1.8  2014/08/01 10:58:53  kai
 * <br/>Code merge with latest reference modules for java ee 1.4.
 * <br/>
 * <br/>Revision 1.7  2014/01/29 07:24:29  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:23  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5.2.1  2007/06/15 09:22:56  stanley
 * <br/>add SCB credit card FI
 * <br/>
 * <br/>Revision 1.5  2006/10/19 07:37:37  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.4  2006/10/13 06:45:28  alexis
 * <br/>AppPerfect recommendations
 * <br/>
 * <br/>Revision 1.3  2006/08/22 10:42:54  stanley
 * <br/>add ESDL and change PPS fi name to EPSCO
 * <br/>
 * <br/>Revision 1.2  2006/06/08 04:09:04  alexis
 * <br/>Revise Payment Source
 * <br/>
 * <br/>Revision 1.2  2006/05/17 12:18:34  alexis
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
public interface IFiCodes { //$IGN_Avoid_using_constant_interface_pattern$<Working as intended> //$IGN_Provide_private_default_constructor_in_utility_classes$<Working as intended>

  /**
   * PPSB fi code
   */
  public static final String PPSB = "PPSB"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

//  /**
//     * ESDL fi code
//     */
//  public static final String ESDL        = "ESDL"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
//
//  /**
//     * SCBL fi code
//     */
//  public static final String SCBL        = "SCBL"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>

  /**
   * BOCI fi code
   */
  public static final String BOCI = "BOCI"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * BOC+MPGS fi code
   */
  public static final String BCMP			 	 = "BCMP"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
	
  /**
   * BOC+FPS fi code
   */
  public static final String BCFP			 	 = "BCFP"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>
  
  /**
   * BCSP+LDW fi code
   */
  public static final String BCSP			 	 = "BCSP"; //$IGN_Avoid_unnecessary_modifiers$<Working as intended>


}
