package com.fju.doc.services.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.validator.constraints.NotEmpty;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "UserInformation")
public class UserInformation {
	@Id
	@Column(name = "name")
	@NotEmpty
	private String firstName;
	private String lastName;
	private String fatherName;
	private int age;
	private String cnic;
	private String email;
	private String password;
	private String contact_no;
	private String confirm_password;
	private String gender;

	/* private String publicKey; */

	public UserInformation() {
		super();
	}

	public UserInformation(String firstName, String lastName, String fatherName, int age, String cnic, String email,
			String password, String contact_no, String confirm_password, String gender) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.fatherName = fatherName;
		this.age = age;
		this.cnic = cnic;
		this.email = email;
		this.password = password;
		this.contact_no = contact_no;
		this.confirm_password = confirm_password;
		this.gender = gender;

	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCnic() {
		return cnic;
	}

	public void setCnic(String cnic) {
		this.cnic = cnic;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getContact_no() {
		return contact_no;
	}

	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}

	public String getConfirm_password() {
		return confirm_password;
	}

	public void setConfirm_password(String confirm_password) {
		this.confirm_password = confirm_password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

}
