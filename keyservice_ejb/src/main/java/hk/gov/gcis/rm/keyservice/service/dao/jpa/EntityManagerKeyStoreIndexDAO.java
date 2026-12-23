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
package hk.gov.gcis.rm.keyservice.service.dao.jpa;

//import Java standard package(s) -- BEGIN
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import static jakarta.persistence.TemporalType.TIMESTAMP;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.appserver.ejb.session.KeyServiceManagerEJB;
import hk.gov.gcis.rm.keyservice.common.Constants;
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreIndexDAO;
//import module package(s) -- END

/**
 * Key store index data access object using JPA entity manager to access the persistence store.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/02/12 08:16:42  kai
 * *** empty log message ***
 *
 * Revision 1.1  2014/01/28 11:58:35  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public class EntityManagerKeyStoreIndexDAO extends DAOBase implements IKeyStoreIndexDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Save or update a record into DB.
   *
   * @param instance KeyStoreIndex
   */
  public void attachDirty(KeyStoreIndex instance) {
    logDebug("attaching dirty KeyStoreIndex instance");
    try {
      if (!m_entityManager.contains(instance))
        m_entityManager.persist(instance);
      else {
        m_entityManager.flush();
        m_entityManager.refresh(instance);
      }
      logDebug("attach successful");
    } catch (RuntimeException re) {
      logError("attach failed", re);
      throw re;
    }
  }

  /**
   * Select all.
   *
   * @return List of all records
   */
  public List<KeyStoreIndex> selectAll() {
    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k JOIN FETCH k.keyStoreInfo WHERE k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "' ORDER BY k.friendlyAlias ASC, k.validFrom DESC", KeyStoreIndex.class);
      return query.getResultList();
    } catch (RuntimeException re) {
      logError("select all failed", re);
      throw re;
    }
  }

  /**
   * Find by friendly alias and date.
   *
   * @param friendlyAlias Friendly alias
   * @param forDate Date which the cert or key entry is valid.
   *
   * @return KeyStoreIndex
   */
  public KeyStoreIndex findByFriendlyAlias(String friendlyAlias, Date forDate) {
    logDebug("finding KeyStoreIndex instance by friendlyAlias:" + friendlyAlias + " forDate:" + forDate);
    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k JOIN FETCH k.keyStoreInfo WHERE k.friendlyAlias = :friendlyAlias AND k.validFrom <= :fromDate AND k.validTo > :toDate AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "'", KeyStoreIndex.class);
      query.setParameter("friendlyAlias", friendlyAlias);
      query.setParameter("fromDate", forDate, TIMESTAMP);
      query.setParameter("toDate", forDate, TIMESTAMP);
      List<KeyStoreIndex> results = query.setMaxResults(1).getResultList();
      if (results == null || results.size() == 0)
        return null;
      else
        return results.get(0);
    } catch (RuntimeException re) {
      logError("find by friendly alias failed", re);
      throw re;
    }
  }

  /**
   * Find by issuer name and serial number (single result).
   *
   * @param issuerName Issuer name.
   * @param serialNo Serial no.
   *
   * @return KeyStoreIndex
   */
  public KeyStoreIndex findByIssuerNameAndSerial(String issuerName, String serialNo) {
    logDebug("finding KeyStoreIndex instance by issuer name:" + issuerName + " serial no:" + serialNo);
    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k JOIN FETCH k.keyStoreInfo WHERE k.issuerName LIKE :issuerName AND k.serialNo = :serial AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "'", KeyStoreIndex.class);
      query.setParameter("issuerName", issuerName);
      query.setParameter("serial", serialNo);
      List<KeyStoreIndex> results = query.setMaxResults(1).getResultList();
      if (results == null || results.size() == 0)
        return null;
      else
        return results.get(0);
    } catch (RuntimeException re) {
      logError("find by issuer name and serial failed", re);
      throw re;
    }
  }

  /**
   * Find all by issuer name and serial number (multiple results).
   *
   * @param issuerName Issuer name.
   * @param serialNo Serial no.
   *
   * @return List of KeyStoreIndex
   */
  public List<KeyStoreIndex> findAllByIssuerNameAndSerial(String issuerName, String serialNo) {
    logDebug("finding KeyStoreIndex instance by issuer name:" + issuerName + " serial no:" + serialNo);
    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k JOIN FETCH k.keyStoreInfo WHERE k.issuerName LIKE :issuerName AND k.serialNo = :serial AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "'", KeyStoreIndex.class);
      query.setParameter("issuerName", issuerName);
      query.setParameter("serial", serialNo);
      return query.getResultList();
    } catch (RuntimeException re) {
      logError("find all by issuer name and serial failed", re);
      throw re;
    }
  }

  /**
   * Find by friendly alias, and validity status.
   *
   * @param friendlyAlias Friendly alias
   * @param validity  Constants.VALIDITY_EXPIRED | Constants.VALIDITY_VALID | Constants.VALIDITY_NOT_YET_VALID
   *
   * @return  KeyStoreIndex
   *
   * @see hk.gov.gcis.rm.keyservice.common.Constants
   */
  public Iterator<KeyStoreIndex> selectByCriteria(String friendlyAlias, String validity) {
    logDebug("finding KeyStoreIndex instance by friendlyAlias:" + friendlyAlias + " validity:" + validity);
    try {
      StringBuffer JPQL = new StringBuffer("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k JOIN FETCH k.keyStoreInfo WHERE k.status = '").append(KeyStoreIndex.STATUS_ACTIVE).append("'");

      if (friendlyAlias != null && !"".equals(friendlyAlias))
        JPQL.append(" AND k.friendlyAlias = :friendlyAlias");

      if (validity != null) {
        if (Constants.VALIDITY_EXPIRED.equals(validity)) {
          JPQL.append(" AND k.validTo <= :validTo");
        } else if (Constants.VALIDITY_VALID.equals(validity)) {
          JPQL.append(" AND k.validFrom <= :validFrom");
          JPQL.append(" AND k.validTo > :validTo");
        } else if (Constants.VALIDITY_NOT_YET_VALID.equals(validity)) {
          JPQL.append(" AND k.validFrom > :validFrom");
        }
      }
      JPQL.append(" ORDER BY k.friendlyAlias ASC, k.validFrom DESC");

      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery(JPQL.toString(), KeyStoreIndex.class);

      if (friendlyAlias != null && !"".equals(friendlyAlias))
        query.setParameter("friendlyAlias", friendlyAlias);

      Date now = new Date();
      if (validity != null) {
        if (Constants.VALIDITY_EXPIRED.equals(validity)) {
          query.setParameter("validTo", now, TIMESTAMP);
        } else if (Constants.VALIDITY_VALID.equals(validity)) {
          query.setParameter("validFrom", now, TIMESTAMP);
          query.setParameter("validTo", now, TIMESTAMP);
        } else if (Constants.VALIDITY_NOT_YET_VALID.equals(validity)) {
          query.setParameter("validFrom", now, TIMESTAMP);
        }
      }

      List<KeyStoreIndex> results = query.getResultList();
      if (results == null)
        return null;
      else
        return results.iterator();
    } catch (RuntimeException re) {
      logError("find by issuer name and serial failed", re);
      throw re;
    }
  }

  /**
   * Check if a new key/cert entry will overlap with any existing ones of the same friendly alias.
   *
   * @param friendlyAlias friendly alias of new entry.
   * @param validFrom Valid from of new entry.
   * @param validTo Valid to of new entry.
   *
   * @return true if overlaps, false otherwise
   */
  public boolean checkAnyEntryExistsWithin(String friendlyAlias, Date validFrom, Date validTo) {
    logDebug("checkAnyEntryExistsWithin friendlyAlias:" + friendlyAlias + " validFrom:" + validFrom + " validTo:" + validTo);

    if (findByFriendlyAlias(friendlyAlias, validFrom) != null)
      return true;

    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k WHERE k.friendlyAlias = :friendlyAlias AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "' AND k.validFrom >= :validFrom AND k.validFrom < :validTo", KeyStoreIndex.class);
      query.setParameter("friendlyAlias", friendlyAlias);
      query.setParameter("validFrom", validFrom, TIMESTAMP);
      query.setParameter("validTo", validTo, TIMESTAMP);
      List<KeyStoreIndex> results = query.setMaxResults(1).getResultList();
      if (results == null || results.size() == 0)
        return false;
      else
        return true;
    } catch (RuntimeException re) {
      logError("checkAnyEntryExistsWithin failed", re);
      throw re;
    }
  }

  /**
   * Check if a certificate entry already exists for this friendly alias.
   *
   * @param friendlyAlias Friendly alias.
   *
   * @return true if certificate already exists, false otherwise.
   */
  public boolean existsCert(String friendlyAlias) {
    try {
      TypedQuery<Long> query = m_entityManager.createQuery("SELECT COUNT(k.keyStoreIndexId) FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k WHERE k.friendlyAlias = :friendlyAlias AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "' AND NOT EXISTS (SELECT p.passwordStoreId FROM hk_gov_gcis_rm_keyservice_jpa_PasswordStore p WHERE p.usageType = '" + KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY + "' AND p.userId = k.keyStoreIndexId)", Long.class);
      query.setParameter("friendlyAlias", friendlyAlias);
      if (query.getSingleResult() == 0L)
        return false;
      else
        return true;
    } catch (RuntimeException re) {
      logError("checkAnyEntryExistsWithin failed", re);
      throw re;
    }
  }

  /**
   * Check if a key entry already exists for this friendly alias.
   *
   * @param friendlyAlias friendly alias.
   *
   * @return true if key already exists, false otherwise.
   */
  public boolean existsKey(String friendlyAlias) {
    try {
      TypedQuery<Long> query = m_entityManager.createQuery("SELECT COUNT(k.keyStoreIndexId) FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k, hk_gov_gcis_rm_keyservice_jpa_PasswordStore p WHERE k.friendlyAlias = :friendlyAlias AND k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "' AND p.usageType = '" + KeyServiceManagerEJB.USAGE_TYPE_INTERNAL_KEY + "' AND p.userId = k.keyStoreIndexId", Long.class);
      query.setParameter("friendlyAlias", friendlyAlias);
      if (query.getSingleResult() == 0L)
        return false;
      else
        return true;
    } catch (RuntimeException re) {
      logError("checkAnyEntryExistsWithin failed", re);
      throw re;
    }
  }

  /**
   * Retrieve a list of keys or certs that are expiring given the period.
   * @param expireFrom Expire from.
   * @param expireTo Expire to.
   * @return List of KeyStoreIndex.
   */
  public List<KeyStoreIndex> getExpiringKeysCerts(Date expireFrom, Date expireTo) {
    try {
      TypedQuery<KeyStoreIndex> query = m_entityManager.createQuery("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreIndex k WHERE k.status = '" + KeyStoreIndex.STATUS_ACTIVE + "' AND k.validTo < :expireTo AND k.validTo >= :expireFrom", KeyStoreIndex.class);
      query.setParameter("expireTo", expireTo, TIMESTAMP);
      query.setParameter("expireFrom", expireFrom, TIMESTAMP);
      return query.getResultList();
    } catch (RuntimeException re) {
      logError("getExpiringKeysCerts failed", re);
      throw re;
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @Inject @RMResource
  private EntityManager m_entityManager;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
