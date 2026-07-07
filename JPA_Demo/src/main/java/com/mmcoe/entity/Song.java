package com.mmcoe.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name = "songs")
public class Song {
	@Id @Column(name = "sid")
	private int songId;
	@Column(length = 30)
	private String title;
	@Column(length = 30)
	private String singer;
	
	@ManyToOne
	@JoinColumn(name = "movieId")
	private Movie movie;
	
//	private List<Song> songs = new ArrayList<Song>();

	public Song() {

	}
	
	public Song(int id, String title, String singer) {
		this.songId = id;
		this.title = title;
		this.singer = singer;
	}

	@Override
	public String toString() {
		return "Song [songId=" + songId + ", title=" + title + ", singer=" + singer + "]";
	}

	public int getSongId() {
		return songId;
	}

	public void setSongId(int songId) {
		this.songId = songId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}
}
