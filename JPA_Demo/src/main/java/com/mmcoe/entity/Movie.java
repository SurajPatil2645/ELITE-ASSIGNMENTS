package com.mmcoe.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "movies")
public class Movie {
	@Id
	@Column(name = "movId")
	private int movieId;
	@Column(length = 30)
	private String title;
	@Column(length = 30)
	private String genre;

	@ManyToMany
	@JoinTable(name = "ShowTime", joinColumns = { @JoinColumn(name = "mid") }, inverseJoinColumns = { @JoinColumn(name = "cid") })
	private List<Cinema> cinemas = new ArrayList<Cinema>();


	public List<Song> getSongs() {
		return songs;
	}

	public void setSongs(List<Song> songs) {
		this.songs = songs;
	}

	@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
	private List<Song> songs = new ArrayList<>();

	public Movie() {
		// TODO Auto-generated constructor stub
	}

	public Movie(int id, String title, String genre) {
		this.movieId = id;
		this.title = title;
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", title=" + title + ", genre=" + genre + "]";
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public List<Cinema> getCinemas() {
		return cinemas;
	}

	public void setCinemas(List<Cinema> cinemas) {
		this.cinemas = cinemas;
	}
}
