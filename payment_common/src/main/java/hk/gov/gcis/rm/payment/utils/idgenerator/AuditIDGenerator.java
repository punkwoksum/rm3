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

import hk.gov.gcis.rm.common.appserver.AppPropertyNames;
import hk.gov.gcis.rm.common.javaee.ClientPropertiesBase;

import java.util.Properties;
import java.util.UUID;

import com.fasterxml.uuid.EthernetAddress;
import com.fasterxml.uuid.Generators;

/**
 * Implementation to generate unique audit ID.<br>
 * <br>
 * Operation mode: Online<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.7  2014/01/29 07:24:29  kai
 * <br/>Updated to using JavaEE 6 technologies.
 * <br/>
 * <br/>Revision 1.6  2011/08/18 03:08:31  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.5  2006/07/11 08:24:50  alexis
 * <br/>Modify javadoc comment
 * <br/>
 * <br/>Revision 1.4  2006/06/01 08:11:55  alexis
 * <br/>Payment sources revised
 * <br/>
 * <br/>Revision 1.3  2006/05/17 12:18:36  alexis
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
public class AuditIDGenerator extends ClientPropertiesBase implements IDGenerator {

  /**
   * Ethernet address
   */
  private String ethernetAddress;

  /**
   * Initialize and retrieve configuration properties.
   * <p>
   * <ol>
   * <li>Retrieve the configuration properties</li>
   * <li>Retrieve the ethernet address</li>
   * </ol>
   *
   * @throws Exception Occurs when configuration file cannot be loaded
   */
  public void initialize()
    throws Exception {
    ethernetAddress = getRuntimeProperties().getProperty(AppPropertyNames.JUG_ETHERNET_ADDRESS_NAME_PROPERTY);
  }

  /**
   * Retrieve next audit ID.
   * <p>
   * <ol>
   * <li>Generate a new UUID which is used for audit ID</li>
   * </ol>
   *
   * @return Generated audit ID is returned
   * @throws Exception Occurs when UUID cannot be generated
   */
  public synchronized String getNext()
    throws Exception {

    try {
      //UUID is used to generate Audit ID
      EthernetAddress eAddress = new EthernetAddress(ethernetAddress);
      UUID uuid = Generators.timeBasedGenerator(eAddress).generate();
      return uuid.toString();
    } catch (Exception ex) {
      throw ex;
    }

  }

}

