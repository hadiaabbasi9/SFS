package com.fju.doc.services.dbservices;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response.Status;
import org.skife.jdbi.v2.exceptions.UnableToExecuteStatementException;
import org.skife.jdbi.v2.exceptions.UnableToObtainConnectionException;
import org.skife.jdbi.v2.sqlobject.CreateSqlObject;
import com.fju.doc.services.dao.UserInformationDAO;
import com.fju.doc.services.entities.UserInformation;


public abstract class UserInformationServices {

	private static final String USER_NOT_FOUND = "User (citizen) information  %s not found.";
	private static final String DATABASE_REACH_ERROR = "Could not reach the MySQL database. The database may be down or there may be network connectivity issues. Details: ";
	private static final String DATABASE_CONNECTION_ERROR = "Could not create a connection to the MySQL database. The database configurations are likely incorrect. Details: ";
	private static final String DATABASE_UNEXPECTED_ERROR = "Unexpected error occurred while attempting to execute request. Details: %s";
	private static final String ERROR = "%s";
	private static final String SUCCESS = "Success...";
	private static final String UNEXPECTED_ERROR = "An unexpected error occurred while deleting JWSToken.";

	@CreateSqlObject
	abstract UserInformationDAO userDao();

	public List<UserInformation> list() {
		return userDao().list();
	}

	public UserInformation getUser(String cnic) {
		System.out.println("========================================");
		UserInformation user = userDao().getClients(cnic);
		return user;
	}

	public UserInformation getClients(String cnic) {

		UserInformation user = userDao().getClients(cnic);
		if (Objects.isNull(user)) {
			System.err.println(Status.NOT_FOUND + " : Service error :" + "User not found !");
			throw new WebApplicationException(String.format(USER_NOT_FOUND, cnic), Status.NOT_FOUND);
		}
		return user;
	}

	public UserInformation verify(String cnic) {

		UserInformation ci = getClients(cnic);
		if (Objects.isNull(ci)) {
			throw new WebApplicationException(String.format(USER_NOT_FOUND, cnic), Status.NOT_FOUND);
		}

		updateUser(ci, cnic);
		UserInformation citizen = userDao().getClients(cnic);

		return citizen;
	}

	public UserInformation addUser(UserInformation user) {

		int status = userDao().addUser(user);
		if (status == 1) {
			return user;
		}
		throw new WebApplicationException(
				String.format(DATABASE_UNEXPECTED_ERROR, "problems when adding User ! please try later !"),
				Status.INTERNAL_SERVER_ERROR);

	}

	
	public int delete(String userName) {
		return userDao().delete(userName);
	}

	public int updateUser(UserInformation user, String cnic) {
		return userDao().updateUser(user, cnic);
	}

	public String performHealthCheck() {
		try {
			userDao().list();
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
