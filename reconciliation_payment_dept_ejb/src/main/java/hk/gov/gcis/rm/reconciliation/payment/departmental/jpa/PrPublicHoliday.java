/********************************************
 * Copyright (c) 2013 The Government of the Hong Kong Special Administrative Region. All Rights Reserved.
 *
 * Contractor: Hewlett-Packard HK SAR Limited
 *
 * Project: Reference Modules For e-Government Applications and Reference Payment Interfaces
 *
 * Reference Modules: Payment Reconciliation Module
 *
 * Author: So Siu Kai
 *
 * Creation Date: 2013/12/25
 * Last Update Date: $Date$
 *
 ********************************************/
package hk.gov.gcis.rm.reconciliation.payment.departmental.jpa;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import static jakarta.persistence.TemporalType.DATE;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.jpa.EntityBase;

//import internal library package(s) -- END

//import module package(s) -- BEGIN
//import module package(s) -- END

/**
 * JPA entity class for public holiday.<br/>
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
@Entity(name="hk_gov_gcis_rm_reconciliation_payment_departmental_jpa_PrPublicHoliday")
@Table(name="PR_PUBLIC_HOLIDAY")
public class PrPublicHoliday extends EntityBase implements Serializable {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public PrPublicHoliday() {
  }

  public PrPublicHoliday(Date holidayDay) {
    m_holidayDay = holidayDay;
  }

  public PrPublicHoliday(Date holidayDay, String description) {
    m_holidayDay = holidayDay;
    m_description = description;
  }

  @Id
  @Temporal(DATE)
  @Column(name="HOLIDAY_DAY", nullable=false)
  public Date getHolidayDay() {
    return m_holidayDay;
  }

  public void setHolidayDay(Date holidayDay) {
    m_holidayDay = holidayDay;
  }

  @Column(name="DESCRIPTION", length=128)
  public String getDescription() {
    return m_description;
  }

  public void setDescription(String description) {
    m_description = description;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  private Date m_holidayDay;
  private String m_description;
	//private data member(s) -- END

	//private constant(s) -- BEGIN
	@Serial
	private static final long serialVersionUID = 1L;
  //private constant(s) -- END
}
