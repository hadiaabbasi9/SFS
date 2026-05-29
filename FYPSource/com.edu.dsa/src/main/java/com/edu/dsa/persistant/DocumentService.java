package com.edu.dsa.persistant;

import java.util.List;
import java.util.Objects;

import org.skife.jdbi.v2.exceptions.UnableToExecuteStatementException;
import org.skife.jdbi.v2.exceptions.UnableToObtainConnectionException;
import org.skife.jdbi.v2.sqlobject.CreateSqlObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public abstract class DocumentService {
	private static final String JWS_TOKEN_NOT_FOUND = "Document id %s not found.";
	private static final String JWS_TOKEN_ALREADY_EXISTS = "Document'%s' already exisits .";
	private static final String DATABASE_REACH_ERROR = "Could not reach the MySQL database. The database may be down or there may be network connectivity issues. Details: ";
	private static final String DATABASE_CONNECTION_ERROR = "Could not create a connection to the MySQL database. The database configurations are likely incorrect. Details: ";
	private static final String DATABASE_UNEXPECTED_ERROR = "Unexpected error occurred while attempting to reach the database. Details: ";
	private static final String SUCCESS = "Success...";
	private static final String UNEXPECTED_ERROR = "An unexpected error occurred while deleting SensorOwner.";

	final static Logger logger = LoggerFactory.getLogger(DocumentService.class);

	@CreateSqlObject
	abstract DocumentDAO documentDAO();
	
	
	public List<Document> getDocsByOwner(){
		return documentDAO().getDocsByOwner();
	}

	public int create() {
		return documentDAO().create();
	}

	public Document post(Document document) {
		if (documentDAO().post(document) == 0) {
			return null;
		}
		return document;
	}

	public List<Document> getDocsByOwner(String owner) {
		
		return documentDAO().getDocsByOwner(owner);
	}
	
	
public List<Document> getdisnDocs(String owner) {
		
		return documentDAO().getdisnDocs(owner);
	}
	


	public Document delete(long did){
		Document doc = documentDAO().getDocument(did);
		if(!Objects.isNull(doc)){
			documentDAO().delete(did);
			return doc;
		} else{
			return null;
		}
	}
	
	public Document getDocument(long did) {
		return documentDAO().getDocument(did);
	}

	public List<Document> list() {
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
