package com.edu.dsa;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class Crypto {
	private static final byte[] iv = { 11, 22, 33, 44, 99, 88, 77, 66 };

	public static void main(String[] args) throws Exception {
		String clearTextFile = "/home/blockchain/Desktop/hadia/com.edu.dsa/com.edu.dsa/file handler.html";
		String decclearTextFile = "/home/blockchain/Desktop/hadia/com.edu.dsa/com.edu.dsa/dfile handler.html";
		String encryptedTextFile = "/home/blockchain/Desktop/hadia/com.edu.dsa/com.edu.dsa/efile handler.html";
		SecretKey key = KeyGenerator.getInstance("DES").generateKey();
		
		String encoded = new String(Base64.getEncoder().encode(key.getEncoded()));
		System.out.println(encoded.length());
		
		String hash = new Crypto().applySenderCrypto(clearTextFile, encryptedTextFile, key);
		System.out.println(hash.length());
		SecretKey originalKey = new SecretKeySpec(key.getEncoded(), 0, key.getEncoded().length, "DES");
		System.out.println(
				new Crypto().applyReceiverCrypto(encryptedTextFile, decclearTextFile, originalKey, hash));

	}

	public String applySenderCrypto(String clearTextFile, String encryptedTextFile, SecretKey key) throws Exception {
		encrypt(new FileInputStream(clearTextFile), new FileOutputStream(encryptedTextFile), key);
		Path path = Paths.get(encryptedTextFile);
		byte[] data = Files.readAllBytes(path);
		String hashValue = generateHash(data);
		return hashValue;
	}

	public String applyUploadCrypto(InputStream inputStream, String encryptedTextFile, SecretKey key) throws Exception {
		encrypt(inputStream, new FileOutputStream(encryptedTextFile), key);
		Path path = Paths.get(encryptedTextFile);
		byte[] data = Files.readAllBytes(path);
		String hashValue = generateHash(data);
		return hashValue;
	}
	
	public boolean applyReceiverCrypto(String encryptedTextFile, String clearTextFile, SecretKey key, String hashValue)
			throws Exception {
		Path path = Paths.get(encryptedTextFile);
		byte[] data = Files.readAllBytes(path);
		boolean result = verifyHash(data, hashValue);
		if (!result) {
			return false;
		}
		decrypt(new FileInputStream(encryptedTextFile), new FileOutputStream(clearTextFile), key);
		return true;
	}

	private String generateHash(byte[] message) throws Exception {

		// getInstance() method is called with algorithm SHA-1
		MessageDigest md = MessageDigest.getInstance("SHA-1");

		// digest() method is called
		// to calculate message digest of the input string
		// returned as array of byte
		byte[] messageDigest = md.digest(message);

		// Convert byte array into signum representation
		BigInteger no = new BigInteger(1, messageDigest);

		// Convert message digest into hex value
		String hashtext = no.toString(16);

		// Add preceding 0s to make it 32 bit
		while (hashtext.length() < 32) {
			hashtext = "0" + hashtext;
		}

		// return the HashText
		return hashtext;
	}

	private boolean verifyHash(byte[] message, String receivedHash) throws Exception {

		// getInstance() method is called with algorithm SHA-1
		MessageDigest md = MessageDigest.getInstance("SHA-1");

		// digest() method is called
		// to calculate message digest of the input string
		// returned as array of byte
		byte[] messageDigest = md.digest(message);

		// Convert byte array into signum representation
		BigInteger no = new BigInteger(1, messageDigest);

		// Convert message digest into hex value
		String hashtext = no.toString(16);

		// Add preceding 0s to make it 32 bit
		while (hashtext.length() < 32) {
			hashtext = "0" + hashtext;
		}

		// return the HashText
		return hashtext.equals(receivedHash);
	}

	private void encrypt(InputStream is, OutputStream os, SecretKey key) throws IOException {
		try {
			AlgorithmParameterSpec paramSpec = new IvParameterSpec(iv);
			// get Cipher instance and initiate in encrypt mode
			Cipher encryptCipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
			encryptCipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
			// create CipherOutputStream to encrypt the data using encryptCipher
			os = new CipherOutputStream(os, encryptCipher);
			writeData(is, os);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void decrypt(InputStream is, OutputStream os, SecretKey key) throws IOException {
		try {
			// key = KeyGenerator.getInstance("DES").generateKey();
			AlgorithmParameterSpec paramSpec = new IvParameterSpec(iv);
			Cipher decryptCipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
			decryptCipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
			is = new CipherInputStream(is, decryptCipher);
			writeData(is, os);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	// utility method to read data from input stream and write to output stream
	private void writeData(InputStream is, OutputStream os) throws IOException {
		byte[] buf = new byte[1024];
		int numRead = 0;
		// read and write operation
		while ((numRead = is.read(buf)) >= 0) {
			os.write(buf, 0, numRead);
		}
		os.close();
		is.close();
	}
}
