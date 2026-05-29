package com.edu.dsa.common;

import java.util.List;

public class AuthorizeCO {
	
	private String sender;
	private List<String> recipient;
	private String location;
	private String ftype;
	private String cred;
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	public List<String> getRecipient() {
		return recipient;
	}
	public void setRecipient(List<String> recipient) {
		this.recipient = recipient;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getFtype() {
		return ftype;
	}
	public void setFtype(String ftype) {
		this.ftype = ftype;
	}
	public String getCred() {
		return cred;
	}
	public void setCred(String cred) {
		this.cred = cred;
	}
}
