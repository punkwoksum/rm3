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
package hk.gov.gcis.rm.keyservice.service.dao.assembler;

//import Java standard package(s) -- BEGIN
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreInfo;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreInfoVO;
//import module package(s) -- END

/**
 * KeyStoreInfoAssembler.<br/>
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
public class KeyStoreInfoAssembler {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Takes KeyStoreInfo and transfer the contents to KeyStoreInfoVO.
   * @param ksi KeyStoreInfo
   * @return KeyStoreInfoVO
   */
  public static KeyStoreInfoVO assemble(KeyStoreInfo ksi) {
    if (ksi == null)
      return null;

    KeyStoreInfoVO ksiVO = new KeyStoreInfoVO();
    ksiVO.setKeyStoreInfoID(ksi.getKeyStoreInfoId());
    ksiVO.setStoreType(ksi.getStoreType());
    ksiVO.setStoreLocation(ksi.getStoreLocation());
    ksiVO.setProvider(ksi.getProvider());
    ksiVO.setLastUpdateDt(ksi.getLastUpdateTime());

    return ksiVO;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private KeyStoreInfoAssembler() {}
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
