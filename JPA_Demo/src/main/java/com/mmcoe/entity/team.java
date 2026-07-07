package com.mmcoe.entity;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity @Table(name = "teams")
public class team {
	@Id @Column(length = 5)
	private String code;
	@Column(name = "tname", length = 30)
	private String teamname;
	@Column(length = 30)
	private String owner;
	
	@OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
	private Set<player> players = new HashSet<player>();
	
	public team() {
		// TODO Auto-generated constructor stub
	}
	
	public team(String code, String teamname, String owner) {
		this.code = code;
		this.teamname = teamname;
		this.owner = owner;
	}

	@Override
	public String toString() {
		return "team [code=" + code + ", teamname=" + teamname + ", owner=" + owner + "]";
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getTeamname() {
		return teamname;
	}

	public void setTeamname(String teamname) {
		this.teamname = teamname;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public Set<player> getPlayers() {
		return players;
	}

	public void setPlayers(Set<player> players) {
		this.players = players;
	}
	
	
}
