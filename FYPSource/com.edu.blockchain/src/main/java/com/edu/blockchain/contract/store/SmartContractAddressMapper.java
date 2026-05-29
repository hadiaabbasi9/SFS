package com.edu.blockchain.contract.store;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import org.skife.jdbi.v2.StatementContext;
import org.skife.jdbi.v2.tweak.ResultSetMapper;

public class SmartContractAddressMapper implements ResultSetMapper<SmartContractAddress> {
	
	private static final String  scid = "scid";
	private static final String  owner = "owner";
	private static final String  address = "address";
	private static final String  description = "description";
	

	
	
	
	public SmartContractAddress map(int i, ResultSet resultSet, StatementContext statementContext) throws SQLException {
		return new SmartContractAddress(
				resultSet.getLong(scid),
				resultSet.getString(owner),
				resultSet.getString(address),
				resultSet.getString(description));
	}
}
