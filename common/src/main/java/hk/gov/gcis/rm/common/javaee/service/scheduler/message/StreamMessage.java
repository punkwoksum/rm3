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
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import jakarta.jms.JMSException;
import jakarta.jms.MessageEOFException;
import jakarta.jms.MessageFormatException;
import jakarta.jms.MessageNotReadableException;
import jakarta.jms.MessageNotWriteableException;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Simulated JMS StreamMessage for schedulers.<br/>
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
public class StreamMessage extends Message implements jakarta.jms.StreamMessage, Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Constructor.
   *
   * @throws IOException I/O Exception.
   */
  public StreamMessage() throws IOException {
    m_bytes = null;
    m_index = 0;
    m_readOnly = false;
    m_byteArrayOutputStream = new ByteArrayOutputStream();
    m_objectOutputStream = new ObjectOutputStream(m_byteArrayOutputStream);
    m_objectInputStream = null;
  }

  /**
   * Get a boolean value from this stream message.
   *
   * @return the boolean value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public boolean readBoolean() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessages object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Boolean.valueOf((String) object).booleanValue();

      if (object instanceof Boolean boolean1)
        return boolean1.booleanValue();
      else if (object instanceof String string)
        return Boolean.valueOf(string).booleanValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to boolean value");
  }

  /**
   * Get a byte value from this stream message.
   *
   * @return the byte value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public byte readByte() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Byte.valueOf((String) object).byteValue();

      if (object instanceof Byte byte1)
        return byte1.byteValue();
      else if (object instanceof String string)
        return Byte.valueOf(string).byteValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to byte value");
  }

  /**
   * Get a short value from this stream message.
   *
   * @return the short value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public short readShort() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Short.valueOf((String) object).shortValue();

      if (object instanceof Short short1)
        return short1.shortValue();
      else if (object instanceof String string)
        return Short.valueOf(string).shortValue();
      else if (object instanceof Byte byte1)
        return byte1.shortValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to short value");
  }

  /**
   * Get a character from this stream message.
   *
   * @return the character extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public char readChar() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object != null && (object instanceof Character character)) return character.charValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    if (object == null) throw new NullPointerException();

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to character value");
  }

  /**
   * Get an integer value from this stream message.
   *
   * @return the integer value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public int readInt() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Integer.valueOf((String) object).intValue();

      if (object instanceof Integer integer)
        return integer.intValue();
      else if (object instanceof String string)
        return Integer.valueOf(string).intValue();
      else if (object instanceof Byte byte1)
        return byte1.intValue();
      else if (object instanceof Short short1)
        return short1.intValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to int value");
  }

  /**
   * Get a long value from this stream message.
   *
   * @return the long value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public long readLong() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Long.valueOf((String) object).longValue();

      if (object instanceof Long long1)
        return long1.longValue();
      else if (object instanceof String string)
        return Long.valueOf(string).longValue();
      else if (object instanceof Byte byte1)
        return byte1.longValue();
      else if (object instanceof Short short1)
        return short1.longValue();
      else if (object instanceof Integer integer)
        return integer.longValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to long value");
  }

  /**
   * Get a float value from this stream message.
   *
   * @return the float value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public float readFloat() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Float.valueOf((String) object).floatValue();

      if (object instanceof Float float1)
        return float1.floatValue();
      else if (object instanceof String string)
        return Float.valueOf(string).floatValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to float value");
  }

  /**
   * Get a double value from this stream message.
   *
   * @return the double value extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public double readDouble() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return Double.valueOf((String) object).doubleValue();

      if (object instanceof Double double1)
        return double1.doubleValue();
      else if (object instanceof String string)
        return Float.valueOf(string).doubleValue();
      else if (object instanceof Float float1)
        return float1.doubleValue();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to double value");
  }

  /**
   * Get a string from this stream message.
   *
   * @return the string extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public String readString() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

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
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to string value");
  }

  /**
   * Get a byte array from this stream message.
   *
   * @param value the byte array buffer
   *
   * @return the byte array extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public int readBytes(byte[] value) throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) {
      if (m_index == m_bytes.length) {
        m_bytes = null;
        m_index = 0;
        return -1;
      } else {
        int length = m_bytes.length - m_index;
        if (length > value.length) length = value.length;

        System.arraycopy(m_bytes, m_index, value, 0, length);
        m_index += length;

        if (m_index == m_bytes.length && length < value.length) {
          m_bytes = null;
          m_index = 0;
        }

        return length;
      }
    }

    Object object = null;

    try {
      object = m_objectInputStream.readObject();

      if (object == null) return -1;

      if (object instanceof byte[] bytes) {
        m_bytes = bytes;
        m_index = 0;

        if (m_bytes.length == 0) {
          m_bytes = null;
          return 0;
        }

        int length = m_bytes.length;
        if (length > value.length) length = value.length;

        System.arraycopy(m_bytes, m_index, value, 0, length);
        m_index += length;

        if (m_index == m_bytes.length && length < value.length) {
          m_bytes = null;
          m_index = 0;
        }

        return length;
      }
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }

    throw new MessageFormatException("Cannot convert data with type [" + object.getClass().getName() + "] to byte[] value");
  }

  /**
   * Get an object from this stream message.
   *
   * @return the object extracted from this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public Object readObject() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This StreamMessage object is not readable");

    if (m_bytes != null) throw new MessageFormatException("A byte[] data should be read fully before it is valid to read the next field");

    try {
      return m_objectInputStream.readObject();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (Exception e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a boolean value to this stream message.
   *
   * @param value the boolean value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBoolean(boolean value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a byte value to this stream message.
   *
   * @param value the byte value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeByte(byte value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a short value to this stream message.
   *
   * @param value the short value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeShort(short value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a character to this stream message.
   *
   * @param value the character to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeChar(char value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write an integer value to this stream message.
   *
   * @param value the integer value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeInt(int value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a long value to this stream message.
   *
   * @param value the long value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeLong(long value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a float value to this stream message.
   *
   * @param value the float value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeFloat(float value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a double value to this stream message.
   *
   * @param value the double value to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeDouble(double value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a string to this stream message.
   *
   * @param value the string to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeString(String value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a byte array to this stream message.
   *
   * @param value the byte array to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBytes(byte[] value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a portion of a byte array to this stream message.
   *
   * @param value the byte array to be written to this stream message.
   * @param offset only write the portion of the byte array after this offset.
   * @param length number of bytes to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBytes(byte[] value, int offset, int length) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    byte[] copy = new byte[length];

    System.arraycopy(value, offset, copy, 0, length);

    writeBytes(copy);
  }

  /**
   * Write a object to this stream message.
   *
   * @param value the object to be written to this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeObject(Object value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This StreamMessage object is read only");

    if (!(value instanceof String) && !(value instanceof Boolean) && !(value instanceof Byte)
      && !(value instanceof Short) && !(value instanceof Character) && !(value instanceof Integer)
      && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double)
      && !(value instanceof byte[]))
      throw new MessageFormatException("[" + value.getClass().getName() + "] is not a valid type");

    try {
      m_objectOutputStream.writeObject(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Reset this stream message.
   *
   * @throws JMSException exception in operation.
   */
  public void reset() throws JMSException {
    try {
      m_bytes = null;
      m_index = 0;
      m_readOnly = true;
      m_objectInputStream = new ObjectInputStream(new ByteArrayInputStream(m_byteArrayOutputStream.toByteArray()));
      m_objectOutputStream.close();
      m_objectOutputStream = null;
      m_byteArrayOutputStream = null;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Clear the body this stream message.  Remove all items in the stream.
   *
   * @throws JMSException exception in operation.
   */
  public void clearBody() throws JMSException {
    try {
      if (m_objectInputStream != null) m_objectInputStream.close();
      if (m_objectOutputStream != null) m_objectOutputStream.close();

      m_bytes = null;
      m_index = 0;
      m_readOnly = false;
      m_byteArrayOutputStream = new ByteArrayOutputStream();
      m_objectOutputStream = new ObjectOutputStream(m_byteArrayOutputStream);
      m_objectInputStream = null;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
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
  /**
   * Release the resources used by this stream message object.
   *  @throws Throwable exception in operation.
   */
  protected void finalize() throws Throwable {
    if (m_objectInputStream != null) m_objectInputStream.close();
    if (m_objectOutputStream != null) m_objectOutputStream.close();
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private byte[] m_bytes;

  private int m_index;

  private boolean m_readOnly;

  private ObjectInputStream m_objectInputStream;

  private ObjectOutputStream m_objectOutputStream;

  private ByteArrayOutputStream m_byteArrayOutputStream;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
