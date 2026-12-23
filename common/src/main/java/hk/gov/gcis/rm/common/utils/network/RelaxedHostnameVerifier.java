/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang 
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.utils.network;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/**
 * Dummy implementation of HostnameVerifier, always report verified on anything.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.9  2007/02/21 03:38:23  stanley
 * <br/>fix javadoc
 * <br/>
 * <br/>Revision 1.8  2006/11/06 11:04:49  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/08/14 09:17:30  stanley
 * <br/>Change JSSE impl.
 * <br/>
 * <br/>Revision 1.6  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.5  2006/06/27 08:41:30  andrew
 * <br/>Amend inline comment.
 * <br/>
 * <br/>Revision 1.4  2006/06/13 08:24:06  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 12:00:14  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:04:29  gary
 * <br/>Added comments.
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class RelaxedHostnameVerifier implements HostnameVerifier {
	
  /**
   * Always return true.
   * @param urlHostname the url with host name
   * @param session the SSL session
   * 
   * @return true
   */
  public boolean verify(String urlHostname, SSLSession session) { //$IGN_Avoid_Unused_Parameters$<working as intended>
    //public boolean verify(String urlHostname, String certHostname) {
    return true;
  }
}
