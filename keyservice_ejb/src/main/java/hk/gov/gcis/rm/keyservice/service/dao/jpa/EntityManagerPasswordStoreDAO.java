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
import java.util.Iterator;
import java.util.List;

import hk.gov.gcis.rm.keyservice.jpa.PasswordStore;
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
import hk.gov.gcis.rm.keyservice.service.dao.IPasswordStoreDAO;
//import module package(s) -- END

/**
 * Password store data access object using JPA entity manager to access the persistence store.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/02/25 13:14:24  kai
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
public class EntityManagerPasswordStoreDAO extends DAOBase implements IPasswordStoreDAO {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Save or update a record into DB.
   *
   * @param instance PasswordStore
   */
  public void attachDirty(PasswordStore instance) {
    logDebug("attaching dirty PasswordStore instance");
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
   * Delete a record.
   *
   * @param persistentInstance PasswordStore
   */
  public void delete(PasswordStore persistentInstance) {
    logDebug("deleting PasswordStore instance");
    try {
      m_entityManager.remove(persistentInstance);
      logDebug("delete successful");
    } catch (RuntimeException re) {
      logError("delete failed", re);
      throw re;
    }
  }

  /**
   * Select all.
   *
   * @return Iterator of PasswordStore
   */
  public Iterator<PasswordStore> selectAll() {
    try {
      TypedQuery<PasswordStore> query = m_entityManager.createQuery("SELECT p FROM hk_gov_gcis_rm_keyservice_jpa_PasswordStore p ORDER BY p.userId, p.usageType", PasswordStore.class);
      List<PasswordStore> results = query.getResultList();
      if (results == null)
        return null;
      else
        return results.iterator();
    } catch (RuntimeException re) {
      logError("select all faild", re);
      throw re;
    }
  }

  	/**
	 * Find by ID, usage type.
	 *
	 * @param userId user id
	 * @param usage usage
	 *
	 * @return PasswordStore
	 */
  public PasswordStore findByUserIdUsage(String userId, String usage) {
    try {
      TypedQuery<PasswordStore> query = m_entityManager.createQuery("SELECT p FROM hk_gov_gcis_rm_keyservice_jpa_PasswordStore p WHERE p.userId = :userId AND p.usageType = :usageType", PasswordStore.class);
      query.setParameter("userId", userId);
      query.setParameter("usageType", usage);
      List<PasswordStore> results = query.setMaxResults(1).getResultList();
      if (results == null || results.size() == 0)
        return null;
      else
        return results.get(0);
    } catch (RuntimeException re) {
      logError("findByUserIdUsage failed", re);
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
