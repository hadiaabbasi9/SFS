package com.edu.blockchain.contract;

import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.protocol.http.HttpService;
import org.web3j.tuples.generated.Tuple4;
import org.web3j.tx.Contract;
import org.web3j.tx.ManagedTransaction;

import com.edu.blockchain.contract.eth.AccountsManager;

public class FileSharingContract {

	private TransactionReceipt setName(String owner, Credentials cred, String smartContract,
			String web3JURL) throws Exception {
		
		try {

			FileSharing contract = FileSharing.load(smartContract, getWeb3j(web3JURL), cred, ManagedTransaction.GAS_PRICE,
					Contract.GAS_LIMIT);

			return contract.setName(owner).send();

		} catch (Exception e) {
			System.err.println("Problems when adding record !");
			System.err.println("Address: "+cred.getAddress());
			throw new Exception(e);
		}
	}
	
	private String getName(String owner, Credentials cred, String smartContract,
			String web3JURL) throws Exception {
		
		try {

			FileSharing contract = FileSharing.load(smartContract, getWeb3j(web3JURL), cred, ManagedTransaction.GAS_PRICE,
					Contract.GAS_LIMIT);
			return contract.getName(owner).send();
		} catch (Exception e) {
			System.err.println("Problems when fetching record !");
			System.err.println("Address: "+cred.getAddress());
			throw new Exception(e);
		}
	}
	
	private List<FilePropsCO> getOwnerFiles(String owner, Credentials cred, String smartContract,
			String web3JURL) throws Exception {
		try {
			FileSharing contract = FileSharing.load(smartContract, getWeb3j(web3JURL), cred, ManagedTransaction.GAS_PRICE,
					Contract.GAS_LIMIT);
			BigInteger bigInt = contract.getRecordCountsBySender().send();
			List<FilePropsCO> list = new ArrayList<FilePropsCO>();
			for(long i=0; i< bigInt.longValue(); i++) {
				Tuple4<String, String, String, String> t4 = contract.getFileProps(new BigInteger(""+i)).send();
				FilePropsCO documentCO = new FilePropsCO();				
				documentCO.setSender(t4.component1());
				documentCO.setLocation(t4.component2());
				documentCO.setFtype(t4.component3());
				documentCO.setCred(t4.component4());				
				list.add(documentCO);
			}
			return list; 
		} catch (Exception e) {
			System.err.println("Problems when fetching record !");
			System.err.println("Address: "+cred.getAddress());
			throw new Exception(e);
		}
	}
	
	public TransactionReceipt addFile(String credentialsPath, String username, String password, String web3JURL, String smartContract,
			FilePropsCO filePropsCO) throws Exception {
		try {
			
			String recipientPub = fetchPublicKey(credentialsPath, filePropsCO.getRecipient(), username, password, web3JURL, smartContract);
			System.out.println("Finding public key: "+filePropsCO.getRecipient()+", Pub key: "+recipientPub);
			String walletDir = credentialsPath;
			Credentials cred = new AccountsManager().getCredentials(walletDir, username, password);
			
			System.out.println("Openned credentials for authorizing file !");
			FileSharing contract = FileSharing.load(smartContract, getWeb3j(web3JURL), cred, ManagedTransaction.GAS_PRICE,
					Contract.GAS_LIMIT);
			
			
			TransactionReceipt transactionReceipt   = contract.setFileProps(recipientPub, filePropsCO.getLocation(), filePropsCO.getFtype(), filePropsCO.getCred()).send();
			System.out.println("Done with : "+transactionReceipt.getBlockHash());
			System.out.println("Block hash : "+transactionReceipt.getBlockHash());
			System.out.println("Transaction hash : "+transactionReceipt.getTransactionHash());
			
			return transactionReceipt; 
		} catch (Exception e) {
			System.err.println("Problems when fetching record !");
			System.err.println("Address path: "+credentialsPath );
			throw new Exception(e);
		}
	}
	
	
	
	public void addPublicKey(String credentialsPath, String username, String password, String url, String smartContractAddress) throws Exception {
		// Smart contract address
		String walletDir = credentialsPath ;
		/*
		 * String password = "1122334455"; String url = "http://localhost:8545";
		 */
		Credentials cred;
		cred = new AccountsManager().getCredentials(walletDir,username,  password);
		FileSharingContract fileSharingContract = new FileSharingContract();
		
		fileSharingContract.setName(username, cred, smartContractAddress, url);		
	}

	public String fetchPublicKey(String credentialsPath, String pubOwnerToFind, String username, String password, String url, String smartContractAddress)
			throws Exception {
		// Smart contract address
		
		String walletDir = credentialsPath ;
		Credentials cred;
		cred = new AccountsManager().getCredentials(walletDir, username, password);
		FileSharingContract fileSharingContract = new FileSharingContract();
		return fileSharingContract.getName(pubOwnerToFind, cred, smartContractAddress, url);

	}
	
	public List<FilePropsCO> getOwnerFiles(String credentialsPath, String username, String password, String web3JURL, String smartContractAddress)
			throws Exception {
		// Smart contract address
		String walletDir = credentialsPath ;
		/*
		 * String password = "1122334455"; String url = "http://localhost:8545";
		 */
		Credentials cred;
		cred = new AccountsManager().getCredentials(walletDir,username, password);
		return getOwnerFiles(username, cred, smartContractAddress, web3JURL);		
	}
	
	
	public Web3j getWeb3j(String url) throws Exception {
		if (Objects.isNull(url)) {
			System.err.println("URL is not defined, please call constructor once before geting web3j instance !");
			throw new Exception("URL is not defined, please call constructor once before geting web3j instance !");
		}
		return Web3j.build(new HttpService(url));
	}
}
