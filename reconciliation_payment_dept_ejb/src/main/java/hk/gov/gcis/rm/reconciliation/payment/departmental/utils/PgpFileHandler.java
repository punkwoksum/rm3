package hk.gov.gcis.rm.reconciliation.payment.departmental.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.security.Security;
import java.security.SignatureException;
import java.text.MessageFormat;
import java.text.ParseException;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.bouncycastle.openpgp.PGPCompressedData;
import org.bouncycastle.openpgp.PGPEncryptedDataList;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPLiteralData;
import org.bouncycastle.openpgp.PGPObjectFactory;
import org.bouncycastle.openpgp.PGPOnePassSignature;
import org.bouncycastle.openpgp.PGPOnePassSignatureList;
import org.bouncycastle.openpgp.PGPPrivateKey;
import org.bouncycastle.openpgp.PGPPublicKey;
import org.bouncycastle.openpgp.PGPPublicKeyEncryptedData;
import org.bouncycastle.openpgp.PGPPublicKeyRingCollection;
import org.bouncycastle.openpgp.PGPSecretKey;
import org.bouncycastle.openpgp.PGPSecretKeyRingCollection;
import org.bouncycastle.openpgp.PGPSignature;
import org.bouncycastle.openpgp.PGPSignatureList;
import org.bouncycastle.openpgp.PGPUtil;
import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptor;
import org.bouncycastle.openpgp.operator.bc.BcPBESecretKeyDecryptorBuilder;
import org.bouncycastle.openpgp.operator.bc.BcPGPDigestCalculatorProvider;
import org.bouncycastle.openpgp.operator.jcajce.JcaKeyFingerprintCalculator;
import org.bouncycastle.openpgp.operator.jcajce.JcaPGPContentVerifierBuilderProvider;
import org.bouncycastle.openpgp.operator.jcajce.JcePublicKeyDataDecryptorFactoryBuilder;
import org.bouncycastle.util.io.Streams;

import hk.gov.gcis.rm.common.logging.Logger;

/**
 * Assumption:
 * 1. FI file format string should place the following place holder
 * {0} should be placed the file generation date
 * {1} should be placed the merchant id
 * 2. Only the first entry of PGP file will be handled
 */
public class PgpFileHandler {
    private static final Logger logger = Logger.getLogger(PgpFileHandler.class);

    static {
        try {
            Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
            
        } catch (Exception e) {
            logger.logWarn("Unexpected exception occurs when adding BouncyCastleProvider", e);
        }
    }
    
	private PGPPrivateKey findSecretKey(PGPSecretKeyRingCollection pgpSec, long keyID, char[] pass) throws PGPException {
		PGPSecretKey pgpSecKey = pgpSec.getSecretKey(keyID);
		if (pgpSecKey == null) {
			return null;
		}

		PBESecretKeyDecryptor decryptor = new BcPBESecretKeyDecryptorBuilder(new BcPGPDigestCalculatorProvider()).build(pass);
		return pgpSecKey.extractPrivateKey(decryptor);
	}

    public File decrypt(File pgpFile, String pgpFileNameFormat, File outputFolder, String outputNameFormat,
                        File privateKey, String password, File senderPublicKey) throws IOException, PGPException, SignatureException {
        return decrypt(pgpFile, pgpFileNameFormat, outputFolder, outputNameFormat, privateKey, password, senderPublicKey, true);
    }

