package com.edu.blockchain.contract;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.RemoteCall;
import org.web3j.protocol.core.RemoteFunctionCall;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tuples.generated.Tuple4;
import org.web3j.tx.Contract;
import org.web3j.tx.TransactionManager;
import org.web3j.tx.gas.ContractGasProvider;

/**
 * <p>Auto generated code.
 * <p><strong>Do not modify!</strong>
 * <p>Please use the <a href="https://docs.web3j.io/command_line.html">web3j command line tools</a>,
 * or the org.web3j.codegen.SolidityFunctionWrapperGenerator in the 
 * <a href="https://github.com/web3j/web3j/tree/master/codegen">codegen module</a> to update.
 *
 * <p>Generated with web3j version 4.5.11.
 */
@SuppressWarnings("rawtypes")
public class FileSharing extends Contract {
    public static final String BINARY = "0x608060405234801561001057600080fd5b50610d88806100206000396000f3fe608060405234801561001057600080fd5b50600436106100575760003560e01c80632214cc1f1461005c578063227cb45f1461008f57806332430588146100bf5780636932cf81146100dd578063c47f00271461010d575b600080fd5b610076600480360361007191908101906109f4565b61013d565b6040516100869493929190610b4c565b60405180910390f35b6100a960048036036100a49190810190610908565b610547565b6040516100b69190610ba6565b60405180910390f35b6100c76106ab565b6040516100d49190610be1565b60405180910390f35b6100f760048036036100f291908101906109b3565b6106f8565b6040516101049190610b31565b60405180910390f35b610127600480360361012291908101906109b3565b61073f565b6040516101349190610ba6565b60405180910390f35b6000606080606084600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16815260200190815260200160002060000180549050116101cb576040517f08c379a00000000000000000000000000000000000000000000000000000000081526004016101c290610bc1565b60405180910390fd5b600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff168152602001908152602001600020600001858154811061021857fe5b906000526020600020906004020160000160009054906101000a900473ffffffffffffffffffffffffffffffffffffffff16600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff168152602001908152602001600020600001868154811061029757fe5b9060005260206000209060040201600101600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16815260200190815260200160002060000187815481106102f557fe5b9060005260206000209060040201600201600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff168152602001908152602001600020600001888154811061035357fe5b9060005260206000209060040201600301828054600181600116156101000203166002900480601f0160208091040260200160405190810160405280929190818152602001828054600181600116156101000203166002900480156103f95780601f106103ce576101008083540402835291602001916103f9565b820191906000526020600020905b8154815290600101906020018083116103dc57829003601f168201915b50505050509250818054600181600116156101000203166002900480601f0160208091040260200160405190810160405280929190818152602001828054600181600116156101000203166002900480156104955780601f1061046a57610100808354040283529160200191610495565b820191906000526020600020905b81548152906001019060200180831161047857829003601f168201915b50505050509150808054600181600116156101000203166002900480601f0160208091040260200160405190810160405280929190818152602001828054600181600116156101000203166002900480156105315780601f1061050657610100808354040283529160200191610531565b820191906000526020600020905b81548152906001019060200180831161051457829003601f168201915b5050505050905093509350935093509193509193565b600080600160008773ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16815260200190815260200160002090506105936107a7565b60405180608001604052803373ffffffffffffffffffffffffffffffffffffffff16815260200187815260200186815260200185815250905081600001819080600181540180825580915050906001820390600052602060002090600402016000909192909190915060008201518160000160006101000a81548173ffffffffffffffffffffffffffffffffffffffff021916908373ffffffffffffffffffffffffffffffffffffffff160217905550602082015181600101908051906020019061065f9291906107e5565b50604082015181600201908051906020019061067c9291906107e5565b5060608201518160030190805190602001906106999291906107e5565b50505050600192505050949350505050565b6000600160003373ffffffffffffffffffffffffffffffffffffffff1673ffffffffffffffffffffffffffffffffffffffff16815260200190815260200160002060000180549050905090565b600080826040516107099190610b1a565b908152602001604051809103902060009054906101000a900473ffffffffffffffffffffffffffffffffffffffff169050919050565b6000336000836040516107529190610b1a565b908152602001604051809103902060006101000a81548173ffffffffffffffffffffffffffffffffffffffff021916908373ffffffffffffffffffffffffffffffffffffffff16021790555060019050919050565b6040518060800160405280600073ffffffffffffffffffffffffffffffffffffffff1681526020016060815260200160608152602001606081525090565b828054600181600116156101000203166002900490600052602060002090601f016020900481019282601f1061082657805160ff1916838001178555610854565b82800160010185558215610854579182015b82811115610853578251825591602001919060010190610838565b5b5090506108619190610865565b5090565b61088791905b8082111561088357600081600090555060010161086b565b5090565b90565b60008135905061089981610d17565b92915050565b600082601f8301126108b057600080fd5b81356108c36108be82610c29565b610bfc565b915080825260208301602083018583830111156108df57600080fd5b6108ea838284610cc4565b50505092915050565b60008135905061090281610d2e565b92915050565b6000806000806080858703121561091e57600080fd5b600061092c8782880161088a565b945050602085013567ffffffffffffffff81111561094957600080fd5b6109558782880161089f565b935050604085013567ffffffffffffffff81111561097257600080fd5b61097e8782880161089f565b925050606085013567ffffffffffffffff81111561099b57600080fd5b6109a78782880161089f565b91505092959194509250565b6000602082840312156109c557600080fd5b600082013567ffffffffffffffff8111156109df57600080fd5b6109eb8482850161089f565b91505092915050565b600060208284031215610a0657600080fd5b6000610a14848285016108f3565b91505092915050565b610a2681610c7c565b82525050565b610a3581610c8e565b82525050565b6000610a4682610c55565b610a508185610c60565b9350610a60818560208601610cd3565b610a6981610d06565b840191505092915050565b6000610a7f82610c55565b610a898185610c71565b9350610a99818560208601610cd3565b80840191505092915050565b6000610ab2602183610c60565b91507f417272617920696e646578206f7574206f6620626f756e6473206572726f722060008301527f21000000000000000000000000000000000000000000000000000000000000006020830152604082019050919050565b610b1481610cba565b82525050565b6000610b268284610a74565b915081905092915050565b6000602082019050610b466000830184610a1d565b92915050565b6000608082019050610b616000830187610a1d565b8181036020830152610b738186610a3b565b90508181036040830152610b878185610a3b565b90508181036060830152610b9b8184610a3b565b905095945050505050565b6000602082019050610bbb6000830184610a2c565b92915050565b60006020820190508181036000830152610bda81610aa5565b9050919050565b6000602082019050610bf66000830184610b0b565b92915050565b6000604051905081810181811067ffffffffffffffff82111715610c1f57600080fd5b8060405250919050565b600067ffffffffffffffff821115610c4057600080fd5b601f19601f8301169050602081019050919050565b600081519050919050565b600082825260208201905092915050565b600081905092915050565b6000610c8782610c9a565b9050919050565b60008115159050919050565b600073ffffffffffffffffffffffffffffffffffffffff82169050919050565b6000819050919050565b82818337600083830152505050565b60005b83811015610cf1578082015181840152602081019050610cd6565b83811115610d00576000848401525b50505050565b6000601f19601f8301169050919050565b610d2081610c7c565b8114610d2b57600080fd5b50565b610d3781610cba565b8114610d4257600080fd5b5056fea365627a7a72315820401a08a7cfb0502f67a2f19933f95b624130f24aea0bbefa6fae325bbad8d4696c6578706572696d656e74616cf564736f6c634300050c0040";

