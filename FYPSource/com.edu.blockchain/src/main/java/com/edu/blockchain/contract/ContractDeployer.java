package com.edu.blockchain.contract;

import java.util.Objects;

import org.apache.log4j.Logger;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.tx.Contract;
import org.web3j.tx.ManagedTransaction;

import com.edu.blockchain.contract.eth.AccountsManager;

public class ContractDeployer {
	
	private static Logger logger_ = Logger.getLogger(ContractDeployer.class);
	private Web3j web3j ; 
	private Web3j getWeb3j(String url) throws Exception {

		if (Objects.isNull(url)) {
			System.err.print("URL is not defined, please call constructor once before geting web3j instance !");
			throw new Exception("URL is not defined, please call constructor once before geting web3j instance !");
		}

		System.out.print("Creating new Web3 Object !");
		return Web3j.build(new HttpService(url));

	}
	public ContractDeployer(String contractLocatorURL) throws Exception {
		web3j = getWeb3j(contractLocatorURL);
	}
	
	public String deployFileSharingContract(String walletDir, String password)
			throws Exception{
		
		Credentials cred = new AccountsManager().getCredentials(walletDir, password);
		try {
			logger_.debug("Deploying smart contract!");
			FileSharing contract = FileSharing
					.deploy(web3j, cred, ManagedTransaction.GAS_PRICE, Contract.GAS_LIMIT).send();
			
			if(Objects.isNull(contract )) {
				throw new Exception("Problems when deploying smart contract !");
			}
			
			logger_.debug("Deployed smart contract address is : " + contract.getContractAddress());
			return contract.getContractAddress();
			
		} catch (Exception e) {
			logger_.error("Error occurred during smart contract deployment !");
			logger_.error(e.getMessage());
			throw new Exception(e);
		}
	}
}