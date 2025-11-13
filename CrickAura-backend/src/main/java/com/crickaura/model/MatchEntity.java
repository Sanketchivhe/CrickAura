package com.crickaura.model;

import jakarta.persistence.*;


@Entity
@Table(name = "matches")
public class MatchEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String matchTitle;
	private String teamA;
	private String teamB;
	
	private int scoreA;
	private int wicketsA;
	
	private int scoreB;
	private int wicketsB;
	
	private int oversA;
	private int oversB;
	
	private String status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMatchTitle() {
		return matchTitle;
	}

	public void setMatchTitle(String matchTitle) {
		this.matchTitle = matchTitle;
	}

	public String getTeamA() {
		return teamA;
	}

	public void setTeamA(String teamA) {
		this.teamA = teamA;
	}

	public String getTeamB() {
		return teamB;
	}

	public void setTeamB(String teamB) {
		this.teamB = teamB;
	}

	public int getScoreA() {
		return scoreA;
	}

	public void setScoreA(int scoreA) {
		this.scoreA = scoreA;
	}

	public int getWicketsA() {
		return wicketsA;
	}

	public void setWicketsA(int wicketsA) {
		this.wicketsA = wicketsA;
	}

	public int getScoreB() {
		return scoreB;
	}

	public void setScoreB(int scoreB) {
		this.scoreB = scoreB;
	}

	public int getWicketsB() {
		return wicketsB;
	}

	public void setWicketsB(int wicketsB) {
		this.wicketsB = wicketsB;
	}

	public int getOversA() {
		return oversA;
	}

	public void setOversA(int oversA) {
		this.oversA = oversA;
	}

	public int getOversB() {
		return oversB;
	}

	public void setOversB(int oversB) {
		this.oversB = oversB;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
