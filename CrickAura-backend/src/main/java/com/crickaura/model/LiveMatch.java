package com.crickaura.model;

public class LiveMatch {
    private String matchTitle;
    private String status;
    private String teamA;
    private String teamB;
    private int scoreA;
    private int wicketsA;
    private int scoreB;
    private int wicketsB;
    private String oversA;
    private String oversB;
    private String overs;
    private String batting;

    // Getters and Setters
    public String getMatchTitle() { return matchTitle; }
    public void setMatchTitle(String matchTitle) { this.matchTitle = matchTitle; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTeamA() { return teamA; }
    public void setTeamA(String teamA) { this.teamA = teamA; }
    public String getTeamB() { return teamB; }
    public void setTeamB(String teamB) { this.teamB = teamB; }
    public int getScoreA() { return scoreA; }
    public void setScoreA(int scoreA) { this.scoreA = scoreA; }
    public int getWicketsA() { return wicketsA; }
    public void setWicketsA(int wicketsA) { this.wicketsA = wicketsA; }
    public int getScoreB() { return scoreB; }
    public void setScoreB(int scoreB) { this.scoreB = scoreB; }
    public int getWicketsB() { return wicketsB; }
    public void setWicketsB(int wicketsB) { this.wicketsB = wicketsB; }
    public String getOversA() { return oversA; }
    public void setOversA(String oversA) { this.oversA = oversA; }
    public String getOversB() { return oversB; }
    public void setOversB(String oversB) { this.oversB = oversB; }
    public String getOvers() { return overs; }
    public void setOvers(String overs) { this.overs = overs; }
    public String getBatting() { return batting; }
    public void setBatting(String batting) { this.batting = batting; }
}
