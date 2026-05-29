package com.fju.doc.services.schema;

public class DocSchema {

	public static String tables[] = {

			// Announce Election
			"CREATE TABLE IF NOT EXISTS " + "UserInformation (" + "firstName varchar(255) NOT NULL,	"
					+ "lastName varchar(255) NOT NULL," + "fatherName varchar(255) NOT NULL, "
					+ "age bigint(20) NOT NULL," + "cnic varchar(255) NOT NULL," + "email varchar(255) NOT NULL, "
					+ "password varchar(255) NOT NULL, " + "contact_no varchar(255) NOT NULL, "
					+ "confirm_password varchar(255) NOT NULL, " + "gender varchar(255) NOT NULL, "
					+ "PRIMARY KEY (cnic))", };

}
