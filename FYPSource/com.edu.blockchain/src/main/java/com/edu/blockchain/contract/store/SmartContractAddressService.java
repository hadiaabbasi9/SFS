package com.edu.blockchain.contract.store;

import java.util.List;
import java.util.Objects;

import org.skife.jdbi.v2.exceptions.UnableToExecuteStatementException;
import org.skife.jdbi.v2.exceptions.UnableToObtainConnectionException;
import org.skife.jdbi.v2.sqlobject.CreateSqlObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class SmartContractAddressService {
	private static final String JWS_TOKEN_NOT_FOUND = "SmartContractAddress id %s not found.";
	private static final String JWS_TOKEN_ALREADY_EXISTS = "SmartContractAddress'%s' already exisits .";
	private static final String DATABASE_REACH_ERROR = "Could not reach the MySQL database. The database may be down or there may be network connectivity issues. Details: ";
	private static final String DATABASE_CONNECTION_ERROR = "Could not create a connection to the MySQL database. The database configurations are likely incorrect. Details: ";
	private static final String DATABASE_UNEXPECTED_ERROR = "Unexpected error occurred while attempting to reach the database. Details: ";
	private static final String SUCCESS = "Success...";
	private static final String UNEXPECTED_ERROR = "An unexpected error occurred while deleting SensorOwner.";

	final static Logger logger = LoggerFactory.getLogger(SmartContractAddressService.class);

	@CreateSqlObject
	abstract SmartContractAddressDAO documentDAO();

	public int create() {
		return documentDAO().create();
	}
	public SmartContractAddress getBySmartContractAddress(String address) {
		return documentDAO().getBySmartContractAddress(address);
	}
	
	public SmartContractAddress update(String owner, String smartAddress) {
		List<SmartContractAddress> documents = getSmartContractAddressByOwner(owner);
		if(documents.size() ==0) {
			
		}
		SmartContractAddress smartContractAddress = documents .get(0); 
		smartContractAddress.setAddress(smartAddress); 
		if (documentDAO().update(smartContractAddress) == 0) {
			return null;
		}
		return smartContractAddress;
	}
	
	public SmartContractAddress post(SmartContractAddress document) {
		long max = documentDAO().getMax();
		
		document.setScid(max+1);
		
		if (documentDAO().post(document) == 0) {
			return null;
		}
		return document;
	}

	public List<SmartContractAddress> getSmartContractAddressByOwner(String owner) {
		return documentDAO().getSmartContractAddressByOwner(owner);
	}

	public SmartContractAddress getSmartContractAddress(long ciid) {
		return documentDAO().getByscid(ciid);
	}
	
	public SmartContractAddress delete(long did){
		SmartContractAddress doc = documentDAO().getByscid(did);
		if(!Objects.isNull(doc)){
			documentDAO().delete(did);
			return doc;
		} else{
			return null;
		}
	}
	
	

	public List<SmartContractAddress> list() {
		return documentDAO().list();
	}
	public int lastInsertId() {
		return documentDAO().lastInsertId();
	}

	public String performHealthCheck() {
		try {
			documentDAO().list();
		} catch (UnableToObtainConnectionException ex) {
			return checkUnableToObtainConnectionException(ex);
		} catch (UnableToExecuteStatementException ex) {
			return checkUnableToExecuteStatementException(ex);
		} catch (Exception ex) {
			return DATABASE_UNEXPECTED_ERROR + ex.getCause().getLocalizedMessage();
		}
		return null;
	}

	private String checkUnableToObtainConnectionException(UnableToObtainConnectionException ex) {
		if (ex.getCause() instanceof java.sql.SQLNonTransientConnectionException) {
			return DATABASE_REACH_ERROR + ex.getCause().getLocalizedMessage();
		} else if (ex.getCause() instanceof java.sql.SQLException) {
			return DATABASE_CONNECTION_ERROR + ex.getCause().getLocalizedMessage();
		} else {
			return DATABASE_UNEXPECTED_ERROR + ex.getCause().getLocalizedMessage();
		}
	}

	private String checkUnableToExecuteStatementException(UnableToExecuteStatementException ex) {
		if (ex.getCause() instanceof java.sql.SQLSyntaxErrorException) {
			return DATABASE_CONNECTION_ERROR + ex.getCause().getLocalizedMessage();
		} else {
			return DATABASE_UNEXPECTED_ERROR + ex.getCause().getLocalizedMessage();
		}
	}

}
