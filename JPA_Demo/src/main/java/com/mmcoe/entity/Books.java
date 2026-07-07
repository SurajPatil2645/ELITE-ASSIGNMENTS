package com.mmcoe.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity //Specifies that the class is an entity. This annotation is applied to the entity class.
//record is a stable 
@Table(name = "books") // maps the table from database to here
public class Books {
	@Id @Column(name = "isbn") // @Id is written over the primary key of DB and @Cloumn is for column mapping with DB columns
	private int id;
	@Column(name = "title", length = 30)
	private String Name;
	@Column(name = "author")
	private String authorName;
	private double price;
	
	public Books() {
	}
	
	public Books(int id, String name, String author, double price) {
		this.id = id;
		this.Name = name;
		this.authorName = author;
		this.price = price;
	}

	//Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Books [id=" + id + ", Name=" + Name + ", authorName=" + authorName + ", price=" + price + "]";
	}
}
