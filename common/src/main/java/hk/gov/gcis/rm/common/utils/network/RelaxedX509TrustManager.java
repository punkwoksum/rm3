/********************************************
 * Copyright (c) 2006 The Gorernment of the Hong Kong Special Administrative Region. All Rights Reserved.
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

import javax.net.ssl.X509TrustManager;

/**
 * Dummy implementation of X509TrustManager.  Always trust everything.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.8  2006/11/06 11:06:40  gary
 * <br/>App perfect recommendations
 * <br/>
 * <br/>Revision 1.7  2006/08/14 09:17:30  stanley
 * <br/>Change JSSE impl.
 * <br/>
 * <br/>Revision 1.6  2006/07/06 09:43:57  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.5  2006/07/04 06:34:12  stanley
 * <br/>javadoc review
 * <br/>
 * <br/>Revision 1.4  2006/06/13 08:24:06  gary
 * <br/>Add comments.
 * <br/>
 * <br/>Revision 1.3  2006/06/05 12:00:38  gary
 * <br/>Fix formatting.
 * <br/>
 * <br/>Revision 1.2  2006/05/29 13:05:25  gary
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
public class RelaxedX509TrustManager implements X509TrustManager {
	
  /**
   * Does not check anything. Always return true.
   * @param chain X509Certificate chain.
   * @return true
   */
  public boolean checkClientTrusted(java.security.cert.X509Certificate[] chain) { //$IGN_Avoid_Unused_Parameters$<working as intended>
    return true;
  }

  /**
   * Does not check anything. Always return true.
   * @param chain X509Certificate chain.
   * @return true
   */
  public boolean isServerTrusted(java.security.cert.X509Certificate[] chain) { //$IGN_Avoid_Unused_Parameters$<working as intended>
    return true;
  }

  /**
   * Does not check anything. Always return true.
   * @param chain X509Certificate chain.
   * @return true
   */
  public boolean isClientTrusted(java.security.cert.X509Certificate[] chain) { //$IGN_Avoid_Unused_Parameters$<working as intended>
    return true;
  }

  /**
   * Always return null.
   * @return null
   */
  public java.security.cert.X509Certificate[] getAcceptedIssuers() {
    return null;
  }

  /**
   * No implementation.
   * @param chain X509Certificate chain.
   * @param authType Authentication type.
   */
  public void checkClientTrusted(java.security.cert.X509Certificate[] chain, //$IGN_Avoid_Unused_Parameters$<working as intended> //$IGN_Avoid_empty_body_for_implemented_methods$<working as intended>
    String authType) {//$IGN_Avoid_Unused_Parameters$<working as intended>
  }

  /**
   * No implementation.
   * @param chain X509Certificate chain.
   * @param authType Authentication type.
   */
  public void checkServerTrusted(java.security.cert.X509Certificate[] chain, //$IGN_Avoid_Unused_Parameters$<working as intended> //$IGN_Avoid_empty_body_for_implemented_methods$<working as intended>
    String authType) {//$IGN_Avoid_Unused_Parameters$<working as intended>
  }
}
