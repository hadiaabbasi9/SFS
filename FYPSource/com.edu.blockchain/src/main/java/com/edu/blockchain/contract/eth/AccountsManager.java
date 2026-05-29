package com.edu.blockchain.contract.eth;

import java.io.File;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

import org.apache.log4j.Logger;
import org.web3j.crypto.Credentials;
import org.web3j.crypto.WalletUtils;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.EthAccounts;

public class AccountsManager {

	private static Logger logger_ = Logger.getLogger(AccountsManager.class);
	
	public String createAccount(String walletDir, String username, String password) throws Exception {
		try {
			
			String userDir = walletDir+ username;
			System.err.println("User directory : "+new File(userDir).getAbsolutePath());
			if(!new File(userDir).exists()) {
				new File(userDir).mkdirs();
			}
			String path = "";
			
			String[] kidz = new File(userDir).list();
			if (Objects.isNull(kidz) || kidz.length == 0) {
				System.err.println("Creating new credentials !");
				logger_.debug("Creating new credentials !");
				path = WalletUtils.generateNewWalletFile(password, new File(userDir), false);
				System.err.println("Credentials created !");
			} else {
				System.err.println("Credentials already exisit !");
				logger_.debug("Credentials already exisit !");
				File fl[] = new File(userDir).listFiles();
				for (File f : fl) {
					if (f.getName().endsWith(".json")) {
						path = f.getName();
					}
				}
			}
			Credentials credentials = WalletUtils.loadCredentials(password, userDir  + "/" + path);
			return credentials.getAddress();
		} catch (Exception e) {
			logger_.error("Problems when creating credentials !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
	}	
	
	public Credentials getCredentials(String walletDir, String username, String password) throws Exception {
		try {
			String userDir = walletDir+ username;
			if(!new File(userDir).exists()) {
				new File(userDir).mkdirs();
			}
			String path = "";
			String[] kidz = new File(userDir).list();
			if (Objects.isNull(kidz) || kidz.length == 0) {
				logger_.debug("Creating new credentials in the wallet !");
				path = WalletUtils.generateNewWalletFile(password, new File(userDir), false);
			} else {
				logger_.debug("Credentials already exisit in the wallet !");
				File fl[] = new File(userDir).listFiles();
				for (File f : fl) {
					if (f.getName().endsWith(".json")) {
						path = f.getName();
					}
				}
			}
			return WalletUtils.loadCredentials(password, userDir + "/" + path);
		} catch (Exception e) {
			logger_.error("Problems when extracting (creating) credentials !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
	}
	
	public String createAccount(String walletDir, String password) throws Exception {
		try {
			if(!new File(walletDir).exists()) {
				new File(walletDir).mkdirs();
			}
			String[] kidz = new File(walletDir).list();
			String path = "";
			if (Objects.isNull(kidz) || new File(walletDir).list().length == 0) {
				logger_.debug("Creating new account in the wallet !");
				path = WalletUtils.generateNewWalletFile(password, new File(walletDir), false);
			} else {
				logger_.debug("Account already exisit in the wallet !");
				File fl[] = new File(walletDir).listFiles();
				for (File f : fl) {
					if (f.getName().endsWith(".json")) {
						path = f.getName();
					}
				}
			}
			Credentials credentials = WalletUtils.loadCredentials(password, walletDir + "/" + path);
			return credentials.getAddress();
		} catch (Exception e) {
			logger_.error("Problems when creating  account !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
	}	
	
	public Credentials getCredentials(String walletDir, String password) throws Exception {
		try {
			if(!new File(walletDir).exists()) {
				new File(walletDir).mkdirs();
			}
			String path = "";
			if (new File(walletDir).list().length == 0) {
				logger_.debug("Account does not exisits, creating new account in the wallet !");
				path = WalletUtils.generateNewWalletFile(password, new File(walletDir), false);
			} else {
				logger_.debug("Account aready exisits, fetching account from the wallet !");
				File fl[] = new File(walletDir).listFiles();
				for (File f : fl) {
					if (f.getName().endsWith(".json")) {
						path = f.getName();
					}
				}
			}
			return WalletUtils.loadCredentials(password, walletDir + "/" + path);
		} catch (Exception e) {
			logger_.error("Problems when creating  account !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
	}

	public Credentials createCredentilsFromPrivateKey(String privateKey) {
		Credentials credentials = Credentials.create(privateKey);// );
		return credentials;
	}
	
	public EthAccounts getEthAccounts(Web3j web3) throws Exception {
		EthAccounts result = new EthAccounts();
		try {
			result = web3.ethAccounts().sendAsync().get();
		} catch (InterruptedException | ExecutionException e) {
			logger_.error("Problems when fetching accounts from etherum !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
		return result;
	}
}
