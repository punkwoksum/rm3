/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.service.dao;

//import Java standard package(s) -- BEGIN
import java.util.Date;
import java.util.Iterator;
import java.util.List;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
//import internal library package(s) -- END

//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Interface of key store index data access object.<br/>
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
public interface IKeyStoreIndexDAO extends IDAO {
  //public constant(s) -- BEGIN
  /**
   * Sequence name.
   */
  public static final String SEQUENCE_NAME = "KSI";
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Save or update a record into DB.
   *
   * @param instance KeyStoreIndex
   */
  public void attachDirty(KeyStoreIndex instance);

  /**
   * Select all
   *
   * @return List of all records (KeyStoreIndex)
   */
  public List<KeyStoreIndex> selectAll();

  /**
   * Find by friendly alias and date.
   *
   * @param friendlyAlias Friendly alias.
   * @param forDate Date which the key/cert is active.
   *
   * @return KeyStoreIndex
   */
  public KeyStoreIndex findByFriendlyAlias(String friendlyAlias, Date forDate);

  /**
   * Find by issuer name and serial number (single result).
   *
   * @param issuerName Issuer name.
   * @param serialNo Serial number.
   *
   * @return KeyStoreIndex
   */
  public KeyStoreIndex findByIssuerNameAndSerial(String issuerName, String serialNo);

  /**
   * Find all by issuer name and serial number (multiple results).
   *
   * @param issuerName Issuer name.
   * @param serialNo Serial no.
   *
   * @return List of KeyStoreIndex.
   */
  public List<KeyStoreIndex> findAllByIssuerNameAndSerial(String issuerName, String serialNo);

  /**
   * Find by friendly alias, and validity status.
   *
   * @param friendlyAlias Friendly alias.
   * @param validity One of VALIDITY_ALL / VALIDITY_EXPIRED / VALIDITY_VALID / VALIDITY_NOT_YET_VALID.
   *
   * @return KeyStoreIndex
   *
   * @see hk.gov.gcis.rm.keyservice.common.Constants
   */
  public Iterator<KeyStoreIndex> selectByCriteria(String friendlyAlias, String validity);

  /**
   * Check if a new key/cert entry will overlap with any existing ones of the same friendly alias.
   *
   * @param friendlyAlias Friendly alias.
   * @param validFrom Valid from.
   * @param validTo Valid to.
   *
   * @return true if overlaps, false otherwise.
   */
  public boolean checkAnyEntryExistsWithin(String friendlyAlias, Date validFrom, Date validTo);

  /**
   * Check if a certificate entry already exists for this friendly alias.
   *
   * @param friendlyAlias Friendly alias.
   *
   * @return true if certificate already exists, false otherwise.
   */
  public boolean existsCert(String friendlyAlias);

  /**
   * Check if a key entry already exists for this friendly alias.
   *
   * @param friendlyAlias Friendly alias.
   *
   * @return true if key already exists, false otherwise.
   */
  public boolean existsKey(String friendlyAlias);

  /**
   * Retrieve a list of keys or certs that are expiring given the period.
   *
   * @param expireFrom Expire from.
   * @param expireTo Expire to.
   *
   * @return List of KeyStoreIndex.
   */
  public List<KeyStoreIndex> getExpiringKeysCerts(Date expireFrom, Date expireTo);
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
