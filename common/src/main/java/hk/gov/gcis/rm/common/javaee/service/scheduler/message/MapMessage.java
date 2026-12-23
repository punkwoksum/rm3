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
package hk.gov.gcis.rm.common.javaee.service.scheduler.message;

//import Java standard package(s) -- BEGIN
import java.io.Serializable;
import java.util.Enumeration;
import java.util.Hashtable;

import jakarta.jms.JMSException;
import jakarta.jms.MessageFormatException;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Simulated JMS MapMessage for schedulers.<br/>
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
public class MapMessage extends Message implements jakarta.jms.MapMessage, Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   */
  public MapMessage() {}

  /**
   * Returns the boolean value with the specified name.
   *
   * @param name the name of the boolean.
   *
   * @return the boolean value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public boolean getBoolean(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Boolean.valueOf((String) object).booleanValue();

    if (object instanceof Boolean boolean1)
      return boolean1.booleanValue();
    else if (object instanceof String string)
      return Boolean.valueOf(string).booleanValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to boolean value");
  }

  /**
   * Returns the byte value with the specified name.
   *
   * @param name the name of the byte.
   *
   * @return the byte value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public byte getByte(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Byte.valueOf((String) object).byteValue();

    if (object instanceof Byte byte1)
      return byte1.byteValue();
    else if (object instanceof String string)
      return Byte.valueOf(string).byteValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to byte value");
  }

  /**
   * Returns the short value with the specified name.
   *
   * @param name the name of the short.
   *
   * @return the short value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public short getShort(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Short.valueOf((String) object).shortValue();

    if (object instanceof Short short1)
      return short1.shortValue();
    else if (object instanceof String string)
      return Short.valueOf(string).shortValue();
    else if (object instanceof Byte byte1)
      return byte1.shortValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to short value");
  }

  /**
   * Returns the character value with the specified name.
   *
   * @param name the name of the character.
   *
   * @return the character value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public char getChar(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) throw new NullPointerException("Map field [" + name + "] not found");

    if (object instanceof Character character)
      return character.charValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to char value");
  }

  /**
   * Returns the integer value with the specified name.
   *
   * @param name the name of the integer.
   *
   * @return the integer value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public int getInt(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Integer.valueOf((String) object).intValue();

    if (object instanceof Integer integer)
      return integer.intValue();
    else if (object instanceof String string)
      return Integer.valueOf(string).intValue();
    else if (object instanceof Byte byte1)
      return byte1.intValue();
    else if (object instanceof Short short1)
      return short1.intValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to int value");
  }

  /**
   * Returns the long value with the specified name.
   *
   * @param name the name of the long.
   *
   * @return the long value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public long getLong(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Long.valueOf((String) object).longValue();

    if (object instanceof Long long1)
      return long1.longValue();
    else if (object instanceof String string)
      return Long.valueOf(string).longValue();
    else if (object instanceof Integer integer)
      return integer.longValue();
    else if (object instanceof Byte byte1)
      return byte1.longValue();
    else if (object instanceof Short short1)
      return short1.longValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to long value");
  }

  /**
   * Returns the float value with the specified name.
   *
   * @param name the name of the float.
   *
   * @return the float value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public float getFloat(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Float.valueOf((String) object).floatValue();

    if (object instanceof Float float1)
      return float1.floatValue();
    else if (object instanceof String string)
      return Float.valueOf(string).floatValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to float value");
  }

  /**
   * Returns the double value with the specified name.
   *
   * @param name the name of the double.
   *
   * @return the double value with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public double getDouble(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return Double.valueOf((String) object).doubleValue();

    if (object instanceof Double double1)
      return double1.doubleValue();
    else if (object instanceof String string)
      return Double.valueOf(string).doubleValue();
    else if (object instanceof Float float1)
      return float1.doubleValue();
    else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to double value");
  }

  /**
   * Returns the string with the specified name.
   *
   * @param name the name of the string.
   *
   * @return the string with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public String getString(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return null;

    if (object instanceof String string)
      return string;
    else if (object instanceof Boolean boolean1)
      return boolean1.toString();
    else if (object instanceof Byte byte1)
      return byte1.toString();
    else if (object instanceof Short short1)
      return short1.toString();
    else if (object instanceof Character character)
      return character.toString();
    else if (object instanceof Integer integer)
      return integer.toString();
    else if (object instanceof Long long1)
      return long1.toString();
    else if (object instanceof Float float1)
      return float1.toString();
    else if (object instanceof Double double1)
      return double1.toString();
    else
      throw new MessageFormatException("Map field [" + name + "] which is a [" + object.getClass().getName() + "] is not support");
  }

  /**
   * Returns the byte array with the specified name.
   *
   * @param name the name of the byte array.
   *
   * @return the byte array with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public byte[] getBytes(String name) throws JMSException {
    Object object = m_map.get(name);

    if (object == null) return null;

    if (object instanceof byte[] bytes) {
      byte[] copy = new byte[bytes.length];

      System.arraycopy(bytes, 0, copy, 0, copy.length);

      return copy;
    } else
      throw new MessageFormatException("Cannot convert map field [" + name + "] to double value");
  }

  /**
   * Returns the object with the specified name.
   *
   * @param name the name of the object.
   *
   * @return the object with the specified name.
   *
   * @throws JMSException exception in operation.
   */
  public Object getObject(String name) throws JMSException {
    return m_map.get(name);
  }

  /**
   * Returns all names associated with value in this object.
   *
   * @return all names associated with value in this object.
   *
   * @throws JMSException exception in operation.
   */
  public Enumeration getMapNames() throws JMSException {
    return m_map.keys();
  }

  /**
   * Associates a boolean value to a name in this object.
   *
   * @param name the name used to get back the boolean value.
   * @param value the boolean value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setBoolean(String name, boolean value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a byte value to a name in this object.
   *
   * @param name the name used to get back the byte value.
   * @param value the byte value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setByte(String name, byte value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a short value to a name in this object.
   *
   * @param name the name used to get back the short value.
   * @param value the short value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setShort(String name, short value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a character value to a name in this object.
   *
   * @param name the name used to get back the character value.
   * @param value the character value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setChar(String name, char value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates an integer value to a name in this object.
   *
   * @param name the name used to get back the integer value.
   * @param value the integer value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setInt(String name, int value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a long value to a name in this object.
   *
   * @param name the name used to get back the long value.
   * @param value the long value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setLong(String name, long value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a float value to a name in this object.
   *
   * @param name the name used to get back the float value.
   * @param value the float value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setFloat(String name, float value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a double value to a name in this object.
   *
   * @param name the name used to get back the double value.
   * @param value the double value to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setDouble(String name, double value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a string to a name in this object.
   *
   * @param name the name used to get back the string.
   * @param value the string to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setString(String name, String value) throws JMSException {
    m_map.put(name, value);
  }

  /**
   * Associates a byte array to a name in this object.
   *
   * @param name the name used to get back the byte array.
   * @param value the byte array to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setBytes(String name, byte[] value) throws JMSException {
    m_map.put(name, value.clone());
  }

  /**
   * Associates a byte array to a name in this object.
   *
   * @param name the name used to get back the byte array.
   * @param value the byte array to be stored in this object.
   * @param offset only store the portion of the byte array after this offset.
   * @param length number of byte stored.
   *
   * @throws JMSException exception in operation.
   */
  public void setBytes(String name, byte[] value, int offset, int length) throws JMSException {
    byte[] copy = new byte[length];

    System.arraycopy(value, offset, copy, 0, length);

    m_map.put(name, copy);
  }

  /**
   * Associates an object to a name in this object.
   *
   * @param name the name used to get back the object.
   * @param value the object to be stored in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void setObject(String name, Object value) throws JMSException {
    if (!(value instanceof String) && !(value instanceof Boolean) && !(value instanceof Byte)
      && !(value instanceof Short) && !(value instanceof Character) && !(value instanceof Integer)
      && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double)
      && !(value instanceof byte[])) {
      throw new MessageFormatException("[" + value.getClass().getName() + "] is not a valid type");
    }

    m_map.put(name, value);
  }

  /**
   * Checks whether there is any value associated with the name in this object.
   *
   * @param name the name to be checked.
   *
   * @return true if there is a value associated with the name, false otherwise.
   *
   * @throws JMSException exception in operation.
   */
  public boolean itemExists(String name) throws JMSException {
    return m_map.containsKey(name);
  }

  /**
   * Remove all associations in this object.
   *
   * @throws JMSException exception in operation.
   */
  public void clearBody() throws JMSException {
    m_map.clear();
  }

    @Override
    public long getJMSDeliveryTime() throws JMSException {
        return 0;
    }

    @Override
    public void setJMSDeliveryTime(long l) throws JMSException {

    }

    @Override
    public <T> T getBody(Class<T> aClass) throws JMSException {
        return null;
    }

    @Override
    public boolean isBodyAssignableTo(Class aClass) throws JMSException {
        return false;
    }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Hashtable m_map = new Hashtable();
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