	public File decrypt(File pgpFile, String pgpFileNameFormat, File outputFolder, String outputNameFormat, 
                        File privateKey, String password, File senderPublicKey, boolean extZipFile) throws IOException, PGPException,
                                                                                                           SignatureException {
		logger.logDebug("==>PgpFileHandler.decrypt()");

		File returnValue = null;

		InputStream inFileStream = new FileInputStream(pgpFile);
		InputStream keyIn = new FileInputStream(privateKey);
		InputStream publicKeyIn = new FileInputStream(senderPublicKey);
		InputStream inStream = PGPUtil.getDecoderStream(inFileStream);
		PGPObjectFactory pgpF = new PGPObjectFactory(inStream, new JcaKeyFingerprintCalculator());
		InputStream clear=null;
		try {
			PGPEncryptedDataList enc;
			Object o = pgpF.nextObject();
			//
			// the first object might be a PGP marker packet.
			//
			if (o instanceof PGPEncryptedDataList list) {
				enc = list;
			} else {
				enc = (PGPEncryptedDataList) pgpF.nextObject();
			}
			//
			// find the secret key
			//
			logger.logDebug(" find the secret key");
			Iterator iter = enc.getEncryptedDataObjects();
			PGPPrivateKey sKey = null;
			PGPPublicKeyEncryptedData pbe = null;
			PGPSecretKeyRingCollection pgpSec = new PGPSecretKeyRingCollection(
					PGPUtil.getDecoderStream(keyIn), new JcaKeyFingerprintCalculator());

			while (sKey == null && iter.hasNext()) {
				pbe = (PGPPublicKeyEncryptedData) iter.next();
				sKey = findSecretKey(pgpSec, pbe.getKeyID(),
						password.toCharArray());
			}

			if (sKey == null) {
				logger.logError("secret key for message not found");
				throw new IllegalArgumentException(
						"secret key for message not found.");
			}
			clear = pbe
					.getDataStream(new JcePublicKeyDataDecryptorFactoryBuilder()
							.setProvider("BC").build(sKey));

			PGPObjectFactory plainFact = new PGPObjectFactory(clear, new JcaKeyFingerprintCalculator());
			Object message = null;

			PGPOnePassSignatureList onePassSignatureList = null;
			PGPSignatureList signatureList = null;
			PGPCompressedData compressedData = null;

			message = plainFact.nextObject();
			ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();

			while (message != null) {
				if (message instanceof PGPCompressedData data) {
					logger.logDebug("message is compressed data");
					compressedData = data;
					plainFact = new PGPObjectFactory(
							compressedData.getDataStream(), new JcaKeyFingerprintCalculator());
					message = plainFact.nextObject();
				}

				if (message instanceof PGPLiteralData data) {
					logger.logDebug("message is literal data");
					// have to read it and keep it somewhere.
					Streams.pipeAll(
							data.getInputStream(),
							actualOutput);
				} else if (message instanceof PGPOnePassSignatureList list) {
					onePassSignatureList = list;
				} else if (message instanceof PGPSignatureList list) {
					signatureList = list;
				} else {
					throw new PGPException("message unknown message type.");
				}
				message = plainFact.nextObject();
			}
			actualOutput.close();

			//verify the signature
			PGPPublicKey publicKey = null;
			byte[] output = actualOutput.toByteArray();
			if (onePassSignatureList == null || signatureList == null) {
				logger.logDebug("Poor PGP. Signatures not found.");
				throw new PGPException("Poor PGP. Signatures not found.");
			} else {

				for (int i = 0; i < onePassSignatureList.size(); i++) {
					PGPOnePassSignature ops = onePassSignatureList.get(0);
					logger.logDebug("verifier : " + ops.getKeyID());
					PGPPublicKeyRingCollection pgpRing = new PGPPublicKeyRingCollection(
							PGPUtil.getDecoderStream(publicKeyIn), new JcaKeyFingerprintCalculator());
					publicKey = pgpRing.getPublicKey(ops.getKeyID());
					if (publicKey != null) {
						ops.init(new JcaPGPContentVerifierBuilderProvider()
								.setProvider("BC"), publicKey);
						ops.update(output);
						PGPSignature signature = signatureList.get(i);
						if (ops.verify(signature)) {
							Iterator userIds = publicKey.getUserIDs();
							while (userIds.hasNext()) {
								String userId = (String) userIds.next();
								logger.logDebug("Signed by " + userId);
							}
							logger.logDebug("Signature verified");
						} else {
							logger.logDebug("Signature verification failed");
							throw new SignatureException(
									"Signature verification failed");
						}
					}
				}
				logger.logDebug("check integerity");

				//check integrity
				if (pbe.isIntegrityProtected() && !pbe.verify()) {
					throw new PGPException(
							"Data is integrity protected but integrity is lost.");
				} else if (publicKey == null) {
					logger.logDebug("Signature not found for integrity checking");
					throw new SignatureException("Signature not found");
				}
                
                String targetFileName = prepareOutputFileName(pgpFile, pgpFileNameFormat, outputNameFormat);
                if (extZipFile) {
                    logger.logDebug("try to decompress the file");
                    returnValue = decompress1Entry(new ByteArrayInputStream(output), outputFolder, targetFileName);
                    
                } else {
                    returnValue = Path.of(outputFolder.getPath(), targetFileName).toFile();
                    try (FileOutputStream fos = new FileOutputStream(returnValue)) {
                        fos.write(output);
                    }
                }
			}
            
		} finally {
			closeInputStream(clear);
			closeInputStream(inStream);
			closeInputStream(publicKeyIn);
			closeInputStream(keyIn);
			closeInputStream(inFileStream);
		}
		logger.logDebug("<==PgpFileHandler.decrypt()");
		return returnValue;
	}

