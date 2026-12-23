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
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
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
 * Simulated JMS BytesMessage for schedulers.<br/>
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
public class BytesMessage extends Message implements jakarta.jms.BytesMessage, Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Create a new JMS byte message.
   *
   * @throws IOException exception in operation.
   */
  public BytesMessage() throws IOException {
    m_readOnly = false;
    m_byteArrayOutputStream = new ByteArrayOutputStream();
    m_dataOutputStream = new DataOutputStream(m_byteArrayOutputStream);
    m_dataInputStream = null;
  }

  /**
   * Gets the number of bytes of the message body when the message is in read-only mode.
   *
   * @return number of bytes in the message.
   *
   * @throws JMSException exception in operation.
   */
  public long getBodyLength() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    return m_bodyLength;
  }

  /**
   * Read a boolean from this byte message.
   *
   * @return boolean value contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public boolean readBoolean() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readBoolean();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a byte from this byte message.
   *
   * @return byte value contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public byte readByte() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readByte();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read an unsigned byte from this byte message.
   *
   * @return int value contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public int readUnsignedByte() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readUnsignedByte();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a short integer from this byte message.
   *
   * @return short integer contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public short readShort() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readShort();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read an unsigned short integer from this byte message.
   *
   * @return unsigned short integer contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public int readUnsignedShort() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readUnsignedShort();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a character from this byte message.
   *
   * @return character contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public char readChar() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readChar();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read an integer from this byte message.
   *
   * @return integer contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public int readInt() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readInt();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a long integer from this byte message.
   *
   * @return long integer contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public long readLong() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readLong();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a single-precision floating point number from this byte message.
   *
   * @return float contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public float readFloat() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readFloat();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a double-precision floating point number from this byte message.
   *
   * @return double contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public double readDouble() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readDouble();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a UTF-8 encoded string from this byte message.
   *
   * @return UTF-8 encoded string contained in the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public String readUTF() throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    try {
      return m_dataInputStream.readUTF();
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Read a byte array from this byte message.
   *
   * @param value buffer used to store the returned byte array.
   *
   * @return number of bytes read.
   *
   * @throws JMSException exception in operation.
   */
  public int readBytes(byte[] value) throws JMSException {
    return readBytes(value, value.length);
  }

  /**
   * Read a byte array from this byte message.
   *
   * @param value buffer used to store the returned byte array.
   * @param length number of bytes to be read.
   *
   * @return number of bytes read.
   *
   * @throws JMSException exception in operation.
   */
  public int readBytes(byte[] value, int length) throws JMSException {
    if (!m_readOnly) throw new MessageNotReadableException("This ByteMessage object is not readable");

    if (length < 0 || length > value.length) throw new IndexOutOfBoundsException();

    try {
      return m_dataInputStream.read(value, 0, length);
    } catch (EOFException e) {
      MessageEOFException exception = new MessageEOFException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a boolean to this byte message.
   *
   * @param value Input boolean.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBoolean(boolean value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeBoolean(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a byte to this byte message.
   *
   * @param value Input byte.
   *
   * @throws JMSException exception in operation.
   */
  public void writeByte(byte value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeByte(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a short integer to this byte message.
   *
   * @param value Input short.
   *
   * @throws JMSException exception in operation.
   */
  public void writeShort(short value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeShort(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a character to this byte message.
   *
   * @param value Input character.
   *
   * @throws JMSException exception in operation.
   */
  public void writeChar(char value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeChar(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write an integer to this byte message.
   *
   * @param value Input integer.
   *
   * @throws JMSException exception in operation.
   */
  public void writeInt(int value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeInt(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a long integer to this byte message.
   *
   * @param value Input long value.
   *
   * @throws JMSException exception in operation.
   */
  public void writeLong(long value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeLong(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a single-precision floating point number to this byte message.
   *
   * @param value Input float value.
   *
   * @throws JMSException exception in operation.
   */
  public void writeFloat(float value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeFloat(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a double-precision floating point number to this byte message.
   *
   * @param value Input double value.
   *
   * @throws JMSException exception in operation.
   */
  public void writeDouble(double value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeDouble(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a string, encoded in utf-8 format, to this byte message.
   *
   * @param value Write a string, encode as UTF8 bytes into the byte message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeUTF(String value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.writeUTF(value);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write a byte array to this byte message.
   *
   * @param value byte array to be written to this byte message.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBytes(byte[] value) throws JMSException {
    writeBytes(value, 0, value.length);
  }

  /**
   * Write a byte array to this byte message.
   *
   * @param value byte array to be written to this byte message.
   * @param offset only write the bytes after this offset.
   * @param length number of bytes to be written.
   *
   * @throws JMSException exception in operation.
   */
  public void writeBytes(byte[] value, int offset, int length) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    try {
      m_dataOutputStream.write(value, offset, length);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Write an object, using Java serialization, to this byte message.
   *
   * @param value object to be written.
   *
   * @throws JMSException exception in operation.
   */
  public void writeObject(Object value) throws JMSException {
    if (m_readOnly) throw new MessageNotWriteableException("This ByteMessage object is read only");

    if (value == null) throw new NullPointerException();

    try {
      if (value instanceof String string)
        m_dataOutputStream.writeUTF(string);
      else if (value instanceof Boolean boolean1)
        m_dataOutputStream.writeBoolean(boolean1.booleanValue());
      else if (value instanceof Byte byte1)
        m_dataOutputStream.writeByte(byte1.intValue());
      else if (value instanceof Short short1)
        m_dataOutputStream.writeShort(short1.intValue());
      else if (value instanceof Character character)
        m_dataOutputStream.writeChar(character.charValue());
      else if (value instanceof Integer integer)
        m_dataOutputStream.writeInt(integer.intValue());
      else if (value instanceof Long long1)
        m_dataOutputStream.writeLong(long1.longValue());
      else if (value instanceof Float float1)
        m_dataOutputStream.writeFloat(float1.floatValue());
      else if (value instanceof Double double1)
        m_dataOutputStream.writeDouble(double1.doubleValue());
      else if (value instanceof byte[] bytes)
        m_dataOutputStream.write(bytes, 0, bytes.length);
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(exception);
      throw exception;
    }

    throw new MessageFormatException("[" + value.getClass().getName() + "] is not a valid type");
  }

  /**
   * Change this byte message to read-only mode and start reading from the beginning.
   *
   * @throws JMSException exception in operation.
   */
  public void reset() throws JMSException {
    try {
      m_readOnly = true;
      byte[] content = m_byteArrayOutputStream.toByteArray();
      m_bodyLength = content.length;
      m_dataInputStream = new DataInputStream(new ByteArrayInputStream(content));
      m_dataOutputStream.close();
      m_dataOutputStream = null;
      m_byteArrayOutputStream = null;
    } catch (IOException e) {
      JMSException exception = new JMSException(e.getMessage());
      exception.setLinkedException(e);
      throw exception;
    }
  }

  /**
   * Clear this byte message.
   *
   * @throws JMSException exception in operation.
   */
  public void clearBody() throws JMSException {
    try {
      if (m_dataInputStream != null) m_dataInputStream.close();
      if (m_dataOutputStream != null) m_dataOutputStream.close();

      m_readOnly = false;
      m_byteArrayOutputStream = new ByteArrayOutputStream();
      m_dataOutputStream = new DataOutputStream(m_byteArrayOutputStream);
      m_dataInputStream = null;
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
   * Release the resources used by this byte message.
   *
   * @throws Throwable exception in operation.
   */
  protected void finalize() throws Throwable {
    if (m_dataInputStream != null) m_dataInputStream.close();
    if (m_dataOutputStream != null) m_dataOutputStream.close();
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private boolean m_readOnly;

  private long m_bodyLength;

  private DataInputStream m_dataInputStream;

  private DataOutputStream m_dataOutputStream;

  private ByteArrayOutputStream m_byteArrayOutputStream;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
