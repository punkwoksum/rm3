package hk.gov.gcis.rm.common.utils;

import java.security.SecureRandom;

 
/**
 * The Class RandomString.
 */
public class RandomString {
	
	/** The Constant symbols. */
	private static final char[] symbols = new char[36];

	  static {
	    for (int idx = 0; idx < 10; ++idx)
	      symbols[idx] = (char) ('0' + idx);
	    for (int idx = 10; idx < 36; ++idx)
	      symbols[idx] = (char) ('a' + idx - 10);
	  }

	  /** The random. */
	private final SecureRandom random = new SecureRandom();

	  /** The buffer. */
  	private final char[] buf;

	  /**
  	 * Instantiates a new random string.
  	 *
  	 * @param length the length
  	 */
  	public RandomString(int length) {
	    if (length < 1)
	      throw new IllegalArgumentException("length < 1: " + length);
	    buf = new char[length];
	  }

	  /**
  	 * Next string.
  	 *
  	 * @return the string
  	 */
  	public String nextString() {
	    for (int idx = 0; idx < buf.length; ++idx) 
	      buf[idx] = symbols[random.nextInt(symbols.length)];
	    return new String(buf);
	  }
}
