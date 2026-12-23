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
package hk.gov.gcis.rm.common.javaee.jpa;

//import Java standard package(s) -- BEGIN
import java.io.Serializable;
import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.LogBase;
//import module package(s) -- END

/**
 * Base class for all JPA entity classes.<br/>
 * This class specify a common versioning timestamp column LAST_UPDATE_TIME for all child entities classes.
 * <br/>
 * Operation mode: Batch / Online<br/>
 * <br/>
 * <h3>Amendment History:</h3>
 * <p>
 * $Log$
 * Revision 1.2  2014/02/06 10:15:00  kai
 * According to JPA, persistence property accessor method must be public or protected.
 *
 * Revision 1.1  2014/01/28 10:21:26  kai
 * Updated to using JavaEE 6 technologies.
 *
 * </p>
 * <br/>
 * @version $Revision$<br/>
 * <br/>
 */
@MappedSuperclass
public abstract class EntityBase extends LogBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Get the last update time of this entity.<br/>
   * This value is also used for optimistic locking of this entity.
   * The database column name mapped for this field is LAST_UPDATE_DT.
   *
   * @return the last update time of this entity.
   */
  @Version
  @Column(name="LAST_UPDATE_DT", nullable=false)
  public Timestamp getLastUpdateTime() {
    return m_lastUpdateTime;
  }

  /**
   * Retrieve field values.
   *
   * @param fieldNames names of the fields to be retrieved.
   *
   * @return name-value pairs
   *
   * throws Exception operation failed.
   */
  public Map<String, Object> retrieve(Collection<String> fieldNames) throws Exception {
    try {
      Map<String, Object> result = new HashMap<String, Object>();
      for (String fieldName : fieldNames) {
        fieldName = fieldName.trim();
        String methodName = "get" + Character.toUpperCase(fieldName.charAt(0)) + fieldName.substring(1, fieldName.length());
        try {
          Method method = getClass().getMethod(methodName, new Class[0]);
          result.put(fieldName, method.invoke(this, new Object[0]));
        } catch (NoSuchMethodException e) {}
      }
      return result;
    } catch (RuntimeException e) {
      logWarn("Runtime exception raised in retrieve", e);
      throw e;
    } catch (Exception e) {
      logWarn("General exception raised in retrieve", e);
      throw e;
    }
  }

  /**
   * Update the fields, most likely persistent fields, of this entity bean.
   *
   * @param fields field names and their new values.
   *
   * @throws Exception Operation failed.
   */
  public void update(Map<String, Object> fields) throws Exception {
    try {
      for (String fieldName : fields.keySet()) {
        if (fieldName.equalsIgnoreCase("lastUpdateTime")) continue;

        Object fieldValue = fields.get(fieldName);
        fieldName = fieldName.trim();
        String methodName = "set" + Character.toUpperCase(fieldName.charAt(0)) + fieldName.substring(1, fieldName.length());
        Method method = null;
        if (fieldValue != null) {
          Class[] parameterTypes = new Class[1];
          parameterTypes[0] = fieldValue.getClass();
          try {
            method = getClass().getMethod(methodName, parameterTypes);
          } catch (NoSuchMethodException e) {}
        } else {
          Method[] methods = getClass().getMethods();
          for (int i = 0; i < methods.length; i++) {
            if (methods[i].getName().equals(methodName) && methods[i].getParameterTypes().length == 1) {
              method = methods[i];
              break;
            }
          }
        }

        if (method != null) {
          Object[] parameters = new Object[1];
          parameters[0] = fieldValue;
          method.invoke(this, parameters);
        }
      }
    } catch (RuntimeException e) {
      logWarn("Runtime exception raised in update", e);
      throw e;
    } catch (Exception e) {
      logWarn("General exception raised in update", e);
      throw e;
    }
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  protected void setLastUpdateTime(Timestamp lastUpdateTime) {
    m_lastUpdateTime = lastUpdateTime;
  }
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Timestamp m_lastUpdateTime;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
