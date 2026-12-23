/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Reconciliation Module (Common)
 *
 * Author Alexis Li
 * Reviewer: Vincent Wong
 * Tester: Guang Li
 *
 * Creation Date: 2006/05/15 11:00:00
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.utils;

import hk.gov.gcis.rm.common.appserver.AppPropertyNames;

import java.util.Properties;

import com.fasterxml.uuid.EthernetAddress;
import com.fasterxml.uuid.Generators;
// import org.safehaus.uuid.UUIDGenerator;

/**
 * Implementation to generate UUID.<br>
 * <br>
 * Operation mode: Batch<br>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.5  2011/08/26 05:34:00  stanley
 * <br/>move cvs CS branch to HEAD
 * <br/>
 * <br/>Revision 1.3  2006/11/03 07:41:17  alexis
 * <br/>add javadoc comment
 * <br/>
 * <br/>Revision 1.2  2006/08/10 06:30:00  edmond
 * <br/>Prepare Javadoc for the enhanced Java class
 * <br/>
 * <br/>Revision 1.1  2006/07/18 10:14:25  stanley
 * <br/>migrate from reconciliation/payment/common, objective is to share with transaction reconciliation
 * <br/>
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br>
 * <br>
 * @version $Revision$<br>
 * <br>
 * <br>
 */
public class UUIDGenerator {

	/**
	 * Retrieve next UUID.
	 * <p>
	 * <ol>
     * <li>Generate a new UUID which is used for batch ID</li>
     * </ol>
     *
   	 * @param addrStr String representation of the ethernet address.
   	 * @return New UUID is returned.
     * @throws Exception Occurs when UUID cannot be generated.
	 */
	public static synchronized String getNext(String addrStr) throws Exception
	{
      return Generators.timeBasedGenerator(new EthernetAddress(addrStr)).generate().toString();
	}

	/**
	 * Retrieve next UUID.
	 * <p>
	 * <ol>
     * <li>Generate a new UUID which is used for batch ID</li>
     * </ol>
     *
   	 * @param props Properties containing the property value of the ethernet address.
   	 * @return New UUID is returned.
     * @throws Exception Occurs when UUID cannot be generated.
	 */
	public static synchronized String getNext(Properties props) throws Exception
	{
			return getNext(props.getProperty(AppPropertyNames.JUG_ETHERNET_ADDRESS_NAME_PROPERTY));
	}

}