    public static final String FUNC_SETNAME = "setName";

    public static final String FUNC_GETNAME = "getName";

    public static final String FUNC_SETFILEPROPS = "setFileProps";

    public static final String FUNC_GETFILEPROPS = "getFileProps";

    public static final String FUNC_GETRECORDCOUNTSBYSENDER = "getRecordCountsBySender";

    protected static final HashMap<String, String> _addresses;

    static {
        _addresses = new HashMap<String, String>();
    }

    @Deprecated
    protected FileSharing(String contractAddress, Web3j web3j, Credentials credentials, BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    protected FileSharing(String contractAddress, Web3j web3j, Credentials credentials, ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, credentials, contractGasProvider);
    }

    @Deprecated
    protected FileSharing(String contractAddress, Web3j web3j, TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    protected FileSharing(String contractAddress, Web3j web3j, TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public RemoteFunctionCall<TransactionReceipt> setName(String name) {
        final Function function = new Function(
                FUNC_SETNAME, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(name)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public RemoteFunctionCall<String> getName(String name) {
        final Function function = new Function(FUNC_GETNAME, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(name)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Address>() {}));
        return executeRemoteCallSingleValueReturn(function, String.class);
    }

    public RemoteFunctionCall<TransactionReceipt> setFileProps(String _receiver, String _location, String _type, String _cred) {
        final Function function = new Function(
                FUNC_SETFILEPROPS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Address(_receiver), 
                new org.web3j.abi.datatypes.Utf8String(_location), 
                new org.web3j.abi.datatypes.Utf8String(_type), 
                new org.web3j.abi.datatypes.Utf8String(_cred)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public RemoteFunctionCall<Tuple4<String, String, String, String>> getFileProps(BigInteger _no) {
        final Function function = new Function(FUNC_GETFILEPROPS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.generated.Uint256(_no)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Address>() {}, new TypeReference<Utf8String>() {}, new TypeReference<Utf8String>() {}, new TypeReference<Utf8String>() {}));
        return new RemoteFunctionCall<Tuple4<String, String, String, String>>(function,
                new Callable<Tuple4<String, String, String, String>>() {
                    @Override
                    public Tuple4<String, String, String, String> call() throws Exception {
                        List<Type> results = executeCallMultipleValueReturn(function);
                        return new Tuple4<String, String, String, String>(
                                (String) results.get(0).getValue(), 
                                (String) results.get(1).getValue(), 
                                (String) results.get(2).getValue(), 
                                (String) results.get(3).getValue());
                    }
                });
    }

    public RemoteFunctionCall<BigInteger> getRecordCountsBySender() {
        final Function function = new Function(FUNC_GETRECORDCOUNTSBYSENDER, 
                Arrays.<Type>asList(), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Uint256>() {}));
        return executeRemoteCallSingleValueReturn(function, BigInteger.class);
    }

    @Deprecated
    public static FileSharing load(String contractAddress, Web3j web3j, Credentials credentials, BigInteger gasPrice, BigInteger gasLimit) {
        return new FileSharing(contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    @Deprecated
    public static FileSharing load(String contractAddress, Web3j web3j, TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        return new FileSharing(contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    public static FileSharing load(String contractAddress, Web3j web3j, Credentials credentials, ContractGasProvider contractGasProvider) {
        return new FileSharing(contractAddress, web3j, credentials, contractGasProvider);
    }

    public static FileSharing load(String contractAddress, Web3j web3j, TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        return new FileSharing(contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public static RemoteCall<FileSharing> deploy(Web3j web3j, Credentials credentials, ContractGasProvider contractGasProvider) {
        return deployRemoteCall(FileSharing.class, web3j, credentials, contractGasProvider, BINARY, "");
    }

    @Deprecated
    public static RemoteCall<FileSharing> deploy(Web3j web3j, Credentials credentials, BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(FileSharing.class, web3j, credentials, gasPrice, gasLimit, BINARY, "");
    }

    public static RemoteCall<FileSharing> deploy(Web3j web3j, TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        return deployRemoteCall(FileSharing.class, web3j, transactionManager, contractGasProvider, BINARY, "");
    }

    @Deprecated
    public static RemoteCall<FileSharing> deploy(Web3j web3j, TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(FileSharing.class, web3j, transactionManager, gasPrice, gasLimit, BINARY, "");
    }

    protected String getStaticDeployedAddress(String networkId) {
        return _addresses.get(networkId);
    }

    public static String getPreviouslyDeployedAddress(String networkId) {
        return _addresses.get(networkId);
    }
}
