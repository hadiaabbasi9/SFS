package com.edu.blockchain.contract.eth;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

import org.web3j.crypto.Credentials;
import org.web3j.crypto.RawTransaction;
import org.web3j.crypto.TransactionEncoder;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.response.EthAccounts;
import org.web3j.protocol.core.methods.response.EthGetBalance;
import org.web3j.protocol.core.methods.response.EthGetTransactionCount;
import org.web3j.protocol.core.methods.response.EthGetTransactionReceipt;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.protocol.http.HttpService;
import org.web3j.utils.Convert;
import org.web3j.utils.Convert.Unit;
import org.web3j.utils.Numeric;

public class EtherTransferManager {
	
	public void transferEther(Web3j web3, String privateKey, String recipient, String ethToBeTransfered, Unit moneyUnit,
			String gasFee, Unit gassUnit) throws Exception{

		// Decrypt and open the wallet into a Credential object
		Credentials credentials = new AccountsManager().createCredentilsFromPrivateKey(privateKey);
		double bal;

		bal = getEthBalance(web3, credentials.getAddress());
		System.out.printf("Balance: %f\n", bal);
		if (bal <= Double.parseDouble(ethToBeTransfered)) {
			throw new Exception("Insuficent balance in " + credentials.getAddress() + " account !");
		}

		// Get nonce
		EthGetTransactionCount ethGetTransactionCount;
		try {
			ethGetTransactionCount = web3
					.ethGetTransactionCount(credentials.getAddress(), DefaultBlockParameterName.LATEST).send();
		} catch (IOException e) {
			throw new Exception(e);
		}
		BigInteger nonce = ethGetTransactionCount.getTransactionCount();
		// ---------------------------------
		// Recipient account

		//
		// Value to Transfer
		BigInteger value = Convert.toWei(ethToBeTransfered, moneyUnit).toBigInteger();

		// A transfer cost 21,000 units of gas
		BigInteger gasLimit = BigInteger.valueOf(21000);

		//
		// I am willing to pay 1Gwei (1,000,000,000 wei or 0.000000001 ether) for each
		// unit of gas consumed by the transaction.
		BigInteger gasPrice = Convert.toWei(gasFee, gassUnit).toBigInteger();
		RawTransaction rawTransaction = RawTransaction.createEtherTransaction(nonce, gasPrice, gasLimit, recipient,
				value);
		 
		// Sign the transaction
		byte[] signedMessage = TransactionEncoder.signMessage(rawTransaction, credentials);

		// Convert it to Hexadecimal String to be sent to the node
		String hexValue = Numeric.toHexString(signedMessage);
		// Send transaction
		EthSendTransaction ethSendTransaction;
		try {
			ethSendTransaction = web3.ethSendRawTransaction(hexValue).send();
		} catch (IOException e) {
			throw new Exception(e);
		}

		// Get the transaction hash
		String transactionHash = ethSendTransaction.getTransactionHash();
		Optional<TransactionReceipt> transactionReceipt = null;
		int i = 0;
		do {
			EthGetTransactionReceipt ethGetTransactionReceiptResp;
			try {
				ethGetTransactionReceiptResp = web3.ethGetTransactionReceipt(transactionHash).send();
			} catch (IOException e) {
				throw new Exception(e);
			}
			transactionReceipt = ethGetTransactionReceiptResp.getTransactionReceipt();

			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				throw new Exception(e);
			} // Retry after 3 sec
			i++;
			if (i >= 10) {
				throw new Exception(
						"Tried 10 times to get the transaction receipt but it is not ready yet ! Please try later.");
			}
		} while (!transactionReceipt.isPresent());

	}
	public double getEthBalance(Web3j web3, String address) throws Exception {
		EthGetBalance ethGetBalance;
		try {
			ethGetBalance = web3.ethGetBalance(address, DefaultBlockParameter.valueOf("latest")).sendAsync().get();
		} catch (InterruptedException | ExecutionException e) {
			throw new Exception(e);
		}
		BigDecimal balanceInEther = Convert.fromWei(ethGetBalance.getBalance().toString(), Unit.ETHER);
		return balanceInEther.doubleValue();
	}
	
	public double getEthBalance(String etherURL, String address) throws Exception {
		EthGetBalance ethGetBalance;
		try {
			ethGetBalance = getWeb3j(etherURL).ethGetBalance(address, DefaultBlockParameter.valueOf("latest")).sendAsync().get();
		} catch (InterruptedException | ExecutionException e) {
			throw new Exception(e);
		}
		BigDecimal balanceInEther = Convert.fromWei(ethGetBalance.getBalance().toString(), Unit.ETHER);
		return balanceInEther.doubleValue();
	}
	
	public void transferEtherToMe(int accountIndex, String money, String walletDir, String username, String password,
			String etherURL, String keyStores) throws Exception {
		GanacheIdentity exampleIdentity = new GanacheAccountData(keyStores)
				.getExampleIdentity(accountIndex);
		String privateKey = exampleIdentity.getPrivateKeyToBorrowMoney();// "0x5fee56d55e4909b1e6e39eb28228af1873b70a55c089e341d7cbcfed9f5486d7";
		String contractAddress = null;

		// Fetch Accounts from ganache-cli
		EthAccounts eaccts = new AccountsManager().getEthAccounts(getWeb3j(etherURL));
		List<String> aaa = eaccts.getAccounts();

		if (accountIndex + 1 > aaa.size()) {
			throw new Exception("Account does not exisits. All accounts are consumed !");
		}
		System.out.println("Total default accounts of ganash : " + aaa.size());
		// Create my own local accound
		System.out.println("Creating a new account !");
		String address = new AccountsManager().createAccount(walletDir, username, password);
		System.out.println("Address of newly created account is = " + address);
		Credentials cred = new AccountsManager().getCredentials(walletDir, username, password);

		double bal = new EtherTransferManager().getEthBalance(getWeb3j(etherURL), cred.getAddress());
		System.out.printf("Account (%s) balanace = %.0f %s\n", address, bal, Unit.ETHER.toString());

		Credentials credSender = new AccountsManager().createCredentilsFromPrivateKey(privateKey);
		double balSender = new EtherTransferManager().getEthBalance(getWeb3j(etherURL), credSender.getAddress());
		System.out.printf("Account (%s) balanace = %.0f %s\n", credSender.getAddress(), balSender,
				Unit.ETHER.toString());

		try {
			System.out.println("Transferring " + money + " " + Unit.ETHER.toString());
			System.out.println("\tfrom " + credSender.getAddress());
			System.out.println("\tto  " + cred.getAddress() + " account ... ");
			new EtherTransferManager().transferEther(getWeb3j(etherURL), privateKey, cred.getAddress(),
					money/* "4500000000" */, Unit.ETHER, "1", Unit.GWEI);
			bal = new EtherTransferManager().getEthBalance(getWeb3j(etherURL), cred.getAddress());
			System.out.printf("Updated account (%s) balanace = %.0f %s\n", address, bal, Unit.ETHER.toString());
		} catch (Exception ibe) {

			if (ibe.getMessage().startsWith("Insuficent balance in")) {
				System.err.println("Trying another account !");
				accountIndex++;
				transferEtherToMe(accountIndex, money, walletDir, username, password, etherURL, keyStores);
			}
		}
	}
	private static Web3j getWeb3j(String url) throws Exception {

		if (Objects.isNull(url)) {
			System.err.print("URL is not defined, please call constructor once before geting web3j instance !");
			throw new Exception("URL is not defined, please call constructor once before geting web3j instance !");
		}
		return Web3j.build(new HttpService(url));
	}

}
