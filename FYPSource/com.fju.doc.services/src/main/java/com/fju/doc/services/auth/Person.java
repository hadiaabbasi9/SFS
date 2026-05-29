package com.fju.doc.services.auth;

import java.security.Principal;

public class Person implements Principal {

	private String username;
	private String password;
	/*private String role;*/

	public Person(String username) {
		super();
		this.username = username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		// TODO Auto-generated method stub
		return username;
	}

	/*public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
*/
}
