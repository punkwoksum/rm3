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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean.keycert;

//import Java standard package(s) -- BEGIN
import java.io.Serializable;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * Validity date of keys and certificates.<br/>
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
public class ValidityDate extends EnvPropertiesBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public ValidityDate() {}

  public ValidityDate(String year, String month, String day, String hour, String minute, String second) {
    m_year = year;
    m_month = month;
    m_day = day;
    m_hour = hour;
    m_minute = minute;
    m_second = second;
  }

  public String getDay() {
    return m_day;
  }

  public void setDay(String day) {
    m_day = day;
  }

  public String getHour() {
    return m_hour;
  }

  public void setHour(String hour) {
    m_hour = hour;
  }

  public String getMinute() {
    return m_minute;
  }

  public void setMinute(String minute) {
    m_minute = minute;
  }

  public String getMonth() {
    return m_month;
  }

  public void setMonth(String month) {
    m_month = month;
  }

  public String getSecond() {
    return m_second;
  }

  public void setSecond(String second) {
    m_second = second;
  }

  public String getYear() {
    return m_year;
  }

  public void setYear(String year) {
    m_year = year;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private String m_day;
  private String m_hour;
  private String m_minute;
  private String m_month;
  private String m_second;
  private String m_year;
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
