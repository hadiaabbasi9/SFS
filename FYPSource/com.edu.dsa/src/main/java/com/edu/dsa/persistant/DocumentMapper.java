package com.edu.dsa.persistant;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.skife.jdbi.v2.StatementContext;
import org.skife.jdbi.v2.tweak.ResultSetMapper;

public class DocumentMapper implements ResultSetMapper<Document> {
	
	private static final String  did = "did";
	private static final String  owner = "owner";
	private static final String  location = "location";
	private static final String  url = "url";
	private static final String uploadedDate = "uploadedDate";
	private static final String description = "description";
	private static final String cred="cred"; 
	private static final String hash="hash";
	
	
	
	
	public Document map(int i, ResultSet resultSet, StatementContext statementContext) throws SQLException {
		return new Document(
				resultSet.getLong(did),
				resultSet.getString(owner),
				resultSet.getString(location),
				resultSet.getString(url),
				resultSet.getTimestamp(uploadedDate),
				resultSet.getString(description),
				resultSet.getString(cred),
				resultSet.getString(hash));
	}
}
