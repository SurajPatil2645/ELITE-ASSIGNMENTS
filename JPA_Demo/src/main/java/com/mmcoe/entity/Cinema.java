package com.mmcoe.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "cinemas")
public class Cinema {
	@Id
	@Column(name = "cid")
	private int cid;
	@Column(name = "cname", length = 30)
	private String name;
	@Column(length = 30)
	private String location;

	@ManyToMany
	@JoinTable(name = "ShowTime", joinColumns = { @JoinColumn(name = "cid") }, inverseJoinColumns = { @JoinColumn(name = "mid") })

	private List<Movie> movies = new ArrayList<Movie>();

	public Cinema() {
		// TODO Auto-generated constructor stub
	}

	public Cinema(int id, String name, String loc) {
		this.cid = id;
		this.name = name;
		this.location = loc;
	}

	@Override
	public String toString() {
		return "Cinema [cid=" + cid + ", name=" + name + ", location=" + location + "]";
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Movie> getMovies() {
		return movies;
	}

	public void setMovies(List<Movie> movies) {
		this.movies = movies;
	}

}
