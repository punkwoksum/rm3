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
package hk.gov.gcis.rm.keyservice.webserver.cdi.bean;

//import Java standard package(s) -- BEGIN
import java.text.SimpleDateFormat;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
import hk.gov.gcis.rm.common.javaee.EnvPropertiesBase;
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.webserver.struts.action.WebConstants;
//import module package(s) -- END

/**
 * Common bean.<br/>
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
@ApplicationScoped
@Named("gcis_rm_keyservice_admin_common")
public class Common extends EnvPropertiesBase {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  public String getImagePath() {
    return FacesContext.getCurrentInstance().getExternalContext().getRequestContextPath()  + "/images";
  }

  public SimpleDateFormat getOrigDf() {
    return new SimpleDateFormat(WebConstants.SYSTEM_DATE_TIME_FORMAT);
  }

  public SimpleDateFormat getDf() {
    return new SimpleDateFormat(WebConstants.KEY_SERVICE_DATE_TIME_FORMAT);
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
