package hk.gov.gcis.rm.reconciliation.payment.departmental.utils.fihandler;

import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IFIFileDetailDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.service.dao.IPaymentReconDAO;
import hk.gov.gcis.rm.reconciliation.payment.departmental.vo.MerchantFiProperties;

import java.io.File;

/**
 * The Interface IFiHandler.
 */
public interface IFiHandler {

  /**
   * Set FI file Detail DAO.
   *
   * @throws Exception the exception
   */
  public void setFIFileDetailDAO(IFIFileDetailDAO fiFileDetailDAO) throws Exception;

  /**
   * Set payment recon DAO.
   *
   * @throws Exception the exception
   */
  public void setPaymentReconDAO(IPaymentReconDAO paymentReconDAO) throws Exception;

	/**
	 * Import FI reconciliation file.
	 *
	 * @throws Exception the exception
	 */
	public void importFIReconFile() throws Exception;

	/**
	 * Pre-process working folder.
	 *
	 * @param folder the folder
	 * @return isPreProcessingSuccessful
	 * @throws Exception the exception
	 */
	public boolean preprocessWorkingFolder(File folder) throws Exception;

	/**
	* Gets the merchant FI properties.
	*
	* @return the merchant FI properties
	*/
	public MerchantFiProperties getMerchantFiProperties();

	/**
	* Gets the all decrypted file format list.
	*
	* @return the all decrypted file format list
	*/
	public String[] getAllDecryptedFileFormatList();

	/**
	 * Gets the all FI file format will be import database.
	 *
	 * @return the all FI file format will be import database
	 */
	public String[] getAllFiFileFormatWillBeImportDB();

	/**
	 * Gets the all FI file related format.
	 *
	 * @return the all FI file related format
	 */
	public String[] getAllFiFileRelatedFormat();

}
