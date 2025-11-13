package com.crickaura.model;

public class MatchHistory {
    private int id;
    private String teamA;
    private String teamB;
    private String venue;
    private String date;
    private String result;
    private String potm;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTeamA() { return teamA; }
    public void setTeamA(String teamA) { this.teamA = teamA; }

    public String getTeamB() { return teamB; }
    public void setTeamB(String teamB) { this.teamB = teamB; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public String getPotm() { return potm; }
    public void setPotm(String potm) { this.potm = potm; }
}
