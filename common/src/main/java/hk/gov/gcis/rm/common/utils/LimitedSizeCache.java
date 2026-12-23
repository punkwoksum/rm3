/********************************************
 * Copyright (c) 2006 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Common
 *
 * Author: So Siu Kai, Gary Tse, Alexis Li
 * Reviewer: Stanley Chong, Edmond Ho
 * Tester: Guang Li, Alice Wang
 *
 * Creation Date: 2007/01/15
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.common.utils;

import java.io.Serial;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Utility class for manipulating Java exceptions.<br/>
 * <br/>
 * Operation mode: Batch/ Online <br/>
 * <br>
 * <h3>Amendment History:</h3>
 * <p>
 * <br/>$Log$
 * <br/>Revision 1.2  2011/08/18 02:45:36  anson
 * <br/>synchronize local repository with CVS
 * <br/>
 * <br/>Revision 1.1  2007/01/15 11:07:15  gary
 * <br/>A cache with a limited size which can remove oldest entry by earliest insertion order or least recently-used order.
 * <br/>
 * <br/>
 * <br/>
 * </p>
 * <br/>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 * <br/>
 */
public class LimitedSizeCache<K, V> extends LinkedHashMap<K, V> {

	/**
	 * long serialVersionUID
	 */
	@Serial
	private static final long serialVersionUID = 1L;
	private int maxCachedEntries = 0;

	/**
	 * Constructor.  See java.util.LinkedHashMap for details.
	 * @param maxEntries Maximum number of entries to cache before removal.
	 * @param loadFactor Loading factor.
	 * @param accessOrder Access order (true) or insertion order (false).
	 */
	public LimitedSizeCache(int maxEntries, float loadFactor, boolean accessOrder) {
		super(maxEntries, loadFactor, accessOrder);
		maxCachedEntries = maxEntries;
	}

	/**
	 * Get the maxCachedEntries.
	 * @return Returns the maxCachedEntries.
	 */
	public int getMaxCachedEntries() {
		return this.maxCachedEntries;
	}

	/**
	 * Set the maxCachedEntries.
	 * @param maxCachedEntries The maxCachedEntries to set.
	 */
	public void setMaxCachedEntries(int maxCachedEntries) {
		this.maxCachedEntries = maxCachedEntries;
	}

	/**
	 * This removes the oldest entry should the cache is full.
	 * If using access order, the least recently used entry is removed.
	 * If using insertion order, the earliest inserted entry is removed.
	 *
	 * @see java.util.LinkedHashMap#removeEldestEntry(java.util.Map.Entry)
	 */
	protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
		return size() > maxCachedEntries;
	}
}
