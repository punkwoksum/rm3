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
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
//import Java standard package(s) -- END

//import third-party package(s) -- BEGIN
//import third-party package(s) -- END

//import internal library package(s) -- BEGIN
//import internal library package(s) -- END

//import module package(s) -- BEGIN
import hk.gov.gcis.rm.keyservice.jpa.KeyStoreIndex;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreIndexVO;
import hk.gov.gcis.rm.keyservice.vo.KeyStoreInfoVO;
//import module package(s) -- END

/**
 * KeyStoreIndexAssembler.<br/>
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
public class KeyStoreIndexAssembler {
  //public constant(s) -- BEGIN
  //public constant(s) -- END

  //public data member(s) -- BEGIN
  //public data member(s) -- END

  //public method(s) -- BEGIN
  /**
   * Assemble a keyStoreInfoMap map.
   *
   * @param itor Takes an Iterator of KeyStoreIndex  (from DAO)
   *
   * @return LinkedHashMap of ( keyStoreIndexID, KeyStoreIndexVO )
   */
  public static Map<String, KeyStoreIndexVO> assemble(Iterator<KeyStoreIndex> itor) {
    LinkedHashMap<String, KeyStoreIndexVO> results = new LinkedHashMap<String, KeyStoreIndexVO>();

    if (itor == null || !itor.hasNext())
      return results;

    HashMap<String, KeyStoreInfoVO> keyStoreInfoMap = new HashMap<String, KeyStoreInfoVO>();

    while (itor.hasNext()) {
      KeyStoreIndex ksi = itor.next();
      KeyStoreIndexVO ksiVO = new KeyStoreIndexVO();

      ksiVO.setKeyStoreIndexID(ksi.getKeyStoreIndexId());
      ksiVO.setFriendlyAlias(ksi.getFriendlyAlias());
      ksiVO.setValidFrom(ksi.getValidFrom());
      ksiVO.setValidTo(ksi.getValidTo());
      ksiVO.setIssuerName(ksi.getIssuerName());
      ksiVO.setRealAlias(ksi.getRealAlias());
      ksiVO.setStatus(ksi.getStatus().toString());
      ksiVO.setSignature(ksi.getSignature());
      ksiVO.setLastUpdateDt(ksi.getLastUpdateTime());

      KeyStoreInfoVO ksInfoVO = null;
      if (keyStoreInfoMap.containsKey(ksi.getKeyStoreInfo().getKeyStoreInfoId()))
        ksInfoVO = (KeyStoreInfoVO) keyStoreInfoMap.get(ksi.getKeyStoreInfo().getKeyStoreInfoId());
      else {
        ksInfoVO = KeyStoreInfoAssembler.assemble(ksi.getKeyStoreInfo());
        keyStoreInfoMap.put(ksiVO.getKeyStoreIndexID(), ksInfoVO);
      }
      ksiVO.setKsInfo(ksInfoVO);

      results.put(ksiVO.getKeyStoreIndexID(), ksiVO);
    }
    return results;
  }
  //public method(s) -- END

  //protected constant(s) -- BEGIN
  //protected constant(s) -- END

  //protected method(s) -- BEGIN
  //protected method(s) -- END

  //private method(s) -- BEGIN
  private KeyStoreIndexAssembler() {}
  //private method(s) -- END

  //private data member(s) -- BEGIN
  //private data member(s) -- END

  //private constant(s) -- BEGIN
  //private constant(s) -- END
}
