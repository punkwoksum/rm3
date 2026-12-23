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

import jakarta.jms.Destination;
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
 * Simulated JMS Message for schedulers.<br/>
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
public class Message implements jakarta.jms.Message, Serializable {
    //public constant(s) -- BEGIN
    //public constant(s) -- END

    //public data member(s) -- BEGIN
    //public data member(s) -- END

    //public method(s) -- BEGIN
    /**
     * Constructor.
     */
    public Message() {}

    /**
     * Get the JMS identifier.
     *
     * For schedulable JMS message, JMS identifier is not support.
     *
     * @return JMS message ID.
     *
     * @throws JMSException exception in operation.
     */
    public String getJMSMessageID() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most comsumer methods are not support");
    }

    /**
     * Set the JMS identifier.
     *
     * For schedulable JMS message, JMS identifier is not support.
     *
     * @param id JMS message ID.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSMessageID(String id) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Get the JMS timestamp.
     *
     * For schedulable JMS message, JMS timestamp is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public long getJMSTimestamp() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most consumer methods are not support");
    }

    /**
     * Set the JMS timestamp.
     *
     * For schedulable JMS message, JMS timestamp is not support.
     *
     * @param timestamp This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSTimestamp(long timestamp) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Get the JMS correlation identifier in byte format.
     *
     * For schedulable JMS message, JMS correlation identifier is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public byte[] getJMSCorrelationIDAsBytes() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Provider native ID is not support");
    }

    /**
     * Set the JMS correlation identifier in byte format.
     *
     * For schedulable JMS message, JMS correlation identifier is not support.
     *
     * @param correlationID This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSCorrelationIDAsBytes(byte[] correlationID) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Provider native ID is not support");
    }

    /**
     * Get the JMS correlation identifier.
     *
     * For schedulable JMS message, JMS correlation identifier is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public String getJMSCorrelationID() throws JMSException {
        return m_correlationID;
    }

    /**
     * Set the JMS correlation identifier.
     *
     * For schedulable JMS message, JMS correlation identifier is not support.
     *
     * @param correlationID This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSCorrelationID(String correlationID) throws JMSException {
        m_correlationID = correlationID;
    }

    /**
     * Get the JMS reply to destination.
     *
     * For schedulable JMS message, JMS reply to destination is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public Destination getJMSReplyTo() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Reply to is not support");
    }

    /**
     * Set the JMS reply to destination.
     *
     * For schedulable JMS message, JMS reply to destination is not support.
     *
     * @param replyTo This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSReplyTo(Destination replyTo) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Reply to is not support");
    }

    /**
     * Get the JMS destination.
     *
     * For schedulable JMS message, JMS destination is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public Destination getJMSDestination() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Set the JMS destination.
     *
     * For schedulable JMS message, JMS destination is not support.
     *
     * @param destination This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSDestination(Destination destination) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Get the JMS delivery mode.
     *
     * For schedulable JMS message, JMS delivery mode is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public int getJMSDeliveryMode() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Set the JMS delivery mode.
     *
     * For schedulable JMS message, JMS delivery mode is not support.
     *
     * @param deliveryMode This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSDeliveryMode(int deliveryMode) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Get the JMS redelivered indicator.
     *
     * For schedulable JMS message, JMS redelivered indicator is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public boolean getJMSRedelivered() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Set the JMS redelivered indicator.
     *
     * For schedulable JMS message, JMS redelivered indicator is not support.
     *
     * @param redelivered This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSRedelivered(boolean redelivered) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Returns the type of the JMS.
     *
     * @return JMS type, topic or queue.
     *
     * @throws JMSException exception in operation.
     */
    public String getJMSType() throws JMSException {
        return m_type;
    }

    /**
     * Set the type of the JMS.
     *
     * @param type JMS type, topic or queue.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSType(String type) throws JMSException {
        m_type = type;
    }

    /**
     * Get the expiration time of the JMS.
     *
     * For schedulable JMS message, JMS expiration time is not support.
     *
     * @return  This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public long getJMSExpiration() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Set the expiration time of the JMS.
     *
     * For schedulable JMS message, JMS expiration time is not support.
     *
     * @param expiration This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSExpiration(long expiration) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Get the priority of this JMS message.
     *
     * For schedulable JMS message, JMS priority is not support.
     *
     * @return This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public int getJMSPriority() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Set the priority of this JMS message.
     *
     * For schedulable JMS message, JMS priority is not support.
     *
     * @param priority This method is not supported.
     *
     * @throws JMSException exception in operation.
     */
    public void setJMSPriority(int priority) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Clear all properties in this JMS message.
     *
     * @throws JMSException exception in operation.
     */
    public void clearProperties() throws JMSException {
        m_propertiesMap.clear();
    }

    /**
     * Checks the existence of a property with the specified name.
     *
     * @param name name of property to be checked.
     *
     * @return true if the property exists, false otherwise.
     *
     * @throws JMSException exception in operation.
     */
    public boolean propertyExists(String name) throws JMSException {
        return m_propertiesMap.containsKey(name);
    }

    /**
     * Returns the boolean value with the specified property.
     *
     * @param name of the property.
     *
     * @return the boolean value.
     *
     * @throws JMSException exception in operation.
     */
    public boolean getBooleanProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return Boolean.valueOf((String) object).booleanValue();

        if (object instanceof Boolean boolean1)
            return boolean1.booleanValue();
        else if (object instanceof String string)
            return Boolean.valueOf(string).booleanValue();
        else
            throw new MessageFormatException("Cannot convert property [" + name + "] to boolean value");
    }

    /**
     * Returns the byte value with the specified property.
     *
     * @param name of the property.
     *
     * @return the byte value.
     *
     * @throws JMSException exception in operation.
     */
    public byte getByteProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return Byte.valueOf((String) object).byteValue();

        if (object instanceof Byte byte1)
            return byte1.byteValue();
        else if (object instanceof String string)
            return Byte.valueOf(string).byteValue();
        else
            throw new MessageFormatException("Cannot convert property [" + name + "] to byte value");
    }

    /**
     * Returns the short value with the specified property.
     *
     * @param name of the property.
     *
     * @return the short value.
     *
     * @throws JMSException exception in operation.
     */
    public short getShortProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return Short.valueOf((String) object).shortValue();

        if (object instanceof Short short1)
            return short1.shortValue();
        else if (object instanceof String string)
            return Short.valueOf(string).shortValue();
        else if (object instanceof Byte byte1)
            return byte1.shortValue();
        else
            throw new MessageFormatException("Cannot convert property [" + name + "] to short value");
    }

    /**
     * Returns the integer value with the specified property.
     *
     * @param name of the property.
     *
     * @return the integer value.
     *
     * @throws JMSException exception in operation.
     */
    public int getIntProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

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
            throw new MessageFormatException("Cannot convert property [" + name + "] to int value");
    }

    /**
     * Returns the long value with the specified property.
     *
     * @param name of the property.
     *
     * @return the long value.
     *
     * @throws JMSException exception in operation.
     */
    public long getLongProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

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
            throw new MessageFormatException("Cannot convert property [" + name + "] to long value");
    }

    /**
     * Returns the float value with the specified property.
     *
     * @param name of the property.
     *
     * @return the float value.
     *
     * @throws JMSException exception in operation.
     */
    public float getFloatProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return Float.valueOf((String) object).floatValue();

        if (object instanceof Float float1)
            return float1.floatValue();
        else if (object instanceof String string)
            return Float.valueOf(string).floatValue();
        else
            throw new MessageFormatException("Cannot convert property [" + name + "] to float value");
    }

    /**
     * Returns the double value with the specified property.
     *
     * @param name of the property.
     *
     * @return the double value.
     *
     * @throws JMSException exception in operation.
     */
    public double getDoubleProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return Double.valueOf((String) object).doubleValue();

        if (object instanceof Double double1)
            return double1.doubleValue();
        else if (object instanceof String string)
            return Double.valueOf(string).doubleValue();
        else if (object instanceof Float float1)
            return float1.doubleValue();
        else
            throw new MessageFormatException("Cannot convert property [" + name + "] to double value");
    }

    /**
     * Returns the string with the specified property.
     *
     * @param name of the property.
     *
     * @return the string.
     *
     * @throws JMSException exception in operation.
     */
    public String getStringProperty(String name) throws JMSException {
        Object object = m_propertiesMap.get(name);

        if (object == null) return null;

        if (object instanceof String string)
            return string;
        else if (object instanceof Boolean boolean1)
            return boolean1.toString();
        else if (object instanceof Byte byte1)
            return byte1.toString();
        else if (object instanceof Short short1)
            return short1.toString();
        else if (object instanceof Integer integer)
            return integer.toString();
        else if (object instanceof Long long1)
            return long1.toString();
        else if (object instanceof Float float1)
            return float1.toString();
        else if (object instanceof Double double1)
            return double1.toString();
        else
            throw new MessageFormatException("Property [" + name + "] which is a [" + object.getClass().getName() + "] is not support");
    }

    /**
     * Returns the object with the specified property.
     *
     * @param name of the property.
     *
     * @return the object.
     *
     * @throws JMSException exception in operation.
     */
    public Object getObjectProperty(String name) throws JMSException {
        return m_propertiesMap.get(name);
    }

    /**
     * Returns all property names.
     *
     * @return all property names.
     *
     * @throws JMSException exception in operation.
     */
    public Enumeration getPropertyNames() throws JMSException {
        return m_propertiesMap.keys();
    }

    /**
     * Associates a boolean value with the specified property name.
     *
     * @param name name of the property.
     * @param value the boolean value.
     *
     * @throws JMSException exception in operation.
     */
    public void setBooleanProperty(String name, boolean value) throws JMSException {
        m_propertiesMap.put(name, Boolean.valueOf(value));
    }

    /**
     * Associates a byte value with the specified property name.
     *
     * @param name name of the property.
     * @param value the byte value.
     *
     * @throws JMSException exception in operation.
     */
    public void setByteProperty(String name, byte value) throws JMSException {
        m_propertiesMap.put(name, Byte.valueOf(value));
    }

    /**
     * Associates a short value with the specified property name.
     *
     * @param name name of the property.
     * @param value the short value.
     *
     * @throws JMSException exception in operation.
     */
    public void setShortProperty(String name, short value) throws JMSException {
        m_propertiesMap.put(name, Short.valueOf(value));
    }

    /**
     * Associates an integer value with the specified property name.
     *
     * @param name name of the property.
     * @param value the integer value.
     *
     * @throws JMSException exception in operation.
     */
    public void setIntProperty(String name, int value) throws JMSException {
        m_propertiesMap.put(name, Integer.valueOf(value));
    }

    /**
     * Associates a long value with the specified property name.
     *
     * @param name name of the property.
     * @param value the long value.
     *
     * @throws JMSException exception in operation.
     */
    public void setLongProperty(String name, long value) throws JMSException {
        m_propertiesMap.put(name, Long.valueOf(value));
    }

    /**
     * Associates a float value with the specified property name.
     *
     * @param name name of the property.
     * @param value the float value.
     *
     * @throws JMSException exception in operation.
     */
    public void setFloatProperty(String name, float value) throws JMSException {
        m_propertiesMap.put(name, Float.valueOf(value));
    }

    /**
     * Associates a double value with the specified property name.
     *
     * @param name name of the property.
     * @param value the double value.
     *
     * @throws JMSException exception in operation.
     */
    public void setDoubleProperty(String name, double value) throws JMSException {
        m_propertiesMap.put(name, Double.valueOf(value));
    }

    /**
     * Associates a string with the specified property name.
     *
     * @param name name of the property.
     * @param value the string.
     *
     * @throws JMSException exception in operation.
     */
    public void setStringProperty(String name, String value) throws JMSException {
        m_propertiesMap.put(name, value);
    }

    /**
     * Associates an object with the specified property name.
     *
     * @param name name of the property.
     * @param value the object.
     *
     * @throws JMSException exception in operation.
     */
    public void setObjectProperty(String name, Object value) throws JMSException {
        if (!(value instanceof String) && !(value instanceof Boolean) && !(value instanceof Byte)
            && !(value instanceof Short) && !(value instanceof Integer) && !(value instanceof Long)
            && !(value instanceof Float) && !(value instanceof Double))
            throw new MessageFormatException("[" + value.getClass().getName() + "] is not a valid property type");

        m_propertiesMap.put(name, value);
    }

    /**
     * Acknowledge the receive of the message.
     *
     * For schedulable JMS message, this method is not support.
     *
     * @throws JMSException exception in operation.
     */
    public void acknowledge() throws JMSException {
        throw new JMSException("This class is only a simulated JMS Message class. Most comsumer methods are not support");
    }

    /**
     * Clear the body of this JMS message.
     *
     * @throws JMSException exception in operation.
     */
    public void clearBody() throws JMSException {}
    
    @Override
    public <T> T getBody(Class<T> arg0) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    @Override
    public long getJMSDeliveryTime() throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    @Override
    public boolean isBodyAssignableTo(Class arg0) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    @Override
    public void setJMSDeliveryTime(long arg0) throws JMSException {
        throw new UnsupportedOperationException("This class is only a simulated JMS Message class. Most JMS vendor methods are not support");
    }

    /**
     * Remove any value associated with the specified property name.
     *
     * @param name the property name.
     *
     * @return the value associated with the specified property name.
     */
    public Object removeProperty(String name) {
        return m_propertiesMap.remove(name);
    }
    //public method(s) -- END

    //protected constant(s) -- BEGIN
    //protected constant(s) -- END

    //protected method(s) -- BEGIN
    //protected method(s) -- END

    //private method(s) -- BEGIN
    //private method(s) -- END

    //private data member(s) -- BEGIN
    private Hashtable m_propertiesMap = new Hashtable();

    private String m_correlationID = null;

    private String m_type = null;
    //private data member(s) -- END

    //private constant(s) -- BEGIN
    //private constant(s) -- END
}
