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
import java.util.Iterator;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.jpa.PasswordStore;
import hk.gov.gcis.rm.common.javaee.service.dao.IDAO;
//import internal library package(s) -- END
//import module package(s) -- BEGIN

//import module package(s) -- END

/**
 * Interface of password store data access object.<br/>
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.1  2014/01/28 11:58:35  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
public interface IPasswordStoreDAO extends IDAO {
	//public constant(s) -- BEGIN
	/**
	 * Sequence name.
	 */
	public static final String SEQUENCE_NAME = "PWD";
	//public constant(s) -- END

	//public data member(s) -- BEGIN
	//public data member(s) -- END

	//public method(s) -- BEGIN
	/**
	 * Save or update a record into DB.
	 *
	 * @param instance PasswordStore
	 */
	public void attachDirty(PasswordStore instance);

	/**
	 * Delete a record.
	 *
	 * @param persistentInstance PasswordStore
	 */
	public void delete(PasswordStore persistentInstance);

	/**
	 * Select all.
	 *
	 * @return Iterator of PasswordStore.
	 */
	public Iterator<PasswordStore> selectAll();

	/**
	 * Find by user id and usage.
	 *
	 * @param userId user id
	 * @param usage usage
	 *
	 * @return PasswordStore
	 */
	public PasswordStore findByUserIdUsage(String userId, String usage);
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
