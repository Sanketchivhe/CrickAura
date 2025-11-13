package com.crickaura.model;

public class Points {
    private String teamName;
    private int matches;
    private int won;
    private int lost;
    private int points;

    // Getters & Setters
    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public int getMatches() { return matches; }
    public void setMatches(int matches) { this.matches = matches; }

    public int getWon() { return won; }
    public void setWon(int won) { this.won = won; }

    public int getLost() { return lost; }
    public void setLost(int lost) { this.lost = lost; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
}
