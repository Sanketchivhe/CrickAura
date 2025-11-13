package com.crickaura.controller;

import com.crickaura.model.*;
import com.crickaura.service.CricketService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class CricketController {

    @Autowired
    private CricketService cricketService;

    @GetMapping("/live")
    public LiveMatch getLive() {
        return cricketService.getLive();
    }

    @PutMapping("/live")
    public LiveMatch updateLive(@RequestBody LiveMatch match) {
        return cricketService.updateLive(match);
    }

    @GetMapping("/points")
    public List<Points> getPoints() {
        return cricketService.getPoints();
    }

    @GetMapping("/history")
    public List<MatchHistory> getHistory() {
        return cricketService.getHistory();
    }

    @PostMapping("/history")
    public MatchHistory addHistory(@RequestBody MatchHistory match) {
        return cricketService.addResult(match);
    }

    @GetMapping("/teams")
    public List<Team> getTeams() {
        return cricketService.getTeams();
    }
}
