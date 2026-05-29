package com.edu.blockchain.contract.store;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "SmartContractAddress")
@XmlRootElement
public class SmartContractAddress {

	@Id
	@Column(name = "scid")
	private long scid;
	private String owner;
	private String address;
	private String description;

	public SmartContractAddress() {
		super();
	}

	public SmartContractAddress(long scid, String owner, String address, String description) {
		super();
		this.scid = scid;
		this.owner = owner;
		this.address = address;
		this.description = description;
	}

	public long getScid() {
		return scid;
	}

	public void setScid(long scid) {
		this.scid = scid;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
