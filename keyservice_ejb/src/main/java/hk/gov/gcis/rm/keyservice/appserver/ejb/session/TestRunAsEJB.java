/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Keyservice
 *
 * Author Gary Tse
 * Reviewer: So Siu Kai
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.keyservice.appserver.ejb.session;

import java.security.KeyStoreException;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RunAs;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import static jakarta.ejb.TransactionAttributeType.SUPPORTS;

import static hk.gov.gcis.rm.common.javaee.Constants.CONTEXT_NAME_SEPARATOR;
import static hk.gov.gcis.rm.common.javaee.Constants.MODULE_CONTEXT_NAME;
import hk.gov.gcis.rm.common.javaee.ejb.EJBBase;

/**
 * Testing program for running as another role in EJB.
 */
@Stateless(name="TestRunAs")
@TransactionAttribute(SUPPORTS)
@PermitAll
@RunAs("keyservice_readonly")
public class TestRunAsEJB extends EJBBase implements ITestRunAs, ITestRunAsLocal {

  @EJB(lookup=MODULE_CONTEXT_NAME + CONTEXT_NAME_SEPARATOR + "PasswordOperations!hk.gov.gcis.rm.keyservice.appserver.ejb.session.IPasswordOperationsLocal")
  IPasswordOperationsLocal pwdLocal;

  /**
   * Get a password.
   * @return password.
   */
  public char[] getPassword() {
    try {
      char[] pwd = pwdLocal.retrieve("id", "usage");
      return pwd;
    } catch (KeyStoreException e) {
      logError("getPassword: KeyStoreException", e);
    }
    return null;
  }
}
