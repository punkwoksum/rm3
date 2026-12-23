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
import java.util.List;

import hk.gov.gcis.rm.keyservice.jpa.KeyStoreInfo;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
import hk.gov.gcis.rm.common.javaee.service.dao.DAOBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.service.dao.IKeyStoreInfoDAO;
//import module package(s) -- END

/**
 * Key store info data access object using JPA entity manager to access the persistence store.<br/>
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
public class EntityManagerKeyStoreInfoDAO extends DAOBase implements IKeyStoreInfoDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Save or update a record into DB.
   *
   * @param instance KeyStoreInfo
   */
  public void attachDirty(KeyStoreInfo instance) {
    logDebug("attaching dirty KeyStoreInfo instance");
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
   * Find from the example of given instance.
   *
   * @param instance KeyStoreInfo
   *
   * @return List of KeyStoreInfo
   */
  public List<KeyStoreInfo> findByExample(KeyStoreInfo instance) {
    logDebug("finding KeyStoreInfo instance by example");
    try {
      StringBuffer JPQL = new StringBuffer("SELECT k FROM hk_gov_gcis_rm_keyservice_jpa_KeyStoreInfo k");
      boolean hasCriteria = false;
      if (instance != null) {
        if (instance.getKeyStoreInfoId() != null) {
          if (hasCriteria)
            JPQL.append(" AND ");
          else {
            JPQL.append(" WHERE ");
            hasCriteria = true;
          }
          JPQL.append("k.keyStoreInfoId = :keyStoreInfoId");
        }
        if (instance.getStoreType() != null) {
          if (hasCriteria)
            JPQL.append(" AND ");
          else {
            JPQL.append(" WHERE ");
            hasCriteria = true;
          }
          JPQL.append("k.storeType = :storeType");
        }
        if (instance.getStoreLocation() != null) {
          if (hasCriteria)
            JPQL.append(" AND ");
          else {
            JPQL.append(" WHERE ");
            hasCriteria = true;
          }
          JPQL.append("k.storeLocation = :storeLocation");
        }
        if (instance.getProvider() != null) {
          if (hasCriteria)
            JPQL.append(" AND ");
          else {
            JPQL.append(" WHERE ");
            hasCriteria = true;
          }
          JPQL.append("k.provider = :provider");
        }
      }
      TypedQuery<KeyStoreInfo> query = m_entityManager.createQuery(JPQL.toString(), KeyStoreInfo.class);
      if (hasCriteria) {
        if (instance.getKeyStoreInfoId() != null)
          query.setParameter("keyStoreInfoId", instance.getKeyStoreInfoId());
        if (instance.getStoreType() != null)
          query.setParameter("storeType", instance.getStoreType());
        if (instance.getStoreLocation() != null)
          query.setParameter("storeLocation", instance.getStoreLocation());
        if (instance.getProvider() != null)
          query.setParameter("provider", instance.getProvider());
      }
      List<KeyStoreInfo> results = query.getResultList();
      logDebug("find by example successful, result size: " + results.size());
      return results;
    } catch (RuntimeException re) {
      logError("find by example failed", re);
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
