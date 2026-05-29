package com.fju.doc.service.mappers;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import org.skife.jdbi.v2.StatementContext;
import org.skife.jdbi.v2.tweak.ResultSetMapper;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fju.doc.services.entities.UserInformation;

public class UserInformationMapper implements ResultSetMapper<UserInformation> {

	private static final String firstName = "firstName";
	private static final String lastName = "lastName";
	private static final String fatherName = "fatherName";
	private static final String age = "age";
	private static final String cnic = "cnic";
	private static final String email = "email";
	private static final String password = "password";
	private static final String contact_no = "contact_no";
	private static final String confirm_password = "confirm_password";
	private static final String gender = "gender";

	public UserInformation map(int i, ResultSet resultset, StatementContext statementContext) throws SQLException {

		return new UserInformation(resultset.getString(firstName), resultset.getString(lastName),
				resultset.getString(fatherName), resultset.getInt(age), resultset.getString(cnic),
				resultset.getString(email), resultset.getString(password), resultset.getString(contact_no),
				resultset.getString(confirm_password), resultset.getString(gender));
	}
}
