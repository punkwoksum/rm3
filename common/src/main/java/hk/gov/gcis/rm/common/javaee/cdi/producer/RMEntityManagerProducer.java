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
package hk.gov.gcis.rm.common.javaee.cdi.producer;

import jakarta.annotation.Priority;
//import Java standard package(s) -- BEGIN
import jakarta.enterprise.inject.Alternative;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.interceptor.Interceptor;

import javax.naming.InitialContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import static hk.gov.gcis.rm.common.javaee.Constants.COMPONENT_ENVIRONMENT_PERSISTENCE_CONTEXT_NAME;
import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.PERSISTENCE_SUBCONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.LogBase;
import hk.gov.gcis.rm.common.javaee.cdi.qualifier.RMResource;
//import module package(s) -- END

/**
 * Produces RM entity manager objects to inject to other classes.<br/>
 * This class is marked as a CDI alternative bean such that individual CDI bean archive could determine whether to enable it or not.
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
@Alternative
@Priority(Interceptor.Priority.APPLICATION)
public class RMEntityManagerProducer extends LogBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  @Produces @RMResource
  private EntityManager produce() throws Exception {
    if (m_entityManager != null) return m_entityManager;

    logInfo("Your application server's CDI implementation is broken, fallback to use JNDI lookup");

    InitialContext context = null;
    try {
      context = new InitialContext();
      EntityManager entityManager = (EntityManager) context.lookup(COMPONENT_ENVIRONMENT_PERSISTENCE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "RMEntityManager");
      context.close(); context = null;
      return entityManager;
    } catch (Exception e) {
      logError("Exception raised in produce()", e);
      throw e;
    } finally {
      try {
        if (context != null) context.close();
      } catch (Exception ignore) {}
    }
  }

  private void close(@Disposes @RMResource EntityManager entityManager) {
    try {
      entityManager.close();
    } catch (IllegalStateException ignore) {
      // Entity manager is container managed.
    }
  }
  //private method(s) -- END

  //private data member(s) -- BEGIN
  @PersistenceContext(name=PERSISTENCE_SUBCONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "RMEntityManager")
  private EntityManager m_entityManager;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
