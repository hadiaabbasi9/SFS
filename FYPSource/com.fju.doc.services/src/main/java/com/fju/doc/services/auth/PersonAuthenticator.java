package com.fju.doc.services.auth;

import java.util.Optional;
import java.util.Objects;
import java.util.Optional;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response.Status;

import com.fju.doc.services.dbservices.UserInformationServices;
import com.fju.doc.services.entities.UserInformation;

import io.dropwizard.auth.Authenticator;
import io.dropwizard.auth.basic.BasicCredentials;

public class PersonAuthenticator implements Authenticator<BasicCredentials, Person> {

	private UserInformationServices userInformationServices;

	public PersonAuthenticator(UserInformationServices citizenInformationServices) {
		System.out.println(""+citizenInformationServices);
		this.userInformationServices = citizenInformationServices;
	}

	public Optional<Person> authenticate(BasicCredentials basicCredentials) {
		
		UserInformation userInformation = userInformationServices.getUser(basicCredentials.getUsername());
		if (Objects.isNull(userInformation)) {
			System.err.println(Status.UNAUTHORIZED + " : Service error :" + "Invalid cnic or password !");
			throw new WebApplicationException(String.format("Invalid cnic or password !"), Status.UNAUTHORIZED);
		}

		Person registrar = new Person("");
		registrar.setUsername(userInformation.getCnic());
		registrar.setPassword(userInformation.getPassword());
		if (registrar.getUsername().equals(basicCredentials.getUsername())
				&& registrar.getPassword().equals(
						basicCredentials.getPassword())) {
			return Optional.of(registrar);

		}
		return Optional.empty();


	}

}
