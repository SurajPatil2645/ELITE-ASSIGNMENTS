package com.mmcoe.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity //Specifies that the class is an entity. This annotation is applied to the entity class.
@Table(name = "cust") // maps the table from database to here
public class Customer {
	@Id @Column(name = "cid") // @Id is written over the primary key of DB and @Cloumn is for column mapping with DB columns
	private int custId;
	@Column(name = "cname", length = 30)
	private String custName;
	private String city;
	
	public Customer() {
	}
	
	public Customer(int id, String name, String city) {
		this.custId = id;
		this.custName = name;
		this.city = city;
	}
	
	//Getters and Setters
	public int getCustId() {
		return custId;
	}

	public void setCustId(int custId) {
		this.custId = custId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", city=" + city + "]";
	}

	
}
