package com.edu.dsa.common;

import java.util.Date;

public class DocumentCO {private long did;
private String owner;
private String location;
private String url;
private String uploadedDate;
private String description;

public DocumentCO() {
	super();
}

public DocumentCO(long did, String owner, String location, String url, String uploadedDate, String description) {
	super();
	this.did = did;
	this.owner = owner;
	this.location = location;
	this.url = url;
	this.uploadedDate = uploadedDate;
	this.description = description;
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

public String getUploadedDate() {
	return uploadedDate;
}

public void setUploadedDate(String uploadedDate) {
	this.uploadedDate = uploadedDate;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}


}