	private void closeInputStream(InputStream is){
		if (is != null) {
			try{
				is.close();
			}catch (Exception e){
				logger.logDebug("Error when closing InputStream:" + e, e);
			}
		}
	}

	private File decompress1Entry(ByteArrayInputStream bais, File outputFolder,
			String decompressFileName) {
		logger.logDebug("==>PgpFileHandler.decompress()");
		//		ArrayList returnArray = new ArrayList();
		byte[] buffer = new byte[1024];
		File returnValue = null;
		ZipInputStream zis = null;
		try {
			//create output directory is not exists
			if (!outputFolder.exists()) {
				outputFolder.mkdir();
			}

			//get the zip file content
			zis = new ZipInputStream(bais);
			//get the zipped file list entry
			ZipEntry ze = zis.getNextEntry();

			while (ze != null) {
				returnValue = new File(outputFolder + File.separator
						+ decompressFileName);

				logger.logDebug("output file: " + returnValue.getAbsoluteFile());

				//create all non exists folders
				//else you will hit FileNotFoundException for compressed folder
				new File(returnValue.getParent()).mkdirs();

				FileOutputStream fos = null;
				try{
					fos = new FileOutputStream(returnValue);
					int len;
					while ((len = zis.read(buffer)) > 0) {
						fos.write(buffer, 0, len);
					}
				}catch(Exception e){
					e.printStackTrace();
				}finally{
					if(fos!=null){
						fos.close();
					}
				}
				break;

			}

			zis.closeEntry();
		} catch (IOException ex) {
			ex.printStackTrace();
		}finally{
			if(zis!=null){
				try {
					zis.close();
				} catch (IOException ignore) {
				}
			}
		}
		logger.logDebug("<==PgpFileHandler.decompress()");
		return returnValue;
	}

	private String prepareOutputFileName(File pgpFile, String pgpFileNameFormat,
                                         String outputNameFormat) {

		Object[] obj = parsePgpFileName(pgpFile, pgpFileNameFormat);

		logger.logDebug("genDateString=" + obj[0]);
		logger.logDebug("merchantId=" + obj[1]);
		return MessageFormat.format(outputNameFormat, obj);

	}

	private Object[] parsePgpFileName(File pgpFile, String pgpFileNameFormat) {
		String fileName = pgpFile.getName();

		MessageFormat format = new MessageFormat(pgpFileNameFormat);
		Object[] returnValue = null;
		try {
			returnValue = format.parse(fileName);

		} catch (ParseException e) {
			logger.logDebug("pgp file:" + fileName + " is not in format:"
					+ pgpFileNameFormat);
			e.printStackTrace();
		}

		return returnValue;
	}
}
