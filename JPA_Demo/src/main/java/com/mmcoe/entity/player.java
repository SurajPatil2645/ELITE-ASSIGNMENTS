package com.mmcoe.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity @Table(name = "players")
public class player {
	@Id @Column(name = "jno")
	private int jerseyNo;
	@Column(name = "pname", length = 30)
	private String playerName;
	@Column(name = "p_role", length = 30)
	private String role;
	@Column(name = "bid_amnt")
	private double bidAmount;
	
	@ManyToOne
	@JoinColumn(name = "code")
	private team team;
	
	
	public player() {
		// TODO Auto-generated constructor stub
	}
	
	public player(int jerseyNo, String name, String role, double amnt) {
		this.jerseyNo = jerseyNo;
		this.playerName = name;
		this.role = role;
		this.bidAmount = amnt;
	}

	@Override
	public String toString() {
		return "player [jerseyNo=" + jerseyNo + ", playerName=" + playerName + ", role=" + role + ", bidAmount="
				+ bidAmount + "]";
	}

	public int getJerseyNo() {
		return jerseyNo;
	}

	public void setJerseyNo(int jerseyNo) {
		this.jerseyNo = jerseyNo;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getBidAmount() {
		return bidAmount;
	}

	public void setBidAmount(double bidAmount) {
		this.bidAmount = bidAmount;
	}

	public team getTeam() {
		return team;
	}

	public void setTeam(team team) {
		this.team = team;
	}
}
