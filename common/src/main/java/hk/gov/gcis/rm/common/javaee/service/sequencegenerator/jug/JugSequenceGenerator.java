/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.javaee.service.sequencegenerator.jug;

//import Java standard package(s) -- BEGIN
import java.util.Properties;
import java.util.UUID;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
import com.fasterxml.uuid.EthernetAddress;
import com.fasterxml.uuid.Generators;
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.appserver.AppPropertyNames;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
import hk.gov.gcis.rm.common.javaee.service.sequencegenerator.ISequenceGenerator;
//import module package(s) -- END

/**
 * Sequence Generator using UUID.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class JugSequenceGenerator extends DAOBase implements ISequenceGenerator {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName) throws Exception {
    return getNext(sequenceName, null, null, false);
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param includeTimestamp Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String, boolean)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, boolean includeTimestamp) throws Exception {
    return getNext(sequenceName, null, null, includeTimestamp);
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param prefix Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String, java.lang.String)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix) throws Exception {
    return getNext(sequenceName, prefix, null, false);
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param prefix Irrelevant to sequence generation.
   * @param includeTimestamp Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String, java.lang.String, boolean)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, boolean includeTimestamp) throws Exception {
    return getNext(sequenceName, prefix, null, includeTimestamp);
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param prefix Irrelevant to sequence generation.
   * @param suffix Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String, java.lang.String, java.lang.String)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, String suffix) throws Exception {
    return getNext(sequenceName, prefix, suffix, false);
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param prefix Irrelevant to sequence generation.
   * @param suffix Irrelevant to sequence generation.
   * @param includeTimestamp Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNext(java.lang.String, java.lang.String, java.lang.String, boolean)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, String suffix, boolean includeTimestamp) throws Exception {
    EthernetAddress address = new EthernetAddress(m_etherNetAddress);
    UUID uuid = Generators.timeBasedGenerator(address).generate();
    return uuid.toString();
  }

  /**
   * Get next number.
   *
   * @param sequenceName Irrelevant to sequence generation.
   * @param padStr Irrelevant to sequence generation.
   * @param length Irrelevant to sequence generation.
   * @param includeTimestamp Irrelevant to sequence generation.
   *
   * @see ISequenceGenerator#getNextWithPad(java.lang.String, java.lang.String, int, boolean)
   *
   * @return uuid
   *
   * @throws Exception exception in operation.
   */
  public String getNextWithPad(String sequenceName, String padStr, int length, boolean includeTimestamp) throws Exception {
    return getNext(sequenceName, null, null, includeTimestamp);
  }

  /**
   * Set the runtime configurable properties for child classes to use.
   *
   * @param properties the runtime configurable properties.
   */
  @Override
  public void setRuntimeProperties(Properties properties) {
    super.setRuntimeProperties(properties);
    m_etherNetAddress = properties.getProperty(AppPropertyNames.JUG_ETHERNET_ADDRESS_NAME_PROPERTY);
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_etherNetAddress;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
