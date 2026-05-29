package com.edu.dsa.persistant;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "Document")
@XmlRootElement
public class Document {
	
	@Id
	@Column(name = "did")
	private long did;
	private String owner;
	private String location;
	private String url;
	private Date uploadedDate;
	private String description;
	private String cred;
	private String hash;
	
	public Document() {
		super();
	}

	public Document(long did, String owner, String location, String url, Date uploadedDate, String description, String cred, String hash) {
		super();
		this.did = did;
		this.owner = owner;
		this.location = location;
		this.url = url;
		this.uploadedDate = uploadedDate;
		this.description = description;
		this.cred=cred; 
		this.hash=hash;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public long getDid() {
		return did;
	}

	public void setDid(long did) {
		this.did = did;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Date getUploadedDate() {
		return uploadedDate;
	}

	public void setUploadedDate(Date uploadedDate) {
		this.uploadedDate = uploadedDate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCred() {
		return cred;
	}

	public void setCred(String cred) {
		this.cred = cred;
	}

	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}
	
	
}
