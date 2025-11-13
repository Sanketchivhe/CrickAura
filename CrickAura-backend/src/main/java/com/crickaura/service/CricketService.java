package com.crickaura.service;

import org.springframework.stereotype.Service;

import com.crickaura.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CricketService {

    private LiveMatch live = new LiveMatch();
    private final List<Points> pointsList = new ArrayList<>();
    private final List<MatchHistory> history = new ArrayList<>();
    private final List<Team> teams = new ArrayList<>();

    public CricketService() {
        // Default live match
        live.setMatchTitle("Village Cup Final");
        live.setStatus("Live");
        live.setTeamA("Tigers");
        live.setTeamB("Lions");
        live.setScoreA(145);
        live.setWicketsA(4);
        live.setScoreB(110);
        live.setWicketsB(6);
        live.setOversA("18.3");
        live.setOversB("16.0");
        live.setOvers("18.3");
        live.setBatting("A");

        // Points table
        pointsList.addAll(List.of(
                createPoints("Tigers", 3, 2, 1, 4),
                createPoints("Lions", 3, 2, 1, 4),
                createPoints("Eagles", 3, 1, 2, 2)
        ));

        // Teams
        teams.add(createTeam(1, "Tigers", "Amit", Arrays.asList("Rahul", "Karan", "Sahil", "Vishal", "Ankit")));
        teams.add(createTeam(2, "Lions", "Raj", Arrays.asList("Rohit", "Deepak", "Sunny", "Gaurav", "Kunal")));

        // History
        history.add(createMatch(1, "Tigers", "Lions", "Village Ground", "2025-11-10", "Tigers won by 10 runs", "Rahul"));
    }

    private Points createPoints(String t, int m, int w, int l, int p) {
        Points pt = new Points();
        pt.setTeamName(t);
        pt.setMatches(m);
        pt.setWon(w);
        pt.setLost(l);
        pt.setPoints(p);
        return pt;
    }

    private Team createTeam(int id, String name, String captain, List<String> players) {
        Team team = new Team();
        team.setId(id);
        team.setName(name);
        team.setCaptain(captain);
        team.setPlayers(players);
        return team;
    }

    private MatchHistory createMatch(int id, String a, String b, String v, String d, String r, String p) {
        MatchHistory m = new MatchHistory();
        m.setId(id);
        m.setTeamA(a);
        m.setTeamB(b);
        m.setVenue(v);
        m.setDate(d);
        m.setResult(r);
        m.setPotm(p);
        return m;
    }

    public LiveMatch getLive() { return live; }
    public LiveMatch updateLive(LiveMatch updated) { this.live = updated; return live; }

    public List<Points> getPoints() { return pointsList; }

    public List<MatchHistory> getHistory() { return history; }
    public MatchHistory addResult(MatchHistory m) {
        m.setId(history.size() + 1);
        history.add(m);
        return m;
    }

    public List<Team> getTeams() { return teams; }
}
