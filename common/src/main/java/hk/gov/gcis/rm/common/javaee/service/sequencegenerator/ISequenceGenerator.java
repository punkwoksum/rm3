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
package hk.gov.gcis.rm.common.javaee.service.sequencegenerator;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
//import module package(s) -- END

/**
 * Interface of sequence generators.<br/>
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
public interface ISequenceGenerator extends IDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Get the next sequence number.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName) throws Exception;

  /**
   * Get the next sequence number, prepended with the sequence number generation
   * timestamp, if needed.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param includeTimestamp whether prepend the generation timestamp.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, boolean includeTimestamp) throws Exception;

  /**
   * Get the next sequence number, prepended with the second parameter.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param prefix string to be prepended to the sequence.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix) throws Exception;

  /**
   * Get the next sequence number, prepended with the sequence number generation
   * timestamp, if needed.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param prefix string to be prepended to the sequence.
   * @param includeTimestamp whether prepend the generation timestamp.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, boolean includeTimestamp) throws Exception;

  /**
   * Get the next sequence number, prepended with the second parameter and
   * appended with the third parameter.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param prefix string to be prepended to the sequence.
   * @param suffix string to be appended to the sequence number.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, String suffix) throws Exception;

  /**
   * Get the next sequence number, prepended with the second parameter and
   * appended with the third parameter.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param prefix string to be prepended to the sequence.
   * @param suffix string to be appended to the sequence number.
   * @param includeTimestamp whether prepend the generation timestamp.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNext(String sequenceName, String prefix, String suffix, boolean includeTimestamp) throws Exception;

  /**
   * Get the next sequence number, padded by a character at the beginning.
   *
   * @param sequenceName name of the sequence from where to get the next sequence number.
   * @param padStr string to be padded before the sequence number.
   * @param length number of padStr padded before the sequence number.
   * @param includeTimestamp whether prepend the generation timestamp.
   *
   * @return the next sequence number.
   *
   * @throws Exception exception in operation.
   */
  public String getNextWithPad(String sequenceName, String padStr, int length, boolean includeTimestamp) throws Exception;
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
